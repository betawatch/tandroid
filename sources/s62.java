// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s62 extends t02 implements xue, fla, fq7 {
    public static final q33 H1 = oa2.V;
    public boolean A0;
    public bf A1;
    public int B0;
    public int B1;
    public int C0;
    public final i88 C1;
    public int D0;
    public Drawable D1;
    public int E0;
    public Drawable E1;
    public int F0;
    public int F1;
    public int G0;
    public int G1;
    public int H0;
    public int I0;
    public int J0;
    public int K0;
    public int L0;
    public final boolean M;
    public int M0;
    public final st N;
    public int N0;
    public final tve O;
    public int O0;
    public final j62 P;
    public int P0;
    public final h22 Q;
    public int Q0;
    public final l62 R;
    public int R0;
    public final zh5 S;
    public int S0;
    public d24 T;
    public int T0;
    public boolean U;
    public int U0;
    public boolean V;
    public int V0;
    public boolean W;
    public int W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final boolean a0;
    public int a1;
    public final int b0;
    public final kkf b1;
    public final CharSequence[] c0;
    public final kkf c1;
    public final boolean[] d0;
    public final kkf[] d1;
    public int e0;
    public final ArrayList e1;
    public Editable f0;
    public int f1;
    public Editable g0;
    public int g1;
    public Editable h0;
    public final int h1;
    public final yq i0;
    public final int[] i1;
    public boolean j0;
    public final o1 j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public int l1;
    public int m0;
    public boolean m1;
    public int n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public boolean p1;
    public boolean q0;
    public int q1;
    public boolean r0;
    public int r1;
    public boolean s0;
    public int s1;
    public final boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public boolean v0;
    public jk8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public r62 y0;
    public final Paint y1;
    public int z0;
    public f51 z1;

    public s62(f12 f12Var, Context context, boolean z, ave aveVar, Boolean bool) {
        super(f12Var, aveVar, context);
        byte b = 1;
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        kkf kkfVar = new kkf(this);
        this.b1 = kkfVar;
        kkf kkfVar2 = new kkf(this);
        this.c1 = kkfVar2;
        this.d1 = new kkf[]{kkfVar, kkfVar2};
        ArrayList arrayList = new ArrayList();
        this.e1 = arrayList;
        this.i1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.j1 = new o1(this, (byte) 20);
        this.k1 = false;
        this.l1 = -1;
        this.w1 = false;
        this.x1 = false;
        Paint paint = new Paint(1);
        this.y1 = paint;
        this.C1 = new i88((byte) 6);
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = yhf.h(l5.a(this.d.Q2).a).p();
        this.a0 = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.r0 = booleanValue;
            this.t0 = booleanValue;
            boolean z2 = !booleanValue;
            this.l0 = z2;
            this.j0 = z2;
        }
        C0();
        paint.setColor(eve.u0(eve.Ql, this.c));
        this.d.B2.r.add(this);
        st stVar = new st(b, context, this);
        this.N = stVar;
        byte b2 = 3;
        tve tveVar = new tve(context, null, b2);
        this.O = tveVar;
        setBlur3Capture(tveVar);
        this.r = true;
        this.n = true;
        j62 j62Var = new j62(this);
        this.P = j62Var;
        tveVar.setItemAnimator(j62Var);
        arrayList.clear();
        j62Var.m = false;
        j62Var.C = false;
        j62Var.o(q33.h);
        j62Var.n(350L);
        tveVar.setClipToPadding(false);
        tveVar.setVerticalScrollBarEnabled(false);
        tveVar.setSections(true);
        h22 h22Var = new h22(this, pm.M(65.0f) + this.d.W.c, tveVar, b2);
        this.Q = h22Var;
        tveVar.setLayoutManager(h22Var);
        h22Var.O = true;
        new zv5(new n30(this, b2)).h(tveVar);
        addView(tveVar, f2i.e(-1, -1, 51));
        tveVar.setPreserveFocusAfterLayout(true);
        tveVar.setAdapter(stVar);
        tveVar.setOnItemClickListener(new d62(this, aveVar, f12Var, context));
        tveVar.setOnScrollListener(new x(this, (byte) 23));
        zh5 zh5Var = new zh5(context, 4);
        this.S = zh5Var;
        zh5Var.setAlpha(0.0f);
        zh5Var.setVisibility(4);
        addView(zh5Var, f2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = rd7.w1(this.d.Q2).r4.b0.f();
        this.i0 = new yq(this.d.Q2, (byte) 23);
        jq7.f(this.d.Q2).b(this, jq7.y0);
        if (p) {
            jq7.e().b(this, jq7.r4);
            l62 l62Var = new l62(context, this.d.Q2, null, aveVar);
            this.R = l62Var;
            l62Var.H = true;
            l62Var.I = true;
            l62Var.setHorizontalPadding(pm.M(24.0f));
            addView(l62Var, f2i.e(-2, jq7.p2, 51));
        }
        i0();
    }

    private int getAnswersMaxCount() {
        return this.M ? getMessagesController().r4.P3.f() : getMessagesController().r4.Y.f();
    }

    private int getCurrentAccount() {
        f12 f12Var = this.d;
        return f12Var != null ? f12Var.Q2 : yhf.w0;
    }

    private rd7 getMessagesController() {
        return rd7.w1(getCurrentAccount());
    }

    public static CharSequence n0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence q1 = pm.q1(charSequence);
        while (TextUtils.indexOf(q1, "\n\n\n") >= 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(q1, "\n\n\n") == 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return q1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f51 v0(e eVar, int i, xjf xjfVar, ko1 ko1Var) {
        if (eVar == null) {
            return null;
        }
        f51 f51Var = new f51(eVar.getContext(), eVar, eVar.getResourceProvider(), ko1Var);
        f51Var.g3 = new yy6(eVar, xjfVar, f51Var, false, (byte) 26);
        f51Var.h3 = new yg2(xjfVar, f51Var, false, (byte) 16);
        f51Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        f51Var.X0(1, true);
        f51Var.Z(i);
        f51Var.y4 = new b62(xjfVar, 0 == true ? 1 : 0);
        f51Var.b1 = new i62(xjfVar, f51Var, eVar);
        f51Var.c1 = new j11((Object) xjfVar, (Object) f51Var, (byte) 29);
        f51Var.v0();
        f51Var.u(true, false);
        f51Var.show();
        return f51Var;
    }

    public final void A0(int i, yjf yjfVar, int i2, int i3) {
        uv5 I = uv5.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(R.drawable.msg_replace, md6.M0(2131745800, null), new a62(this, i, (byte) 1), false);
        I.b(R.drawable.msg_delete, md6.M0(2131751521, null), new a62(this, i, (byte) 2), true);
        fu9 fu9Var = new fu9(getContext(), this.c);
        I.p = new pm1(fu9Var, (byte) 1);
        I.j0 = pm.M(185.0f);
        I.b0();
        fu9Var.e(I);
        Drawable drawable = (Drawable) yjfVar.a(fu9Var.s);
        zm0 c = fu9Var.n.c(null, null, false);
        c.q(n3h.k(fu9Var.b));
        c.r(pm.M(8.0f));
        c.V.e = true;
        c.s(pm.M(16.0f));
        fu9Var.J = c;
        fu9Var.I = drawable;
        Point point = pm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - pm.M(8.0f), i5 - pm.M(8.0f), pm.M(8.0f) + i6, pm.M(8.0f) + i7);
        fu9Var.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) fu9Var.y.getLayoutParams()).gravity = 1;
        fu9Var.P = true;
        fu9Var.show();
    }

    @Override // t02
    public final void B() {
        this.d.D(true);
    }

    public final void B0() {
        ave aveVar = this.c;
        try {
            int u0 = eve.u0(eve.H6, aveVar);
            int u02 = eve.u0(eve.e7, aveVar);
            if (u0 == this.F1 && u02 == this.G1) {
                return;
            }
            this.F1 = u0;
            this.G1 = u02;
            Drawable drawable = this.D1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            Drawable drawable2 = this.E1;
            if (drawable2 != null) {
                drawable2.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
            }
            tve tveVar = this.O;
            if (tveVar != null) {
                for (int i = 0; i < tveVar.getChildCount(); i++) {
                    View childAt = tveVar.getChildAt(i);
                    if (childAt instanceof wre) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void C0() {
        int i;
        this.D0 = -1;
        this.E0 = -1;
        this.F0 = -1;
        this.U0 = -1;
        this.Q0 = -1;
        this.W0 = -1;
        this.X0 = -1;
        this.Y0 = -1;
        this.Z0 = -1;
        this.R0 = -1;
        this.T0 = -1;
        this.S0 = -1;
        this.V0 = -1;
        kkf kkfVar = this.b1;
        kkfVar.b = -1;
        kkf kkfVar2 = this.c1;
        kkfVar2.b = -1;
        this.a1 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.J0 = -1;
        this.I0 = -1;
        this.M0 = -1;
        this.C0 = -1;
        this.A0 = true;
        int i2 = 3;
        this.f1 = 3;
        this.B0 = 2;
        boolean z = this.M;
        if (!z) {
            this.f1 = 4;
            this.C0 = 3;
            i2 = 4;
        }
        int i3 = i2 + 1;
        this.G0 = i2;
        int i4 = i2 + 2;
        this.f1 = i4;
        this.H0 = i3;
        int i5 = this.e0;
        if (i5 != 0) {
            this.I0 = i4;
            i4 += i5;
            this.f1 = i4;
        }
        if (i5 != this.c0.length) {
            int i6 = i4 + 1;
            this.f1 = i6;
            this.J0 = i4;
            i4 = i6;
        }
        this.K0 = i4;
        int i7 = i4 + 2;
        this.f1 = i7;
        this.L0 = i4 + 1;
        if (z) {
            i = i4 + 3;
            this.f1 = i;
            this.O0 = i7;
            if (this.v0) {
                int i8 = i4 + 4;
                this.f1 = i8;
                this.N0 = i;
                i = i8;
            }
        } else {
            jlb jlbVar = ((ku1) this.d.n1).e;
            boolean z2 = lc2.T(jlbVar) && !jlbVar.megagroup;
            if (z2) {
                this.p0 = true;
            } else {
                int i9 = this.f1;
                this.f1 = i9 + 1;
                this.Q0 = i9;
            }
            int i10 = this.f1;
            int i11 = i10 + 1;
            this.f1 = i11;
            this.U0 = i10;
            if (z2) {
                this.l0 = false;
            } else {
                int i12 = i10 + 2;
                this.f1 = i12;
                this.R0 = i11;
                i11 = i12;
            }
            this.S0 = i11;
            this.T0 = i11 + 1;
            int i13 = i11 + 3;
            this.f1 = i13;
            this.V0 = i11 + 2;
            if (z2) {
                kkfVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                kkfVar2.b = i11 + 4;
                if (kkfVar2.a) {
                    int i14 = i11 + 6;
                    this.f1 = i14;
                    this.a1 = i13;
                    i13 = i14;
                }
            }
            int i15 = i13 + 1;
            this.f1 = i15;
            this.W0 = i13;
            if (this.m0 != 0 || this.n0 != 0) {
                this.X0 = i15;
                int i16 = i13 + 3;
                this.Y0 = i13 + 2;
                int i17 = i13 + 4;
                this.f1 = i17;
                this.Z0 = i16;
                i15 = i17;
            }
            i = i15 + 1;
            this.f1 = i;
            this.M0 = i15;
            if (this.r0) {
                this.D0 = i;
                int i18 = i15 + 3;
                this.E0 = i15 + 2;
                int i19 = i15 + 4;
                this.f1 = i19;
                this.F0 = i18;
                i = i19;
            }
        }
        this.f1 = i + 1;
        this.P0 = i;
    }

    @Override // t02
    public final void D(float f) {
        this.d.D(true);
    }

    @Override // t02
    public final void H(boolean z) {
        l62 l62Var;
        if (z || (l62Var = this.R) == null || this.p1) {
            return;
        }
        l62Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // t02
    public final void I(int i) {
        int i2;
        if (i != 40) {
            return;
        }
        boolean z = this.M;
        int i3 = 0;
        int i4 = 1;
        f12 f12Var = this.d;
        CharSequence[] charSequenceArr = this.c0;
        if (z) {
            CharSequence[] charSequenceArr2 = {n0(this.f0)};
            int i5 = f12Var.Q2;
            ArrayList<wcc> Z = ut6.e0(i5).Z(charSequenceArr2, true, true);
            CharSequence charSequence = charSequenceArr2[0];
            if (Z != null) {
                int size = Z.size();
                for (int i6 = 0; i6 < size; i6++) {
                    wcc wccVar = Z.get(i6);
                    if (wccVar.offset + wccVar.length > charSequence.length()) {
                        wccVar.length = charSequence.length() - wccVar.offset;
                    }
                }
            }
            efc efcVar = new efc();
            u1d u1dVar = new u1d();
            efcVar.todo = u1dVar;
            boolean z2 = this.v0;
            u1dVar.others_can_append = z2 && this.u0;
            u1dVar.others_can_complete = z2;
            u1dVar.title = new h1d();
            efcVar.todo.title.text = charSequence.toString();
            efcVar.todo.title.entities = Z;
            for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                if (!TextUtils.isEmpty(n0(charSequenceArr[i7]))) {
                    CharSequence[] charSequenceArr3 = {n0(charSequenceArr[i7])};
                    ArrayList<wcc> Z2 = ut6.e0(i5).Z(charSequenceArr3, true, true);
                    CharSequence charSequence2 = charSequenceArr3[0];
                    if (Z2 != null) {
                        int size2 = Z2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            wcc wccVar2 = Z2.get(i8);
                            if (wccVar2.offset + wccVar2.length > charSequence2.length()) {
                                wccVar2.length = charSequence2.length() - wccVar2.offset;
                            }
                        }
                    }
                    t1d t1dVar = new t1d();
                    h1d h1dVar = new h1d();
                    t1dVar.title = h1dVar;
                    h1dVar.text = charSequence2.toString();
                    t1dVar.title.entities = Z2;
                    t1dVar.id = efcVar.todo.list.size() + 1;
                    efcVar.todo.list.add(t1dVar);
                }
            }
            sk.X(i5, f12Var.k0(), f12Var.e0() + 1, new ec7(this, (ku1) f12Var.n1, efcVar, (byte) 15));
            return;
        }
        boolean z3 = this.r0;
        tve tveVar = this.O;
        boolean[] zArr = this.d0;
        if (z3 && !this.m1) {
            int i9 = 0;
            while (i3 < zArr.length) {
                if (!TextUtils.isEmpty(n0(charSequenceArr[i3])) && zArr[i3]) {
                    i9++;
                }
                i3++;
            }
            if (i9 <= 0) {
                for (int i10 = this.I0; i10 < this.I0 + this.e0; i10++) {
                    z89 N = tveVar.N(i10);
                    if (N != null) {
                        View view = N.a;
                        if (view instanceof jk8) {
                            jk8 jk8Var = (jk8) view;
                            if (jk8Var.getTop() > pm.M(40.0f)) {
                                l62 l62Var = this.R;
                                if (l62Var != null) {
                                    l62Var.f();
                                }
                                String M0 = md6.M0(2131746686, null);
                                zh5 zh5Var = this.S;
                                zh5Var.setText(M0);
                                zh5Var.c(jk8Var.getCheckBox());
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                return;
            }
            return;
        }
        int i11 = 0;
        while (true) {
            int length = charSequenceArr.length;
            i88 i88Var = this.C1;
            if (i11 >= length) {
                CharSequence[] charSequenceArr4 = {n0(this.f0)};
                int i12 = f12Var.Q2;
                ArrayList<wcc> Z3 = ut6.e0(i12).Z(charSequenceArr4, true, true);
                CharSequence charSequence3 = charSequenceArr4[0];
                if (Z3 != null) {
                    int size3 = Z3.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        wcc wccVar3 = Z3.get(i13);
                        if (wccVar3.offset + wccVar3.length > charSequence3.length()) {
                            wccVar3.length = charSequence3.length() - wccVar3.offset;
                        }
                    }
                }
                bfc bfcVar = new bfc();
                poc pocVar = new poc();
                bfcVar.poll = pocVar;
                pocVar.multiple_choice = this.q0;
                pocVar.quiz = this.r0;
                pocVar.public_voters = !this.p0;
                pocVar.open_answers = this.l0;
                pocVar.revoting_disabled = !this.j0;
                pocVar.shuffle_answers = this.k0;
                pocVar.subscribers_only = this.b1.a;
                if (this.c1.a) {
                    ArrayList arrayList = this.e1;
                    if (!arrayList.isEmpty()) {
                        aoc aocVar = bfcVar.poll;
                        aocVar.flags |= TLObject.FLAG_12;
                        aocVar.countries_iso2.addAll(arrayList);
                    }
                }
                aoc aocVar2 = bfcVar.poll;
                aocVar2.creator = true;
                int i14 = this.m0;
                if (i14 != 0) {
                    aocVar2.hide_results_until_close = this.o0;
                    aocVar2.close_period = i14;
                    aocVar2.flags |= 16;
                } else {
                    int i15 = this.n0;
                    if (i15 != 0) {
                        aocVar2.hide_results_until_close = this.o0;
                        aocVar2.close_date = i15;
                        aocVar2.flags |= 32;
                    }
                }
                aocVar2.question = new h1d();
                bfcVar.poll.question.text = charSequence3.toString();
                bfcVar.poll.question.entities = Z3;
                ArrayList arrayList2 = new ArrayList(this.b0);
                int i16 = 0;
                while (i16 < charSequenceArr.length) {
                    if (TextUtils.isEmpty(n0(charSequenceArr[i16]))) {
                        i88Var.g0(bfcVar.poll.answers.size());
                        i2 = i3;
                    } else {
                        CharSequence[] charSequenceArr5 = new CharSequence[i4];
                        charSequenceArr5[i3] = n0(charSequenceArr[i16]);
                        ArrayList<wcc> Z4 = ut6.e0(i12).Z(charSequenceArr5, i4, i4);
                        CharSequence charSequence4 = charSequenceArr5[i3];
                        if (Z4 != null) {
                            int size4 = Z4.size();
                            int i17 = i3;
                            while (i17 < size4) {
                                wcc wccVar4 = Z4.get(i17);
                                int i18 = i3;
                                if (wccVar4.offset + wccVar4.length > charSequence4.length()) {
                                    wccVar4.length = charSequence4.length() - wccVar4.offset;
                                }
                                i17++;
                                i3 = i18;
                            }
                        }
                        i2 = i3;
                        goc gocVar = new goc();
                        h1d h1dVar2 = new h1d();
                        gocVar.text = h1dVar2;
                        h1dVar2.text = charSequence4.toString();
                        gocVar.text.entities = Z4;
                        byte[] bArr = new byte[1];
                        gocVar.option = bArr;
                        bArr[i2] = (byte) (bfcVar.poll.answers.size() + 48);
                        if ((this.q0 || this.r0) && zArr[i16]) {
                            arrayList2.add(Integer.valueOf(bfcVar.poll.answers.size()));
                        }
                        bfcVar.poll.answers.add(gocVar);
                    }
                    i16++;
                    i3 = i2;
                    i4 = 1;
                }
                int i19 = i3;
                bfcVar.results = new joc();
                CharSequence n0 = n0(this.h0);
                if (n0 != null) {
                    bfcVar.results.solution = n0.toString();
                    CharSequence[] charSequenceArr6 = new CharSequence[1];
                    charSequenceArr6[i19] = n0;
                    ArrayList<wcc> Z5 = ut6.e0(i12).Z(charSequenceArr6, true, true);
                    if (Z5 != null && !Z5.isEmpty()) {
                        bfcVar.results.solution_entities = Z5;
                    }
                    if (!TextUtils.isEmpty(bfcVar.results.solution)) {
                        bfcVar.results.flags |= 16;
                    }
                }
                sk.X(i12, f12Var.k0(), f12Var.e0() + 1, new mv0((Object) this, f12Var.n1, (Object) bfcVar, (Object) arrayList2, (byte) 6));
                return;
            }
            if (TextUtils.isEmpty(n0(charSequenceArr[i11])) && i88Var.X(i11) != null) {
                this.k1 = true;
                this.l1 = i11;
                tveVar.E0(this.I0 + i11);
                return;
            }
            i11++;
        }
    }

    @Override // t02
    public final void L() {
        st stVar = this.N;
        if (stVar != null) {
            stVar.f();
        }
        if (this.a0) {
            o0(false);
            l62 l62Var = this.R;
            if (l62Var != null) {
                l62Var.f();
            }
            jk8 jk8Var = this.v1;
            if (jk8Var != null) {
                jk8Var.setEmojiButtonVisibility(false);
                this.v1.getTextView().clearFocus();
                pm.x1(this.v1.getEditField());
            }
        }
    }

    @Override // t02
    public final void M(int i, int i2) {
        int M;
        boolean z = this.w1;
        f12 f12Var = this.d;
        if (z) {
            M = pm.M(52.0f);
            f12Var.M = false;
        } else {
            M = (f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            f12Var.M = (!this.w0 || f12Var.J || this.p1) ? false : true;
        }
        int i3 = M + f12Var.W.c;
        this.x0 = true;
        int i4 = this.g1;
        tve tveVar = this.O;
        if (i4 != i3 || tveVar.getPaddingBottom() != this.f) {
            this.g1 = i3;
            tveVar.y1(0, 0, 0, this.f);
            tveVar.setItemAnimator(null);
            this.N.g(0);
        }
        this.x0 = false;
    }

    @Override // fla
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        g0();
        if (this.a0) {
            int M = pm.M(50.0f);
            f12 f12Var = this.d;
            if (i > M && this.t1 && !pm.E && !f12Var.m()) {
                if (z) {
                    this.s1 = i;
                    rd7.f1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    rd7.f1().edit().putInt("kbd_height", this.r1).commit();
                }
            }
            if (this.p1) {
                int i2 = z ? this.s1 : this.r1;
                if (this.w1) {
                    i2 += pm.M(120.0f);
                }
                int i3 = i2 + f12Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = f12Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    g0();
                    f12Var.B2.requestLayout();
                    boolean z4 = this.x1;
                    if (z4 != this.w1) {
                        d0(z4 ? -pm.M(120.0f) : pm.M(120.0f));
                    }
                    this.x1 = this.w1;
                }
            }
            if (this.n1 == i && this.o1 == z) {
                return;
            }
            this.n1 = i;
            this.o1 = z;
            boolean z5 = this.t1;
            jk8 jk8Var = this.v1;
            if (jk8Var != null) {
                z2 = jk8Var.getEditField().isFocused() && (f12Var.J || this.U) && i > 0;
                this.t1 = z2;
            } else {
                this.t1 = false;
                z2 = false;
            }
            if (z2 && this.p1) {
                y0(0);
            }
            if (this.q1 != 0 && !(z3 = this.t1) && z3 != z5 && !this.p1) {
                this.q1 = 0;
                g0();
                f12Var.B2.requestLayout();
            }
            if (this.t1 && this.V) {
                this.V = false;
                pm.r(this.j1);
            }
        }
    }

    @Override // t02
    public final void T(t02 t02Var) {
        f12 f12Var = this.d;
        try {
            f12Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(md6.M0(2131743403, null));
        } else if (this.t0) {
            setHeaderTitle(md6.M0(2131747865, null));
        } else {
            setHeaderTitle(md6.M0(2131747866, null));
        }
        f12Var.D(true);
        this.Q.g1(0, 0);
    }

    @Override // t02
    public final void V() {
        this.O.E0(1);
    }

    @Override // t02
    public final boolean Z() {
        return false;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.Rl));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.Ei));
        hashSet.add(Integer.valueOf(eve.B6));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.U6));
        hashSet.add(Integer.valueOf(eve.V6));
    }

    public final void c0() {
        l62 l62Var = this.R;
        if (l62Var != null) {
            l62Var.setDelegate(null);
            l62Var.f();
        }
        this.O.setItemAnimator(this.P);
        int i = this.e0;
        this.d0[i] = false;
        int i2 = i + 1;
        this.e0 = i2;
        int length = this.c0.length;
        st stVar = this.N;
        if (i2 == length) {
            stVar.s(this.J0);
        }
        stVar.i(this.J0);
        C0();
        this.z0 = (this.I0 + this.e0) - 1;
        stVar.g(this.K0);
        stVar.g(this.P0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new zm1(this, f, (byte) 3));
        ofFloat.addListener(new e62(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xcd xcdVar;
        if (i != jq7.y0) {
            if (i == jq7.r4) {
                d24 d24Var = this.T;
                if (d24Var != null) {
                    d24Var.T.n1();
                }
                jk8 jk8Var = this.v1;
                if (jk8Var != null) {
                    int currentTextColor = jk8Var.getEditField().getCurrentTextColor();
                    this.v1.getEditField().setTextColor(-1);
                    this.v1.getEditField().setTextColor(currentTextColor);
                    return;
                }
                return;
            }
            return;
        }
        xj6 xj6Var = (xj6) objArr[0];
        for (Map.Entry entry : ((HashMap) this.i0.c).entrySet()) {
            if (entry.getValue() != null && (xcdVar = (xcd) xj6Var.f(((xcd) entry.getValue()).id)) != null) {
                entry.setValue(xcdVar);
            }
        }
        i88 i88Var = this.C1;
        int size = ((SparseArray) i88Var.b).size();
        for (int i3 = 0; i3 < size; i3++) {
            pj8 pj8Var = (pj8) ((SparseArray) i88Var.b).get(i3);
            if (pj8Var instanceof tj8) {
                k0((tj8) pj8Var, true);
            }
        }
    }

    public final void e0() {
        boolean z = (this.r0 || this.p0) ? false : true;
        if (!z) {
            this.l0 = false;
        }
        int i = this.R0;
        if (i < 0) {
            return;
        }
        z89 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        hk8 hk8Var = (hk8) N.a;
        if (!z) {
            hk8Var.setChecked(false);
        }
        hk8Var.getCheckBox().a.a(!z, true);
    }

    public final void g0() {
        if (this.U && this.d.J) {
            this.U = false;
        }
    }

    @Override // t02
    public int getButtonsHideOffset() {
        return pm.M(70.0f);
    }

    @Override // t02
    public int getCurrentItemTop() {
        View childAt;
        tve tveVar = this.O;
        if (tveVar.getChildCount() <= 1 || (childAt = tveVar.getChildAt(1)) == null) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View I = tveVar.I(childAt);
        k79 k79Var = (k79) (I == null ? null : tveVar.W(I));
        int y = (((int) childAt.getY()) - this.d.W.c) - pm.M(20.0f);
        int i = (y <= 0 || k79Var == null || k79Var.b() != 1) ? 0 : y;
        if (y < 0 || k79Var == null || k79Var.b() != 1) {
            y = i;
        }
        return pm.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.q1;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(17.0f) + getListTopPadding();
    }

    @Override // t02
    public a12 getHeaderSpec() {
        a12 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override // t02
    public int getListTopPadding() {
        return this.g1;
    }

    @Override // t02
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override // t02
    public View getOwnEmojiPanelView() {
        return this.T;
    }

    @Override // t02
    public int getOwnEmojiSearchPadding() {
        if (this.T == null || !this.w1) {
            return 0;
        }
        return pm.M(120.0f);
    }

    @Override // t02
    public int getSheetTopMoveDelta() {
        return -pm.M(3.0f);
    }

    @Override // t02
    public ArrayList<hwe> getThemeDescriptions() {
        ArrayList<hwe> arrayList = new ArrayList<>();
        int i = eve.u5;
        tve tveVar = this.O;
        arrayList.add(new hwe(tveVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(tveVar, 16, new Class[]{m62.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.U6));
        int i2 = eve.j7;
        arrayList.add(new hwe(tveVar, 262144, new Class[]{bh5.class}, new String[]{"textView2"}, (Drawable[]) null, (gwe) null, i2));
        int i3 = eve.g6;
        arrayList.add(new hwe(tveVar, TLObject.FLAG_23, new Class[]{jk8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(tveVar, TLObject.FLAG_23, new Class[]{jk8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(tveVar, 262144, new Class[]{jk8.class}, new String[]{"textView2"}, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(tveVar, 0, new Class[]{jk8.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i3));
        int i4 = eve.e7;
        arrayList.add(new hwe(tveVar, 0, new Class[]{jk8.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i4));
        arrayList.add(new hwe(tveVar, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        int i5 = eve.H6;
        arrayList.add(new hwe(tveVar, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i5));
        arrayList.add(new hwe(tveVar, 32, new Class[]{wre.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, i5));
        arrayList.add(new hwe(tveVar, 0, new Class[]{wre.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, i4));
        return arrayList;
    }

    public final boolean h0() {
        final byte b = 0;
        final byte b2 = 1;
        boolean z = TextUtils.isEmpty(n0(this.f0)) && TextUtils.isEmpty(n0(this.g0)) && TextUtils.isEmpty(n0(this.h0)) && ((SparseArray) this.C1.b).size() == 0;
        if (z) {
            for (int i = 0; i < this.e0 && (z = TextUtils.isEmpty(n0(this.c0[i]))); i++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.n1.getParentActivity());
            boolean z2 = this.M;
            String M0 = md6.M0(z2 ? 2131752510 : 2131752516, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(z2 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(md6.M0(2131747112, null), new te(this) { // from class: y52
                public final /* synthetic */ s62 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i2) {
                    byte b3 = b;
                    s62 s62Var = this.b;
                    switch (b3) {
                        case 0:
                            s62Var.d.dismiss();
                            break;
                        default:
                            s62Var.d.D0();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(md6.M0(2131752532, null), new te(this) { // from class: y52
                public final /* synthetic */ s62 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i2) {
                    byte b3 = b2;
                    s62 s62Var = this.b;
                    switch (b3) {
                        case 0:
                            s62Var.d.dismiss();
                            break;
                        default:
                            s62Var.d.D0();
                            break;
                    }
                }
            });
            bfVar.setOnCancelListener(new ht0(this, (byte) 5));
            bfVar.R = new n1(this, (byte) 16);
            this.A1 = alertDialog$Builder.o();
        }
        return z;
    }

    public final void i0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2 = this.r0;
        CharSequence[] charSequenceArr = this.c0;
        boolean z3 = false;
        if (z2) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.d0;
                if (i4 >= zArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(n0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (this.M) {
            i2 = getMessagesController().r4.Z2.f();
            i3 = getMessagesController().r4.a3.f();
        } else {
            i2 = jq7.d4;
            i3 = 100;
        }
        boolean z4 = (TextUtils.isEmpty(n0(this.g0)) || this.g0.length() <= this.h1) && (TextUtils.isEmpty(n0(this.h0)) || this.h0.length() <= 200) && !TextUtils.isEmpty(n0(this.f0)) && this.f0.length() <= i2;
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            if (i5 >= charSequenceArr.length) {
                break;
            }
            if (!TextUtils.isEmpty(n0(charSequenceArr[i5]))) {
                if (charSequenceArr[i5].length() > i3) {
                    i6 = 0;
                    z5 = true;
                    break;
                } else {
                    i6++;
                    z5 = true;
                }
            }
            i5++;
        }
        if (i6 < 1 || (this.r0 && i < 1)) {
            z4 = false;
        }
        if (TextUtils.isEmpty(this.h0) && TextUtils.isEmpty(this.f0) && TextUtils.isEmpty(this.g0) && !z5 && ((SparseArray) this.C1.b).size() <= 0) {
            this.w0 = true;
            z = true;
        } else {
            this.w0 = false;
            z = false;
        }
        f12 f12Var = this.d;
        if (z && !f12Var.J && !this.p1) {
            z3 = true;
        }
        f12Var.M = z3;
        this.m1 = z4;
        f12Var.D(true);
    }

    public final void j0(wre wreVar, boolean z) {
        if (this.n0 != 0) {
            wreVar.q(md6.M0(2131746661, null), md6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            wreVar.q(md6.M0(2131746663, null), md6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            wreVar.q(md6.M0(2131746661, null), null, z, false);
        }
    }

    public final void k0(tj8 tj8Var, boolean z) {
        TLRPC.Photo photo;
        String str = tj8Var.b;
        yq yqVar = this.i0;
        boolean containsKey = ((HashMap) yqVar.d).containsKey(str);
        xcd xcdVar = (xcd) ((HashMap) yqVar.c).get(tj8Var.b);
        wn0 wn0Var = tj8Var.s;
        ImageReceiver imageReceiver = tj8Var.a;
        tj8Var.r.a(containsKey || (xcdVar instanceof mdd), z);
        tj8Var.n = xcdVar;
        if (xcdVar == null || (photo = xcdVar.photo) == null) {
            wn0Var.a(false, z);
            imageReceiver.f();
        } else {
            qnc y = sc4.y(photo.sizes, 40, false, null, false);
            imageReceiver.X(vo5.f(sc4.y(xcdVar.photo.sizes, pm.M(36.0f), false, y, true), xcdVar.photo), "48_48", vo5.f(y, xcdVar.photo), "48_48_b", null, 0L, null, xcdVar, 1);
            wn0Var.a(true, z);
        }
    }

    public final void l0() {
        if (this.w1) {
            this.T.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
            layoutParams.height -= pm.M(120.0f);
            this.T.setLayoutParams(layoutParams);
            this.q1 = layoutParams.height;
            this.x1 = this.w1;
            this.w1 = false;
            d0(-pm.M(120.0f));
        }
    }

    @Override // t02
    public final boolean m() {
        if (!this.p1) {
            return false;
        }
        o0(true);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0(View view, jk8 jk8Var, boolean z) {
        int b;
        l62 l62Var;
        e eVar;
        if (view.getTag() == null) {
            view.setTag(1);
            tve tveVar = this.O;
            z89 J = tveVar.J(jk8Var);
            if (J == null || (b = J.b()) == -1) {
                return;
            }
            int i = b - this.I0;
            i88 i88Var = this.C1;
            boolean z2 = i88Var.X(i) != null;
            f12 f12Var = this.d;
            if (z && z2 && (eVar = f12Var.n1) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, eVar.getParentActivity());
                String M0 = md6.M0(!this.r0 ? 2131751327 : 2131751325, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(!this.r0 ? 2131751326 : 2131751324, null);
                alertDialog$Builder.j(md6.M0(2131751521, null), new eg((Object) this, (Object) view, (Object) jk8Var, (byte) 25));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                bfVar.setOnCancelListener(new ht0(view, (byte) 4));
                bfVar.show();
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, null);
                    return;
                }
                return;
            }
            i88Var.g0(i);
            tveVar.setItemAnimator(this.P);
            st stVar = this.N;
            stVar.s(b);
            int i2 = i + 1;
            CharSequence[] charSequenceArr = this.c0;
            System.arraycopy(charSequenceArr, i2, charSequenceArr, i, (charSequenceArr.length - 1) - i);
            boolean[] zArr = this.d0;
            System.arraycopy(zArr, i2, zArr, i, (zArr.length - 1) - i);
            charSequenceArr[charSequenceArr.length - 1] = null;
            zArr[zArr.length - 1] = false;
            int i3 = this.e0 - 1;
            this.e0 = i3;
            if (i3 == charSequenceArr.length - 1) {
                stVar.i((this.I0 + charSequenceArr.length) - 1);
            }
            z89 N = tveVar.N(b - 1);
            EditTextBoldCursor textView2 = jk8Var.getTextView();
            if (N != null) {
                View view2 = N.a;
                if (view2 instanceof jk8) {
                    ((jk8) view2).getTextView().requestFocus();
                    textView2.clearFocus();
                    i0();
                    C0();
                    l62Var = this.R;
                    if (l62Var != null) {
                        l62Var.f();
                        l62Var.setDelegate(null);
                    }
                    stVar.g(this.K0);
                    stVar.g(this.P0);
                }
            }
            if (textView2.isFocused()) {
                f12Var.j(textView2);
                o0(true);
            } else if (this.w1) {
                o0(true);
            }
            textView2.clearFocus();
            i0();
            C0();
            l62Var = this.R;
            if (l62Var != null) {
            }
            stVar.g(this.K0);
            stVar.g(this.P0);
        }
    }

    @Override // t02
    public final void n() {
        if (this.V || this.p1 || this.u1 || this.w1) {
            return;
        }
        p0();
    }

    public final void o0(boolean z) {
        if (this.a0) {
            byte b = 0;
            if (this.p1) {
                d24 d24Var = this.T;
                d24Var.T.I0();
                d24Var.M.scrollTo(0, 0);
                d24Var.C(1);
                d24Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.y();
                }
                this.w1 = false;
                y0(0);
            }
            if (z) {
                d24 d24Var2 = this.T;
                if (d24Var2 == null || d24Var2.getVisibility() != 0) {
                    p0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                ofFloat.addUpdateListener(new c62(this, b));
                this.u1 = true;
                ofFloat.addListener(new e62(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(H1);
                ofFloat.start();
            }
        }
    }

    @Override // t02
    public final boolean p() {
        return this.m1;
    }

    public final void p0() {
        d24 d24Var;
        wy1 emojiButton;
        if (!this.p1 && (d24Var = this.T) != null && d24Var.getVisibility() != 8) {
            jk8 jk8Var = this.v1;
            if (jk8Var != null && (emojiButton = jk8Var.getEmojiButton()) != null) {
                emojiButton.j(uy1.e, false);
            }
            this.T.setVisibility(8);
        }
        int i = this.q1;
        this.q1 = 0;
        if (i != 0) {
            g0();
        }
    }

    @Override // t02
    public final boolean q() {
        d24 d24Var = this.T;
        return d24Var != null && d24Var.getVisibility() == 0;
    }

    public final void q0(jk8 jk8Var, boolean z) {
        if (this.a0 && z) {
            if (this.v1 == jk8Var && this.p1 && this.w1) {
                l0();
                this.p1 = false;
            }
            jk8 jk8Var2 = this.v1;
            this.v1 = jk8Var;
            jk8Var.setEmojiButtonVisibility(true);
            wy1 emojiButton = jk8Var.getEmojiButton();
            uy1 uy1Var = uy1.e;
            emojiButton.j(uy1Var, false);
            tve tveVar = this.O;
            View I = tveVar.I(jk8Var);
            z89 W = I == null ? null : tveVar.W(I);
            l62 l62Var = this.R;
            if (l62Var != null) {
                l62Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof jk8) && l62Var.getDelegate() != view) {
                        l62Var.setDelegate((jk8) view);
                    }
                }
            }
            if (jk8Var2 == null || jk8Var2 == jk8Var) {
                return;
            }
            if (this.p1) {
                l0();
                o0(false);
                u0();
            }
            jk8Var2.setEmojiButtonVisibility(false);
            jk8Var2.getEmojiButton().j(uy1Var, false);
        }
    }

    @Override // t02
    public final int r() {
        return 1;
    }

    public final void r0(jk8 jk8Var) {
        this.v1 = jk8Var;
        if (!this.p1) {
            y0(1);
        } else {
            l0();
            u0();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.x0) {
            return;
        }
        super.requestLayout();
    }

    @Override // t02
    public final boolean s() {
        if (!this.p1) {
            return !h0();
        }
        o0(true);
        return true;
    }

    public final void s0(int i) {
        this.B1 = i;
        e eVar = this.d.n1;
        this.C1.X(i);
        this.z1 = v0(eVar, (i == -2 || i == -3) ? 74 : 41026, new z52(this, i, (byte) 0), new ko1(this, (byte) 29));
    }

    public void setDelegate(r62 r62Var) {
        this.y0 = r62Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(int i) {
        f12 f12Var;
        e eVar;
        i88 i88Var = this.C1;
        if (i88Var.X(i) == null) {
            s0(i);
            return;
        }
        pj8 X = i88Var.X(i);
        if (X == null || (f12Var = this.d) == null || (eVar = f12Var.n1) == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        byte b = 1;
        if (X instanceof sj8) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(((sj8) X).b);
            PhotoViewer.s0().U1(parentActivity, null, null);
            PhotoViewer.s0().p1(arrayList, 0, 14, false, new f62(this, i), null);
            return;
        }
        if (X instanceof xj8) {
            xj8 xj8Var = (xj8) X;
            aw2.e().m(parentActivity);
            aw2.e().l(new pe((Object) this, i, (byte) 6));
            aw2 e = aw2.e();
            dsb dsbVar = xj8Var.b;
            e.j(dsbVar, null, "", null, null, n57.T2(dsbVar) ? 2 : 0, false, xj8Var.c, this.c, jq7.d3);
            return;
        }
        if (X instanceof rj8) {
            rj8 rj8Var = (rj8) X;
            A0(i, new uo1(rj8Var.d, pm.j0(rj8Var.e, true, true) + " " + rj8Var.f, (byte) 1), pm.M(240.0f), pm.M(60.0f));
            return;
        }
        if (X instanceof wj8) {
            wj8 wj8Var = (wj8) X;
            dsb I0 = wj8Var.b.I0();
            A0(i, new q(n57.C1(I0), n57.A1(I0) + " - " + md6.R((int) n57.K0(I0)), wj8Var, b), pm.M(240.0f), pm.M(60.0f));
            return;
        }
        if (X instanceof vj8) {
            A0(i, new h12((vj8) X, b), pm.M(300.0f), (pm.M(300.0f) * 9) / 16);
        } else if (!(X instanceof tj8)) {
            s0(i);
        } else {
            tj8 tj8Var = (tj8) X;
            sk.d0(getContext(), this.c, tj8Var.b, tj8Var.n, new z52(this, i, (byte) 1), new a62(this, i, (byte) 0));
        }
    }

    public final void u0() {
        jk8 jk8Var = this.v1;
        f12 f12Var = this.d;
        if (jk8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = jk8Var.getEditField();
            editField.requestFocus();
            f12Var.v(editField);
        }
        y0(pm.D ? 0 : 2);
        if (pm.D || this.t1 || pm.E || f12Var.m()) {
            return;
        }
        this.V = true;
        o1 o1Var = this.j1;
        pm.r(o1Var);
        pm.i3(o1Var, 100L);
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.y1.setColor(eve.u0(eve.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // t02
    public final void w() {
        this.W = true;
        f12 f12Var = this.d;
        f12Var.B2.r.remove(this);
        jq7.f(f12Var.Q2).n(this, jq7.y0);
        if (this.a0) {
            jq7.e().n(this, jq7.r4);
            d24 d24Var = this.T;
            if (d24Var != null) {
                f12Var.B2.removeView(d24Var);
            }
        }
    }

    public final void w0(int i, pj8 pj8Var) {
        int i2;
        i88 i88Var = this.C1;
        if (pj8Var != null) {
            ((SparseArray) i88Var.b).put(i, pj8Var);
        } else {
            ((SparseArray) i88Var.b).remove(i);
        }
        if (i == -2) {
            i2 = this.C0;
        } else if (i == -3) {
            i2 = this.E0;
        } else {
            int i3 = this.I0;
            i2 = (i3 < 0 || i < 0 || i >= this.e0) ? -1 : i + i3;
        }
        if (i2 >= 0) {
            z89 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof jk8) {
                    ((jk8) view).e.a(pj8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (pj8Var instanceof tj8) {
            tj8 tj8Var = (tj8) pj8Var;
            String str = tj8Var.b;
            de2 de2Var = new de2((Object) this, (Object) pj8Var, (byte) 11);
            yq yqVar = this.i0;
            HashMap hashMap = (HashMap) yqVar.d;
            HashMap hashMap2 = (HashMap) yqVar.c;
            byte b = 0;
            if (hashMap2.containsKey(str)) {
                de2Var.a((xcd) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(de2Var);
                if (!containsKey) {
                    vce vceVar = new vce();
                    vceVar.message = str;
                    ConnectionsManager.getInstance(yqVar.b).sendRequestTyped(vceVar, new mc(b), new pa7(yqVar, str, (byte) 24));
                }
            }
            k0(tj8Var, false);
        }
        i0();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0(int i, View view) {
        int f;
        int length;
        int i2;
        float f2;
        if (!(view instanceof jk8)) {
            return;
        }
        jk8 jk8Var = (jk8) view;
        if (i == this.C0) {
            Editable editable = this.g0;
            length = editable != null ? editable.length() : 0;
            f = this.h1;
        } else {
            int i3 = this.B0;
            boolean z = this.M;
            if (i == i3) {
                f = z ? getMessagesController().r4.Z2.f() : jq7.d4;
                Editable editable2 = this.f0;
                if (editable2 != null) {
                    length = editable2.length();
                }
                length = 0;
            } else {
                if (i == this.E0) {
                    Editable editable3 = this.h0;
                    int length2 = editable3 != null ? editable3.length() : 0;
                    f = jq7.d3;
                    i2 = 200 - length2;
                    f2 = f;
                    if (i2 <= f2 - (0.7f * f2)) {
                        jk8Var.setText2("");
                        return;
                    }
                    jk8Var.setText2(String.format("%d", Integer.valueOf(i2)));
                    nka textView2 = jk8Var.getTextView2();
                    int i4 = i2 < 0 ? eve.j7 : eve.u6;
                    fwe.W(textView2, i4, this.c);
                    textView2.setTag(Integer.valueOf(i4));
                    return;
                }
                int i5 = this.I0;
                if (i < i5 || i >= this.e0 + i5) {
                    return;
                }
                int i6 = i - i5;
                f = z ? getMessagesController().r4.a3.f() : 100;
                CharSequence charSequence = this.c0[i6];
                if (charSequence != null) {
                    length = charSequence.length();
                }
                length = 0;
            }
        }
        i2 = f - length;
        f2 = f;
        if (i2 <= f2 - (0.7f * f2)) {
        }
    }

    public final void y0(int i) {
        wy1 emojiButton;
        jk8 jk8Var;
        if (this.a0) {
            byte b = 1;
            f12 f12Var = this.d;
            if (i != 1) {
                jk8 jk8Var2 = this.v1;
                emojiButton = jk8Var2 != null ? jk8Var2.getEmojiButton() : null;
                if (emojiButton != null) {
                    emojiButton.j(uy1.e, true);
                }
                d24 d24Var = this.T;
                if (d24Var != null) {
                    this.p1 = false;
                    this.w1 = false;
                    if (pm.D || pm.E) {
                        d24Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.q1 = 0;
                }
                g0();
                f12Var.B2.requestLayout();
                return;
            }
            d24 d24Var2 = this.T;
            boolean z = d24Var2 != null && d24Var2.getVisibility() == 0;
            d24 d24Var3 = this.T;
            if (d24Var3 != null && d24Var3.g1 != yhf.w0) {
                f12Var.B2.removeView(d24Var3);
                this.T = null;
                d24Var3 = null;
            }
            if (d24Var3 == null) {
                d24 d24Var4 = new d24(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                this.T = d24Var4;
                d24Var4.c = 3;
                d24Var4.A0 = false;
                d24Var4.z2 = false;
                d24Var4.setShouldDrawBackground(false);
                d24 d24Var5 = this.T;
                d24Var5.Y0 = false;
                d24Var5.setVisibility(8);
                if (f12Var.m()) {
                    this.T.setForseMultiwindowLayout(true);
                }
                this.T.setDelegate(new yhg(this, (byte) 18));
                f12Var.B2.addView(this.T);
                this.T.setBottomInset(f12Var.W.e);
            }
            this.T.setVisibility(0);
            this.p1 = true;
            d24 d24Var6 = this.T;
            if (this.r1 <= 0) {
                if (f12Var.m()) {
                    this.r1 = pm.M(150.0f);
                } else {
                    this.r1 = rd7.f1().getInt("kbd_height", pm.M(200.0f));
                }
            }
            if (this.s1 <= 0) {
                if (f12Var.m()) {
                    this.s1 = pm.M(150.0f);
                } else {
                    this.s1 = rd7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                }
            }
            int i2 = f12Var.o() ? this.s1 : this.r1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d24Var6.getLayoutParams();
            layoutParams.height = f12Var.W.e + i2;
            d24Var6.setLayoutParams(layoutParams);
            if (!pm.E && !f12Var.m() && (jk8Var = this.v1) != null) {
                f12Var.j(jk8Var.getEditField());
            }
            this.q1 = i2;
            g0();
            f12Var.B2.requestLayout();
            jk8 jk8Var3 = this.v1;
            emojiButton = jk8Var3 != null ? jk8Var3.getEmojiButton() : null;
            if (emojiButton != null) {
                emojiButton.j(uy1.d, true);
            }
            if (z || this.t1) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
            ofFloat.addUpdateListener(new c62(this, b));
            ofFloat.addListener(new e62(this, b));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(H1);
            ofFloat.start();
        }
    }

    @Override // t02
    public final boolean z() {
        return h0();
    }

    public final void z0(int i) {
        z89 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof jk8) {
                jk8 jk8Var = (jk8) view;
                if (jk8Var.getTop() > pm.M(40.0f)) {
                    l62 l62Var = this.R;
                    if (l62Var != null) {
                        l62Var.f();
                    }
                    String M0 = md6.M0(2131746713, null);
                    zh5 zh5Var = this.S;
                    zh5Var.setText(M0);
                    zh5Var.c(jk8Var.getCheckBox());
                    ImageView imageView = zh5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + pm.M(48.0f));
                    zh5Var.setTranslationY(zh5Var.getTranslationY() + pm.M(10.0f));
                }
            }
        }
    }
}
