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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class ija extends yx0 implements jr7 {
    public static final /* synthetic */ int P2 = 0;
    public final qf4 A1;
    public m8 A2;
    public final bja B1;
    public int B2;
    public final gja C1;
    public boolean C2;
    public final fja D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final bs3 F2;
    public final byte G1;
    public final e25 G2;
    public final z7b H1;
    public final wl0 H2;
    public final Drawable I1;
    public final wl0 I2;
    public final View[] J1;
    public final wl0 J2;
    public final AnimatorSet[] K1;
    public final xr0 K2;
    public final gl6 L1;
    public final ul0 L2;
    public final HashMap M1;
    public final cm0 M2;
    public final wia N1;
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
    public final lia i1;
    public boolean i2;
    public final nia j1;
    public yia j2;
    public final ij3 k1;
    public float k2;
    public final lia l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final hv8 o1;
    public final xa9 o2;
    public final FrameLayout p1;
    public final qs4 p2;
    public final dra q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public tua s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final uia u2;
    public final tb9 v1;
    public ArrayList v2;
    public final iia w1;
    public TL_stories.StoryItem w2;
    public final iia x1;
    public lt5 x2;
    public final s85 y1;
    public int y2;
    public final s85 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ija(Context context, ov1 ov1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, ysb ysbVar) {
        super(1, ysbVar, context, true);
        byte b;
        int i;
        float f;
        iia iiaVar;
        iia iiaVar2;
        LinearLayout linearLayout;
        int i2;
        byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new gl6();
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
        this.x2 = lt5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        gl.T(getWindow());
        e25 d = this.V0.d(new cia(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !vja.f()) {
            this.F2 = null;
            wl0 wl0Var = new wl0(d, d, d);
            wl0Var.j = this.V0;
            this.I2 = wl0Var;
            this.H2 = wl0Var;
            this.J2 = wl0Var;
        } else {
            bs3 bs3Var = new bs3(false);
            this.F2 = bs3Var;
            this.V0.a(bs3Var);
            h25 h25Var = new h25(d);
            h25Var.f = d;
            h25Var.d = bs3Var;
            h25Var.e = -2;
            h25 h25Var2 = new h25(d);
            h25Var2.f = d;
            h25Var2.d = bs3Var;
            h25Var2.e = -3;
            wl0 wl0Var2 = new wl0(h25Var, h25Var, h25Var);
            this.H2 = wl0Var2;
            wl0Var2.k = true;
            int M = mb6.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
            wl0Var2.d = M;
            wl0Var2.e = M;
            wl0Var2.j = this.V0;
            wl0 wl0Var3 = new wl0(h25Var2, h25Var2, h25Var2);
            this.I2 = wl0Var3;
            wl0Var3.k = true;
            int M2 = gl.M(48.0f);
            wl0Var3.d = M2;
            wl0Var3.e = M2;
            k15 k15Var = this.V0;
            wl0Var3.j = k15Var;
            wl0 wl0Var4 = new wl0(d, d, d);
            this.J2 = wl0Var4;
            wl0Var4.j = k15Var;
        }
        this.H0 = ysbVar;
        this.Q1 = z4;
        this.X1 = gl.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new c73(b6);
        }
        d.a(ctb.v0(ctb.d6, this.H0));
        this.W1 = ov1Var;
        Drawable e = m00.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = ctb.h5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(ctb.v0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            a87 a87Var = (a87) arrayList.get(0);
            String q = bh3.q(fg7.s1(this.a).b2(a87.B0(a87Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                sw6.v(sb, fg7.s1(this.a).N2, "/", q, "/");
                sb.append(a87Var.e1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && a87Var.z2()) {
                    strArr2[0] = m00.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new fja(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new st(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                a87 a87Var2 = (a87) this.E1.get(i6);
                if (a87Var2.C4()) {
                    this.G1 = (byte) 3;
                } else if (a87Var2.S3()) {
                    byte b7 = a87Var2.Y3() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((a87) arrayList.get(0)).e1();
            tL_channels_exportMessageLink.channel = fg7.s1(this.a).h1(((a87) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new bp7(this, context, (byte) 27));
        }
        uia uiaVar = new uia(this, context);
        this.u2 = uiaVar;
        this.b = uiaVar;
        uiaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new via(this));
        if (this.Y1 && this.f2[1] != null) {
            wia wiaVar = new wia(this, context);
            this.N1 = wiaVar;
            frameLayout.addView(wiaVar, uxe.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        qs4 qs4Var = new qs4(context, this.H0);
        this.p2 = qs4Var;
        oia oiaVar = new oia(this, b2);
        l7 l7Var = qs4Var.r;
        l7Var.addTextChangedListener(oiaVar);
        l7Var.setHint(ve6.M0(2131745160, null));
        l7Var.setOnEditorActionListener(new j(this, (byte) 24));
        qs4Var.setCloseButtonOnClickListener(new dia(this, b4));
        frameLayout.addView(qs4Var, uxe.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = ctb.j5;
        aub.l(aVar, 5, i8, this.H0);
        aub.l(aVar, 6, ctb.q5, this.H0);
        aub.l(aVar, 1, ctb.z6, null);
        aub.l(aVar, 3, ctb.u8, null);
        aVar.setActionBarMenuOnItemClick(new ls8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, uxe.e(-1, 58, 83));
        tb9 tb9Var = new tb9(context, this.H0);
        this.v1 = tb9Var;
        s85 s85Var = new s85(4);
        this.z1 = s85Var;
        tb9Var.setLayoutManager(s85Var);
        s85Var.O = new jia(this, b3);
        tb9Var.setOnScrollListener(new kia(this, b3));
        gja gjaVar = new gja(this, context);
        this.C1 = gjaVar;
        tb9Var.setAdapter(gjaVar);
        int i9 = ctb.A5;
        aub.l(tb9Var, 21, i9, this.H0);
        tb9Var.setVerticalScrollBarEnabled(false);
        tb9Var.setHorizontalScrollBarEnabled(false);
        tb9Var.setOverScrollMode(2);
        tb9Var.setSelectorDrawableColor(0);
        byte b8 = 25;
        tb9Var.setItemSelectorColorProvider(new dw9(b8));
        tb9Var.setPadding(0, 0, 0, gl.M(48.0f));
        tb9Var.setClipToPadding(false);
        byte b9 = 11;
        tb9Var.i(new or1(b9));
        tb9Var.setOnItemClickListener(new hb9(this) { // from class: eia
            public final /* synthetic */ ija b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // hb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b10 = b4;
                TLRPC.Dialog dialog2 = null;
                ija ijaVar = this.b;
                switch (b10) {
                    case 0:
                        qs4 qs4Var2 = ijaVar.p2;
                        HashMap hashMap = ijaVar.M1;
                        gl6 gl6Var = ijaVar.L1;
                        bja bjaVar = ijaVar.B1;
                        gja gjaVar2 = ijaVar.C1;
                        if (gjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = ijaVar.t2;
                            if (dialog3 != null) {
                                gl6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                ijaVar.R0(2);
                                if (ijaVar.C2 || ijaVar.D2) {
                                    if (((TLRPC.Dialog) bjaVar.e.f(dialog3.id)) == null) {
                                        bjaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = bjaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    bjaVar.f();
                                    ijaVar.r2 = false;
                                    qs4Var2.r.setText("");
                                    ijaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < ijaVar.E0().getChildCount(); i11++) {
                                    View childAt = ijaVar.E0().getChildAt(i11);
                                    if (childAt instanceof lja) {
                                        lja ljaVar = (lja) childAt;
                                        if (ljaVar.getCurrentDialog() == ijaVar.t2.id) {
                                            ljaVar.d(null, false, true);
                                            ljaVar.b(true, true);
                                        }
                                    }
                                }
                                ijaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = gjaVar2.E(i10);
                            if (E != null && (dialog = ijaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = fg7.s1(ijaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = ijaVar.t2;
                                gl6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                ijaVar.R0(2);
                                if (ijaVar.C2 || ijaVar.D2) {
                                    if (((TLRPC.Dialog) bjaVar.e.f(dialog4.id)) == null) {
                                        bjaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = bjaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    bjaVar.f();
                                    ijaVar.r2 = false;
                                    qs4Var2.r.setText("");
                                    ijaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < ijaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = ijaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof lja) {
                                        lja ljaVar2 = (lja) childAt2;
                                        if (ljaVar2.getCurrentDialog() == ijaVar.t2.id) {
                                            ljaVar2.d(E, B2, true);
                                            ljaVar2.b(true, true);
                                        }
                                    }
                                }
                                ijaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = ijaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                ijaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            fja fjaVar = ijaVar.D1;
                            ija ijaVar2 = fjaVar.L;
                            int i14 = fjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = fjaVar.d.size();
                                    ArrayList arrayList5 = fjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((xia) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = fjaVar.e.d;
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
                                    ijaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < ijaVar2.v2.size()) {
                                    TLObject tLObject2 = ((xm3) ijaVar2.v2.get(i16)).a;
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
        tb9Var.setVisibility(8);
        this.b.addView(tb9Var, uxe.e(-1, -1, 51));
        iia iiaVar3 = new iia(this, context, this.H0, b4);
        this.w1 = iiaVar3;
        iiaVar3.setSelectorDrawableColor(0);
        iiaVar3.setItemSelectorColorProvider(new dw9(b8));
        iiaVar3.setPadding(0, 0, 0, gl.M(48.0f));
        iiaVar3.setClipToPadding(false);
        getContext();
        s85 s85Var2 = new s85(4);
        this.y1 = s85Var2;
        iiaVar3.setLayoutManager(s85Var2);
        this.K2 = new xr0(this, b9);
        s85Var2.O = new jia(this, b4);
        iiaVar3.setHorizontalScrollBarEnabled(false);
        iiaVar3.setVerticalScrollBarEnabled(false);
        iiaVar3.setOverScrollMode(2);
        iiaVar3.i(new or1(b));
        this.b.addView(iiaVar3, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        bja bjaVar = new bja(this, context);
        this.B1 = bjaVar;
        iiaVar3.setAdapter(bjaVar);
        aub.l(iiaVar3, 21, i9, this.H0);
        final byte b10 = 1;
        iiaVar3.setOnItemClickListener(new hb9(this) { // from class: eia
            public final /* synthetic */ ija b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // hb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b10;
                TLRPC.Dialog dialog2 = null;
                ija ijaVar = this.b;
                switch (b102) {
                    case 0:
                        qs4 qs4Var2 = ijaVar.p2;
                        HashMap hashMap = ijaVar.M1;
                        gl6 gl6Var = ijaVar.L1;
                        bja bjaVar2 = ijaVar.B1;
                        gja gjaVar2 = ijaVar.C1;
                        if (gjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = ijaVar.t2;
                            if (dialog3 != null) {
                                gl6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                ijaVar.R0(2);
                                if (ijaVar.C2 || ijaVar.D2) {
                                    if (((TLRPC.Dialog) bjaVar2.e.f(dialog3.id)) == null) {
                                        bjaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = bjaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    bjaVar2.f();
                                    ijaVar.r2 = false;
                                    qs4Var2.r.setText("");
                                    ijaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < ijaVar.E0().getChildCount(); i11++) {
                                    View childAt = ijaVar.E0().getChildAt(i11);
                                    if (childAt instanceof lja) {
                                        lja ljaVar = (lja) childAt;
                                        if (ljaVar.getCurrentDialog() == ijaVar.t2.id) {
                                            ljaVar.d(null, false, true);
                                            ljaVar.b(true, true);
                                        }
                                    }
                                }
                                ijaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = gjaVar2.E(i10);
                            if (E != null && (dialog = ijaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = fg7.s1(ijaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = ijaVar.t2;
                                gl6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                ijaVar.R0(2);
                                if (ijaVar.C2 || ijaVar.D2) {
                                    if (((TLRPC.Dialog) bjaVar2.e.f(dialog4.id)) == null) {
                                        bjaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = bjaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    bjaVar2.f();
                                    ijaVar.r2 = false;
                                    qs4Var2.r.setText("");
                                    ijaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < ijaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = ijaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof lja) {
                                        lja ljaVar2 = (lja) childAt2;
                                        if (ljaVar2.getCurrentDialog() == ijaVar.t2.id) {
                                            ljaVar2.d(E, B2, true);
                                            ljaVar2.b(true, true);
                                        }
                                    }
                                }
                                ijaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = ijaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                ijaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            fja fjaVar = ijaVar.D1;
                            ija ijaVar2 = fjaVar.L;
                            int i14 = fjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = fjaVar.d.size();
                                    ArrayList arrayList5 = fjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((xia) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = fjaVar.e.d;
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
                                    ijaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < ijaVar2.v2.size()) {
                                    TLObject tLObject2 = ((xm3) ijaVar2.v2.get(i16)).a;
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
        iiaVar3.setOnScrollListener(new kia(this, b4));
        this.V0.b(iiaVar3);
        iia iiaVar4 = new iia(this, context, this.H0, b10);
        this.x1 = iiaVar4;
        iiaVar4.setItemSelectorColorProvider(new dw9(b8));
        iiaVar4.setSelectorDrawableColor(0);
        iiaVar4.setPadding(0, 0, 0, gl.M(48.0f));
        iiaVar4.setClipToPadding(false);
        getContext();
        qf4 qf4Var = new qf4(4, 0, iiaVar4);
        this.A1 = qf4Var;
        iiaVar4.setLayoutManager(qf4Var);
        byte b11 = 1;
        qf4Var.O = new jia(this, b11);
        iiaVar4.setOnItemClickListener(new hb9(this) { // from class: eia
            public final /* synthetic */ ija b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // hb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b3;
                TLRPC.Dialog dialog2 = null;
                ija ijaVar = this.b;
                switch (b102) {
                    case 0:
                        qs4 qs4Var2 = ijaVar.p2;
                        HashMap hashMap = ijaVar.M1;
                        gl6 gl6Var = ijaVar.L1;
                        bja bjaVar2 = ijaVar.B1;
                        gja gjaVar2 = ijaVar.C1;
                        if (gjaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = ijaVar.t2;
                            if (dialog3 != null) {
                                gl6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                ijaVar.R0(2);
                                if (ijaVar.C2 || ijaVar.D2) {
                                    if (((TLRPC.Dialog) bjaVar2.e.f(dialog3.id)) == null) {
                                        bjaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = bjaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    bjaVar2.f();
                                    ijaVar.r2 = false;
                                    qs4Var2.r.setText("");
                                    ijaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < ijaVar.E0().getChildCount(); i11++) {
                                    View childAt = ijaVar.E0().getChildAt(i11);
                                    if (childAt instanceof lja) {
                                        lja ljaVar = (lja) childAt;
                                        if (ljaVar.getCurrentDialog() == ijaVar.t2.id) {
                                            ljaVar.d(null, false, true);
                                            ljaVar.b(true, true);
                                        }
                                    }
                                }
                                ijaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = gjaVar2.E(i10);
                            if (E != null && (dialog = ijaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = fg7.s1(ijaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = ijaVar.t2;
                                gl6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                ijaVar.R0(2);
                                if (ijaVar.C2 || ijaVar.D2) {
                                    if (((TLRPC.Dialog) bjaVar2.e.f(dialog4.id)) == null) {
                                        bjaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = bjaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    bjaVar2.f();
                                    ijaVar.r2 = false;
                                    qs4Var2.r.setText("");
                                    ijaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < ijaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = ijaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof lja) {
                                        lja ljaVar2 = (lja) childAt2;
                                        if (ljaVar2.getCurrentDialog() == ijaVar.t2.id) {
                                            ljaVar2.d(E, B2, true);
                                            ljaVar2.b(true, true);
                                        }
                                    }
                                }
                                ijaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = ijaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                ijaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            fja fjaVar = ijaVar.D1;
                            ija ijaVar2 = fjaVar.L;
                            int i14 = fjaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = fjaVar.d.size();
                                    ArrayList arrayList5 = fjaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((xia) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = fjaVar.e.d;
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
                                    ijaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < ijaVar2.v2.size()) {
                                    TLObject tLObject2 = ((xm3) ijaVar2.v2.get(i16)).a;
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
        iiaVar4.setHasFixedSize(true);
        iiaVar4.setItemAnimator(null);
        iiaVar4.setHorizontalScrollBarEnabled(false);
        iiaVar4.setVerticalScrollBarEnabled(false);
        iiaVar4.setOnScrollListener(new kia(this, b11));
        iiaVar4.i(new or1((byte) 13));
        iiaVar4.setAdapter(this.D1);
        aub.l(iiaVar4, 21, i9, this.H0);
        this.o2 = new xa9(iiaVar4, true);
        sm4 sm4Var = new sm4(context, this.H0);
        sm4Var.setViewType(12);
        z7b z7bVar = new z7b(context, sm4Var, 1, this.H0);
        this.H1 = z7bVar;
        z7bVar.addView(sm4Var, 0);
        z7bVar.setAnimateLayoutChange(true);
        z7bVar.e(false, false);
        boolean z5 = this.Y1;
        rua ruaVar = z7bVar.d;
        if (z5) {
            aub.X(ruaVar, ctb.eh, this.H0);
        }
        ruaVar.setText(ve6.M0(2131747890, null));
        iiaVar4.setEmptyView(z7bVar);
        iiaVar4.setHideIfEmpty(false);
        iiaVar4.X1 = true;
        iiaVar4.Y1 = false;
        this.b.addView(z7bVar, uxe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(iiaVar4, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        hv8 hv8Var = new hv8((byte) 5, context, this);
        this.o1 = hv8Var;
        this.b.addView(hv8Var, uxe.e(-1, nr7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, gl.f1(), 51);
        layoutParams.topMargin = gl.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = ctb.V5;
        aub.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, uxe.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : nr7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, gl.f1(), 83);
        layoutParams2.bottomMargin = gl.M(48.0f);
        this.J1[1] = new View(context);
        aub.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, uxe.d(-1, -1.0f, nr7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, uxe.e(-1, -1, nr7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                f4f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new bia(this, (byte) 4));
                dra draVar = new dra(context);
                this.q1 = draVar;
                draVar.setTextSize(15);
                aub.W(draVar, ctb.Kl, this.H0);
                draVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(draVar, uxe.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                aub.X(textView, ctb.G6, this.H0);
                textView.setText(ve6.M0(2131751724, null).toUpperCase());
                textView.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
                textView.setTypeface(gl.o());
                textView.setGravity(17);
                int i11 = ctb.i6;
                rf0 Y = ctb.Y(ctb.v0(i11, this.H0), 4, 4);
                wtb M3 = aub.M(i11);
                ysb ysbVar2 = this.H0;
                textView.setBackground(Y);
                iiaVar2 = iiaVar4;
                aub.j(textView, Y, null, M3, ysbVar2);
                linearLayout3.addView(textView, uxe.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new bia(this, (byte) 5));
                f4f.a(textView);
                this.b.addView(frameLayout2, uxe.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((a87) this.E1.get(0)).k != null && ((a87) this.E1.get(0)).k.forwards > 0) {
                    final a87 a87Var3 = (a87) this.E1.get(0);
                    if (ae2.N(fg7.s1(this.a).M0(Long.valueOf(-a87.B0(a87Var3.k)))) && !a87.l3(a87Var3.k)) {
                        final byte b12 = 0;
                        linearLayout = mm9.i(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: hia
                            public final /* synthetic */ ija b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b13 = b12;
                                a87 a87Var4 = a87Var3;
                                ija ijaVar = this.b;
                                switch (b13) {
                                    case 0:
                                        e eVar = ijaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            ijaVar.dismiss();
                                            eVar.presentFragment(new ja7(a87Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = ijaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            ijaVar.dismiss();
                                            eVar2.presentFragment(new ja7(a87Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), gl.M(4.0f));
                        rf0 Y2 = ctb.Y(ctb.v0(i11, this.H0), 6, 6);
                        wtb M4 = aub.M(i11);
                        ysb ysbVar3 = this.H0;
                        linearLayout.setBackground(Y2);
                        aub.j(linearLayout, Y2, null, M4, ysbVar3);
                        f4f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = ctb.Ml;
                        aub.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        iiaVar = iiaVar3;
                        linearLayout.addView(imageView, uxe.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        aub.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(ve6.E(a87Var3.k.forwards, ','));
                        linearLayout.addView(textView2, uxe.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, uxe.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, uxe.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                iiaVar = iiaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, uxe.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                iiaVar = iiaVar3;
                iiaVar2 = iiaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, uxe.d(-1, -1.0f, nr7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = ctb.i6;
                rf0 Y3 = ctb.Y(ctb.v0(i13, this.H0), 20, 20);
                wtb M5 = aub.M(i13);
                ysb ysbVar4 = this.H0;
                textView3.setBackground(Y3);
                aub.j(textView3, Y3, null, M5, ysbVar4);
                aub.X(textView3, this.Y1 ? ctb.gh : ctb.n5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                textView3.setTypeface(gl.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(ve6.M0(2131751719, null).toUpperCase());
                } else {
                    textView3.setText(ve6.M0(2131743031, null).toUpperCase());
                }
                textView3.setOnClickListener(new bia(this, (byte) 6));
                frameLayout5.addView(textView3, uxe.e(-1, -1, nr7.D1));
                this.b.addView(frameLayout4, uxe.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((a87) this.E1.get(0)).k != null && ((a87) this.E1.get(0)).k.forwards > 0) {
                    final a87 a87Var4 = (a87) this.E1.get(0);
                    if (ae2.N(fg7.s1(this.a).M0(Long.valueOf(-a87.B0(a87Var4.k)))) && !a87.l3(a87Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        rf0 Y4 = ctb.Y(ctb.v0(this.Y1 ? ctb.Vg : i13, this.H0), 20, 20);
                        wtb M6 = aub.M(this.Y1 ? ctb.Vg : i13);
                        ysb ysbVar5 = this.H0;
                        linearLayout4.setBackground(Y4);
                        aub.j(linearLayout4, Y4, null, M6, ysbVar5);
                        frameLayout5.addView(linearLayout4, uxe.e(-2, -1, 21));
                        final byte b13 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: hia
                            public final /* synthetic */ ija b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b132 = b13;
                                a87 a87Var42 = a87Var4;
                                ija ijaVar = this.b;
                                switch (b132) {
                                    case 0:
                                        e eVar = ijaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            ijaVar.dismiss();
                                            eVar.presentFragment(new ja7(a87Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = ijaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            ijaVar.dismiss();
                                            eVar2.presentFragment(new ja7(a87Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        aub.s(imageView2, this.Y1 ? ctb.gh : ctb.n5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, uxe.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(a87Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        aub.X(textView4, this.Y1 ? ctb.gh : ctb.n5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(gl.o());
                        linearLayout4.addView(textView4, uxe.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            iiaVar = iiaVar3;
            iiaVar2 = iiaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, uxe.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        lia liaVar = new lia(this, context, (byte) 0);
        this.i1 = liaVar;
        liaVar.setWillNotDraw(false);
        liaVar.setAlpha(0.0f);
        liaVar.setVisibility(4);
        this.b.addView(liaVar, uxe.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        liaVar.setOnTouchListener(new q02((byte) 24));
        px0 px0Var = this.c;
        boolean z6 = gl.B(ctb.v0(ctb.h5, this.H0)) > 0.721f;
        this.O2 = z6;
        gl.k3(px0Var, z6);
        nia niaVar = new nia(this, context, uiaVar, this.H0);
        this.j1 = niaVar;
        niaVar.K = true;
        if (this.Y1) {
            gv3 editText = niaVar.getEditText();
            int i14 = ctb.eh;
            editText.setTextColor(ctb.v0(i14, this.H0));
            niaVar.getEditText().setCursorColor(ctb.v0(i14, this.H0));
        }
        niaVar.setHint(ve6.M0(2131745182, null));
        niaVar.v();
        niaVar.setPadding(0, 0, gl.M(84.0f), 0);
        liaVar.addView(niaVar, uxe.e(-1, -2, 51));
        liaVar.setClipChildren(false);
        liaVar.setClipToPadding(false);
        niaVar.setClipChildren(false);
        niaVar.getEditText().addTextChangedListener(new oia(this, (byte) 0));
        lia liaVar2 = new lia(this, context, (byte) 1);
        this.l1 = liaVar2;
        liaVar2.setFocusable(true);
        liaVar2.setFocusableInTouchMode(true);
        liaVar2.setVisibility(4);
        liaVar2.setScaleX(0.2f);
        liaVar2.setScaleY(0.2f);
        liaVar2.setAlpha(0.0f);
        this.b.addView(liaVar2, uxe.e(nr7.u1, 50, 85));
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
        liaVar2.addView(ij3Var, uxe.g());
        ij3Var.setOnClickListener(new bia(this, (byte) 0));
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
            int i15 = ctb.i6;
            rf0 Y5 = ctb.Y(ctb.v0(i15, this.H0), 6, 6);
            wtb M11 = aub.M(i15);
            ysb ysbVar6 = this.H0;
            linearLayout5.setBackground(Y5);
            aub.j(linearLayout5, Y5, null, M11, ysbVar6);
            qh2 qh2Var = new qh2(24, this.H0, context);
            this.V1 = qh2Var;
            qh2Var.b(ctb.h7, ctb.j7, ctb.k7);
            qh2Var.setDrawUnchecked(true);
            qh2Var.a(false, false);
            qh2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(qh2Var, uxe.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            aub.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(ve6.Z(2131743225, gl.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, uxe.t(-2, -2, 16, 9, 0, 0, 0));
            f4f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new bia(this, (byte) 1));
            frameLayout8.addView(linearLayout5, uxe.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                aub.h(ctb.d7, this.H0, view2);
                frameLayout8.addView(view2, uxe.a(-1.0f, this.Y1 ? 0.66f : 1.0f / gl.p, 55));
            }
            this.b.addView(frameLayout8, uxe.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        cm0 cm0Var = new cm0(this.J2.b(hv8Var, null));
        this.M2 = cm0Var;
        if (vja.f()) {
            mb6.e(262144);
        }
        cm0Var.b(gl.M(72.0f), true);
        ul0 b14 = this.I2.b(this.u2, hzd.f(this.H0));
        this.L2 = b14;
        b14.U = true;
        b14.t(gl.M(29.0f), gl.M(29.0f), 0.0f, 0.0f);
        b14.v(gl.M(32.0f));
        b14.S.g = 0.4f;
        b14.o();
        ul0 b15 = this.H2.b(liaVar, hzd.f(this.H0));
        this.N2 = b15;
        b15.s(gl.M(22.0f));
        b15.r(gl.M(9.0f));
        liaVar.setPadding(gl.M(9.0f), gl.M(7.0f), gl.M(9.0f), gl.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            ul0 b16 = this.H2.b(frameLayout9, hzd.f(this.H0));
            b16.r(gl.M(9.0f));
            b16.s(gl.M(22.0f));
            this.p1.setBackground(b16);
            this.p1.setPadding(gl.M(9.0f), gl.M(9.0f), gl.M(9.0f), gl.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            ul0 b17 = this.H2.b(frameLayout10, hzd.f(this.H0));
            b17.r(gl.M(9.0f));
            b17.s(gl.M(22.0f));
            this.T1.setBackground(b17);
            this.T1.setPadding(gl.M(9.0f), gl.M(9.0f), gl.M(9.0f), gl.M(9.0f));
        }
        R0(0);
        yk3.w4(k5.a(this.a));
        if (bjaVar.d.isEmpty()) {
            nr7.f(this.a).b(this, nr7.r);
        }
        int i16 = this.a;
        byte b18 = 0;
        vi7.a0(i16).a.c(new zs(i16, (int) b18, (Object) new pia(this), (byte) 6));
        ov6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new cia(this, b18);
        gl.R3(1.0f, iiaVar, true, false);
        gl.R3(1.0f, iiaVar2, false, false);
        px0 px0Var2 = this.c;
        cia ciaVar = new cia(this, (byte) 1);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(px0Var2, ciaVar);
    }

    public static ija B0(Context context, a87 a87Var, String str, boolean z, String str2) {
        return new ija(context, a87Var != null ? of4.u(a87Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, ysb ysbVar) {
        int v0 = ctb.v0(i, ysbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            aub.R(childAt, ctb.Y(v0, i4, i3), null, aub.M(i), ysbVar);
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
            yia yiaVar = this.j2;
            if ((yiaVar == null || !yiaVar.G()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new r74((byte) 7, z));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final int C0() {
        iia iiaVar = this.w1;
        if (iiaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = iiaVar.getChildAt(0);
        db9 db9Var = (db9) iiaVar.H(childAt);
        if (db9Var == null) {
            return -1000;
        }
        int paddingTop = iiaVar.getPaddingTop();
        if (db9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        wia wiaVar = this.N1;
        if (wiaVar != null) {
            str = strArr[wiaVar.e ? 1 : 0];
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
                ae4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final tb9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    @Override // yx0
    public void F() {
        super.F();
        nia niaVar = this.j1;
        if (niaVar != null) {
            niaVar.q();
        }
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        tb9 tb9Var = this.v1;
        tb9Var.setPivotX(width);
        tb9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        tb9Var.setScaleX(f3);
        tb9Var.setScaleY(f3);
        tb9Var.setAlpha(f);
        tb9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        qs4 qs4Var = this.p2;
        qs4Var.setPivotX(qs4Var.getWidth() / 2.0f);
        qs4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        qs4Var.setScaleX(f6);
        qs4Var.setScaleY(f6);
        qs4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-gl.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(gl.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(gl.M(16.0f) * f5);
        aVar.setAlpha(f);
        tb9Var.getLocationInWindow(iArr);
        float interpolation = q53.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof lja) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < tb9Var.getChildCount(); i2++) {
            View childAt2 = tb9Var.getChildAt(i2);
            if (childAt2 instanceof rja) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((tb9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new sia(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        eja ejaVar;
        if (dialog instanceof aja) {
            H0(view);
            return;
        }
        if (((view instanceof lja) && ((lja) view).G) || ((view instanceof tz8) && ((tz8) view).p0)) {
            N0(dialog.id, view);
            return;
        }
        tb9 tb9Var = this.v1;
        if (tb9Var.getVisibility() != 8 || (activity = this.X1) == null) {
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
                    String M03 = ve6.M0(2131745316, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M03;
                    if (b == 3) {
                        if (ae2.P(10, M0)) {
                            hdVar.U = ve6.M0(2131751041, null);
                        } else {
                            hdVar.U = ve6.M0(2131751042, null);
                        }
                    } else if (b != 2) {
                        hdVar.U = ve6.M0(2131752406, null);
                    } else if (this.e2) {
                        hdVar.U = ve6.M0(2131746306, null);
                    } else if (ae2.P(10, M0)) {
                        hdVar.U = ve6.M0(2131751049, null);
                    } else {
                        hdVar.U = ve6.M0(2131751050, null);
                    }
                    yo8.y(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (bh3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = ve6.M0(2131745316, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M04;
            if (b == 3) {
                hdVar2.U = ve6.M0(2131743735, null);
            } else if (b != 0) {
                hdVar2.U = ve6.M0(2131746895, null);
            } else {
                hdVar2.U = ve6.M0(2131748850, null);
            }
            yo8.y(null, 2131747550, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        gl6 gl6Var = this.L1;
        if (gl6Var.h(j) >= 0) {
            gl6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof tz8) {
                ((tz8) view).x(false, true);
            } else if (view instanceof lja) {
                ((lja) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = fg7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((ogc.w(X1) && (((l = fg7.s1(this.a).h4.l(-X1.id)) != null && !l.isEmpty()) || !fg7.s1(this.a).h4.e(-X1.id))) || (bh3.y(dialog.id) && (ae2.c0(M05) || (ae2.p0(M05) && ae2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - tb9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                qia qiaVar = new qia(this, dialog, atomicReference, view);
                atomicReference.set(new du8((Object) this, (Object) atomicReference, (Object) qiaVar, (Object) dialog, (byte) 25));
                nr7 f = nr7.f(this.a);
                int i = nr7.t5;
                f.a(qiaVar, i);
                ArrayList l2 = fg7.s1(this.a).h4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    qiaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    fg7.s1(i2).h4.o(-dialog.id);
                    gl.e3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            gl6Var.k(dialog.id, dialog);
            if (view instanceof tz8) {
                ((tz8) view).x(true, true);
            } else if (view instanceof lja) {
                ((lja) view).b(true, true);
            }
            R0(2);
            long j2 = bgc.h(this.a).n;
            if (this.C2) {
                bja bjaVar = this.B1;
                gl6 gl6Var2 = bjaVar.e;
                ArrayList arrayList = bjaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) gl6Var2.f(dialog.id);
                if (dialog2 == null) {
                    bjaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                bjaVar.f();
                this.r2 = false;
                qs4 qs4Var = this.p2;
                qs4Var.r.setText("");
                y0(false);
                gl.u1(qs4Var.r);
            }
        }
        fja fjaVar = this.D1;
        if (fjaVar == null || (ejaVar = fjaVar.I) == null) {
            return;
        }
        ejaVar.l(0, ejaVar.b());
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
            gl6 gl6Var = this.L1;
            int m = gl6Var.m();
            lia liaVar = this.i1;
            nia niaVar = this.j1;
            if (i3 >= m) {
                Editable text = niaVar.getText();
                nv3 nv3Var = niaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = ov6.d0(this.a).Y(charSequenceArr, true, true);
                qh2 qh2Var = this.V1;
                int i4 = (qh2Var == null || !qh2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < gl6Var.m()) {
                        long j = gl6Var.j(i2);
                        long M1 = fg7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = bh3.j(fg7.s1(this.a).P2(j));
                        }
                        if (liaVar.getTag() != null && nv3Var.length() > 0 && M1 > 0) {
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
                    wia wiaVar = this.N1;
                    ?? r9 = wiaVar != null ? wiaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < gl6Var.m()) {
                            long j2 = gl6Var.j(i5);
                            long M12 = fg7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = bh3.j(fg7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && liaVar.getTag() != null && nv3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < gl6Var.m(); i9++) {
                                long j3 = gl6Var.j(i9);
                                long M13 = fg7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = bh3.j(fg7.s1(this.a).P2(j3));
                                }
                                if (liaVar.getTag() != null && nv3Var.length() > 0 && M13 > 0) {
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
                ij.Z(this.a, arrayList, i, new shc() { // from class: gia
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [ysb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // shc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        a87 a87Var;
                        nia niaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        a87 a87Var2;
                        lca b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        a87 a87Var3;
                        a87 a87Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        ija ijaVar = ija.this;
                        String[] strArr2 = ijaVar.F1;
                        lia liaVar2 = ijaVar.i1;
                        nia niaVar3 = ijaVar.j1;
                        HashMap hashMap3 = ijaVar.M1;
                        Long l3 = 0L;
                        gl6 gl6Var2 = ijaVar.L1;
                        ArrayList arrayList4 = ijaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= gl6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = gl6Var2.j(i15);
                                boolean B2 = fg7.s1(ijaVar.a).B2(j7);
                                lia liaVar3 = liaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(gl6Var2.f(j7));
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
                                    a87Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    a87Var3 = new a87(ijaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (a87Var3 != null) {
                                    a87Var3.p = true;
                                }
                                if (liaVar3.getTag() == null || niaVar3.a.length() <= 0) {
                                    a87Var4 = a87Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    a87Var4 = a87Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    lca b2 = lca.b(charSequence == null ? null : charSequence.toString(), j7, a87Var4, a87Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    nca.B(ijaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = nca.B(ijaVar.a).p0(ijaVar.E1, j7, !ijaVar.z2, false, z10, 0, 0, a87Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (gl6Var2.m() == 1) {
                                    ij.q0(p0, r11, ijaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                liaVar2 = liaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) gl6Var2.f(longValue2);
                                gl6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!gl6Var2.i()) {
                                ijaVar.G0(gl6Var2, arrayList2.size(), gl6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(gl6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            wia wiaVar2 = ijaVar.N1;
                            ?? r12 = wiaVar2 != null ? wiaVar2.e : 0;
                            if (ijaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < gl6Var2.m()) {
                                    long j8 = gl6Var2.j(i17);
                                    boolean B22 = fg7.s1(ijaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(gl6Var2.f(j8));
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
                                        a87Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        a87Var2 = new a87(ijaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (ijaVar.w2 != null) {
                                        if (liaVar2.getTag() != null && niaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            a87 a87Var5 = a87Var2;
                                            a87Var2 = a87Var5;
                                            nca.B(ijaVar.a).q0(lca.b(charSequenceArr3[0].toString(), j8, null, a87Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = lca.b(null, j8, a87Var2, a87Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = ijaVar.w2;
                                    } else if (liaVar2.getTag() == null || niaVar3.a.length() <= 0) {
                                        b = lca.b(strArr[r12], j8, a87Var2, a87Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = lca.b(charSequence2 == null ? null : charSequence2.toString(), j8, a87Var2, a87Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    nca.B(ijaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < gl6Var2.m()) {
                                    long j9 = gl6Var2.j(i18);
                                    boolean B23 = fg7.s1(ijaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(gl6Var2.f(j9));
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
                                        a87Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        a87Var = new a87(ijaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (liaVar2.getTag() == null || niaVar3.a.length() <= 0) {
                                        niaVar2 = niaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        lca b3 = lca.b(charSequence3 == null ? null : charSequence3.toString(), j9, a87Var, a87Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            niaVar2 = niaVar3;
                                            longValue = 0;
                                        } else {
                                            niaVar2 = niaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        nca.B(ijaVar.a).q0(b3);
                                    }
                                    a87 a87Var6 = a87Var;
                                    lca b4 = lca.b(strArr2[r12], j9, a87Var6, a87Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    nca.B(ijaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    niaVar3 = niaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                ijaVar.G0(gl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(gl6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            ijaVar.G0(gl6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(gl6Var2.n(i11)), !z2);
                        }
                        yia yiaVar = ijaVar.j2;
                        if (yiaVar != null) {
                            yiaVar.w();
                        }
                        ijaVar.dismiss();
                    }
                });
                return;
            }
            if (ij.h(getContext(), this.a, gl6Var.j(i3), liaVar.getTag() != null && niaVar.a.length() > 0)) {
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
        lia liaVar = this.i1;
        byte b = 1;
        if (z == (liaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        liaVar.setTag(z ? 1 : null);
        nia niaVar = this.j1;
        if (niaVar.getEditText().isFocused()) {
            gl.u1(niaVar.getEditText());
        }
        niaVar.m(true);
        FrameLayout frameLayout = this.T1;
        lia liaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            liaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            liaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = lmc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = lmc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(liaVar, (Property<lia, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(liaVar2, (Property<lia, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(liaVar2, (Property<lia, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(liaVar2, (Property<lia, Float>) property, z ? 1.0f : 0.0f));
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
        this.u1.addListener(new sia(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        gl.B3(i, view, null);
        jx0.E.a();
        String r = j >= 0 ? ogc.r(fg7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean M3 = fg7.s1(this.a).M3();
        ysb ysbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (M3 ? new p31(frameLayout, ysbVar).Q(R.raw.star_premium_2, 36, gl.T2(ve6.a0(null, null, 2131743407, r))) : new p31(frameLayout, ysbVar).K(R.raw.star_premium_2, gl.T2(ve6.a0(null, null, 2131743407, r)), ve6.M0(2131743406, null), new dia(this, b))).j();
    }

    public final void O0() {
        gb gbVar;
        lia liaVar = this.i1;
        if (liaVar == null) {
            return;
        }
        nia niaVar = this.j1;
        if (niaVar == null || !niaVar.o()) {
            uia uiaVar = this.u2;
            if (uiaVar != null && (gbVar = uiaVar.I) != null && !gbVar.f) {
                Typeface typeface = gl.a;
            }
        } else {
            niaVar.getEmojiPaddingShown();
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
        liaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        iia iiaVar = this.w1;
        iia iiaVar2 = this.x1;
        iia iiaVar3 = z ? iiaVar2 : iiaVar;
        if (iiaVar3.getChildCount() > 0) {
            View childAt = iiaVar3.getChildAt(0);
            for (int i = 0; i < iiaVar3.getChildCount(); i++) {
                if (iiaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = iiaVar3.getChildAt(i);
                }
            }
            db9 db9Var = (db9) iiaVar3.H(childAt);
            int top = childAt.getTop() - gl.M(8.0f);
            int i2 = (top <= 0 || db9Var == null || db9Var.b() != 0) ? 0 : top;
            if (top < 0 || db9Var == null || db9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            tb9 tb9Var = this.v1;
            if (tb9Var.getVisibility() == 0) {
                if (tb9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = tb9Var.getChildAt(0);
                for (int i3 = 0; i3 < tb9Var.getChildCount(); i3++) {
                    if (tb9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = tb9Var.getChildAt(i3);
                    }
                }
                db9 db9Var2 = (db9) tb9Var.H(childAt2);
                int top2 = childAt2.getTop() - gl.M(8.0f);
                int i4 = (top2 <= 0 || db9Var2 == null || db9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || db9Var2 == null || db9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = gl.V1(tb9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                iiaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                iiaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                tb9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        dra draVar = this.q1;
        if (draVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            draVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        gl6 gl6Var = this.L1;
        if (gl6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        nia niaVar = this.j1;
        if (tag != null && niaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < gl6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) gl6Var.n(i2)).id;
            long M1 = fg7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = bh3.j(fg7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, gl6Var.m());
        boolean z = i != 0;
        ij3 ij3Var = this.k1;
        ij3Var.g(max, z);
        ij3Var.i(size, j, i != 0);
        M0(true);
        niaVar.setPadding(0, 0, Math.max(gl.M(84.0f), ij3Var.l()), 0);
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.r;
        if (i == i3) {
            bja bjaVar = this.B1;
            if (bjaVar != null) {
                bjaVar.E();
            }
            nr7.f(this.a).n(this, i3);
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        nia niaVar = this.j1;
        if (niaVar != null) {
            gl.u1(niaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        nr7.f(this.a).n(this, nr7.r);
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
            e25 e25Var = this.G2;
            if (e25Var != null) {
                e25Var.a(ctb.v0(ctb.d6, this.H0));
            }
            px0 px0Var = this.c;
            if (px0Var != null) {
                boolean z = gl.B(ctb.v0(ctb.h5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    gl.k3(px0Var, z);
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        nia niaVar = this.j1;
        if (niaVar == null || !niaVar.e) {
            super.onBackPressed();
        } else {
            niaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        qs4 qs4Var = this.p2;
        l7 l7Var = qs4Var.r;
        l7 l7Var2 = qs4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        iia iiaVar = this.w1;
        iia iiaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && l7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                gl.U3(iiaVar, false, 0.98f, true, true);
                gl.S3(iiaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                gl.U3(iiaVar, true, 0.98f, true, true);
                gl.S3(iiaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            fja fjaVar = this.D1;
            fjaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((b86) iiaVar2.getLayoutManager()).g1(0, -iiaVar2.getPaddingTop());
                } else {
                    ((b86) iiaVar2.getLayoutManager()).g1(0, this.B2 - iiaVar2.getPaddingTop());
                }
                fjaVar.E(l7Var2.getText().toString());
                return;
            }
            s85 s85Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                s85Var.g1(0, 0);
            } else {
                s85Var.g1(0, 0);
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
                if ((childAt instanceof lja) && ((lja) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            tua tuaVar = this.s2;
            if (tuaVar != null) {
                tuaVar.d();
            }
            E0().setVisibility(0);
            qs4 qs4Var = this.p2;
            qs4Var.setVisibility(0);
            l7 l7Var = qs4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                l7Var.requestFocus();
                gl.F3(l7Var);
            }
            int[] iArr = new int[2];
            tua tuaVar2 = new tua(new wm4(1000.0f));
            uua uuaVar = new uua(0.0f);
            ov1 ov1Var = this.W1;
            uuaVar.b((ov1Var == null || !ov1Var.b) ? 800.0f : 10.0f);
            uuaVar.a(1.0f);
            tuaVar2.m = uuaVar;
            this.s2 = tuaVar2;
            tuaVar2.b(new aia(this, (lja) view, iArr, b));
            this.s2.a(new tw0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public ija(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public ija(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, ysb ysbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, ysbVar);
    }
}
