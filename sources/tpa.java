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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class tpa extends ry0 implements tw7 {
    public static final /* synthetic */ int P2 = 0;
    public final ph4 A1;
    public o8 A2;
    public final mpa B1;
    public int B2;
    public final rpa C1;
    public boolean C2;
    public final qpa D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final wt3 F2;
    public final byte G1;
    public final u55 G2;
    public final teb H1;
    public final sm0 H2;
    public final Drawable I1;
    public final sm0 I2;
    public final View[] J1;
    public final sm0 J2;
    public final AnimatorSet[] K1;
    public final jc0 K2;
    public final kp6 L1;
    public final qm0 L2;
    public final HashMap M1;
    public final ym0 M2;
    public final hpa N1;
    public final qm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final yi2 V1;
    public final zv1 W1;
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
    public final xoa i1;
    public boolean i2;
    public final yoa j1;
    public jpa j2;
    public final xk3 k1;
    public float k2;
    public final xoa l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final g19 o1;
    public final fh9 o2;
    public final FrameLayout p1;
    public final ou4 p2;
    public final xxa q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public l1b s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final fpa u2;
    public final bi9 v1;
    public ArrayList v2;
    public final uoa w1;
    public TL_stories.StoryItem w2;
    public final uoa x1;
    public hx5 x2;
    public final jc5 y1;
    public int y2;
    public final jc5 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tpa(Context context, zv1 zv1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, k0c k0cVar) {
        super(1, k0cVar, context, true);
        byte b;
        int i;
        float f;
        uoa uoaVar;
        uoa uoaVar2;
        float f2;
        LinearLayout linearLayout;
        int i2;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new kp6();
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
        this.x2 = hx5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        bm.T(getWindow());
        u55 d = this.V0.d(new ooa(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !hqa.f()) {
            this.F2 = null;
            sm0 sm0Var = new sm0(d, d, d);
            sm0Var.j = this.V0;
            this.I2 = sm0Var;
            this.H2 = sm0Var;
            this.J2 = sm0Var;
        } else {
            wt3 wt3Var = new wt3(false);
            this.F2 = wt3Var;
            this.V0.a(wt3Var);
            y55 y55Var = new y55(d);
            y55Var.f = d;
            y55Var.d = wt3Var;
            y55Var.e = -2;
            y55 y55Var2 = new y55(d);
            y55Var2.f = d;
            y55Var2.d = wt3Var;
            y55Var2.e = -3;
            sm0 sm0Var2 = new sm0(y55Var, y55Var, y55Var);
            this.H2 = sm0Var2;
            sm0Var2.k = true;
            int M = nf6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            sm0Var2.d = M;
            sm0Var2.e = M;
            sm0Var2.j = this.V0;
            sm0 sm0Var3 = new sm0(y55Var2, y55Var2, y55Var2);
            this.I2 = sm0Var3;
            sm0Var3.k = true;
            int M2 = bm.M(48.0f);
            sm0Var3.d = M2;
            sm0Var3.e = M2;
            x45 x45Var = this.V0;
            sm0Var3.j = x45Var;
            sm0 sm0Var4 = new sm0(d, d, d);
            this.J2 = sm0Var4;
            sm0Var4.j = x45Var;
        }
        this.H0 = k0cVar;
        this.Q1 = z4;
        this.X1 = bm.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new m83(b6);
        }
        d.a(p0c.u0(p0c.X5, this.H0));
        this.W1 = zv1Var;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = p0c.b5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(p0c.u0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            fc7 fc7Var = (fc7) arrayList.get(0);
            String q = qi3.q(pk7.u1(this.a).d2(fc7.E0(fc7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                j47.u(sb, pk7.u1(this.a).P2, "/", q, "/");
                sb.append(fc7Var.i1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && fc7Var.F2()) {
                    strArr2[0] = o40.l(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new qpa(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new qu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                fc7 fc7Var2 = (fc7) this.E1.get(i6);
                if (fc7Var2.M4()) {
                    this.G1 = (byte) 3;
                } else if (fc7Var2.c4()) {
                    byte b7 = fc7Var2.i4() ? (byte) 2 : (byte) 1;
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
            TLMethod_channels_exportMessageLink tLMethod_channels_exportMessageLink = new TLMethod_channels_exportMessageLink();
            tLMethod_channels_exportMessageLink.id = ((fc7) arrayList.get(0)).i1();
            tLMethod_channels_exportMessageLink.channel = pk7.u1(this.a).h1(((fc7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_exportMessageLink, new ze7(this, context, (byte) 29));
        }
        fpa fpaVar = new fpa(this, context);
        this.u2 = fpaVar;
        this.b = fpaVar;
        fpaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new gpa(this));
        if (this.Y1 && this.f2[1] != null) {
            hpa hpaVar = new hpa(this, context);
            this.N1 = hpaVar;
            frameLayout.addView(hpaVar, n6f.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        ou4 ou4Var = new ou4(context, this.H0);
        this.p2 = ou4Var;
        zoa zoaVar = new zoa(this, b2);
        n7 n7Var = ou4Var.r;
        n7Var.addTextChangedListener(zoaVar);
        n7Var.setHint(wi6.M0(2131745024, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 25));
        ou4Var.setCloseButtonOnClickListener(new poa(this, b4));
        frameLayout.addView(ou4Var, n6f.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = p0c.d5;
        r1c.l(aVar, 5, i8, this.H0);
        r1c.l(aVar, 6, p0c.k5, this.H0);
        r1c.l(aVar, 1, p0c.t6, null);
        r1c.l(aVar, 3, p0c.o8, null);
        aVar.setActionBarMenuOnItemClick(new ey8(this, (byte) 16));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, n6f.e(-1, 58, 83));
        bi9 bi9Var = new bi9(context, this.H0);
        this.v1 = bi9Var;
        jc5 jc5Var = new jc5(4);
        this.z1 = jc5Var;
        bi9Var.setLayoutManager(jc5Var);
        jc5Var.O = new voa(this, b3);
        bi9Var.setOnScrollListener(new woa(this, b3));
        rpa rpaVar = new rpa(this, context);
        this.C1 = rpaVar;
        bi9Var.setAdapter(rpaVar);
        int i9 = p0c.u5;
        r1c.l(bi9Var, 21, i9, this.H0);
        bi9Var.setVerticalScrollBarEnabled(false);
        bi9Var.setHorizontalScrollBarEnabled(false);
        bi9Var.setOverScrollMode(2);
        bi9Var.setSelectorDrawableColor(0);
        bi9Var.setItemSelectorColorProvider(new ila(b2));
        bi9Var.setPadding(0, 0, 0, bm.M(48.0f));
        bi9Var.setClipToPadding(false);
        bi9Var.i(new ej3((byte) 11));
        bi9Var.setOnItemClickListener(new ph9(this) { // from class: qoa
            public final /* synthetic */ tpa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ph9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b4;
                TLRPC.Dialog dialog2 = null;
                tpa tpaVar = this.b;
                switch (b8) {
                    case 0:
                        ou4 ou4Var2 = tpaVar.p2;
                        HashMap hashMap = tpaVar.M1;
                        kp6 kp6Var = tpaVar.L1;
                        mpa mpaVar = tpaVar.B1;
                        rpa rpaVar2 = tpaVar.C1;
                        if (rpaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = tpaVar.t2;
                            if (dialog3 != null) {
                                kp6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                tpaVar.S0(2);
                                if (tpaVar.C2 || tpaVar.D2) {
                                    if (((TLRPC.Dialog) mpaVar.e.f(dialog3.id)) == null) {
                                        mpaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = mpaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    mpaVar.f();
                                    tpaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tpaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < tpaVar.F0().getChildCount(); i11++) {
                                    View childAt = tpaVar.F0().getChildAt(i11);
                                    if (childAt instanceof wpa) {
                                        wpa wpaVar = (wpa) childAt;
                                        if (wpaVar.getCurrentDialog() == tpaVar.t2.id) {
                                            wpaVar.d(null, false, true);
                                            wpaVar.b(true, true);
                                        }
                                    }
                                }
                                tpaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = rpaVar2.E(i10);
                            if (E != null && (dialog = tpaVar.t2) != null) {
                                long j = dialog.id;
                                boolean C2 = pk7.u1(tpaVar.a).C2(j);
                                TLRPC.Dialog dialog4 = tpaVar.t2;
                                kp6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                tpaVar.S0(2);
                                if (tpaVar.C2 || tpaVar.D2) {
                                    if (((TLRPC.Dialog) mpaVar.e.f(dialog4.id)) == null) {
                                        mpaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = mpaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    mpaVar.f();
                                    tpaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tpaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < tpaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = tpaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof wpa) {
                                        wpa wpaVar2 = (wpa) childAt2;
                                        if (wpaVar2.getCurrentDialog() == tpaVar.t2.id) {
                                            wpaVar2.d(E, C2, true);
                                            wpaVar2.b(true, true);
                                        }
                                    }
                                }
                                tpaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = tpaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                tpaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            qpa qpaVar = tpaVar.D1;
                            tpa tpaVar2 = qpaVar.L;
                            int i14 = qpaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = qpaVar.d.size();
                                    ArrayList arrayList5 = qpaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ipa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = qpaVar.e.d;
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
                                    tpaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < tpaVar2.v2.size()) {
                                    TLObject tLObject2 = ((lo3) tpaVar2.v2.get(i16)).a;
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
        bi9Var.setVisibility(8);
        this.b.addView(bi9Var, n6f.e(-1, -1, 51));
        uoa uoaVar3 = new uoa(this, context, this.H0, b4);
        this.w1 = uoaVar3;
        uoaVar3.setSelectorDrawableColor(0);
        uoaVar3.setItemSelectorColorProvider(new ila(b2));
        uoaVar3.setPadding(0, 0, 0, bm.M(48.0f));
        uoaVar3.setClipToPadding(false);
        getContext();
        jc5 jc5Var2 = new jc5(4);
        this.y1 = jc5Var2;
        uoaVar3.setLayoutManager(jc5Var2);
        this.K2 = new jc0(this, b);
        jc5Var2.O = new voa(this, b4);
        uoaVar3.setHorizontalScrollBarEnabled(false);
        uoaVar3.setVerticalScrollBarEnabled(false);
        uoaVar3.setOverScrollMode(2);
        uoaVar3.i(new ej3(b));
        this.b.addView(uoaVar3, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        mpa mpaVar = new mpa(this, context);
        this.B1 = mpaVar;
        uoaVar3.setAdapter(mpaVar);
        r1c.l(uoaVar3, 21, i9, this.H0);
        uoaVar3.setOnItemClickListener(new ph9(this) { // from class: qoa
            public final /* synthetic */ tpa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ph9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b2;
                TLRPC.Dialog dialog2 = null;
                tpa tpaVar = this.b;
                switch (b8) {
                    case 0:
                        ou4 ou4Var2 = tpaVar.p2;
                        HashMap hashMap = tpaVar.M1;
                        kp6 kp6Var = tpaVar.L1;
                        mpa mpaVar2 = tpaVar.B1;
                        rpa rpaVar2 = tpaVar.C1;
                        if (rpaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = tpaVar.t2;
                            if (dialog3 != null) {
                                kp6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                tpaVar.S0(2);
                                if (tpaVar.C2 || tpaVar.D2) {
                                    if (((TLRPC.Dialog) mpaVar2.e.f(dialog3.id)) == null) {
                                        mpaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = mpaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    mpaVar2.f();
                                    tpaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tpaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < tpaVar.F0().getChildCount(); i11++) {
                                    View childAt = tpaVar.F0().getChildAt(i11);
                                    if (childAt instanceof wpa) {
                                        wpa wpaVar = (wpa) childAt;
                                        if (wpaVar.getCurrentDialog() == tpaVar.t2.id) {
                                            wpaVar.d(null, false, true);
                                            wpaVar.b(true, true);
                                        }
                                    }
                                }
                                tpaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = rpaVar2.E(i10);
                            if (E != null && (dialog = tpaVar.t2) != null) {
                                long j = dialog.id;
                                boolean C2 = pk7.u1(tpaVar.a).C2(j);
                                TLRPC.Dialog dialog4 = tpaVar.t2;
                                kp6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                tpaVar.S0(2);
                                if (tpaVar.C2 || tpaVar.D2) {
                                    if (((TLRPC.Dialog) mpaVar2.e.f(dialog4.id)) == null) {
                                        mpaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = mpaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    mpaVar2.f();
                                    tpaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tpaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < tpaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = tpaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof wpa) {
                                        wpa wpaVar2 = (wpa) childAt2;
                                        if (wpaVar2.getCurrentDialog() == tpaVar.t2.id) {
                                            wpaVar2.d(E, C2, true);
                                            wpaVar2.b(true, true);
                                        }
                                    }
                                }
                                tpaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = tpaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                tpaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            qpa qpaVar = tpaVar.D1;
                            tpa tpaVar2 = qpaVar.L;
                            int i14 = qpaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = qpaVar.d.size();
                                    ArrayList arrayList5 = qpaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ipa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = qpaVar.e.d;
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
                                    tpaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < tpaVar2.v2.size()) {
                                    TLObject tLObject2 = ((lo3) tpaVar2.v2.get(i16)).a;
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
        uoaVar3.setOnScrollListener(new woa(this, b4));
        this.V0.b(uoaVar3);
        uoa uoaVar4 = new uoa(this, context, this.H0, b2);
        this.x1 = uoaVar4;
        uoaVar4.setItemSelectorColorProvider(new ila(b2));
        uoaVar4.setSelectorDrawableColor(0);
        uoaVar4.setPadding(0, 0, 0, bm.M(48.0f));
        uoaVar4.setClipToPadding(false);
        getContext();
        ph4 ph4Var = new ph4(4, 0, uoaVar4);
        this.A1 = ph4Var;
        uoaVar4.setLayoutManager(ph4Var);
        ph4Var.O = new voa(this, b2);
        uoaVar4.setOnItemClickListener(new ph9(this) { // from class: qoa
            public final /* synthetic */ tpa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ph9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b3;
                TLRPC.Dialog dialog2 = null;
                tpa tpaVar = this.b;
                switch (b8) {
                    case 0:
                        ou4 ou4Var2 = tpaVar.p2;
                        HashMap hashMap = tpaVar.M1;
                        kp6 kp6Var = tpaVar.L1;
                        mpa mpaVar2 = tpaVar.B1;
                        rpa rpaVar2 = tpaVar.C1;
                        if (rpaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = tpaVar.t2;
                            if (dialog3 != null) {
                                kp6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                tpaVar.S0(2);
                                if (tpaVar.C2 || tpaVar.D2) {
                                    if (((TLRPC.Dialog) mpaVar2.e.f(dialog3.id)) == null) {
                                        mpaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = mpaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    mpaVar2.f();
                                    tpaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tpaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < tpaVar.F0().getChildCount(); i11++) {
                                    View childAt = tpaVar.F0().getChildAt(i11);
                                    if (childAt instanceof wpa) {
                                        wpa wpaVar = (wpa) childAt;
                                        if (wpaVar.getCurrentDialog() == tpaVar.t2.id) {
                                            wpaVar.d(null, false, true);
                                            wpaVar.b(true, true);
                                        }
                                    }
                                }
                                tpaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = rpaVar2.E(i10);
                            if (E != null && (dialog = tpaVar.t2) != null) {
                                long j = dialog.id;
                                boolean C2 = pk7.u1(tpaVar.a).C2(j);
                                TLRPC.Dialog dialog4 = tpaVar.t2;
                                kp6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                tpaVar.S0(2);
                                if (tpaVar.C2 || tpaVar.D2) {
                                    if (((TLRPC.Dialog) mpaVar2.e.f(dialog4.id)) == null) {
                                        mpaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = mpaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    mpaVar2.f();
                                    tpaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tpaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < tpaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = tpaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof wpa) {
                                        wpa wpaVar2 = (wpa) childAt2;
                                        if (wpaVar2.getCurrentDialog() == tpaVar.t2.id) {
                                            wpaVar2.d(E, C2, true);
                                            wpaVar2.b(true, true);
                                        }
                                    }
                                }
                                tpaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = tpaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                tpaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            qpa qpaVar = tpaVar.D1;
                            tpa tpaVar2 = qpaVar.L;
                            int i14 = qpaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = qpaVar.d.size();
                                    ArrayList arrayList5 = qpaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ipa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = qpaVar.e.d;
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
                                    tpaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < tpaVar2.v2.size()) {
                                    TLObject tLObject2 = ((lo3) tpaVar2.v2.get(i16)).a;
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
        uoaVar4.setHasFixedSize(true);
        uoaVar4.setItemAnimator(null);
        uoaVar4.setHorizontalScrollBarEnabled(false);
        uoaVar4.setVerticalScrollBarEnabled(false);
        uoaVar4.setOnScrollListener(new woa(this, b2));
        uoaVar4.i(new ej3((byte) 13));
        uoaVar4.setAdapter(this.D1);
        r1c.l(uoaVar4, 21, i9, this.H0);
        this.o2 = new fh9(uoaVar4, true);
        po4 po4Var = new po4(context, this.H0);
        po4Var.setViewType(12);
        teb tebVar = new teb(context, po4Var, 1, this.H0);
        this.H1 = tebVar;
        tebVar.addView(po4Var, 0);
        tebVar.setAnimateLayoutChange(true);
        tebVar.e(false, false);
        boolean z5 = this.Y1;
        j1b j1bVar = tebVar.d;
        if (z5) {
            r1c.X(j1bVar, p0c.Wg, this.H0);
        }
        j1bVar.setText(wi6.M0(2131747764, null));
        uoaVar4.setEmptyView(tebVar);
        uoaVar4.setHideIfEmpty(false);
        uoaVar4.X1 = true;
        uoaVar4.Y1 = false;
        this.b.addView(tebVar, n6f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(uoaVar4, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        g19 g19Var = new g19((byte) 6, context, this);
        this.o1 = g19Var;
        this.b.addView(g19Var, n6f.e(-1, xw7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.i1(), 51);
        layoutParams.topMargin = bm.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = p0c.P5;
        r1c.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, n6f.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : xw7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, bm.i1(), 83);
        layoutParams2.bottomMargin = bm.M(48.0f);
        this.J1[1] = new View(context);
        r1c.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                f2 = 9.0f;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, n6f.d(-1, -1.0f, xw7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, n6f.e(-1, -1, xw7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                bdf.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new noa(this, (byte) 4));
                xxa xxaVar = new xxa(context);
                this.q1 = xxaVar;
                xxaVar.setTextSize(15);
                r1c.W(xxaVar, p0c.Cl, this.H0);
                xxaVar.setEllipsizeByGradient(true);
                R0();
                linearLayout3.addView(xxaVar, n6f.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                r1c.X(textView, p0c.A6, this.H0);
                textView.setText(wi6.M0(2131751723, null).toUpperCase());
                textView.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                int i11 = p0c.c6;
                tx9 W = p0c.W(p0c.u0(i11, this.H0), 4, 4);
                n1c M3 = r1c.M(i11);
                k0c k0cVar2 = this.H0;
                textView.setBackground(W);
                uoaVar2 = uoaVar4;
                r1c.j(textView, W, null, M3, k0cVar2);
                linearLayout3.addView(textView, n6f.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new noa(this, (byte) 5));
                bdf.a(textView);
                this.b.addView(frameLayout2, n6f.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((fc7) this.E1.get(0)).k != null && ((fc7) this.E1.get(0)).k.forwards > 0) {
                    final fc7 fc7Var3 = (fc7) this.E1.get(0);
                    if (bf2.N(pk7.u1(this.a).M0(Long.valueOf(-fc7.E0(fc7Var3.k)))) && !fc7.v3(fc7Var3.k)) {
                        final byte b8 = 0;
                        linearLayout = nu9.i(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: toa
                            public final /* synthetic */ tpa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b9 = b8;
                                fc7 fc7Var4 = fc7Var3;
                                tpa tpaVar = this.b;
                                switch (b9) {
                                    case 0:
                                        e eVar = tpaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            tpaVar.dismiss();
                                            eVar.presentFragment(new pe7(fc7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = tpaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            tpaVar.dismiss();
                                            eVar2.presentFragment(new pe7(fc7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), bm.M(4.0f));
                        tx9 W2 = p0c.W(p0c.u0(i11, this.H0), 6, 6);
                        n1c M4 = r1c.M(i11);
                        k0c k0cVar3 = this.H0;
                        linearLayout.setBackground(W2);
                        r1c.j(linearLayout, W2, null, M4, k0cVar3);
                        bdf.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = p0c.El;
                        r1c.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        uoaVar = uoaVar3;
                        linearLayout.addView(imageView, n6f.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        r1c.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(wi6.E(fc7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, n6f.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, n6f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, n6f.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                uoaVar = uoaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, n6f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                uoaVar = uoaVar3;
                uoaVar2 = uoaVar4;
                f2 = 9.0f;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, n6f.d(-1, -1.0f, xw7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = p0c.c6;
                tx9 W3 = p0c.W(p0c.u0(i13, this.H0), 20, 20);
                n1c M5 = r1c.M(i13);
                k0c k0cVar4 = this.H0;
                textView3.setBackground(W3);
                r1c.j(textView3, W3, null, M5, k0cVar4);
                r1c.X(textView3, this.Y1 ? p0c.Yg : p0c.h5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                textView3.setTypeface(bm.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(wi6.M0(2131751718, null).toUpperCase());
                } else {
                    textView3.setText(wi6.M0(2131742860, null).toUpperCase());
                }
                textView3.setOnClickListener(new noa(this, (byte) 6));
                frameLayout5.addView(textView3, n6f.e(-1, -1, xw7.D1));
                this.b.addView(frameLayout4, n6f.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((fc7) this.E1.get(0)).k != null && ((fc7) this.E1.get(0)).k.forwards > 0) {
                    final fc7 fc7Var4 = (fc7) this.E1.get(0);
                    if (bf2.N(pk7.u1(this.a).M0(Long.valueOf(-fc7.E0(fc7Var4.k)))) && !fc7.v3(fc7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        tx9 W4 = p0c.W(p0c.u0(this.Y1 ? p0c.Ng : i13, this.H0), 20, 20);
                        n1c M6 = r1c.M(this.Y1 ? p0c.Ng : i13);
                        k0c k0cVar5 = this.H0;
                        linearLayout4.setBackground(W4);
                        r1c.j(linearLayout4, W4, null, M6, k0cVar5);
                        frameLayout5.addView(linearLayout4, n6f.e(-2, -1, 21));
                        final byte b9 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: toa
                            public final /* synthetic */ tpa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b92 = b9;
                                fc7 fc7Var42 = fc7Var4;
                                tpa tpaVar = this.b;
                                switch (b92) {
                                    case 0:
                                        e eVar = tpaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            tpaVar.dismiss();
                                            eVar.presentFragment(new pe7(fc7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = tpaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            tpaVar.dismiss();
                                            eVar2.presentFragment(new pe7(fc7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        r1c.s(imageView2, this.Y1 ? p0c.Yg : p0c.h5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, n6f.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(fc7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        r1c.X(textView4, this.Y1 ? p0c.Yg : p0c.h5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(bm.o());
                        linearLayout4.addView(textView4, n6f.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            uoaVar = uoaVar3;
            uoaVar2 = uoaVar4;
            f = 4.0f;
            f2 = 9.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, n6f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        xoa xoaVar = new xoa(this, context, (byte) 0);
        this.i1 = xoaVar;
        xoaVar.setWillNotDraw(false);
        xoaVar.setAlpha(0.0f);
        xoaVar.setVisibility(4);
        this.b.addView(xoaVar, n6f.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        xoaVar.setOnTouchListener(new s52((byte) 20));
        iy0 iy0Var = this.c;
        boolean z6 = bm.B(p0c.u0(p0c.b5, this.H0)) > 0.721f;
        this.O2 = z6;
        bm.n3(iy0Var, z6);
        yoa yoaVar = new yoa(this, context, fpaVar, this.H0);
        this.j1 = yoaVar;
        yoaVar.K = true;
        if (this.Y1) {
            zw3 editText = yoaVar.getEditText();
            int i14 = p0c.Wg;
            editText.setTextColor(p0c.u0(i14, this.H0));
            yoaVar.getEditText().setCursorColor(p0c.u0(i14, this.H0));
        }
        yoaVar.setHint(wi6.M0(2131745046, null));
        yoaVar.v();
        yoaVar.setPadding(0, 0, bm.M(84.0f), 0);
        xoaVar.addView(yoaVar, n6f.e(-1, -2, 51));
        xoaVar.setClipChildren(false);
        xoaVar.setClipToPadding(false);
        yoaVar.setClipChildren(false);
        yoaVar.getEditText().addTextChangedListener(new zoa(this, (byte) 0));
        xoa xoaVar2 = new xoa(this, context, (byte) 1);
        this.l1 = xoaVar2;
        xoaVar2.setFocusable(true);
        xoaVar2.setFocusableInTouchMode(true);
        xoaVar2.setVisibility(4);
        xoaVar2.setScaleX(0.2f);
        xoaVar2.setScaleY(0.2f);
        xoaVar2.setAlpha(0.0f);
        this.b.addView(xoaVar2, n6f.e(xw7.u1, 50, 85));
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
        xoaVar2.addView(xk3Var, n6f.g());
        xk3Var.setOnClickListener(new noa(this, (byte) 0));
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
            int i15 = p0c.c6;
            tx9 W5 = p0c.W(p0c.u0(i15, this.H0), 6, 6);
            n1c M11 = r1c.M(i15);
            k0c k0cVar6 = this.H0;
            linearLayout5.setBackground(W5);
            r1c.j(linearLayout5, W5, null, M11, k0cVar6);
            yi2 yi2Var = new yi2(24, this.H0, context);
            this.V1 = yi2Var;
            yi2Var.b(p0c.b7, p0c.d7, p0c.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(false, false);
            yi2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(yi2Var, n6f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            r1c.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(wi6.Z(2131743055, bm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, n6f.t(-2, -2, 16, 9, 0, 0, 0));
            bdf.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new noa(this, (byte) 1));
            frameLayout8.addView(linearLayout5, n6f.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                r1c.h(p0c.X6, this.H0, view2);
                frameLayout8.addView(view2, n6f.a(-1.0f, this.Y1 ? 0.66f : 1.0f / bm.p, 55));
            }
            this.b.addView(frameLayout8, n6f.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        ym0 ym0Var = new ym0(this.J2.b(g19Var, null));
        this.M2 = ym0Var;
        if (hqa.f()) {
            nf6.e(262144);
        }
        ym0Var.b(bm.M(72.0f), true);
        qm0 b10 = this.I2.b(this.u2, v7e.f(this.H0));
        this.L2 = b10;
        b10.U = true;
        b10.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        b10.v(bm.M(32.0f));
        b10.S.g = 0.4f;
        b10.o();
        qm0 b11 = this.H2.b(xoaVar, v7e.f(this.H0));
        this.N2 = b11;
        b11.s(bm.M(22.0f));
        b11.r(bm.M(f2));
        xoaVar.setPadding(bm.M(f2), bm.M(7.0f), bm.M(f2), bm.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            qm0 b12 = this.H2.b(frameLayout9, v7e.f(this.H0));
            b12.r(bm.M(f2));
            b12.s(bm.M(22.0f));
            this.p1.setBackground(b12);
            this.p1.setPadding(bm.M(f2), bm.M(f2), bm.M(f2), bm.M(f2));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            qm0 b13 = this.H2.b(frameLayout10, v7e.f(this.H0));
            b13.r(bm.M(f2));
            b13.s(bm.M(22.0f));
            this.T1.setBackground(b13);
            this.T1.setPadding(bm.M(f2), bm.M(f2), bm.M(f2), bm.M(f2));
        }
        S0(0);
        om3.y4(k5.a(this.a));
        if (mpaVar.d.isEmpty()) {
            xw7.f(this.a).b(this, xw7.r);
        }
        int i16 = this.a;
        byte b14 = 0;
        en7.a0(i16).a.b(new au(i16, (int) b14, (Object) new apa(this), (byte) 6));
        uz6.e0(this.a).Q0(true);
        this.V0.i(this.b);
        this.V0.a = new ooa(this, b14);
        bm.U3(1.0f, uoaVar, true, false);
        bm.U3(1.0f, uoaVar2, false, false);
        iy0 iy0Var2 = this.c;
        ooa ooaVar = new ooa(this, (byte) 1);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(iy0Var2, ooaVar);
    }

    public static tpa C0(Context context, fc7 fc7Var, String str, boolean z, String str2) {
        return new tpa(context, fc7Var != null ? ho4.t(fc7Var) : null, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, k0c k0cVar) {
        int u0 = p0c.u0(i, k0cVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            r1c.R(childAt, p0c.W(u0, i4, i3), null, r1c.M(i), k0cVar);
            i2++;
        }
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public final void A0() {
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            View view = null;
            this.t2 = null;
            byte b = 0;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof wpa) && ((wpa) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            l1b l1bVar = this.s2;
            if (l1bVar != null) {
                l1bVar.d();
            }
            F0().setVisibility(0);
            ou4 ou4Var = this.p2;
            ou4Var.setVisibility(0);
            n7 n7Var = ou4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                bm.I3(n7Var);
            }
            int[] iArr = new int[2];
            l1b l1bVar2 = new l1b(new to4(1000.0f));
            m1b m1bVar = new m1b(0.0f);
            zv1 zv1Var = this.W1;
            m1bVar.b((zv1Var == null || !zv1Var.b) ? 800.0f : 10.0f);
            m1bVar.a(1.0f);
            l1bVar2.m = m1bVar;
            this.s2 = l1bVar2;
            l1bVar2.b(new moa(this, (wpa) view, iArr, b));
            this.s2.a(new mx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public final void B0() {
        boolean z = false;
        if (this.b2 == null && this.f2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", E0()));
            jpa jpaVar = this.j2;
            if ((jpaVar == null || !jpaVar.y0()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).I0(new g94((byte) 7, z));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final int D0() {
        uoa uoaVar = this.w1;
        if (uoaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = uoaVar.getChildAt(0);
        lh9 lh9Var = (lh9) uoaVar.J(childAt);
        if (lh9Var == null) {
            return -1000;
        }
        int paddingTop = uoaVar.getPaddingTop();
        if (lh9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // ry0
    public void E() {
        super.E();
        yoa yoaVar = this.j1;
        if (yoaVar != null) {
            yoaVar.q();
        }
    }

    public final String E0() {
        String str;
        String[] strArr = this.f2;
        hpa hpaVar = this.N1;
        if (hpaVar != null) {
            str = strArr[hpaVar.e ? 1 : 0];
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

    public final bi9 F0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        bi9 bi9Var = this.v1;
        bi9Var.setPivotX(width);
        bi9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        bi9Var.setScaleX(f3);
        bi9Var.setScaleY(f3);
        bi9Var.setAlpha(f);
        bi9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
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
        bi9Var.getLocationInWindow(iArr);
        float interpolation = a73.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof wpa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < bi9Var.getChildCount(); i2++) {
            View childAt2 = bi9Var.getChildAt(i2);
            if (childAt2 instanceof dqa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((bi9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        F0.invalidate();
    }

    public final void J0(boolean z) {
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
        animatorSetArr[0].addListener(new dpa(this, z, b));
        animatorSetArr[0].start();
    }

    public final void K0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList m;
        ppa ppaVar;
        if (dialog instanceof lpa) {
            I0(view);
            return;
        }
        if (((view instanceof wpa) && ((wpa) view).G) || ((view instanceof d69) && ((d69) view).o0)) {
            O0(dialog.id, view);
            return;
        }
        bi9 bi9Var = this.v1;
        if (bi9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = qi3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-dialog.id));
            if (bf2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = pk7.u1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!bf2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = wi6.M0(2131745180, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M03;
                    if (b == 3) {
                        if (bf2.P(10, M0)) {
                            deVar.U = wi6.M0(2131751040, null);
                        } else {
                            deVar.U = wi6.M0(2131751041, null);
                        }
                    } else if (b != 2) {
                        deVar.U = wi6.M0(2131752408, null);
                    } else if (this.e2) {
                        deVar.U = wi6.M0(2131746179, null);
                    } else if (bf2.P(10, M0)) {
                        deVar.U = wi6.M0(2131751048, null);
                    } else {
                        deVar.U = wi6.M0(2131751049, null);
                    }
                    vu8.z(null, 2131747424, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (qi3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = wi6.M0(2131745180, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M04;
            if (b == 3) {
                deVar2.U = wi6.M0(2131743565, null);
            } else if (b != 0) {
                deVar2.U = wi6.M0(2131746768, null);
            } else {
                deVar2.U = wi6.M0(2131748776, null);
            }
            vu8.z(null, 2131747424, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        kp6 kp6Var = this.L1;
        if (kp6Var.h(j) >= 0) {
            kp6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof d69) {
                ((d69) view).v(false, true);
            } else if (view instanceof wpa) {
                ((wpa) view).b(false, true);
            }
            S0(1);
        } else {
            TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = pk7.u1(this.a).M0(Long.valueOf(-dialog.id));
            if ((moc.w(Z1) && (((m = pk7.u1(this.a).j4.m(-Z1.id)) != null && !m.isEmpty()) || !pk7.u1(this.a).j4.f(-Z1.id))) || (qi3.y(dialog.id) && (bf2.c0(M05) || (bf2.p0(M05) && bf2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - bi9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                bpa bpaVar = new bpa(this, dialog, atomicReference, view);
                atomicReference.set(new zz8((Object) this, (Object) atomicReference, (Object) bpaVar, (Object) dialog, (byte) 24));
                xw7 f = xw7.f(this.a);
                int i = xw7.y5;
                f.a(bpaVar, i);
                ArrayList m2 = pk7.u1(this.a).j4.m(-dialog.id);
                int i2 = this.a;
                if (m2 != null) {
                    bpaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    pk7.u1(i2).j4.p(-dialog.id);
                    bm.h3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            kp6Var.k(dialog.id, dialog);
            if (view instanceof d69) {
                ((d69) view).v(true, true);
            } else if (view instanceof wpa) {
                ((wpa) view).b(true, true);
            }
            S0(2);
            long j2 = znc.h(this.a).n;
            if (this.C2) {
                mpa mpaVar = this.B1;
                kp6 kp6Var2 = mpaVar.e;
                ArrayList arrayList = mpaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) kp6Var2.f(dialog.id);
                if (dialog2 == null) {
                    mpaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                mpaVar.f();
                this.r2 = false;
                ou4 ou4Var = this.p2;
                ou4Var.r.setText("");
                z0(false);
                bm.x1(ou4Var.r);
            }
        }
        qpa qpaVar = this.D1;
        if (qpaVar == null || (ppaVar = qpaVar.I) == null) {
            return;
        }
        ppaVar.m(0, ppaVar.b());
    }

    @Override // ry0
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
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
            kp6 kp6Var = this.L1;
            int m = kp6Var.m();
            xoa xoaVar = this.i1;
            yoa yoaVar = this.j1;
            if (i3 >= m) {
                Editable text = yoaVar.getText();
                hx3 hx3Var = yoaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = uz6.e0(this.a).Z(charSequenceArr, true, true);
                yi2 yi2Var = this.V1;
                int i4 = (yi2Var == null || !yi2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < kp6Var.m()) {
                        long j = kp6Var.j(i2);
                        long O1 = pk7.u1(this.a).O1(j);
                        if (O1 <= 0) {
                            O1 = qi3.j(pk7.u1(this.a).Q2(j));
                        }
                        if (xoaVar.getTag() != null && hx3Var.length() > 0 && O1 > 0) {
                            i++;
                        }
                        if (O1 > 0) {
                            i++;
                        }
                        if (O1 > 0 && !arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                        }
                        i2++;
                    }
                } else {
                    hpa hpaVar = this.N1;
                    ?? r9 = hpaVar != null ? hpaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < kp6Var.m()) {
                            long j2 = kp6Var.j(i5);
                            long O12 = pk7.u1(this.a).O1(j2);
                            if (O12 <= 0) {
                                O12 = qi3.j(pk7.u1(this.a).Q2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && xoaVar.getTag() != null && hx3Var.length() > 0 && charSequenceArr[i7] != null && O12 > 0) {
                                i6++;
                            }
                            if (O12 > 0) {
                                i6++;
                            }
                            if (O12 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                                arrayList.add(Long.valueOf(j2));
                            }
                            i5++;
                            i2 = i7;
                        }
                        i = i6;
                    } else {
                        int i8 = 0;
                        if (this.F1[r9] != null) {
                            for (int i9 = 0; i9 < kp6Var.m(); i9++) {
                                long j3 = kp6Var.j(i9);
                                long O13 = pk7.u1(this.a).O1(j3);
                                if (O13 <= 0) {
                                    O13 = qi3.j(pk7.u1(this.a).Q2(j3));
                                }
                                if (xoaVar.getTag() != null && hx3Var.length() > 0 && O13 > 0) {
                                    i8++;
                                }
                                if (O13 > 0) {
                                    i8++;
                                }
                                if (O13 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                    arrayList.add(Long.valueOf(j3));
                                }
                            }
                        }
                        i = i8;
                    }
                }
                final int i10 = i4;
                dk.Z(this.a, arrayList, i, new cqc() { // from class: soa
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [k0c] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // cqc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        fc7 fc7Var;
                        yoa yoaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        fc7 fc7Var2;
                        nia b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        fc7 fc7Var3;
                        fc7 fc7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        tpa tpaVar = tpa.this;
                        String[] strArr2 = tpaVar.F1;
                        xoa xoaVar2 = tpaVar.i1;
                        yoa yoaVar3 = tpaVar.j1;
                        HashMap hashMap3 = tpaVar.M1;
                        Long l3 = 0L;
                        kp6 kp6Var2 = tpaVar.L1;
                        ArrayList arrayList4 = tpaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= kp6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = kp6Var2.j(i15);
                                boolean C2 = pk7.u1(tpaVar.a).C2(j7);
                                xoa xoaVar3 = xoaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.f(j7));
                                if (tL_forumTopic2 == null || !C2) {
                                    i14 = i15;
                                    z5 = C2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = C2;
                                    j6 = qi3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    fc7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    fc7Var3 = new fc7(tpaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (fc7Var3 != null) {
                                    fc7Var3.p = true;
                                }
                                if (xoaVar3.getTag() == null || yoaVar3.a.length() <= 0) {
                                    fc7Var4 = fc7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    fc7Var4 = fc7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    nia b2 = nia.b(charSequence == null ? null : charSequence.toString(), j7, fc7Var4, fc7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    pia.B(tpaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = pia.B(tpaVar.a).p0(tpaVar.E1, j7, !tpaVar.z2, false, z10, 0, 0, fc7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (kp6Var2.m() == 1) {
                                    dk.q0(p0, r11, tpaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                xoaVar2 = xoaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) kp6Var2.f(longValue2);
                                kp6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!kp6Var2.i()) {
                                tpaVar.H0(kp6Var2, arrayList2.size(), kp6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            hpa hpaVar2 = tpaVar.N1;
                            ?? r12 = hpaVar2 != null ? hpaVar2.e : 0;
                            if (tpaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < kp6Var2.m()) {
                                    long j8 = kp6Var2.j(i17);
                                    boolean C22 = pk7.u1(tpaVar.a).C2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !C22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = qi3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || C22) {
                                        i13 = i17;
                                        l = l6;
                                        fc7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        fc7Var2 = new fc7(tpaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (tpaVar.w2 != null) {
                                        if (xoaVar2.getTag() != null && yoaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            fc7 fc7Var5 = fc7Var2;
                                            fc7Var2 = fc7Var5;
                                            pia.B(tpaVar.a).q0(nia.b(charSequenceArr3[0].toString(), j8, null, fc7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = nia.b(null, j8, fc7Var2, fc7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = tpaVar.w2;
                                    } else if (xoaVar2.getTag() == null || yoaVar3.a.length() <= 0) {
                                        b = nia.b(strArr[r12], j8, fc7Var2, fc7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = nia.b(charSequence2 == null ? null : charSequence2.toString(), j8, fc7Var2, fc7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    pia.B(tpaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < kp6Var2.m()) {
                                    long j9 = kp6Var2.j(i18);
                                    boolean C23 = pk7.u1(tpaVar.a).C2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !C23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = qi3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || C23) {
                                        z3 = z14;
                                        c = 0;
                                        fc7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        fc7Var = new fc7(tpaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (xoaVar2.getTag() == null || yoaVar3.a.length() <= 0) {
                                        yoaVar2 = yoaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        nia b3 = nia.b(charSequence3 == null ? null : charSequence3.toString(), j9, fc7Var, fc7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            yoaVar2 = yoaVar3;
                                            longValue = 0;
                                        } else {
                                            yoaVar2 = yoaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        pia.B(tpaVar.a).q0(b3);
                                    }
                                    fc7 fc7Var6 = fc7Var;
                                    nia b4 = nia.b(strArr2[r12], j9, fc7Var6, fc7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    pia.B(tpaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    yoaVar3 = yoaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                tpaVar.H0(kp6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            tpaVar.H0(kp6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(kp6Var2.n(i11)), !z2);
                        }
                        jpa jpaVar = tpaVar.j2;
                        if (jpaVar != null) {
                            jpaVar.Q();
                        }
                        tpaVar.dismiss();
                    }
                });
                return;
            }
            if (dk.h(getContext(), this.a, kp6Var.j(i3), xoaVar.getTag() != null && yoaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void N0(boolean z) {
        xoa xoaVar = this.i1;
        byte b = 1;
        if (z == (xoaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        xoaVar.setTag(z ? 1 : null);
        yoa yoaVar = this.j1;
        if (yoaVar.getEditText().isFocused()) {
            bm.x1(yoaVar.getEditText());
        }
        yoaVar.m(true);
        FrameLayout frameLayout = this.T1;
        xoa xoaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            xoaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            xoaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = cvc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = cvc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(xoaVar, (Property<xoa, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(xoaVar2, (Property<xoa, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(xoaVar2, (Property<xoa, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(xoaVar2, (Property<xoa, Float>) property, z ? 1.0f : 0.0f));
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
        this.u1.addListener(new dpa(this, z, b));
        this.u1.start();
    }

    public final void O0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        bm.E3(i, view, null);
        cy0.E.a();
        String r = j >= 0 ? moc.r(pk7.u1(this.a).Z1(Long.valueOf(j))) : "";
        boolean P3 = pk7.u1(this.a).P3();
        k0c k0cVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (P3 ? new j41(frameLayout, k0cVar).Q(R.raw.star_premium_2, 36, bm.W2(wi6.a0(null, null, 2131743237, r))) : new j41(frameLayout, k0cVar).K(R.raw.star_premium_2, bm.W2(wi6.a0(null, null, 2131743237, r)), wi6.M0(2131743236, null), new poa(this, b))).j();
    }

    public final void P0() {
        kb kbVar;
        xoa xoaVar = this.i1;
        if (xoaVar == null) {
            return;
        }
        yoa yoaVar = this.j1;
        if (yoaVar == null || !yoaVar.o()) {
            fpa fpaVar = this.u2;
            if (fpaVar != null && (kbVar = fpaVar.I) != null && !kbVar.f) {
                Typeface typeface = bm.a;
            }
        } else {
            yoaVar.getEmojiPaddingShown();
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
        xoaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void Q0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        uoa uoaVar = this.w1;
        uoa uoaVar2 = this.x1;
        uoa uoaVar3 = z ? uoaVar2 : uoaVar;
        if (uoaVar3.getChildCount() > 0) {
            View childAt = uoaVar3.getChildAt(0);
            for (int i = 0; i < uoaVar3.getChildCount(); i++) {
                if (uoaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = uoaVar3.getChildAt(i);
                }
            }
            lh9 lh9Var = (lh9) uoaVar3.J(childAt);
            int top = childAt.getTop() - bm.M(8.0f);
            int i2 = (top <= 0 || lh9Var == null || lh9Var.b() != 0) ? 0 : top;
            if (top < 0 || lh9Var == null || lh9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                J0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                J0(false);
            }
            bi9 bi9Var = this.v1;
            if (bi9Var.getVisibility() == 0) {
                if (bi9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = bi9Var.getChildAt(0);
                for (int i3 = 0; i3 < bi9Var.getChildCount(); i3++) {
                    if (bi9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = bi9Var.getChildAt(i3);
                    }
                }
                lh9 lh9Var2 = (lh9) bi9Var.J(childAt2);
                int top2 = childAt2.getTop() - bm.M(8.0f);
                int i4 = (top2 <= 0 || lh9Var2 == null || lh9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || lh9Var2 == null || lh9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    J0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    J0(false);
                }
                top = bm.Y1(bi9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                uoaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                uoaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                bi9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void R0() {
        xxa xxaVar = this.q1;
        if (xxaVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            xxaVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        kp6 kp6Var = this.L1;
        if (kp6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        yoa yoaVar = this.j1;
        if (tag != null && yoaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < kp6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) kp6Var.n(i2)).id;
            long O1 = pk7.u1(this.a).O1(j2);
            if (O1 <= 0) {
                O1 = qi3.j(pk7.u1(this.a).Q2(j2));
            }
            j += O1;
        }
        int max = Math.max(1, kp6Var.m());
        boolean z = i != 0;
        xk3 xk3Var = this.k1;
        xk3Var.g(max, z);
        xk3Var.i(size, j, i != 0);
        N0(true);
        yoaVar.setPadding(0, 0, Math.max(bm.M(84.0f), xk3Var.l()), 0);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.r;
        if (i == i3) {
            mpa mpaVar = this.B1;
            if (mpaVar != null) {
                mpaVar.E();
            }
            xw7.f(this.a).n(this, i3);
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        yoa yoaVar = this.j1;
        if (yoaVar != null) {
            bm.x1(yoaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        xw7.f(this.a).n(this, xw7.r);
    }

    @Override // ry0
    public final void l0() {
        try {
            super.l0();
            u55 u55Var = this.G2;
            if (u55Var != null) {
                u55Var.a(p0c.u0(p0c.X5, this.H0));
            }
            iy0 iy0Var = this.c;
            if (iy0Var != null) {
                boolean z = bm.B(p0c.u0(p0c.b5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    bm.n3(iy0Var, z);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            A0();
            return;
        }
        yoa yoaVar = this.j1;
        if (yoaVar == null || !yoaVar.e) {
            super.onBackPressed();
        } else {
            yoaVar.m(true);
        }
    }

    public final void z0(boolean z) {
        ou4 ou4Var = this.p2;
        n7 n7Var = ou4Var.r;
        n7 n7Var2 = ou4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        uoa uoaVar = this.w1;
        uoa uoaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                bm.X3(uoaVar, false, 0.98f, true, true);
                bm.V3(uoaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                bm.X3(uoaVar, true, 0.98f, true, true);
                bm.V3(uoaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            qpa qpaVar = this.D1;
            qpaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((cc6) uoaVar2.getLayoutManager()).g1(0, -uoaVar2.getPaddingTop());
                } else {
                    ((cc6) uoaVar2.getLayoutManager()).g1(0, this.B2 - uoaVar2.getPaddingTop());
                }
                qpaVar.E(n7Var2.getText().toString());
                return;
            }
            jc5 jc5Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                jc5Var.g1(0, 0);
            } else {
                jc5Var.g1(0, 0);
            }
        }
    }

    public void I0(View view) {
    }

    public void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public tpa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public tpa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, k0c k0cVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, k0cVar);
    }
}
