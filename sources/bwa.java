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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class bwa extends d01 implements m28 {
    public static final /* synthetic */ int S2 = 0;
    public final cva A1;
    public r26 A2;
    public final ph5 B1;
    public int B2;
    public final ph5 C1;
    public boolean C2;
    public final dm4 D1;
    public o8 D2;
    public final uva E1;
    public int E2;
    public final zva F1;
    public boolean F2;
    public final yva G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final jx3 I2;
    public final byte J1;
    public final ab5 J2;
    public final ilb K1;
    public final go0 K2;
    public final Drawable L1;
    public final go0 L2;
    public final View[] M1;
    public final go0 M2;
    public final AnimatorSet[] N1;
    public final sd0 N2;
    public final dv6 O1;
    public final eo0 O2;
    public final HashMap P1;
    public final no0 P2;
    public final pva Q1;
    public final eo0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final vk2 Y1;
    public final qx1 Z1;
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
    public final fva l1;
    public boolean l2;
    public final gva m1;
    public rva m2;
    public final io3 n1;
    public float n2;
    public final fva o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final v69 r1;
    public final um9 r2;
    public final FrameLayout s1;
    public final hz4 s2;
    public final j4b t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public a8b v2;
    public final LinearLayout w1;
    public TLRPC.Dialog w2;
    public AnimatorSet x1;
    public final nva x2;
    public final pn9 y1;
    public ArrayList y2;
    public final cva z1;
    public TL_stories.StoryItem z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bwa(Context context, qx1 qx1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, bqd bqdVar) {
        super(1, bqdVar, context, true);
        byte b;
        int i;
        float f;
        float f2;
        cva cvaVar;
        LinearLayout linearLayout;
        int i2;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.I1 = strArr;
        this.M1 = new View[2];
        this.N1 = new AnimatorSet[2];
        this.O1 = new dv6();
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
        this.A2 = r26.e;
        this.B2 = 4;
        this.C2 = true;
        this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        an.T(getWindow());
        ab5 d = this.Y0.d(new wua(this, b5));
        this.J2 = d;
        if (Build.VERSION.SDK_INT < 31 || !pwa.f()) {
            this.I2 = null;
            go0 go0Var = new go0(d, d, d);
            go0Var.j = this.Y0;
            this.L2 = go0Var;
            this.K2 = go0Var;
            this.M2 = go0Var;
        } else {
            jx3 jx3Var = new jx3(false);
            this.I2 = jx3Var;
            this.Y0.a(jx3Var);
            eb5 eb5Var = new eb5(d);
            eb5Var.f = d;
            eb5Var.d = jx3Var;
            eb5Var.e = -2;
            eb5 eb5Var2 = new eb5(d);
            eb5Var2.f = d;
            eb5Var2.d = jx3Var;
            eb5Var2.e = -3;
            go0 go0Var2 = new go0(eb5Var, eb5Var, eb5Var);
            this.K2 = go0Var2;
            go0Var2.k = true;
            int M = gl6.e(262144) ? an.M(8.0f) : an.M(48.0f);
            go0Var2.d = M;
            go0Var2.e = M;
            go0Var2.j = this.Y0;
            go0 go0Var3 = new go0(eb5Var2, eb5Var2, eb5Var2);
            this.L2 = go0Var3;
            go0Var3.k = true;
            int M2 = an.M(48.0f);
            go0Var3.d = M2;
            go0Var3.e = M2;
            da5 da5Var = this.Y0;
            go0Var3.j = da5Var;
            go0 go0Var4 = new go0(d, d, d);
            this.M2 = go0Var4;
            go0Var4.j = da5Var;
        }
        this.K0 = bqdVar;
        this.T1 = z4;
        this.a2 = an.X(context);
        this.b2 = z3;
        byte b6 = 3;
        if (z3) {
            this.K0 = new sa3(b6);
        }
        d.a(fqd.u0(fqd.X5, this.K0));
        this.Z1 = qx1Var;
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        this.L1 = e;
        int i5 = fqd.b5;
        this.d0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(fqd.u0(i5, this.K0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.Y = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            hh7 hh7Var = (hh7) arrayList.get(0);
            String q = cm3.q(wp7.w1(this.a).f2(hh7.E0(hh7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                cz6.w(sb, wp7.w1(this.a).S2, "/", q, "/");
                sb.append(hh7Var.i1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && hh7Var.J2()) {
                    strArr2[0] = w50.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.H1 = arrayList;
        this.G1 = new yva(this, context);
        this.h2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.I = true;
        this.A0 = new qv(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                hh7 hh7Var2 = (hh7) this.H1.get(i6);
                if (hh7Var2.O4()) {
                    this.J1 = (byte) 3;
                } else if (hh7Var2.e4()) {
                    byte b7 = hh7Var2.k4() ? (byte) 2 : (byte) 1;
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
            fxc fxcVar = new fxc();
            fxcVar.id = ((hh7) arrayList.get(0)).i1();
            fxcVar.channel = wp7.w1(this.a).j1(((hh7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(fxcVar, new tn7(this, context, (byte) 28));
        }
        nva nvaVar = new nva(this, context);
        this.x2 = nvaVar;
        this.b = nvaVar;
        nvaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, this.A2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.k1 = frameLayout;
        frameLayout.setBackground(new ova(this));
        if (this.b2 && this.i2[1] != null) {
            pva pvaVar = new pva(this, context);
            this.Q1 = pvaVar;
            frameLayout.addView(pvaVar, hyg.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        hz4 hz4Var = new hz4(context, this.K0);
        this.s2 = hz4Var;
        hva hvaVar = new hva(this, b2);
        n7 n7Var = hz4Var.r;
        n7Var.addTextChangedListener(hvaVar);
        n7Var.setHint(oo6.M0(2131744996, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 26));
        hz4Var.setCloseButtonOnClickListener(new xua(this, b4));
        frameLayout.addView(hz4Var, hyg.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.t2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = fqd.d5;
        hrd.l(aVar, 5, i8, this.K0);
        byte b8 = 6;
        hrd.l(aVar, 6, fqd.k5, this.K0);
        hrd.l(aVar, 1, fqd.t6, null);
        hrd.l(aVar, 3, fqd.o8, null);
        aVar.setActionBarMenuOnItemClick(new t39(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, hyg.e(-1, 58, 83));
        pn9 pn9Var = new pn9(context, this.K0);
        this.y1 = pn9Var;
        ph5 ph5Var = new ph5(4);
        this.C1 = ph5Var;
        pn9Var.setLayoutManager(ph5Var);
        ph5Var.O = new dva(this, b3);
        pn9Var.setOnScrollListener(new eva(this, b3));
        zva zvaVar = new zva(this, context);
        this.F1 = zvaVar;
        pn9Var.setAdapter(zvaVar);
        int i9 = fqd.u5;
        hrd.l(pn9Var, 21, i9, this.K0);
        pn9Var.setVerticalScrollBarEnabled(false);
        pn9Var.setHorizontalScrollBarEnabled(false);
        pn9Var.setOverScrollMode(2);
        pn9Var.setSelectorDrawableColor(0);
        pn9Var.setItemSelectorColorProvider(new pfa(b8));
        pn9Var.setPadding(0, 0, 0, an.M(48.0f));
        pn9Var.setClipToPadding(false);
        pn9Var.i(new qm3((byte) 11));
        pn9Var.setOnItemClickListener(new dn9(this) { // from class: yua
            public final /* synthetic */ bwa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // dn9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b4;
                TLRPC.Dialog dialog2 = null;
                bwa bwaVar = this.b;
                switch (b9) {
                    case 0:
                        hz4 hz4Var2 = bwaVar.s2;
                        HashMap hashMap = bwaVar.P1;
                        dv6 dv6Var = bwaVar.O1;
                        uva uvaVar = bwaVar.E1;
                        zva zvaVar2 = bwaVar.F1;
                        if (zvaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = bwaVar.w2;
                            if (dialog3 != null) {
                                dv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                bwaVar.S0(2);
                                if (bwaVar.F2 || bwaVar.G2) {
                                    if (((TLRPC.Dialog) uvaVar.e.f(dialog3.id)) == null) {
                                        uvaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = uvaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    uvaVar.f();
                                    bwaVar.u2 = false;
                                    hz4Var2.r.setText("");
                                    bwaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < bwaVar.F0().getChildCount(); i11++) {
                                    View childAt = bwaVar.F0().getChildAt(i11);
                                    if (childAt instanceof ewa) {
                                        ewa ewaVar = (ewa) childAt;
                                        if (ewaVar.getCurrentDialog() == bwaVar.w2.id) {
                                            ewaVar.d(null, false, true);
                                            ewaVar.b(true, true);
                                        }
                                    }
                                }
                                bwaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = zvaVar2.E(i10);
                            if (E != null && (dialog = bwaVar.w2) != null) {
                                long j = dialog.id;
                                boolean F2 = wp7.w1(bwaVar.a).F2(j);
                                TLRPC.Dialog dialog4 = bwaVar.w2;
                                dv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                bwaVar.S0(2);
                                if (bwaVar.F2 || bwaVar.G2) {
                                    if (((TLRPC.Dialog) uvaVar.e.f(dialog4.id)) == null) {
                                        uvaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = uvaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    uvaVar.f();
                                    bwaVar.u2 = false;
                                    hz4Var2.r.setText("");
                                    bwaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < bwaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = bwaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof ewa) {
                                        ewa ewaVar2 = (ewa) childAt2;
                                        if (ewaVar2.getCurrentDialog() == bwaVar.w2.id) {
                                            ewaVar2.d(E, F2, true);
                                            ewaVar2.b(true, true);
                                        }
                                    }
                                }
                                bwaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = bwaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                bwaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            yva yvaVar = bwaVar.G1;
                            bwa bwaVar2 = yvaVar.O;
                            int i14 = yvaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = yvaVar.d.size();
                                    ArrayList arrayList5 = yvaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((qva) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = yvaVar.e.d;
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
                                    bwaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < bwaVar2.y2.size()) {
                                    TLObject tLObject2 = ((wr3) bwaVar2.y2.get(i16)).a;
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
        pn9Var.setVisibility(8);
        this.b.addView(pn9Var, hyg.e(-1, -1, 51));
        cva cvaVar2 = new cva(this, context, this.K0, b4);
        this.z1 = cvaVar2;
        cvaVar2.setSelectorDrawableColor(0);
        cvaVar2.setItemSelectorColorProvider(new pfa(b8));
        cvaVar2.setPadding(0, 0, 0, an.M(48.0f));
        cvaVar2.setClipToPadding(false);
        getContext();
        ph5 ph5Var2 = new ph5(4);
        this.B1 = ph5Var2;
        cvaVar2.setLayoutManager(ph5Var2);
        this.N2 = new sd0(this, b);
        ph5Var2.O = new dva(this, b4);
        cvaVar2.setHorizontalScrollBarEnabled(false);
        cvaVar2.setVerticalScrollBarEnabled(false);
        cvaVar2.setOverScrollMode(2);
        cvaVar2.i(new qm3(b));
        this.b.addView(cvaVar2, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        uva uvaVar = new uva(this, context);
        this.E1 = uvaVar;
        cvaVar2.setAdapter(uvaVar);
        hrd.l(cvaVar2, 21, i9, this.K0);
        cvaVar2.setOnItemClickListener(new dn9(this) { // from class: yua
            public final /* synthetic */ bwa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // dn9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b2;
                TLRPC.Dialog dialog2 = null;
                bwa bwaVar = this.b;
                switch (b9) {
                    case 0:
                        hz4 hz4Var2 = bwaVar.s2;
                        HashMap hashMap = bwaVar.P1;
                        dv6 dv6Var = bwaVar.O1;
                        uva uvaVar2 = bwaVar.E1;
                        zva zvaVar2 = bwaVar.F1;
                        if (zvaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = bwaVar.w2;
                            if (dialog3 != null) {
                                dv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                bwaVar.S0(2);
                                if (bwaVar.F2 || bwaVar.G2) {
                                    if (((TLRPC.Dialog) uvaVar2.e.f(dialog3.id)) == null) {
                                        uvaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = uvaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    uvaVar2.f();
                                    bwaVar.u2 = false;
                                    hz4Var2.r.setText("");
                                    bwaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < bwaVar.F0().getChildCount(); i11++) {
                                    View childAt = bwaVar.F0().getChildAt(i11);
                                    if (childAt instanceof ewa) {
                                        ewa ewaVar = (ewa) childAt;
                                        if (ewaVar.getCurrentDialog() == bwaVar.w2.id) {
                                            ewaVar.d(null, false, true);
                                            ewaVar.b(true, true);
                                        }
                                    }
                                }
                                bwaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = zvaVar2.E(i10);
                            if (E != null && (dialog = bwaVar.w2) != null) {
                                long j = dialog.id;
                                boolean F2 = wp7.w1(bwaVar.a).F2(j);
                                TLRPC.Dialog dialog4 = bwaVar.w2;
                                dv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                bwaVar.S0(2);
                                if (bwaVar.F2 || bwaVar.G2) {
                                    if (((TLRPC.Dialog) uvaVar2.e.f(dialog4.id)) == null) {
                                        uvaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = uvaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    uvaVar2.f();
                                    bwaVar.u2 = false;
                                    hz4Var2.r.setText("");
                                    bwaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < bwaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = bwaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof ewa) {
                                        ewa ewaVar2 = (ewa) childAt2;
                                        if (ewaVar2.getCurrentDialog() == bwaVar.w2.id) {
                                            ewaVar2.d(E, F2, true);
                                            ewaVar2.b(true, true);
                                        }
                                    }
                                }
                                bwaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = bwaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                bwaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            yva yvaVar = bwaVar.G1;
                            bwa bwaVar2 = yvaVar.O;
                            int i14 = yvaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = yvaVar.d.size();
                                    ArrayList arrayList5 = yvaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((qva) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = yvaVar.e.d;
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
                                    bwaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < bwaVar2.y2.size()) {
                                    TLObject tLObject2 = ((wr3) bwaVar2.y2.get(i16)).a;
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
        cvaVar2.setOnScrollListener(new eva(this, b4));
        this.Y0.b(cvaVar2);
        cva cvaVar3 = new cva(this, context, this.K0, b2);
        this.A1 = cvaVar3;
        cvaVar3.setItemSelectorColorProvider(new pfa(b8));
        cvaVar3.setSelectorDrawableColor(0);
        cvaVar3.setPadding(0, 0, 0, an.M(48.0f));
        cvaVar3.setClipToPadding(false);
        getContext();
        dm4 dm4Var = new dm4(4, 0, cvaVar3);
        this.D1 = dm4Var;
        cvaVar3.setLayoutManager(dm4Var);
        dm4Var.O = new dva(this, b2);
        cvaVar3.setOnItemClickListener(new dn9(this) { // from class: yua
            public final /* synthetic */ bwa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // dn9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b3;
                TLRPC.Dialog dialog2 = null;
                bwa bwaVar = this.b;
                switch (b9) {
                    case 0:
                        hz4 hz4Var2 = bwaVar.s2;
                        HashMap hashMap = bwaVar.P1;
                        dv6 dv6Var = bwaVar.O1;
                        uva uvaVar2 = bwaVar.E1;
                        zva zvaVar2 = bwaVar.F1;
                        if (zvaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = bwaVar.w2;
                            if (dialog3 != null) {
                                dv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                bwaVar.S0(2);
                                if (bwaVar.F2 || bwaVar.G2) {
                                    if (((TLRPC.Dialog) uvaVar2.e.f(dialog3.id)) == null) {
                                        uvaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = uvaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    uvaVar2.f();
                                    bwaVar.u2 = false;
                                    hz4Var2.r.setText("");
                                    bwaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < bwaVar.F0().getChildCount(); i11++) {
                                    View childAt = bwaVar.F0().getChildAt(i11);
                                    if (childAt instanceof ewa) {
                                        ewa ewaVar = (ewa) childAt;
                                        if (ewaVar.getCurrentDialog() == bwaVar.w2.id) {
                                            ewaVar.d(null, false, true);
                                            ewaVar.b(true, true);
                                        }
                                    }
                                }
                                bwaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = zvaVar2.E(i10);
                            if (E != null && (dialog = bwaVar.w2) != null) {
                                long j = dialog.id;
                                boolean F2 = wp7.w1(bwaVar.a).F2(j);
                                TLRPC.Dialog dialog4 = bwaVar.w2;
                                dv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                bwaVar.S0(2);
                                if (bwaVar.F2 || bwaVar.G2) {
                                    if (((TLRPC.Dialog) uvaVar2.e.f(dialog4.id)) == null) {
                                        uvaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = uvaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    uvaVar2.f();
                                    bwaVar.u2 = false;
                                    hz4Var2.r.setText("");
                                    bwaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < bwaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = bwaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof ewa) {
                                        ewa ewaVar2 = (ewa) childAt2;
                                        if (ewaVar2.getCurrentDialog() == bwaVar.w2.id) {
                                            ewaVar2.d(E, F2, true);
                                            ewaVar2.b(true, true);
                                        }
                                    }
                                }
                                bwaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = bwaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                bwaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            yva yvaVar = bwaVar.G1;
                            bwa bwaVar2 = yvaVar.O;
                            int i14 = yvaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = yvaVar.d.size();
                                    ArrayList arrayList5 = yvaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((qva) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = yvaVar.e.d;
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
                                    bwaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < bwaVar2.y2.size()) {
                                    TLObject tLObject2 = ((wr3) bwaVar2.y2.get(i16)).a;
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
        cvaVar3.setHasFixedSize(true);
        cvaVar3.setItemAnimator(null);
        cvaVar3.setHorizontalScrollBarEnabled(false);
        cvaVar3.setVerticalScrollBarEnabled(false);
        cvaVar3.setOnScrollListener(new eva(this, b2));
        cvaVar3.i(new qm3((byte) 13));
        cvaVar3.setAdapter(this.G1);
        hrd.l(cvaVar3, 21, i9, this.K0);
        this.r2 = new um9(cvaVar3, true);
        ht4 ht4Var = new ht4(context, this.K0);
        ht4Var.setViewType(12);
        ilb ilbVar = new ilb(context, ht4Var, 1, this.K0);
        this.K1 = ilbVar;
        ilbVar.addView(ht4Var, 0);
        ilbVar.setAnimateLayoutChange(true);
        ilbVar.e(false, false);
        boolean z5 = this.b2;
        y7b y7bVar = ilbVar.d;
        if (z5) {
            hrd.X(y7bVar, fqd.Wg, this.K0);
        }
        y7bVar.setText(oo6.M0(2131747736, null));
        cvaVar3.setEmptyView(ilbVar);
        cvaVar3.setHideIfEmpty(false);
        cvaVar3.a2 = true;
        cvaVar3.b2 = false;
        this.b.addView(ilbVar, hyg.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(cvaVar3, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        v69 v69Var = new v69(b8, context, this);
        this.r1 = v69Var;
        this.b.addView(v69Var, hyg.e(-1, q28.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 51);
        layoutParams.topMargin = an.M((!this.b2 || this.i2[1] == null) ? 58.0f : 111.0f);
        this.M1[0] = new View(context);
        View view = this.M1[0];
        int i10 = fqd.P5;
        hrd.h(i10, this.K0, view);
        this.M1[0].setAlpha(0.0f);
        this.M1[0].setTag(1);
        this.b.addView(this.M1[0], layoutParams);
        this.b.addView(frameLayout, hyg.e(-1, (!this.b2 || this.i2[1] == null) ? 58 : q28.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, an.i1(), 83);
        layoutParams2.bottomMargin = an.M(48.0f);
        this.M1[1] = new View(context);
        hrd.h(i10, this.K0, this.M1[1]);
        this.M1[1].setLayoutParams(layoutParams2);
        if (this.h2 || this.i2[0] != null) {
            f = 4.0f;
            f2 = 9.0f;
            if (this.b2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.p1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.s1 = frameLayout3;
                frameLayout2.addView(frameLayout3, hyg.d(-1, -1.0f, q28.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, hyg.e(-1, -1, q28.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                y4h.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new vua(this, (byte) 4));
                j4b j4bVar = new j4b(context);
                this.t1 = j4bVar;
                j4bVar.setTextSize(15);
                hrd.W(j4bVar, fqd.Cl, this.K0);
                j4bVar.setEllipsizeByGradient(true);
                R0();
                linearLayout3.addView(j4bVar, hyg.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                hrd.X(textView, fqd.A6, this.K0);
                textView.setText(oo6.M0(2131751690, null).toUpperCase());
                textView.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
                textView.setTypeface(an.o());
                textView.setGravity(17);
                int i11 = fqd.c6;
                f3a W = fqd.W(fqd.u0(i11, this.K0), 4, 4);
                drd M3 = hrd.M(i11);
                bqd bqdVar2 = this.K0;
                textView.setBackground(W);
                cvaVar = cvaVar3;
                hrd.j(textView, W, null, M3, bqdVar2);
                linearLayout3.addView(textView, hyg.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new vua(this, (byte) 5));
                y4h.a(textView);
                this.b.addView(frameLayout2, hyg.e(-1, 58, 83));
                ArrayList arrayList2 = this.H1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((hh7) this.H1.get(0)).k != null && ((hh7) this.H1.get(0)).k.forwards > 0) {
                    final hh7 hh7Var3 = (hh7) this.H1.get(0);
                    if (xg2.N(wp7.w1(this.a).O0(Long.valueOf(-hh7.E0(hh7Var3.k)))) && !hh7.x3(hh7Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = dd9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: bva
                            public final /* synthetic */ bwa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                hh7 hh7Var4 = hh7Var3;
                                bwa bwaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = bwaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            bwaVar.dismiss();
                                            eVar.presentFragment(new sj7(hh7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = bwaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            bwaVar.dismiss();
                                            eVar2.presentFragment(new sj7(hh7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), an.M(4.0f));
                        f3a W2 = fqd.W(fqd.u0(i11, this.K0), 6, 6);
                        drd M4 = hrd.M(i11);
                        bqd bqdVar3 = this.K0;
                        linearLayout.setBackground(W2);
                        hrd.j(linearLayout, W2, null, M4, bqdVar3);
                        y4h.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = fqd.El;
                        hrd.s(imageView, i12, this.K0, PorterDuff.Mode.SRC_IN);
                        linearLayout.addView(imageView, hyg.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        hrd.X(textView2, i12, this.K0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(oo6.E(hh7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, hyg.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, hyg.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, hyg.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, hyg.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                cvaVar = cvaVar3;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.p1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.s1 = frameLayout5;
                frameLayout4.addView(frameLayout5, hyg.d(-1, -1.0f, q28.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = fqd.c6;
                f3a W3 = fqd.W(fqd.u0(i13, this.K0), 20, 20);
                drd M5 = hrd.M(i13);
                bqd bqdVar4 = this.K0;
                textView3.setBackground(W3);
                hrd.j(textView3, W3, null, M5, bqdVar4);
                hrd.X(textView3, this.b2 ? fqd.Yg : fqd.h5, this.K0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                textView3.setTypeface(an.o());
                textView3.setGravity(17);
                if (!this.b2 || this.i2[1] == null) {
                    textView3.setText(oo6.M0(2131751685, null).toUpperCase());
                } else {
                    textView3.setText(oo6.M0(2131742832, null).toUpperCase());
                }
                textView3.setOnClickListener(new vua(this, (byte) 6));
                frameLayout5.addView(textView3, hyg.e(-1, -1, q28.D1));
                this.b.addView(frameLayout4, hyg.e(-1, 58, 87));
                ArrayList arrayList3 = this.H1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((hh7) this.H1.get(0)).k != null && ((hh7) this.H1.get(0)).k.forwards > 0) {
                    final hh7 hh7Var4 = (hh7) this.H1.get(0);
                    if (xg2.N(wp7.w1(this.a).O0(Long.valueOf(-hh7.E0(hh7Var4.k)))) && !hh7.x3(hh7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.w1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        f3a W4 = fqd.W(fqd.u0(this.b2 ? fqd.Ng : i13, this.K0), 20, 20);
                        drd M6 = hrd.M(this.b2 ? fqd.Ng : i13);
                        bqd bqdVar5 = this.K0;
                        linearLayout4.setBackground(W4);
                        hrd.j(linearLayout4, W4, null, M6, bqdVar5);
                        frameLayout5.addView(linearLayout4, hyg.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: bva
                            public final /* synthetic */ bwa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                hh7 hh7Var42 = hh7Var4;
                                bwa bwaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = bwaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            bwaVar.dismiss();
                                            eVar.presentFragment(new sj7(hh7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = bwaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            bwaVar.dismiss();
                                            eVar2.presentFragment(new sj7(hh7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        hrd.s(imageView2, this.b2 ? fqd.Yg : fqd.h5, this.K0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, hyg.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(hh7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        hrd.X(textView4, this.b2 ? fqd.Yg : fqd.h5, this.K0);
                        textView4.setGravity(16);
                        textView4.setTypeface(an.o());
                        linearLayout4.addView(textView4, hyg.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.M1[1].setAlpha(0.0f);
            cvaVar = cvaVar3;
            f = 4.0f;
            f2 = 9.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.u1 = frameLayout6;
        this.b.addView(frameLayout6, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.s1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.v1 = frameLayout7;
        this.b.addView(frameLayout7, hyg.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        fva fvaVar = new fva(this, context, (byte) 0);
        this.l1 = fvaVar;
        fvaVar.setWillNotDraw(false);
        fvaVar.setAlpha(0.0f);
        fvaVar.setVisibility(4);
        this.b.addView(fvaVar, hyg.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        fvaVar.setOnTouchListener(new p72((byte) 20));
        uz0 uz0Var = this.c;
        boolean z6 = an.B(fqd.u0(fqd.b5, this.K0)) > 0.721f;
        this.R2 = z6;
        an.o3(uz0Var, z6);
        gva gvaVar = new gva(this, context, nvaVar, this.K0);
        this.m1 = gvaVar;
        gvaVar.N = true;
        if (this.b2) {
            n04 editText = gvaVar.getEditText();
            int i14 = fqd.Wg;
            editText.setTextColor(fqd.u0(i14, this.K0));
            gvaVar.getEditText().setCursorColor(fqd.u0(i14, this.K0));
        }
        gvaVar.setHint(oo6.M0(2131745018, null));
        gvaVar.v();
        gvaVar.setPadding(0, 0, an.M(84.0f), 0);
        fvaVar.addView(gvaVar, hyg.e(-1, -2, 51));
        fvaVar.setClipChildren(false);
        fvaVar.setClipToPadding(false);
        gvaVar.setClipChildren(false);
        gvaVar.getEditText().addTextChangedListener(new hva(this, (byte) 0));
        fva fvaVar2 = new fva(this, context, (byte) 1);
        this.o1 = fvaVar2;
        fvaVar2.setFocusable(true);
        fvaVar2.setFocusableInTouchMode(true);
        fvaVar2.setVisibility(4);
        fvaVar2.setScaleX(0.2f);
        fvaVar2.setScaleY(0.2f);
        fvaVar2.setAlpha(0.0f);
        this.b.addView(fvaVar2, hyg.e(q28.u1, 50, 85));
        io3 io3Var = new io3(this, context, this.K0);
        this.n1 = io3Var;
        int M7 = an.M(52.0f);
        int M8 = an.M(38.0f);
        io3Var.O = M7;
        io3Var.P = M8;
        float M9 = an.M(1.0f);
        float M10 = an.M(6.0f);
        io3Var.S = M9;
        io3Var.T = M10;
        io3Var.w0 = true;
        fvaVar2.addView(io3Var, hyg.g());
        io3Var.setOnClickListener(new vua(this, (byte) 0));
        io3Var.setOnLongClickListener(new yu(this, (byte) 17));
        this.d2.setTextSize(an.M(12.0f));
        this.d2.setTypeface(an.o());
        if (num != null) {
            this.V1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.W1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.X1 = linearLayout5;
            linearLayout5.setPadding(an.M(12.0f), an.M(f), an.M(12.0f), an.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = fqd.c6;
            f3a W5 = fqd.W(fqd.u0(i15, this.K0), 6, 6);
            drd M11 = hrd.M(i15);
            bqd bqdVar6 = this.K0;
            linearLayout5.setBackground(W5);
            hrd.j(linearLayout5, W5, null, M11, bqdVar6);
            vk2 vk2Var = new vk2(24, this.K0, context);
            this.Y1 = vk2Var;
            vk2Var.b(fqd.b7, fqd.d7, fqd.e7);
            vk2Var.setDrawUnchecked(true);
            vk2Var.a(false, false);
            vk2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(vk2Var, hyg.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            hrd.X(textView5, i8, this.K0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(oo6.Z(2131743027, an.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, hyg.t(-2, -2, 16, 9, 0, 0, 0));
            y4h.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new vua(this, (byte) 1));
            frameLayout8.addView(linearLayout5, hyg.e(-2, -2, 17));
            if (this.p1 == null) {
                View view2 = new View(context);
                hrd.h(fqd.X6, this.K0, view2);
                frameLayout8.addView(view2, hyg.a(-1.0f, this.b2 ? 0.66f : 1.0f / an.p, 55));
            }
            this.b.addView(frameLayout8, hyg.e(-1, 58, 83));
            if (this.p1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        no0 no0Var = new no0(this.M2.b(v69Var, null));
        this.P2 = no0Var;
        if (pwa.f()) {
            gl6.e(262144);
        }
        no0Var.b(an.M(72.0f), true);
        eo0 b11 = this.L2.b(this.x2, d0g.f(this.K0));
        this.O2 = b11;
        b11.X = true;
        b11.t(an.M(29.0f), an.M(29.0f), 0.0f, 0.0f);
        b11.v(an.M(32.0f));
        b11.V.g = 0.4f;
        b11.o();
        eo0 b12 = this.K2.b(fvaVar, d0g.f(this.K0));
        this.Q2 = b12;
        b12.s(an.M(22.0f));
        b12.r(an.M(f2));
        fvaVar.setPadding(an.M(f2), an.M(7.0f), an.M(f2), an.M(7.0f));
        FrameLayout frameLayout9 = this.s1;
        if (frameLayout9 != null) {
            eo0 b13 = this.K2.b(frameLayout9, d0g.f(this.K0));
            b13.r(an.M(f2));
            b13.s(an.M(22.0f));
            this.s1.setBackground(b13);
            this.s1.setPadding(an.M(f2), an.M(f2), an.M(f2), an.M(f2));
        }
        FrameLayout frameLayout10 = this.W1;
        if (frameLayout10 != null) {
            eo0 b14 = this.K2.b(frameLayout10, d0g.f(this.K0));
            b14.r(an.M(f2));
            b14.s(an.M(22.0f));
            this.W1.setBackground(b14);
            this.W1.setPadding(an.M(f2), an.M(f2), an.M(f2), an.M(f2));
        }
        S0(0);
        yp3.F4(k5.a(this.a));
        if (uvaVar.d.isEmpty()) {
            q28.f(this.a).b(this, q28.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        ms7.b0(i16).a.b(new av(i16, (int) b15, (Object) new iva(this), (byte) 5));
        c57.e0(this.a).Q0(true);
        this.Y0.i(this.b);
        this.Y0.a = new wua(this, b15);
        an.V3(1.0f, cvaVar2, true, false);
        an.V3(1.0f, cvaVar, false, false);
        uz0 uz0Var2 = this.c;
        wua wuaVar = new wua(this, (byte) 1);
        WeakHashMap weakHashMap = dme.a;
        vle.i(uz0Var2, wuaVar);
    }

    public static bwa C0(Context context, hh7 hh7Var, String str, boolean z, String str2) {
        return new bwa(context, hh7Var != null ? cz6.s(hh7Var) : null, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, bqd bqdVar) {
        int u0 = fqd.u0(i, bqdVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            hrd.R(childAt, fqd.W(u0, i4, i3), null, hrd.M(i), bqdVar);
            i2++;
        }
    }

    public final void A0() {
        TLRPC.Dialog dialog = this.w2;
        if (dialog != null) {
            View view = null;
            this.w2 = null;
            byte b = 0;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof ewa) && ((ewa) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            a8b a8bVar = this.v2;
            if (a8bVar != null) {
                a8bVar.d();
            }
            F0().setVisibility(0);
            hz4 hz4Var = this.s2;
            hz4Var.setVisibility(0);
            n7 n7Var = hz4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                an.J3(n7Var);
            }
            int[] iArr = new int[2];
            a8b a8bVar2 = new a8b(new lt4(1000.0f));
            b8b b8bVar = new b8b(0.0f);
            qx1 qx1Var = this.Z1;
            b8bVar.b((qx1Var == null || !qx1Var.b) ? 800.0f : 10.0f);
            b8bVar.a(1.0f);
            a8bVar2.m = b8bVar;
            this.v2 = a8bVar2;
            a8bVar2.b(new uua(this, (ewa) view, iArr, b));
            this.v2.a(new yy0(this, (byte) 11));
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
            rva rvaVar = this.m2;
            if ((rvaVar == null || !rvaVar.r0()) && (this.a2 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.a2).I0(new jd4((byte) 7, z));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01
    public void C() {
        super.C();
        gva gvaVar = this.m1;
        if (gvaVar != null) {
            gvaVar.q();
        }
    }

    public final int D0() {
        cva cvaVar = this.z1;
        if (cvaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = cvaVar.getChildAt(0);
        zm9 zm9Var = (zm9) cvaVar.J(childAt);
        if (zm9Var == null) {
            return -1000;
        }
        int paddingTop = cvaVar.getPaddingTop();
        if (zm9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String E0() {
        String str;
        String[] strArr = this.i2;
        pva pvaVar = this.Q1;
        if (pvaVar != null) {
            str = strArr[pvaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        vk2 vk2Var = this.Y1;
        if (vk2Var != null && vk2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", an.o0(this.V1)).build().toString();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final pn9 F0() {
        return (this.F2 || this.G2) ? this.A1 : this.z1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        pn9 pn9Var = this.y1;
        pn9Var.setPivotX(width);
        pn9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        pn9Var.setScaleX(f3);
        pn9Var.setScaleY(f3);
        pn9Var.setAlpha(f);
        pn9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        hz4 hz4Var = this.s2;
        hz4Var.setPivotX(hz4Var.getWidth() / 2.0f);
        hz4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        hz4Var.setScaleX(f6);
        hz4Var.setScaleY(f6);
        hz4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-an.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(an.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(an.M(16.0f) * f5);
        aVar.setAlpha(f);
        pn9Var.getLocationInWindow(iArr);
        float interpolation = c93.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof ewa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < pn9Var.getChildCount(); i2++) {
            View childAt2 = pn9Var.getChildAt(i2);
            if (childAt2 instanceof lwa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((pn9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new lva(this, z, b));
        animatorSetArr[0].start();
    }

    @Override // d01
    public final int K() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    public final void K0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList m;
        xva xvaVar;
        if (dialog instanceof tva) {
            I0(view);
            return;
        }
        if (((view instanceof ewa) && ((ewa) view).J) || ((view instanceof qb9) && ((qb9) view).r0)) {
            O0(dialog.id, view);
            return;
        }
        pn9 pn9Var = this.y1;
        if (pn9Var.getVisibility() != 8 || (activity = this.a2) == null) {
            return;
        }
        boolean y = cm3.y(dialog.id);
        byte b = this.J1;
        if (y) {
            TLRPC.Chat O0 = wp7.w1(this.a).O0(Long.valueOf(-dialog.id));
            if (xg2.T(O0) && !O0.megagroup) {
                TLRPC.Chat O02 = wp7.w1(this.a).O0(Long.valueOf(-dialog.id));
                if ((!xg2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = oo6.M0(2131745152, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    if (b == 3) {
                        if (xg2.P(10, O0)) {
                            dfVar.X = oo6.M0(2131751007, null);
                        } else {
                            dfVar.X = oo6.M0(2131751008, null);
                        }
                    } else if (b != 2) {
                        dfVar.X = oo6.M0(2131752376, null);
                    } else if (this.h2) {
                        dfVar.X = oo6.M0(2131746151, null);
                    } else if (xg2.P(10, O0)) {
                        dfVar.X = oo6.M0(2131751015, null);
                    } else {
                        dfVar.X = oo6.M0(2131751016, null);
                    }
                    g09.z(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (cm3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M02 = oo6.M0(2131745152, null);
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.V = M02;
            if (b == 3) {
                dfVar2.X = oo6.M0(2131743537, null);
            } else if (b != 0) {
                dfVar2.X = oo6.M0(2131746740, null);
            } else {
                dfVar2.X = oo6.M0(2131748746, null);
            }
            g09.z(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        dv6 dv6Var = this.O1;
        if (dv6Var.h(j) >= 0) {
            dv6Var.l(dialog.id);
            this.P1.remove(dialog);
            if (view instanceof qb9) {
                ((qb9) view).s(false, true);
            } else if (view instanceof ewa) {
                ((ewa) view).b(false, true);
            }
            S0(1);
        } else {
            TLRPC.User b2 = wp7.w1(this.a).b2(Long.valueOf(dialog.id));
            TLRPC.Chat O03 = wp7.w1(this.a).O0(Long.valueOf(-dialog.id));
            if ((nee.w(b2) && (((m = wp7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !wp7.w1(this.a).m4.f(-b2.id))) || (cm3.y(dialog.id) && (xg2.c0(O03) || (xg2.p0(O03) && xg2.A(this.a, O03, 24))))) {
                this.w2 = dialog;
                this.C1.g1(0, this.j2 - pn9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                jva jvaVar = new jva(this, dialog, atomicReference, view);
                atomicReference.set(new m59((Object) this, (Object) atomicReference, (Object) jvaVar, (Object) dialog, (byte) 24));
                q28 f = q28.f(this.a);
                int i = q28.z5;
                f.a(jvaVar, i);
                ArrayList m2 = wp7.w1(this.a).m4.m(-dialog.id);
                int i2 = this.a;
                if (m2 != null) {
                    jvaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    wp7.w1(i2).m4.p(-dialog.id);
                    an.i3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            dv6Var.k(dialog.id, dialog);
            if (view instanceof qb9) {
                ((qb9) view).s(true, true);
            } else if (view instanceof ewa) {
                ((ewa) view).b(true, true);
            }
            S0(2);
            long j2 = aee.h(this.a).n;
            if (this.F2) {
                uva uvaVar = this.E1;
                dv6 dv6Var2 = uvaVar.e;
                ArrayList arrayList = uvaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) dv6Var2.f(dialog.id);
                if (dialog2 == null) {
                    uvaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                uvaVar.f();
                this.u2 = false;
                hz4 hz4Var = this.s2;
                hz4Var.r.setText("");
                z0(false);
                an.x1(hz4Var.r);
            }
        }
        yva yvaVar = this.G1;
        if (yvaVar == null || (xvaVar = yvaVar.L) == null) {
            return;
        }
        xvaVar.m(0, xvaVar.b());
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
            dv6 dv6Var = this.O1;
            int m = dv6Var.m();
            fva fvaVar = this.l1;
            gva gvaVar = this.m1;
            if (i3 >= m) {
                Editable text = gvaVar.getText();
                u04 u04Var = gvaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = c57.e0(this.a).Z(charSequenceArr, true, true);
                vk2 vk2Var = this.Y1;
                int i4 = (vk2Var == null || !vk2Var.a.q) ? -1 : this.V1;
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i = 0;
                    while (i2 < dv6Var.m()) {
                        long j = dv6Var.j(i2);
                        long Q1 = wp7.w1(this.a).Q1(j);
                        if (Q1 <= 0) {
                            Q1 = cm3.j(wp7.w1(this.a).T2(j));
                        }
                        if (fvaVar.getTag() != null && u04Var.length() > 0 && Q1 > 0) {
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
                    pva pvaVar = this.Q1;
                    ?? r9 = pvaVar != null ? pvaVar.e : 0;
                    if (this.z2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < dv6Var.m()) {
                            long j2 = dv6Var.j(i5);
                            long Q12 = wp7.w1(this.a).Q1(j2);
                            if (Q12 <= 0) {
                                Q12 = cm3.j(wp7.w1(this.a).T2(j2));
                            }
                            int i7 = i2;
                            if (this.z2 != null && fvaVar.getTag() != null && u04Var.length() > 0 && charSequenceArr[i7] != null && Q12 > 0) {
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
                            for (int i9 = 0; i9 < dv6Var.m(); i9++) {
                                long j3 = dv6Var.j(i9);
                                long Q13 = wp7.w1(this.a).Q1(j3);
                                if (Q13 <= 0) {
                                    Q13 = cm3.j(wp7.w1(this.a).T2(j3));
                                }
                                if (fvaVar.getTag() != null && u04Var.length() > 0 && Q13 > 0) {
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
                dl.Z(this.a, arrayList, i, new ege() { // from class: ava
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [bqd] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // ege
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        hh7 hh7Var;
                        gva gvaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        hh7 hh7Var2;
                        voa b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        hh7 hh7Var3;
                        hh7 hh7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        bwa bwaVar = bwa.this;
                        String[] strArr2 = bwaVar.I1;
                        fva fvaVar2 = bwaVar.l1;
                        gva gvaVar3 = bwaVar.m1;
                        HashMap hashMap3 = bwaVar.P1;
                        Long l3 = 0L;
                        dv6 dv6Var2 = bwaVar.O1;
                        ArrayList arrayList4 = bwaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= dv6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = dv6Var2.j(i15);
                                boolean F2 = wp7.w1(bwaVar.a).F2(j7);
                                fva fvaVar3 = fvaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(dv6Var2.f(j7));
                                if (tL_forumTopic2 == null || !F2) {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = cm3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    hh7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    hh7Var3 = new hh7(bwaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (hh7Var3 != null) {
                                    hh7Var3.p = true;
                                }
                                if (fvaVar3.getTag() == null || gvaVar3.a.length() <= 0) {
                                    hh7Var4 = hh7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    hh7Var4 = hh7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    voa b2 = voa.b(charSequence == null ? null : charSequence.toString(), j7, hh7Var4, hh7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    xoa.B(bwaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = xoa.B(bwaVar.a).p0(bwaVar.H1, j7, !bwaVar.C2, false, z10, 0, 0, hh7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (dv6Var2.m() == 1) {
                                    dl.q0(p0, r11, bwaVar.Z1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                fvaVar2 = fvaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) dv6Var2.f(longValue2);
                                dv6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!dv6Var2.i()) {
                                bwaVar.H0(dv6Var2, arrayList2.size(), dv6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(dv6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            pva pvaVar2 = bwaVar.Q1;
                            ?? r12 = pvaVar2 != null ? pvaVar2.e : 0;
                            if (bwaVar.z2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < dv6Var2.m()) {
                                    long j8 = dv6Var2.j(i17);
                                    boolean F22 = wp7.w1(bwaVar.a).F2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(dv6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !F22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = cm3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || F22) {
                                        i13 = i17;
                                        l = l6;
                                        hh7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        hh7Var2 = new hh7(bwaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (bwaVar.z2 != null) {
                                        if (fvaVar2.getTag() != null && gvaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            hh7 hh7Var5 = hh7Var2;
                                            hh7Var2 = hh7Var5;
                                            xoa.B(bwaVar.a).q0(voa.b(charSequenceArr3[0].toString(), j8, null, hh7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = voa.b(null, j8, hh7Var2, hh7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = bwaVar.z2;
                                    } else if (fvaVar2.getTag() == null || gvaVar3.a.length() <= 0) {
                                        b = voa.b(strArr[r12], j8, hh7Var2, hh7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = voa.b(charSequence2 == null ? null : charSequence2.toString(), j8, hh7Var2, hh7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    xoa.B(bwaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < dv6Var2.m()) {
                                    long j9 = dv6Var2.j(i18);
                                    boolean F23 = wp7.w1(bwaVar.a).F2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(dv6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !F23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = cm3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || F23) {
                                        z3 = z14;
                                        c = 0;
                                        hh7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        hh7Var = new hh7(bwaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (fvaVar2.getTag() == null || gvaVar3.a.length() <= 0) {
                                        gvaVar2 = gvaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        voa b3 = voa.b(charSequence3 == null ? null : charSequence3.toString(), j9, hh7Var, hh7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            gvaVar2 = gvaVar3;
                                            longValue = 0;
                                        } else {
                                            gvaVar2 = gvaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        xoa.B(bwaVar.a).q0(b3);
                                    }
                                    hh7 hh7Var6 = hh7Var;
                                    voa b4 = voa.b(strArr2[r12], j9, hh7Var6, hh7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    xoa.B(bwaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    gvaVar3 = gvaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                bwaVar.H0(dv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(dv6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            bwaVar.H0(dv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(dv6Var2.n(i11)), !z2);
                        }
                        rva rvaVar = bwaVar.m2;
                        if (rvaVar != null) {
                            rvaVar.z();
                        }
                        bwaVar.dismiss();
                    }
                });
                return;
            }
            if (dl.h(getContext(), this.a, dv6Var.j(i3), fvaVar.getTag() != null && gvaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void N0(boolean z) {
        fva fvaVar = this.l1;
        byte b = 1;
        if (z == (fvaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        fvaVar.setTag(z ? 1 : null);
        gva gvaVar = this.m1;
        if (gvaVar.getEditText().isFocused()) {
            an.x1(gvaVar.getEditText());
        }
        gvaVar.m(true);
        FrameLayout frameLayout = this.W1;
        fva fvaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            fvaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            fvaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = dme.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = dme.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(fvaVar, (Property<fva, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(fvaVar2, (Property<fva, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(fvaVar2, (Property<fva, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(fvaVar2, (Property<fva, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.M1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.s1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.b2 && z) {
                f = an.M(this.X1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new lva(this, z, b));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        int i = -this.B2;
        this.B2 = i;
        an.F3(i, view, null);
        oz0.H.a();
        String r = j >= 0 ? nee.r(wp7.w1(this.a).b2(Long.valueOf(j))) : "";
        boolean T3 = wp7.w1(this.a).T3();
        bqd bqdVar = this.K0;
        byte b = 1;
        FrameLayout frameLayout = this.u1;
        (T3 ? new w51(frameLayout, bqdVar).Q(R.raw.star_premium_2, 36, an.X2(oo6.a0(null, null, 2131743209, r))) : new w51(frameLayout, bqdVar).K(R.raw.star_premium_2, an.X2(oo6.a0(null, null, 2131743209, r)), oo6.M0(2131743208, null), new xua(this, b))).j();
    }

    public final void P0() {
        kb kbVar;
        fva fvaVar = this.l1;
        if (fvaVar == null) {
            return;
        }
        gva gvaVar = this.m1;
        if (gvaVar == null || !gvaVar.o()) {
            nva nvaVar = this.x2;
            if (nvaVar != null && (kbVar = nvaVar.L) != null && !kbVar.f) {
                Typeface typeface = an.a;
            }
        } else {
            gvaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + an.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        fvaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        if (this.l2) {
            return;
        }
        boolean z = this.F2;
        cva cvaVar = this.z1;
        cva cvaVar2 = this.A1;
        cva cvaVar3 = z ? cvaVar2 : cvaVar;
        if (cvaVar3.getChildCount() > 0) {
            View childAt = cvaVar3.getChildAt(0);
            for (int i = 0; i < cvaVar3.getChildCount(); i++) {
                if (cvaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = cvaVar3.getChildAt(i);
                }
            }
            zm9 zm9Var = (zm9) cvaVar3.J(childAt);
            int top = childAt.getTop() - an.M(8.0f);
            int i2 = (top <= 0 || zm9Var == null || zm9Var.b() != 0) ? 0 : top;
            if (top < 0 || zm9Var == null || zm9Var.b() != 0) {
                this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                J0(true);
                top = i2;
            } else {
                this.E2 = childAt.getTop();
                J0(false);
            }
            pn9 pn9Var = this.y1;
            if (pn9Var.getVisibility() == 0) {
                if (pn9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = pn9Var.getChildAt(0);
                for (int i3 = 0; i3 < pn9Var.getChildCount(); i3++) {
                    if (pn9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = pn9Var.getChildAt(i3);
                    }
                }
                zm9 zm9Var2 = (zm9) pn9Var.J(childAt2);
                int top2 = childAt2.getTop() - an.M(8.0f);
                int i4 = (top2 <= 0 || zm9Var2 == null || zm9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || zm9Var2 == null || zm9Var2.b() != 0) {
                    this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    J0(true);
                    top2 = i4;
                } else {
                    this.E2 = childAt2.getTop();
                    J0(false);
                }
                top = an.Y1(pn9Var.getAlpha(), top, top2);
            }
            int i5 = this.j2;
            if (i5 != top) {
                this.k2 = i5;
                float f = top;
                int i6 = (int) (this.n2 + f);
                this.j2 = i6;
                cvaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.n2 + f);
                this.j2 = i7;
                cvaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.n2);
                this.j2 = i8;
                pn9Var.setTopGlowOffset(i8);
                this.k1.setTranslationY(this.j2 + this.n2);
                this.K1.setTranslationY(this.j2 + this.n2);
                this.b.invalidate();
            }
        }
    }

    public final void R0() {
        j4b j4bVar = this.t1;
        if (j4bVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            j4bVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        dv6 dv6Var = this.O1;
        if (dv6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.l1.getTag();
        gva gvaVar = this.m1;
        if (tag != null && gvaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < dv6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) dv6Var.n(i2)).id;
            long Q1 = wp7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = cm3.j(wp7.w1(this.a).T2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, dv6Var.m());
        boolean z = i != 0;
        io3 io3Var = this.n1;
        io3Var.g(max, z);
        io3Var.i(size, j, i != 0);
        N0(true);
        gvaVar.setPadding(0, 0, Math.max(an.M(84.0f), io3Var.l()), 0);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.r;
        if (i == i3) {
            uva uvaVar = this.E1;
            if (uvaVar != null) {
                uvaVar.E();
            }
            q28.f(this.a).n(this, i3);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        gva gvaVar = this.m1;
        if (gvaVar != null) {
            an.x1(gvaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        q28.f(this.a).n(this, q28.r);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            ab5 ab5Var = this.J2;
            if (ab5Var != null) {
                ab5Var.a(fqd.u0(fqd.X5, this.K0));
            }
            uz0 uz0Var = this.c;
            if (uz0Var != null) {
                boolean z = an.B(fqd.u0(fqd.b5, this.K0)) > 0.721f;
                if (z != this.R2) {
                    this.R2 = z;
                    an.o3(uz0Var, z);
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        gva gvaVar = this.m1;
        if (gvaVar == null || !gvaVar.e) {
            super.onBackPressed();
        } else {
            gvaVar.m(true);
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        hz4 hz4Var = this.s2;
        n7 n7Var = hz4Var.r;
        n7 n7Var2 = hz4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        cva cvaVar = this.z1;
        cva cvaVar2 = this.A1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.G2)) {
            this.u2 = true;
            if (this.w2 == null) {
                an.Y3(cvaVar, false, 0.98f, true, true);
                an.W3(cvaVar2, true);
            }
        } else {
            if (this.w2 == null) {
                an.Y3(cvaVar, true, 0.98f, true, true);
                an.W3(cvaVar2, false);
            }
            z2 = false;
        }
        if (this.F2 != z2 || z) {
            this.F2 = z2;
            yva yvaVar = this.G1;
            yvaVar.f();
            this.E1.f();
            boolean z3 = this.F2;
            int i = this.E2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((vh6) cvaVar2.getLayoutManager()).g1(0, -cvaVar2.getPaddingTop());
                } else {
                    ((vh6) cvaVar2.getLayoutManager()).g1(0, this.E2 - cvaVar2.getPaddingTop());
                }
                yvaVar.E(n7Var2.getText().toString());
                return;
            }
            ph5 ph5Var = this.B1;
            if (i == Integer.MAX_VALUE) {
                ph5Var.g1(0, 0);
            } else {
                ph5Var.g1(0, 0);
            }
        }
    }

    public void I0(View view) {
    }

    public void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public bwa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public bwa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, bqd bqdVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, bqdVar);
    }
}
