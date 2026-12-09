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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class nma extends vy0 implements zu7 {
    public static final /* synthetic */ int P2 = 0;
    public final dh4 A1;
    public o8 A2;
    public final fma B1;
    public int B2;
    public final lma C1;
    public boolean C2;
    public final kma D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final et3 F2;
    public final byte G1;
    public final s45 G2;
    public final kbb H1;
    public final sm0 H2;
    public final Drawable I1;
    public final sm0 I2;
    public final View[] J1;
    public final sm0 J2;
    public final AnimatorSet[] K1;
    public final us0 K2;
    public final wn6 L1;
    public final qm0 L2;
    public final HashMap M1;
    public final zm0 M2;
    public final ama N1;
    public final qm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final mi2 V1;
    public final kw1 W1;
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
    public final qla i1;
    public boolean i2;
    public final rla j1;
    public cma j2;
    public final lk3 k1;
    public float k2;
    public final qla l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final uy8 o1;
    public final le9 o2;
    public final FrameLayout p1;
    public final bu4 p2;
    public final qua q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public fya s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final yla u2;
    public final hf9 v1;
    public ArrayList v2;
    public final nla w1;
    public TL_stories.StoryItem w2;
    public final nla x1;
    public yv5 x2;
    public final gb5 y1;
    public int y2;
    public final gb5 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nma(Context context, kw1 kw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, iwb iwbVar) {
        super(1, iwbVar, context, true);
        byte b;
        int i;
        float f;
        nla nlaVar;
        nla nlaVar2;
        LinearLayout linearLayout;
        int i2;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new wn6();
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
        this.x2 = yv5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        bm.T(getWindow());
        s45 d = this.V0.d(new hla(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !bna.f()) {
            this.F2 = null;
            sm0 sm0Var = new sm0(d, d, d);
            sm0Var.j = this.V0;
            this.I2 = sm0Var;
            this.H2 = sm0Var;
            this.J2 = sm0Var;
        } else {
            et3 et3Var = new et3(false);
            this.F2 = et3Var;
            this.V0.a(et3Var);
            v45 v45Var = new v45(d);
            v45Var.f = d;
            v45Var.d = et3Var;
            v45Var.e = -2;
            v45 v45Var2 = new v45(d);
            v45Var2.f = d;
            v45Var2.d = et3Var;
            v45Var2.e = -3;
            sm0 sm0Var2 = new sm0(v45Var, v45Var, v45Var);
            this.H2 = sm0Var2;
            sm0Var2.k = true;
            int M = be6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            sm0Var2.d = M;
            sm0Var2.e = M;
            sm0Var2.j = this.V0;
            sm0 sm0Var3 = new sm0(v45Var2, v45Var2, v45Var2);
            this.I2 = sm0Var3;
            sm0Var3.k = true;
            int M2 = bm.M(48.0f);
            sm0Var3.d = M2;
            sm0Var3.e = M2;
            y35 y35Var = this.V0;
            sm0Var3.j = y35Var;
            sm0 sm0Var4 = new sm0(d, d, d);
            this.J2 = sm0Var4;
            sm0Var4.j = y35Var;
        }
        this.H0 = iwbVar;
        this.Q1 = z4;
        this.X1 = bm.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new f83(b6);
        }
        d.a(nwb.w0(nwb.d6, this.H0));
        this.W1 = kw1Var;
        Drawable e = k10.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = nwb.h5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(nwb.w0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            pa7 pa7Var = (pa7) arrayList.get(0);
            String q = gi3.q(xi7.s1(this.a).b2(pa7.B0(pa7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                j07.u(sb, xi7.s1(this.a).P2, "/", q, "/");
                sb.append(pa7Var.f1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && pa7Var.A2()) {
                    strArr2[0] = k10.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new kma(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new qu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                pa7 pa7Var2 = (pa7) this.E1.get(i6);
                if (pa7Var2.D4()) {
                    this.G1 = (byte) 3;
                } else if (pa7Var2.T3()) {
                    byte b7 = pa7Var2.Z3() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((pa7) arrayList.get(0)).f1();
            tL_channels_exportMessageLink.channel = xi7.s1(this.a).h1(((pa7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new qr7(this, context, (byte) 27));
        }
        yla ylaVar = new yla(this, context);
        this.u2 = ylaVar;
        this.b = ylaVar;
        ylaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new zla(this));
        if (this.Y1 && this.f2[1] != null) {
            ama amaVar = new ama(this, context);
            this.N1 = amaVar;
            frameLayout.addView(amaVar, k1f.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        bu4 bu4Var = new bu4(context, this.H0);
        this.p2 = bu4Var;
        sla slaVar = new sla(this, b2);
        n7 n7Var = bu4Var.r;
        n7Var.addTextChangedListener(slaVar);
        n7Var.setHint(kh6.M0(2131745104, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 24));
        bu4Var.setCloseButtonOnClickListener(new ila(this, b4));
        frameLayout.addView(bu4Var, k1f.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = nwb.j5;
        lxb.l(aVar, 5, i8, this.H0);
        lxb.l(aVar, 6, nwb.q5, this.H0);
        lxb.l(aVar, 1, nwb.z6, null);
        lxb.l(aVar, 3, nwb.u8, null);
        aVar.setActionBarMenuOnItemClick(new vv8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, k1f.e(-1, 58, 83));
        hf9 hf9Var = new hf9(context, this.H0);
        this.v1 = hf9Var;
        gb5 gb5Var = new gb5(4);
        this.z1 = gb5Var;
        hf9Var.setLayoutManager(gb5Var);
        gb5Var.O = new ola(this, b3);
        hf9Var.setOnScrollListener(new pla(this, b3));
        lma lmaVar = new lma(this, context);
        this.C1 = lmaVar;
        hf9Var.setAdapter(lmaVar);
        int i9 = nwb.A5;
        lxb.l(hf9Var, 21, i9, this.H0);
        hf9Var.setVerticalScrollBarEnabled(false);
        hf9Var.setHorizontalScrollBarEnabled(false);
        hf9Var.setOverScrollMode(2);
        hf9Var.setSelectorDrawableColor(0);
        byte b8 = 28;
        hf9Var.setItemSelectorColorProvider(new gx9(b8));
        hf9Var.setPadding(0, 0, 0, bm.M(48.0f));
        hf9Var.setClipToPadding(false);
        hf9Var.i(new ms1(b));
        hf9Var.setOnItemClickListener(new ve9(this) { // from class: jla
            public final /* synthetic */ nma b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ve9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b4;
                TLRPC.Dialog dialog2 = null;
                nma nmaVar = this.b;
                switch (b9) {
                    case 0:
                        bu4 bu4Var2 = nmaVar.p2;
                        HashMap hashMap = nmaVar.M1;
                        wn6 wn6Var = nmaVar.L1;
                        fma fmaVar = nmaVar.B1;
                        lma lmaVar2 = nmaVar.C1;
                        if (lmaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = nmaVar.t2;
                            if (dialog3 != null) {
                                wn6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                nmaVar.R0(2);
                                if (nmaVar.C2 || nmaVar.D2) {
                                    if (((TLRPC.Dialog) fmaVar.e.f(dialog3.id)) == null) {
                                        fmaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = fmaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    fmaVar.f();
                                    nmaVar.r2 = false;
                                    bu4Var2.r.setText("");
                                    nmaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < nmaVar.E0().getChildCount(); i11++) {
                                    View childAt = nmaVar.E0().getChildAt(i11);
                                    if (childAt instanceof qma) {
                                        qma qmaVar = (qma) childAt;
                                        if (qmaVar.getCurrentDialog() == nmaVar.t2.id) {
                                            qmaVar.d(null, false, true);
                                            qmaVar.b(true, true);
                                        }
                                    }
                                }
                                nmaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = lmaVar2.E(i10);
                            if (E != null && (dialog = nmaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = xi7.s1(nmaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = nmaVar.t2;
                                wn6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                nmaVar.R0(2);
                                if (nmaVar.C2 || nmaVar.D2) {
                                    if (((TLRPC.Dialog) fmaVar.e.f(dialog4.id)) == null) {
                                        fmaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = fmaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    fmaVar.f();
                                    nmaVar.r2 = false;
                                    bu4Var2.r.setText("");
                                    nmaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < nmaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = nmaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof qma) {
                                        qma qmaVar2 = (qma) childAt2;
                                        if (qmaVar2.getCurrentDialog() == nmaVar.t2.id) {
                                            qmaVar2.d(E, B2, true);
                                            qmaVar2.b(true, true);
                                        }
                                    }
                                }
                                nmaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = nmaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                nmaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            kma kmaVar = nmaVar.D1;
                            nma nmaVar2 = kmaVar.L;
                            int i14 = kmaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = kmaVar.d.size();
                                    ArrayList arrayList5 = kmaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((bma) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = kmaVar.e.d;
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
                                    nmaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < nmaVar2.v2.size()) {
                                    TLObject tLObject2 = ((yn3) nmaVar2.v2.get(i16)).a;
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
        hf9Var.setVisibility(8);
        this.b.addView(hf9Var, k1f.e(-1, -1, 51));
        nla nlaVar3 = new nla(this, context, this.H0, b4);
        this.w1 = nlaVar3;
        nlaVar3.setSelectorDrawableColor(0);
        nlaVar3.setItemSelectorColorProvider(new gx9(b8));
        nlaVar3.setPadding(0, 0, 0, bm.M(48.0f));
        nlaVar3.setClipToPadding(false);
        getContext();
        gb5 gb5Var2 = new gb5(4);
        this.y1 = gb5Var2;
        nlaVar3.setLayoutManager(gb5Var2);
        this.K2 = new us0(this, (byte) 11);
        gb5Var2.O = new ola(this, b4);
        nlaVar3.setHorizontalScrollBarEnabled(false);
        nlaVar3.setVerticalScrollBarEnabled(false);
        nlaVar3.setOverScrollMode(2);
        nlaVar3.i(new ms1((byte) 13));
        this.b.addView(nlaVar3, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        fma fmaVar = new fma(this, context);
        this.B1 = fmaVar;
        nlaVar3.setAdapter(fmaVar);
        lxb.l(nlaVar3, 21, i9, this.H0);
        nlaVar3.setOnItemClickListener(new ve9(this) { // from class: jla
            public final /* synthetic */ nma b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ve9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b2;
                TLRPC.Dialog dialog2 = null;
                nma nmaVar = this.b;
                switch (b9) {
                    case 0:
                        bu4 bu4Var2 = nmaVar.p2;
                        HashMap hashMap = nmaVar.M1;
                        wn6 wn6Var = nmaVar.L1;
                        fma fmaVar2 = nmaVar.B1;
                        lma lmaVar2 = nmaVar.C1;
                        if (lmaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = nmaVar.t2;
                            if (dialog3 != null) {
                                wn6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                nmaVar.R0(2);
                                if (nmaVar.C2 || nmaVar.D2) {
                                    if (((TLRPC.Dialog) fmaVar2.e.f(dialog3.id)) == null) {
                                        fmaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = fmaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    fmaVar2.f();
                                    nmaVar.r2 = false;
                                    bu4Var2.r.setText("");
                                    nmaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < nmaVar.E0().getChildCount(); i11++) {
                                    View childAt = nmaVar.E0().getChildAt(i11);
                                    if (childAt instanceof qma) {
                                        qma qmaVar = (qma) childAt;
                                        if (qmaVar.getCurrentDialog() == nmaVar.t2.id) {
                                            qmaVar.d(null, false, true);
                                            qmaVar.b(true, true);
                                        }
                                    }
                                }
                                nmaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = lmaVar2.E(i10);
                            if (E != null && (dialog = nmaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = xi7.s1(nmaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = nmaVar.t2;
                                wn6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                nmaVar.R0(2);
                                if (nmaVar.C2 || nmaVar.D2) {
                                    if (((TLRPC.Dialog) fmaVar2.e.f(dialog4.id)) == null) {
                                        fmaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = fmaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    fmaVar2.f();
                                    nmaVar.r2 = false;
                                    bu4Var2.r.setText("");
                                    nmaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < nmaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = nmaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof qma) {
                                        qma qmaVar2 = (qma) childAt2;
                                        if (qmaVar2.getCurrentDialog() == nmaVar.t2.id) {
                                            qmaVar2.d(E, B2, true);
                                            qmaVar2.b(true, true);
                                        }
                                    }
                                }
                                nmaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = nmaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                nmaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            kma kmaVar = nmaVar.D1;
                            nma nmaVar2 = kmaVar.L;
                            int i14 = kmaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = kmaVar.d.size();
                                    ArrayList arrayList5 = kmaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((bma) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = kmaVar.e.d;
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
                                    nmaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < nmaVar2.v2.size()) {
                                    TLObject tLObject2 = ((yn3) nmaVar2.v2.get(i16)).a;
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
        nlaVar3.setOnScrollListener(new pla(this, b4));
        this.V0.b(nlaVar3);
        nla nlaVar4 = new nla(this, context, this.H0, b2);
        this.x1 = nlaVar4;
        nlaVar4.setItemSelectorColorProvider(new gx9(b8));
        nlaVar4.setSelectorDrawableColor(0);
        nlaVar4.setPadding(0, 0, 0, bm.M(48.0f));
        nlaVar4.setClipToPadding(false);
        getContext();
        dh4 dh4Var = new dh4(4, 0, nlaVar4);
        this.A1 = dh4Var;
        nlaVar4.setLayoutManager(dh4Var);
        dh4Var.O = new ola(this, b2);
        nlaVar4.setOnItemClickListener(new ve9(this) { // from class: jla
            public final /* synthetic */ nma b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ve9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b3;
                TLRPC.Dialog dialog2 = null;
                nma nmaVar = this.b;
                switch (b9) {
                    case 0:
                        bu4 bu4Var2 = nmaVar.p2;
                        HashMap hashMap = nmaVar.M1;
                        wn6 wn6Var = nmaVar.L1;
                        fma fmaVar2 = nmaVar.B1;
                        lma lmaVar2 = nmaVar.C1;
                        if (lmaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = nmaVar.t2;
                            if (dialog3 != null) {
                                wn6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                nmaVar.R0(2);
                                if (nmaVar.C2 || nmaVar.D2) {
                                    if (((TLRPC.Dialog) fmaVar2.e.f(dialog3.id)) == null) {
                                        fmaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = fmaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    fmaVar2.f();
                                    nmaVar.r2 = false;
                                    bu4Var2.r.setText("");
                                    nmaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < nmaVar.E0().getChildCount(); i11++) {
                                    View childAt = nmaVar.E0().getChildAt(i11);
                                    if (childAt instanceof qma) {
                                        qma qmaVar = (qma) childAt;
                                        if (qmaVar.getCurrentDialog() == nmaVar.t2.id) {
                                            qmaVar.d(null, false, true);
                                            qmaVar.b(true, true);
                                        }
                                    }
                                }
                                nmaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = lmaVar2.E(i10);
                            if (E != null && (dialog = nmaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = xi7.s1(nmaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = nmaVar.t2;
                                wn6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                nmaVar.R0(2);
                                if (nmaVar.C2 || nmaVar.D2) {
                                    if (((TLRPC.Dialog) fmaVar2.e.f(dialog4.id)) == null) {
                                        fmaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = fmaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    fmaVar2.f();
                                    nmaVar.r2 = false;
                                    bu4Var2.r.setText("");
                                    nmaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < nmaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = nmaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof qma) {
                                        qma qmaVar2 = (qma) childAt2;
                                        if (qmaVar2.getCurrentDialog() == nmaVar.t2.id) {
                                            qmaVar2.d(E, B2, true);
                                            qmaVar2.b(true, true);
                                        }
                                    }
                                }
                                nmaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = nmaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                nmaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            kma kmaVar = nmaVar.D1;
                            nma nmaVar2 = kmaVar.L;
                            int i14 = kmaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = kmaVar.d.size();
                                    ArrayList arrayList5 = kmaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((bma) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = kmaVar.e.d;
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
                                    nmaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < nmaVar2.v2.size()) {
                                    TLObject tLObject2 = ((yn3) nmaVar2.v2.get(i16)).a;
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
        nlaVar4.setHasFixedSize(true);
        nlaVar4.setItemAnimator(null);
        nlaVar4.setHorizontalScrollBarEnabled(false);
        nlaVar4.setVerticalScrollBarEnabled(false);
        nlaVar4.setOnScrollListener(new pla(this, b2));
        nlaVar4.i(new ms1((byte) 14));
        nlaVar4.setAdapter(this.D1);
        lxb.l(nlaVar4, 21, i9, this.H0);
        this.o2 = new le9(nlaVar4, true);
        bo4 bo4Var = new bo4(context, this.H0);
        bo4Var.setViewType(12);
        kbb kbbVar = new kbb(context, bo4Var, 1, this.H0);
        this.H1 = kbbVar;
        kbbVar.addView(bo4Var, 0);
        kbbVar.setAnimateLayoutChange(true);
        kbbVar.e(false, false);
        boolean z5 = this.Y1;
        dya dyaVar = kbbVar.d;
        if (z5) {
            lxb.X(dyaVar, nwb.ch, this.H0);
        }
        dyaVar.setText(kh6.M0(2131747837, null));
        nlaVar4.setEmptyView(kbbVar);
        nlaVar4.setHideIfEmpty(false);
        nlaVar4.X1 = true;
        nlaVar4.Y1 = false;
        this.b.addView(kbbVar, k1f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(nlaVar4, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        uy8 uy8Var = new uy8((byte) 6, context, this);
        this.o1 = uy8Var;
        this.b.addView(uy8Var, k1f.e(-1, dv7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 51);
        layoutParams.topMargin = bm.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = nwb.V5;
        lxb.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, k1f.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : dv7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, bm.h1(), 83);
        layoutParams2.bottomMargin = bm.M(48.0f);
        this.J1[1] = new View(context);
        lxb.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, k1f.d(-1, -1.0f, dv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, k1f.e(-1, -1, dv7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                w7f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new gla(this, (byte) 4));
                qua quaVar = new qua(context);
                this.q1 = quaVar;
                quaVar.setTextSize(15);
                lxb.W(quaVar, nwb.Il, this.H0);
                quaVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(quaVar, k1f.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                lxb.X(textView, nwb.G6, this.H0);
                textView.setText(kh6.M0(2131751725, null).toUpperCase());
                textView.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                int i11 = nwb.i6;
                pg0 Y = nwb.Y(nwb.w0(i11, this.H0), 4, 4);
                hxb M3 = lxb.M(i11);
                iwb iwbVar2 = this.H0;
                textView.setBackground(Y);
                nlaVar2 = nlaVar4;
                lxb.j(textView, Y, null, M3, iwbVar2);
                linearLayout3.addView(textView, k1f.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new gla(this, (byte) 5));
                w7f.a(textView);
                this.b.addView(frameLayout2, k1f.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((pa7) this.E1.get(0)).k != null && ((pa7) this.E1.get(0)).k.forwards > 0) {
                    final pa7 pa7Var3 = (pa7) this.E1.get(0);
                    if (we2.N(xi7.s1(this.a).M0(Long.valueOf(-pa7.B0(pa7Var3.k)))) && !pa7.m3(pa7Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = op9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: mla
                            public final /* synthetic */ nma b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                pa7 pa7Var4 = pa7Var3;
                                nma nmaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = nmaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            nmaVar.dismiss();
                                            eVar.presentFragment(new zc7(pa7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = nmaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            nmaVar.dismiss();
                                            eVar2.presentFragment(new zc7(pa7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), bm.M(4.0f));
                        pg0 Y2 = nwb.Y(nwb.w0(i11, this.H0), 6, 6);
                        hxb M4 = lxb.M(i11);
                        iwb iwbVar3 = this.H0;
                        linearLayout.setBackground(Y2);
                        lxb.j(linearLayout, Y2, null, M4, iwbVar3);
                        w7f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = nwb.Kl;
                        lxb.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        nlaVar = nlaVar3;
                        linearLayout.addView(imageView, k1f.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        lxb.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(kh6.E(pa7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, k1f.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, k1f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, k1f.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                nlaVar = nlaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, k1f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                nlaVar = nlaVar3;
                nlaVar2 = nlaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, k1f.d(-1, -1.0f, dv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = nwb.i6;
                pg0 Y3 = nwb.Y(nwb.w0(i13, this.H0), 20, 20);
                hxb M5 = lxb.M(i13);
                iwb iwbVar4 = this.H0;
                textView3.setBackground(Y3);
                lxb.j(textView3, Y3, null, M5, iwbVar4);
                lxb.X(textView3, this.Y1 ? nwb.eh : nwb.n5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                textView3.setTypeface(bm.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(kh6.M0(2131751720, null).toUpperCase());
                } else {
                    textView3.setText(kh6.M0(2131742972, null).toUpperCase());
                }
                textView3.setOnClickListener(new gla(this, (byte) 6));
                frameLayout5.addView(textView3, k1f.e(-1, -1, dv7.D1));
                this.b.addView(frameLayout4, k1f.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((pa7) this.E1.get(0)).k != null && ((pa7) this.E1.get(0)).k.forwards > 0) {
                    final pa7 pa7Var4 = (pa7) this.E1.get(0);
                    if (we2.N(xi7.s1(this.a).M0(Long.valueOf(-pa7.B0(pa7Var4.k)))) && !pa7.m3(pa7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        pg0 Y4 = nwb.Y(nwb.w0(this.Y1 ? nwb.Tg : i13, this.H0), 20, 20);
                        hxb M6 = lxb.M(this.Y1 ? nwb.Tg : i13);
                        iwb iwbVar5 = this.H0;
                        linearLayout4.setBackground(Y4);
                        lxb.j(linearLayout4, Y4, null, M6, iwbVar5);
                        frameLayout5.addView(linearLayout4, k1f.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: mla
                            public final /* synthetic */ nma b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                pa7 pa7Var42 = pa7Var4;
                                nma nmaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = nmaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            nmaVar.dismiss();
                                            eVar.presentFragment(new zc7(pa7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = nmaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            nmaVar.dismiss();
                                            eVar2.presentFragment(new zc7(pa7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        lxb.s(imageView2, this.Y1 ? nwb.eh : nwb.n5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, k1f.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(pa7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        lxb.X(textView4, this.Y1 ? nwb.eh : nwb.n5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(bm.o());
                        linearLayout4.addView(textView4, k1f.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            nlaVar = nlaVar3;
            nlaVar2 = nlaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, k1f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        qla qlaVar = new qla(this, context, (byte) 0);
        this.i1 = qlaVar;
        qlaVar.setWillNotDraw(false);
        qlaVar.setAlpha(0.0f);
        qlaVar.setVisibility(4);
        this.b.addView(qlaVar, k1f.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        qlaVar.setOnTouchListener(new m12((byte) 24));
        my0 my0Var = this.c;
        boolean z6 = bm.B(nwb.w0(nwb.h5, this.H0)) > 0.721f;
        this.O2 = z6;
        bm.m3(my0Var, z6);
        rla rlaVar = new rla(this, context, ylaVar, this.H0);
        this.j1 = rlaVar;
        rlaVar.K = true;
        if (this.Y1) {
            jw3 editText = rlaVar.getEditText();
            int i14 = nwb.ch;
            editText.setTextColor(nwb.w0(i14, this.H0));
            rlaVar.getEditText().setCursorColor(nwb.w0(i14, this.H0));
        }
        rlaVar.setHint(kh6.M0(2131745126, null));
        rlaVar.v();
        rlaVar.setPadding(0, 0, bm.M(84.0f), 0);
        qlaVar.addView(rlaVar, k1f.e(-1, -2, 51));
        qlaVar.setClipChildren(false);
        qlaVar.setClipToPadding(false);
        rlaVar.setClipChildren(false);
        rlaVar.getEditText().addTextChangedListener(new sla(this, (byte) 0));
        qla qlaVar2 = new qla(this, context, (byte) 1);
        this.l1 = qlaVar2;
        qlaVar2.setFocusable(true);
        qlaVar2.setFocusableInTouchMode(true);
        qlaVar2.setVisibility(4);
        qlaVar2.setScaleX(0.2f);
        qlaVar2.setScaleY(0.2f);
        qlaVar2.setAlpha(0.0f);
        this.b.addView(qlaVar2, k1f.e(dv7.u1, 50, 85));
        lk3 lk3Var = new lk3(this, context, this.H0);
        this.k1 = lk3Var;
        int M7 = bm.M(52.0f);
        int M8 = bm.M(38.0f);
        lk3Var.L = M7;
        lk3Var.M = M8;
        float M9 = bm.M(1.0f);
        float M10 = bm.M(6.0f);
        lk3Var.P = M9;
        lk3Var.Q = M10;
        lk3Var.t0 = true;
        qlaVar2.addView(lk3Var, k1f.g());
        lk3Var.setOnClickListener(new gla(this, (byte) 0));
        lk3Var.setOnLongClickListener(new xt(this, (byte) 16));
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
            int i15 = nwb.i6;
            pg0 Y5 = nwb.Y(nwb.w0(i15, this.H0), 6, 6);
            hxb M11 = lxb.M(i15);
            iwb iwbVar6 = this.H0;
            linearLayout5.setBackground(Y5);
            lxb.j(linearLayout5, Y5, null, M11, iwbVar6);
            mi2 mi2Var = new mi2(24, this.H0, context);
            this.V1 = mi2Var;
            mi2Var.b(nwb.h7, nwb.j7, nwb.k7);
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(false, false);
            mi2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(mi2Var, k1f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            lxb.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(kh6.Z(2131743166, bm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, k1f.t(-2, -2, 16, 9, 0, 0, 0));
            w7f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new gla(this, (byte) 1));
            frameLayout8.addView(linearLayout5, k1f.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                lxb.h(nwb.d7, this.H0, view2);
                frameLayout8.addView(view2, k1f.a(-1.0f, this.Y1 ? 0.66f : 1.0f / bm.p, 55));
            }
            this.b.addView(frameLayout8, k1f.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        zm0 zm0Var = new zm0(this.J2.b(uy8Var, null));
        this.M2 = zm0Var;
        if (bna.f()) {
            be6.e(262144);
        }
        zm0Var.b(bm.M(72.0f), true);
        qm0 b11 = this.I2.b(this.u2, v2e.f(this.H0));
        this.L2 = b11;
        b11.V = true;
        b11.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        b11.v(bm.M(32.0f));
        b11.T.g = 0.4f;
        b11.o();
        qm0 b12 = this.H2.b(qlaVar, v2e.f(this.H0));
        this.N2 = b12;
        b12.s(bm.M(22.0f));
        b12.r(bm.M(9.0f));
        qlaVar.setPadding(bm.M(9.0f), bm.M(7.0f), bm.M(9.0f), bm.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            qm0 b13 = this.H2.b(frameLayout9, v2e.f(this.H0));
            b13.r(bm.M(9.0f));
            b13.s(bm.M(22.0f));
            this.p1.setBackground(b13);
            this.p1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            qm0 b14 = this.H2.b(frameLayout10, v2e.f(this.H0));
            b14.r(bm.M(9.0f));
            b14.s(bm.M(22.0f));
            this.T1.setBackground(b14);
            this.T1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        R0(0);
        bm3.x4(k5.a(this.a));
        if (fmaVar.d.isEmpty()) {
            dv7.f(this.a).b(this, dv7.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        ml7.a0(i16).a.b(new zt(i16, (int) b15, (Object) new tla(this), (byte) 6));
        dy6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new hla(this, b15);
        bm.T3(1.0f, nlaVar, true, false);
        bm.T3(1.0f, nlaVar2, false, false);
        my0 my0Var2 = this.c;
        hla hlaVar = new hla(this, (byte) 1);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(my0Var2, hlaVar);
    }

    public static nma B0(Context context, pa7 pa7Var, String str, boolean z, String str2) {
        return new nma(context, pa7Var != null ? bh4.t(pa7Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, iwb iwbVar) {
        int w0 = nwb.w0(i, iwbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            lxb.R(childAt, nwb.Y(w0, i4, i3), null, lxb.M(i), iwbVar);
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
            cma cmaVar = this.j2;
            if ((cmaVar == null || !cmaVar.F()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new t84((byte) 7, z));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final int C0() {
        nla nlaVar = this.w1;
        if (nlaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = nlaVar.getChildAt(0);
        re9 re9Var = (re9) nlaVar.H(childAt);
        if (re9Var == null) {
            return -1000;
        }
        int paddingTop = nlaVar.getPaddingTop();
        if (re9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        ama amaVar = this.N1;
        if (amaVar != null) {
            str = strArr[amaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        mi2 mi2Var = this.V1;
        if (mi2Var != null && mi2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", bm.o0(this.S1)).build().toString();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final hf9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    @Override // vy0
    public void F() {
        super.F();
        rla rlaVar = this.j1;
        if (rlaVar != null) {
            rlaVar.q();
        }
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        hf9 hf9Var = this.v1;
        hf9Var.setPivotX(width);
        hf9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        hf9Var.setScaleX(f3);
        hf9Var.setScaleY(f3);
        hf9Var.setAlpha(f);
        hf9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        bu4 bu4Var = this.p2;
        bu4Var.setPivotX(bu4Var.getWidth() / 2.0f);
        bu4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        bu4Var.setScaleX(f6);
        bu4Var.setScaleY(f6);
        bu4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-bm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.setAlpha(f);
        hf9Var.getLocationInWindow(iArr);
        float interpolation = t63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof qma) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < hf9Var.getChildCount(); i2++) {
            View childAt2 = hf9Var.getChildAt(i2);
            if (childAt2 instanceof wma) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((hf9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new wla(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        jma jmaVar;
        if (dialog instanceof ema) {
            H0(view);
            return;
        }
        if (((view instanceof qma) && ((qma) view).G) || ((view instanceof m39) && ((m39) view).o0)) {
            N0(dialog.id, view);
            return;
        }
        hf9 hf9Var = this.v1;
        if (hf9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = gi3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (we2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = xi7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!we2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = kh6.M0(2131745260, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M03;
                    if (b == 3) {
                        if (we2.P(10, M0)) {
                            deVar.U = kh6.M0(2131751042, null);
                        } else {
                            deVar.U = kh6.M0(2131751043, null);
                        }
                    } else if (b != 2) {
                        deVar.U = kh6.M0(2131752407, null);
                    } else if (this.e2) {
                        deVar.U = kh6.M0(2131746253, null);
                    } else if (we2.P(10, M0)) {
                        deVar.U = kh6.M0(2131751050, null);
                    } else {
                        deVar.U = kh6.M0(2131751051, null);
                    }
                    js8.y(null, 2131747497, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (gi3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = kh6.M0(2131745260, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M04;
            if (b == 3) {
                deVar2.U = kh6.M0(2131743676, null);
            } else if (b != 0) {
                deVar2.U = kh6.M0(2131746842, null);
            } else {
                deVar2.U = kh6.M0(2131748842, null);
            }
            js8.y(null, 2131747497, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        wn6 wn6Var = this.L1;
        if (wn6Var.h(j) >= 0) {
            wn6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof m39) {
                ((m39) view).w(false, true);
            } else if (view instanceof qma) {
                ((qma) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = xi7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = xi7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((bkc.w(X1) && (((l = xi7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !xi7.s1(this.a).j4.e(-X1.id))) || (gi3.y(dialog.id) && (we2.c0(M05) || (we2.p0(M05) && we2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - hf9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                ula ulaVar = new ula(this, dialog, atomicReference, view);
                atomicReference.set(new nx8((Object) this, (Object) atomicReference, (Object) ulaVar, (Object) dialog, (byte) 25));
                dv7 f = dv7.f(this.a);
                int i = dv7.v5;
                f.a(ulaVar, i);
                ArrayList l2 = xi7.s1(this.a).j4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    ulaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    xi7.s1(i2).j4.o(-dialog.id);
                    bm.g3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            wn6Var.k(dialog.id, dialog);
            if (view instanceof m39) {
                ((m39) view).w(true, true);
            } else if (view instanceof qma) {
                ((qma) view).b(true, true);
            }
            R0(2);
            long j2 = njc.h(this.a).n;
            if (this.C2) {
                fma fmaVar = this.B1;
                wn6 wn6Var2 = fmaVar.e;
                ArrayList arrayList = fmaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) wn6Var2.f(dialog.id);
                if (dialog2 == null) {
                    fmaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                fmaVar.f();
                this.r2 = false;
                bu4 bu4Var = this.p2;
                bu4Var.r.setText("");
                y0(false);
                bm.w1(bu4Var.r);
            }
        }
        kma kmaVar = this.D1;
        if (kmaVar == null || (jmaVar = kmaVar.I) == null) {
            return;
        }
        jmaVar.m(0, jmaVar.b());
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
            wn6 wn6Var = this.L1;
            int m = wn6Var.m();
            qla qlaVar = this.i1;
            rla rlaVar = this.j1;
            if (i3 >= m) {
                Editable text = rlaVar.getText();
                rw3 rw3Var = rlaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = dy6.d0(this.a).Y(charSequenceArr, true, true);
                mi2 mi2Var = this.V1;
                int i4 = (mi2Var == null || !mi2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < wn6Var.m()) {
                        long j = wn6Var.j(i2);
                        long M1 = xi7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = gi3.j(xi7.s1(this.a).P2(j));
                        }
                        if (qlaVar.getTag() != null && rw3Var.length() > 0 && M1 > 0) {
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
                    ama amaVar = this.N1;
                    ?? r9 = amaVar != null ? amaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < wn6Var.m()) {
                            long j2 = wn6Var.j(i5);
                            long M12 = xi7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = gi3.j(xi7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && qlaVar.getTag() != null && rw3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < wn6Var.m(); i9++) {
                                long j3 = wn6Var.j(i9);
                                long M13 = xi7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = gi3.j(xi7.s1(this.a).P2(j3));
                                }
                                if (qlaVar.getTag() != null && rw3Var.length() > 0 && M13 > 0) {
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
                dk.Z(this.a, arrayList, i, new glc() { // from class: lla
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [iwb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // glc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        pa7 pa7Var;
                        rla rlaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        pa7 pa7Var2;
                        ofa b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        pa7 pa7Var3;
                        pa7 pa7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        nma nmaVar = nma.this;
                        String[] strArr2 = nmaVar.F1;
                        qla qlaVar2 = nmaVar.i1;
                        rla rlaVar3 = nmaVar.j1;
                        HashMap hashMap3 = nmaVar.M1;
                        Long l3 = 0L;
                        wn6 wn6Var2 = nmaVar.L1;
                        ArrayList arrayList4 = nmaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= wn6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = wn6Var2.j(i15);
                                boolean B2 = xi7.s1(nmaVar.a).B2(j7);
                                qla qlaVar3 = qlaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = gi3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    pa7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    pa7Var3 = new pa7(nmaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (pa7Var3 != null) {
                                    pa7Var3.p = true;
                                }
                                if (qlaVar3.getTag() == null || rlaVar3.a.length() <= 0) {
                                    pa7Var4 = pa7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    pa7Var4 = pa7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    ofa b2 = ofa.b(charSequence == null ? null : charSequence.toString(), j7, pa7Var4, pa7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    qfa.B(nmaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = qfa.B(nmaVar.a).p0(nmaVar.E1, j7, !nmaVar.z2, false, z10, 0, 0, pa7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (wn6Var2.m() == 1) {
                                    dk.q0(p0, r11, nmaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                qlaVar2 = qlaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) wn6Var2.f(longValue2);
                                wn6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!wn6Var2.i()) {
                                nmaVar.G0(wn6Var2, arrayList2.size(), wn6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            ama amaVar2 = nmaVar.N1;
                            ?? r12 = amaVar2 != null ? amaVar2.e : 0;
                            if (nmaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < wn6Var2.m()) {
                                    long j8 = wn6Var2.j(i17);
                                    boolean B22 = xi7.s1(nmaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = gi3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        pa7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        pa7Var2 = new pa7(nmaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (nmaVar.w2 != null) {
                                        if (qlaVar2.getTag() != null && rlaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            pa7 pa7Var5 = pa7Var2;
                                            pa7Var2 = pa7Var5;
                                            qfa.B(nmaVar.a).q0(ofa.b(charSequenceArr3[0].toString(), j8, null, pa7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = ofa.b(null, j8, pa7Var2, pa7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = nmaVar.w2;
                                    } else if (qlaVar2.getTag() == null || rlaVar3.a.length() <= 0) {
                                        b = ofa.b(strArr[r12], j8, pa7Var2, pa7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = ofa.b(charSequence2 == null ? null : charSequence2.toString(), j8, pa7Var2, pa7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    qfa.B(nmaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < wn6Var2.m()) {
                                    long j9 = wn6Var2.j(i18);
                                    boolean B23 = xi7.s1(nmaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = gi3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        pa7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        pa7Var = new pa7(nmaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (qlaVar2.getTag() == null || rlaVar3.a.length() <= 0) {
                                        rlaVar2 = rlaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        ofa b3 = ofa.b(charSequence3 == null ? null : charSequence3.toString(), j9, pa7Var, pa7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            rlaVar2 = rlaVar3;
                                            longValue = 0;
                                        } else {
                                            rlaVar2 = rlaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        qfa.B(nmaVar.a).q0(b3);
                                    }
                                    pa7 pa7Var6 = pa7Var;
                                    ofa b4 = ofa.b(strArr2[r12], j9, pa7Var6, pa7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    qfa.B(nmaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    rlaVar3 = rlaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                nmaVar.G0(wn6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            nmaVar.G0(wn6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(wn6Var2.n(i11)), !z2);
                        }
                        cma cmaVar = nmaVar.j2;
                        if (cmaVar != null) {
                            cmaVar.s();
                        }
                        nmaVar.dismiss();
                    }
                });
                return;
            }
            if (dk.h(getContext(), this.a, wn6Var.j(i3), qlaVar.getTag() != null && rlaVar.a.length() > 0)) {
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
        qla qlaVar = this.i1;
        byte b = 1;
        if (z == (qlaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        qlaVar.setTag(z ? 1 : null);
        rla rlaVar = this.j1;
        if (rlaVar.getEditText().isFocused()) {
            bm.w1(rlaVar.getEditText());
        }
        rlaVar.m(true);
        FrameLayout frameLayout = this.T1;
        qla qlaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            qlaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            qlaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = aqc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = aqc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(qlaVar, (Property<qla, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(qlaVar2, (Property<qla, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(qlaVar2, (Property<qla, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(qlaVar2, (Property<qla, Float>) property, z ? 1.0f : 0.0f));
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
        this.u1.addListener(new wla(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        bm.D3(i, view, null);
        gy0.E.a();
        String r = j >= 0 ? bkc.r(xi7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean N3 = xi7.s1(this.a).N3();
        iwb iwbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (N3 ? new m41(frameLayout, iwbVar).Q(R.raw.star_premium_2, 36, bm.V2(kh6.a0(null, null, 2131743348, r))) : new m41(frameLayout, iwbVar).K(R.raw.star_premium_2, bm.V2(kh6.a0(null, null, 2131743348, r)), kh6.M0(2131743347, null), new ila(this, b))).j();
    }

    public final void O0() {
        kb kbVar;
        qla qlaVar = this.i1;
        if (qlaVar == null) {
            return;
        }
        rla rlaVar = this.j1;
        if (rlaVar == null || !rlaVar.o()) {
            yla ylaVar = this.u2;
            if (ylaVar != null && (kbVar = ylaVar.I) != null && !kbVar.f) {
                Typeface typeface = bm.a;
            }
        } else {
            rlaVar.getEmojiPaddingShown();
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
        qlaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        nla nlaVar = this.w1;
        nla nlaVar2 = this.x1;
        nla nlaVar3 = z ? nlaVar2 : nlaVar;
        if (nlaVar3.getChildCount() > 0) {
            View childAt = nlaVar3.getChildAt(0);
            for (int i = 0; i < nlaVar3.getChildCount(); i++) {
                if (nlaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = nlaVar3.getChildAt(i);
                }
            }
            re9 re9Var = (re9) nlaVar3.H(childAt);
            int top = childAt.getTop() - bm.M(8.0f);
            int i2 = (top <= 0 || re9Var == null || re9Var.b() != 0) ? 0 : top;
            if (top < 0 || re9Var == null || re9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            hf9 hf9Var = this.v1;
            if (hf9Var.getVisibility() == 0) {
                if (hf9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = hf9Var.getChildAt(0);
                for (int i3 = 0; i3 < hf9Var.getChildCount(); i3++) {
                    if (hf9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = hf9Var.getChildAt(i3);
                    }
                }
                re9 re9Var2 = (re9) hf9Var.H(childAt2);
                int top2 = childAt2.getTop() - bm.M(8.0f);
                int i4 = (top2 <= 0 || re9Var2 == null || re9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || re9Var2 == null || re9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = bm.X1(hf9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                nlaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                nlaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                hf9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        qua quaVar = this.q1;
        if (quaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            quaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        wn6 wn6Var = this.L1;
        if (wn6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        rla rlaVar = this.j1;
        if (tag != null && rlaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < wn6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) wn6Var.n(i2)).id;
            long M1 = xi7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = gi3.j(xi7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, wn6Var.m());
        boolean z = i != 0;
        lk3 lk3Var = this.k1;
        lk3Var.g(max, z);
        lk3Var.i(size, j, i != 0);
        M0(true);
        rlaVar.setPadding(0, 0, Math.max(bm.M(84.0f), lk3Var.l()), 0);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.r;
        if (i == i3) {
            fma fmaVar = this.B1;
            if (fmaVar != null) {
                fmaVar.E();
            }
            dv7.f(this.a).n(this, i3);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        rla rlaVar = this.j1;
        if (rlaVar != null) {
            bm.w1(rlaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        dv7.f(this.a).n(this, dv7.r);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            s45 s45Var = this.G2;
            if (s45Var != null) {
                s45Var.a(nwb.w0(nwb.d6, this.H0));
            }
            my0 my0Var = this.c;
            if (my0Var != null) {
                boolean z = bm.B(nwb.w0(nwb.h5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    bm.m3(my0Var, z);
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        rla rlaVar = this.j1;
        if (rlaVar == null || !rlaVar.e) {
            super.onBackPressed();
        } else {
            rlaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        bu4 bu4Var = this.p2;
        n7 n7Var = bu4Var.r;
        n7 n7Var2 = bu4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        nla nlaVar = this.w1;
        nla nlaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                bm.W3(nlaVar, false, 0.98f, true, true);
                bm.U3(nlaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                bm.W3(nlaVar, true, 0.98f, true, true);
                bm.U3(nlaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            kma kmaVar = this.D1;
            kmaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((ra6) nlaVar2.getLayoutManager()).g1(0, -nlaVar2.getPaddingTop());
                } else {
                    ((ra6) nlaVar2.getLayoutManager()).g1(0, this.B2 - nlaVar2.getPaddingTop());
                }
                kmaVar.E(n7Var2.getText().toString());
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
                if ((childAt instanceof qma) && ((qma) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            fya fyaVar = this.s2;
            if (fyaVar != null) {
                fyaVar.d();
            }
            E0().setVisibility(0);
            bu4 bu4Var = this.p2;
            bu4Var.setVisibility(0);
            n7 n7Var = bu4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                bm.H3(n7Var);
            }
            int[] iArr = new int[2];
            fya fyaVar2 = new fya(new fo4(1000.0f));
            gya gyaVar = new gya(0.0f);
            kw1 kw1Var = this.W1;
            gyaVar.b((kw1Var == null || !kw1Var.b) ? 800.0f : 10.0f);
            gyaVar.a(1.0f);
            fyaVar2.m = gyaVar;
            this.s2 = fyaVar2;
            fyaVar2.b(new fla(this, (qma) view, iArr, b));
            this.s2.a(new qx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public nma(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public nma(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, iwb iwbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, iwbVar);
    }
}
