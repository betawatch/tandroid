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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class rma extends dz0 implements uv7 {
    public static final /* synthetic */ int S2 = 0;
    public final sla A1;
    public dx5 A2;
    public final nd5 B1;
    public int B2;
    public final nd5 C1;
    public boolean C2;
    public final li4 D1;
    public m8 D2;
    public final kma E1;
    public int E2;
    public final pma F1;
    public boolean F2;
    public final oma G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final iu3 I2;
    public final byte J1;
    public final z65 J2;
    public final zab K1;
    public final kn0 K2;
    public final Drawable L1;
    public final kn0 L2;
    public final View[] M1;
    public final kn0 M2;
    public final AnimatorSet[] N1;
    public final cd0 N2;
    public final xo6 O1;
    public final in0 O2;
    public final HashMap P1;
    public final rn0 P2;
    public final fma Q1;
    public final in0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final ji2 Y1;
    public final yv1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public c0c e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final vla l1;
    public boolean l2;
    public final wla m1;
    public hma m2;
    public final ll3 n1;
    public float n2;
    public final vla o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final cu8 r1;
    public final pe9 r2;
    public final FrameLayout s1;
    public final iv4 s2;
    public final hua t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public xxa v2;
    public final LinearLayout w1;
    public yxb w2;
    public AnimatorSet x1;
    public final dma x2;
    public final kf9 y1;
    public ArrayList y2;
    public final sla z1;
    public TL_stories.StoryItem z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rma(Context context, yv1 yv1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, wie wieVar) {
        super(1, wieVar, context, true);
        byte b;
        int i;
        float f;
        sla slaVar;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.I1 = strArr;
        this.M1 = new View[2];
        this.N1 = new AnimatorSet[2];
        this.O1 = new xo6();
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
        this.A2 = dx5.e;
        this.B2 = 4;
        this.C2 = true;
        this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        nm.T(getWindow());
        z65 d = this.Y0.d(new mla(this, b5));
        this.J2 = d;
        if (Build.VERSION.SDK_INT < 31 || !fna.f()) {
            this.I2 = null;
            kn0 kn0Var = new kn0(d, d, d);
            kn0Var.j = this.Y0;
            this.L2 = kn0Var;
            this.K2 = kn0Var;
            this.M2 = kn0Var;
        } else {
            iu3 iu3Var = new iu3(false);
            this.I2 = iu3Var;
            this.Y0.a(iu3Var);
            d75 d75Var = new d75(d);
            d75Var.f = d;
            d75Var.d = iu3Var;
            d75Var.e = -2;
            d75 d75Var2 = new d75(d);
            d75Var2.f = d;
            d75Var2.d = iu3Var;
            d75Var2.e = -3;
            kn0 kn0Var2 = new kn0(d75Var, d75Var, d75Var);
            this.K2 = kn0Var2;
            kn0Var2.k = true;
            int M = crh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
            kn0Var2.d = M;
            kn0Var2.e = M;
            kn0Var2.j = this.Y0;
            kn0 kn0Var3 = new kn0(d75Var2, d75Var2, d75Var2);
            this.L2 = kn0Var3;
            kn0Var3.k = true;
            int M2 = nm.M(48.0f);
            kn0Var3.d = M2;
            kn0Var3.e = M2;
            c65 c65Var = this.Y0;
            kn0Var3.j = c65Var;
            kn0 kn0Var4 = new kn0(d, d, d);
            this.M2 = kn0Var4;
            kn0Var4.j = c65Var;
        }
        this.K0 = wieVar;
        this.T1 = z4;
        this.a2 = nm.X(context);
        this.b2 = z3;
        byte b6 = 3;
        if (z3) {
            this.K0 = new w73(b6);
        }
        d.a(aje.u0(aje.X5, this.K0));
        this.Z1 = yv1Var;
        Drawable e = h50.e(context, R.drawable.sheet_shadow_round);
        this.L1 = e;
        int i5 = aje.b5;
        this.d0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(aje.u0(i5, this.K0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.Y = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            xa7 xa7Var = (xa7) arrayList.get(0);
            String q = fj3.q(gj7.w1(this.a).f2(xa7.E0(xa7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                ss6.x(sb, gj7.w1(this.a).S2, "/", q, "/");
                sb.append(xa7Var.j1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && xa7Var.K2()) {
                    strArr2[0] = h50.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.H1 = arrayList;
        this.G1 = new oma(this, context);
        this.h2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.I = true;
        this.A0 = new cv(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                xa7 xa7Var2 = (xa7) this.H1.get(i6);
                if (xa7Var2.P4()) {
                    this.J1 = (byte) 3;
                } else if (xa7Var2.f4()) {
                    byte b7 = xa7Var2.l4() ? (byte) 2 : (byte) 1;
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
            qqd qqdVar = new qqd();
            qqdVar.id = ((xa7) arrayList.get(0)).j1();
            qqdVar.channel = gj7.w1(this.a).j1(((xa7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(qqdVar, new eh7(this, context, (byte) 28));
        }
        dma dmaVar = new dma(this, context);
        this.x2 = dmaVar;
        this.b = dmaVar;
        dmaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, this.A2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.k1 = frameLayout;
        frameLayout.setBackground(new ema(this));
        if (this.b2 && this.i2[1] != null) {
            fma fmaVar = new fma(this, context);
            this.Q1 = fmaVar;
            frameLayout.addView(fmaVar, nqh.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        iv4 iv4Var = new iv4(context, this.K0);
        this.s2 = iv4Var;
        xla xlaVar = new xla(this, b2);
        l7 l7Var = iv4Var.r;
        l7Var.addTextChangedListener(xlaVar);
        l7Var.setHint(ki6.M0(2131744996, null));
        l7Var.setOnEditorActionListener(new s6(this, (byte) 26));
        iv4Var.setCloseButtonOnClickListener(new nla(this, b4));
        frameLayout.addView(iv4Var, nqh.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.t2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = aje.d5;
        cke.l(aVar, 5, i8, this.K0);
        byte b8 = 6;
        cke.l(aVar, 6, aje.k5, this.K0);
        cke.l(aVar, 1, aje.t6, null);
        cke.l(aVar, 3, aje.o8, null);
        aVar.setActionBarMenuOnItemClick(new uv8(this, (byte) 18));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, nqh.e(-1, 58, 83));
        kf9 kf9Var = new kf9(context, this.K0);
        this.y1 = kf9Var;
        nd5 nd5Var = new nd5(4);
        this.C1 = nd5Var;
        kf9Var.setLayoutManager(nd5Var);
        nd5Var.O = new tla(this, b3);
        kf9Var.setOnScrollListener(new ula(this, b3));
        pma pmaVar = new pma(this, context);
        this.F1 = pmaVar;
        kf9Var.setAdapter(pmaVar);
        int i9 = aje.u5;
        cke.l(kf9Var, 21, i9, this.K0);
        kf9Var.setVerticalScrollBarEnabled(false);
        kf9Var.setHorizontalScrollBarEnabled(false);
        kf9Var.setOverScrollMode(2);
        kf9Var.setSelectorDrawableColor(0);
        kf9Var.setItemSelectorColorProvider(new t6a(b8));
        kf9Var.setPadding(0, 0, 0, nm.M(48.0f));
        kf9Var.setClipToPadding(false);
        kf9Var.i(new tj3(b));
        kf9Var.setOnItemClickListener(new ye9(this) { // from class: ola
            public final /* synthetic */ rma b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ye9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                yxb yxbVar;
                iyb iybVar;
                byte b9 = b4;
                yxb yxbVar2 = null;
                rma rmaVar = this.b;
                switch (b9) {
                    case 0:
                        iv4 iv4Var2 = rmaVar.s2;
                        HashMap hashMap = rmaVar.P1;
                        xo6 xo6Var = rmaVar.O1;
                        kma kmaVar = rmaVar.E1;
                        pma pmaVar2 = rmaVar.F1;
                        if (pmaVar2.d && i10 == 1) {
                            yxb yxbVar3 = rmaVar.w2;
                            if (yxbVar3 != null) {
                                xo6Var.k(yxbVar3.id, yxbVar3);
                                hashMap.remove(yxbVar3);
                                rmaVar.S0(2);
                                if (rmaVar.F2 || rmaVar.G2) {
                                    if (((yxb) kmaVar.e.f(yxbVar3.id)) == null) {
                                        kmaVar.e.k(yxbVar3.id, yxbVar3);
                                        ArrayList arrayList2 = kmaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, yxbVar3);
                                    }
                                    kmaVar.f();
                                    rmaVar.u2 = false;
                                    iv4Var2.r.setText("");
                                    rmaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < rmaVar.F0().getChildCount(); i11++) {
                                    View childAt = rmaVar.F0().getChildAt(i11);
                                    if (childAt instanceof uma) {
                                        uma umaVar = (uma) childAt;
                                        if (umaVar.getCurrentDialog() == rmaVar.w2.id) {
                                            umaVar.d(null, false, true);
                                            umaVar.b(true, true);
                                        }
                                    }
                                }
                                rmaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = pmaVar2.E(i10);
                            if (E != null && (yxbVar = rmaVar.w2) != null) {
                                long j = yxbVar.id;
                                boolean F2 = gj7.w1(rmaVar.a).F2(j);
                                yxb yxbVar4 = rmaVar.w2;
                                xo6Var.k(j, yxbVar4);
                                hashMap.put(yxbVar4, E);
                                rmaVar.S0(2);
                                if (rmaVar.F2 || rmaVar.G2) {
                                    if (((yxb) kmaVar.e.f(yxbVar4.id)) == null) {
                                        kmaVar.e.k(yxbVar4.id, yxbVar4);
                                        ArrayList arrayList3 = kmaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, yxbVar4);
                                    }
                                    kmaVar.f();
                                    rmaVar.u2 = false;
                                    iv4Var2.r.setText("");
                                    rmaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < rmaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = rmaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof uma) {
                                        uma umaVar2 = (uma) childAt2;
                                        if (umaVar2.getCurrentDialog() == rmaVar.w2.id) {
                                            umaVar2.d(E, F2, true);
                                            umaVar2.b(true, true);
                                        }
                                    }
                                }
                                rmaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = rmaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                yxbVar2 = (yxb) arrayList4.get(i13);
                            }
                            if (yxbVar2 != null) {
                                rmaVar.K0(view, yxbVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            oma omaVar = rmaVar.G1;
                            rma rmaVar2 = omaVar.O;
                            int i14 = omaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = omaVar.d.size();
                                    ArrayList arrayList5 = omaVar.d;
                                    if (i15 < size2) {
                                        yxbVar2 = ((gma) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = omaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            iybVar = new iyb();
                                            if (tLObject instanceof qzc) {
                                                iybVar.id = ((qzc) tLObject).id;
                                            } else if (tLObject instanceof tub) {
                                                iybVar.id = -((tub) tLObject).id;
                                            }
                                            yxbVar2 = iybVar;
                                        }
                                    }
                                }
                                if (yxbVar2 == null) {
                                    rmaVar.K0(view, yxbVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < rmaVar2.y2.size()) {
                                    TLObject tLObject2 = ((wo3) rmaVar2.y2.get(i16)).a;
                                    iybVar = new iyb();
                                    if (tLObject2 instanceof qzc) {
                                        iybVar.id = ((qzc) tLObject2).id;
                                    } else if (tLObject2 instanceof tub) {
                                        iybVar.id = -((tub) tLObject2).id;
                                    }
                                    yxbVar2 = iybVar;
                                }
                                if (yxbVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        kf9Var.setVisibility(8);
        this.b.addView(kf9Var, nqh.e(-1, -1, 51));
        sla slaVar2 = new sla(this, context, this.K0, b4);
        this.z1 = slaVar2;
        slaVar2.setSelectorDrawableColor(0);
        slaVar2.setItemSelectorColorProvider(new t6a(b8));
        slaVar2.setPadding(0, 0, 0, nm.M(48.0f));
        slaVar2.setClipToPadding(false);
        getContext();
        nd5 nd5Var2 = new nd5(4);
        this.B1 = nd5Var2;
        slaVar2.setLayoutManager(nd5Var2);
        this.N2 = new cd0(this, (byte) 12);
        nd5Var2.O = new tla(this, b4);
        slaVar2.setHorizontalScrollBarEnabled(false);
        slaVar2.setVerticalScrollBarEnabled(false);
        slaVar2.setOverScrollMode(2);
        slaVar2.i(new tj3((byte) 13));
        this.b.addView(slaVar2, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        kma kmaVar = new kma(this, context);
        this.E1 = kmaVar;
        slaVar2.setAdapter(kmaVar);
        cke.l(slaVar2, 21, i9, this.K0);
        slaVar2.setOnItemClickListener(new ye9(this) { // from class: ola
            public final /* synthetic */ rma b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ye9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                yxb yxbVar;
                iyb iybVar;
                byte b9 = b2;
                yxb yxbVar2 = null;
                rma rmaVar = this.b;
                switch (b9) {
                    case 0:
                        iv4 iv4Var2 = rmaVar.s2;
                        HashMap hashMap = rmaVar.P1;
                        xo6 xo6Var = rmaVar.O1;
                        kma kmaVar2 = rmaVar.E1;
                        pma pmaVar2 = rmaVar.F1;
                        if (pmaVar2.d && i10 == 1) {
                            yxb yxbVar3 = rmaVar.w2;
                            if (yxbVar3 != null) {
                                xo6Var.k(yxbVar3.id, yxbVar3);
                                hashMap.remove(yxbVar3);
                                rmaVar.S0(2);
                                if (rmaVar.F2 || rmaVar.G2) {
                                    if (((yxb) kmaVar2.e.f(yxbVar3.id)) == null) {
                                        kmaVar2.e.k(yxbVar3.id, yxbVar3);
                                        ArrayList arrayList2 = kmaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, yxbVar3);
                                    }
                                    kmaVar2.f();
                                    rmaVar.u2 = false;
                                    iv4Var2.r.setText("");
                                    rmaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < rmaVar.F0().getChildCount(); i11++) {
                                    View childAt = rmaVar.F0().getChildAt(i11);
                                    if (childAt instanceof uma) {
                                        uma umaVar = (uma) childAt;
                                        if (umaVar.getCurrentDialog() == rmaVar.w2.id) {
                                            umaVar.d(null, false, true);
                                            umaVar.b(true, true);
                                        }
                                    }
                                }
                                rmaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = pmaVar2.E(i10);
                            if (E != null && (yxbVar = rmaVar.w2) != null) {
                                long j = yxbVar.id;
                                boolean F2 = gj7.w1(rmaVar.a).F2(j);
                                yxb yxbVar4 = rmaVar.w2;
                                xo6Var.k(j, yxbVar4);
                                hashMap.put(yxbVar4, E);
                                rmaVar.S0(2);
                                if (rmaVar.F2 || rmaVar.G2) {
                                    if (((yxb) kmaVar2.e.f(yxbVar4.id)) == null) {
                                        kmaVar2.e.k(yxbVar4.id, yxbVar4);
                                        ArrayList arrayList3 = kmaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, yxbVar4);
                                    }
                                    kmaVar2.f();
                                    rmaVar.u2 = false;
                                    iv4Var2.r.setText("");
                                    rmaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < rmaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = rmaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof uma) {
                                        uma umaVar2 = (uma) childAt2;
                                        if (umaVar2.getCurrentDialog() == rmaVar.w2.id) {
                                            umaVar2.d(E, F2, true);
                                            umaVar2.b(true, true);
                                        }
                                    }
                                }
                                rmaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = rmaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                yxbVar2 = (yxb) arrayList4.get(i13);
                            }
                            if (yxbVar2 != null) {
                                rmaVar.K0(view, yxbVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            oma omaVar = rmaVar.G1;
                            rma rmaVar2 = omaVar.O;
                            int i14 = omaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = omaVar.d.size();
                                    ArrayList arrayList5 = omaVar.d;
                                    if (i15 < size2) {
                                        yxbVar2 = ((gma) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = omaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            iybVar = new iyb();
                                            if (tLObject instanceof qzc) {
                                                iybVar.id = ((qzc) tLObject).id;
                                            } else if (tLObject instanceof tub) {
                                                iybVar.id = -((tub) tLObject).id;
                                            }
                                            yxbVar2 = iybVar;
                                        }
                                    }
                                }
                                if (yxbVar2 == null) {
                                    rmaVar.K0(view, yxbVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < rmaVar2.y2.size()) {
                                    TLObject tLObject2 = ((wo3) rmaVar2.y2.get(i16)).a;
                                    iybVar = new iyb();
                                    if (tLObject2 instanceof qzc) {
                                        iybVar.id = ((qzc) tLObject2).id;
                                    } else if (tLObject2 instanceof tub) {
                                        iybVar.id = -((tub) tLObject2).id;
                                    }
                                    yxbVar2 = iybVar;
                                }
                                if (yxbVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        slaVar2.setOnScrollListener(new ula(this, b4));
        this.Y0.b(slaVar2);
        sla slaVar3 = new sla(this, context, this.K0, b2);
        this.A1 = slaVar3;
        slaVar3.setItemSelectorColorProvider(new t6a(b8));
        slaVar3.setSelectorDrawableColor(0);
        slaVar3.setPadding(0, 0, 0, nm.M(48.0f));
        slaVar3.setClipToPadding(false);
        getContext();
        li4 li4Var = new li4(4, 0, slaVar3);
        this.D1 = li4Var;
        slaVar3.setLayoutManager(li4Var);
        li4Var.O = new tla(this, b2);
        slaVar3.setOnItemClickListener(new ye9(this) { // from class: ola
            public final /* synthetic */ rma b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // ye9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                yxb yxbVar;
                iyb iybVar;
                byte b9 = b3;
                yxb yxbVar2 = null;
                rma rmaVar = this.b;
                switch (b9) {
                    case 0:
                        iv4 iv4Var2 = rmaVar.s2;
                        HashMap hashMap = rmaVar.P1;
                        xo6 xo6Var = rmaVar.O1;
                        kma kmaVar2 = rmaVar.E1;
                        pma pmaVar2 = rmaVar.F1;
                        if (pmaVar2.d && i10 == 1) {
                            yxb yxbVar3 = rmaVar.w2;
                            if (yxbVar3 != null) {
                                xo6Var.k(yxbVar3.id, yxbVar3);
                                hashMap.remove(yxbVar3);
                                rmaVar.S0(2);
                                if (rmaVar.F2 || rmaVar.G2) {
                                    if (((yxb) kmaVar2.e.f(yxbVar3.id)) == null) {
                                        kmaVar2.e.k(yxbVar3.id, yxbVar3);
                                        ArrayList arrayList2 = kmaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, yxbVar3);
                                    }
                                    kmaVar2.f();
                                    rmaVar.u2 = false;
                                    iv4Var2.r.setText("");
                                    rmaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < rmaVar.F0().getChildCount(); i11++) {
                                    View childAt = rmaVar.F0().getChildAt(i11);
                                    if (childAt instanceof uma) {
                                        uma umaVar = (uma) childAt;
                                        if (umaVar.getCurrentDialog() == rmaVar.w2.id) {
                                            umaVar.d(null, false, true);
                                            umaVar.b(true, true);
                                        }
                                    }
                                }
                                rmaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = pmaVar2.E(i10);
                            if (E != null && (yxbVar = rmaVar.w2) != null) {
                                long j = yxbVar.id;
                                boolean F2 = gj7.w1(rmaVar.a).F2(j);
                                yxb yxbVar4 = rmaVar.w2;
                                xo6Var.k(j, yxbVar4);
                                hashMap.put(yxbVar4, E);
                                rmaVar.S0(2);
                                if (rmaVar.F2 || rmaVar.G2) {
                                    if (((yxb) kmaVar2.e.f(yxbVar4.id)) == null) {
                                        kmaVar2.e.k(yxbVar4.id, yxbVar4);
                                        ArrayList arrayList3 = kmaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, yxbVar4);
                                    }
                                    kmaVar2.f();
                                    rmaVar.u2 = false;
                                    iv4Var2.r.setText("");
                                    rmaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < rmaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = rmaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof uma) {
                                        uma umaVar2 = (uma) childAt2;
                                        if (umaVar2.getCurrentDialog() == rmaVar.w2.id) {
                                            umaVar2.d(E, F2, true);
                                            umaVar2.b(true, true);
                                        }
                                    }
                                }
                                rmaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = rmaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                yxbVar2 = (yxb) arrayList4.get(i13);
                            }
                            if (yxbVar2 != null) {
                                rmaVar.K0(view, yxbVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            oma omaVar = rmaVar.G1;
                            rma rmaVar2 = omaVar.O;
                            int i14 = omaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = omaVar.d.size();
                                    ArrayList arrayList5 = omaVar.d;
                                    if (i15 < size2) {
                                        yxbVar2 = ((gma) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = omaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            iybVar = new iyb();
                                            if (tLObject instanceof qzc) {
                                                iybVar.id = ((qzc) tLObject).id;
                                            } else if (tLObject instanceof tub) {
                                                iybVar.id = -((tub) tLObject).id;
                                            }
                                            yxbVar2 = iybVar;
                                        }
                                    }
                                }
                                if (yxbVar2 == null) {
                                    rmaVar.K0(view, yxbVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < rmaVar2.y2.size()) {
                                    TLObject tLObject2 = ((wo3) rmaVar2.y2.get(i16)).a;
                                    iybVar = new iyb();
                                    if (tLObject2 instanceof qzc) {
                                        iybVar.id = ((qzc) tLObject2).id;
                                    } else if (tLObject2 instanceof tub) {
                                        iybVar.id = -((tub) tLObject2).id;
                                    }
                                    yxbVar2 = iybVar;
                                }
                                if (yxbVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        slaVar3.setHasFixedSize(true);
        slaVar3.setItemAnimator(null);
        slaVar3.setHorizontalScrollBarEnabled(false);
        slaVar3.setVerticalScrollBarEnabled(false);
        slaVar3.setOnScrollListener(new ula(this, b2));
        slaVar3.i(new tj3((byte) 14));
        slaVar3.setAdapter(this.G1);
        cke.l(slaVar3, 21, i9, this.K0);
        this.r2 = new pe9(slaVar3, true);
        kp4 kp4Var = new kp4(context, this.K0);
        kp4Var.setViewType(12);
        zab zabVar = new zab(context, kp4Var, 1, this.K0);
        this.K1 = zabVar;
        zabVar.addView(kp4Var, 0);
        zabVar.setAnimateLayoutChange(true);
        zabVar.e(false, false);
        boolean z5 = this.b2;
        vxa vxaVar = zabVar.d;
        if (z5) {
            cke.X(vxaVar, aje.Wg, this.K0);
        }
        vxaVar.setText(ki6.M0(2131747736, null));
        slaVar3.setEmptyView(zabVar);
        slaVar3.setHideIfEmpty(false);
        slaVar3.a2 = true;
        slaVar3.b2 = false;
        this.b.addView(zabVar, nqh.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(slaVar3, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        cu8 cu8Var = new cu8((byte) 7, context, this);
        this.r1 = cu8Var;
        this.b.addView(cu8Var, nqh.e(-1, yv7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, nm.i1(), 51);
        layoutParams.topMargin = nm.M((!this.b2 || this.i2[1] == null) ? 58.0f : 111.0f);
        this.M1[0] = new View(context);
        View view = this.M1[0];
        int i10 = aje.P5;
        cke.h(i10, this.K0, view);
        this.M1[0].setAlpha(0.0f);
        this.M1[0].setTag(1);
        this.b.addView(this.M1[0], layoutParams);
        this.b.addView(frameLayout, nqh.e(-1, (!this.b2 || this.i2[1] == null) ? 58 : yv7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, nm.i1(), 83);
        layoutParams2.bottomMargin = nm.M(48.0f);
        this.M1[1] = new View(context);
        cke.h(i10, this.K0, this.M1[1]);
        this.M1[1].setLayoutParams(layoutParams2);
        if (this.h2 || this.i2[0] != null) {
            f = 4.0f;
            if (this.b2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.p1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.s1 = frameLayout3;
                frameLayout2.addView(frameLayout3, nqh.d(-1, -1.0f, yv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, nqh.e(-1, -1, yv7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                cxh.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new lla(this, (byte) 4));
                hua huaVar = new hua(context);
                this.t1 = huaVar;
                huaVar.setTextSize(15);
                cke.W(huaVar, aje.Cl, this.K0);
                huaVar.setEllipsizeByGradient(true);
                R0();
                linearLayout3.addView(huaVar, nqh.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                cke.X(textView, aje.A6, this.K0);
                textView.setText(ki6.M0(2131751690, null).toUpperCase());
                textView.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
                textView.setTypeface(nm.o());
                textView.setGravity(17);
                int i11 = aje.c6;
                wu9 W = aje.W(aje.u0(i11, this.K0), 4, 4);
                yje M3 = cke.M(i11);
                wie wieVar2 = this.K0;
                textView.setBackground(W);
                slaVar = slaVar3;
                cke.j(textView, W, null, M3, wieVar2);
                linearLayout3.addView(textView, nqh.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new lla(this, (byte) 5));
                cxh.a(textView);
                this.b.addView(frameLayout2, nqh.e(-1, 58, 83));
                ArrayList arrayList2 = this.H1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((xa7) this.H1.get(0)).k != null && ((xa7) this.H1.get(0)).k.forwards > 0) {
                    final xa7 xa7Var3 = (xa7) this.H1.get(0);
                    if (pe2.N(gj7.w1(this.a).O0(Long.valueOf(-xa7.E0(xa7Var3.k)))) && !xa7.y3(xa7Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = g59.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: rla
                            public final /* synthetic */ rma b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                xa7 xa7Var4 = xa7Var3;
                                rma rmaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = rmaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            rmaVar.dismiss();
                                            eVar.presentFragment(new dd7(xa7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = rmaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            rmaVar.dismiss();
                                            eVar2.presentFragment(new dd7(xa7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), nm.M(4.0f));
                        wu9 W2 = aje.W(aje.u0(i11, this.K0), 6, 6);
                        yje M4 = cke.M(i11);
                        wie wieVar3 = this.K0;
                        linearLayout.setBackground(W2);
                        cke.j(linearLayout, W2, null, M4, wieVar3);
                        cxh.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = aje.El;
                        cke.s(imageView, i12, this.K0, PorterDuff.Mode.SRC_IN);
                        linearLayout.addView(imageView, nqh.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        cke.X(textView2, i12, this.K0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(ki6.E(xa7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, nqh.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, nqh.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, nqh.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                i2 = 11;
                linearLayout = null;
                linearLayout2.addView(linearLayout3, nqh.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                slaVar = slaVar3;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.p1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.s1 = frameLayout5;
                frameLayout4.addView(frameLayout5, nqh.d(-1, -1.0f, yv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = aje.c6;
                wu9 W3 = aje.W(aje.u0(i13, this.K0), 20, 20);
                yje M5 = cke.M(i13);
                wie wieVar4 = this.K0;
                textView3.setBackground(W3);
                cke.j(textView3, W3, null, M5, wieVar4);
                cke.X(textView3, this.b2 ? aje.Yg : aje.h5, this.K0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                textView3.setTypeface(nm.o());
                textView3.setGravity(17);
                if (!this.b2 || this.i2[1] == null) {
                    textView3.setText(ki6.M0(2131751685, null).toUpperCase());
                } else {
                    textView3.setText(ki6.M0(2131742832, null).toUpperCase());
                }
                textView3.setOnClickListener(new lla(this, (byte) 6));
                frameLayout5.addView(textView3, nqh.e(-1, -1, yv7.D1));
                this.b.addView(frameLayout4, nqh.e(-1, 58, 87));
                ArrayList arrayList3 = this.H1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((xa7) this.H1.get(0)).k != null && ((xa7) this.H1.get(0)).k.forwards > 0) {
                    final xa7 xa7Var4 = (xa7) this.H1.get(0);
                    if (pe2.N(gj7.w1(this.a).O0(Long.valueOf(-xa7.E0(xa7Var4.k)))) && !xa7.y3(xa7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.w1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        wu9 W4 = aje.W(aje.u0(this.b2 ? aje.Ng : i13, this.K0), 20, 20);
                        yje M6 = cke.M(this.b2 ? aje.Ng : i13);
                        wie wieVar5 = this.K0;
                        linearLayout4.setBackground(W4);
                        cke.j(linearLayout4, W4, null, M6, wieVar5);
                        frameLayout5.addView(linearLayout4, nqh.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: rla
                            public final /* synthetic */ rma b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                xa7 xa7Var42 = xa7Var4;
                                rma rmaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = rmaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            rmaVar.dismiss();
                                            eVar.presentFragment(new dd7(xa7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = rmaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            rmaVar.dismiss();
                                            eVar2.presentFragment(new dd7(xa7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        cke.s(imageView2, this.b2 ? aje.Yg : aje.h5, this.K0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, nqh.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(xa7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        cke.X(textView4, this.b2 ? aje.Yg : aje.h5, this.K0);
                        textView4.setGravity(16);
                        textView4.setTypeface(nm.o());
                        linearLayout4.addView(textView4, nqh.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.M1[1].setAlpha(0.0f);
            slaVar = slaVar3;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.u1 = frameLayout6;
        this.b.addView(frameLayout6, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.s1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.v1 = frameLayout7;
        this.b.addView(frameLayout7, nqh.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        vla vlaVar = new vla(this, context, (byte) 0);
        this.l1 = vlaVar;
        vlaVar.setWillNotDraw(false);
        vlaVar.setAlpha(0.0f);
        vlaVar.setVisibility(4);
        this.b.addView(vlaVar, nqh.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        vlaVar.setOnTouchListener(new q52((byte) 20));
        uy0 uy0Var = this.c;
        boolean z6 = nm.B(aje.u0(aje.b5, this.K0)) > 0.721f;
        this.R2 = z6;
        nm.o3(uy0Var, z6);
        wla wlaVar = new wla(this, context, dmaVar, this.K0);
        this.m1 = wlaVar;
        wlaVar.N = true;
        if (this.b2) {
            nx3 editText = wlaVar.getEditText();
            int i14 = aje.Wg;
            editText.setTextColor(aje.u0(i14, this.K0));
            wlaVar.getEditText().setCursorColor(aje.u0(i14, this.K0));
        }
        wlaVar.setHint(ki6.M0(2131745018, null));
        wlaVar.v();
        wlaVar.setPadding(0, 0, nm.M(84.0f), 0);
        vlaVar.addView(wlaVar, nqh.e(-1, -2, 51));
        vlaVar.setClipChildren(false);
        vlaVar.setClipToPadding(false);
        wlaVar.setClipChildren(false);
        wlaVar.getEditText().addTextChangedListener(new xla(this, (byte) 0));
        vla vlaVar2 = new vla(this, context, (byte) 1);
        this.o1 = vlaVar2;
        vlaVar2.setFocusable(true);
        vlaVar2.setFocusableInTouchMode(true);
        vlaVar2.setVisibility(4);
        vlaVar2.setScaleX(0.2f);
        vlaVar2.setScaleY(0.2f);
        vlaVar2.setAlpha(0.0f);
        this.b.addView(vlaVar2, nqh.e(yv7.u1, 50, 85));
        ll3 ll3Var = new ll3(this, context, this.K0);
        this.n1 = ll3Var;
        int M7 = nm.M(52.0f);
        int M8 = nm.M(38.0f);
        ll3Var.O = M7;
        ll3Var.P = M8;
        float M9 = nm.M(1.0f);
        float M10 = nm.M(6.0f);
        ll3Var.S = M9;
        ll3Var.T = M10;
        ll3Var.w0 = true;
        vlaVar2.addView(ll3Var, nqh.g());
        ll3Var.setOnClickListener(new lla(this, (byte) 0));
        ll3Var.setOnLongClickListener(new ku(this, (byte) 17));
        this.d2.setTextSize(nm.M(12.0f));
        this.d2.setTypeface(nm.o());
        if (num != null) {
            this.V1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.W1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.X1 = linearLayout5;
            linearLayout5.setPadding(nm.M(12.0f), nm.M(f), nm.M(12.0f), nm.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = aje.c6;
            wu9 W5 = aje.W(aje.u0(i15, this.K0), 6, 6);
            yje M11 = cke.M(i15);
            wie wieVar6 = this.K0;
            linearLayout5.setBackground(W5);
            cke.j(linearLayout5, W5, null, M11, wieVar6);
            ji2 ji2Var = new ji2(24, this.K0, context);
            this.Y1 = ji2Var;
            ji2Var.b(aje.b7, aje.d7, aje.e7);
            ji2Var.setDrawUnchecked(true);
            ji2Var.a(false, false);
            ji2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(ji2Var, nqh.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            cke.X(textView5, i8, this.K0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(ki6.Z(2131743027, nm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, nqh.t(-2, -2, 16, 9, 0, 0, 0));
            cxh.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new lla(this, (byte) 1));
            frameLayout8.addView(linearLayout5, nqh.e(-2, -2, 17));
            if (this.p1 == null) {
                View view2 = new View(context);
                cke.h(aje.X6, this.K0, view2);
                frameLayout8.addView(view2, nqh.a(-1.0f, this.b2 ? 0.66f : 1.0f / nm.p, 55));
            }
            this.b.addView(frameLayout8, nqh.e(-1, 58, 83));
            if (this.p1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        rn0 rn0Var = new rn0(this.M2.b(cu8Var, null));
        this.P2 = rn0Var;
        if (fna.f()) {
            crh.e(262144);
        }
        rn0Var.b(nm.M(72.0f), true);
        in0 b11 = this.L2.b(this.x2, ksg.f(this.K0));
        this.O2 = b11;
        b11.X = true;
        b11.t(nm.M(29.0f), nm.M(29.0f), 0.0f, 0.0f);
        b11.v(nm.M(32.0f));
        b11.V.g = 0.4f;
        b11.o();
        in0 b12 = this.K2.b(vlaVar, ksg.f(this.K0));
        this.Q2 = b12;
        b12.s(nm.M(22.0f));
        b12.r(nm.M(9.0f));
        vlaVar.setPadding(nm.M(9.0f), nm.M(7.0f), nm.M(9.0f), nm.M(7.0f));
        FrameLayout frameLayout9 = this.s1;
        if (frameLayout9 != null) {
            in0 b13 = this.K2.b(frameLayout9, ksg.f(this.K0));
            b13.r(nm.M(9.0f));
            b13.s(nm.M(22.0f));
            this.s1.setBackground(b13);
            this.s1.setPadding(nm.M(9.0f), nm.M(9.0f), nm.M(9.0f), nm.M(9.0f));
        }
        FrameLayout frameLayout10 = this.W1;
        if (frameLayout10 != null) {
            in0 b14 = this.K2.b(frameLayout10, ksg.f(this.K0));
            b14.r(nm.M(9.0f));
            b14.s(nm.M(22.0f));
            this.W1.setBackground(b14);
            this.W1.setPadding(nm.M(9.0f), nm.M(9.0f), nm.M(9.0f), nm.M(9.0f));
        }
        S0(0);
        zm3.F4(j5.a(this.a));
        if (kmaVar.d.isEmpty()) {
            yv7.f(this.a).b(this, yv7.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        xl7.b0(i16).a.b(new mu(i16, (int) b15, (Object) new yla(this), (byte) 5));
        sy6.e0(this.a).Q0(true);
        this.Y0.i(this.b);
        this.Y0.a = new mla(this, b15);
        nm.V3(1.0f, slaVar2, true, false);
        nm.V3(1.0f, slaVar, false, false);
        uy0 uy0Var2 = this.c;
        mla mlaVar = new mla(this, (byte) 1);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(uy0Var2, mlaVar);
    }

    public static rma C0(Context context, xa7 xa7Var, String str, boolean z, String str2) {
        return new rma(context, xa7Var != null ? ss6.t(xa7Var) : null, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, wie wieVar) {
        int u0 = aje.u0(i, wieVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            cke.R(childAt, aje.W(u0, i4, i3), null, cke.M(i), wieVar);
            i2++;
        }
    }

    public final void A0() {
        yxb yxbVar = this.w2;
        if (yxbVar != null) {
            View view = null;
            this.w2 = null;
            byte b = 0;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof uma) && ((uma) childAt).getCurrentDialog() == yxbVar.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            xxa xxaVar = this.v2;
            if (xxaVar != null) {
                xxaVar.d();
            }
            F0().setVisibility(0);
            iv4 iv4Var = this.s2;
            iv4Var.setVisibility(0);
            l7 l7Var = iv4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                l7Var.requestFocus();
                nm.J3(l7Var);
            }
            int[] iArr = new int[2];
            xxa xxaVar2 = new xxa(new op4(1000.0f));
            yxa yxaVar = new yxa(0.0f);
            yv1 yv1Var = this.Z1;
            yxaVar.b((yv1Var == null || !yv1Var.b) ? 800.0f : 10.0f);
            yxaVar.a(1.0f);
            xxaVar2.m = yxaVar;
            this.v2 = xxaVar2;
            xxaVar2.b(new kla(this, (uma) view, iArr, b));
            this.v2.a(new yx0(this, (byte) 11));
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
            hma hmaVar = this.m2;
            if ((hmaVar == null || !hmaVar.n0()) && (this.a2 instanceof LaunchActivity)) {
                c0c c0cVar = this.e2;
                if (c0cVar != null && c0cVar.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.a2).I0(new v94((byte) 7, z));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dz0
    public void C() {
        super.C();
        wla wlaVar = this.m1;
        if (wlaVar != null) {
            wlaVar.q();
        }
    }

    public final int D0() {
        sla slaVar = this.z1;
        if (slaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = slaVar.getChildAt(0);
        ue9 ue9Var = (ue9) slaVar.J(childAt);
        if (ue9Var == null) {
            return -1000;
        }
        int paddingTop = slaVar.getPaddingTop();
        if (ue9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String E0() {
        String str;
        String[] strArr = this.i2;
        fma fmaVar = this.Q1;
        if (fmaVar != null) {
            str = strArr[fmaVar.e ? 1 : 0];
        } else {
            c0c c0cVar = this.e2;
            String str2 = c0cVar != null ? c0cVar.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        ji2 ji2Var = this.Y1;
        if (ji2Var != null && ji2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", nm.o0(this.V1)).build().toString();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final kf9 F0() {
        return (this.F2 || this.G2) ? this.A1 : this.z1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        kf9 kf9Var = this.y1;
        kf9Var.setPivotX(width);
        kf9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        kf9Var.setScaleX(f3);
        kf9Var.setScaleY(f3);
        kf9Var.setAlpha(f);
        kf9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        iv4 iv4Var = this.s2;
        iv4Var.setPivotX(iv4Var.getWidth() / 2.0f);
        iv4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        iv4Var.setScaleX(f6);
        iv4Var.setScaleY(f6);
        iv4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-nm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(nm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(nm.M(16.0f) * f5);
        aVar.setAlpha(f);
        kf9Var.getLocationInWindow(iArr);
        float interpolation = h63.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof uma) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < kf9Var.getChildCount(); i2++) {
            View childAt2 = kf9Var.getChildAt(i2);
            if (childAt2 instanceof bna) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((kf9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new bma(this, z, b));
        animatorSetArr[0].start();
    }

    public final void K0(View view, yxb yxbVar) {
        Activity activity;
        ArrayList m;
        nma nmaVar;
        if (yxbVar instanceof jma) {
            I0(view);
            return;
        }
        if (((view instanceof uma) && ((uma) view).J) || ((view instanceof t39) && ((t39) view).r0)) {
            O0(yxbVar.id, view);
            return;
        }
        kf9 kf9Var = this.y1;
        if (kf9Var.getVisibility() != 8 || (activity = this.a2) == null) {
            return;
        }
        boolean y = fj3.y(yxbVar.id);
        byte b = this.J1;
        if (y) {
            tub O0 = gj7.w1(this.a).O0(Long.valueOf(-yxbVar.id));
            if (pe2.T(O0) && !O0.megagroup) {
                tub O02 = gj7.w1(this.a).O0(Long.valueOf(-yxbVar.id));
                if ((!pe2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = ki6.M0(2131745152, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    if (b == 3) {
                        if (pe2.P(10, O0)) {
                            zeVar.X = ki6.M0(2131751007, null);
                        } else {
                            zeVar.X = ki6.M0(2131751008, null);
                        }
                    } else if (b != 2) {
                        zeVar.X = ki6.M0(2131752376, null);
                    } else if (this.h2) {
                        zeVar.X = ki6.M0(2131746151, null);
                    } else if (pe2.P(10, O0)) {
                        zeVar.X = ki6.M0(2131751015, null);
                    } else {
                        zeVar.X = ki6.M0(2131751016, null);
                    }
                    vs8.z(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (fj3.B(yxbVar.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M02 = ki6.M0(2131745152, null);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = M02;
            if (b == 3) {
                zeVar2.X = ki6.M0(2131743537, null);
            } else if (b != 0) {
                zeVar2.X = ki6.M0(2131746740, null);
            } else {
                zeVar2.X = ki6.M0(2131748746, null);
            }
            vs8.z(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        long j = yxbVar.id;
        xo6 xo6Var = this.O1;
        if (xo6Var.h(j) >= 0) {
            xo6Var.l(yxbVar.id);
            this.P1.remove(yxbVar);
            if (view instanceof t39) {
                ((t39) view).v(false, true);
            } else if (view instanceof uma) {
                ((uma) view).b(false, true);
            }
            S0(1);
        } else {
            qzc b2 = gj7.w1(this.a).b2(Long.valueOf(yxbVar.id));
            tub O03 = gj7.w1(this.a).O0(Long.valueOf(-yxbVar.id));
            if ((n6f.w(b2) && (((m = gj7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !gj7.w1(this.a).m4.f(-b2.id))) || (fj3.y(yxbVar.id) && (pe2.c0(O03) || (pe2.p0(O03) && pe2.A(this.a, O03, 24))))) {
                this.w2 = yxbVar;
                this.C1.g1(0, this.j2 - kf9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                zla zlaVar = new zla(this, yxbVar, atomicReference, view);
                atomicReference.set(new xx8((Object) this, (Object) atomicReference, (Object) zlaVar, (Object) yxbVar, (byte) 24));
                yv7 f = yv7.f(this.a);
                int i = yv7.z5;
                f.a(zlaVar, i);
                ArrayList m2 = gj7.w1(this.a).m4.m(-yxbVar.id);
                int i2 = this.a;
                if (m2 != null) {
                    zlaVar.didReceivedNotification(i, i2, Long.valueOf(-yxbVar.id));
                    return;
                } else {
                    gj7.w1(i2).m4.p(-yxbVar.id);
                    nm.i3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            xo6Var.k(yxbVar.id, yxbVar);
            if (view instanceof t39) {
                ((t39) view).v(true, true);
            } else if (view instanceof uma) {
                ((uma) view).b(true, true);
            }
            S0(2);
            long j2 = b6f.h(this.a).n;
            if (this.F2) {
                kma kmaVar = this.E1;
                xo6 xo6Var2 = kmaVar.e;
                ArrayList arrayList = kmaVar.d;
                yxb yxbVar2 = (yxb) xo6Var2.f(yxbVar.id);
                if (yxbVar2 == null) {
                    kmaVar.e.k(yxbVar.id, yxbVar);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, yxbVar);
                } else if (yxbVar2.id != j2) {
                    arrayList.remove(yxbVar2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, yxbVar2);
                }
                kmaVar.f();
                this.u2 = false;
                iv4 iv4Var = this.s2;
                iv4Var.r.setText("");
                z0(false);
                nm.x1(iv4Var.r);
            }
        }
        oma omaVar = this.G1;
        if (omaVar == null || (nmaVar = omaVar.L) == null) {
            return;
        }
        nmaVar.m(0, nmaVar.b());
    }

    @Override // dz0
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
            xo6 xo6Var = this.O1;
            int m = xo6Var.m();
            vla vlaVar = this.l1;
            wla wlaVar = this.m1;
            if (i3 >= m) {
                Editable text = wlaVar.getText();
                tx3 tx3Var = wlaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = sy6.e0(this.a).Z(charSequenceArr, true, true);
                ji2 ji2Var = this.Y1;
                int i4 = (ji2Var == null || !ji2Var.a.q) ? -1 : this.V1;
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i = 0;
                    while (i2 < xo6Var.m()) {
                        long j = xo6Var.j(i2);
                        long Q1 = gj7.w1(this.a).Q1(j);
                        if (Q1 <= 0) {
                            Q1 = fj3.j(gj7.w1(this.a).T2(j));
                        }
                        if (vlaVar.getTag() != null && tx3Var.length() > 0 && Q1 > 0) {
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
                    fma fmaVar = this.Q1;
                    ?? r9 = fmaVar != null ? fmaVar.e : 0;
                    if (this.z2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < xo6Var.m()) {
                            long j2 = xo6Var.j(i5);
                            long Q12 = gj7.w1(this.a).Q1(j2);
                            if (Q12 <= 0) {
                                Q12 = fj3.j(gj7.w1(this.a).T2(j2));
                            }
                            int i7 = i2;
                            if (this.z2 != null && vlaVar.getTag() != null && tx3Var.length() > 0 && charSequenceArr[i7] != null && Q12 > 0) {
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
                            for (int i9 = 0; i9 < xo6Var.m(); i9++) {
                                long j3 = xo6Var.j(i9);
                                long Q13 = gj7.w1(this.a).Q1(j3);
                                if (Q13 <= 0) {
                                    Q13 = fj3.j(gj7.w1(this.a).T2(j3));
                                }
                                if (vlaVar.getTag() != null && tx3Var.length() > 0 && Q13 > 0) {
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
                qk.Z(this.a, arrayList, i, new d8f() { // from class: qla
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [wie] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // d8f
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        xa7 xa7Var;
                        wla wlaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        xa7 xa7Var2;
                        tfa c2;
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
                        rma rmaVar = rma.this;
                        String[] strArr2 = rmaVar.I1;
                        vla vlaVar2 = rmaVar.l1;
                        wla wlaVar3 = rmaVar.m1;
                        HashMap hashMap3 = rmaVar.P1;
                        Long l3 = 0L;
                        xo6 xo6Var2 = rmaVar.O1;
                        ArrayList arrayList4 = rmaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= xo6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = xo6Var2.j(i15);
                                boolean F2 = gj7.w1(rmaVar.a).F2(j7);
                                vla vlaVar3 = vlaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.f(j7));
                                if (tL_forumTopic2 == null || !F2) {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = fj3.n(tL_forumTopic2.from_id);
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
                                    xa7Var3 = new xa7(rmaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (xa7Var3 != null) {
                                    xa7Var3.p = true;
                                }
                                if (vlaVar3.getTag() == null || wlaVar3.a.length() <= 0) {
                                    xa7Var4 = xa7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    xa7Var4 = xa7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    tfa c3 = tfa.c(charSequence == null ? null : charSequence.toString(), j7, xa7Var4, xa7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    c3.S = l5 == null ? 0L : l5.longValue();
                                    c3.T = j6;
                                    vfa.B(rmaVar.a).q0(c3);
                                }
                                boolean z10 = z8;
                                int p0 = vfa.B(rmaVar.a).p0(rmaVar.H1, j7, !rmaVar.C2, false, z10, 0, 0, xa7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (xo6Var2.m() == 1) {
                                    qk.q0(p0, r11, rmaVar.Z1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                vlaVar2 = vlaVar3;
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
                                yxb yxbVar = (yxb) xo6Var2.f(longValue2);
                                xo6Var2.l(longValue2);
                                if (yxbVar != null) {
                                    hashMap3.remove(yxbVar);
                                }
                            }
                            if (!xo6Var2.i()) {
                                rmaVar.H0(xo6Var2, arrayList2.size(), xo6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            fma fmaVar2 = rmaVar.Q1;
                            ?? r12 = fmaVar2 != null ? fmaVar2.e : 0;
                            if (rmaVar.z2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < xo6Var2.m()) {
                                    long j8 = xo6Var2.j(i17);
                                    boolean F22 = gj7.w1(rmaVar.a).F2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !F22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = fj3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || F22) {
                                        i13 = i17;
                                        l = l6;
                                        xa7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        xa7Var2 = new xa7(rmaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (rmaVar.z2 != null) {
                                        if (vlaVar2.getTag() != null && wlaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            xa7 xa7Var5 = xa7Var2;
                                            xa7Var2 = xa7Var5;
                                            vfa.B(rmaVar.a).q0(tfa.c(charSequenceArr3[0].toString(), j8, null, xa7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        c2 = tfa.c(null, j8, xa7Var2, xa7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        c2.I = rmaVar.z2;
                                    } else if (vlaVar2.getTag() == null || wlaVar3.a.length() <= 0) {
                                        c2 = tfa.c(strArr[r12], j8, xa7Var2, xa7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        c2 = tfa.c(charSequence2 == null ? null : charSequence2.toString(), j8, xa7Var2, xa7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    c2.S = l == null ? 0L : l.longValue();
                                    c2.T = j5;
                                    vfa.B(rmaVar.a).q0(c2);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < xo6Var2.m()) {
                                    long j9 = xo6Var2.j(i18);
                                    boolean F23 = gj7.w1(rmaVar.a).F2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !F23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = fj3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || F23) {
                                        z3 = z14;
                                        c = 0;
                                        xa7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        xa7Var = new xa7(rmaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (vlaVar2.getTag() == null || wlaVar3.a.length() <= 0) {
                                        wlaVar2 = wlaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        tfa c4 = tfa.c(charSequence3 == null ? null : charSequence3.toString(), j9, xa7Var, xa7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            wlaVar2 = wlaVar3;
                                            longValue = 0;
                                        } else {
                                            wlaVar2 = wlaVar3;
                                            longValue = l7.longValue();
                                        }
                                        c4.S = longValue;
                                        c4.T = j4;
                                        vfa.B(rmaVar.a).q0(c4);
                                    }
                                    xa7 xa7Var6 = xa7Var;
                                    tfa c5 = tfa.c(strArr2[r12], j9, xa7Var6, xa7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    c5.S = l7 == null ? 0L : l7.longValue();
                                    c5.T = j4;
                                    vfa.B(rmaVar.a).q0(c5);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    wlaVar3 = wlaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                rmaVar.H0(xo6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            rmaVar.H0(xo6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(xo6Var2.n(i11)), !z2);
                        }
                        hma hmaVar = rmaVar.m2;
                        if (hmaVar != null) {
                            hmaVar.G();
                        }
                        rmaVar.dismiss();
                    }
                });
                return;
            }
            if (qk.h(getContext(), this.a, xo6Var.j(i3), vlaVar.getTag() != null && wlaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void N0(boolean z) {
        vla vlaVar = this.l1;
        byte b = 1;
        if (z == (vlaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        vlaVar.setTag(z ? 1 : null);
        wla wlaVar = this.m1;
        if (wlaVar.getEditText().isFocused()) {
            nm.x1(wlaVar.getEditText());
        }
        wlaVar.m(true);
        FrameLayout frameLayout = this.W1;
        vla vlaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            vlaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            vlaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = fef.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = fef.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(vlaVar, (Property<vla, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(vlaVar2, (Property<vla, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(vlaVar2, (Property<vla, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(vlaVar2, (Property<vla, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.M1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.s1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.b2 && z) {
                f = nm.M(this.X1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new bma(this, z, b));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        int i = -this.B2;
        this.B2 = i;
        nm.F3(i, view, null);
        oy0.H.a();
        String r = j >= 0 ? n6f.r(gj7.w1(this.a).b2(Long.valueOf(j))) : "";
        boolean T3 = gj7.w1(this.a).T3();
        wie wieVar = this.K0;
        byte b = 1;
        FrameLayout frameLayout = this.u1;
        (T3 ? new u41(frameLayout, wieVar).Q(R.raw.star_premium_2, 36, nm.X2(ki6.a0(null, null, 2131743209, r))) : new u41(frameLayout, wieVar).K(R.raw.star_premium_2, nm.X2(ki6.a0(null, null, 2131743209, r)), ki6.M0(2131743208, null), new nla(this, b))).j();
    }

    public final void P0() {
        ib ibVar;
        vla vlaVar = this.l1;
        if (vlaVar == null) {
            return;
        }
        wla wlaVar = this.m1;
        if (wlaVar == null || !wlaVar.o()) {
            dma dmaVar = this.x2;
            if (dmaVar != null && (ibVar = dmaVar.L) != null && !ibVar.f) {
                Typeface typeface = nm.a;
            }
        } else {
            wlaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + nm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        vlaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        if (this.l2) {
            return;
        }
        boolean z = this.F2;
        sla slaVar = this.z1;
        sla slaVar2 = this.A1;
        sla slaVar3 = z ? slaVar2 : slaVar;
        if (slaVar3.getChildCount() > 0) {
            View childAt = slaVar3.getChildAt(0);
            for (int i = 0; i < slaVar3.getChildCount(); i++) {
                if (slaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = slaVar3.getChildAt(i);
                }
            }
            ue9 ue9Var = (ue9) slaVar3.J(childAt);
            int top = childAt.getTop() - nm.M(8.0f);
            int i2 = (top <= 0 || ue9Var == null || ue9Var.b() != 0) ? 0 : top;
            if (top < 0 || ue9Var == null || ue9Var.b() != 0) {
                this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                J0(true);
                top = i2;
            } else {
                this.E2 = childAt.getTop();
                J0(false);
            }
            kf9 kf9Var = this.y1;
            if (kf9Var.getVisibility() == 0) {
                if (kf9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = kf9Var.getChildAt(0);
                for (int i3 = 0; i3 < kf9Var.getChildCount(); i3++) {
                    if (kf9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = kf9Var.getChildAt(i3);
                    }
                }
                ue9 ue9Var2 = (ue9) kf9Var.J(childAt2);
                int top2 = childAt2.getTop() - nm.M(8.0f);
                int i4 = (top2 <= 0 || ue9Var2 == null || ue9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || ue9Var2 == null || ue9Var2.b() != 0) {
                    this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    J0(true);
                    top2 = i4;
                } else {
                    this.E2 = childAt2.getTop();
                    J0(false);
                }
                top = nm.Y1(kf9Var.getAlpha(), top, top2);
            }
            int i5 = this.j2;
            if (i5 != top) {
                this.k2 = i5;
                float f = top;
                int i6 = (int) (this.n2 + f);
                this.j2 = i6;
                slaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.n2 + f);
                this.j2 = i7;
                slaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.n2);
                this.j2 = i8;
                kf9Var.setTopGlowOffset(i8);
                this.k1.setTranslationY(this.j2 + this.n2);
                this.K1.setTranslationY(this.j2 + this.n2);
                this.b.invalidate();
            }
        }
    }

    public final void R0() {
        hua huaVar = this.t1;
        if (huaVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            huaVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        xo6 xo6Var = this.O1;
        if (xo6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.l1.getTag();
        wla wlaVar = this.m1;
        if (tag != null && wlaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < xo6Var.m(); i2++) {
            long j2 = ((yxb) xo6Var.n(i2)).id;
            long Q1 = gj7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = fj3.j(gj7.w1(this.a).T2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, xo6Var.m());
        boolean z = i != 0;
        ll3 ll3Var = this.n1;
        ll3Var.g(max, z);
        ll3Var.i(size, j, i != 0);
        N0(true);
        wlaVar.setPadding(0, 0, Math.max(nm.M(84.0f), ll3Var.l()), 0);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.r;
        if (i == i3) {
            kma kmaVar = this.E1;
            if (kmaVar != null) {
                kmaVar.E();
            }
            yv7.f(this.a).n(this, i3);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        wla wlaVar = this.m1;
        if (wlaVar != null) {
            nm.x1(wlaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        yv7.f(this.a).n(this, yv7.r);
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            z65 z65Var = this.J2;
            if (z65Var != null) {
                z65Var.a(aje.u0(aje.X5, this.K0));
            }
            uy0 uy0Var = this.c;
            if (uy0Var != null) {
                boolean z = nm.B(aje.u0(aje.b5, this.K0)) > 0.721f;
                if (z != this.R2) {
                    this.R2 = z;
                    nm.o3(uy0Var, z);
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        wla wlaVar = this.m1;
        if (wlaVar == null || !wlaVar.e) {
            super.onBackPressed();
        } else {
            wlaVar.m(true);
        }
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }

    public final void z0(boolean z) {
        iv4 iv4Var = this.s2;
        l7 l7Var = iv4Var.r;
        l7 l7Var2 = iv4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        sla slaVar = this.z1;
        sla slaVar2 = this.A1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && l7Var2.hasFocus()) || this.G2)) {
            this.u2 = true;
            if (this.w2 == null) {
                nm.Y3(slaVar, false, 0.98f, true, true);
                nm.W3(slaVar2, true);
            }
        } else {
            if (this.w2 == null) {
                nm.Y3(slaVar, true, 0.98f, true, true);
                nm.W3(slaVar2, false);
            }
            z2 = false;
        }
        if (this.F2 != z2 || z) {
            this.F2 = z2;
            oma omaVar = this.G1;
            omaVar.f();
            this.E1.f();
            boolean z3 = this.F2;
            int i = this.E2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((tb6) slaVar2.getLayoutManager()).g1(0, -slaVar2.getPaddingTop());
                } else {
                    ((tb6) slaVar2.getLayoutManager()).g1(0, this.E2 - slaVar2.getPaddingTop());
                }
                omaVar.E(l7Var2.getText().toString());
                return;
            }
            nd5 nd5Var = this.B1;
            if (i == Integer.MAX_VALUE) {
                nd5Var.g1(0, 0);
            } else {
                nd5Var.g1(0, 0);
            }
        }
    }

    public void I0(View view) {
    }

    public void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public rma(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public rma(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, wie wieVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, wieVar);
    }
}
