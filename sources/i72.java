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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i72 extends g12 implements tue, bqa, ss7 {
    public static final t43 H1 = jb2.V;
    public boolean A0;
    public bf A1;
    public int B0;
    public int B1;
    public int C0;
    public final sm8 C1;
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
    public final pve O;
    public int O0;
    public final y62 P;
    public int P0;
    public final u22 Q;
    public int Q0;
    public final a72 R;
    public int R0;
    public final xj5 S;
    public int S0;
    public w34 T;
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
    public final lkf b1;
    public final CharSequence[] c0;
    public final lkf c1;
    public final boolean[] d0;
    public final lkf[] d1;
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
    public in8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public h72 y0;
    public final Paint y1;
    public int z0;
    public l51 z1;

    public i72(s12 s12Var, Context context, boolean z, wue wueVar, Boolean bool) {
        super(s12Var, wueVar, context);
        byte b = 1;
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        lkf lkfVar = new lkf(this);
        this.b1 = lkfVar;
        lkf lkfVar2 = new lkf(this);
        this.c1 = lkfVar2;
        this.d1 = new lkf[]{lkfVar, lkfVar2};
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
        this.C1 = new sm8();
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = zhf.h(l5.a(this.d.Q2).a).p();
        this.a0 = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.r0 = booleanValue;
            this.t0 = booleanValue;
            boolean z2 = !booleanValue;
            this.l0 = z2;
            this.j0 = z2;
        }
        B0();
        paint.setColor(ave.u0(ave.Ql, this.c));
        this.d.B2.r.add(this);
        st stVar = new st(b, context, this);
        this.N = stVar;
        byte b2 = 3;
        pve pveVar = new pve(context, null, b2);
        this.O = pveVar;
        setBlur3Capture(pveVar);
        this.r = true;
        this.n = true;
        y62 y62Var = new y62(this);
        this.P = y62Var;
        pveVar.setItemAnimator(y62Var);
        arrayList.clear();
        y62Var.m = false;
        y62Var.C = false;
        y62Var.o(t43.h);
        y62Var.n(350L);
        pveVar.setClipToPadding(false);
        pveVar.setVerticalScrollBarEnabled(false);
        pveVar.setSections(true);
        u22 u22Var = new u22(this, pm.M(65.0f) + this.d.W.c, pveVar, b2);
        this.Q = u22Var;
        pveVar.setLayoutManager(u22Var);
        u22Var.O = true;
        new cy5(new o30(this, b2)).h(pveVar);
        addView(pveVar, g2i.e(-1, -1, 51));
        pveVar.setPreserveFocusAfterLayout(true);
        pveVar.setAdapter(stVar);
        pveVar.setOnItemClickListener(new q62(this, wueVar, s12Var, context));
        pveVar.setOnScrollListener(new x(this, (byte) 23));
        xj5 xj5Var = new xj5(context, 4);
        this.S = xj5Var;
        xj5Var.setAlpha(0.0f);
        xj5Var.setVisibility(4);
        addView(xj5Var, g2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = gg7.w1(this.d.Q2).r4.b0.f();
        this.i0 = new yq(this.d.Q2, (byte) 21);
        ws7.f(this.d.Q2).b(this, ws7.y0);
        if (p) {
            ws7.e().b(this, ws7.r4);
            a72 a72Var = new a72(context, this.d.Q2, null, wueVar);
            this.R = a72Var;
            a72Var.H = true;
            a72Var.I = true;
            a72Var.setHorizontalPadding(pm.M(24.0f));
            addView(a72Var, g2i.e(-2, ws7.p2, 51));
        }
        h0();
    }

    private int getAnswersMaxCount() {
        return this.M ? getMessagesController().r4.P3.f() : getMessagesController().r4.Y.f();
    }

    private int getCurrentAccount() {
        s12 s12Var = this.d;
        return s12Var != null ? s12Var.Q2 : zhf.w0;
    }

    private gg7 getMessagesController() {
        return gg7.w1(getCurrentAccount());
    }

    public static CharSequence m0(CharSequence charSequence) {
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

    public static l51 u0(e eVar, int i, yjf yjfVar, ro1 ro1Var) {
        if (eVar == null) {
            return null;
        }
        l51 l51Var = new l51(eVar.getContext(), eVar, eVar.getResourceProvider(), ro1Var);
        l51Var.g3 = new f17(eVar, yjfVar, l51Var, false, (byte) 26);
        l51Var.h3 = new w62(yjfVar, l51Var);
        l51Var.s1.getClass();
        ChatAttachAlertPhotoLayout.C0();
        l51Var.X0(1, true);
        l51Var.Z(i);
        l51Var.y4 = new o62(yjfVar, (byte) 0);
        l51Var.b1 = new x62(yjfVar, l51Var, eVar);
        l51Var.c1 = new o11((Object) yjfVar, (Object) l51Var, (byte) 29);
        l51Var.u0();
        l51Var.u(true, false);
        l51Var.show();
        return l51Var;
    }

    public final void A0() {
        wue wueVar = this.c;
        try {
            int u0 = ave.u0(ave.H6, wueVar);
            int u02 = ave.u0(ave.e7, wueVar);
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
            pve pveVar = this.O;
            if (pveVar != null) {
                for (int i = 0; i < pveVar.getChildCount(); i++) {
                    View childAt = pveVar.getChildAt(i);
                    if (childAt instanceof rre) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // g12
    public final void B() {
        this.d.D(true);
    }

    public final void B0() {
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
        lkf lkfVar = this.b1;
        lkfVar.b = -1;
        lkf lkfVar2 = this.c1;
        lkfVar2.b = -1;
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
            iqb iqbVar = ((wu1) this.d.n1).e;
            boolean z2 = gd2.T(iqbVar) && !iqbVar.megagroup;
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
                lkfVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                lkfVar2.b = i11 + 4;
                if (lkfVar2.a) {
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

    @Override // g12
    public final void D(float f) {
        this.d.D(true);
    }

    @Override // g12
    public final void H(boolean z) {
        a72 a72Var;
        if (z || (a72Var = this.R) == null || this.p1) {
            return;
        }
        a72Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // g12
    public final void I(int i) {
        int i2;
        if (i != 40) {
            return;
        }
        boolean z = this.M;
        int i3 = 0;
        int i4 = 1;
        s12 s12Var = this.d;
        CharSequence[] charSequenceArr = this.c0;
        if (z) {
            CharSequence[] charSequenceArr2 = {m0(this.f0)};
            int i5 = s12Var.Q2;
            ArrayList<fec> Z = cw6.e0(i5).Z(charSequenceArr2, true, true);
            CharSequence charSequence = charSequenceArr2[0];
            if (Z != null) {
                int size = Z.size();
                for (int i6 = 0; i6 < size; i6++) {
                    fec fecVar = Z.get(i6);
                    if (fecVar.offset + fecVar.length > charSequence.length()) {
                        fecVar.length = charSequence.length() - fecVar.offset;
                    }
                }
            }
            kgc kgcVar = new kgc();
            q1d q1dVar = new q1d();
            kgcVar.todo = q1dVar;
            boolean z2 = this.v0;
            q1dVar.others_can_append = z2 && this.u0;
            q1dVar.others_can_complete = z2;
            q1dVar.title = new TLRPC.TL_textWithEntities();
            kgcVar.todo.title.text = charSequence.toString();
            kgcVar.todo.title.entities = Z;
            for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                if (!TextUtils.isEmpty(m0(charSequenceArr[i7]))) {
                    CharSequence[] charSequenceArr3 = {m0(charSequenceArr[i7])};
                    ArrayList<fec> Z2 = cw6.e0(i5).Z(charSequenceArr3, true, true);
                    CharSequence charSequence2 = charSequenceArr3[0];
                    if (Z2 != null) {
                        int size2 = Z2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            fec fecVar2 = Z2.get(i8);
                            if (fecVar2.offset + fecVar2.length > charSequence2.length()) {
                                fecVar2.length = charSequence2.length() - fecVar2.offset;
                            }
                        }
                    }
                    p1d p1dVar = new p1d();
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    p1dVar.title = tL_textWithEntities;
                    tL_textWithEntities.text = charSequence2.toString();
                    p1dVar.title.entities = Z2;
                    p1dVar.id = kgcVar.todo.list.size() + 1;
                    kgcVar.todo.list.add(p1dVar);
                }
            }
            sk.X(i5, s12Var.j0(), s12Var.e0() + 1, new se7(this, (wu1) s12Var.n1, kgcVar, (byte) 15));
            return;
        }
        boolean z3 = this.r0;
        pve pveVar = this.O;
        boolean[] zArr = this.d0;
        if (z3 && !this.m1) {
            int i9 = 0;
            while (i3 < zArr.length) {
                if (!TextUtils.isEmpty(m0(charSequenceArr[i3])) && zArr[i3]) {
                    i9++;
                }
                i3++;
            }
            if (i9 <= 0) {
                for (int i10 = this.I0; i10 < this.I0 + this.e0; i10++) {
                    rc9 N = pveVar.N(i10);
                    if (N != null) {
                        View view = N.a;
                        if (view instanceof in8) {
                            in8 in8Var = (in8) view;
                            if (in8Var.getTop() > pm.M(40.0f)) {
                                a72 a72Var = this.R;
                                if (a72Var != null) {
                                    a72Var.f();
                                }
                                String M0 = rf6.M0(2131746686, null);
                                xj5 xj5Var = this.S;
                                xj5Var.setText(M0);
                                xj5Var.c(in8Var.getCheckBox());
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
            sm8 sm8Var = this.C1;
            if (i11 >= length) {
                CharSequence[] charSequenceArr4 = {m0(this.f0)};
                int i12 = s12Var.Q2;
                ArrayList<fec> Z3 = cw6.e0(i12).Z(charSequenceArr4, true, true);
                CharSequence charSequence3 = charSequenceArr4[0];
                if (Z3 != null) {
                    int size3 = Z3.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        fec fecVar3 = Z3.get(i13);
                        if (fecVar3.offset + fecVar3.length > charSequence3.length()) {
                            fecVar3.length = charSequence3.length() - fecVar3.offset;
                        }
                    }
                }
                hgc hgcVar = new hgc();
                hpc hpcVar = new hpc();
                hgcVar.poll = hpcVar;
                hpcVar.multiple_choice = this.q0;
                hpcVar.quiz = this.r0;
                hpcVar.public_voters = !this.p0;
                hpcVar.open_answers = this.l0;
                hpcVar.revoting_disabled = !this.j0;
                hpcVar.shuffle_answers = this.k0;
                hpcVar.subscribers_only = this.b1.a;
                if (this.c1.a) {
                    ArrayList arrayList = this.e1;
                    if (!arrayList.isEmpty()) {
                        soc socVar = hgcVar.poll;
                        socVar.flags |= TLObject.FLAG_12;
                        socVar.countries_iso2.addAll(arrayList);
                    }
                }
                soc socVar2 = hgcVar.poll;
                socVar2.creator = true;
                int i14 = this.m0;
                if (i14 != 0) {
                    socVar2.hide_results_until_close = this.o0;
                    socVar2.close_period = i14;
                    socVar2.flags |= 16;
                } else {
                    int i15 = this.n0;
                    if (i15 != 0) {
                        socVar2.hide_results_until_close = this.o0;
                        socVar2.close_date = i15;
                        socVar2.flags |= 32;
                    }
                }
                socVar2.question = new TLRPC.TL_textWithEntities();
                hgcVar.poll.question.text = charSequence3.toString();
                hgcVar.poll.question.entities = Z3;
                ArrayList arrayList2 = new ArrayList(this.b0);
                int i16 = 0;
                while (i16 < charSequenceArr.length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i16]))) {
                        sm8Var.h(hgcVar.poll.answers.size());
                        i2 = i3;
                    } else {
                        CharSequence[] charSequenceArr5 = new CharSequence[i4];
                        charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                        ArrayList<fec> Z4 = cw6.e0(i12).Z(charSequenceArr5, i4, i4);
                        CharSequence charSequence4 = charSequenceArr5[i3];
                        if (Z4 != null) {
                            int size4 = Z4.size();
                            int i17 = i3;
                            while (i17 < size4) {
                                fec fecVar4 = Z4.get(i17);
                                int i18 = i3;
                                if (fecVar4.offset + fecVar4.length > charSequence4.length()) {
                                    fecVar4.length = charSequence4.length() - fecVar4.offset;
                                }
                                i17++;
                                i3 = i18;
                            }
                        }
                        i2 = i3;
                        xoc xocVar = new xoc();
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        xocVar.text = tL_textWithEntities2;
                        tL_textWithEntities2.text = charSequence4.toString();
                        xocVar.text.entities = Z4;
                        byte[] bArr = new byte[1];
                        xocVar.option = bArr;
                        bArr[i2] = (byte) (hgcVar.poll.answers.size() + 48);
                        if ((this.q0 || this.r0) && zArr[i16]) {
                            arrayList2.add(Integer.valueOf(hgcVar.poll.answers.size()));
                        }
                        hgcVar.poll.answers.add(xocVar);
                    }
                    i16++;
                    i3 = i2;
                    i4 = 1;
                }
                int i19 = i3;
                hgcVar.results = new bpc();
                CharSequence m0 = m0(this.h0);
                if (m0 != null) {
                    hgcVar.results.solution = m0.toString();
                    CharSequence[] charSequenceArr6 = new CharSequence[1];
                    charSequenceArr6[i19] = m0;
                    ArrayList<fec> Z5 = cw6.e0(i12).Z(charSequenceArr6, true, true);
                    if (Z5 != null && !Z5.isEmpty()) {
                        hgcVar.results.solution_entities = Z5;
                    }
                    if (!TextUtils.isEmpty(hgcVar.results.solution)) {
                        hgcVar.results.flags |= 16;
                    }
                }
                sk.X(i12, s12Var.j0(), s12Var.e0() + 1, new qv0((Object) this, s12Var.n1, (Object) hgcVar, (Object) arrayList2, (byte) 6));
                return;
            }
            if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && sm8Var.b(i11) != null) {
                this.k1 = true;
                this.l1 = i11;
                pveVar.E0(this.I0 + i11);
                return;
            }
            i11++;
        }
    }

    @Override // g12
    public final void K() {
        st stVar = this.N;
        if (stVar != null) {
            stVar.f();
        }
        if (this.a0) {
            n0(false);
            a72 a72Var = this.R;
            if (a72Var != null) {
                a72Var.f();
            }
            in8 in8Var = this.v1;
            if (in8Var != null) {
                in8Var.setEmojiButtonVisibility(false);
                this.v1.getTextView().clearFocus();
                pm.x1(this.v1.getEditField());
            }
        }
    }

    @Override // g12
    public final void L(int i, int i2) {
        int M;
        boolean z = this.w1;
        s12 s12Var = this.d;
        if (z) {
            M = pm.M(52.0f);
            s12Var.M = false;
        } else {
            M = (s12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            s12Var.M = (!this.w0 || s12Var.J || this.p1) ? false : true;
        }
        int i3 = M + s12Var.W.c;
        this.x0 = true;
        int i4 = this.g1;
        pve pveVar = this.O;
        if (i4 != i3 || pveVar.getPaddingBottom() != this.f) {
            this.g1 = i3;
            pveVar.y1(0, 0, 0, this.f);
            pveVar.setItemAnimator(null);
            this.N.g(0);
        }
        this.x0 = false;
    }

    @Override // bqa
    public final void P(int i, boolean z) {
        boolean z2;
        boolean z3;
        f0();
        if (this.a0) {
            int M = pm.M(50.0f);
            s12 s12Var = this.d;
            if (i > M && this.t1 && !pm.E && !s12Var.m()) {
                if (z) {
                    this.s1 = i;
                    gg7.f1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    gg7.f1().edit().putInt("kbd_height", this.r1).commit();
                }
            }
            if (this.p1) {
                int i2 = z ? this.s1 : this.r1;
                if (this.w1) {
                    i2 += pm.M(120.0f);
                }
                int i3 = i2 + s12Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = s12Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    f0();
                    s12Var.B2.requestLayout();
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
            in8 in8Var = this.v1;
            if (in8Var != null) {
                z2 = in8Var.getEditField().isFocused() && (s12Var.J || this.U) && i > 0;
                this.t1 = z2;
            } else {
                this.t1 = false;
                z2 = false;
            }
            if (z2 && this.p1) {
                x0(0);
            }
            if (this.q1 != 0 && !(z3 = this.t1) && z3 != z5 && !this.p1) {
                this.q1 = 0;
                f0();
                s12Var.B2.requestLayout();
            }
            if (this.t1 && this.V) {
                this.V = false;
                pm.r(this.j1);
            }
        }
    }

    @Override // g12
    public final void T(g12 g12Var) {
        s12 s12Var = this.d;
        try {
            s12Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(rf6.M0(2131743465, null));
        } else if (this.t0) {
            setHeaderTitle(rf6.M0(2131747865, null));
        } else {
            setHeaderTitle(rf6.M0(2131747866, null));
        }
        s12Var.D(true);
        this.Q.g1(0, 0);
    }

    @Override // g12
    public final void V() {
        this.O.E0(1);
    }

    @Override // g12
    public final boolean Z() {
        return false;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Rl));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.Ei));
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.V6));
    }

    public final void c0() {
        a72 a72Var = this.R;
        if (a72Var != null) {
            a72Var.setDelegate(null);
            a72Var.f();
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
        B0();
        this.z0 = (this.I0 + this.e0) - 1;
        stVar.g(this.K0);
        stVar.g(this.P0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new gn1(this, f, (byte) 3));
        ofFloat.addListener(new s62(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tcd tcdVar;
        if (i != ws7.y0) {
            if (i == ws7.r4) {
                w34 w34Var = this.T;
                if (w34Var != null) {
                    w34Var.T.n1();
                }
                in8 in8Var = this.v1;
                if (in8Var != null) {
                    int currentTextColor = in8Var.getEditField().getCurrentTextColor();
                    this.v1.getEditField().setTextColor(-1);
                    this.v1.getEditField().setTextColor(currentTextColor);
                    return;
                }
                return;
            }
            return;
        }
        bm6 bm6Var = (bm6) objArr[0];
        for (Map.Entry entry : ((HashMap) this.i0.c).entrySet()) {
            if (entry.getValue() != null && (tcdVar = (tcd) bm6Var.f(((tcd) entry.getValue()).id)) != null) {
                entry.setValue(tcdVar);
            }
        }
        sm8 sm8Var = this.C1;
        int size = sm8Var.a.size();
        for (int i3 = 0; i3 < size; i3++) {
            jm8 jm8Var = (jm8) sm8Var.a.get(i3);
            if (jm8Var instanceof om8) {
                j0((om8) jm8Var, true);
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
        rc9 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        gn8 gn8Var = (gn8) N.a;
        if (!z) {
            gn8Var.setChecked(false);
        }
        gn8Var.getCheckBox().a.a(!z, true);
    }

    public final void f0() {
        if (this.U && this.d.J) {
            this.U = false;
        }
    }

    public final boolean g0() {
        final byte b = 0;
        final byte b2 = 1;
        boolean z = TextUtils.isEmpty(m0(this.f0)) && TextUtils.isEmpty(m0(this.g0)) && TextUtils.isEmpty(m0(this.h0)) && this.C1.a.size() == 0;
        if (z) {
            for (int i = 0; i < this.e0 && (z = TextUtils.isEmpty(m0(this.c0[i]))); i++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.n1.getParentActivity());
            boolean z2 = this.M;
            String M0 = rf6.M0(z2 ? 2131752510 : 2131752516, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(z2 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(rf6.M0(2131747112, null), new te(this) { // from class: l62
                public final /* synthetic */ i72 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i2) {
                    byte b3 = b;
                    i72 i72Var = this.b;
                    switch (b3) {
                        case 0:
                            i72Var.d.dismiss();
                            break;
                        default:
                            i72Var.d.C0();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(rf6.M0(2131752532, null), new te(this) { // from class: l62
                public final /* synthetic */ i72 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i2) {
                    byte b3 = b2;
                    i72 i72Var = this.b;
                    switch (b3) {
                        case 0:
                            i72Var.d.dismiss();
                            break;
                        default:
                            i72Var.d.C0();
                            break;
                    }
                }
            });
            bfVar.setOnCancelListener(new kt0(this, (byte) 5));
            bfVar.R = new n1(this, (byte) 16);
            this.A1 = alertDialog$Builder.o();
        }
        return z;
    }

    @Override // g12
    public int getButtonsHideOffset() {
        return pm.M(70.0f);
    }

    @Override // g12
    public int getCurrentItemTop() {
        View childAt;
        pve pveVar = this.O;
        if (pveVar.getChildCount() <= 1 || (childAt = pveVar.getChildAt(1)) == null) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View I = pveVar.I(childAt);
        bb9 bb9Var = (bb9) (I == null ? null : pveVar.W(I));
        int y = (((int) childAt.getY()) - this.d.W.c) - pm.M(20.0f);
        int i = (y <= 0 || bb9Var == null || bb9Var.b() != 1) ? 0 : y;
        if (y < 0 || bb9Var == null || bb9Var.b() != 1) {
            y = i;
        }
        return pm.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.q1;
    }

    @Override // g12
    public int getFirstOffset() {
        return pm.M(17.0f) + getListTopPadding();
    }

    @Override // g12
    public n12 getHeaderSpec() {
        n12 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override // g12
    public int getListTopPadding() {
        return this.g1;
    }

    @Override // g12
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override // g12
    public View getOwnEmojiPanelView() {
        return this.T;
    }

    @Override // g12
    public int getOwnEmojiSearchPadding() {
        if (this.T == null || !this.w1) {
            return 0;
        }
        return pm.M(120.0f);
    }

    @Override // g12
    public int getSheetTopMoveDelta() {
        return -pm.M(3.0f);
    }

    @Override // g12
    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        int i = ave.u5;
        pve pveVar = this.O;
        arrayList.add(new dwe(pveVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(pveVar, 16, new Class[]{b72.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.U6));
        int i2 = ave.j7;
        arrayList.add(new dwe(pveVar, 262144, new Class[]{xi5.class}, new String[]{"textView2"}, (Drawable[]) null, (cwe) null, i2));
        int i3 = ave.g6;
        arrayList.add(new dwe(pveVar, TLObject.FLAG_23, new Class[]{in8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(pveVar, TLObject.FLAG_23, new Class[]{in8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(pveVar, 262144, new Class[]{in8.class}, new String[]{"textView2"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(pveVar, 0, new Class[]{in8.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i3));
        int i4 = ave.e7;
        arrayList.add(new dwe(pveVar, 0, new Class[]{in8.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i4));
        arrayList.add(new dwe(pveVar, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        int i5 = ave.H6;
        arrayList.add(new dwe(pveVar, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i5));
        arrayList.add(new dwe(pveVar, 32, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, i5));
        arrayList.add(new dwe(pveVar, 0, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, i4));
        return arrayList;
    }

    public final void h0() {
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
                if (!TextUtils.isEmpty(m0(charSequenceArr[i4])) && zArr[i4]) {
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
            i2 = ws7.d4;
            i3 = 100;
        }
        boolean z4 = (TextUtils.isEmpty(m0(this.g0)) || this.g0.length() <= this.h1) && (TextUtils.isEmpty(m0(this.h0)) || this.h0.length() <= 200) && !TextUtils.isEmpty(m0(this.f0)) && this.f0.length() <= i2;
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            if (i5 >= charSequenceArr.length) {
                break;
            }
            if (!TextUtils.isEmpty(m0(charSequenceArr[i5]))) {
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
        if (TextUtils.isEmpty(this.h0) && TextUtils.isEmpty(this.f0) && TextUtils.isEmpty(this.g0) && !z5 && this.C1.a.size() <= 0) {
            this.w0 = true;
            z = true;
        } else {
            this.w0 = false;
            z = false;
        }
        s12 s12Var = this.d;
        if (z && !s12Var.J && !this.p1) {
            z3 = true;
        }
        s12Var.M = z3;
        this.m1 = z4;
        s12Var.D(true);
    }

    public final void i0(rre rreVar, boolean z) {
        if (this.n0 != 0) {
            rreVar.q(rf6.M0(2131746661, null), rf6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            rreVar.q(rf6.M0(2131746663, null), rf6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            rreVar.q(rf6.M0(2131746661, null), null, z, false);
        }
    }

    public final void j0(om8 om8Var, boolean z) {
        TLRPC.Photo photo;
        String str = om8Var.b;
        yq yqVar = this.i0;
        boolean containsKey = ((HashMap) yqVar.d).containsKey(str);
        tcd tcdVar = (tcd) ((HashMap) yqVar.c).get(om8Var.b);
        zn0 zn0Var = om8Var.s;
        ImageReceiver imageReceiver = om8Var.a;
        om8Var.r.a(containsKey || (tcdVar instanceof jdd), z);
        om8Var.n = tcdVar;
        if (tcdVar == null || (photo = tcdVar.photo) == null) {
            zn0Var.a(false, z);
            imageReceiver.f();
        } else {
            TLRPC.PhotoSize y = le4.y(photo.sizes, 40, false, null, false);
            imageReceiver.X(tq5.f(le4.y(tcdVar.photo.sizes, pm.M(36.0f), false, y, true), tcdVar.photo), "48_48", tq5.f(y, tcdVar.photo), "48_48_b", null, 0L, null, tcdVar, 1);
            zn0Var.a(true, z);
        }
    }

    public final void k0() {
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

    /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(View view, in8 in8Var, boolean z) {
        int b;
        a72 a72Var;
        e eVar;
        if (view.getTag() == null) {
            view.setTag(1);
            pve pveVar = this.O;
            rc9 J = pveVar.J(in8Var);
            if (J == null || (b = J.b()) == -1) {
                return;
            }
            int i = b - this.I0;
            sm8 sm8Var = this.C1;
            boolean z2 = sm8Var.b(i) != null;
            s12 s12Var = this.d;
            if (z && z2 && (eVar = s12Var.n1) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, eVar.getParentActivity());
                String M0 = rf6.M0(!this.r0 ? 2131751327 : 2131751325, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(!this.r0 ? 2131751326 : 2131751324, null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new cg((Object) this, (Object) view, (Object) in8Var, (byte) 25));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                bfVar.setOnCancelListener(new kt0(view, (byte) 4));
                bfVar.show();
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                    return;
                }
                return;
            }
            sm8Var.h(i);
            pveVar.setItemAnimator(this.P);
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
            rc9 N = pveVar.N(b - 1);
            EditTextBoldCursor textView2 = in8Var.getTextView();
            if (N != null) {
                View view2 = N.a;
                if (view2 instanceof in8) {
                    ((in8) view2).getTextView().requestFocus();
                    textView2.clearFocus();
                    h0();
                    B0();
                    a72Var = this.R;
                    if (a72Var != null) {
                        a72Var.f();
                        a72Var.setDelegate(null);
                    }
                    stVar.g(this.K0);
                    stVar.g(this.P0);
                }
            }
            if (textView2.isFocused()) {
                s12Var.j(textView2);
                n0(true);
            } else if (this.w1) {
                n0(true);
            }
            textView2.clearFocus();
            h0();
            B0();
            a72Var = this.R;
            if (a72Var != null) {
            }
            stVar.g(this.K0);
            stVar.g(this.P0);
        }
    }

    @Override // g12
    public final boolean m() {
        if (!this.p1) {
            return false;
        }
        n0(true);
        return true;
    }

    @Override // g12
    public final void n() {
        if (this.V || this.p1 || this.u1 || this.w1) {
            return;
        }
        o0();
    }

    public final void n0(boolean z) {
        if (this.a0) {
            byte b = 0;
            if (this.p1) {
                w34 w34Var = this.T;
                w34Var.T.I0();
                w34Var.M.scrollTo(0, 0);
                w34Var.C(1);
                w34Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.y();
                }
                this.w1 = false;
                x0(0);
            }
            if (z) {
                w34 w34Var2 = this.T;
                if (w34Var2 == null || w34Var2.getVisibility() != 0) {
                    o0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                ofFloat.addUpdateListener(new p62(this, b));
                this.u1 = true;
                ofFloat.addListener(new s62(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(H1);
                ofFloat.start();
            }
        }
    }

    public final void o0() {
        w34 w34Var;
        jz1 emojiButton;
        if (!this.p1 && (w34Var = this.T) != null && w34Var.getVisibility() != 8) {
            in8 in8Var = this.v1;
            if (in8Var != null && (emojiButton = in8Var.getEmojiButton()) != null) {
                emojiButton.j(hz1.e, false);
            }
            this.T.setVisibility(8);
        }
        int i = this.q1;
        this.q1 = 0;
        if (i != 0) {
            f0();
        }
    }

    @Override // g12
    public final boolean p() {
        return this.m1;
    }

    public final void p0(in8 in8Var, boolean z) {
        if (this.a0 && z) {
            if (this.v1 == in8Var && this.p1 && this.w1) {
                k0();
                this.p1 = false;
            }
            in8 in8Var2 = this.v1;
            this.v1 = in8Var;
            in8Var.setEmojiButtonVisibility(true);
            jz1 emojiButton = in8Var.getEmojiButton();
            hz1 hz1Var = hz1.e;
            emojiButton.j(hz1Var, false);
            pve pveVar = this.O;
            View I = pveVar.I(in8Var);
            rc9 W = I == null ? null : pveVar.W(I);
            a72 a72Var = this.R;
            if (a72Var != null) {
                a72Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof in8) && a72Var.getDelegate() != view) {
                        a72Var.setDelegate((in8) view);
                    }
                }
            }
            if (in8Var2 == null || in8Var2 == in8Var) {
                return;
            }
            if (this.p1) {
                k0();
                n0(false);
                t0();
            }
            in8Var2.setEmojiButtonVisibility(false);
            in8Var2.getEmojiButton().j(hz1Var, false);
        }
    }

    @Override // g12
    public final boolean q() {
        w34 w34Var = this.T;
        return w34Var != null && w34Var.getVisibility() == 0;
    }

    public final void q0(in8 in8Var) {
        this.v1 = in8Var;
        if (!this.p1) {
            x0(1);
        } else {
            k0();
            t0();
        }
    }

    @Override // g12
    public final int r() {
        return 1;
    }

    public final void r0(int i) {
        this.B1 = i;
        e eVar = this.d.n1;
        this.C1.b(i);
        this.z1 = u0(eVar, (i == -2 || i == -3) ? 74 : 41026, new m62(this, i, (byte) 0), new ro1(this, (byte) 29));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.x0) {
            return;
        }
        super.requestLayout();
    }

    @Override // g12
    public final boolean s() {
        if (!this.p1) {
            return !g0();
        }
        n0(true);
        return true;
    }

    public final void s0(int i) {
        s12 s12Var;
        e eVar;
        sm8 sm8Var = this.C1;
        if (sm8Var.b(i) == null) {
            r0(i);
            return;
        }
        jm8 b = sm8Var.b(i);
        if (b == null || (s12Var = this.d) == null || (eVar = s12Var.n1) == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        byte b2 = 1;
        if (b instanceof nm8) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(((nm8) b).b);
            PhotoViewer.q0().U1(parentActivity, null, null);
            PhotoViewer.q0().p1(arrayList, 0, 14, false, new t62(this, i), null);
            return;
        }
        if (b instanceof tm8) {
            tm8 tm8Var = (tm8) b;
            zw2.e().m(parentActivity);
            zw2.e().l(new pe((Object) this, i, (byte) 5));
            zw2 e = zw2.e();
            TLRPC.Document document = tm8Var.b;
            e.j(document, null, "", null, null, z77.T2(document) ? 2 : 0, false, tm8Var.c, this.c, ws7.d3);
            return;
        }
        if (b instanceof mm8) {
            mm8 mm8Var = (mm8) b;
            z0(i, new bp1(mm8Var.d, pm.j0(mm8Var.e, true, true) + " " + mm8Var.f, (byte) 1), pm.M(240.0f), pm.M(60.0f));
            return;
        }
        if (b instanceof rm8) {
            rm8 rm8Var = (rm8) b;
            TLRPC.Document I0 = rm8Var.b.I0();
            z0(i, new q(z77.C1(I0), z77.A1(I0) + " - " + rf6.R((int) z77.K0(I0)), rm8Var, b2), pm.M(240.0f), pm.M(60.0f));
            return;
        }
        if (b instanceof qm8) {
            z0(i, new u12((qm8) b, b2), pm.M(300.0f), (pm.M(300.0f) * 9) / 16);
        } else if (!(b instanceof om8)) {
            r0(i);
        } else {
            om8 om8Var = (om8) b;
            sk.d0(getContext(), this.c, om8Var.b, om8Var.n, new m62(this, i, (byte) 1), new n62(this, i, (byte) 0));
        }
    }

    public void setDelegate(h72 h72Var) {
        this.y0 = h72Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0() {
        in8 in8Var = this.v1;
        s12 s12Var = this.d;
        if (in8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = in8Var.getEditField();
            editField.requestFocus();
            s12Var.v(editField);
        }
        x0(pm.D ? 0 : 2);
        if (pm.D || this.t1 || pm.E || s12Var.m()) {
            return;
        }
        this.V = true;
        o1 o1Var = this.j1;
        pm.r(o1Var);
        pm.i3(o1Var, 100L);
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.y1.setColor(ave.u0(ave.Ql, this.c));
            A0();
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void v0(int i, jm8 jm8Var) {
        int i2;
        sm8 sm8Var = this.C1;
        if (jm8Var != null) {
            sm8Var.a.put(i, jm8Var);
        } else {
            sm8Var.a.remove(i);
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
            rc9 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof in8) {
                    ((in8) view).e.a(jm8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (jm8Var instanceof om8) {
            om8 om8Var = (om8) jm8Var;
            String str = om8Var.b;
            ye2 ye2Var = new ye2((Object) this, (Object) jm8Var, (byte) 11);
            yq yqVar = this.i0;
            HashMap hashMap = (HashMap) yqVar.d;
            HashMap hashMap2 = (HashMap) yqVar.c;
            byte b = 0;
            if (hashMap2.containsKey(str)) {
                ye2Var.a((tcd) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(ye2Var);
                if (!containsKey) {
                    pce pceVar = new pce();
                    pceVar.message = str;
                    ConnectionsManager.getInstance(yqVar.b).sendRequestTyped(pceVar, new mc(b), new cd7(yqVar, str, (byte) 24));
                }
            }
            j0(om8Var, false);
        }
        h0();
    }

    @Override // g12
    public final void w() {
        this.W = true;
        s12 s12Var = this.d;
        s12Var.B2.r.remove(this);
        ws7.f(s12Var.Q2).n(this, ws7.y0);
        if (this.a0) {
            ws7.e().n(this, ws7.r4);
            w34 w34Var = this.T;
            if (w34Var != null) {
                s12Var.B2.removeView(w34Var);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w0(int i, View view) {
        int f;
        int length;
        int i2;
        float f2;
        if (!(view instanceof in8)) {
            return;
        }
        in8 in8Var = (in8) view;
        if (i == this.C0) {
            Editable editable = this.g0;
            length = editable != null ? editable.length() : 0;
            f = this.h1;
        } else {
            int i3 = this.B0;
            boolean z = this.M;
            if (i == i3) {
                f = z ? getMessagesController().r4.Z2.f() : ws7.d4;
                Editable editable2 = this.f0;
                if (editable2 != null) {
                    length = editable2.length();
                }
                length = 0;
            } else {
                if (i == this.E0) {
                    Editable editable3 = this.h0;
                    int length2 = editable3 != null ? editable3.length() : 0;
                    f = ws7.d3;
                    i2 = 200 - length2;
                    f2 = f;
                    if (i2 <= f2 - (0.7f * f2)) {
                        in8Var.setText2("");
                        return;
                    }
                    in8Var.setText2(String.format("%d", Integer.valueOf(i2)));
                    kpa textView2 = in8Var.getTextView2();
                    int i4 = i2 < 0 ? ave.j7 : ave.u6;
                    bwe.W(textView2, i4, this.c);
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

    public final void x0(int i) {
        jz1 emojiButton;
        in8 in8Var;
        if (this.a0) {
            byte b = 1;
            s12 s12Var = this.d;
            if (i != 1) {
                in8 in8Var2 = this.v1;
                emojiButton = in8Var2 != null ? in8Var2.getEmojiButton() : null;
                if (emojiButton != null) {
                    emojiButton.j(hz1.e, true);
                }
                w34 w34Var = this.T;
                if (w34Var != null) {
                    this.p1 = false;
                    this.w1 = false;
                    if (pm.D || pm.E) {
                        w34Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.q1 = 0;
                }
                f0();
                s12Var.B2.requestLayout();
                return;
            }
            w34 w34Var2 = this.T;
            boolean z = w34Var2 != null && w34Var2.getVisibility() == 0;
            w34 w34Var3 = this.T;
            if (w34Var3 != null && w34Var3.g1 != zhf.w0) {
                s12Var.B2.removeView(w34Var3);
                this.T = null;
                w34Var3 = null;
            }
            if (w34Var3 == null) {
                w34 w34Var4 = new w34(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                this.T = w34Var4;
                w34Var4.c = 3;
                w34Var4.A0 = false;
                w34Var4.z2 = false;
                w34Var4.setShouldDrawBackground(false);
                w34 w34Var5 = this.T;
                w34Var5.Y0 = false;
                w34Var5.setVisibility(8);
                if (s12Var.m()) {
                    this.T.setForseMultiwindowLayout(true);
                }
                this.T.setDelegate(new r62(this));
                s12Var.B2.addView(this.T);
                this.T.setBottomInset(s12Var.W.e);
            }
            this.T.setVisibility(0);
            this.p1 = true;
            w34 w34Var6 = this.T;
            if (this.r1 <= 0) {
                if (s12Var.m()) {
                    this.r1 = pm.M(150.0f);
                } else {
                    this.r1 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
                }
            }
            if (this.s1 <= 0) {
                if (s12Var.m()) {
                    this.s1 = pm.M(150.0f);
                } else {
                    this.s1 = gg7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                }
            }
            int i2 = s12Var.o() ? this.s1 : this.r1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w34Var6.getLayoutParams();
            layoutParams.height = s12Var.W.e + i2;
            w34Var6.setLayoutParams(layoutParams);
            if (!pm.E && !s12Var.m() && (in8Var = this.v1) != null) {
                s12Var.j(in8Var.getEditField());
            }
            this.q1 = i2;
            f0();
            s12Var.B2.requestLayout();
            in8 in8Var3 = this.v1;
            emojiButton = in8Var3 != null ? in8Var3.getEmojiButton() : null;
            if (emojiButton != null) {
                emojiButton.j(hz1.d, true);
            }
            if (z || this.t1) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
            ofFloat.addUpdateListener(new p62(this, b));
            ofFloat.addListener(new s62(this, b));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(H1);
            ofFloat.start();
        }
    }

    public final void y0(int i) {
        rc9 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof in8) {
                in8 in8Var = (in8) view;
                if (in8Var.getTop() > pm.M(40.0f)) {
                    a72 a72Var = this.R;
                    if (a72Var != null) {
                        a72Var.f();
                    }
                    String M0 = rf6.M0(2131746713, null);
                    xj5 xj5Var = this.S;
                    xj5Var.setText(M0);
                    xj5Var.c(in8Var.getCheckBox());
                    ImageView imageView = xj5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + pm.M(48.0f));
                    xj5Var.setTranslationY(xj5Var.getTranslationY() + pm.M(10.0f));
                }
            }
        }
    }

    @Override // g12
    public final boolean z() {
        return g0();
    }

    public final void z0(int i, zjf zjfVar, int i2, int i3) {
        wx5 I = wx5.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(R.drawable.msg_replace, rf6.M0(2131745800, null), new n62(this, i, (byte) 1), false);
        I.b(R.drawable.msg_delete, rf6.M0(2131751521, null), new n62(this, i, (byte) 2), true);
        ny9 ny9Var = new ny9(getContext(), this.c);
        I.p = new wm1(ny9Var, (byte) 1);
        I.j0 = pm.M(185.0f);
        I.b0();
        ny9Var.e(I);
        Drawable drawable = (Drawable) zjfVar.a(ny9Var.s);
        cn0 c = ny9Var.n.c(null, null, false);
        c.q(u3h.k(ny9Var.b));
        c.r(pm.M(8.0f));
        c.V.e = true;
        c.s(pm.M(16.0f));
        ny9Var.J = c;
        ny9Var.I = drawable;
        Point point = pm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - pm.M(8.0f), i5 - pm.M(8.0f), pm.M(8.0f) + i6, pm.M(8.0f) + i7);
        ny9Var.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) ny9Var.y.getLayoutParams()).gravity = 1;
        ny9Var.P = true;
        ny9Var.show();
    }
}
