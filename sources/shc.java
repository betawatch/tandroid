// default package

import android.app.Activity;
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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class shc extends lz0 implements zr7 {
    public final byte O1;
    public final om7 P1;
    public final nm7 Q1;
    public final xv8 R1;
    public final mm7 S1;
    public final di2 T1;
    public final as0 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final LinkedHashMap d2;
    public String e2;
    public x7a f2;
    public int g2;
    public final ArrayList h2;
    public boolean i2;
    public float j2;
    public ji2 k2;
    public final opa l2;
    public int m2;
    public q95 n2;
    public final HashSet o2;
    public iic p2;

    public shc(Activity activity, int i, v73 v73Var) {
        super(activity, null, true, false, v73Var);
        this.V1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W1 = arrayList;
        HashSet hashSet = new HashSet();
        this.X1 = hashSet;
        this.Y1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        this.a2 = new ArrayList();
        this.b2 = new HashMap();
        this.c2 = new ArrayList();
        this.d2 = new LinkedHashMap();
        this.g2 = ol.M(120.0f);
        this.h2 = new ArrayList();
        final byte b = 0;
        this.i2 = false;
        this.l2 = new opa(this, (byte) 12);
        this.m2 = -1;
        this.o2 = new HashSet();
        this.a = i;
        int i2 = wtb.h5;
        I(i2);
        this.r = false;
        this.O1 = (byte) 4;
        x7a x7aVar = this.f2;
        byte b2 = 1;
        if (x7aVar != null) {
            x7aVar.y = true;
        }
        mm7 mm7Var = new mm7(getContext(), v73Var, b2);
        this.S1 = mm7Var;
        mm7Var.setOnCloseClickListener(new mhc(this, (byte) 10));
        mm7Var.setText(E0());
        mm7Var.setCloseImageVisible(false);
        mm7Var.f.c(false, 0.0f);
        this.k2 = new ji2(this, (byte) 4);
        nm7 nm7Var = new nm7(this, getContext(), v73Var, (byte) 1);
        this.Q1 = nm7Var;
        uub.h(i2, v73Var, nm7Var);
        nm7Var.setOnSearchTextChange(new nhc(this, b2));
        hashSet.isEmpty();
        nm7Var.b.s(of6.M0(2131745551, null), false);
        xv8 xv8Var = new xv8((byte) 15, getContext(), this);
        this.R1 = xv8Var;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(mm7Var, 0, sye.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(nm7Var, sye.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(xv8Var, sye.f(1.0f, -1, 55, i5, 0, i5, 0));
        as0 as0Var = new as0(getContext(), v73Var, (lc9) null);
        this.U1 = as0Var;
        as0Var.setClickable(true);
        as0Var.setOrientation(1);
        as0Var.setPadding(ol.M(10.0f), ol.M(10.0f), ol.M(10.0f), ol.M(10.0f));
        uub.h(i2, v73Var, as0Var);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(ol.M(12.0f), ol.M(4.0f), ol.M(12.0f), ol.M(4.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i6 = wtb.i6;
        eg0 Y = wtb.Y(wtb.v0(i6, this.H0), 6, 6);
        qub M = uub.M(i6);
        linearLayout.setBackground(Y);
        uub.j(linearLayout, Y, null, M, v73Var);
        di2 di2Var = new di2(24, v73Var, activity);
        this.T1 = di2Var;
        di2Var.b(wtb.Fi, wtb.j7, wtb.k7);
        di2Var.setDrawUnchecked(true);
        di2Var.a(false, false);
        di2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(di2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        uub.X(textView, wtb.j5, v73Var);
        wt2.r(14.0f, 1, 2131751782, textView, null);
        linearLayout.addView(textView, sye.t(-2, -2, 16, 9, 0, 0, 0));
        d5f.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: qhc
            public final /* synthetic */ shc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                shc shcVar = this.b;
                switch (b3) {
                    case 0:
                        shcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = shcVar.O1;
                        ArrayList arrayList3 = shcVar.h2;
                        HashSet hashSet2 = shcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : shcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                ol.u1(shcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        iic iicVar = shcVar.p2;
                                        if (iicVar != null) {
                                            di2 di2Var2 = shcVar.T1;
                                            iicVar.a(Boolean.valueOf(di2Var2 != null && di2Var2.a.q), hashSet2);
                                            shcVar.p2 = null;
                                        }
                                        shcVar.dismiss();
                                        break;
                                    } else {
                                        List d = lo0.d(lo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (lhc.b(j)) {
                                                z00.v(of6.a0(null, null, 2131743383, uh3.s(j)), new b41(shcVar.c, shcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                g15 g15Var = new g15(shcVar.getContext(), shcVar.a, j, d, new nhc(shcVar, b5));
                                                g15Var.V0(false);
                                                g15Var.show();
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
        as0Var.addView(linearLayout, sye.t(-2, -2, 17, 0, 0, 0, 8));
        final byte b3 = 1;
        om7 om7Var = new om7(this, getContext(), v73Var, (byte) 1);
        this.P1 = om7Var;
        as0Var.setAlpha(0.0f);
        as0Var.setVisibility(8);
        om7Var.setOnClickListener(new View.OnClickListener(this) { // from class: qhc
            public final /* synthetic */ shc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                shc shcVar = this.b;
                switch (b32) {
                    case 0:
                        shcVar.T1.a(!r14.a.q, true);
                        break;
                    default:
                        byte b4 = shcVar.O1;
                        ArrayList arrayList3 = shcVar.h2;
                        HashSet hashSet2 = shcVar.X1;
                        if (hashSet2.size() != 0) {
                            if (!arrayList3.isEmpty() || b4 == 0 || b4 == 2 || b4 == 4) {
                                ArrayList arrayList4 = new ArrayList();
                                for (TLRPC.User user : shcVar.d2.values()) {
                                    if (hashSet2.contains(Long.valueOf(user.id))) {
                                        arrayList4.add(user);
                                    }
                                }
                                ol.u1(shcVar.Q1.getEditText());
                                if (b4 != 1) {
                                    byte b5 = 0;
                                    if (b4 == 4) {
                                        iic iicVar = shcVar.p2;
                                        if (iicVar != null) {
                                            di2 di2Var2 = shcVar.T1;
                                            iicVar.a(Boolean.valueOf(di2Var2 != null && di2Var2.a.q), hashSet2);
                                            shcVar.p2 = null;
                                        }
                                        shcVar.dismiss();
                                        break;
                                    } else {
                                        List d = lo0.d(lo0.c(arrayList4.size(), arrayList3));
                                        if (arrayList4.size() == 1) {
                                            long j = ((TLRPC.User) arrayList4.get(0)).id;
                                            if (lhc.b(j)) {
                                                z00.v(of6.a0(null, null, 2131743383, uh3.s(j)), new b41(shcVar.c, shcVar.H0), R.raw.error, 36);
                                                break;
                                            } else {
                                                g15 g15Var = new g15(shcVar.getContext(), shcVar.a, j, d, new nhc(shcVar, b5));
                                                g15Var.V0(false);
                                                g15Var.show();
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
        as0Var.addView(om7Var, sye.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i7 = this.s0;
        viewGroup4.addView(as0Var, sye.f(-2.0f, -1, 87, i7, 0, i7, 0));
        FrameLayout frameLayout = new FrameLayout(getContext());
        ViewGroup viewGroup5 = this.b;
        int i8 = this.s0;
        viewGroup5.addView(frameLayout, sye.f(300.0f, -1, 87, i8, 0, i8, ol.M(68.0f)));
        x7a x7aVar2 = this.f2;
        lc9 lc9Var = this.j1;
        x7aVar2.n = arrayList;
        x7aVar2.f = lc9Var;
        int i9 = this.s0;
        lc9Var.setPadding(i9, 0, i9, ol.M(60.0f));
        this.j1.j(new p6b(this, (byte) 7));
        this.j1.setOnItemClickListener(new rhc(this, v73Var, i));
        this.j1.setOnItemLongClickListener(new rhc(this));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.j1.setItemAnimator(yd3Var);
        this.j1.i(new wr(this, (byte) 10));
        nm7Var.setText("");
        nm7Var.d.b(false);
        nm7Var.b(false, hashSet, new mhc(this, (byte) 11), null);
        mm7Var.setText(E0());
        hz0 hz0Var = this.k1;
        if (hz0Var != null) {
            hz0Var.setTitle(E0());
        }
        Z0(false);
        X0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.addAll(gw6.d0(this.a).j1);
        }
        b1(false, true);
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        x7a x7aVar = new x7a(this.H0, getContext(), false);
        this.f2 = x7aVar;
        x7aVar.s = true;
        return x7aVar;
    }

    @Override // ky0
    public final void E() {
        super.E();
        ol.r(this.l2);
    }

    @Override // lz0
    public final CharSequence E0() {
        byte b = this.O1;
        if (b != 0) {
            if (b == 1) {
                return of6.M0(2131749370, null);
            }
            if (b != 2) {
                return b != 4 ? of6.M0(2131749363, null) : of6.M0(2131743063, null);
            }
        }
        return of6.M0(2131749364, null);
    }

    @Override // lz0
    public final void H0(Canvas canvas, int i) {
        float max = Math.max(i, ol.m - ol.M(8.0f)) + ol.M(8.0f);
        mm7 mm7Var = this.S1;
        mm7Var.setTranslationY(max);
        float translationY = mm7Var.getTranslationY() + mm7Var.getMeasuredHeight();
        nm7 nm7Var = this.Q1;
        nm7Var.setTranslationY(translationY);
        float translationY2 = nm7Var.getTranslationY() + nm7Var.getMeasuredHeight();
        this.R1.setTranslationY(translationY2);
        this.j1.setTranslationY((r2.getMeasuredHeight() + (nm7Var.getMeasuredHeight() + mm7Var.getMeasuredHeight())) - ol.M(8.0f));
    }

    public final void T0() {
        byte b;
        if (!this.X1.isEmpty() || (b = this.O1) == 1 || b == 2 || b == 4) {
            if (this.i2) {
                return;
            }
            this.i2 = true;
            ol.e3(new mhc(this, (byte) 3), 10L);
            return;
        }
        if (this.i2) {
            this.i2 = false;
            ol.e3(new mhc(this, (byte) 4), 10L);
        }
    }

    public final void U0() {
        if (TextUtils.isEmpty(this.e2)) {
            return;
        }
        this.e2 = null;
        this.Q1.setText("");
        ol.r(this.l2);
        a1(true, true);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ohc] */
    /* JADX WARN: Type inference failed for: r3v1, types: [ohc] */
    public final w7a V0(w7a w7aVar) {
        TLRPC.User user = w7aVar.c;
        if (this.O1 != 4) {
            w7aVar.m = new znb(this, user, (byte) 12);
            return w7aVar;
        }
        if (user == null) {
            return w7aVar;
        }
        final long j = user.id;
        final byte b = 0;
        ?? r2 = new View.OnClickListener(this) { // from class: ohc
            public final /* synthetic */ shc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                long j2 = j;
                shc shcVar = this.b;
                switch (b2) {
                    case 0:
                        HashSet hashSet = shcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        iic iicVar = shcVar.p2;
                        if (iicVar != null) {
                            iicVar.a(Boolean.FALSE, hashSet);
                            shcVar.p2 = null;
                        }
                        shcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = shcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        iic iicVar2 = shcVar.p2;
                        if (iicVar2 != null) {
                            iicVar2.a(Boolean.TRUE, hashSet2);
                            shcVar.p2 = null;
                        }
                        shcVar.dismiss();
                        break;
                }
            }
        };
        final byte b2 = 1;
        ?? r3 = new View.OnClickListener(this) { // from class: ohc
            public final /* synthetic */ shc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                long j2 = j;
                shc shcVar = this.b;
                switch (b22) {
                    case 0:
                        HashSet hashSet = shcVar.X1;
                        hashSet.add(Long.valueOf(j2));
                        iic iicVar = shcVar.p2;
                        if (iicVar != null) {
                            iicVar.a(Boolean.FALSE, hashSet);
                            shcVar.p2 = null;
                        }
                        shcVar.dismiss();
                        break;
                    default:
                        HashSet hashSet2 = shcVar.X1;
                        hashSet2.add(Long.valueOf(j2));
                        iic iicVar2 = shcVar.p2;
                        if (iicVar2 != null) {
                            iicVar2.a(Boolean.TRUE, hashSet2);
                            shcVar.p2 = null;
                        }
                        shcVar.dismiss();
                        break;
                }
            }
        };
        w7aVar.n = r2;
        w7aVar.o = r3;
        return w7aVar;
    }

    @Override // ky0
    public final void W(Configuration configuration) {
        a1(false, true);
    }

    public final int W0() {
        if (this.O1 == 4) {
            return Math.max(0, (yg7.s1(this.a).l4.G3.f() - this.o2.size()) - 1);
        }
        return 10;
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.Y1;
        if (arrayList.isEmpty()) {
            arrayList.addAll(ix2.r(this.a).f0);
            this.b2.putAll(ix2.r(this.a).h0);
            this.c2.addAll(ix2.r(this.a).i0);
            if (z) {
                a1(true, true);
            }
        }
    }

    public final void Y0() {
        String H = this.O1 == 4 ? of6.H(',', "UserSelectorLimit", W0()) : of6.M0(2131753257, null);
        rtb rtbVar = this.H0;
        by0 by0Var = this.c;
        new b41(by0Var, rtbVar).Q(R.raw.chats_infotip, 36, H).k(true);
        try {
            by0Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public final void Z0(boolean z) {
        om7 om7Var = this.P1;
        om7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        byte b = this.O1;
        HashSet hashSet = this.X1;
        if (b == 4) {
            spannableStringBuilder.append((CharSequence) of6.M0(2131752596, null));
        } else if (hashSet.size() != 0) {
            spannableStringBuilder.append((CharSequence) of6.M0(2131749442, "GiftPremiumProceedBtn"));
        } else if (of6.a0) {
            spannableStringBuilder.append((CharSequence) of6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.k2, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) of6.M0(2131749455, "GiftPremiumChooseRecipientsBtn"));
        }
        om7Var.c(hashSet.size(), true);
        om7Var.i(spannableStringBuilder, z, false);
        om7Var.setEnabled(hashSet.size() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(boolean z, boolean z2) {
        int M;
        TLRPC.User f;
        float f2;
        float f3;
        long j;
        w7a w7aVar;
        int size;
        int i;
        int i2;
        int i3;
        x7a x7aVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        HashSet hashSet = this.o2;
        HashSet hashSet2 = this.X1;
        if (isEmpty) {
            TLRPC.UserFull Y1 = yg7.s1(this.a).Y1(xgc.h(this.a).e());
            if (Y1 == null) {
                yg7.s1(this.a).e3(xgc.h(this.a).f(), 0, true, null);
            }
            byte b = this.O1;
            if ((b == 0 || b == 2) && Y1 != null && Y1.birthday == null) {
                M = ol.M(50.0f);
                String M0 = of6.M0(2131749339, null);
                w7a w7aVar2 = new w7a(9, false);
                w7aVar2.h = (byte) 1;
                w7aVar2.i = R.drawable.menu_birthday;
                w7aVar2.f = M0;
                arrayList2.add(w7aVar2);
            } else {
                M = 0;
            }
            if (this.n2 != null && b == 4) {
                String M02 = of6.M0(2131743058, null);
                w7a w7aVar3 = new w7a(9, false);
                w7aVar3.h = (byte) 3;
                w7aVar3.i = R.drawable.msg2_link2;
                w7aVar3.f = M02;
                arrayList2.add(w7aVar3);
            }
            if ((b == 0 || b == 2) && (f = xgc.h(this.a).f()) != null) {
                arrayList2.add(w7a.b(of6.M0(2131750050, null)));
                w7a c = w7a.c(f, hashSet2.contains(Long.valueOf(f.id)));
                c.g = of6.M0(2131750051, null);
                arrayList2.add(c);
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = this.Z1;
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
                    yg7 s1 = yg7.s1(this.a);
                    TLRPC.Peer peer = ((TLRPC.TL_topPeer) obj).peer;
                    ArrayList arrayList6 = arrayList4;
                    TLRPC.User X1 = s1.X1(Long.valueOf(peer.user_id));
                    if (X1 != null) {
                        long j2 = X1.id;
                        if (j2 != 0 && !X1.self && !X1.bot && !lhc.C(j2) && !lhc.z(X1) && !hashSet.contains(Long.valueOf(X1.id))) {
                            if (hashSet2.contains(Long.valueOf(X1.id))) {
                                arrayList3.add(Long.valueOf(X1.id));
                            }
                            M += ol.M(56.0f);
                            w7a c2 = w7a.c(X1, hashSet2.contains(Long.valueOf(X1.id)));
                            V0(c2);
                            arrayList5.add(c2);
                        }
                    }
                    arrayList4 = arrayList6;
                }
                f3 = 32.0f;
                j = 0;
                if (!arrayList5.isEmpty()) {
                    M += ol.M(32.0f);
                    w7aVar = w7a.b(of6.M0(2131749453, null));
                    arrayList2.add(w7aVar);
                    arrayList2.addAll(arrayList5);
                    ArrayList arrayList7 = this.c2;
                    size = arrayList7.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList7.get(i);
                        i++;
                        String str = (String) obj2;
                        ArrayList arrayList8 = new ArrayList();
                        for (TLRPC.TL_contact tL_contact : (List) this.b2.get(str)) {
                            long e = xgc.h(this.a).e();
                            ArrayList arrayList9 = arrayList7;
                            int i5 = size;
                            long j3 = tL_contact.user_id;
                            if (j3 == e || j3 == j || hashSet.contains(Long.valueOf(j3))) {
                                i3 = M;
                            } else {
                                i3 = M;
                                HashSet hashSet3 = hashSet;
                                TLRPC.User X12 = yg7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                                if (X12 == null || X12.bot) {
                                    hashSet = hashSet3;
                                } else {
                                    hashSet = hashSet3;
                                    if (!lhc.C(X12.id)) {
                                        int M2 = ol.M(f2) + i3;
                                        if (hashSet2.contains(Long.valueOf(X12.id))) {
                                            arrayList3.add(Long.valueOf(X12.id));
                                        }
                                        w7a c3 = w7a.c(X12, hashSet2.contains(Long.valueOf(X12.id)));
                                        V0(c3);
                                        arrayList8.add(c3);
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
                            M = ol.M(f3) + i6;
                            String upperCase = str.toUpperCase();
                            w7a w7aVar4 = new w7a(7, false);
                            w7aVar4.f = upperCase;
                            arrayList2.add(w7aVar4);
                            arrayList2.addAll(arrayList8);
                        }
                        arrayList7 = arrayList10;
                        size = i7;
                    }
                    if (w7aVar != null && arrayList3.size() > 0 && !hashSet2.isEmpty()) {
                        String M03 = of6.M0(2131751414, null);
                        znb znbVar = new znb(this, arrayList3, (byte) 11);
                        w7aVar.g = M03;
                        w7aVar.l = znbVar;
                    }
                    i2 = M;
                }
            }
            w7aVar = null;
            ArrayList arrayList72 = this.c2;
            size = arrayList72.size();
            i = 0;
            while (i < size) {
            }
            if (w7aVar != null) {
                String M032 = of6.M0(2131751414, null);
                znb znbVar2 = new znb(this, arrayList3, (byte) 11);
                w7aVar.g = M032;
                w7aVar.l = znbVar2;
            }
            i2 = M;
        } else {
            ArrayList arrayList11 = this.a2;
            int size3 = arrayList11.size();
            i2 = 0;
            int i8 = 0;
            while (i8 < size3) {
                Object obj3 = arrayList11.get(i8);
                i8++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    if (!user.bot && !lhc.C(user.id)) {
                        long j4 = user.id;
                        i2 += ol.M(56.0f);
                        if (!hashSet.contains(Long.valueOf(user.id))) {
                            w7a c4 = w7a.c(user, hashSet2.contains(Long.valueOf(j4)));
                            V0(c4);
                            arrayList2.add(c4);
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new w7a(5, false));
            i2 += ol.M(150.0f);
        }
        int max = Math.max(0, ((int) (ol.q.y * 0.6f)) - i2);
        w7a w7aVar5 = new w7a(-1, false);
        w7aVar5.k = max;
        arrayList2.add(w7aVar5);
        if (!z2 || (x7aVar = this.f2) == null) {
            return;
        }
        if (z) {
            x7aVar.E(arrayList, arrayList2);
        } else {
            x7aVar.f();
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
    public final void b1(boolean r10, boolean r11) {
        /*
            r9 = this;
            r9.a1(r10, r11)
            r11 = -1
            r0 = 0
            r2 = r11
            r1 = r0
            r3 = r1
        L8:
            lc9 r4 = r9.j1
            int r5 = r4.getChildCount()
            if (r1 >= r5) goto L41
            android.view.View r4 = r4.getChildAt(r1)
            boolean r5 = r4 instanceof o8a
            if (r5 == 0) goto L3e
            int r5 = androidx.recyclerview.widget.RecyclerView.S(r4)
            int r6 = r5 + (-1)
            if (r6 < 0) goto L3e
            java.util.ArrayList r7 = r9.W1
            int r8 = r7.size()
            if (r6 >= r8) goto L3e
            if (r2 != r11) goto L2b
            r2 = r5
        L2b:
            java.lang.Object r3 = r7.get(r6)
            w7a r3 = (w7a) r3
            o8a r4 = (o8a) r4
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
            x7a r11 = r9.f2
            r11.m(r0, r2)
            x7a r11 = r9.f2
            int r0 = r11.b()
            int r0 = r0 - r3
            r11.m(r3, r0)
        L52:
            r9.Z0(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: shc.b1(boolean, boolean):void");
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.T2) {
            dismiss();
            return;
        }
        if (i == ds7.N) {
            ol.d3(new mhc(this, (byte) 0));
        } else if (i == ds7.S0) {
            ol.d3(new mhc(this, (byte) 7));
        } else if (i == ds7.E0) {
            ol.d3(new mhc(this, (byte) 9));
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        ol.u1(this.Q1.getEditText());
        super.dismiss();
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        lc9 lc9Var = this.j1;
        if (lc9Var != null) {
            for (int i = 0; i < lc9Var.getChildCount(); i++) {
                try {
                    lc9Var.getChildAt(i).invalidate();
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.a).b(this, ds7.T2);
        ds7.f(this.a).b(this, ds7.E0);
        ds7.f(this.a).b(this, ds7.N);
        ds7.f(this.a).b(this, ds7.S0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.a).n(this, ds7.T2);
        ds7.f(this.a).n(this, ds7.E0);
        ds7.f(this.a).n(this, ds7.N);
        ds7.f(this.a).n(this, ds7.S0);
    }
}
