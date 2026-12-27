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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class bxa extends d01 implements a38 {
    public static final /* synthetic */ int S2 = 0;
    public final cwa A1;
    public t26 A2;
    public final rh5 B1;
    public int B2;
    public final rh5 C1;
    public boolean C2;
    public final em4 D1;
    public o8 D2;
    public final uwa E1;
    public int E2;
    public final zwa F1;
    public boolean F2;
    public final ywa G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final kx3 I2;
    public final byte J1;
    public final bb5 J2;
    public final hmb K1;
    public final go0 K2;
    public final Drawable L1;
    public final go0 L2;
    public final View[] M1;
    public final go0 M2;
    public final AnimatorSet[] N1;
    public final sd0 N2;
    public final fv6 O1;
    public final eo0 O2;
    public final HashMap P1;
    public final no0 P2;
    public final pwa Q1;
    public final eo0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final wk2 Y1;
    public final rx1 Z1;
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
    public final fwa l1;
    public boolean l2;
    public final gwa m1;
    public rwa m2;
    public final jo3 n1;
    public float n2;
    public final fwa o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final u79 r1;
    public final tn9 r2;
    public final FrameLayout s1;
    public final iz4 s2;
    public final i5b t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public z8b v2;
    public final LinearLayout w1;
    public TLRPC.Dialog w2;
    public AnimatorSet x1;
    public final nwa x2;
    public final oo9 y1;
    public ArrayList y2;
    public final cwa z1;
    public TL_stories.StoryItem z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bxa(Context context, rx1 rx1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, krd krdVar) {
        super(1, krdVar, context, true);
        byte b;
        int i;
        float f;
        cwa cwaVar;
        float f2;
        LinearLayout linearLayout;
        int i2;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.I1 = strArr;
        this.M1 = new View[2];
        this.N1 = new AnimatorSet[2];
        this.O1 = new fv6();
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
        this.A2 = t26.e;
        this.B2 = 4;
        this.C2 = true;
        this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        an.T(getWindow());
        bb5 d = this.Y0.d(new wva(this, b5));
        this.J2 = d;
        if (Build.VERSION.SDK_INT < 31 || !pxa.f()) {
            this.I2 = null;
            go0 go0Var = new go0(d, d, d);
            go0Var.j = this.Y0;
            this.L2 = go0Var;
            this.K2 = go0Var;
            this.M2 = go0Var;
        } else {
            kx3 kx3Var = new kx3(false);
            this.I2 = kx3Var;
            this.Y0.a(kx3Var);
            fb5 fb5Var = new fb5(d);
            fb5Var.f = d;
            fb5Var.d = kx3Var;
            fb5Var.e = -2;
            fb5 fb5Var2 = new fb5(d);
            fb5Var2.f = d;
            fb5Var2.d = kx3Var;
            fb5Var2.e = -3;
            go0 go0Var2 = new go0(fb5Var, fb5Var, fb5Var);
            this.K2 = go0Var2;
            go0Var2.k = true;
            int M = il6.e(262144) ? an.M(8.0f) : an.M(48.0f);
            go0Var2.d = M;
            go0Var2.e = M;
            go0Var2.j = this.Y0;
            go0 go0Var3 = new go0(fb5Var2, fb5Var2, fb5Var2);
            this.L2 = go0Var3;
            go0Var3.k = true;
            int M2 = an.M(48.0f);
            go0Var3.d = M2;
            go0Var3.e = M2;
            ea5 ea5Var = this.Y0;
            go0Var3.j = ea5Var;
            go0 go0Var4 = new go0(d, d, d);
            this.M2 = go0Var4;
            go0Var4.j = ea5Var;
        }
        this.K0 = krdVar;
        this.T1 = z4;
        this.a2 = an.X(context);
        this.b2 = z3;
        byte b6 = 3;
        if (z3) {
            this.K0 = new ta3(b6);
        }
        d.a(ord.u0(ord.X5, this.K0));
        this.Z1 = rx1Var;
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        this.L1 = e;
        int i5 = ord.b5;
        this.d0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(ord.u0(i5, this.K0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.Y = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            vh7 vh7Var = (vh7) arrayList.get(0);
            String q = dm3.q(kq7.w1(this.a).f2(vh7.E0(vh7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                qz6.w(sb, kq7.w1(this.a).S2, "/", q, "/");
                sb.append(vh7Var.i1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && vh7Var.J2()) {
                    strArr2[0] = w50.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.H1 = arrayList;
        this.G1 = new ywa(this, context);
        this.h2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.I = true;
        this.A0 = new qv(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                vh7 vh7Var2 = (vh7) this.H1.get(i6);
                if (vh7Var2.O4()) {
                    this.J1 = (byte) 3;
                } else if (vh7Var2.e4()) {
                    byte b7 = vh7Var2.k4() ? (byte) 2 : (byte) 1;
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
            nyc nycVar = new nyc();
            nycVar.id = ((vh7) arrayList.get(0)).i1();
            nycVar.channel = kq7.w1(this.a).j1(((vh7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(nycVar, new pk7(this, context, (byte) 29));
        }
        nwa nwaVar = new nwa(this, context);
        this.x2 = nwaVar;
        this.b = nwaVar;
        nwaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, this.A2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.k1 = frameLayout;
        frameLayout.setBackground(new owa(this));
        if (this.b2 && this.i2[1] != null) {
            pwa pwaVar = new pwa(this, context);
            this.Q1 = pwaVar;
            frameLayout.addView(pwaVar, tzg.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        iz4 iz4Var = new iz4(context, this.K0);
        this.s2 = iz4Var;
        hwa hwaVar = new hwa(this, b2);
        n7 n7Var = iz4Var.r;
        n7Var.addTextChangedListener(hwaVar);
        n7Var.setHint(qo6.M0(2131744996, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 26));
        iz4Var.setCloseButtonOnClickListener(new xva(this, b4));
        frameLayout.addView(iz4Var, tzg.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.t2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = ord.d5;
        qsd.l(aVar, 5, i8, this.K0);
        byte b8 = 6;
        qsd.l(aVar, 6, ord.k5, this.K0);
        qsd.l(aVar, 1, ord.t6, null);
        qsd.l(aVar, 3, ord.o8, null);
        aVar.setActionBarMenuOnItemClick(new q49(this, (byte) 16));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, tzg.e(-1, 58, 83));
        oo9 oo9Var = new oo9(context, this.K0);
        this.y1 = oo9Var;
        rh5 rh5Var = new rh5(4);
        this.C1 = rh5Var;
        oo9Var.setLayoutManager(rh5Var);
        rh5Var.O = new dwa(this, b3);
        oo9Var.setOnScrollListener(new ewa(this, b3));
        zwa zwaVar = new zwa(this, context);
        this.F1 = zwaVar;
        oo9Var.setAdapter(zwaVar);
        int i9 = ord.u5;
        qsd.l(oo9Var, 21, i9, this.K0);
        oo9Var.setVerticalScrollBarEnabled(false);
        oo9Var.setHorizontalScrollBarEnabled(false);
        oo9Var.setOverScrollMode(2);
        oo9Var.setSelectorDrawableColor(0);
        oo9Var.setItemSelectorColorProvider(new oga(b8));
        oo9Var.setPadding(0, 0, 0, an.M(48.0f));
        oo9Var.setClipToPadding(false);
        oo9Var.i(new rm3((byte) 11));
        oo9Var.setOnItemClickListener(new co9(this) { // from class: yva
            public final /* synthetic */ bxa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // co9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b4;
                TLRPC.Dialog dialog2 = null;
                bxa bxaVar = this.b;
                switch (b9) {
                    case 0:
                        iz4 iz4Var2 = bxaVar.s2;
                        HashMap hashMap = bxaVar.P1;
                        fv6 fv6Var = bxaVar.O1;
                        uwa uwaVar = bxaVar.E1;
                        zwa zwaVar2 = bxaVar.F1;
                        if (zwaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = bxaVar.w2;
                            if (dialog3 != null) {
                                fv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                bxaVar.S0(2);
                                if (bxaVar.F2 || bxaVar.G2) {
                                    if (((TLRPC.Dialog) uwaVar.e.f(dialog3.id)) == null) {
                                        uwaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = uwaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    uwaVar.f();
                                    bxaVar.u2 = false;
                                    iz4Var2.r.setText("");
                                    bxaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < bxaVar.F0().getChildCount(); i11++) {
                                    View childAt = bxaVar.F0().getChildAt(i11);
                                    if (childAt instanceof exa) {
                                        exa exaVar = (exa) childAt;
                                        if (exaVar.getCurrentDialog() == bxaVar.w2.id) {
                                            exaVar.d(null, false, true);
                                            exaVar.b(true, true);
                                        }
                                    }
                                }
                                bxaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = zwaVar2.E(i10);
                            if (E != null && (dialog = bxaVar.w2) != null) {
                                long j = dialog.id;
                                boolean F2 = kq7.w1(bxaVar.a).F2(j);
                                TLRPC.Dialog dialog4 = bxaVar.w2;
                                fv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                bxaVar.S0(2);
                                if (bxaVar.F2 || bxaVar.G2) {
                                    if (((TLRPC.Dialog) uwaVar.e.f(dialog4.id)) == null) {
                                        uwaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = uwaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    uwaVar.f();
                                    bxaVar.u2 = false;
                                    iz4Var2.r.setText("");
                                    bxaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < bxaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = bxaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof exa) {
                                        exa exaVar2 = (exa) childAt2;
                                        if (exaVar2.getCurrentDialog() == bxaVar.w2.id) {
                                            exaVar2.d(E, F2, true);
                                            exaVar2.b(true, true);
                                        }
                                    }
                                }
                                bxaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = bxaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                bxaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            ywa ywaVar = bxaVar.G1;
                            bxa bxaVar2 = ywaVar.O;
                            int i14 = ywaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = ywaVar.d.size();
                                    ArrayList arrayList5 = ywaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((qwa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = ywaVar.e.d;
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
                                    bxaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < bxaVar2.y2.size()) {
                                    TLObject tLObject2 = ((xr3) bxaVar2.y2.get(i16)).a;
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
        oo9Var.setVisibility(8);
        this.b.addView(oo9Var, tzg.e(-1, -1, 51));
        cwa cwaVar2 = new cwa(this, context, this.K0, b4);
        this.z1 = cwaVar2;
        cwaVar2.setSelectorDrawableColor(0);
        cwaVar2.setItemSelectorColorProvider(new oga(b8));
        cwaVar2.setPadding(0, 0, 0, an.M(48.0f));
        cwaVar2.setClipToPadding(false);
        getContext();
        rh5 rh5Var2 = new rh5(4);
        this.B1 = rh5Var2;
        cwaVar2.setLayoutManager(rh5Var2);
        this.N2 = new sd0(this, b);
        rh5Var2.O = new dwa(this, b4);
        cwaVar2.setHorizontalScrollBarEnabled(false);
        cwaVar2.setVerticalScrollBarEnabled(false);
        cwaVar2.setOverScrollMode(2);
        cwaVar2.i(new rm3(b));
        this.b.addView(cwaVar2, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        uwa uwaVar = new uwa(this, context);
        this.E1 = uwaVar;
        cwaVar2.setAdapter(uwaVar);
        qsd.l(cwaVar2, 21, i9, this.K0);
        cwaVar2.setOnItemClickListener(new co9(this) { // from class: yva
            public final /* synthetic */ bxa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // co9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b2;
                TLRPC.Dialog dialog2 = null;
                bxa bxaVar = this.b;
                switch (b9) {
                    case 0:
                        iz4 iz4Var2 = bxaVar.s2;
                        HashMap hashMap = bxaVar.P1;
                        fv6 fv6Var = bxaVar.O1;
                        uwa uwaVar2 = bxaVar.E1;
                        zwa zwaVar2 = bxaVar.F1;
                        if (zwaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = bxaVar.w2;
                            if (dialog3 != null) {
                                fv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                bxaVar.S0(2);
                                if (bxaVar.F2 || bxaVar.G2) {
                                    if (((TLRPC.Dialog) uwaVar2.e.f(dialog3.id)) == null) {
                                        uwaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = uwaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    uwaVar2.f();
                                    bxaVar.u2 = false;
                                    iz4Var2.r.setText("");
                                    bxaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < bxaVar.F0().getChildCount(); i11++) {
                                    View childAt = bxaVar.F0().getChildAt(i11);
                                    if (childAt instanceof exa) {
                                        exa exaVar = (exa) childAt;
                                        if (exaVar.getCurrentDialog() == bxaVar.w2.id) {
                                            exaVar.d(null, false, true);
                                            exaVar.b(true, true);
                                        }
                                    }
                                }
                                bxaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = zwaVar2.E(i10);
                            if (E != null && (dialog = bxaVar.w2) != null) {
                                long j = dialog.id;
                                boolean F2 = kq7.w1(bxaVar.a).F2(j);
                                TLRPC.Dialog dialog4 = bxaVar.w2;
                                fv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                bxaVar.S0(2);
                                if (bxaVar.F2 || bxaVar.G2) {
                                    if (((TLRPC.Dialog) uwaVar2.e.f(dialog4.id)) == null) {
                                        uwaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = uwaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    uwaVar2.f();
                                    bxaVar.u2 = false;
                                    iz4Var2.r.setText("");
                                    bxaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < bxaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = bxaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof exa) {
                                        exa exaVar2 = (exa) childAt2;
                                        if (exaVar2.getCurrentDialog() == bxaVar.w2.id) {
                                            exaVar2.d(E, F2, true);
                                            exaVar2.b(true, true);
                                        }
                                    }
                                }
                                bxaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = bxaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                bxaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            ywa ywaVar = bxaVar.G1;
                            bxa bxaVar2 = ywaVar.O;
                            int i14 = ywaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = ywaVar.d.size();
                                    ArrayList arrayList5 = ywaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((qwa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = ywaVar.e.d;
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
                                    bxaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < bxaVar2.y2.size()) {
                                    TLObject tLObject2 = ((xr3) bxaVar2.y2.get(i16)).a;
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
        cwaVar2.setOnScrollListener(new ewa(this, b4));
        this.Y0.b(cwaVar2);
        cwa cwaVar3 = new cwa(this, context, this.K0, b2);
        this.A1 = cwaVar3;
        cwaVar3.setItemSelectorColorProvider(new oga(b8));
        cwaVar3.setSelectorDrawableColor(0);
        cwaVar3.setPadding(0, 0, 0, an.M(48.0f));
        cwaVar3.setClipToPadding(false);
        getContext();
        em4 em4Var = new em4(4, 0, cwaVar3);
        this.D1 = em4Var;
        cwaVar3.setLayoutManager(em4Var);
        em4Var.O = new dwa(this, b2);
        cwaVar3.setOnItemClickListener(new co9(this) { // from class: yva
            public final /* synthetic */ bxa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // co9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void e(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b3;
                TLRPC.Dialog dialog2 = null;
                bxa bxaVar = this.b;
                switch (b9) {
                    case 0:
                        iz4 iz4Var2 = bxaVar.s2;
                        HashMap hashMap = bxaVar.P1;
                        fv6 fv6Var = bxaVar.O1;
                        uwa uwaVar2 = bxaVar.E1;
                        zwa zwaVar2 = bxaVar.F1;
                        if (zwaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = bxaVar.w2;
                            if (dialog3 != null) {
                                fv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                bxaVar.S0(2);
                                if (bxaVar.F2 || bxaVar.G2) {
                                    if (((TLRPC.Dialog) uwaVar2.e.f(dialog3.id)) == null) {
                                        uwaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = uwaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    uwaVar2.f();
                                    bxaVar.u2 = false;
                                    iz4Var2.r.setText("");
                                    bxaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < bxaVar.F0().getChildCount(); i11++) {
                                    View childAt = bxaVar.F0().getChildAt(i11);
                                    if (childAt instanceof exa) {
                                        exa exaVar = (exa) childAt;
                                        if (exaVar.getCurrentDialog() == bxaVar.w2.id) {
                                            exaVar.d(null, false, true);
                                            exaVar.b(true, true);
                                        }
                                    }
                                }
                                bxaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = zwaVar2.E(i10);
                            if (E != null && (dialog = bxaVar.w2) != null) {
                                long j = dialog.id;
                                boolean F2 = kq7.w1(bxaVar.a).F2(j);
                                TLRPC.Dialog dialog4 = bxaVar.w2;
                                fv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                bxaVar.S0(2);
                                if (bxaVar.F2 || bxaVar.G2) {
                                    if (((TLRPC.Dialog) uwaVar2.e.f(dialog4.id)) == null) {
                                        uwaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = uwaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    uwaVar2.f();
                                    bxaVar.u2 = false;
                                    iz4Var2.r.setText("");
                                    bxaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < bxaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = bxaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof exa) {
                                        exa exaVar2 = (exa) childAt2;
                                        if (exaVar2.getCurrentDialog() == bxaVar.w2.id) {
                                            exaVar2.d(E, F2, true);
                                            exaVar2.b(true, true);
                                        }
                                    }
                                }
                                bxaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = bxaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                bxaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            ywa ywaVar = bxaVar.G1;
                            bxa bxaVar2 = ywaVar.O;
                            int i14 = ywaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = ywaVar.d.size();
                                    ArrayList arrayList5 = ywaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((qwa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = ywaVar.e.d;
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
                                    bxaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < bxaVar2.y2.size()) {
                                    TLObject tLObject2 = ((xr3) bxaVar2.y2.get(i16)).a;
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
        cwaVar3.setHasFixedSize(true);
        cwaVar3.setItemAnimator(null);
        cwaVar3.setHorizontalScrollBarEnabled(false);
        cwaVar3.setVerticalScrollBarEnabled(false);
        cwaVar3.setOnScrollListener(new ewa(this, b2));
        cwaVar3.i(new rm3((byte) 13));
        cwaVar3.setAdapter(this.G1);
        qsd.l(cwaVar3, 21, i9, this.K0);
        this.r2 = new tn9(cwaVar3, true);
        it4 it4Var = new it4(context, this.K0);
        it4Var.setViewType(12);
        hmb hmbVar = new hmb(context, it4Var, 1, this.K0);
        this.K1 = hmbVar;
        hmbVar.addView(it4Var, 0);
        hmbVar.setAnimateLayoutChange(true);
        hmbVar.e(false, false);
        boolean z5 = this.b2;
        x8b x8bVar = hmbVar.d;
        if (z5) {
            qsd.X(x8bVar, ord.Wg, this.K0);
        }
        x8bVar.setText(qo6.M0(2131747736, null));
        cwaVar3.setEmptyView(hmbVar);
        cwaVar3.setHideIfEmpty(false);
        cwaVar3.a2 = true;
        cwaVar3.b2 = false;
        this.b.addView(hmbVar, tzg.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(cwaVar3, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        u79 u79Var = new u79(b8, context, this);
        this.r1 = u79Var;
        this.b.addView(u79Var, tzg.e(-1, e38.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.i1(), 51);
        layoutParams.topMargin = an.M((!this.b2 || this.i2[1] == null) ? 58.0f : 111.0f);
        this.M1[0] = new View(context);
        View view = this.M1[0];
        int i10 = ord.P5;
        qsd.h(i10, this.K0, view);
        this.M1[0].setAlpha(0.0f);
        this.M1[0].setTag(1);
        this.b.addView(this.M1[0], layoutParams);
        this.b.addView(frameLayout, tzg.e(-1, (!this.b2 || this.i2[1] == null) ? 58 : e38.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, an.i1(), 83);
        layoutParams2.bottomMargin = an.M(48.0f);
        this.M1[1] = new View(context);
        qsd.h(i10, this.K0, this.M1[1]);
        this.M1[1].setLayoutParams(layoutParams2);
        if (this.h2 || this.i2[0] != null) {
            f = 4.0f;
            if (this.b2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.p1 = frameLayout2;
                f2 = 9.0f;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.s1 = frameLayout3;
                frameLayout2.addView(frameLayout3, tzg.d(-1, -1.0f, e38.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, tzg.e(-1, -1, e38.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                m6h.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new vva(this, (byte) 4));
                i5b i5bVar = new i5b(context);
                this.t1 = i5bVar;
                i5bVar.setTextSize(15);
                qsd.W(i5bVar, ord.Cl, this.K0);
                i5bVar.setEllipsizeByGradient(true);
                R0();
                linearLayout3.addView(i5bVar, tzg.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                qsd.X(textView, ord.A6, this.K0);
                textView.setText(qo6.M0(2131751690, null).toUpperCase());
                textView.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
                textView.setTypeface(an.o());
                textView.setGravity(17);
                int i11 = ord.c6;
                e4a W = ord.W(ord.u0(i11, this.K0), 4, 4);
                msd M3 = qsd.M(i11);
                krd krdVar2 = this.K0;
                textView.setBackground(W);
                cwaVar = cwaVar3;
                qsd.j(textView, W, null, M3, krdVar2);
                linearLayout3.addView(textView, tzg.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new vva(this, (byte) 5));
                m6h.a(textView);
                this.b.addView(frameLayout2, tzg.e(-1, 58, 83));
                ArrayList arrayList2 = this.H1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((vh7) this.H1.get(0)).k != null && ((vh7) this.H1.get(0)).k.forwards > 0) {
                    final vh7 vh7Var3 = (vh7) this.H1.get(0);
                    if (yg2.N(kq7.w1(this.a).O0(Long.valueOf(-vh7.E0(vh7Var3.k)))) && !vh7.x3(vh7Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = de9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: bwa
                            public final /* synthetic */ bxa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                vh7 vh7Var4 = vh7Var3;
                                bxa bxaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = bxaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            bxaVar.dismiss();
                                            eVar.presentFragment(new gk7(vh7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = bxaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            bxaVar.dismiss();
                                            eVar2.presentFragment(new gk7(vh7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), an.M(4.0f));
                        e4a W2 = ord.W(ord.u0(i11, this.K0), 6, 6);
                        msd M4 = qsd.M(i11);
                        krd krdVar3 = this.K0;
                        linearLayout.setBackground(W2);
                        qsd.j(linearLayout, W2, null, M4, krdVar3);
                        m6h.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = ord.El;
                        qsd.s(imageView, i12, this.K0, PorterDuff.Mode.SRC_IN);
                        linearLayout.addView(imageView, tzg.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        qsd.X(textView2, i12, this.K0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(qo6.E(vh7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, tzg.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, tzg.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, tzg.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, tzg.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                cwaVar = cwaVar3;
                f2 = 9.0f;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.p1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.s1 = frameLayout5;
                frameLayout4.addView(frameLayout5, tzg.d(-1, -1.0f, e38.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = ord.c6;
                e4a W3 = ord.W(ord.u0(i13, this.K0), 20, 20);
                msd M5 = qsd.M(i13);
                krd krdVar4 = this.K0;
                textView3.setBackground(W3);
                qsd.j(textView3, W3, null, M5, krdVar4);
                qsd.X(textView3, this.b2 ? ord.Yg : ord.h5, this.K0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                textView3.setTypeface(an.o());
                textView3.setGravity(17);
                if (!this.b2 || this.i2[1] == null) {
                    textView3.setText(qo6.M0(2131751685, null).toUpperCase());
                } else {
                    textView3.setText(qo6.M0(2131742832, null).toUpperCase());
                }
                textView3.setOnClickListener(new vva(this, (byte) 6));
                frameLayout5.addView(textView3, tzg.e(-1, -1, e38.D1));
                this.b.addView(frameLayout4, tzg.e(-1, 58, 87));
                ArrayList arrayList3 = this.H1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((vh7) this.H1.get(0)).k != null && ((vh7) this.H1.get(0)).k.forwards > 0) {
                    final vh7 vh7Var4 = (vh7) this.H1.get(0);
                    if (yg2.N(kq7.w1(this.a).O0(Long.valueOf(-vh7.E0(vh7Var4.k)))) && !vh7.x3(vh7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.w1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        e4a W4 = ord.W(ord.u0(this.b2 ? ord.Ng : i13, this.K0), 20, 20);
                        msd M6 = qsd.M(this.b2 ? ord.Ng : i13);
                        krd krdVar5 = this.K0;
                        linearLayout4.setBackground(W4);
                        qsd.j(linearLayout4, W4, null, M6, krdVar5);
                        frameLayout5.addView(linearLayout4, tzg.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: bwa
                            public final /* synthetic */ bxa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                vh7 vh7Var42 = vh7Var4;
                                bxa bxaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = bxaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            bxaVar.dismiss();
                                            eVar.presentFragment(new gk7(vh7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = bxaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            bxaVar.dismiss();
                                            eVar2.presentFragment(new gk7(vh7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        qsd.s(imageView2, this.b2 ? ord.Yg : ord.h5, this.K0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, tzg.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(vh7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        qsd.X(textView4, this.b2 ? ord.Yg : ord.h5, this.K0);
                        textView4.setGravity(16);
                        textView4.setTypeface(an.o());
                        linearLayout4.addView(textView4, tzg.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.M1[1].setAlpha(0.0f);
            cwaVar = cwaVar3;
            f = 4.0f;
            f2 = 9.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.u1 = frameLayout6;
        this.b.addView(frameLayout6, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.s1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.v1 = frameLayout7;
        this.b.addView(frameLayout7, tzg.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        fwa fwaVar = new fwa(this, context, (byte) 0);
        this.l1 = fwaVar;
        fwaVar.setWillNotDraw(false);
        fwaVar.setAlpha(0.0f);
        fwaVar.setVisibility(4);
        this.b.addView(fwaVar, tzg.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        fwaVar.setOnTouchListener(new q72((byte) 20));
        uz0 uz0Var = this.c;
        boolean z6 = an.B(ord.u0(ord.b5, this.K0)) > 0.721f;
        this.R2 = z6;
        an.o3(uz0Var, z6);
        gwa gwaVar = new gwa(this, context, nwaVar, this.K0);
        this.m1 = gwaVar;
        gwaVar.N = true;
        if (this.b2) {
            o04 editText = gwaVar.getEditText();
            int i14 = ord.Wg;
            editText.setTextColor(ord.u0(i14, this.K0));
            gwaVar.getEditText().setCursorColor(ord.u0(i14, this.K0));
        }
        gwaVar.setHint(qo6.M0(2131745018, null));
        gwaVar.v();
        gwaVar.setPadding(0, 0, an.M(84.0f), 0);
        fwaVar.addView(gwaVar, tzg.e(-1, -2, 51));
        fwaVar.setClipChildren(false);
        fwaVar.setClipToPadding(false);
        gwaVar.setClipChildren(false);
        gwaVar.getEditText().addTextChangedListener(new hwa(this, (byte) 0));
        fwa fwaVar2 = new fwa(this, context, (byte) 1);
        this.o1 = fwaVar2;
        fwaVar2.setFocusable(true);
        fwaVar2.setFocusableInTouchMode(true);
        fwaVar2.setVisibility(4);
        fwaVar2.setScaleX(0.2f);
        fwaVar2.setScaleY(0.2f);
        fwaVar2.setAlpha(0.0f);
        this.b.addView(fwaVar2, tzg.e(e38.u1, 50, 85));
        jo3 jo3Var = new jo3(this, context, this.K0);
        this.n1 = jo3Var;
        int M7 = an.M(52.0f);
        int M8 = an.M(38.0f);
        jo3Var.O = M7;
        jo3Var.P = M8;
        float M9 = an.M(1.0f);
        float M10 = an.M(6.0f);
        jo3Var.S = M9;
        jo3Var.T = M10;
        jo3Var.w0 = true;
        fwaVar2.addView(jo3Var, tzg.g());
        jo3Var.setOnClickListener(new vva(this, (byte) 0));
        jo3Var.setOnLongClickListener(new yu(this, (byte) 17));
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
            int i15 = ord.c6;
            e4a W5 = ord.W(ord.u0(i15, this.K0), 6, 6);
            msd M11 = qsd.M(i15);
            krd krdVar6 = this.K0;
            linearLayout5.setBackground(W5);
            qsd.j(linearLayout5, W5, null, M11, krdVar6);
            wk2 wk2Var = new wk2(24, this.K0, context);
            this.Y1 = wk2Var;
            wk2Var.b(ord.b7, ord.d7, ord.e7);
            wk2Var.setDrawUnchecked(true);
            wk2Var.a(false, false);
            wk2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(wk2Var, tzg.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            qsd.X(textView5, i8, this.K0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(qo6.Z(2131743027, an.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, tzg.t(-2, -2, 16, 9, 0, 0, 0));
            m6h.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new vva(this, (byte) 1));
            frameLayout8.addView(linearLayout5, tzg.e(-2, -2, 17));
            if (this.p1 == null) {
                View view2 = new View(context);
                qsd.h(ord.X6, this.K0, view2);
                frameLayout8.addView(view2, tzg.a(-1.0f, this.b2 ? 0.66f : 1.0f / an.p, 55));
            }
            this.b.addView(frameLayout8, tzg.e(-1, 58, 83));
            if (this.p1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        no0 no0Var = new no0(this.M2.b(u79Var, null));
        this.P2 = no0Var;
        if (pxa.f()) {
            il6.e(262144);
        }
        no0Var.b(an.M(72.0f), true);
        eo0 b11 = this.L2.b(this.x2, r1g.f(this.K0));
        this.O2 = b11;
        b11.X = true;
        b11.t(an.M(29.0f), an.M(29.0f), 0.0f, 0.0f);
        b11.v(an.M(32.0f));
        b11.V.g = 0.4f;
        b11.o();
        eo0 b12 = this.K2.b(fwaVar, r1g.f(this.K0));
        this.Q2 = b12;
        b12.s(an.M(22.0f));
        b12.r(an.M(f2));
        fwaVar.setPadding(an.M(f2), an.M(7.0f), an.M(f2), an.M(7.0f));
        FrameLayout frameLayout9 = this.s1;
        if (frameLayout9 != null) {
            eo0 b13 = this.K2.b(frameLayout9, r1g.f(this.K0));
            b13.r(an.M(f2));
            b13.s(an.M(22.0f));
            this.s1.setBackground(b13);
            this.s1.setPadding(an.M(f2), an.M(f2), an.M(f2), an.M(f2));
        }
        FrameLayout frameLayout10 = this.W1;
        if (frameLayout10 != null) {
            eo0 b14 = this.K2.b(frameLayout10, r1g.f(this.K0));
            b14.r(an.M(f2));
            b14.s(an.M(22.0f));
            this.W1.setBackground(b14);
            this.W1.setPadding(an.M(f2), an.M(f2), an.M(f2), an.M(f2));
        }
        S0(0);
        zp3.F4(k5.a(this.a));
        if (uwaVar.d.isEmpty()) {
            e38.f(this.a).b(this, e38.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        at7.b0(i16).a.b(new av(i16, (int) b15, (Object) new iwa(this), (byte) 5));
        q57.e0(this.a).Q0(true);
        this.Y0.i(this.b);
        this.Y0.a = new wva(this, b15);
        an.V3(1.0f, cwaVar2, true, false);
        an.V3(1.0f, cwaVar, false, false);
        uz0 uz0Var2 = this.c;
        wva wvaVar = new wva(this, (byte) 1);
        WeakHashMap weakHashMap = sne.a;
        kne.i(uz0Var2, wvaVar);
    }

    public static bxa C0(Context context, vh7 vh7Var, String str, boolean z, String str2) {
        return new bxa(context, vh7Var != null ? qz6.s(vh7Var) : null, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, krd krdVar) {
        int u0 = ord.u0(i, krdVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            qsd.R(childAt, ord.W(u0, i4, i3), null, qsd.M(i), krdVar);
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
                if ((childAt instanceof exa) && ((exa) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            z8b z8bVar = this.v2;
            if (z8bVar != null) {
                z8bVar.d();
            }
            F0().setVisibility(0);
            iz4 iz4Var = this.s2;
            iz4Var.setVisibility(0);
            n7 n7Var = iz4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                an.J3(n7Var);
            }
            int[] iArr = new int[2];
            z8b z8bVar2 = new z8b(new mt4(1000.0f));
            a9b a9bVar = new a9b(0.0f);
            rx1 rx1Var = this.Z1;
            a9bVar.b((rx1Var == null || !rx1Var.b) ? 800.0f : 10.0f);
            a9bVar.a(1.0f);
            z8bVar2.m = a9bVar;
            this.v2 = z8bVar2;
            z8bVar2.b(new uva(this, (exa) view, iArr, b));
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
            rwa rwaVar = this.m2;
            if ((rwaVar == null || !rwaVar.s0()) && (this.a2 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.a2).I0(new kd4((byte) 7, z));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // d01
    public void C() {
        super.C();
        gwa gwaVar = this.m1;
        if (gwaVar != null) {
            gwaVar.q();
        }
    }

    public final int D0() {
        cwa cwaVar = this.z1;
        if (cwaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = cwaVar.getChildAt(0);
        yn9 yn9Var = (yn9) cwaVar.J(childAt);
        if (yn9Var == null) {
            return -1000;
        }
        int paddingTop = cwaVar.getPaddingTop();
        if (yn9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String E0() {
        String str;
        String[] strArr = this.i2;
        pwa pwaVar = this.Q1;
        if (pwaVar != null) {
            str = strArr[pwaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        wk2 wk2Var = this.Y1;
        if (wk2Var != null && wk2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", an.o0(this.V1)).build().toString();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final oo9 F0() {
        return (this.F2 || this.G2) ? this.A1 : this.z1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        oo9 oo9Var = this.y1;
        oo9Var.setPivotX(width);
        oo9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        oo9Var.setScaleX(f3);
        oo9Var.setScaleY(f3);
        oo9Var.setAlpha(f);
        oo9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        iz4 iz4Var = this.s2;
        iz4Var.setPivotX(iz4Var.getWidth() / 2.0f);
        iz4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        iz4Var.setScaleX(f6);
        iz4Var.setScaleY(f6);
        iz4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-an.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(an.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(an.M(16.0f) * f5);
        aVar.setAlpha(f);
        oo9Var.getLocationInWindow(iArr);
        float interpolation = d93.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof exa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < oo9Var.getChildCount(); i2++) {
            View childAt2 = oo9Var.getChildAt(i2);
            if (childAt2 instanceof lxa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((oo9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new lwa(this, z, b));
        animatorSetArr[0].start();
    }

    @Override // d01
    public final int K() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    public final void K0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList m;
        xwa xwaVar;
        if (dialog instanceof twa) {
            I0(view);
            return;
        }
        if (((view instanceof exa) && ((exa) view).J) || ((view instanceof pc9) && ((pc9) view).r0)) {
            O0(dialog.id, view);
            return;
        }
        oo9 oo9Var = this.y1;
        if (oo9Var.getVisibility() != 8 || (activity = this.a2) == null) {
            return;
        }
        boolean y = dm3.y(dialog.id);
        byte b = this.J1;
        if (y) {
            TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-dialog.id));
            if (yg2.T(O0) && !O0.megagroup) {
                TLRPC.Chat O02 = kq7.w1(this.a).O0(Long.valueOf(-dialog.id));
                if ((!yg2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = qo6.M0(2131745152, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    if (b == 3) {
                        if (yg2.P(10, O0)) {
                            dfVar.X = qo6.M0(2131751007, null);
                        } else {
                            dfVar.X = qo6.M0(2131751008, null);
                        }
                    } else if (b != 2) {
                        dfVar.X = qo6.M0(2131752376, null);
                    } else if (this.h2) {
                        dfVar.X = qo6.M0(2131746151, null);
                    } else if (yg2.P(10, O0)) {
                        dfVar.X = qo6.M0(2131751015, null);
                    } else {
                        dfVar.X = qo6.M0(2131751016, null);
                    }
                    g19.z(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (dm3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M02 = qo6.M0(2131745152, null);
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.V = M02;
            if (b == 3) {
                dfVar2.X = qo6.M0(2131743537, null);
            } else if (b != 0) {
                dfVar2.X = qo6.M0(2131746740, null);
            } else {
                dfVar2.X = qo6.M0(2131748746, null);
            }
            g19.z(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        fv6 fv6Var = this.O1;
        if (fv6Var.h(j) >= 0) {
            fv6Var.l(dialog.id);
            this.P1.remove(dialog);
            if (view instanceof pc9) {
                ((pc9) view).s(false, true);
            } else if (view instanceof exa) {
                ((exa) view).b(false, true);
            }
            S0(1);
        } else {
            TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(dialog.id));
            TLRPC.Chat O03 = kq7.w1(this.a).O0(Long.valueOf(-dialog.id));
            if ((zfe.w(b2) && (((m = kq7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !kq7.w1(this.a).m4.f(-b2.id))) || (dm3.y(dialog.id) && (yg2.c0(O03) || (yg2.p0(O03) && yg2.A(this.a, O03, 24))))) {
                this.w2 = dialog;
                this.C1.g1(0, this.j2 - oo9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                jwa jwaVar = new jwa(this, dialog, atomicReference, view);
                atomicReference.set(new l69((Object) this, (Object) atomicReference, (Object) jwaVar, (Object) dialog, (byte) 24));
                e38 f = e38.f(this.a);
                int i = e38.z5;
                f.a(jwaVar, i);
                ArrayList m2 = kq7.w1(this.a).m4.m(-dialog.id);
                int i2 = this.a;
                if (m2 != null) {
                    jwaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    kq7.w1(i2).m4.p(-dialog.id);
                    an.i3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            fv6Var.k(dialog.id, dialog);
            if (view instanceof pc9) {
                ((pc9) view).s(true, true);
            } else if (view instanceof exa) {
                ((exa) view).b(true, true);
            }
            S0(2);
            long j2 = mfe.h(this.a).n;
            if (this.F2) {
                uwa uwaVar = this.E1;
                fv6 fv6Var2 = uwaVar.e;
                ArrayList arrayList = uwaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) fv6Var2.f(dialog.id);
                if (dialog2 == null) {
                    uwaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                uwaVar.f();
                this.u2 = false;
                iz4 iz4Var = this.s2;
                iz4Var.r.setText("");
                z0(false);
                an.x1(iz4Var.r);
            }
        }
        ywa ywaVar = this.G1;
        if (ywaVar == null || (xwaVar = ywaVar.L) == null) {
            return;
        }
        xwaVar.m(0, xwaVar.b());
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
            fv6 fv6Var = this.O1;
            int m = fv6Var.m();
            fwa fwaVar = this.l1;
            gwa gwaVar = this.m1;
            if (i3 >= m) {
                Editable text = gwaVar.getText();
                v04 v04Var = gwaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = q57.e0(this.a).Z(charSequenceArr, true, true);
                wk2 wk2Var = this.Y1;
                int i4 = (wk2Var == null || !wk2Var.a.q) ? -1 : this.V1;
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i = 0;
                    while (i2 < fv6Var.m()) {
                        long j = fv6Var.j(i2);
                        long Q1 = kq7.w1(this.a).Q1(j);
                        if (Q1 <= 0) {
                            Q1 = dm3.j(kq7.w1(this.a).T2(j));
                        }
                        if (fwaVar.getTag() != null && v04Var.length() > 0 && Q1 > 0) {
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
                    pwa pwaVar = this.Q1;
                    ?? r9 = pwaVar != null ? pwaVar.e : 0;
                    if (this.z2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < fv6Var.m()) {
                            long j2 = fv6Var.j(i5);
                            long Q12 = kq7.w1(this.a).Q1(j2);
                            if (Q12 <= 0) {
                                Q12 = dm3.j(kq7.w1(this.a).T2(j2));
                            }
                            int i7 = i2;
                            if (this.z2 != null && fwaVar.getTag() != null && v04Var.length() > 0 && charSequenceArr[i7] != null && Q12 > 0) {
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
                            for (int i9 = 0; i9 < fv6Var.m(); i9++) {
                                long j3 = fv6Var.j(i9);
                                long Q13 = kq7.w1(this.a).Q1(j3);
                                if (Q13 <= 0) {
                                    Q13 = dm3.j(kq7.w1(this.a).T2(j3));
                                }
                                if (fwaVar.getTag() != null && v04Var.length() > 0 && Q13 > 0) {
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
                dl.Z(this.a, arrayList, i, new qhe() { // from class: awa
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [krd] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // qhe
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        vh7 vh7Var;
                        gwa gwaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        vh7 vh7Var2;
                        upa b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        vh7 vh7Var3;
                        vh7 vh7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        bxa bxaVar = bxa.this;
                        String[] strArr2 = bxaVar.I1;
                        fwa fwaVar2 = bxaVar.l1;
                        gwa gwaVar3 = bxaVar.m1;
                        HashMap hashMap3 = bxaVar.P1;
                        Long l3 = 0L;
                        fv6 fv6Var2 = bxaVar.O1;
                        ArrayList arrayList4 = bxaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= fv6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = fv6Var2.j(i15);
                                boolean F2 = kq7.w1(bxaVar.a).F2(j7);
                                fwa fwaVar3 = fwaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.f(j7));
                                if (tL_forumTopic2 == null || !F2) {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = dm3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    vh7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    vh7Var3 = new vh7(bxaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (vh7Var3 != null) {
                                    vh7Var3.p = true;
                                }
                                if (fwaVar3.getTag() == null || gwaVar3.a.length() <= 0) {
                                    vh7Var4 = vh7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    vh7Var4 = vh7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    upa b2 = upa.b(charSequence == null ? null : charSequence.toString(), j7, vh7Var4, vh7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    wpa.B(bxaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = wpa.B(bxaVar.a).p0(bxaVar.H1, j7, !bxaVar.C2, false, z10, 0, 0, vh7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (fv6Var2.m() == 1) {
                                    dl.q0(p0, r11, bxaVar.Z1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                fwaVar2 = fwaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) fv6Var2.f(longValue2);
                                fv6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!fv6Var2.i()) {
                                bxaVar.H0(fv6Var2, arrayList2.size(), fv6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            pwa pwaVar2 = bxaVar.Q1;
                            ?? r12 = pwaVar2 != null ? pwaVar2.e : 0;
                            if (bxaVar.z2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < fv6Var2.m()) {
                                    long j8 = fv6Var2.j(i17);
                                    boolean F22 = kq7.w1(bxaVar.a).F2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !F22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = dm3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || F22) {
                                        i13 = i17;
                                        l = l6;
                                        vh7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        vh7Var2 = new vh7(bxaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (bxaVar.z2 != null) {
                                        if (fwaVar2.getTag() != null && gwaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            vh7 vh7Var5 = vh7Var2;
                                            vh7Var2 = vh7Var5;
                                            wpa.B(bxaVar.a).q0(upa.b(charSequenceArr3[0].toString(), j8, null, vh7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = upa.b(null, j8, vh7Var2, vh7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = bxaVar.z2;
                                    } else if (fwaVar2.getTag() == null || gwaVar3.a.length() <= 0) {
                                        b = upa.b(strArr[r12], j8, vh7Var2, vh7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = upa.b(charSequence2 == null ? null : charSequence2.toString(), j8, vh7Var2, vh7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    wpa.B(bxaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < fv6Var2.m()) {
                                    long j9 = fv6Var2.j(i18);
                                    boolean F23 = kq7.w1(bxaVar.a).F2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !F23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = dm3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || F23) {
                                        z3 = z14;
                                        c = 0;
                                        vh7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        vh7Var = new vh7(bxaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (fwaVar2.getTag() == null || gwaVar3.a.length() <= 0) {
                                        gwaVar2 = gwaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        upa b3 = upa.b(charSequence3 == null ? null : charSequence3.toString(), j9, vh7Var, vh7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            gwaVar2 = gwaVar3;
                                            longValue = 0;
                                        } else {
                                            gwaVar2 = gwaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        wpa.B(bxaVar.a).q0(b3);
                                    }
                                    vh7 vh7Var6 = vh7Var;
                                    upa b4 = upa.b(strArr2[r12], j9, vh7Var6, vh7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    wpa.B(bxaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    gwaVar3 = gwaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                bxaVar.H0(fv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            bxaVar.H0(fv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(fv6Var2.n(i11)), !z2);
                        }
                        rwa rwaVar = bxaVar.m2;
                        if (rwaVar != null) {
                            rwaVar.z();
                        }
                        bxaVar.dismiss();
                    }
                });
                return;
            }
            if (dl.h(getContext(), this.a, fv6Var.j(i3), fwaVar.getTag() != null && gwaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void N0(boolean z) {
        fwa fwaVar = this.l1;
        byte b = 1;
        if (z == (fwaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        fwaVar.setTag(z ? 1 : null);
        gwa gwaVar = this.m1;
        if (gwaVar.getEditText().isFocused()) {
            an.x1(gwaVar.getEditText());
        }
        gwaVar.m(true);
        FrameLayout frameLayout = this.W1;
        fwa fwaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            fwaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            fwaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = sne.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = sne.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(fwaVar, (Property<fwa, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(fwaVar2, (Property<fwa, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(fwaVar2, (Property<fwa, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(fwaVar2, (Property<fwa, Float>) property, z ? 1.0f : 0.0f));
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
        this.x1.addListener(new lwa(this, z, b));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        int i = -this.B2;
        this.B2 = i;
        an.F3(i, view, null);
        oz0.H.a();
        String r = j >= 0 ? zfe.r(kq7.w1(this.a).b2(Long.valueOf(j))) : "";
        boolean T3 = kq7.w1(this.a).T3();
        krd krdVar = this.K0;
        byte b = 1;
        FrameLayout frameLayout = this.u1;
        (T3 ? new x51(frameLayout, krdVar).Q(R.raw.star_premium_2, 36, an.X2(qo6.a0(null, null, 2131743209, r))) : new x51(frameLayout, krdVar).K(R.raw.star_premium_2, an.X2(qo6.a0(null, null, 2131743209, r)), qo6.M0(2131743208, null), new xva(this, b))).j();
    }

    public final void P0() {
        kb kbVar;
        fwa fwaVar = this.l1;
        if (fwaVar == null) {
            return;
        }
        gwa gwaVar = this.m1;
        if (gwaVar == null || !gwaVar.o()) {
            nwa nwaVar = this.x2;
            if (nwaVar != null && (kbVar = nwaVar.L) != null && !kbVar.f) {
                Typeface typeface = an.a;
            }
        } else {
            gwaVar.getEmojiPaddingShown();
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
        fwaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        if (this.l2) {
            return;
        }
        boolean z = this.F2;
        cwa cwaVar = this.z1;
        cwa cwaVar2 = this.A1;
        cwa cwaVar3 = z ? cwaVar2 : cwaVar;
        if (cwaVar3.getChildCount() > 0) {
            View childAt = cwaVar3.getChildAt(0);
            for (int i = 0; i < cwaVar3.getChildCount(); i++) {
                if (cwaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = cwaVar3.getChildAt(i);
                }
            }
            yn9 yn9Var = (yn9) cwaVar3.J(childAt);
            int top = childAt.getTop() - an.M(8.0f);
            int i2 = (top <= 0 || yn9Var == null || yn9Var.b() != 0) ? 0 : top;
            if (top < 0 || yn9Var == null || yn9Var.b() != 0) {
                this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                J0(true);
                top = i2;
            } else {
                this.E2 = childAt.getTop();
                J0(false);
            }
            oo9 oo9Var = this.y1;
            if (oo9Var.getVisibility() == 0) {
                if (oo9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = oo9Var.getChildAt(0);
                for (int i3 = 0; i3 < oo9Var.getChildCount(); i3++) {
                    if (oo9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = oo9Var.getChildAt(i3);
                    }
                }
                yn9 yn9Var2 = (yn9) oo9Var.J(childAt2);
                int top2 = childAt2.getTop() - an.M(8.0f);
                int i4 = (top2 <= 0 || yn9Var2 == null || yn9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || yn9Var2 == null || yn9Var2.b() != 0) {
                    this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    J0(true);
                    top2 = i4;
                } else {
                    this.E2 = childAt2.getTop();
                    J0(false);
                }
                top = an.Y1(oo9Var.getAlpha(), top, top2);
            }
            int i5 = this.j2;
            if (i5 != top) {
                this.k2 = i5;
                float f = top;
                int i6 = (int) (this.n2 + f);
                this.j2 = i6;
                cwaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.n2 + f);
                this.j2 = i7;
                cwaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.n2);
                this.j2 = i8;
                oo9Var.setTopGlowOffset(i8);
                this.k1.setTranslationY(this.j2 + this.n2);
                this.K1.setTranslationY(this.j2 + this.n2);
                this.b.invalidate();
            }
        }
    }

    public final void R0() {
        i5b i5bVar = this.t1;
        if (i5bVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            i5bVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        fv6 fv6Var = this.O1;
        if (fv6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.l1.getTag();
        gwa gwaVar = this.m1;
        if (tag != null && gwaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < fv6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) fv6Var.n(i2)).id;
            long Q1 = kq7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = dm3.j(kq7.w1(this.a).T2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, fv6Var.m());
        boolean z = i != 0;
        jo3 jo3Var = this.n1;
        jo3Var.g(max, z);
        jo3Var.i(size, j, i != 0);
        N0(true);
        gwaVar.setPadding(0, 0, Math.max(an.M(84.0f), jo3Var.l()), 0);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.r;
        if (i == i3) {
            uwa uwaVar = this.E1;
            if (uwaVar != null) {
                uwaVar.E();
            }
            e38.f(this.a).n(this, i3);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        gwa gwaVar = this.m1;
        if (gwaVar != null) {
            an.x1(gwaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        e38.f(this.a).n(this, e38.r);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            bb5 bb5Var = this.J2;
            if (bb5Var != null) {
                bb5Var.a(ord.u0(ord.X5, this.K0));
            }
            uz0 uz0Var = this.c;
            if (uz0Var != null) {
                boolean z = an.B(ord.u0(ord.b5, this.K0)) > 0.721f;
                if (z != this.R2) {
                    this.R2 = z;
                    an.o3(uz0Var, z);
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        gwa gwaVar = this.m1;
        if (gwaVar == null || !gwaVar.e) {
            super.onBackPressed();
        } else {
            gwaVar.m(true);
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        iz4 iz4Var = this.s2;
        n7 n7Var = iz4Var.r;
        n7 n7Var2 = iz4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        cwa cwaVar = this.z1;
        cwa cwaVar2 = this.A1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.G2)) {
            this.u2 = true;
            if (this.w2 == null) {
                an.Y3(cwaVar, false, 0.98f, true, true);
                an.W3(cwaVar2, true);
            }
        } else {
            if (this.w2 == null) {
                an.Y3(cwaVar, true, 0.98f, true, true);
                an.W3(cwaVar2, false);
            }
            z2 = false;
        }
        if (this.F2 != z2 || z) {
            this.F2 = z2;
            ywa ywaVar = this.G1;
            ywaVar.f();
            this.E1.f();
            boolean z3 = this.F2;
            int i = this.E2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((xh6) cwaVar2.getLayoutManager()).g1(0, -cwaVar2.getPaddingTop());
                } else {
                    ((xh6) cwaVar2.getLayoutManager()).g1(0, this.E2 - cwaVar2.getPaddingTop());
                }
                ywaVar.E(n7Var2.getText().toString());
                return;
            }
            rh5 rh5Var = this.B1;
            if (i == Integer.MAX_VALUE) {
                rh5Var.g1(0, 0);
            } else {
                rh5Var.g1(0, 0);
            }
        }
    }

    public void I0(View view) {
    }

    public void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public bxa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public bxa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, krd krdVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, krdVar);
    }
}
