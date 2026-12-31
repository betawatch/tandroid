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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class bia extends sy0 implements ss7 {
    public static final /* synthetic */ int S2 = 0;
    public final dha A1;
    public ut5 A2;
    public final va5 B1;
    public int B2;
    public final va5 C1;
    public boolean C2;
    public final ig4 D1;
    public o8 D2;
    public final l72 E1;
    public int E2;
    public final zha F1;
    public boolean F2;
    public final yha G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final ts3 I2;
    public final byte J1;
    public final g45 J2;
    public final r5b K1;
    public final en0 K2;
    public final Drawable L1;
    public final en0 L2;
    public final View[] M1;
    public final en0 M2;
    public final AnimatorSet[] N1;
    public final xc0 N2;
    public final bm6 O1;
    public final cn0 O2;
    public final HashMap P1;
    public final ln0 P2;
    public final qha Q1;
    public final cn0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final xg2 Y1;
    public final wu1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public qxb e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final gha l1;
    public boolean l2;
    public final hha m1;
    public sha m2;
    public final wj3 n1;
    public float n2;
    public final gha o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final ti8 r1;
    public final wa9 r2;
    public final FrameLayout s1;
    public final vs4 s2;
    public final kpa t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public ata v2;
    public final LinearLayout w1;
    public qub w2;
    public AnimatorSet x1;
    public final oha x2;
    public final rb9 y1;
    public ArrayList y2;
    public final dha z1;
    public e0d z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bia(Context context, wu1 wu1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, wue wueVar) {
        super(1, wueVar, context, true);
        byte b;
        int i;
        float f;
        dha dhaVar;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.I1 = strArr;
        this.M1 = new View[2];
        this.N1 = new AnimatorSet[2];
        this.O1 = new bm6();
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
        this.A2 = ut5.e;
        this.B2 = 4;
        this.C2 = true;
        this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        pm.T(getWindow());
        g45 d = this.Y0.d(new xga(this, b5));
        this.J2 = d;
        if (Build.VERSION.SDK_INT < 31 || !oia.f()) {
            this.I2 = null;
            en0 en0Var = new en0(d, d, d);
            en0Var.j = this.Y0;
            this.L2 = en0Var;
            this.K2 = en0Var;
            this.M2 = en0Var;
        } else {
            ts3 ts3Var = new ts3(false);
            this.I2 = ts3Var;
            this.Y0.a(ts3Var);
            k45 k45Var = new k45(d);
            k45Var.f = d;
            k45Var.d = ts3Var;
            k45Var.e = -2;
            k45 k45Var2 = new k45(d);
            k45Var2.f = d;
            k45Var2.d = ts3Var;
            k45Var2.e = -3;
            en0 en0Var2 = new en0(k45Var, k45Var, k45Var);
            this.K2 = en0Var2;
            en0Var2.k = true;
            int M = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
            en0Var2.d = M;
            en0Var2.e = M;
            en0Var2.j = this.Y0;
            en0 en0Var3 = new en0(k45Var2, k45Var2, k45Var2);
            this.L2 = en0Var3;
            en0Var3.k = true;
            int M2 = pm.M(48.0f);
            en0Var3.d = M2;
            en0Var3.e = M2;
            j35 j35Var = this.Y0;
            en0Var3.j = j35Var;
            en0 en0Var4 = new en0(d, d, d);
            this.M2 = en0Var4;
            en0Var4.j = j35Var;
        }
        this.K0 = wueVar;
        this.T1 = z4;
        this.a2 = pm.X(context);
        this.b2 = z3;
        byte b6 = 3;
        if (z3) {
            this.K0 = new i63(b6);
        }
        d.a(ave.u0(ave.X5, this.K0));
        this.Z1 = wu1Var;
        Drawable e = c50.e(context, R.drawable.sheet_shadow_round);
        this.L1 = e;
        int i5 = ave.b5;
        this.d0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(ave.u0(i5, this.K0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.Y = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            z77 z77Var = (z77) arrayList.get(0);
            String q = nth.q(gg7.w1(this.a).f2(z77.E0(z77Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                dd8.r(sb, gg7.w1(this.a).S2, "/", q, "/");
                sb.append(z77Var.j1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && z77Var.L2()) {
                    strArr2[0] = c50.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.H1 = arrayList;
        this.G1 = new yha(this, context);
        this.h2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.I = true;
        this.A0 = new dv(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                z77 z77Var2 = (z77) this.H1.get(i6);
                if (z77Var2.Q4()) {
                    this.J1 = (byte) 3;
                } else if (z77Var2.g4()) {
                    byte b7 = z77Var2.m4() ? (byte) 2 : (byte) 1;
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
            n2e n2eVar = new n2e();
            n2eVar.id = ((z77) arrayList.get(0)).j1();
            n2eVar.channel = gg7.w1(this.a).j1(((z77) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(n2eVar, new pa7(this, context, (byte) 29));
        }
        oha ohaVar = new oha(this, context);
        this.x2 = ohaVar;
        this.b = ohaVar;
        ohaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, this.A2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.k1 = frameLayout;
        frameLayout.setBackground(new pha(this));
        if (this.b2 && this.i2[1] != null) {
            qha qhaVar = new qha(this, context);
            this.Q1 = qhaVar;
            frameLayout.addView(qhaVar, g2i.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        vs4 vs4Var = new vs4(context, this.K0);
        this.s2 = vs4Var;
        iha ihaVar = new iha(this, b2);
        n7 n7Var = vs4Var.r;
        n7Var.addTextChangedListener(ihaVar);
        n7Var.setHint(rf6.M0(2131744963, null));
        n7Var.setOnEditorActionListener(new u6(this, (byte) 26));
        vs4Var.setCloseButtonOnClickListener(new yga(this, b4));
        frameLayout.addView(vs4Var, g2i.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.t2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = ave.d5;
        byte b8 = 5;
        bwe.l(aVar, 5, i8, this.K0);
        bwe.l(aVar, 6, ave.k5, this.K0);
        bwe.l(aVar, 1, ave.t6, null);
        bwe.l(aVar, 3, ave.o8, null);
        aVar.setActionBarMenuOnItemClick(new po8(this, (byte) 21));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, g2i.e(-1, 58, 83));
        rb9 rb9Var = new rb9(context, this.K0);
        this.y1 = rb9Var;
        va5 va5Var = new va5(4);
        this.C1 = va5Var;
        rb9Var.setLayoutManager(va5Var);
        va5Var.O = new eha(this, b3);
        rb9Var.setOnScrollListener(new fha(this, b3));
        zha zhaVar = new zha(this, context);
        this.F1 = zhaVar;
        rb9Var.setAdapter(zhaVar);
        int i9 = ave.u5;
        bwe.l(rb9Var, 21, i9, this.K0);
        rb9Var.setVerticalScrollBarEnabled(false);
        rb9Var.setHorizontalScrollBarEnabled(false);
        rb9Var.setOverScrollMode(2);
        rb9Var.setSelectorDrawableColor(0);
        rb9Var.setItemSelectorColorProvider(new qba(b8));
        rb9Var.setPadding(0, 0, 0, pm.M(48.0f));
        rb9Var.setClipToPadding(false);
        rb9Var.i(new di3(b));
        rb9Var.setOnItemClickListener(new fb9(this) { // from class: zga
            public final /* synthetic */ bia b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // fb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                qub qubVar;
                evb evbVar;
                byte b9 = b4;
                qub qubVar2 = null;
                bia biaVar = this.b;
                switch (b9) {
                    case 0:
                        vs4 vs4Var2 = biaVar.s2;
                        HashMap hashMap = biaVar.P1;
                        bm6 bm6Var = biaVar.O1;
                        l72 l72Var = biaVar.E1;
                        zha zhaVar2 = biaVar.F1;
                        if (zhaVar2.d && i10 == 1) {
                            qub qubVar3 = biaVar.w2;
                            if (qubVar3 != null) {
                                bm6Var.k(qubVar3.id, qubVar3);
                                hashMap.remove(qubVar3);
                                biaVar.S0(2);
                                if (biaVar.F2 || biaVar.G2) {
                                    if (((qub) ((bm6) l72Var.f).f(qubVar3.id)) == null) {
                                        ((bm6) l72Var.f).k(qubVar3.id, qubVar3);
                                        ArrayList arrayList2 = (ArrayList) l72Var.e;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, qubVar3);
                                    }
                                    l72Var.f();
                                    biaVar.u2 = false;
                                    vs4Var2.r.setText("");
                                    biaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < biaVar.E0().getChildCount(); i11++) {
                                    View childAt = biaVar.E0().getChildAt(i11);
                                    if (childAt instanceof eia) {
                                        eia eiaVar = (eia) childAt;
                                        if (eiaVar.getCurrentDialog() == biaVar.w2.id) {
                                            eiaVar.d(null, false, true);
                                            eiaVar.b(true, true);
                                        }
                                    }
                                }
                                biaVar.z0();
                                break;
                            }
                        } else {
                            fyb E = zhaVar2.E(i10);
                            if (E != null && (qubVar = biaVar.w2) != null) {
                                long j = qubVar.id;
                                boolean F2 = gg7.w1(biaVar.a).F2(j);
                                qub qubVar4 = biaVar.w2;
                                bm6Var.k(j, qubVar4);
                                hashMap.put(qubVar4, E);
                                biaVar.S0(2);
                                if (biaVar.F2 || biaVar.G2) {
                                    if (((qub) ((bm6) l72Var.f).f(qubVar4.id)) == null) {
                                        ((bm6) l72Var.f).k(qubVar4.id, qubVar4);
                                        ArrayList arrayList3 = (ArrayList) l72Var.e;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, qubVar4);
                                    }
                                    l72Var.f();
                                    biaVar.u2 = false;
                                    vs4Var2.r.setText("");
                                    biaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < biaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = biaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof eia) {
                                        eia eiaVar2 = (eia) childAt2;
                                        if (eiaVar2.getCurrentDialog() == biaVar.w2.id) {
                                            eiaVar2.d(E, F2, true);
                                            eiaVar2.b(true, true);
                                        }
                                    }
                                }
                                biaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = (ArrayList) biaVar.E1.e;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                qubVar2 = (qub) arrayList4.get(i13);
                            }
                            if (qubVar2 != null) {
                                biaVar.K0(view, qubVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            yha yhaVar = biaVar.G1;
                            bia biaVar2 = yhaVar.O;
                            int i14 = yhaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = yhaVar.d.size();
                                    ArrayList arrayList5 = yhaVar.d;
                                    if (i15 < size2) {
                                        qubVar2 = ((rha) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = yhaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            evbVar = new evb();
                                            if (tLObject instanceof s8d) {
                                                evbVar.id = ((s8d) tLObject).id;
                                            } else if (tLObject instanceof iqb) {
                                                evbVar.id = -((iqb) tLObject).id;
                                            }
                                            qubVar2 = evbVar;
                                        }
                                    }
                                }
                                if (qubVar2 == null) {
                                    biaVar.K0(view, qubVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < biaVar2.y2.size()) {
                                    TLObject tLObject2 = ((hn3) biaVar2.y2.get(i16)).a;
                                    evbVar = new evb();
                                    if (tLObject2 instanceof s8d) {
                                        evbVar.id = ((s8d) tLObject2).id;
                                    } else if (tLObject2 instanceof iqb) {
                                        evbVar.id = -((iqb) tLObject2).id;
                                    }
                                    qubVar2 = evbVar;
                                }
                                if (qubVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        rb9Var.setVisibility(8);
        this.b.addView(rb9Var, g2i.e(-1, -1, 51));
        dha dhaVar2 = new dha(this, context, this.K0, b4);
        this.z1 = dhaVar2;
        dhaVar2.setSelectorDrawableColor(0);
        dhaVar2.setItemSelectorColorProvider(new qba(b8));
        dhaVar2.setPadding(0, 0, 0, pm.M(48.0f));
        dhaVar2.setClipToPadding(false);
        getContext();
        va5 va5Var2 = new va5(4);
        this.B1 = va5Var2;
        dhaVar2.setLayoutManager(va5Var2);
        this.N2 = new xc0(this, (byte) 12);
        va5Var2.O = new eha(this, b4);
        dhaVar2.setHorizontalScrollBarEnabled(false);
        dhaVar2.setVerticalScrollBarEnabled(false);
        dhaVar2.setOverScrollMode(2);
        dhaVar2.i(new di3((byte) 13));
        this.b.addView(dhaVar2, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        l72 l72Var = new l72(this, context);
        this.E1 = l72Var;
        dhaVar2.setAdapter(l72Var);
        bwe.l(dhaVar2, 21, i9, this.K0);
        dhaVar2.setOnItemClickListener(new fb9(this) { // from class: zga
            public final /* synthetic */ bia b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // fb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                qub qubVar;
                evb evbVar;
                byte b9 = b2;
                qub qubVar2 = null;
                bia biaVar = this.b;
                switch (b9) {
                    case 0:
                        vs4 vs4Var2 = biaVar.s2;
                        HashMap hashMap = biaVar.P1;
                        bm6 bm6Var = biaVar.O1;
                        l72 l72Var2 = biaVar.E1;
                        zha zhaVar2 = biaVar.F1;
                        if (zhaVar2.d && i10 == 1) {
                            qub qubVar3 = biaVar.w2;
                            if (qubVar3 != null) {
                                bm6Var.k(qubVar3.id, qubVar3);
                                hashMap.remove(qubVar3);
                                biaVar.S0(2);
                                if (biaVar.F2 || biaVar.G2) {
                                    if (((qub) ((bm6) l72Var2.f).f(qubVar3.id)) == null) {
                                        ((bm6) l72Var2.f).k(qubVar3.id, qubVar3);
                                        ArrayList arrayList2 = (ArrayList) l72Var2.e;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, qubVar3);
                                    }
                                    l72Var2.f();
                                    biaVar.u2 = false;
                                    vs4Var2.r.setText("");
                                    biaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < biaVar.E0().getChildCount(); i11++) {
                                    View childAt = biaVar.E0().getChildAt(i11);
                                    if (childAt instanceof eia) {
                                        eia eiaVar = (eia) childAt;
                                        if (eiaVar.getCurrentDialog() == biaVar.w2.id) {
                                            eiaVar.d(null, false, true);
                                            eiaVar.b(true, true);
                                        }
                                    }
                                }
                                biaVar.z0();
                                break;
                            }
                        } else {
                            fyb E = zhaVar2.E(i10);
                            if (E != null && (qubVar = biaVar.w2) != null) {
                                long j = qubVar.id;
                                boolean F2 = gg7.w1(biaVar.a).F2(j);
                                qub qubVar4 = biaVar.w2;
                                bm6Var.k(j, qubVar4);
                                hashMap.put(qubVar4, E);
                                biaVar.S0(2);
                                if (biaVar.F2 || biaVar.G2) {
                                    if (((qub) ((bm6) l72Var2.f).f(qubVar4.id)) == null) {
                                        ((bm6) l72Var2.f).k(qubVar4.id, qubVar4);
                                        ArrayList arrayList3 = (ArrayList) l72Var2.e;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, qubVar4);
                                    }
                                    l72Var2.f();
                                    biaVar.u2 = false;
                                    vs4Var2.r.setText("");
                                    biaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < biaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = biaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof eia) {
                                        eia eiaVar2 = (eia) childAt2;
                                        if (eiaVar2.getCurrentDialog() == biaVar.w2.id) {
                                            eiaVar2.d(E, F2, true);
                                            eiaVar2.b(true, true);
                                        }
                                    }
                                }
                                biaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = (ArrayList) biaVar.E1.e;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                qubVar2 = (qub) arrayList4.get(i13);
                            }
                            if (qubVar2 != null) {
                                biaVar.K0(view, qubVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            yha yhaVar = biaVar.G1;
                            bia biaVar2 = yhaVar.O;
                            int i14 = yhaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = yhaVar.d.size();
                                    ArrayList arrayList5 = yhaVar.d;
                                    if (i15 < size2) {
                                        qubVar2 = ((rha) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = yhaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            evbVar = new evb();
                                            if (tLObject instanceof s8d) {
                                                evbVar.id = ((s8d) tLObject).id;
                                            } else if (tLObject instanceof iqb) {
                                                evbVar.id = -((iqb) tLObject).id;
                                            }
                                            qubVar2 = evbVar;
                                        }
                                    }
                                }
                                if (qubVar2 == null) {
                                    biaVar.K0(view, qubVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < biaVar2.y2.size()) {
                                    TLObject tLObject2 = ((hn3) biaVar2.y2.get(i16)).a;
                                    evbVar = new evb();
                                    if (tLObject2 instanceof s8d) {
                                        evbVar.id = ((s8d) tLObject2).id;
                                    } else if (tLObject2 instanceof iqb) {
                                        evbVar.id = -((iqb) tLObject2).id;
                                    }
                                    qubVar2 = evbVar;
                                }
                                if (qubVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        dhaVar2.setOnScrollListener(new fha(this, b4));
        this.Y0.b(dhaVar2);
        dha dhaVar3 = new dha(this, context, this.K0, b2);
        this.A1 = dhaVar3;
        dhaVar3.setItemSelectorColorProvider(new qba(b8));
        dhaVar3.setSelectorDrawableColor(0);
        dhaVar3.setPadding(0, 0, 0, pm.M(48.0f));
        dhaVar3.setClipToPadding(false);
        getContext();
        ig4 ig4Var = new ig4(4, 0, dhaVar3);
        this.D1 = ig4Var;
        dhaVar3.setLayoutManager(ig4Var);
        ig4Var.O = new eha(this, b2);
        dhaVar3.setOnItemClickListener(new fb9(this) { // from class: zga
            public final /* synthetic */ bia b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // fb9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void f(int i10, View view) {
                qub qubVar;
                evb evbVar;
                byte b9 = b3;
                qub qubVar2 = null;
                bia biaVar = this.b;
                switch (b9) {
                    case 0:
                        vs4 vs4Var2 = biaVar.s2;
                        HashMap hashMap = biaVar.P1;
                        bm6 bm6Var = biaVar.O1;
                        l72 l72Var2 = biaVar.E1;
                        zha zhaVar2 = biaVar.F1;
                        if (zhaVar2.d && i10 == 1) {
                            qub qubVar3 = biaVar.w2;
                            if (qubVar3 != null) {
                                bm6Var.k(qubVar3.id, qubVar3);
                                hashMap.remove(qubVar3);
                                biaVar.S0(2);
                                if (biaVar.F2 || biaVar.G2) {
                                    if (((qub) ((bm6) l72Var2.f).f(qubVar3.id)) == null) {
                                        ((bm6) l72Var2.f).k(qubVar3.id, qubVar3);
                                        ArrayList arrayList2 = (ArrayList) l72Var2.e;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, qubVar3);
                                    }
                                    l72Var2.f();
                                    biaVar.u2 = false;
                                    vs4Var2.r.setText("");
                                    biaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < biaVar.E0().getChildCount(); i11++) {
                                    View childAt = biaVar.E0().getChildAt(i11);
                                    if (childAt instanceof eia) {
                                        eia eiaVar = (eia) childAt;
                                        if (eiaVar.getCurrentDialog() == biaVar.w2.id) {
                                            eiaVar.d(null, false, true);
                                            eiaVar.b(true, true);
                                        }
                                    }
                                }
                                biaVar.z0();
                                break;
                            }
                        } else {
                            fyb E = zhaVar2.E(i10);
                            if (E != null && (qubVar = biaVar.w2) != null) {
                                long j = qubVar.id;
                                boolean F2 = gg7.w1(biaVar.a).F2(j);
                                qub qubVar4 = biaVar.w2;
                                bm6Var.k(j, qubVar4);
                                hashMap.put(qubVar4, E);
                                biaVar.S0(2);
                                if (biaVar.F2 || biaVar.G2) {
                                    if (((qub) ((bm6) l72Var2.f).f(qubVar4.id)) == null) {
                                        ((bm6) l72Var2.f).k(qubVar4.id, qubVar4);
                                        ArrayList arrayList3 = (ArrayList) l72Var2.e;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, qubVar4);
                                    }
                                    l72Var2.f();
                                    biaVar.u2 = false;
                                    vs4Var2.r.setText("");
                                    biaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < biaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = biaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof eia) {
                                        eia eiaVar2 = (eia) childAt2;
                                        if (eiaVar2.getCurrentDialog() == biaVar.w2.id) {
                                            eiaVar2.d(E, F2, true);
                                            eiaVar2.b(true, true);
                                        }
                                    }
                                }
                                biaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = (ArrayList) biaVar.E1.e;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                qubVar2 = (qub) arrayList4.get(i13);
                            }
                            if (qubVar2 != null) {
                                biaVar.K0(view, qubVar2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            yha yhaVar = biaVar.G1;
                            bia biaVar2 = yhaVar.O;
                            int i14 = yhaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = yhaVar.d.size();
                                    ArrayList arrayList5 = yhaVar.d;
                                    if (i15 < size2) {
                                        qubVar2 = ((rha) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = yhaVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            evbVar = new evb();
                                            if (tLObject instanceof s8d) {
                                                evbVar.id = ((s8d) tLObject).id;
                                            } else if (tLObject instanceof iqb) {
                                                evbVar.id = -((iqb) tLObject).id;
                                            }
                                            qubVar2 = evbVar;
                                        }
                                    }
                                }
                                if (qubVar2 == null) {
                                    biaVar.K0(view, qubVar2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < biaVar2.y2.size()) {
                                    TLObject tLObject2 = ((hn3) biaVar2.y2.get(i16)).a;
                                    evbVar = new evb();
                                    if (tLObject2 instanceof s8d) {
                                        evbVar.id = ((s8d) tLObject2).id;
                                    } else if (tLObject2 instanceof iqb) {
                                        evbVar.id = -((iqb) tLObject2).id;
                                    }
                                    qubVar2 = evbVar;
                                }
                                if (qubVar2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        dhaVar3.setHasFixedSize(true);
        dhaVar3.setItemAnimator(null);
        dhaVar3.setHorizontalScrollBarEnabled(false);
        dhaVar3.setVerticalScrollBarEnabled(false);
        dhaVar3.setOnScrollListener(new fha(this, b2));
        dhaVar3.i(new di3((byte) 14));
        dhaVar3.setAdapter(this.G1);
        bwe.l(dhaVar3, 21, i9, this.K0);
        this.r2 = new wa9(dhaVar3, true);
        zm4 zm4Var = new zm4(context, this.K0);
        zm4Var.setViewType(12);
        r5b r5bVar = new r5b(context, zm4Var, 1, this.K0);
        this.K1 = r5bVar;
        r5bVar.addView(zm4Var, 0);
        r5bVar.setAnimateLayoutChange(true);
        r5bVar.e(false, false);
        boolean z5 = this.b2;
        ysa ysaVar = r5bVar.d;
        if (z5) {
            bwe.X(ysaVar, ave.Wg, this.K0);
        }
        ysaVar.setText(rf6.M0(2131747703, null));
        dhaVar3.setEmptyView(r5bVar);
        dhaVar3.setHideIfEmpty(false);
        dhaVar3.a2 = true;
        dhaVar3.b2 = false;
        this.b.addView(r5bVar, g2i.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(dhaVar3, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ti8 ti8Var = new ti8((byte) 9, context, this);
        this.r1 = ti8Var;
        this.b.addView(ti8Var, g2i.e(-1, ws7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.i1(), 51);
        layoutParams.topMargin = pm.M((!this.b2 || this.i2[1] == null) ? 58.0f : 111.0f);
        this.M1[0] = new View(context);
        View view = this.M1[0];
        int i10 = ave.P5;
        bwe.h(i10, this.K0, view);
        this.M1[0].setAlpha(0.0f);
        this.M1[0].setTag(1);
        this.b.addView(this.M1[0], layoutParams);
        this.b.addView(frameLayout, g2i.e(-1, (!this.b2 || this.i2[1] == null) ? 58 : ws7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, pm.i1(), 83);
        layoutParams2.bottomMargin = pm.M(48.0f);
        this.M1[1] = new View(context);
        bwe.h(i10, this.K0, this.M1[1]);
        this.M1[1].setLayoutParams(layoutParams2);
        if (this.h2 || this.i2[0] != null) {
            f = 4.0f;
            if (this.b2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.p1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.s1 = frameLayout3;
                frameLayout2.addView(frameLayout3, g2i.d(-1, -1.0f, ws7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, g2i.e(-1, -1, ws7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                u8i.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new wga(this, (byte) 4));
                kpa kpaVar = new kpa(context);
                this.t1 = kpaVar;
                kpaVar.setTextSize(15);
                bwe.W(kpaVar, ave.Cl, this.K0);
                kpaVar.setEllipsizeByGradient(true);
                R0();
                linearLayout3.addView(kpaVar, g2i.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                bwe.X(textView, ave.A6, this.K0);
                textView.setText(rf6.M0(2131751690, null).toUpperCase());
                textView.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
                textView.setTypeface(pm.o());
                textView.setGravity(17);
                int i11 = ave.c6;
                rq9 W = ave.W(ave.u0(i11, this.K0), 4, 4);
                xve M3 = bwe.M(i11);
                wue wueVar2 = this.K0;
                textView.setBackground(W);
                dhaVar = dhaVar3;
                bwe.j(textView, W, null, M3, wueVar2);
                linearLayout3.addView(textView, g2i.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new wga(this, (byte) 5));
                u8i.a(textView);
                this.b.addView(frameLayout2, g2i.e(-1, 58, 83));
                ArrayList arrayList2 = this.H1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((z77) this.H1.get(0)).k != null && ((z77) this.H1.get(0)).k.forwards > 0) {
                    final z77 z77Var3 = (z77) this.H1.get(0);
                    if (gd2.N(gg7.w1(this.a).O0(Long.valueOf(-z77.E0(z77Var3.k)))) && !z77.z3(z77Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = dd8.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: cha
                            public final /* synthetic */ bia b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                z77 z77Var4 = z77Var3;
                                bia biaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = biaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            biaVar.dismiss();
                                            eVar.presentFragment(new da7(z77Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = biaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            biaVar.dismiss();
                                            eVar2.presentFragment(new da7(z77Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), pm.M(4.0f));
                        rq9 W2 = ave.W(ave.u0(i11, this.K0), 6, 6);
                        xve M4 = bwe.M(i11);
                        wue wueVar3 = this.K0;
                        linearLayout.setBackground(W2);
                        bwe.j(linearLayout, W2, null, M4, wueVar3);
                        u8i.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = ave.El;
                        bwe.s(imageView, i12, this.K0, PorterDuff.Mode.SRC_IN);
                        linearLayout.addView(imageView, g2i.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        bwe.X(textView2, i12, this.K0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(rf6.E(z77Var3.k.forwards, ','));
                        linearLayout.addView(textView2, g2i.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, g2i.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, g2i.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                i2 = 11;
                linearLayout = null;
                linearLayout2.addView(linearLayout3, g2i.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                dhaVar = dhaVar3;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.p1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.s1 = frameLayout5;
                frameLayout4.addView(frameLayout5, g2i.d(-1, -1.0f, ws7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = ave.c6;
                rq9 W3 = ave.W(ave.u0(i13, this.K0), 20, 20);
                xve M5 = bwe.M(i13);
                wue wueVar4 = this.K0;
                textView3.setBackground(W3);
                bwe.j(textView3, W3, null, M5, wueVar4);
                bwe.X(textView3, this.b2 ? ave.Yg : ave.h5, this.K0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                textView3.setTypeface(pm.o());
                textView3.setGravity(17);
                if (!this.b2 || this.i2[1] == null) {
                    textView3.setText(rf6.M0(2131751685, null).toUpperCase());
                } else {
                    textView3.setText(rf6.M0(2131742795, null).toUpperCase());
                }
                textView3.setOnClickListener(new wga(this, (byte) 6));
                frameLayout5.addView(textView3, g2i.e(-1, -1, ws7.D1));
                this.b.addView(frameLayout4, g2i.e(-1, 58, 87));
                ArrayList arrayList3 = this.H1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((z77) this.H1.get(0)).k != null && ((z77) this.H1.get(0)).k.forwards > 0) {
                    final z77 z77Var4 = (z77) this.H1.get(0);
                    if (gd2.N(gg7.w1(this.a).O0(Long.valueOf(-z77.E0(z77Var4.k)))) && !z77.z3(z77Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.w1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        rq9 W4 = ave.W(ave.u0(this.b2 ? ave.Ng : i13, this.K0), 20, 20);
                        xve M6 = bwe.M(this.b2 ? ave.Ng : i13);
                        wue wueVar5 = this.K0;
                        linearLayout4.setBackground(W4);
                        bwe.j(linearLayout4, W4, null, M6, wueVar5);
                        frameLayout5.addView(linearLayout4, g2i.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: cha
                            public final /* synthetic */ bia b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                z77 z77Var42 = z77Var4;
                                bia biaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = biaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            biaVar.dismiss();
                                            eVar.presentFragment(new da7(z77Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = biaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            biaVar.dismiss();
                                            eVar2.presentFragment(new da7(z77Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        bwe.s(imageView2, this.b2 ? ave.Yg : ave.h5, this.K0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, g2i.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(z77Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        bwe.X(textView4, this.b2 ? ave.Yg : ave.h5, this.K0);
                        textView4.setGravity(16);
                        textView4.setTypeface(pm.o());
                        linearLayout4.addView(textView4, g2i.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.M1[1].setAlpha(0.0f);
            dhaVar = dhaVar3;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.u1 = frameLayout6;
        this.b.addView(frameLayout6, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.s1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.v1 = frameLayout7;
        this.b.addView(frameLayout7, g2i.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        gha ghaVar = new gha(this, context, (byte) 0);
        this.l1 = ghaVar;
        ghaVar.setWillNotDraw(false);
        ghaVar.setAlpha(0.0f);
        ghaVar.setVisibility(4);
        this.b.addView(ghaVar, g2i.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        ghaVar.setOnTouchListener(new n42((byte) 20));
        jy0 jy0Var = this.c;
        boolean z6 = pm.B(ave.u0(ave.b5, this.K0)) > 0.721f;
        this.R2 = z6;
        pm.o3(jy0Var, z6);
        hha hhaVar = new hha(this, context, ohaVar, this.K0);
        this.m1 = hhaVar;
        hhaVar.N = true;
        if (this.b2) {
            xv3 editText = hhaVar.getEditText();
            int i14 = ave.Wg;
            editText.setTextColor(ave.u0(i14, this.K0));
            hhaVar.getEditText().setCursorColor(ave.u0(i14, this.K0));
        }
        hhaVar.setHint(rf6.M0(2131744985, null));
        hhaVar.v();
        hhaVar.setPadding(0, 0, pm.M(84.0f), 0);
        ghaVar.addView(hhaVar, g2i.e(-1, -2, 51));
        ghaVar.setClipChildren(false);
        ghaVar.setClipToPadding(false);
        hhaVar.setClipChildren(false);
        hhaVar.getEditText().addTextChangedListener(new iha(this, (byte) 0));
        gha ghaVar2 = new gha(this, context, (byte) 1);
        this.o1 = ghaVar2;
        ghaVar2.setFocusable(true);
        ghaVar2.setFocusableInTouchMode(true);
        ghaVar2.setVisibility(4);
        ghaVar2.setScaleX(0.2f);
        ghaVar2.setScaleY(0.2f);
        ghaVar2.setAlpha(0.0f);
        this.b.addView(ghaVar2, g2i.e(ws7.u1, 50, 85));
        wj3 wj3Var = new wj3(this, context, this.K0);
        this.n1 = wj3Var;
        int M7 = pm.M(52.0f);
        int M8 = pm.M(38.0f);
        wj3Var.O = M7;
        wj3Var.P = M8;
        float M9 = pm.M(1.0f);
        float M10 = pm.M(6.0f);
        wj3Var.S = M9;
        wj3Var.T = M10;
        wj3Var.w0 = true;
        ghaVar2.addView(wj3Var, g2i.g());
        wj3Var.setOnClickListener(new wga(this, (byte) 0));
        wj3Var.setOnLongClickListener(new lu(this, (byte) 17));
        this.d2.setTextSize(pm.M(12.0f));
        this.d2.setTypeface(pm.o());
        if (num != null) {
            this.V1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.W1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.X1 = linearLayout5;
            linearLayout5.setPadding(pm.M(12.0f), pm.M(f), pm.M(12.0f), pm.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = ave.c6;
            rq9 W5 = ave.W(ave.u0(i15, this.K0), 6, 6);
            xve M11 = bwe.M(i15);
            wue wueVar6 = this.K0;
            linearLayout5.setBackground(W5);
            bwe.j(linearLayout5, W5, null, M11, wueVar6);
            xg2 xg2Var = new xg2(24, this.K0, context);
            this.Y1 = xg2Var;
            xg2Var.b(ave.b7, ave.d7, ave.e7);
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(false, false);
            xg2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(xg2Var, g2i.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            bwe.X(textView5, i8, this.K0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(rf6.Z(2131742990, pm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, g2i.t(-2, -2, 16, 9, 0, 0, 0));
            u8i.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new wga(this, (byte) 1));
            frameLayout8.addView(linearLayout5, g2i.e(-2, -2, 17));
            if (this.p1 == null) {
                View view2 = new View(context);
                bwe.h(ave.X6, this.K0, view2);
                frameLayout8.addView(view2, g2i.a(-1.0f, this.b2 ? 0.66f : 1.0f / pm.p, 55));
            }
            this.b.addView(frameLayout8, g2i.e(-1, 58, 83));
            if (this.p1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        ln0 ln0Var = new ln0(this.M2.b(ti8Var, null));
        this.P2 = ln0Var;
        if (oia.f()) {
            a3i.e(262144);
        }
        ln0Var.b(pm.M(72.0f), true);
        cn0 b11 = this.L2.b(this.x2, u3h.f(this.K0));
        this.O2 = b11;
        b11.X = true;
        b11.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
        b11.v(pm.M(32.0f));
        b11.V.g = 0.4f;
        b11.o();
        cn0 b12 = this.K2.b(ghaVar, u3h.f(this.K0));
        this.Q2 = b12;
        b12.s(pm.M(22.0f));
        b12.r(pm.M(9.0f));
        ghaVar.setPadding(pm.M(9.0f), pm.M(7.0f), pm.M(9.0f), pm.M(7.0f));
        FrameLayout frameLayout9 = this.s1;
        if (frameLayout9 != null) {
            cn0 b13 = this.K2.b(frameLayout9, u3h.f(this.K0));
            b13.r(pm.M(9.0f));
            b13.s(pm.M(22.0f));
            this.s1.setBackground(b13);
            this.s1.setPadding(pm.M(9.0f), pm.M(9.0f), pm.M(9.0f), pm.M(9.0f));
        }
        FrameLayout frameLayout10 = this.W1;
        if (frameLayout10 != null) {
            cn0 b14 = this.K2.b(frameLayout10, u3h.f(this.K0));
            b14.r(pm.M(9.0f));
            b14.s(pm.M(22.0f));
            this.W1.setBackground(b14);
            this.W1.setPadding(pm.M(9.0f), pm.M(9.0f), pm.M(9.0f), pm.M(9.0f));
        }
        S0(0);
        jl3.F4(l5.a(this.a));
        if (((ArrayList) l72Var.e).isEmpty()) {
            ws7.f(this.a).b(this, ws7.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        wi7.c0(i16).a.b(new nu(i16, (int) b15, (Object) new jha(this), (byte) 5));
        cw6.e0(this.a).Q0(true);
        this.Y0.i(this.b);
        this.Y0.a = new xga(this, b15);
        pm.V3(1.0f, dhaVar2, true, false);
        pm.V3(1.0f, dhaVar, false, false);
        jy0 jy0Var2 = this.c;
        xga xgaVar = new xga(this, (byte) 1);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(jy0Var2, xgaVar);
    }

    public static bia B0(Context context, z77 z77Var, String str, boolean z, String str2) {
        return new bia(context, z77Var != null ? zo6.t(z77Var) : null, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, wue wueVar) {
        int u0 = ave.u0(i, wueVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            bwe.R(childAt, ave.W(u0, i4, i3), null, bwe.M(i), wueVar);
            i2++;
        }
    }

    public final void A0() {
        boolean z = false;
        if (this.e2 == null && this.i2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
            sha shaVar = this.m2;
            if ((shaVar == null || !shaVar.I()) && (this.a2 instanceof LaunchActivity)) {
                qxb qxbVar = this.e2;
                if (qxbVar != null && qxbVar.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.a2).I0(new v74((byte) 7, z));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sy0
    public void C() {
        super.C();
        hha hhaVar = this.m1;
        if (hhaVar != null) {
            hhaVar.q();
        }
    }

    public final int C0() {
        dha dhaVar = this.z1;
        if (dhaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = dhaVar.getChildAt(0);
        bb9 bb9Var = (bb9) dhaVar.J(childAt);
        if (bb9Var == null) {
            return -1000;
        }
        int paddingTop = dhaVar.getPaddingTop();
        if (bb9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.i2;
        qha qhaVar = this.Q1;
        if (qhaVar != null) {
            str = strArr[qhaVar.e ? 1 : 0];
        } else {
            qxb qxbVar = this.e2;
            String str2 = qxbVar != null ? qxbVar.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        xg2 xg2Var = this.Y1;
        if (xg2Var != null && xg2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", pm.o0(this.V1)).build().toString();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final rb9 E0() {
        return (this.F2 || this.G2) ? this.A1 : this.z1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        rb9 rb9Var = this.y1;
        rb9Var.setPivotX(width);
        rb9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        rb9Var.setScaleX(f3);
        rb9Var.setScaleY(f3);
        rb9Var.setAlpha(f);
        rb9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        vs4 vs4Var = this.s2;
        vs4Var.setPivotX(vs4Var.getWidth() / 2.0f);
        vs4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        vs4Var.setScaleX(f6);
        vs4Var.setScaleY(f6);
        vs4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-pm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(pm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(pm.M(16.0f) * f5);
        aVar.setAlpha(f);
        rb9Var.getLocationInWindow(iArr);
        float interpolation = t43.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof eia) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < rb9Var.getChildCount(); i2++) {
            View childAt2 = rb9Var.getChildAt(i2);
            if (childAt2 instanceof kia) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((rb9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        E0.invalidate();
    }

    public final void J0(boolean z) {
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
        animatorSetArr[0].addListener(new mha(this, z, (byte) 0));
        animatorSetArr[0].start();
    }

    @Override // sy0
    public final int K() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    public final void K0(View view, qub qubVar) {
        Activity activity;
        ArrayList m;
        xha xhaVar;
        if (qubVar instanceof uha) {
            I0(view);
            return;
        }
        if (((view instanceof eia) && ((eia) view).J) || ((view instanceof f09) && ((f09) view).r0)) {
            O0(qubVar.id, view);
            return;
        }
        rb9 rb9Var = this.y1;
        if (rb9Var.getVisibility() != 8 || (activity = this.a2) == null) {
            return;
        }
        boolean y = nth.y(qubVar.id);
        byte b = this.J1;
        if (y) {
            iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-qubVar.id));
            if (gd2.T(O0) && !O0.megagroup) {
                iqb O02 = gg7.w1(this.a).O0(Long.valueOf(-qubVar.id));
                if ((!gd2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = rf6.M0(2131745119, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    if (b == 3) {
                        if (gd2.P(10, O0)) {
                            bfVar.X = rf6.M0(2131751007, null);
                        } else {
                            bfVar.X = rf6.M0(2131751008, null);
                        }
                    } else if (b != 2) {
                        bfVar.X = rf6.M0(2131752376, null);
                    } else if (this.h2) {
                        bfVar.X = rf6.M0(2131746118, null);
                    } else if (gd2.P(10, O0)) {
                        bfVar.X = rf6.M0(2131751015, null);
                    } else {
                        bfVar.X = rf6.M0(2131751016, null);
                    }
                    qp8.z(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (nth.B(qubVar.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M02 = rf6.M0(2131745119, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M02;
            if (b == 3) {
                bfVar2.X = rf6.M0(2131743501, null);
            } else if (b != 0) {
                bfVar2.X = rf6.M0(2131746707, null);
            } else {
                bfVar2.X = rf6.M0(2131748746, null);
            }
            qp8.z(null, 2131747363, alertDialog$Builder2, null);
            return;
        }
        long j = qubVar.id;
        bm6 bm6Var = this.O1;
        if (bm6Var.h(j) >= 0) {
            bm6Var.l(qubVar.id);
            this.P1.remove(qubVar);
            if (view instanceof f09) {
                ((f09) view).u(false, true);
            } else if (view instanceof eia) {
                ((eia) view).b(false, true);
            }
            S0(1);
        } else {
            s8d b2 = gg7.w1(this.a).b2(Long.valueOf(qubVar.id));
            iqb O03 = gg7.w1(this.a).O0(Long.valueOf(-qubVar.id));
            if ((iif.w(b2) && (((m = gg7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !gg7.w1(this.a).m4.f(-b2.id))) || (nth.y(qubVar.id) && (gd2.c0(O03) || (gd2.p0(O03) && gd2.A(this.a, O03, 24))))) {
                this.w2 = qubVar;
                this.C1.g1(0, this.j2 - rb9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                kha khaVar = new kha(this, qubVar, atomicReference, view);
                atomicReference.set(new pu8((Object) this, (Object) atomicReference, (Object) khaVar, (Object) qubVar, (byte) 25));
                ws7 f = ws7.f(this.a);
                int i = ws7.z5;
                f.a(khaVar, i);
                ArrayList m2 = gg7.w1(this.a).m4.m(-qubVar.id);
                int i2 = this.a;
                if (m2 != null) {
                    khaVar.didReceivedNotification(i, i2, Long.valueOf(-qubVar.id));
                    return;
                } else {
                    gg7.w1(i2).m4.p(-qubVar.id);
                    pm.i3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            bm6Var.k(qubVar.id, qubVar);
            if (view instanceof f09) {
                ((f09) view).u(true, true);
            } else if (view instanceof eia) {
                ((eia) view).b(true, true);
            }
            S0(2);
            long j2 = zhf.h(this.a).n;
            if (this.F2) {
                l72 l72Var = this.E1;
                bm6 bm6Var2 = (bm6) l72Var.f;
                ArrayList arrayList = (ArrayList) l72Var.e;
                qub qubVar2 = (qub) bm6Var2.f(qubVar.id);
                if (qubVar2 == null) {
                    ((bm6) l72Var.f).k(qubVar.id, qubVar);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, qubVar);
                } else if (qubVar2.id != j2) {
                    arrayList.remove(qubVar2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, qubVar2);
                }
                l72Var.f();
                this.u2 = false;
                vs4 vs4Var = this.s2;
                vs4Var.r.setText("");
                y0(false);
                pm.x1(vs4Var.r);
            }
        }
        yha yhaVar = this.G1;
        if (yhaVar == null || (xhaVar = yhaVar.L) == null) {
            return;
        }
        xhaVar.m(0, xhaVar.b());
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
            bm6 bm6Var = this.O1;
            int m = bm6Var.m();
            gha ghaVar = this.l1;
            hha hhaVar = this.m1;
            if (i3 >= m) {
                Editable text = hhaVar.getText();
                dw3 dw3Var = hhaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = cw6.e0(this.a).Z(charSequenceArr, true, true);
                xg2 xg2Var = this.Y1;
                int i4 = (xg2Var == null || !xg2Var.a.q) ? -1 : this.V1;
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i = 0;
                    while (i2 < bm6Var.m()) {
                        long j = bm6Var.j(i2);
                        long Q1 = gg7.w1(this.a).Q1(j);
                        if (Q1 <= 0) {
                            Q1 = nth.j(gg7.w1(this.a).R2(j));
                        }
                        if (ghaVar.getTag() != null && dw3Var.length() > 0 && Q1 > 0) {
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
                    qha qhaVar = this.Q1;
                    ?? r9 = qhaVar != null ? qhaVar.e : 0;
                    if (this.z2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < bm6Var.m()) {
                            long j2 = bm6Var.j(i5);
                            long Q12 = gg7.w1(this.a).Q1(j2);
                            if (Q12 <= 0) {
                                Q12 = nth.j(gg7.w1(this.a).R2(j2));
                            }
                            int i7 = i2;
                            if (this.z2 != null && ghaVar.getTag() != null && dw3Var.length() > 0 && charSequenceArr[i7] != null && Q12 > 0) {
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
                            for (int i9 = 0; i9 < bm6Var.m(); i9++) {
                                long j3 = bm6Var.j(i9);
                                long Q13 = gg7.w1(this.a).Q1(j3);
                                if (Q13 <= 0) {
                                    Q13 = nth.j(gg7.w1(this.a).R2(j3));
                                }
                                if (ghaVar.getTag() != null && dw3Var.length() > 0 && Q13 > 0) {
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
                sk.Z(this.a, arrayList, i, new yjf() { // from class: bha
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [wue] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // yjf
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        z77 z77Var;
                        hha hhaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        z77 z77Var2;
                        fba d;
                        ArrayList arrayList2;
                        fyb fybVar;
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
                        bia biaVar = bia.this;
                        String[] strArr2 = biaVar.I1;
                        gha ghaVar2 = biaVar.l1;
                        hha hhaVar3 = biaVar.m1;
                        HashMap hashMap3 = biaVar.P1;
                        Long l3 = 0L;
                        bm6 bm6Var2 = biaVar.O1;
                        ArrayList arrayList4 = biaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= bm6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    fybVar = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = bm6Var2.j(i15);
                                boolean F2 = gg7.w1(biaVar.a).F2(j7);
                                gha ghaVar3 = ghaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                fyb fybVar2 = (fyb) hashMap3.get(bm6Var2.f(j7));
                                if (fybVar2 == null || !F2) {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = nth.n(fybVar2.from_id);
                                }
                                if (fybVar2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    z77Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    z77Var3 = new z77(biaVar.a, fybVar2.topicStartMessage, false, false);
                                }
                                if (z77Var3 != null) {
                                    z77Var3.p = true;
                                }
                                if (ghaVar3.getTag() == null || hhaVar3.a.length() <= 0) {
                                    z77Var4 = z77Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    z77Var4 = z77Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    fba d2 = fba.d(charSequence == null ? null : charSequence.toString(), j7, z77Var4, z77Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    d2.S = l5 == null ? 0L : l5.longValue();
                                    d2.T = j6;
                                    hba.B(biaVar.a).q0(d2);
                                }
                                boolean z10 = z8;
                                int p0 = hba.B(biaVar.a).p0(biaVar.H1, j7, !biaVar.C2, false, z10, 0, 0, z77Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (bm6Var2.m() == 1) {
                                    sk.q0(p0, r11, biaVar.Z1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        fybVar = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                ghaVar2 = ghaVar3;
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
                                qub qubVar = (qub) bm6Var2.f(longValue2);
                                bm6Var2.l(longValue2);
                                if (qubVar != null) {
                                    hashMap3.remove(qubVar);
                                }
                            }
                            if (!bm6Var2.i()) {
                                biaVar.H0(bm6Var2, arrayList2.size(), bm6Var2.m() == 1 ? (fyb) hashMap3.get(bm6Var2.n(0)) : fybVar, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            qha qhaVar2 = biaVar.Q1;
                            ?? r12 = qhaVar2 != null ? qhaVar2.e : 0;
                            if (biaVar.z2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < bm6Var2.m()) {
                                    long j8 = bm6Var2.j(i17);
                                    boolean F22 = gg7.w1(biaVar.a).F2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    fyb fybVar3 = (fyb) hashMap3.get(bm6Var2.f(j8));
                                    if (fybVar3 == null || !F22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = nth.n(fybVar3.from_id);
                                    }
                                    if (fybVar3 == null || F22) {
                                        i13 = i17;
                                        l = l6;
                                        z77Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        z77Var2 = new z77(biaVar.a, fybVar3.topicStartMessage, false, false);
                                    }
                                    if (biaVar.z2 != null) {
                                        if (ghaVar2.getTag() != null && hhaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            z77 z77Var5 = z77Var2;
                                            z77Var2 = z77Var5;
                                            hba.B(biaVar.a).q0(fba.d(charSequenceArr3[0].toString(), j8, null, z77Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        d = fba.d(null, j8, z77Var2, z77Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        d.I = biaVar.z2;
                                    } else if (ghaVar2.getTag() == null || hhaVar3.a.length() <= 0) {
                                        d = fba.d(strArr[r12], j8, z77Var2, z77Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        d = fba.d(charSequence2 == null ? null : charSequence2.toString(), j8, z77Var2, z77Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    d.S = l == null ? 0L : l.longValue();
                                    d.T = j5;
                                    hba.B(biaVar.a).q0(d);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < bm6Var2.m()) {
                                    long j9 = bm6Var2.j(i18);
                                    boolean F23 = gg7.w1(biaVar.a).F2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    fyb fybVar4 = (fyb) hashMap3.get(bm6Var2.f(j9));
                                    if (fybVar4 == null || !F23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = nth.n(fybVar4.from_id);
                                    }
                                    if (fybVar4 == null || F23) {
                                        z3 = z14;
                                        c = 0;
                                        z77Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        z77Var = new z77(biaVar.a, fybVar4.topicStartMessage, false, false);
                                    }
                                    if (ghaVar2.getTag() == null || hhaVar3.a.length() <= 0) {
                                        hhaVar2 = hhaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        fba d3 = fba.d(charSequence3 == null ? null : charSequence3.toString(), j9, z77Var, z77Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            hhaVar2 = hhaVar3;
                                            longValue = 0;
                                        } else {
                                            hhaVar2 = hhaVar3;
                                            longValue = l7.longValue();
                                        }
                                        d3.S = longValue;
                                        d3.T = j4;
                                        hba.B(biaVar.a).q0(d3);
                                    }
                                    z77 z77Var6 = z77Var;
                                    fba d4 = fba.d(strArr2[r12], j9, z77Var6, z77Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    d4.S = l7 == null ? 0L : l7.longValue();
                                    d4.T = j4;
                                    hba.B(biaVar.a).q0(d4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    hhaVar3 = hhaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                biaVar.H0(bm6Var2, 1, (fyb) hashMap3.get(bm6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            biaVar.H0(bm6Var2, 1, (fyb) hashMap3.get(bm6Var2.n(i11)), !z2);
                        }
                        sha shaVar = biaVar.m2;
                        if (shaVar != null) {
                            shaVar.F();
                        }
                        biaVar.dismiss();
                    }
                });
                return;
            }
            if (sk.h(getContext(), this.a, bm6Var.j(i3), ghaVar.getTag() != null && hhaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void N0(boolean z) {
        gha ghaVar = this.l1;
        if (z == (ghaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ghaVar.setTag(z ? 1 : null);
        hha hhaVar = this.m1;
        if (hhaVar.getEditText().isFocused()) {
            pm.x1(hhaVar.getEditText());
        }
        hhaVar.m(true);
        FrameLayout frameLayout = this.W1;
        gha ghaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            ghaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            ghaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = fqf.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = fqf.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ghaVar, (Property<gha, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(ghaVar2, (Property<gha, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(ghaVar2, (Property<gha, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(ghaVar2, (Property<gha, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.M1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.s1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.b2 && z) {
                f = pm.M(this.X1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new mha(this, z, (byte) 1));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        int i = -this.B2;
        this.B2 = i;
        pm.F3(i, view, null);
        dy0.H.a();
        String r = j >= 0 ? iif.r(gg7.w1(this.a).b2(Long.valueOf(j))) : "";
        boolean R3 = gg7.w1(this.a).R3();
        wue wueVar = this.K0;
        byte b = 1;
        FrameLayout frameLayout = this.u1;
        (R3 ? new j41(frameLayout, wueVar).Q(R.raw.star_premium_2, 36, pm.X2(rf6.a0(null, null, 2131743173, r))) : new j41(frameLayout, wueVar).K(R.raw.star_premium_2, pm.X2(rf6.a0(null, null, 2131743173, r)), rf6.M0(2131743172, null), new yga(this, b))).j();
    }

    public final void P0() {
        kb kbVar;
        gha ghaVar = this.l1;
        if (ghaVar == null) {
            return;
        }
        hha hhaVar = this.m1;
        if (hhaVar == null || !hhaVar.o()) {
            oha ohaVar = this.x2;
            if (ohaVar != null && (kbVar = ohaVar.L) != null && !kbVar.f) {
                Typeface typeface = pm.a;
            }
        } else {
            hhaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + pm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        ghaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        if (this.l2) {
            return;
        }
        boolean z = this.F2;
        dha dhaVar = this.z1;
        dha dhaVar2 = this.A1;
        dha dhaVar3 = z ? dhaVar2 : dhaVar;
        if (dhaVar3.getChildCount() > 0) {
            View childAt = dhaVar3.getChildAt(0);
            for (int i = 0; i < dhaVar3.getChildCount(); i++) {
                if (dhaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = dhaVar3.getChildAt(i);
                }
            }
            bb9 bb9Var = (bb9) dhaVar3.J(childAt);
            int top = childAt.getTop() - pm.M(8.0f);
            int i2 = (top <= 0 || bb9Var == null || bb9Var.b() != 0) ? 0 : top;
            if (top < 0 || bb9Var == null || bb9Var.b() != 0) {
                this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                J0(true);
                top = i2;
            } else {
                this.E2 = childAt.getTop();
                J0(false);
            }
            rb9 rb9Var = this.y1;
            if (rb9Var.getVisibility() == 0) {
                if (rb9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = rb9Var.getChildAt(0);
                for (int i3 = 0; i3 < rb9Var.getChildCount(); i3++) {
                    if (rb9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = rb9Var.getChildAt(i3);
                    }
                }
                bb9 bb9Var2 = (bb9) rb9Var.J(childAt2);
                int top2 = childAt2.getTop() - pm.M(8.0f);
                int i4 = (top2 <= 0 || bb9Var2 == null || bb9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || bb9Var2 == null || bb9Var2.b() != 0) {
                    this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    J0(true);
                    top2 = i4;
                } else {
                    this.E2 = childAt2.getTop();
                    J0(false);
                }
                top = pm.Y1(rb9Var.getAlpha(), top, top2);
            }
            int i5 = this.j2;
            if (i5 != top) {
                this.k2 = i5;
                float f = top;
                int i6 = (int) (this.n2 + f);
                this.j2 = i6;
                dhaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.n2 + f);
                this.j2 = i7;
                dhaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.n2);
                this.j2 = i8;
                rb9Var.setTopGlowOffset(i8);
                this.k1.setTranslationY(this.j2 + this.n2);
                this.K1.setTranslationY(this.j2 + this.n2);
                this.b.invalidate();
            }
        }
    }

    public final void R0() {
        kpa kpaVar = this.t1;
        if (kpaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            kpaVar.l(D0, false);
        }
    }

    public final void S0(int i) {
        bm6 bm6Var = this.O1;
        if (bm6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.l1.getTag();
        hha hhaVar = this.m1;
        if (tag != null && hhaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < bm6Var.m(); i2++) {
            long j2 = ((qub) bm6Var.n(i2)).id;
            long Q1 = gg7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = nth.j(gg7.w1(this.a).R2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, bm6Var.m());
        boolean z = i != 0;
        wj3 wj3Var = this.n1;
        wj3Var.g(max, z);
        wj3Var.i(size, j, i != 0);
        N0(true);
        hhaVar.setPadding(0, 0, Math.max(pm.M(84.0f), wj3Var.l()), 0);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.r;
        if (i == i3) {
            l72 l72Var = this.E1;
            if (l72Var != null) {
                l72Var.E();
            }
            ws7.f(this.a).n(this, i3);
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        hha hhaVar = this.m1;
        if (hhaVar != null) {
            pm.x1(hhaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        ws7.f(this.a).n(this, ws7.r);
    }

    @Override // sy0
    public final void l0() {
        try {
            super.l0();
            g45 g45Var = this.J2;
            if (g45Var != null) {
                g45Var.a(ave.u0(ave.X5, this.K0));
            }
            jy0 jy0Var = this.c;
            if (jy0Var != null) {
                boolean z = pm.B(ave.u0(ave.b5, this.K0)) > 0.721f;
                if (z != this.R2) {
                    this.R2 = z;
                    pm.o3(jy0Var, z);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        if (this.w2 != null) {
            z0();
            return;
        }
        hha hhaVar = this.m1;
        if (hhaVar == null || !hhaVar.e) {
            super.onBackPressed();
        } else {
            hhaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        vs4 vs4Var = this.s2;
        n7 n7Var = vs4Var.r;
        n7 n7Var2 = vs4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        dha dhaVar = this.z1;
        dha dhaVar2 = this.A1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.G2)) {
            this.u2 = true;
            if (this.w2 == null) {
                pm.Y3(dhaVar, false, 0.98f, true, true);
                pm.W3(dhaVar2, true);
            }
        } else {
            if (this.w2 == null) {
                pm.Y3(dhaVar, true, 0.98f, true, true);
                pm.W3(dhaVar2, false);
            }
            z2 = false;
        }
        if (this.F2 != z2 || z) {
            this.F2 = z2;
            yha yhaVar = this.G1;
            yhaVar.f();
            this.E1.f();
            boolean z3 = this.F2;
            int i = this.E2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((l86) dhaVar2.getLayoutManager()).g1(0, -dhaVar2.getPaddingTop());
                } else {
                    ((l86) dhaVar2.getLayoutManager()).g1(0, this.E2 - dhaVar2.getPaddingTop());
                }
                yhaVar.E(n7Var2.getText().toString());
                return;
            }
            va5 va5Var = this.B1;
            if (i == Integer.MAX_VALUE) {
                va5Var.g1(0, 0);
            } else {
                va5Var.g1(0, 0);
            }
        }
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        qub qubVar = this.w2;
        if (qubVar != null) {
            View view = null;
            this.w2 = null;
            byte b = 0;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof eia) && ((eia) childAt).getCurrentDialog() == qubVar.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            ata ataVar = this.v2;
            if (ataVar != null) {
                ataVar.d();
            }
            E0().setVisibility(0);
            vs4 vs4Var = this.s2;
            vs4Var.setVisibility(0);
            n7 n7Var = vs4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                pm.J3(n7Var);
            }
            int[] iArr = new int[2];
            ata ataVar2 = new ata(new dn4(1000.0f));
            bta btaVar = new bta(0.0f);
            wu1 wu1Var = this.Z1;
            btaVar.b((wu1Var == null || !wu1Var.b) ? 800.0f : 10.0f);
            btaVar.a(1.0f);
            ataVar2.m = btaVar;
            this.v2 = ataVar2;
            ataVar2.b(new vga(this, (eia) view, iArr, b));
            this.v2.a(new nx0(this, (byte) 11));
            this.v2.h();
        }
    }

    public void I0(View view) {
    }

    public void H0(bm6 bm6Var, int i, fyb fybVar, boolean z) {
    }

    public bia(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public bia(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, wue wueVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, wueVar);
    }
}
