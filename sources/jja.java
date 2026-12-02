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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class jja extends yx0 implements kr7 {
    public static final /* synthetic */ int P2 = 0;
    public final pf4 A1;
    public m8 A2;
    public final cja B1;
    public int B2;
    public final hja C1;
    public boolean C2;
    public final gja D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final as3 F2;
    public final byte G1;
    public final d25 G2;
    public final a8b H1;
    public final wl0 H2;
    public final Drawable I1;
    public final wl0 I2;
    public final View[] J1;
    public final wl0 J2;
    public final AnimatorSet[] K1;
    public final xr0 K2;
    public final fl6 L1;
    public final ul0 L2;
    public final HashMap M1;
    public final cm0 M2;
    public final xia N1;
    public final ul0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final qh2 V1;
    public final ov1 W1;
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
    public final mia i1;
    public boolean i2;
    public final oia j1;
    public zia j2;
    public final ij3 k1;
    public float k2;
    public final mia l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final iv8 o1;
    public final ya9 o2;
    public final FrameLayout p1;
    public final ps4 p2;
    public final era q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public uua s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final via u2;
    public final ub9 v1;
    public ArrayList v2;
    public final jia w1;
    public TL_stories.StoryItem w2;
    public final jia x1;
    public kt5 x2;
    public final r85 y1;
    public int y2;
    public final r85 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jja(Context context, ov1 ov1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, atb atbVar) {
        super(1, atbVar, context, true);
        byte b;
        int i;
        float f;
        jia jiaVar;
        jia jiaVar2;
        LinearLayout linearLayout;
        int i2;
        byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new fl6();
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
        this.x2 = kt5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        gl.T(getWindow());
        d25 d = this.V0.d(new dia(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !wja.f()) {
            this.F2 = null;
            wl0 wl0Var = new wl0(d, d, d);
            wl0Var.j = this.V0;
            this.I2 = wl0Var;
            this.H2 = wl0Var;
            this.J2 = wl0Var;
        } else {
            as3 as3Var = new as3(false);
            this.F2 = as3Var;
            this.V0.a(as3Var);
            g25 g25Var = new g25(d);
            g25Var.f = d;
            g25Var.d = as3Var;
            g25Var.e = -2;
            g25 g25Var2 = new g25(d);
            g25Var2.f = d;
            g25Var2.d = as3Var;
            g25Var2.e = -3;
            wl0 wl0Var2 = new wl0(g25Var, g25Var, g25Var);
            this.H2 = wl0Var2;
            wl0Var2.k = true;
            int M = mb6.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
            wl0Var2.d = M;
            wl0Var2.e = M;
            wl0Var2.j = this.V0;
            wl0 wl0Var3 = new wl0(g25Var2, g25Var2, g25Var2);
            this.I2 = wl0Var3;
            wl0Var3.k = true;
            int M2 = gl.M(48.0f);
            wl0Var3.d = M2;
            wl0Var3.e = M2;
            j15 j15Var = this.V0;
            wl0Var3.j = j15Var;
            wl0 wl0Var4 = new wl0(d, d, d);
            this.J2 = wl0Var4;
            wl0Var4.j = j15Var;
        }
        this.H0 = atbVar;
        this.Q1 = z4;
        this.X1 = gl.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new c73(b6);
        }
        d.a(etb.v0(etb.d6, this.H0));
        this.W1 = ov1Var;
        Drawable e = m00.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = etb.h5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(etb.v0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            z77 z77Var = (z77) arrayList.get(0);
            String q = bh3.q(fg7.s1(this.a).b2(z77.B0(z77Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                rw6.v(sb, fg7.s1(this.a).N2, "/", q, "/");
                sb.append(z77Var.e1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && z77Var.z2()) {
                    strArr2[0] = m00.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new gja(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new st(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                z77 z77Var2 = (z77) this.E1.get(i6);
                if (z77Var2.C4()) {
                    this.G1 = (byte) 3;
                } else if (z77Var2.S3()) {
                    byte b7 = z77Var2.Y3() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((z77) arrayList.get(0)).e1();
            tL_channels_exportMessageLink.channel = fg7.s1(this.a).h1(((z77) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new bp7(this, context, (byte) 27));
        }
        via viaVar = new via(this, context);
        this.u2 = viaVar;
        this.b = viaVar;
        viaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new wia(this));
        if (this.Y1 && this.f2[1] != null) {
            xia xiaVar = new xia(this, context);
            this.N1 = xiaVar;
            frameLayout.addView(xiaVar, vxe.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        ps4 ps4Var = new ps4(context, this.H0);
        this.p2 = ps4Var;
        pia piaVar = new pia(this, b2);
        l7 l7Var = ps4Var.r;
        l7Var.addTextChangedListener(piaVar);
        l7Var.setHint(ue6.M0(2131745155, null));
        l7Var.setOnEditorActionListener(new j(this, (byte) 24));
        ps4Var.setCloseButtonOnClickListener(new eia(this, b4));
        frameLayout.addView(ps4Var, vxe.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = etb.j5;
        cub.l(aVar, 5, i8, this.H0);
        cub.l(aVar, 6, etb.q5, this.H0);
        cub.l(aVar, 1, etb.z6, null);
        cub.l(aVar, 3, etb.u8, null);
        aVar.setActionBarMenuOnItemClick(new ms8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, vxe.e(-1, 58, 83));
        ub9 ub9Var = new ub9(context, this.H0);
        this.v1 = ub9Var;
        r85 r85Var = new r85(4);
        this.z1 = r85Var;
        ub9Var.setLayoutManager(r85Var);
        r85Var.O = new kia(this, b3);
        ub9Var.setOnScrollListener(new lia(this, b3));
        hja hjaVar = new hja(this, context);
        this.C1 = hjaVar;
        ub9Var.setAdapter(hjaVar);
        int i9 = etb.A5;
        cub.l(ub9Var, 21, i9, this.H0);
        ub9Var.setVerticalScrollBarEnabled(false);
        ub9Var.setHorizontalScrollBarEnabled(false);
        ub9Var.setOverScrollMode(2);
        ub9Var.setSelectorDrawableColor(0);
        byte b8 = 25;
        ub9Var.setItemSelectorColorProvider(new ew9(b8));
        ub9Var.setPadding(0, 0, 0, gl.M(48.0f));
        ub9Var.setClipToPadding(false);
        byte b9 = 11;
        ub9Var.i(new or1(b9));
        ub9Var.setOnItemClickListener(new ib9(this) { // from class: fia
            public final /* synthetic */ jja b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ib9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b10 = b4;
                TLRPC.Dialog dialog2 = null;
                jja jjaVar = this.b;
                switch (b10) {
                    case 0:
                        ps4 ps4Var2 = jjaVar.p2;
                        HashMap hashMap = jjaVar.M1;
                        fl6 fl6Var = jjaVar.L1;
                        cja cjaVar = jjaVar.B1;
                        hja hjaVar2 = jjaVar.C1;
                        if (hjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = jjaVar.t2;
                            if (dialog3 != null) {
                                fl6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                jjaVar.R0(2);
                                if (jjaVar.C2 || jjaVar.D2) {
                                    if (((TLRPC.Dialog) cjaVar.e.f(dialog3.id)) == null) {
                                        cjaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = cjaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    cjaVar.f();
                                    jjaVar.r2 = false;
                                    ps4Var2.r.setText("");
                                    jjaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < jjaVar.E0().getChildCount(); i11++) {
                                    View childAt = jjaVar.E0().getChildAt(i11);
                                    if (childAt instanceof mja) {
                                        mja mjaVar = (mja) childAt;
                                        if (mjaVar.getCurrentDialog() == jjaVar.t2.id) {
                                            mjaVar.d(null, false, true);
                                            mjaVar.b(true, true);
                                        }
                                    }
                                }
                                jjaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = hjaVar2.E(i10);
                            if (E != null && (dialog = jjaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = fg7.s1(jjaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = jjaVar.t2;
                                fl6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                jjaVar.R0(2);
                                if (jjaVar.C2 || jjaVar.D2) {
                                    if (((TLRPC.Dialog) cjaVar.e.f(dialog4.id)) == null) {
                                        cjaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = cjaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    cjaVar.f();
                                    jjaVar.r2 = false;
                                    ps4Var2.r.setText("");
                                    jjaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < jjaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = jjaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof mja) {
                                        mja mjaVar2 = (mja) childAt2;
                                        if (mjaVar2.getCurrentDialog() == jjaVar.t2.id) {
                                            mjaVar2.d(E, B2, true);
                                            mjaVar2.b(true, true);
                                        }
                                    }
                                }
                                jjaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = jjaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                jjaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            gja gjaVar = jjaVar.D1;
                            jja jjaVar2 = gjaVar.L;
                            int i14 = gjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = gjaVar.d.size();
                                    ArrayList arrayList5 = gjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((yia) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = gjaVar.e.d;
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
                                    jjaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < jjaVar2.v2.size()) {
                                    TLObject tLObject2 = ((wm3) jjaVar2.v2.get(i16)).a;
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
        ub9Var.setVisibility(8);
        this.b.addView(ub9Var, vxe.e(-1, -1, 51));
        jia jiaVar3 = new jia(this, context, this.H0, b4);
        this.w1 = jiaVar3;
        jiaVar3.setSelectorDrawableColor(0);
        jiaVar3.setItemSelectorColorProvider(new ew9(b8));
        jiaVar3.setPadding(0, 0, 0, gl.M(48.0f));
        jiaVar3.setClipToPadding(false);
        getContext();
        r85 r85Var2 = new r85(4);
        this.y1 = r85Var2;
        jiaVar3.setLayoutManager(r85Var2);
        this.K2 = new xr0(this, b9);
        r85Var2.O = new kia(this, b4);
        jiaVar3.setHorizontalScrollBarEnabled(false);
        jiaVar3.setVerticalScrollBarEnabled(false);
        jiaVar3.setOverScrollMode(2);
        jiaVar3.i(new or1(b));
        this.b.addView(jiaVar3, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        cja cjaVar = new cja(this, context);
        this.B1 = cjaVar;
        jiaVar3.setAdapter(cjaVar);
        cub.l(jiaVar3, 21, i9, this.H0);
        final byte b10 = 1;
        jiaVar3.setOnItemClickListener(new ib9(this) { // from class: fia
            public final /* synthetic */ jja b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ib9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b10;
                TLRPC.Dialog dialog2 = null;
                jja jjaVar = this.b;
                switch (b102) {
                    case 0:
                        ps4 ps4Var2 = jjaVar.p2;
                        HashMap hashMap = jjaVar.M1;
                        fl6 fl6Var = jjaVar.L1;
                        cja cjaVar2 = jjaVar.B1;
                        hja hjaVar2 = jjaVar.C1;
                        if (hjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = jjaVar.t2;
                            if (dialog3 != null) {
                                fl6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                jjaVar.R0(2);
                                if (jjaVar.C2 || jjaVar.D2) {
                                    if (((TLRPC.Dialog) cjaVar2.e.f(dialog3.id)) == null) {
                                        cjaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = cjaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    cjaVar2.f();
                                    jjaVar.r2 = false;
                                    ps4Var2.r.setText("");
                                    jjaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < jjaVar.E0().getChildCount(); i11++) {
                                    View childAt = jjaVar.E0().getChildAt(i11);
                                    if (childAt instanceof mja) {
                                        mja mjaVar = (mja) childAt;
                                        if (mjaVar.getCurrentDialog() == jjaVar.t2.id) {
                                            mjaVar.d(null, false, true);
                                            mjaVar.b(true, true);
                                        }
                                    }
                                }
                                jjaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = hjaVar2.E(i10);
                            if (E != null && (dialog = jjaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = fg7.s1(jjaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = jjaVar.t2;
                                fl6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                jjaVar.R0(2);
                                if (jjaVar.C2 || jjaVar.D2) {
                                    if (((TLRPC.Dialog) cjaVar2.e.f(dialog4.id)) == null) {
                                        cjaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = cjaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    cjaVar2.f();
                                    jjaVar.r2 = false;
                                    ps4Var2.r.setText("");
                                    jjaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < jjaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = jjaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof mja) {
                                        mja mjaVar2 = (mja) childAt2;
                                        if (mjaVar2.getCurrentDialog() == jjaVar.t2.id) {
                                            mjaVar2.d(E, B2, true);
                                            mjaVar2.b(true, true);
                                        }
                                    }
                                }
                                jjaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = jjaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                jjaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            gja gjaVar = jjaVar.D1;
                            jja jjaVar2 = gjaVar.L;
                            int i14 = gjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = gjaVar.d.size();
                                    ArrayList arrayList5 = gjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((yia) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = gjaVar.e.d;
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
                                    jjaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < jjaVar2.v2.size()) {
                                    TLObject tLObject2 = ((wm3) jjaVar2.v2.get(i16)).a;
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
        jiaVar3.setOnScrollListener(new lia(this, b4));
        this.V0.b(jiaVar3);
        jia jiaVar4 = new jia(this, context, this.H0, b10);
        this.x1 = jiaVar4;
        jiaVar4.setItemSelectorColorProvider(new ew9(b8));
        jiaVar4.setSelectorDrawableColor(0);
        jiaVar4.setPadding(0, 0, 0, gl.M(48.0f));
        jiaVar4.setClipToPadding(false);
        getContext();
        pf4 pf4Var = new pf4(4, 0, jiaVar4);
        this.A1 = pf4Var;
        jiaVar4.setLayoutManager(pf4Var);
        byte b11 = 1;
        pf4Var.O = new kia(this, b11);
        jiaVar4.setOnItemClickListener(new ib9(this) { // from class: fia
            public final /* synthetic */ jja b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ib9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b3;
                TLRPC.Dialog dialog2 = null;
                jja jjaVar = this.b;
                switch (b102) {
                    case 0:
                        ps4 ps4Var2 = jjaVar.p2;
                        HashMap hashMap = jjaVar.M1;
                        fl6 fl6Var = jjaVar.L1;
                        cja cjaVar2 = jjaVar.B1;
                        hja hjaVar2 = jjaVar.C1;
                        if (hjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = jjaVar.t2;
                            if (dialog3 != null) {
                                fl6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                jjaVar.R0(2);
                                if (jjaVar.C2 || jjaVar.D2) {
                                    if (((TLRPC.Dialog) cjaVar2.e.f(dialog3.id)) == null) {
                                        cjaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = cjaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    cjaVar2.f();
                                    jjaVar.r2 = false;
                                    ps4Var2.r.setText("");
                                    jjaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < jjaVar.E0().getChildCount(); i11++) {
                                    View childAt = jjaVar.E0().getChildAt(i11);
                                    if (childAt instanceof mja) {
                                        mja mjaVar = (mja) childAt;
                                        if (mjaVar.getCurrentDialog() == jjaVar.t2.id) {
                                            mjaVar.d(null, false, true);
                                            mjaVar.b(true, true);
                                        }
                                    }
                                }
                                jjaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = hjaVar2.E(i10);
                            if (E != null && (dialog = jjaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = fg7.s1(jjaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = jjaVar.t2;
                                fl6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                jjaVar.R0(2);
                                if (jjaVar.C2 || jjaVar.D2) {
                                    if (((TLRPC.Dialog) cjaVar2.e.f(dialog4.id)) == null) {
                                        cjaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = cjaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    cjaVar2.f();
                                    jjaVar.r2 = false;
                                    ps4Var2.r.setText("");
                                    jjaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < jjaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = jjaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof mja) {
                                        mja mjaVar2 = (mja) childAt2;
                                        if (mjaVar2.getCurrentDialog() == jjaVar.t2.id) {
                                            mjaVar2.d(E, B2, true);
                                            mjaVar2.b(true, true);
                                        }
                                    }
                                }
                                jjaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = jjaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                jjaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            gja gjaVar = jjaVar.D1;
                            jja jjaVar2 = gjaVar.L;
                            int i14 = gjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = gjaVar.d.size();
                                    ArrayList arrayList5 = gjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((yia) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = gjaVar.e.d;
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
                                    jjaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < jjaVar2.v2.size()) {
                                    TLObject tLObject2 = ((wm3) jjaVar2.v2.get(i16)).a;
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
        jiaVar4.setHasFixedSize(true);
        jiaVar4.setItemAnimator(null);
        jiaVar4.setHorizontalScrollBarEnabled(false);
        jiaVar4.setVerticalScrollBarEnabled(false);
        jiaVar4.setOnScrollListener(new lia(this, b11));
        jiaVar4.i(new or1((byte) 13));
        jiaVar4.setAdapter(this.D1);
        cub.l(jiaVar4, 21, i9, this.H0);
        this.o2 = new ya9(jiaVar4, true);
        rm4 rm4Var = new rm4(context, this.H0);
        rm4Var.setViewType(12);
        a8b a8bVar = new a8b(context, rm4Var, 1, this.H0);
        this.H1 = a8bVar;
        a8bVar.addView(rm4Var, 0);
        a8bVar.setAnimateLayoutChange(true);
        a8bVar.e(false, false);
        boolean z5 = this.Y1;
        sua suaVar = a8bVar.d;
        if (z5) {
            cub.X(suaVar, etb.eh, this.H0);
        }
        suaVar.setText(ue6.M0(2131747885, null));
        jiaVar4.setEmptyView(a8bVar);
        jiaVar4.setHideIfEmpty(false);
        jiaVar4.X1 = true;
        jiaVar4.Y1 = false;
        this.b.addView(a8bVar, vxe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(jiaVar4, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        iv8 iv8Var = new iv8((byte) 5, context, this);
        this.o1 = iv8Var;
        this.b.addView(iv8Var, vxe.e(-1, or7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = etb.V5;
        cub.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, vxe.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : or7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, gl.f1(), 83);
        layoutParams2.bottomMargin = gl.M(48.0f);
        this.J1[1] = new View(context);
        cub.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, vxe.d(-1, -1.0f, or7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, vxe.e(-1, -1, or7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                g4f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new cia(this, (byte) 4));
                era eraVar = new era(context);
                this.q1 = eraVar;
                eraVar.setTextSize(15);
                cub.W(eraVar, etb.Kl, this.H0);
                eraVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(eraVar, vxe.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                cub.X(textView, etb.G6, this.H0);
                textView.setText(ue6.M0(2131751724, null).toUpperCase());
                textView.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
                textView.setTypeface(gl.o());
                textView.setGravity(17);
                int i11 = etb.i6;
                rf0 Y = etb.Y(etb.v0(i11, this.H0), 4, 4);
                ytb M3 = cub.M(i11);
                atb atbVar2 = this.H0;
                textView.setBackground(Y);
                jiaVar2 = jiaVar4;
                cub.j(textView, Y, null, M3, atbVar2);
                linearLayout3.addView(textView, vxe.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new cia(this, (byte) 5));
                g4f.a(textView);
                this.b.addView(frameLayout2, vxe.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((z77) this.E1.get(0)).k != null && ((z77) this.E1.get(0)).k.forwards > 0) {
                    final z77 z77Var3 = (z77) this.E1.get(0);
                    if (ae2.N(fg7.s1(this.a).M0(Long.valueOf(-z77.B0(z77Var3.k)))) && !z77.l3(z77Var3.k)) {
                        final byte b12 = 0;
                        linearLayout = nm9.i(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: iia
                            public final /* synthetic */ jja b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b13 = b12;
                                z77 z77Var4 = z77Var3;
                                jja jjaVar = this.b;
                                switch (b13) {
                                    case 0:
                                        e eVar = jjaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            jjaVar.dismiss();
                                            eVar.presentFragment(new ia7(z77Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = jjaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            jjaVar.dismiss();
                                            eVar2.presentFragment(new ia7(z77Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), gl.M(4.0f));
                        rf0 Y2 = etb.Y(etb.v0(i11, this.H0), 6, 6);
                        ytb M4 = cub.M(i11);
                        atb atbVar3 = this.H0;
                        linearLayout.setBackground(Y2);
                        cub.j(linearLayout, Y2, null, M4, atbVar3);
                        g4f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = etb.Ml;
                        cub.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        jiaVar = jiaVar3;
                        linearLayout.addView(imageView, vxe.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        cub.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(ue6.E(z77Var3.k.forwards, ','));
                        linearLayout.addView(textView2, vxe.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, vxe.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, vxe.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                jiaVar = jiaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, vxe.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                jiaVar = jiaVar3;
                jiaVar2 = jiaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, vxe.d(-1, -1.0f, or7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = etb.i6;
                rf0 Y3 = etb.Y(etb.v0(i13, this.H0), 20, 20);
                ytb M5 = cub.M(i13);
                atb atbVar4 = this.H0;
                textView3.setBackground(Y3);
                cub.j(textView3, Y3, null, M5, atbVar4);
                cub.X(textView3, this.Y1 ? etb.gh : etb.n5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                textView3.setTypeface(gl.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(ue6.M0(2131751719, null).toUpperCase());
                } else {
                    textView3.setText(ue6.M0(2131743026, null).toUpperCase());
                }
                textView3.setOnClickListener(new cia(this, (byte) 6));
                frameLayout5.addView(textView3, vxe.e(-1, -1, or7.D1));
                this.b.addView(frameLayout4, vxe.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((z77) this.E1.get(0)).k != null && ((z77) this.E1.get(0)).k.forwards > 0) {
                    final z77 z77Var4 = (z77) this.E1.get(0);
                    if (ae2.N(fg7.s1(this.a).M0(Long.valueOf(-z77.B0(z77Var4.k)))) && !z77.l3(z77Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        rf0 Y4 = etb.Y(etb.v0(this.Y1 ? etb.Vg : i13, this.H0), 20, 20);
                        ytb M6 = cub.M(this.Y1 ? etb.Vg : i13);
                        atb atbVar5 = this.H0;
                        linearLayout4.setBackground(Y4);
                        cub.j(linearLayout4, Y4, null, M6, atbVar5);
                        frameLayout5.addView(linearLayout4, vxe.e(-2, -1, 21));
                        final byte b13 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: iia
                            public final /* synthetic */ jja b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b132 = b13;
                                z77 z77Var42 = z77Var4;
                                jja jjaVar = this.b;
                                switch (b132) {
                                    case 0:
                                        e eVar = jjaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            jjaVar.dismiss();
                                            eVar.presentFragment(new ia7(z77Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = jjaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            jjaVar.dismiss();
                                            eVar2.presentFragment(new ia7(z77Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        cub.s(imageView2, this.Y1 ? etb.gh : etb.n5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, vxe.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(z77Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        cub.X(textView4, this.Y1 ? etb.gh : etb.n5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(gl.o());
                        linearLayout4.addView(textView4, vxe.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            jiaVar = jiaVar3;
            jiaVar2 = jiaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, vxe.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        mia miaVar = new mia(this, context, (byte) 0);
        this.i1 = miaVar;
        miaVar.setWillNotDraw(false);
        miaVar.setAlpha(0.0f);
        miaVar.setVisibility(4);
        this.b.addView(miaVar, vxe.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        miaVar.setOnTouchListener(new q02((byte) 24));
        px0 px0Var = this.c;
        boolean z6 = gl.B(etb.v0(etb.h5, this.H0)) > 0.721f;
        this.O2 = z6;
        gl.k3(px0Var, z6);
        oia oiaVar = new oia(this, context, viaVar, this.H0);
        this.j1 = oiaVar;
        oiaVar.K = true;
        if (this.Y1) {
            fv3 editText = oiaVar.getEditText();
            int i14 = etb.eh;
            editText.setTextColor(etb.v0(i14, this.H0));
            oiaVar.getEditText().setCursorColor(etb.v0(i14, this.H0));
        }
        oiaVar.setHint(ue6.M0(2131745177, null));
        oiaVar.v();
        oiaVar.setPadding(0, 0, gl.M(84.0f), 0);
        miaVar.addView(oiaVar, vxe.e(-1, -2, 51));
        miaVar.setClipChildren(false);
        miaVar.setClipToPadding(false);
        oiaVar.setClipChildren(false);
        oiaVar.getEditText().addTextChangedListener(new pia(this, (byte) 0));
        mia miaVar2 = new mia(this, context, (byte) 1);
        this.l1 = miaVar2;
        miaVar2.setFocusable(true);
        miaVar2.setFocusableInTouchMode(true);
        miaVar2.setVisibility(4);
        miaVar2.setScaleX(0.2f);
        miaVar2.setScaleY(0.2f);
        miaVar2.setAlpha(0.0f);
        this.b.addView(miaVar2, vxe.e(or7.u1, 50, 85));
        ij3 ij3Var = new ij3(this, context, this.H0);
        this.k1 = ij3Var;
        int M7 = gl.M(52.0f);
        int M8 = gl.M(38.0f);
        ij3Var.L = M7;
        ij3Var.M = M8;
        float M9 = gl.M(1.0f);
        float M10 = gl.M(6.0f);
        ij3Var.P = M9;
        ij3Var.Q = M10;
        ij3Var.t0 = true;
        miaVar2.addView(ij3Var, vxe.g());
        ij3Var.setOnClickListener(new cia(this, (byte) 0));
        ij3Var.setOnLongClickListener(new xs(this, (byte) 16));
        this.a2.setTextSize(gl.M(12.0f));
        this.a2.setTypeface(gl.o());
        if (num != null) {
            this.S1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.T1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.U1 = linearLayout5;
            linearLayout5.setPadding(gl.M(12.0f), gl.M(f), gl.M(12.0f), gl.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = etb.i6;
            rf0 Y5 = etb.Y(etb.v0(i15, this.H0), 6, 6);
            ytb M11 = cub.M(i15);
            atb atbVar6 = this.H0;
            linearLayout5.setBackground(Y5);
            cub.j(linearLayout5, Y5, null, M11, atbVar6);
            qh2 qh2Var = new qh2(24, this.H0, context);
            this.V1 = qh2Var;
            qh2Var.b(etb.h7, etb.j7, etb.k7);
            qh2Var.setDrawUnchecked(true);
            qh2Var.a(false, false);
            qh2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(qh2Var, vxe.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            cub.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(ue6.Z(2131743220, gl.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, vxe.t(-2, -2, 16, 9, 0, 0, 0));
            g4f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new cia(this, (byte) 1));
            frameLayout8.addView(linearLayout5, vxe.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                cub.h(etb.d7, this.H0, view2);
                frameLayout8.addView(view2, vxe.a(-1.0f, this.Y1 ? 0.66f : 1.0f / gl.p, 55));
            }
            this.b.addView(frameLayout8, vxe.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        cm0 cm0Var = new cm0(this.J2.b(iv8Var, null));
        this.M2 = cm0Var;
        if (wja.f()) {
            mb6.e(262144);
        }
        cm0Var.b(gl.M(72.0f), true);
        ul0 b14 = this.I2.b(this.u2, izd.f(this.H0));
        this.L2 = b14;
        b14.U = true;
        b14.t(gl.M(29.0f), gl.M(29.0f), 0.0f, 0.0f);
        b14.v(gl.M(32.0f));
        b14.S.g = 0.4f;
        b14.o();
        ul0 b15 = this.H2.b(miaVar, izd.f(this.H0));
        this.N2 = b15;
        b15.s(gl.M(22.0f));
        b15.r(gl.M(9.0f));
        miaVar.setPadding(gl.M(9.0f), gl.M(7.0f), gl.M(9.0f), gl.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            ul0 b16 = this.H2.b(frameLayout9, izd.f(this.H0));
            b16.r(gl.M(9.0f));
            b16.s(gl.M(22.0f));
            this.p1.setBackground(b16);
            this.p1.setPadding(gl.M(9.0f), gl.M(9.0f), gl.M(9.0f), gl.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            ul0 b17 = this.H2.b(frameLayout10, izd.f(this.H0));
            b17.r(gl.M(9.0f));
            b17.s(gl.M(22.0f));
            this.T1.setBackground(b17);
            this.T1.setPadding(gl.M(9.0f), gl.M(9.0f), gl.M(9.0f), gl.M(9.0f));
        }
        R0(0);
        yk3.x4(k5.a(this.a));
        if (cjaVar.d.isEmpty()) {
            or7.f(this.a).b(this, or7.r);
        }
        int i16 = this.a;
        byte b18 = 0;
        vi7.a0(i16).a.c(new zs(i16, (int) b18, (Object) new qia(this), (byte) 6));
        nv6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new dia(this, b18);
        gl.R3(1.0f, jiaVar, true, false);
        gl.R3(1.0f, jiaVar2, false, false);
        px0 px0Var2 = this.c;
        dia diaVar = new dia(this, (byte) 1);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(px0Var2, diaVar);
    }

    public static jja B0(Context context, z77 z77Var, String str, boolean z, String str2) {
        return new jja(context, z77Var != null ? nf4.u(z77Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, atb atbVar) {
        int v0 = etb.v0(i, atbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            cub.R(childAt, etb.Y(v0, i4, i3), null, cub.M(i), atbVar);
            i2++;
        }
    }

    @Override // yx0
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
            zia ziaVar = this.j2;
            if ((ziaVar == null || !ziaVar.G()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new q74((byte) 7, z));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final int C0() {
        jia jiaVar = this.w1;
        if (jiaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = jiaVar.getChildAt(0);
        eb9 eb9Var = (eb9) jiaVar.H(childAt);
        if (eb9Var == null) {
            return -1000;
        }
        int paddingTop = jiaVar.getPaddingTop();
        if (eb9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        xia xiaVar = this.N1;
        if (xiaVar != null) {
            str = strArr[xiaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        qh2 qh2Var = this.V1;
        if (qh2Var != null && qh2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", gl.o0(this.S1)).build().toString();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final ub9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    @Override // yx0
    public void F() {
        super.F();
        oia oiaVar = this.j1;
        if (oiaVar != null) {
            oiaVar.q();
        }
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        ub9 ub9Var = this.v1;
        ub9Var.setPivotX(width);
        ub9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        ub9Var.setScaleX(f3);
        ub9Var.setScaleY(f3);
        ub9Var.setAlpha(f);
        ub9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        ps4 ps4Var = this.p2;
        ps4Var.setPivotX(ps4Var.getWidth() / 2.0f);
        ps4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        ps4Var.setScaleX(f6);
        ps4Var.setScaleY(f6);
        ps4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-gl.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(gl.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(gl.M(16.0f) * f5);
        aVar.setAlpha(f);
        ub9Var.getLocationInWindow(iArr);
        float interpolation = q53.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof mja) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < ub9Var.getChildCount(); i2++) {
            View childAt2 = ub9Var.getChildAt(i2);
            if (childAt2 instanceof sja) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((ub9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new tia(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        fja fjaVar;
        if (dialog instanceof bja) {
            H0(view);
            return;
        }
        if (((view instanceof mja) && ((mja) view).G) || ((view instanceof uz8) && ((uz8) view).p0)) {
            N0(dialog.id, view);
            return;
        }
        ub9 ub9Var = this.v1;
        if (ub9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = bh3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (ae2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = fg7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!ae2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = ue6.M0(2131745311, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M03;
                    if (b == 3) {
                        if (ae2.P(10, M0)) {
                            hdVar.U = ue6.M0(2131751041, null);
                        } else {
                            hdVar.U = ue6.M0(2131751042, null);
                        }
                    } else if (b != 2) {
                        hdVar.U = ue6.M0(2131752406, null);
                    } else if (this.e2) {
                        hdVar.U = ue6.M0(2131746301, null);
                    } else if (ae2.P(10, M0)) {
                        hdVar.U = ue6.M0(2131751049, null);
                    } else {
                        hdVar.U = ue6.M0(2131751050, null);
                    }
                    zo8.y(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (bh3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = ue6.M0(2131745311, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M04;
            if (b == 3) {
                hdVar2.U = ue6.M0(2131743730, null);
            } else if (b != 0) {
                hdVar2.U = ue6.M0(2131746890, null);
            } else {
                hdVar2.U = ue6.M0(2131748850, null);
            }
            zo8.y(null, 2131747545, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        fl6 fl6Var = this.L1;
        if (fl6Var.h(j) >= 0) {
            fl6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof uz8) {
                ((uz8) view).x(false, true);
            } else if (view instanceof mja) {
                ((mja) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = fg7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((rgc.w(X1) && (((l = fg7.s1(this.a).h4.l(-X1.id)) != null && !l.isEmpty()) || !fg7.s1(this.a).h4.e(-X1.id))) || (bh3.y(dialog.id) && (ae2.c0(M05) || (ae2.p0(M05) && ae2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - ub9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                ria riaVar = new ria(this, dialog, atomicReference, view);
                atomicReference.set(new eu8((Object) this, (Object) atomicReference, (Object) riaVar, (Object) dialog, (byte) 25));
                or7 f = or7.f(this.a);
                int i = or7.t5;
                f.a(riaVar, i);
                ArrayList l2 = fg7.s1(this.a).h4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    riaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    fg7.s1(i2).h4.o(-dialog.id);
                    gl.e3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            fl6Var.k(dialog.id, dialog);
            if (view instanceof uz8) {
                ((uz8) view).x(true, true);
            } else if (view instanceof mja) {
                ((mja) view).b(true, true);
            }
            R0(2);
            long j2 = dgc.h(this.a).n;
            if (this.C2) {
                cja cjaVar = this.B1;
                fl6 fl6Var2 = cjaVar.e;
                ArrayList arrayList = cjaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) fl6Var2.f(dialog.id);
                if (dialog2 == null) {
                    cjaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                cjaVar.f();
                this.r2 = false;
                ps4 ps4Var = this.p2;
                ps4Var.r.setText("");
                y0(false);
                gl.u1(ps4Var.r);
            }
        }
        gja gjaVar = this.D1;
        if (gjaVar == null || (fjaVar = gjaVar.I) == null) {
            return;
        }
        fjaVar.l(0, fjaVar.b());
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
            fl6 fl6Var = this.L1;
            int m = fl6Var.m();
            mia miaVar = this.i1;
            oia oiaVar = this.j1;
            if (i3 >= m) {
                Editable text = oiaVar.getText();
                mv3 mv3Var = oiaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = nv6.d0(this.a).Y(charSequenceArr, true, true);
                qh2 qh2Var = this.V1;
                int i4 = (qh2Var == null || !qh2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < fl6Var.m()) {
                        long j = fl6Var.j(i2);
                        long M1 = fg7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = bh3.j(fg7.s1(this.a).P2(j));
                        }
                        if (miaVar.getTag() != null && mv3Var.length() > 0 && M1 > 0) {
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
                    xia xiaVar = this.N1;
                    ?? r9 = xiaVar != null ? xiaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < fl6Var.m()) {
                            long j2 = fl6Var.j(i5);
                            long M12 = fg7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = bh3.j(fg7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && miaVar.getTag() != null && mv3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < fl6Var.m(); i9++) {
                                long j3 = fl6Var.j(i9);
                                long M13 = fg7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = bh3.j(fg7.s1(this.a).P2(j3));
                                }
                                if (miaVar.getTag() != null && mv3Var.length() > 0 && M13 > 0) {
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
                ij.Z(this.a, arrayList, i, new vhc() { // from class: hia
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [atb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // vhc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        z77 z77Var;
                        oia oiaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        z77 z77Var2;
                        mca b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        z77 z77Var3;
                        z77 z77Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        jja jjaVar = jja.this;
                        String[] strArr2 = jjaVar.F1;
                        mia miaVar2 = jjaVar.i1;
                        oia oiaVar3 = jjaVar.j1;
                        HashMap hashMap3 = jjaVar.M1;
                        Long l3 = 0L;
                        fl6 fl6Var2 = jjaVar.L1;
                        ArrayList arrayList4 = jjaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= fl6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = fl6Var2.j(i15);
                                boolean B2 = fg7.s1(jjaVar.a).B2(j7);
                                mia miaVar3 = miaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = bh3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    z77Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    z77Var3 = new z77(jjaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (z77Var3 != null) {
                                    z77Var3.p = true;
                                }
                                if (miaVar3.getTag() == null || oiaVar3.a.length() <= 0) {
                                    z77Var4 = z77Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    z77Var4 = z77Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    mca b2 = mca.b(charSequence == null ? null : charSequence.toString(), j7, z77Var4, z77Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    oca.B(jjaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = oca.B(jjaVar.a).p0(jjaVar.E1, j7, !jjaVar.z2, false, z10, 0, 0, z77Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (fl6Var2.m() == 1) {
                                    ij.q0(p0, r11, jjaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                miaVar2 = miaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) fl6Var2.f(longValue2);
                                fl6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!fl6Var2.i()) {
                                jjaVar.G0(fl6Var2, arrayList2.size(), fl6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            xia xiaVar2 = jjaVar.N1;
                            ?? r12 = xiaVar2 != null ? xiaVar2.e : 0;
                            if (jjaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < fl6Var2.m()) {
                                    long j8 = fl6Var2.j(i17);
                                    boolean B22 = fg7.s1(jjaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = bh3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        z77Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        z77Var2 = new z77(jjaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (jjaVar.w2 != null) {
                                        if (miaVar2.getTag() != null && oiaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            z77 z77Var5 = z77Var2;
                                            z77Var2 = z77Var5;
                                            oca.B(jjaVar.a).q0(mca.b(charSequenceArr3[0].toString(), j8, null, z77Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = mca.b(null, j8, z77Var2, z77Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = jjaVar.w2;
                                    } else if (miaVar2.getTag() == null || oiaVar3.a.length() <= 0) {
                                        b = mca.b(strArr[r12], j8, z77Var2, z77Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = mca.b(charSequence2 == null ? null : charSequence2.toString(), j8, z77Var2, z77Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    oca.B(jjaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < fl6Var2.m()) {
                                    long j9 = fl6Var2.j(i18);
                                    boolean B23 = fg7.s1(jjaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = bh3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        z77Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        z77Var = new z77(jjaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (miaVar2.getTag() == null || oiaVar3.a.length() <= 0) {
                                        oiaVar2 = oiaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        mca b3 = mca.b(charSequence3 == null ? null : charSequence3.toString(), j9, z77Var, z77Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            oiaVar2 = oiaVar3;
                                            longValue = 0;
                                        } else {
                                            oiaVar2 = oiaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        oca.B(jjaVar.a).q0(b3);
                                    }
                                    z77 z77Var6 = z77Var;
                                    mca b4 = mca.b(strArr2[r12], j9, z77Var6, z77Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    oca.B(jjaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    oiaVar3 = oiaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                jjaVar.G0(fl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            jjaVar.G0(fl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(fl6Var2.n(i11)), !z2);
                        }
                        zia ziaVar = jjaVar.j2;
                        if (ziaVar != null) {
                            ziaVar.w();
                        }
                        jjaVar.dismiss();
                    }
                });
                return;
            }
            if (ij.h(getContext(), this.a, fl6Var.j(i3), miaVar.getTag() != null && oiaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // yx0
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
    }

    public final void M0(boolean z) {
        mia miaVar = this.i1;
        byte b = 1;
        if (z == (miaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        miaVar.setTag(z ? 1 : null);
        oia oiaVar = this.j1;
        if (oiaVar.getEditText().isFocused()) {
            gl.u1(oiaVar.getEditText());
        }
        oiaVar.m(true);
        FrameLayout frameLayout = this.T1;
        mia miaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            miaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            miaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = pmc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = pmc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(miaVar, (Property<mia, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(miaVar2, (Property<mia, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(miaVar2, (Property<mia, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(miaVar2, (Property<mia, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.J1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.p1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.Y1 && z) {
                f = gl.M(this.U1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new tia(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        gl.B3(i, view, null);
        jx0.E.a();
        String r = j >= 0 ? rgc.r(fg7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean M3 = fg7.s1(this.a).M3();
        atb atbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (M3 ? new p31(frameLayout, atbVar).Q(R.raw.star_premium_2, 36, gl.T2(ue6.a0(null, null, 2131743402, r))) : new p31(frameLayout, atbVar).K(R.raw.star_premium_2, gl.T2(ue6.a0(null, null, 2131743402, r)), ue6.M0(2131743401, null), new eia(this, b))).j();
    }

    public final void O0() {
        gb gbVar;
        mia miaVar = this.i1;
        if (miaVar == null) {
            return;
        }
        oia oiaVar = this.j1;
        if (oiaVar == null || !oiaVar.o()) {
            via viaVar = this.u2;
            if (viaVar != null && (gbVar = viaVar.I) != null && !gbVar.f) {
                Typeface typeface = gl.a;
            }
        } else {
            oiaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + gl.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        miaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        jia jiaVar = this.w1;
        jia jiaVar2 = this.x1;
        jia jiaVar3 = z ? jiaVar2 : jiaVar;
        if (jiaVar3.getChildCount() > 0) {
            View childAt = jiaVar3.getChildAt(0);
            for (int i = 0; i < jiaVar3.getChildCount(); i++) {
                if (jiaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = jiaVar3.getChildAt(i);
                }
            }
            eb9 eb9Var = (eb9) jiaVar3.H(childAt);
            int top = childAt.getTop() - gl.M(8.0f);
            int i2 = (top <= 0 || eb9Var == null || eb9Var.b() != 0) ? 0 : top;
            if (top < 0 || eb9Var == null || eb9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            ub9 ub9Var = this.v1;
            if (ub9Var.getVisibility() == 0) {
                if (ub9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = ub9Var.getChildAt(0);
                for (int i3 = 0; i3 < ub9Var.getChildCount(); i3++) {
                    if (ub9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = ub9Var.getChildAt(i3);
                    }
                }
                eb9 eb9Var2 = (eb9) ub9Var.H(childAt2);
                int top2 = childAt2.getTop() - gl.M(8.0f);
                int i4 = (top2 <= 0 || eb9Var2 == null || eb9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || eb9Var2 == null || eb9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = gl.V1(ub9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                jiaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                jiaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                ub9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        era eraVar = this.q1;
        if (eraVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            eraVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        fl6 fl6Var = this.L1;
        if (fl6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        oia oiaVar = this.j1;
        if (tag != null && oiaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < fl6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) fl6Var.n(i2)).id;
            long M1 = fg7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = bh3.j(fg7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, fl6Var.m());
        boolean z = i != 0;
        ij3 ij3Var = this.k1;
        ij3Var.g(max, z);
        ij3Var.i(size, j, i != 0);
        M0(true);
        oiaVar.setPadding(0, 0, Math.max(gl.M(84.0f), ij3Var.l()), 0);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.r;
        if (i == i3) {
            cja cjaVar = this.B1;
            if (cjaVar != null) {
                cjaVar.E();
            }
            or7.f(this.a).n(this, i3);
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        oia oiaVar = this.j1;
        if (oiaVar != null) {
            gl.u1(oiaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        or7.f(this.a).n(this, or7.r);
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
            d25 d25Var = this.G2;
            if (d25Var != null) {
                d25Var.a(etb.v0(etb.d6, this.H0));
            }
            px0 px0Var = this.c;
            if (px0Var != null) {
                boolean z = gl.B(etb.v0(etb.h5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    gl.k3(px0Var, z);
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        oia oiaVar = this.j1;
        if (oiaVar == null || !oiaVar.e) {
            super.onBackPressed();
        } else {
            oiaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        ps4 ps4Var = this.p2;
        l7 l7Var = ps4Var.r;
        l7 l7Var2 = ps4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        jia jiaVar = this.w1;
        jia jiaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && l7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                gl.U3(jiaVar, false, 0.98f, true, true);
                gl.S3(jiaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                gl.U3(jiaVar, true, 0.98f, true, true);
                gl.S3(jiaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            gja gjaVar = this.D1;
            gjaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((a86) jiaVar2.getLayoutManager()).g1(0, -jiaVar2.getPaddingTop());
                } else {
                    ((a86) jiaVar2.getLayoutManager()).g1(0, this.B2 - jiaVar2.getPaddingTop());
                }
                gjaVar.E(l7Var2.getText().toString());
                return;
            }
            r85 r85Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                r85Var.g1(0, 0);
            } else {
                r85Var.g1(0, 0);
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
                if ((childAt instanceof mja) && ((mja) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            uua uuaVar = this.s2;
            if (uuaVar != null) {
                uuaVar.d();
            }
            E0().setVisibility(0);
            ps4 ps4Var = this.p2;
            ps4Var.setVisibility(0);
            l7 l7Var = ps4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                l7Var.requestFocus();
                gl.F3(l7Var);
            }
            int[] iArr = new int[2];
            uua uuaVar2 = new uua(new vm4(1000.0f));
            vua vuaVar = new vua(0.0f);
            ov1 ov1Var = this.W1;
            vuaVar.b((ov1Var == null || !ov1Var.b) ? 800.0f : 10.0f);
            vuaVar.a(1.0f);
            uuaVar2.m = vuaVar;
            this.s2 = uuaVar2;
            uuaVar2.b(new bia(this, (mja) view, iArr, b));
            this.s2.a(new tw0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public jja(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public jja(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, atb atbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, atbVar);
    }
}
