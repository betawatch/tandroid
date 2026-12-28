// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u6f extends d01 implements uv7 {
    public final byte R1;
    public final ap7 S1;
    public final zo7 T1;
    public final cu8 U1;
    public final yo7 V1;
    public final ji2 W1;
    public final ys0 X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashSet a2;
    public final ArrayList b2;
    public final ArrayList c2;
    public final ArrayList d2;
    public final HashMap e2;
    public final ArrayList f2;
    public final LinkedHashMap g2;
    public String h2;
    public oaa i2;
    public int j2;
    public final ArrayList k2;
    public boolean l2;
    public float m2;
    public oi2 n2;
    public final uaa o2;
    public int p2;
    public ae5 q2;
    public final HashSet r2;
    public w7f s2;

    public u6f(Activity activity, int i, w73 w73Var) {
        super((Context) activity, (e) null, true, false, (wie) w73Var);
        this.Y1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.Z1 = arrayList;
        HashSet hashSet = new HashSet();
        this.a2 = hashSet;
        this.b2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        this.d2 = new ArrayList();
        this.e2 = new HashMap();
        this.f2 = new ArrayList();
        this.g2 = new LinkedHashMap();
        this.j2 = nm.M(120.0f);
        this.k2 = new ArrayList();
        final byte b = 0;
        this.l2 = false;
        this.o2 = new uaa(this, (byte) 16);
        this.p2 = -1;
        this.r2 = new HashSet();
        this.a = i;
        int i2 = aje.b5;
        F(i2);
        this.r = false;
        this.R1 = (byte) 4;
        oaa oaaVar = this.i2;
        byte b2 = 1;
        if (oaaVar != null) {
            oaaVar.y = true;
        }
        yo7 yo7Var = new yo7(getContext(), w73Var, b2);
        this.V1 = yo7Var;
        yo7Var.setOnCloseClickListener(new o6f(this, (byte) 10));
        yo7Var.setText(F0());
        yo7Var.setCloseImageVisible(false);
        yo7Var.f.c(false, 0.0f);
        this.n2 = new oi2(this, (byte) 4);
        zo7 zo7Var = new zo7(this, getContext(), w73Var, (byte) 1);
        this.T1 = zo7Var;
        cke.h(i2, w73Var, zo7Var);
        zo7Var.setOnSearchTextChange(new p6f(this, b2));
        hashSet.isEmpty();
        zo7Var.b.s(ki6.M0(2131745398, null), false);
        cu8 cu8Var = new cu8((byte) 17, getContext(), this);
        this.U1 = cu8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(yo7Var, 0, nqh.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(zo7Var, nqh.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(cu8Var, nqh.f(1.0f, -1, 55, i5, 0, i5, 0));
        ys0 ys0Var = new ys0(getContext(), w73Var, (kf9) null);
        this.X1 = ys0Var;
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        cke.h(i2, w73Var, ys0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = aje.c6;
        wu9 W = aje.W(aje.u0(i6, this.K0), 6, 6);
        yje M = cke.M(i6);
        linearLayout.setBackground(W);
        cke.j(linearLayout, W, null, M, w73Var);
        ji2 ji2Var = new ji2(24, w73Var, activity);
        this.W1 = ji2Var;
        ji2Var.b(aje.xi, aje.d7, aje.e7);
        ji2Var.setDrawUnchecked(true);
        ji2Var.a(false, false);
        ji2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ji2Var, nqh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        cke.X(textView, aje.d5, w73Var);
        du2.q(14.0f, 1, 2131751748, textView, null);
        linearLayout.addView(textView, nqh.t(-2, -2, 16, 9, 0, 0, 0));
        cxh.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: s6f
            public final /* synthetic */ u6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                u6f u6fVar = this.b;
                switch (b3) {
                    case 0:
                        u6fVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = u6fVar.R1;
                        ArrayList arrayList3 = u6fVar.k2;
                        HashSet hashSet2 = u6fVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (qzc qzcVar : u6fVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(qzcVar.id))) {
                                        arrayList4.add(qzcVar);
                                    }
                                }
                                nm.x1(u6fVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        w7f w7fVar = u6fVar.s2;
                                        if (w7fVar != null) {
                                            ji2 ji2Var2 = u6fVar.W1;
                                            w7fVar.a(Boolean.valueOf(ji2Var2 != null && ji2Var2.a.q), hashSet2);
                                            u6fVar.s2 = null;
                                        }
                                        u6fVar.dismiss();
                                        break;
                                    } else {
                                        List d = mp0.d(mp0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((qzc) arrayList4.get(0)).id;
                                            if (n6f.b(j)) {
                                                h50.w(ki6.a0(null, null, 2131743191, fj3.s(j)), new u41(u6fVar.c, u6fVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                w45 w45Var = new w45(u6fVar.getContext(), u6fVar.a, j, d, new p6f(u6fVar, b5));
                                                w45Var.W0(false);
                                                w45Var.show();
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ys0Var.addView(linearLayout, nqh.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        ap7 ap7Var = new ap7(this, getContext(), w73Var, (byte) 1);
        this.S1 = ap7Var;
        ys0Var.setAlpha(0.0f);
        ys0Var.setVisibility(8);
        ap7Var.setOnClickListener(new View.OnClickListener(this) { // from class: s6f
            public final /* synthetic */ u6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                u6f u6fVar = this.b;
                switch (b32) {
                    case 0:
                        u6fVar.W1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = u6fVar.R1;
                        ArrayList arrayList3 = u6fVar.k2;
                        HashSet hashSet2 = u6fVar.a2;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (qzc qzcVar : u6fVar.g2.values()) {
                                    if (hashSet2.contains(Long.valueOf(qzcVar.id))) {
                                        arrayList4.add(qzcVar);
                                    }
                                }
                                nm.x1(u6fVar.T1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        w7f w7fVar = u6fVar.s2;
                                        if (w7fVar != null) {
                                            ji2 ji2Var2 = u6fVar.W1;
                                            w7fVar.a(Boolean.valueOf(ji2Var2 != null && ji2Var2.a.q), hashSet2);
                                            u6fVar.s2 = null;
                                        }
                                        u6fVar.dismiss();
                                        break;
                                    } else {
                                        List d = mp0.d(mp0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((qzc) arrayList4.get(0)).id;
                                            if (n6f.b(j)) {
                                                h50.w(ki6.a0(null, null, 2131743191, fj3.s(j)), new u41(u6fVar.c, u6fVar.K0), R.raw.error, 36);
                                                break;
                                            } else {
                                                w45 w45Var = new w45(u6fVar.getContext(), u6fVar.a, j, d, new p6f(u6fVar, b5));
                                                w45Var.W0(false);
                                                w45Var.show();
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ys0Var.addView(ap7Var, nqh.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.v0;
        viewGroup4.addView(ys0Var, nqh.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.v0;
        viewGroup5.addView(frameLayout, nqh.f(300.0f, -1, 87, i8, 0, i8, nm.M(68.0f)));
        oaa oaaVar2 = this.i2;
        kf9 kf9Var = this.m1;
        oaaVar2.n = arrayList;
        oaaVar2.f = kf9Var;
        int i9 = this.v0;
        kf9Var.setPadding(i9, 0, i9, nm.M(60.0f));
        this.m1.l(new hsa(this, (byte) 17));
        this.m1.setOnItemClickListener(new t6f(this, w73Var, i));
        this.m1.setOnItemLongClickListener(new t6f(this));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.m1.setItemAnimator(qe3Var);
        this.m1.i(new ws(this, (byte) 14));
        zo7Var.setText("");
        zo7Var.d.b(false);
        zo7Var.b(false, hashSet, new o6f(this, (byte) 11), null);
        yo7Var.setText(F0());
        a01 a01Var = this.n1;
        if (a01Var != null) {
            a01Var.setTitle(F0());
        }
        a1(false);
        Y0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(sy6.e0(this.a).m1);
        }
        c1(false, true);
    }

    @Override // dz0
    public final void C() {
        super.C();
        nm.r(this.o2);
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        oaa oaaVar = new oaa(this.K0, getContext(), false);
        this.i2 = oaaVar;
        oaaVar.s = true;
        return oaaVar;
    }

    @Override // d01
    public final CharSequence F0() {
        byte b = this.R1;
        if (b != 0) {
            if (b == 1) {
                return ki6.M0(2131749278, null);
            }
            if (b != 2) {
                return b != 4 ? ki6.M0(2131749271, null) : ki6.M0(2131742870, null);
            }
        }
        return ki6.M0(2131749272, null);
    }

    @Override // d01
    public final void I0(Canvas canvas, int i) {
        float max = Math.max(i, nm.m - nm.M(8.0f)) + nm.M(8.0f);
        yo7 yo7Var = this.V1;
        yo7Var.setTranslationY(max);
        float translationY = yo7Var.getTranslationY() + yo7Var.getMeasuredHeight();
        zo7 zo7Var = this.T1;
        zo7Var.setTranslationY(translationY);
        float translationY2 = zo7Var.getTranslationY() + zo7Var.getMeasuredHeight();
        this.U1.setTranslationY(translationY2);
        this.m1.setTranslationY((r2.getMeasuredHeight() + (zo7Var.getMeasuredHeight() + yo7Var.getMeasuredHeight())) - nm.M(8.0f));
    }

    public final void U0() {
        byte b;
        if (!this.a2.isEmpty() || (b = this.R1) == 1 || b == 2 || b == 4) {
            if (this.l2) {
                return;
            }
            this.l2 = true;
            nm.i3(new o6f(this, (byte) 3), 10L);
            return;
        }
        if (this.l2) {
            this.l2 = false;
            nm.i3(new o6f(this, (byte) 4), 10L);
        }
    }

    public final void V0() {
        if (TextUtils.isEmpty(this.h2)) {
            return;
        }
        this.h2 = null;
        this.T1.setText("");
        nm.r(this.o2);
        b1(true, true);
    }

    @Override // dz0
    public final void W(Configuration configuration) {
        b1(false, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [q6f] */
    /* JADX WARN: Type inference failed for: r3v1, types: [q6f] */
    public final naa W0(naa naaVar) {
        qzc qzcVar = naaVar.c;
        if (this.R1 != 4) {
            naaVar.m = new lde(this, qzcVar, (byte) 13);
            return naaVar;
        }
        if (qzcVar == null) {
            return naaVar;
        }
        final long j = qzcVar.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: q6f
            public final /* synthetic */ u6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                u6f u6fVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = u6fVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        w7f w7fVar = u6fVar.s2;
                        if (w7fVar != null) {
                            w7fVar.a(Boolean.FALSE, hashSet);
                            u6fVar.s2 = null;
                        }
                        u6fVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = u6fVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        w7f w7fVar2 = u6fVar.s2;
                        if (w7fVar2 != null) {
                            w7fVar2.a(Boolean.TRUE, hashSet2);
                            u6fVar.s2 = null;
                        }
                        u6fVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: q6f
            public final /* synthetic */ u6f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                u6f u6fVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = u6fVar.a2;
                        hashSet.add(Long.valueOf(j2));
                        w7f w7fVar = u6fVar.s2;
                        if (w7fVar != null) {
                            w7fVar.a(Boolean.FALSE, hashSet);
                            u6fVar.s2 = null;
                        }
                        u6fVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = u6fVar.a2;
                        hashSet2.add(Long.valueOf(j2));
                        w7f w7fVar2 = u6fVar.s2;
                        if (w7fVar2 != null) {
                            w7fVar2.a(Boolean.TRUE, hashSet2);
                            u6fVar.s2 = null;
                        }
                        u6fVar.dismiss();
                        break;
                }
            }
        };
        naaVar.n = r2;
        naaVar.o = r3;
        return naaVar;
    }

    public final int X0() {
        if (this.R1 == 4) {
            return Math.max(0, (gj7.w1(this.a).r4.M3.f() - this.r2.size()) - 1);
        }
        return 10;
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.b2;
        if (arrayList.isEmpty()) {
            arrayList.addAll(hx2.r(this.a).i0);
            this.e2.putAll(hx2.r(this.a).k0);
            this.f2.addAll(hx2.r(this.a).l0);
            if (z) {
                b1(true, true);
            }
        }
    }

    public final void Z0() {
        String H = this.R1 == 4 ? ki6.H(',', "UserSelectorLimit", X0()) : ki6.M0(2131753227, null);
        wie wieVar = this.K0;
        uy0 uy0Var = this.c;
        new u41(uy0Var, wieVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            uy0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void a1(boolean z) {
        ap7 ap7Var = this.S1;
        ap7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.R1;
        HashSet hashSet = this.a2;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131752566, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749350, "GiftPremiumProceedBtn"));
        } else if (ki6.a0) {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.n2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749363, "GiftPremiumChooseRecipientsBtn"));
        }
        ap7Var.c(hashSet.size(), true);
        ap7Var.i(spannableStringBuilder, z, false);
        ap7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(boolean z, boolean z2) {
        int M;
        qzc f;
        float f2;
        float f3;
        long j;
        naa naaVar;
        int size;
        int i;
        int i2;
        int i3;
        oaa oaaVar;
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.h2);
        HashSet hashSet = this.r2;
        HashSet hashSet2 = this.a2;
        if (isEmpty) {
            rzc c2 = gj7.w1(this.a).c2(b6f.h(this.a).e());
            if (c2 == null) {
                gj7.w1(this.a).k3(b6f.h(this.a).f(), 0, true, null);
            }
            byte b = this.R1;
            if ((b == 0 || b == 2) && c2 != null && c2.birthday == null) {
                M = nm.M(50.0f);
                String M0 = ki6.M0(2131749235, null);
                naa naaVar2 = new naa(9, false);
                naaVar2.h = (byte) 1;
                naaVar2.i = R.drawable.menu_birthday;
                naaVar2.f = M0;
                arrayList2.add(naaVar2);
            } else {
                M = 0;
            }
            if (this.q2 != null && b == 4) {
                String M02 = ki6.M0(2131742865, null);
                naa naaVar3 = new naa(9, false);
                naaVar3.h = (byte) 3;
                naaVar3.i = R.drawable.msg2_link2;
                naaVar3.f = M02;
                arrayList2.add(naaVar3);
            }
            if ((b == 0 || b == 2) && (f = b6f.h(this.a).f()) != null) {
                arrayList2.add(naa.b(ki6.M0(2131749977, null)));
                naa c = naa.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = ki6.M0(2131749978, null);
                arrayList2.add(c);
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.c2;
            if (arrayList4.isEmpty()) {
                f2 = 56.0f;
                f3 = 32.0f;
                j = 0;
            } else {
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList4.size();
                f2 = 56.0f;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    gj7 w1 = gj7.w1(this.a);
                    cic cicVar = ((tsc) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    qzc b2 = w1.b2(Long.valueOf(cicVar.user_id));
                    if (b2 != null) {
                        long j2 = b2.id;
                        if (j2 != 0 && !b2.self && !b2.bot && !n6f.C(j2) && !n6f.z(b2) && !hashSet.contains(Long.valueOf(b2.id))) {
                            if (hashSet2.contains(Long.valueOf(b2.id))) {
                                arrayList3.add(Long.valueOf(b2.id));
                            }
                            M += nm.M(56.0f);
                            naa c3 = naa.c(b2, hashSet2.contains(Long.valueOf(b2.id)));
                            W0(c3);
                            arrayList5.add(c3);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += nm.M(32.0f);
                    naaVar = naa.b(ki6.M0(2131749361, null));
                    arrayList2.add(naaVar);
                    arrayList2.addAll(arrayList5);
                    ArrayList arrayList7 = this.f2;
                    size = arrayList7.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList7.get(i);
                        i++;
                        String str = (String) obj2;
                        ArrayList arrayList8 = new ArrayList();
                        for (rxb rxbVar : (List) this.e2.get(str)) {
                            long e = b6f.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = rxbVar.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                qzc b22 = gj7.w1(this.a).b2(Long.valueOf(rxbVar.user_id));
                                if (b22 == null || b22.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!n6f.C(b22.id)) {
                                        int M2 = nm.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(b22.id))) {
                                            arrayList3.add(Long.valueOf(b22.id));
                                        }
                                        naa c4 = naa.c(b22, hashSet2.contains(Long.valueOf(b22.id)));
                                        W0(c4);
                                        arrayList8.add(c4);
                                        arrayList7 = arrayList9;
                                        M = M2;
                                        size = i5;
                                    }
                                }
                            }
                            arrayList7 = arrayList9;
                            M = i3;
                            size = i5;
                        }
                        int i6 = M;
                        ArrayList arrayList10 = arrayList7;
                        int i7 = size;
                        if (arrayList8.isEmpty()) {
                            M = i6;
                        } else {
                            M = nm.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            naa naaVar4 = new naa(7, false);
                            naaVar4.f = upperCase;
                            arrayList2.add(naaVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (naaVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = ki6.M0(2131751380, null);
                        lde ldeVar = new lde(this, arrayList3, (byte) 12);
                        naaVar.g = M03;
                        naaVar.l = ldeVar;
                    }
                    i2 = M;
                }
            }
            naaVar = null;
            ArrayList arrayList72 = this.f2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (naaVar != null) {
                String M032 = ki6.M0(2131751380, null);
                lde ldeVar2 = new lde(this, arrayList3, (byte) 12);
                naaVar.g = M032;
                naaVar.l = ldeVar2;
            }
            i2 = M;
        } else {
            ArrayList arrayList11 = this.d2;
            int size3 = arrayList11.size();
            i2 = 0;
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList11.get(i8);
                i8++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof qzc) {
                    qzc qzcVar = (qzc) tLObject;
                    if (!qzcVar.bot && !n6f.C(qzcVar.id)) {
                        long j4 = qzcVar.id;
                        i2 += nm.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(qzcVar.id))) {
                            naa c5 = naa.c(qzcVar, hashSet2.contains(Long.valueOf(j4)));
                            W0(c5);
                            arrayList2.add(c5);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new naa(5, false));
            i2 += nm.M(150.0f);
        }
        int max = Math.max(0, ((int) (nm.q.y * 0.6f)) - i2);
        naa naaVar5 = new naa(-1, false);
        naaVar5.k = max;
        arrayList2.add(naaVar5);
        if (!z2 || (oaaVar = this.i2) == null) {
            return;
        }
        if (z) {
            oaaVar.E(arrayList, arrayList2);
        } else {
            oaaVar.f();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v2 int, still in use, count: 2, list:
          (r5v2 int) from 0x003d: MOVE (r3v7 int) = (r5v2 int) (LINE:62)
          (r5v2 int) from 0x002a: MOVE (r2v4 int) = (r5v2 int) (LINE:43)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    public final void c1(boolean r10, boolean r11) {
        /*
            r9 = this;
            r9.b1(r10, r11)
            r11 = -1
            r0 = 0
            r2 = r11
            r1 = r0
            r3 = r1
        L8:
            kf9 r4 = r9.m1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof hba
            if (r5 == 0) goto L3e
            int r5 = androidx.recyclerview.widget.RecyclerView.U(r4)
            int r6 = r5 + (-1)
            if (r6 < 0) goto L3e
            java.util.ArrayList r7 = r9.Z1
            int r8 = r7.size()
            if (r6 >= r8) goto L3e
            if (r2 != r11) goto L2b
            r2 = r5
        L2b:
            java.lang.Object r3 = r7.get(r6)
            naa r3 = (naa) r3
            hba r4 = (hba) r4
            boolean r3 = r3.j
            r4.c(r3, r10)
            r3 = 1065353216(0x3f800000, float:1.0)
            r4.i(r10, r3)
            r3 = r5
        L3e:
            int r1 = r1 + 1
            goto L8
        L41:
            if (r10 == 0) goto L52
            oaa r11 = r9.i2
            r11.m(r0, r2)
            oaa r11 = r9.i2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.a1(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u6f.c1(boolean, boolean):void");
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V2) {
            dismiss();
            return;
        }
        if (i == yv7.N) {
            nm.h3(new o6f(this, (byte) 0));
        } else if (i == yv7.U0) {
            nm.h3(new o6f(this, (byte) 7));
        } else if (i == yv7.G0) {
            nm.h3(new o6f(this, (byte) 9));
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        nm.x1(this.T1.getEditText());
        super.dismiss();
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        kf9 kf9Var = this.m1;
        if (kf9Var != null) {
            for (int i = 0; i < kf9Var.getChildCount(); i++) {
                try {
                    kf9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.a).b(this, yv7.V2);
        yv7.f(this.a).b(this, yv7.G0);
        yv7.f(this.a).b(this, yv7.N);
        yv7.f(this.a).b(this, yv7.U0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.a).n(this, yv7.V2);
        yv7.f(this.a).n(this, yv7.G0);
        yv7.f(this.a).n(this, yv7.N);
        yv7.f(this.a).n(this, yv7.U0);
    }
}
