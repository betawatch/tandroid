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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o82 extends j22 implements tie, yua, uv7 {
    public static final h63 H1 = qc2.V;
    public boolean A0;
    public ze A1;
    public int B0;
    public int B1;
    public int C0;
    public final up8 C1;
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
    public final m82 N;
    public int N0;
    public final qje O;
    public int O0;
    public final d82 P;
    public int P0;
    public final x32 Q;
    public int Q0;
    public final f82 R;
    public int R0;
    public final zm5 S;
    public int S0;
    public t54 T;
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
    public final q8f b1;
    public final CharSequence[] c0;
    public final q8f c1;
    public final boolean[] d0;
    public final q8f[] d1;
    public int e0;
    public final ArrayList e1;
    public Editable f0;
    public int f1;
    public Editable g0;
    public int g1;
    public Editable h0;
    public final int h1;
    public final pvf i0;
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
    public lq8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public n82 y0;
    public final Paint y1;
    public int z0;
    public w51 z1;

    public o82(v22 v22Var, Context context, boolean z, wie wieVar, Boolean bool) {
        super(v22Var, wieVar, context);
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        q8f q8fVar = new q8f(this);
        this.b1 = q8fVar;
        q8f q8fVar2 = new q8f(this);
        this.c1 = q8fVar2;
        byte b = 0;
        this.d1 = new q8f[]{q8fVar, q8fVar2};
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
        this.C1 = new up8();
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = b6f.h(j5.a(this.d.Q2).a).p();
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
        paint.setColor(aje.u0(aje.Ql, this.c));
        this.d.B2.r.add(this);
        m82 m82Var = new m82(this, context, b);
        this.N = m82Var;
        byte b2 = 3;
        qje qjeVar = new qje(context, null, b2);
        this.O = qjeVar;
        setBlur3Capture(qjeVar);
        this.r = true;
        this.n = true;
        d82 d82Var = new d82(this);
        this.P = d82Var;
        qjeVar.setItemAnimator(d82Var);
        arrayList.clear();
        d82Var.m = false;
        d82Var.C = false;
        d82Var.o(h63.h);
        d82Var.n(350L);
        qjeVar.setClipToPadding(false);
        qjeVar.setVerticalScrollBarEnabled(false);
        qjeVar.setSections(true);
        x32 x32Var = new x32(this, nm.M(65.0f) + this.d.W.c, qjeVar, b2);
        this.Q = x32Var;
        qjeVar.setLayoutManager(x32Var);
        x32Var.O = true;
        new m16(new t30(this, b2)).h(qjeVar);
        addView(qjeVar, nqh.e(-1, -1, 51));
        qjeVar.setPreserveFocusAfterLayout(true);
        qjeVar.setAdapter(m82Var);
        qjeVar.setOnItemClickListener(new u72(this, wieVar, v22Var, context));
        qjeVar.setOnScrollListener(new x(this, (byte) 23));
        zm5 zm5Var = new zm5(context, 4);
        this.S = zm5Var;
        zm5Var.setAlpha(0.0f);
        zm5Var.setVisibility(4);
        addView(zm5Var, nqh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = gj7.w1(this.d.Q2).r4.a0.f();
        this.i0 = new pvf(this.d.Q2);
        yv7.f(this.d.Q2).b(this, yv7.y0);
        if (p) {
            yv7.e().b(this, yv7.r4);
            f82 f82Var = new f82(context, this.d.Q2, null, wieVar);
            this.R = f82Var;
            f82Var.H = true;
            f82Var.I = true;
            f82Var.setHorizontalPadding(nm.M(24.0f));
            addView(f82Var, nqh.e(-2, yv7.p2, 51));
        }
        i0();
    }

    private int getAnswersMaxCount() {
        return this.M ? getMessagesController().r4.N3.f() : getMessagesController().r4.X.f();
    }

    private int getCurrentAccount() {
        v22 v22Var = this.d;
        return v22Var != null ? v22Var.Q2 : b6f.w0;
    }

    private gj7 getMessagesController() {
        return gj7.w1(getCurrentAccount());
    }

    public static CharSequence n0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence q1 = nm.q1(charSequence);
        while (TextUtils.indexOf(q1, "\n\n\n") >= 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(q1, "\n\n\n") == 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return q1;
    }

    public static w51 v0(e eVar, int i, d8f d8fVar, ep1 ep1Var) {
        if (eVar == null) {
            return null;
        }
        w51 w51Var = new w51(eVar.getContext(), eVar, eVar.getResourceProvider(), ep1Var);
        w51Var.g3 = new a82(w51Var, d8fVar, eVar);
        w51Var.h3 = new b82(d8fVar, w51Var);
        w51Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        w51Var.X0(1, true);
        w51Var.Z(i);
        w51Var.y4 = new s72(d8fVar, (byte) 0);
        w51Var.b1 = new c82(w51Var, d8fVar, eVar);
        w51Var.c1 = new y11((Object) d8fVar, (Object) w51Var, (byte) 29);
        w51Var.v0();
        w51Var.u(true, false);
        w51Var.show();
        return w51Var;
    }

    public final void A0(int i, e8f e8fVar, int i2, int i3) {
        g16 I = g16.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(R.drawable.msg_replace, ki6.M0(2131745833, null), new r72(this, i, (byte) 1), false);
        I.b(R.drawable.msg_delete, ki6.M0(2131751521, null), new r72(this, i, (byte) 2), true);
        q2a q2aVar = new q2a(getContext(), this.c);
        I.p = new on1(q2aVar, (byte) 1);
        I.j0 = nm.M(185.0f);
        I.b0();
        q2aVar.e(I);
        Drawable drawable = (Drawable) e8fVar.a(q2aVar.s);
        in0 c = q2aVar.n.c(null, null, false);
        c.q(ksg.k(q2aVar.b));
        c.r(nm.M(8.0f));
        c.V.e = true;
        c.s(nm.M(16.0f));
        q2aVar.J = c;
        q2aVar.I = drawable;
        Point point = nm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - nm.M(8.0f), i5 - nm.M(8.0f), nm.M(8.0f) + i6, nm.M(8.0f) + i7);
        q2aVar.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) q2aVar.y.getLayoutParams()).gravity = 1;
        q2aVar.P = true;
        q2aVar.show();
    }

    @Override // j22
    public final void B() {
        this.d.D(true);
    }

    public final void B0() {
        wie wieVar = this.c;
        try {
            int u0 = aje.u0(aje.H6, wieVar);
            int u02 = aje.u0(aje.e7, wieVar);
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
            qje qjeVar = this.O;
            if (qjeVar != null) {
                for (int i = 0; i < qjeVar.getChildCount(); i++) {
                    View childAt = qjeVar.getChildAt(i);
                    if (childAt instanceof tfe) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
        q8f q8fVar = this.b1;
        q8fVar.b = -1;
        q8f q8fVar2 = this.c1;
        q8fVar2.b = -1;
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
            tub tubVar = ((yv1) this.d.n1).e;
            boolean z2 = pe2.T(tubVar) && !tubVar.megagroup;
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
                q8fVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                q8fVar2.b = i11 + 4;
                if (q8fVar2.a) {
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

    @Override // j22
    public final void D(float f) {
        this.d.D(true);
    }

    @Override // j22
    public final void I(boolean z) {
        f82 f82Var;
        if (z || (f82Var = this.R) == null || this.p1) {
            return;
        }
        f82Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // j22
    public final void J(int i) {
        int i2;
        if (i != 40) {
            return;
        }
        boolean z = this.M;
        int i3 = 0;
        int i4 = 1;
        v22 v22Var = this.d;
        CharSequence[] charSequenceArr = this.c0;
        if (z) {
            CharSequence[] charSequenceArr2 = {n0(this.f0)};
            int i5 = v22Var.Q2;
            ArrayList<TLRPC.MessageEntity> Z = sy6.e0(i5).Z(charSequenceArr2, true, true);
            CharSequence charSequence = charSequenceArr2[0];
            if (Z != null) {
                int size = Z.size();
                for (int i6 = 0; i6 < size; i6++) {
                    TLRPC.MessageEntity messageEntity = Z.get(i6);
                    if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                        messageEntity.length = charSequence.length() - messageEntity.offset;
                    }
                }
            }
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
            osc oscVar = new osc();
            tL_messageMediaToDo.todo = oscVar;
            boolean z2 = this.v0;
            oscVar.others_can_append = z2 && this.u0;
            oscVar.others_can_complete = z2;
            oscVar.title = new TLRPC.TL_textWithEntities();
            tL_messageMediaToDo.todo.title.text = charSequence.toString();
            tL_messageMediaToDo.todo.title.entities = Z;
            for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                if (!TextUtils.isEmpty(n0(charSequenceArr[i7]))) {
                    CharSequence[] charSequenceArr3 = {n0(charSequenceArr[i7])};
                    ArrayList<TLRPC.MessageEntity> Z2 = sy6.e0(i5).Z(charSequenceArr3, true, true);
                    CharSequence charSequence2 = charSequenceArr3[0];
                    if (Z2 != null) {
                        int size2 = Z2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            TLRPC.MessageEntity messageEntity2 = Z2.get(i8);
                            if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                            }
                        }
                    }
                    nsc nscVar = new nsc();
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    nscVar.title = tL_textWithEntities;
                    tL_textWithEntities.text = charSequence2.toString();
                    nscVar.title.entities = Z2;
                    nscVar.id = tL_messageMediaToDo.todo.list.size() + 1;
                    tL_messageMediaToDo.todo.list.add(nscVar);
                }
            }
            qk.X(i5, v22Var.k0(), v22Var.f0() + 1, new sh7(this, (yv1) v22Var.n1, tL_messageMediaToDo, (byte) 14));
            return;
        }
        boolean z3 = this.r0;
        qje qjeVar = this.O;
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
                    kg9 N = qjeVar.N(i10);
                    if (N != null) {
                        View view = N.a;
                        if (view instanceof lq8) {
                            lq8 lq8Var = (lq8) view;
                            if (lq8Var.getTop() > nm.M(40.0f)) {
                                f82 f82Var = this.R;
                                if (f82Var != null) {
                                    f82Var.f();
                                }
                                String M0 = ki6.M0(2131746719, null);
                                zm5 zm5Var = this.S;
                                zm5Var.setText(M0);
                                zm5Var.c(lq8Var.getCheckBox());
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
            up8 up8Var = this.C1;
            if (i11 >= length) {
                CharSequence[] charSequenceArr4 = {n0(this.f0)};
                int i12 = v22Var.Q2;
                ArrayList<TLRPC.MessageEntity> Z3 = sy6.e0(i12).Z(charSequenceArr4, true, true);
                CharSequence charSequence3 = charSequenceArr4[0];
                if (Z3 != null) {
                    int size3 = Z3.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        TLRPC.MessageEntity messageEntity3 = Z3.get(i13);
                        if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                            messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                        }
                    }
                }
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                vjc vjcVar = new vjc();
                tL_messageMediaPoll.poll = vjcVar;
                vjcVar.multiple_choice = this.q0;
                vjcVar.quiz = this.r0;
                vjcVar.public_voters = !this.p0;
                vjcVar.open_answers = this.l0;
                vjcVar.revoting_disabled = !this.j0;
                vjcVar.shuffle_answers = this.k0;
                vjcVar.subscribers_only = this.b1.a;
                if (this.c1.a) {
                    ArrayList arrayList = this.e1;
                    if (!arrayList.isEmpty()) {
                        ojc ojcVar = tL_messageMediaPoll.poll;
                        ojcVar.flags |= TLObject.FLAG_12;
                        ojcVar.countries_iso2.addAll(arrayList);
                    }
                }
                ojc ojcVar2 = tL_messageMediaPoll.poll;
                ojcVar2.creator = true;
                int i14 = this.m0;
                if (i14 != 0) {
                    ojcVar2.hide_results_until_close = this.o0;
                    ojcVar2.close_period = i14;
                    ojcVar2.flags |= 16;
                } else {
                    int i15 = this.n0;
                    if (i15 != 0) {
                        ojcVar2.hide_results_until_close = this.o0;
                        ojcVar2.close_date = i15;
                        ojcVar2.flags |= 32;
                    }
                }
                ojcVar2.question = new TLRPC.TL_textWithEntities();
                tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                tL_messageMediaPoll.poll.question.entities = Z3;
                ArrayList arrayList2 = new ArrayList(this.b0);
                int i16 = 0;
                while (i16 < charSequenceArr.length) {
                    if (TextUtils.isEmpty(n0(charSequenceArr[i16]))) {
                        up8Var.h(tL_messageMediaPoll.poll.answers.size());
                        i2 = i3;
                    } else {
                        CharSequence[] charSequenceArr5 = new CharSequence[i4];
                        charSequenceArr5[i3] = n0(charSequenceArr[i16]);
                        ArrayList<TLRPC.MessageEntity> Z4 = sy6.e0(i12).Z(charSequenceArr5, i4, i4);
                        CharSequence charSequence4 = charSequenceArr5[i3];
                        if (Z4 != null) {
                            int size4 = Z4.size();
                            int i17 = i3;
                            while (i17 < size4) {
                                TLRPC.MessageEntity messageEntity4 = Z4.get(i17);
                                int i18 = i3;
                                if (messageEntity4.offset + messageEntity4.length > charSequence4.length()) {
                                    messageEntity4.length = charSequence4.length() - messageEntity4.offset;
                                }
                                i17++;
                                i3 = i18;
                            }
                        }
                        i2 = i3;
                        TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        tL_pollAnswer.text = tL_textWithEntities2;
                        tL_textWithEntities2.text = charSequence4.toString();
                        tL_pollAnswer.text.entities = Z4;
                        byte[] bArr = new byte[1];
                        tL_pollAnswer.option = bArr;
                        bArr[i2] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                        if ((this.q0 || this.r0) && zArr[i16]) {
                            arrayList2.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                        }
                        tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                    }
                    i16++;
                    i3 = i2;
                    i4 = 1;
                }
                int i19 = i3;
                tL_messageMediaPoll.results = new sjc();
                CharSequence n0 = n0(this.h0);
                if (n0 != null) {
                    tL_messageMediaPoll.results.solution = n0.toString();
                    CharSequence[] charSequenceArr6 = new CharSequence[1];
                    charSequenceArr6[i19] = n0;
                    ArrayList<TLRPC.MessageEntity> Z5 = sy6.e0(i12).Z(charSequenceArr6, true, true);
                    if (Z5 != null && !Z5.isEmpty()) {
                        tL_messageMediaPoll.results.solution_entities = Z5;
                    }
                    if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                        tL_messageMediaPoll.results.flags |= 16;
                    }
                }
                qk.X(i12, v22Var.k0(), v22Var.f0() + 1, new bw0((Object) this, v22Var.n1, (Object) tL_messageMediaPoll, (Object) arrayList2, (byte) 6));
                return;
            }
            if (TextUtils.isEmpty(n0(charSequenceArr[i11])) && up8Var.b(i11) != null) {
                this.k1 = true;
                this.l1 = i11;
                qjeVar.E0(this.I0 + i11);
                return;
            }
            i11++;
        }
    }

    @Override // j22
    public final void L() {
        m82 m82Var = this.N;
        if (m82Var != null) {
            m82Var.f();
        }
        if (this.a0) {
            o0(false);
            f82 f82Var = this.R;
            if (f82Var != null) {
                f82Var.f();
            }
            lq8 lq8Var = this.v1;
            if (lq8Var != null) {
                lq8Var.setEmojiButtonVisibility(false);
                this.v1.getTextView().clearFocus();
                nm.x1(this.v1.getEditField());
            }
        }
    }

    @Override // j22
    public final void M(int i, int i2) {
        int M;
        boolean z = this.w1;
        v22 v22Var = this.d;
        if (z) {
            M = nm.M(52.0f);
            v22Var.M = false;
        } else {
            M = (v22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - nm.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            v22Var.M = (!this.w0 || v22Var.J || this.p1) ? false : true;
        }
        int i3 = M + v22Var.W.c;
        this.x0 = true;
        int i4 = this.g1;
        qje qjeVar = this.O;
        if (i4 != i3 || qjeVar.getPaddingBottom() != this.f) {
            this.g1 = i3;
            qjeVar.y1(0, 0, 0, this.f);
            qjeVar.setItemAnimator(null);
            this.N.g(0);
        }
        this.x0 = false;
    }

    @Override // yua
    public final void R(int i, boolean z) {
        boolean z2;
        boolean z3;
        g0();
        if (this.a0) {
            int M = nm.M(50.0f);
            v22 v22Var = this.d;
            if (i > M && this.t1 && !nm.E && !v22Var.m()) {
                if (z) {
                    this.s1 = i;
                    gj7.f1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    gj7.f1().edit().putInt("kbd_height", this.r1).commit();
                }
            }
            if (this.p1) {
                int i2 = z ? this.s1 : this.r1;
                if (this.w1) {
                    i2 += nm.M(120.0f);
                }
                int i3 = i2 + v22Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = v22Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    g0();
                    v22Var.B2.requestLayout();
                    boolean z4 = this.x1;
                    if (z4 != this.w1) {
                        e0(z4 ? -nm.M(120.0f) : nm.M(120.0f));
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
            lq8 lq8Var = this.v1;
            if (lq8Var != null) {
                z2 = lq8Var.getEditField().isFocused() && (v22Var.J || this.U) && i > 0;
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
                v22Var.B2.requestLayout();
            }
            if (this.t1 && this.V) {
                this.V = false;
                nm.r(this.j1);
            }
        }
    }

    @Override // j22
    public final void T(j22 j22Var) {
        v22 v22Var = this.d;
        try {
            v22Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(ki6.M0(2131743501, null));
        } else if (this.t0) {
            setHeaderTitle(ki6.M0(2131747898, null));
        } else {
            setHeaderTitle(ki6.M0(2131747899, null));
        }
        v22Var.D(true);
        this.Q.g1(0, 0);
    }

    @Override // j22
    public final void V() {
        this.O.E0(1);
    }

    @Override // j22
    public final boolean Z() {
        return false;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Rl));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.Ei));
        hashSet.add(Integer.valueOf(aje.B6));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.U6));
        hashSet.add(Integer.valueOf(aje.V6));
    }

    public final void d0() {
        f82 f82Var = this.R;
        if (f82Var != null) {
            f82Var.setDelegate(null);
            f82Var.f();
        }
        this.O.setItemAnimator(this.P);
        int i = this.e0;
        this.d0[i] = false;
        int i2 = i + 1;
        this.e0 = i2;
        int length = this.c0.length;
        m82 m82Var = this.N;
        if (i2 == length) {
            m82Var.s(this.J0);
        }
        m82Var.i(this.J0);
        C0();
        this.z0 = (this.I0 + this.e0) - 1;
        m82Var.g(this.K0);
        m82Var.g(this.P0);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j2d j2dVar;
        if (i != yv7.y0) {
            if (i == yv7.r4) {
                t54 t54Var = this.T;
                if (t54Var != null) {
                    t54Var.T.n1();
                }
                lq8 lq8Var = this.v1;
                if (lq8Var != null) {
                    int currentTextColor = lq8Var.getEditField().getCurrentTextColor();
                    this.v1.getEditField().setTextColor(-1);
                    this.v1.getEditField().setTextColor(currentTextColor);
                    return;
                }
                return;
            }
            return;
        }
        xo6 xo6Var = (xo6) objArr[0];
        for (Map.Entry entry : this.i0.b.entrySet()) {
            if (entry.getValue() != null && (j2dVar = (j2d) xo6Var.f(((j2d) entry.getValue()).id)) != null) {
                entry.setValue(j2dVar);
            }
        }
        up8 up8Var = this.C1;
        int size = up8Var.a.size();
        for (int i3 = 0; i3 < size; i3++) {
            lp8 lp8Var = (lp8) up8Var.a.get(i3);
            if (lp8Var instanceof qp8) {
                k0((qp8) lp8Var, true);
            }
        }
    }

    public final void e0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ao1(this, f, (byte) 3));
        ofFloat.addListener(new w72(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    public final void f0() {
        boolean z = (this.r0 || this.p0) ? false : true;
        if (!z) {
            this.l0 = false;
        }
        int i = this.R0;
        if (i < 0) {
            return;
        }
        kg9 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        jq8 jq8Var = (jq8) N.a;
        if (!z) {
            jq8Var.setChecked(false);
        }
        jq8Var.getCheckBox().a.a(!z, true);
    }

    public final void g0() {
        if (this.U && this.d.J) {
            this.U = false;
        }
    }

    @Override // j22
    public int getButtonsHideOffset() {
        return nm.M(70.0f);
    }

    @Override // j22
    public int getCurrentItemTop() {
        View childAt;
        qje qjeVar = this.O;
        if (qjeVar.getChildCount() <= 1 || (childAt = qjeVar.getChildAt(1)) == null) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View I = qjeVar.I(childAt);
        ue9 ue9Var = (ue9) (I == null ? null : qjeVar.W(I));
        int y = (((int) childAt.getY()) - this.d.W.c) - nm.M(20.0f);
        int i = (y <= 0 || ue9Var == null || ue9Var.b() != 1) ? 0 : y;
        if (y < 0 || ue9Var == null || ue9Var.b() != 1) {
            y = i;
        }
        return nm.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.q1;
    }

    @Override // j22
    public int getFirstOffset() {
        return nm.M(17.0f) + getListTopPadding();
    }

    @Override // j22
    public q22 getHeaderSpec() {
        q22 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override // j22
    public int getListTopPadding() {
        return this.g1;
    }

    @Override // j22
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override // j22
    public View getOwnEmojiPanelView() {
        return this.T;
    }

    @Override // j22
    public int getOwnEmojiSearchPadding() {
        if (this.T == null || !this.w1) {
            return 0;
        }
        return nm.M(120.0f);
    }

    @Override // j22
    public int getSheetTopMoveDelta() {
        return -nm.M(3.0f);
    }

    @Override // j22
    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        int i = aje.u5;
        qje qjeVar = this.O;
        arrayList.add(new eke(qjeVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(qjeVar, 16, new Class[]{g82.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.U6));
        int i2 = aje.j7;
        arrayList.add(new eke(qjeVar, 262144, new Class[]{zl5.class}, new String[]{"textView2"}, (Drawable[]) null, (dke) null, i2));
        int i3 = aje.g6;
        arrayList.add(new eke(qjeVar, TLObject.FLAG_23, new Class[]{lq8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(qjeVar, TLObject.FLAG_23, new Class[]{lq8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(qjeVar, 262144, new Class[]{lq8.class}, new String[]{"textView2"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(qjeVar, 0, new Class[]{lq8.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i3));
        int i4 = aje.e7;
        arrayList.add(new eke(qjeVar, 0, new Class[]{lq8.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i4));
        arrayList.add(new eke(qjeVar, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        int i5 = aje.H6;
        arrayList.add(new eke(qjeVar, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i5));
        arrayList.add(new eke(qjeVar, 32, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, i5));
        arrayList.add(new eke(qjeVar, 0, new Class[]{tfe.class}, new String[]{"imageView"}, (Drawable[]) null, (dke) null, i4));
        return arrayList;
    }

    public final boolean h0() {
        final byte b = 0;
        final byte b2 = 1;
        boolean z = TextUtils.isEmpty(n0(this.f0)) && TextUtils.isEmpty(n0(this.g0)) && TextUtils.isEmpty(n0(this.h0)) && this.C1.a.size() == 0;
        if (z) {
            for (int i = 0; i < this.e0 && (z = TextUtils.isEmpty(n0(this.c0[i]))); i++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.n1.getParentActivity());
            boolean z2 = this.M;
            String M0 = ki6.M0(z2 ? 2131752510 : 2131752516, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(z2 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(ki6.M0(2131747145, null), new re(this) { // from class: p72
                public final /* synthetic */ o82 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i2) {
                    byte b3 = b;
                    o82 o82Var = this.b;
                    switch (b3) {
                        case 0:
                            o82Var.d.dismiss();
                            break;
                        default:
                            o82Var.d.D0();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(ki6.M0(2131752532, null), new re(this) { // from class: p72
                public final /* synthetic */ o82 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i2) {
                    byte b3 = b2;
                    o82 o82Var = this.b;
                    switch (b3) {
                        case 0:
                            o82Var.d.dismiss();
                            break;
                        default:
                            o82Var.d.D0();
                            break;
                    }
                }
            });
            zeVar.setOnCancelListener(new vt0(this, (byte) 5));
            zeVar.R = new n1(this, (byte) 16);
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
            i2 = getMessagesController().r4.X2.f();
            i3 = getMessagesController().r4.Y2.f();
        } else {
            i2 = yv7.d4;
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
        if (TextUtils.isEmpty(this.h0) && TextUtils.isEmpty(this.f0) && TextUtils.isEmpty(this.g0) && !z5 && this.C1.a.size() <= 0) {
            this.w0 = true;
            z = true;
        } else {
            this.w0 = false;
            z = false;
        }
        v22 v22Var = this.d;
        if (z && !v22Var.J && !this.p1) {
            z3 = true;
        }
        v22Var.M = z3;
        this.m1 = z4;
        v22Var.D(true);
    }

    public final void j0(tfe tfeVar, boolean z) {
        if (this.n0 != 0) {
            tfeVar.q(ki6.M0(2131746694, null), ki6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            tfeVar.q(ki6.M0(2131746696, null), ki6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            tfeVar.q(ki6.M0(2131746694, null), null, z, false);
        }
    }

    public final void k0(qp8 qp8Var, boolean z) {
        TLRPC.Photo photo;
        String str = qp8Var.b;
        pvf pvfVar = this.i0;
        boolean containsKey = pvfVar.c.containsKey(str);
        j2d j2dVar = (j2d) pvfVar.b.get(qp8Var.b);
        fo0 fo0Var = qp8Var.s;
        ImageReceiver imageReceiver = qp8Var.a;
        qp8Var.r.a(containsKey || (j2dVar instanceof p2d), z);
        qp8Var.n = j2dVar;
        if (j2dVar == null || (photo = j2dVar.photo) == null) {
            fo0Var.a(false, z);
            imageReceiver.f();
        } else {
            TLRPC.PhotoSize y = og4.y(photo.sizes, 40, false, null, false);
            imageReceiver.X(yt5.f(og4.y(j2dVar.photo.sizes, nm.M(36.0f), false, y, true), j2dVar.photo), "48_48", yt5.f(y, j2dVar.photo), "48_48_b", null, 0L, null, j2dVar, 1);
            fo0Var.a(true, z);
        }
    }

    public final void l0() {
        if (this.w1) {
            this.T.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
            layoutParams.height -= nm.M(120.0f);
            this.T.setLayoutParams(layoutParams);
            this.q1 = layoutParams.height;
            this.x1 = this.w1;
            this.w1 = false;
            e0(-nm.M(120.0f));
        }
    }

    @Override // j22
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
    public final void m0(View view, lq8 lq8Var, boolean z) {
        int b;
        f82 f82Var;
        e eVar;
        if (view.getTag() == null) {
            view.setTag(1);
            qje qjeVar = this.O;
            kg9 J = qjeVar.J(lq8Var);
            if (J == null || (b = J.b()) == -1) {
                return;
            }
            int i = b - this.I0;
            up8 up8Var = this.C1;
            boolean z2 = up8Var.b(i) != null;
            v22 v22Var = this.d;
            if (z && z2 && (eVar = v22Var.n1) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, eVar.getParentActivity());
                String M0 = ki6.M0(!this.r0 ? 2131751327 : 2131751325, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(!this.r0 ? 2131751326 : 2131751324, null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new ag((Object) this, (Object) view, (Object) lq8Var, (byte) 25));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                zeVar.setOnCancelListener(new vt0(view, (byte) 4));
                zeVar.show();
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                    return;
                }
                return;
            }
            up8Var.h(i);
            qjeVar.setItemAnimator(this.P);
            m82 m82Var = this.N;
            m82Var.s(b);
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
                m82Var.i((this.I0 + charSequenceArr.length) - 1);
            }
            kg9 N = qjeVar.N(b - 1);
            EditTextBoldCursor textView2 = lq8Var.getTextView();
            if (N != null) {
                View view2 = N.a;
                if (view2 instanceof lq8) {
                    ((lq8) view2).getTextView().requestFocus();
                    textView2.clearFocus();
                    i0();
                    C0();
                    f82Var = this.R;
                    if (f82Var != null) {
                        f82Var.f();
                        f82Var.setDelegate(null);
                    }
                    m82Var.g(this.K0);
                    m82Var.g(this.P0);
                }
            }
            if (textView2.isFocused()) {
                v22Var.j(textView2);
                o0(true);
            } else if (this.w1) {
                o0(true);
            }
            textView2.clearFocus();
            i0();
            C0();
            f82Var = this.R;
            if (f82Var != null) {
            }
            m82Var.g(this.K0);
            m82Var.g(this.P0);
        }
    }

    @Override // j22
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
                t54 t54Var = this.T;
                t54Var.T.I0();
                t54Var.M.scrollTo(0, 0);
                t54Var.C(1);
                t54Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.y();
                }
                this.w1 = false;
                y0(0);
            }
            if (z) {
                t54 t54Var2 = this.T;
                if (t54Var2 == null || t54Var2.getVisibility() != 0) {
                    p0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                ofFloat.addUpdateListener(new t72(this, b));
                this.u1 = true;
                ofFloat.addListener(new w72(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(H1);
                ofFloat.start();
            }
        }
    }

    @Override // j22
    public final boolean p() {
        return this.m1;
    }

    public final void p0() {
        t54 t54Var;
        m02 emojiButton;
        if (!this.p1 && (t54Var = this.T) != null && t54Var.getVisibility() != 8) {
            lq8 lq8Var = this.v1;
            if (lq8Var != null && (emojiButton = lq8Var.getEmojiButton()) != null) {
                emojiButton.j(k02.e, false);
            }
            this.T.setVisibility(8);
        }
        int i = this.q1;
        this.q1 = 0;
        if (i != 0) {
            g0();
        }
    }

    @Override // j22
    public final boolean q() {
        t54 t54Var = this.T;
        return t54Var != null && t54Var.getVisibility() == 0;
    }

    public final void q0(lq8 lq8Var, boolean z) {
        if (this.a0 && z) {
            if (this.v1 == lq8Var && this.p1 && this.w1) {
                l0();
                this.p1 = false;
            }
            lq8 lq8Var2 = this.v1;
            this.v1 = lq8Var;
            lq8Var.setEmojiButtonVisibility(true);
            m02 emojiButton = lq8Var.getEmojiButton();
            k02 k02Var = k02.e;
            emojiButton.j(k02Var, false);
            qje qjeVar = this.O;
            View I = qjeVar.I(lq8Var);
            kg9 W = I == null ? null : qjeVar.W(I);
            f82 f82Var = this.R;
            if (f82Var != null) {
                f82Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof lq8) && f82Var.getDelegate() != view) {
                        f82Var.setDelegate((lq8) view);
                    }
                }
            }
            if (lq8Var2 == null || lq8Var2 == lq8Var) {
                return;
            }
            if (this.p1) {
                l0();
                o0(false);
                u0();
            }
            lq8Var2.setEmojiButtonVisibility(false);
            lq8Var2.getEmojiButton().j(k02Var, false);
        }
    }

    @Override // j22
    public final int r() {
        return 1;
    }

    public final void r0(lq8 lq8Var) {
        this.v1 = lq8Var;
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

    @Override // j22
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
        this.C1.b(i);
        this.z1 = v0(eVar, (i == -2 || i == -3) ? 74 : 41026, new q72(this, i, (byte) 0), new ep1(this, (byte) 29));
    }

    public void setDelegate(n82 n82Var) {
        this.y0 = n82Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(int i) {
        v22 v22Var;
        e eVar;
        up8 up8Var = this.C1;
        if (up8Var.b(i) == null) {
            s0(i);
            return;
        }
        lp8 b = up8Var.b(i);
        if (b == null || (v22Var = this.d) == null || (eVar = v22Var.n1) == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        byte b2 = 1;
        if (b instanceof pp8) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(((pp8) b).b);
            PhotoViewer.s0().U1(parentActivity, null, null);
            PhotoViewer.s0().p1(arrayList, 0, 14, false, new x72(this, i), null);
            return;
        }
        if (b instanceof vp8) {
            vp8 vp8Var = (vp8) b;
            my2.e().m(parentActivity);
            my2.e().l(new ne((Object) this, i, (byte) 4));
            my2 e = my2.e();
            TLRPC.Document document = vp8Var.b;
            e.j(document, null, "", null, null, xa7.S2(document) ? 2 : 0, false, vp8Var.c, this.c, yv7.d3);
            return;
        }
        if (b instanceof op8) {
            op8 op8Var = (op8) b;
            A0(i, new qp1(op8Var.d, nm.j0(op8Var.e, true, true) + " " + op8Var.f, (byte) 1), nm.M(240.0f), nm.M(60.0f));
            return;
        }
        if (b instanceof tp8) {
            tp8 tp8Var = (tp8) b;
            TLRPC.Document I0 = tp8Var.b.I0();
            A0(i, new q(xa7.C1(I0), xa7.A1(I0) + " - " + ki6.R((int) xa7.K0(I0)), tp8Var, b2), nm.M(240.0f), nm.M(60.0f));
            return;
        }
        if (b instanceof sp8) {
            A0(i, new x22((sp8) b, b2), nm.M(300.0f), (nm.M(300.0f) * 9) / 16);
        } else if (!(b instanceof qp8)) {
            s0(i);
        } else {
            qp8 qp8Var = (qp8) b;
            qk.d0(getContext(), this.c, qp8Var.b, qp8Var.n, new q72(this, i, (byte) 1), new r72(this, i, (byte) 0));
        }
    }

    public final void u0() {
        lq8 lq8Var = this.v1;
        v22 v22Var = this.d;
        if (lq8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = lq8Var.getEditField();
            editField.requestFocus();
            v22Var.v(editField);
        }
        y0(nm.D ? 0 : 2);
        if (nm.D || this.t1 || nm.E || v22Var.m()) {
            return;
        }
        this.V = true;
        o1 o1Var = this.j1;
        nm.r(o1Var);
        nm.i3(o1Var, 100L);
    }

    @Override // tie
    public final void updateColors() {
        try {
            this.y1.setColor(aje.u0(aje.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // j22
    public final void w() {
        this.W = true;
        v22 v22Var = this.d;
        v22Var.B2.r.remove(this);
        yv7.f(v22Var.Q2).n(this, yv7.y0);
        if (this.a0) {
            yv7.e().n(this, yv7.r4);
            t54 t54Var = this.T;
            if (t54Var != null) {
                v22Var.B2.removeView(t54Var);
            }
        }
    }

    public final void w0(int i, lp8 lp8Var) {
        int i2;
        up8 up8Var = this.C1;
        if (lp8Var != null) {
            up8Var.a.put(i, lp8Var);
        } else {
            up8Var.a.remove(i);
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
            kg9 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof lq8) {
                    ((lq8) view).e.a(lp8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (lp8Var instanceof qp8) {
            qp8 qp8Var = (qp8) lp8Var;
            String str = qp8Var.b;
            jg2 jg2Var = new jg2((Object) this, (Object) lp8Var, (byte) 11);
            pvf pvfVar = this.i0;
            HashMap hashMap = pvfVar.c;
            HashMap hashMap2 = pvfVar.b;
            byte b = 0;
            if (hashMap2.containsKey(str)) {
                jg2Var.a((j2d) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(jg2Var);
                if (!containsKey) {
                    r0e r0eVar = new r0e();
                    r0eVar.message = str;
                    ConnectionsManager.getInstance(pvfVar.a).sendRequestTyped(r0eVar, new lc(b), new yf7(pvfVar, str, (byte) 23));
                }
            }
            k0(qp8Var, false);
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
        if (!(view instanceof lq8)) {
            return;
        }
        lq8 lq8Var = (lq8) view;
        if (i == this.C0) {
            Editable editable = this.g0;
            length = editable != null ? editable.length() : 0;
            f = this.h1;
        } else {
            int i3 = this.B0;
            boolean z = this.M;
            if (i == i3) {
                f = z ? getMessagesController().r4.X2.f() : yv7.d4;
                Editable editable2 = this.f0;
                if (editable2 != null) {
                    length = editable2.length();
                }
                length = 0;
            } else {
                if (i == this.E0) {
                    Editable editable3 = this.h0;
                    int length2 = editable3 != null ? editable3.length() : 0;
                    f = yv7.d3;
                    i2 = 200 - length2;
                    f2 = f;
                    if (i2 <= f2 - (0.7f * f2)) {
                        lq8Var.setText2("");
                        return;
                    }
                    lq8Var.setText2(String.format("%d", Integer.valueOf(i2)));
                    hua textView2 = lq8Var.getTextView2();
                    int i4 = i2 < 0 ? aje.j7 : aje.u6;
                    cke.W(textView2, i4, this.c);
                    textView2.setTag(Integer.valueOf(i4));
                    return;
                }
                int i5 = this.I0;
                if (i < i5 || i >= this.e0 + i5) {
                    return;
                }
                int i6 = i - i5;
                f = z ? getMessagesController().r4.Y2.f() : 100;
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
        m02 emojiButton;
        lq8 lq8Var;
        if (this.a0) {
            byte b = 1;
            v22 v22Var = this.d;
            if (i != 1) {
                lq8 lq8Var2 = this.v1;
                emojiButton = lq8Var2 != null ? lq8Var2.getEmojiButton() : null;
                if (emojiButton != null) {
                    emojiButton.j(k02.e, true);
                }
                t54 t54Var = this.T;
                if (t54Var != null) {
                    this.p1 = false;
                    this.w1 = false;
                    if (nm.D || nm.E) {
                        t54Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.q1 = 0;
                }
                g0();
                v22Var.B2.requestLayout();
                return;
            }
            t54 t54Var2 = this.T;
            boolean z = t54Var2 != null && t54Var2.getVisibility() == 0;
            t54 t54Var3 = this.T;
            if (t54Var3 != null && t54Var3.g1 != b6f.w0) {
                v22Var.B2.removeView(t54Var3);
                this.T = null;
                t54Var3 = null;
            }
            if (t54Var3 == null) {
                t54 t54Var4 = new t54(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                this.T = t54Var4;
                t54Var4.c = 3;
                t54Var4.A0 = false;
                t54Var4.z2 = false;
                t54Var4.setShouldDrawBackground(false);
                t54 t54Var5 = this.T;
                t54Var5.Y0 = false;
                t54Var5.setVisibility(8);
                if (v22Var.m()) {
                    this.T.setForseMultiwindowLayout(true);
                }
                this.T.setDelegate(new v72(this));
                v22Var.B2.addView(this.T);
                this.T.setBottomInset(v22Var.W.e);
            }
            this.T.setVisibility(0);
            this.p1 = true;
            t54 t54Var6 = this.T;
            if (this.r1 <= 0) {
                if (v22Var.m()) {
                    this.r1 = nm.M(150.0f);
                } else {
                    this.r1 = gj7.f1().getInt("kbd_height", nm.M(200.0f));
                }
            }
            if (this.s1 <= 0) {
                if (v22Var.m()) {
                    this.s1 = nm.M(150.0f);
                } else {
                    this.s1 = gj7.f1().getInt("kbd_height_land3", nm.M(200.0f));
                }
            }
            int i2 = v22Var.o() ? this.s1 : this.r1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t54Var6.getLayoutParams();
            layoutParams.height = v22Var.W.e + i2;
            t54Var6.setLayoutParams(layoutParams);
            if (!nm.E && !v22Var.m() && (lq8Var = this.v1) != null) {
                v22Var.j(lq8Var.getEditField());
            }
            this.q1 = i2;
            g0();
            v22Var.B2.requestLayout();
            lq8 lq8Var3 = this.v1;
            emojiButton = lq8Var3 != null ? lq8Var3.getEmojiButton() : null;
            if (emojiButton != null) {
                emojiButton.j(k02.d, true);
            }
            if (z || this.t1) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
            ofFloat.addUpdateListener(new t72(this, b));
            ofFloat.addListener(new w72(this, b));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(H1);
            ofFloat.start();
        }
    }

    @Override // j22
    public final boolean z() {
        return h0();
    }

    public final void z0(int i) {
        kg9 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof lq8) {
                lq8 lq8Var = (lq8) view;
                if (lq8Var.getTop() > nm.M(40.0f)) {
                    f82 f82Var = this.R;
                    if (f82Var != null) {
                        f82Var.f();
                    }
                    String M0 = ki6.M0(2131746746, null);
                    zm5 zm5Var = this.S;
                    zm5Var.setText(M0);
                    zm5Var.c(lq8Var.getCheckBox());
                    ImageView imageView = zm5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + nm.M(48.0f));
                    zm5Var.setTranslationY(zm5Var.getTranslationY() + nm.M(10.0f));
                }
            }
        }
    }
}
