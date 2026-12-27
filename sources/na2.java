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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class na2 extends g42 implements ypd, b5b, m28 {
    public static final c93 H1 = xe2.V;
    public boolean A0;
    public df A1;
    public int B0;
    public int B1;
    public int C0;
    public final ex8 C1;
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
    public final la2 N;
    public int N0;
    public final vqd O;
    public int O0;
    public final ca2 P;
    public int P0;
    public final u52 Q;
    public int Q0;
    public final ea2 R;
    public int R0;
    public final ms5 S;
    public int S0;
    public i94 T;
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
    public final rge b1;
    public final CharSequence[] c0;
    public final rge c1;
    public final boolean[] d0;
    public final rge[] d1;
    public int e0;
    public final ArrayList e1;
    public Editable f0;
    public int f1;
    public Editable g0;
    public int g1;
    public Editable h0;
    public final int h1;
    public final q3f i0;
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
    public vx8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public ma2 y0;
    public final Paint y1;
    public int z0;
    public y61 z1;

    public na2(s42 s42Var, Context context, boolean z, bqd bqdVar, Boolean bool) {
        super(s42Var, bqdVar, context);
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        rge rgeVar = new rge(this);
        this.b1 = rgeVar;
        rge rgeVar2 = new rge(this);
        this.c1 = rgeVar2;
        byte b = 0;
        this.d1 = new rge[]{rgeVar, rgeVar2};
        ArrayList arrayList = new ArrayList();
        this.e1 = arrayList;
        this.i1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.j1 = new o1(this, (byte) 19);
        this.k1 = false;
        this.l1 = -1;
        this.w1 = false;
        this.x1 = false;
        Paint paint = new Paint(1);
        this.y1 = paint;
        this.C1 = new ex8();
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = aee.h(k5.a(this.d.Q2).a).p();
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
        paint.setColor(fqd.u0(fqd.Ql, this.c));
        this.d.B2.r.add(this);
        la2 la2Var = new la2(this, context, b);
        this.N = la2Var;
        byte b2 = 3;
        vqd vqdVar = new vqd(context, null, b2);
        this.O = vqdVar;
        setBlur3Capture(vqdVar);
        this.r = true;
        this.n = true;
        ca2 ca2Var = new ca2(this);
        this.P = ca2Var;
        vqdVar.setItemAnimator(ca2Var);
        arrayList.clear();
        ca2Var.m = false;
        ca2Var.C = false;
        ca2Var.o(c93.h);
        ca2Var.n(350L);
        vqdVar.setClipToPadding(false);
        vqdVar.setVerticalScrollBarEnabled(false);
        vqdVar.setSections(true);
        u52 u52Var = new u52(this, an.M(65.0f) + this.d.W.c, vqdVar, b2);
        this.Q = u52Var;
        vqdVar.setLayoutManager(u52Var);
        u52Var.O = true;
        new c76(new i40(this, b2)).h(vqdVar);
        addView(vqdVar, hyg.e(-1, -1, 51));
        vqdVar.setPreserveFocusAfterLayout(true);
        vqdVar.setAdapter(la2Var);
        vqdVar.setOnItemClickListener(new t92(this, bqdVar, s42Var, context));
        vqdVar.setOnScrollListener(new x(this, (byte) 23));
        ms5 ms5Var = new ms5(context, 4);
        this.S = ms5Var;
        ms5Var.setAlpha(0.0f);
        ms5Var.setVisibility(4);
        addView(ms5Var, hyg.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = wp7.w1(this.d.Q2).r4.a0.f();
        this.i0 = new q3f(this.d.Q2);
        q28.f(this.d.Q2).b(this, q28.y0);
        if (p) {
            q28.e().b(this, q28.r4);
            ea2 ea2Var = new ea2(context, this.d.Q2, null, bqdVar);
            this.R = ea2Var;
            ea2Var.H = true;
            ea2Var.I = true;
            ea2Var.setHorizontalPadding(an.M(24.0f));
            addView(ea2Var, hyg.e(-2, q28.p2, 51));
        }
        i0();
    }

    private int getAnswersMaxCount() {
        return this.M ? getMessagesController().r4.N3.f() : getMessagesController().r4.X.f();
    }

    private int getCurrentAccount() {
        s42 s42Var = this.d;
        return s42Var != null ? s42Var.Q2 : aee.w0;
    }

    private wp7 getMessagesController() {
        return wp7.w1(getCurrentAccount());
    }

    public static CharSequence n0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence q1 = an.q1(charSequence);
        while (TextUtils.indexOf(q1, "\n\n\n") >= 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(q1, "\n\n\n") == 0) {
            q1 = TextUtils.replace(q1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return q1;
    }

    public static y61 v0(e eVar, int i, ege egeVar, sq1 sq1Var) {
        if (eVar == null) {
            return null;
        }
        y61 y61Var = new y61(eVar.getContext(), eVar, eVar.getResourceProvider(), sq1Var);
        y61Var.g3 = new z92(y61Var, egeVar, eVar);
        y61Var.h3 = new aa2(egeVar, y61Var);
        y61Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        y61Var.X0(1, true);
        y61Var.Z(i);
        y61Var.y4 = new r92(egeVar, (byte) 0);
        y61Var.b1 = new ba2(y61Var, egeVar, eVar);
        y61Var.c1 = new z21((Object) egeVar, (Object) y61Var, (byte) 29);
        y61Var.v0();
        y61Var.u(true, false);
        y61Var.show();
        return y61Var;
    }

    public final void A0(int i, fge fgeVar, int i2, int i3) {
        w66 I = w66.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(R.drawable.msg_replace, oo6.M0(2131745833, null), new q92(this, i, (byte) 1), false);
        I.b(R.drawable.msg_delete, oo6.M0(2131751521, null), new q92(this, i, (byte) 2), true);
        jba jbaVar = new jba(getContext(), this.c);
        I.p = new yo1(jbaVar, (byte) 1);
        I.j0 = an.M(185.0f);
        I.b0();
        jbaVar.e(I);
        Drawable drawable = (Drawable) fgeVar.a(jbaVar.s);
        eo0 c = jbaVar.n.c(null, null, false);
        c.q(d0g.k(jbaVar.b));
        c.r(an.M(8.0f));
        c.V.e = true;
        c.s(an.M(16.0f));
        jbaVar.J = c;
        jbaVar.I = drawable;
        Point point = an.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - an.M(8.0f), i5 - an.M(8.0f), an.M(8.0f) + i6, an.M(8.0f) + i7);
        jbaVar.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) jbaVar.y.getLayoutParams()).gravity = 1;
        jbaVar.P = true;
        jbaVar.show();
    }

    @Override // g42
    public final void B() {
        this.d.D(true);
    }

    public final void B0() {
        bqd bqdVar = this.c;
        try {
            int u0 = fqd.u0(fqd.H6, bqdVar);
            int u02 = fqd.u0(fqd.e7, bqdVar);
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
            vqd vqdVar = this.O;
            if (vqdVar != null) {
                for (int i = 0; i < vqdVar.getChildCount(); i++) {
                    View childAt = vqdVar.getChildAt(i);
                    if (childAt instanceof ymd) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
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
        rge rgeVar = this.b1;
        rgeVar.b = -1;
        rge rgeVar2 = this.c1;
        rgeVar2.b = -1;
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
            TLRPC.Chat chat = ((qx1) this.d.n1).e;
            boolean z2 = xg2.T(chat) && !chat.megagroup;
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
                rgeVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                rgeVar2.b = i11 + 4;
                if (rgeVar2.a) {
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

    @Override // g42
    public final void D(float f) {
        this.d.D(true);
    }

    @Override // g42
    public final void H(boolean z) {
        ea2 ea2Var;
        if (z || (ea2Var = this.R) == null || this.p1) {
            return;
        }
        ea2Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // g42
    public final void I(int i) {
        int i2;
        if (i != 40) {
            return;
        }
        boolean z = this.M;
        int i3 = 0;
        int i4 = 1;
        s42 s42Var = this.d;
        CharSequence[] charSequenceArr = this.c0;
        if (z) {
            CharSequence[] charSequenceArr2 = {n0(this.f0)};
            int i5 = s42Var.Q2;
            ArrayList<TLRPC.MessageEntity> Z = c57.e0(i5).Z(charSequenceArr2, true, true);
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
            j8c j8cVar = new j8c();
            tL_messageMediaToDo.todo = j8cVar;
            boolean z2 = this.v0;
            j8cVar.others_can_append = z2 && this.u0;
            j8cVar.others_can_complete = z2;
            j8cVar.title = new TLRPC.TL_textWithEntities();
            tL_messageMediaToDo.todo.title.text = charSequence.toString();
            tL_messageMediaToDo.todo.title.entities = Z;
            for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                if (!TextUtils.isEmpty(n0(charSequenceArr[i7]))) {
                    CharSequence[] charSequenceArr3 = {n0(charSequenceArr[i7])};
                    ArrayList<TLRPC.MessageEntity> Z2 = c57.e0(i5).Z(charSequenceArr3, true, true);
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
                    i8c i8cVar = new i8c();
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    i8cVar.title = tL_textWithEntities;
                    tL_textWithEntities.text = charSequence2.toString();
                    i8cVar.title.entities = Z2;
                    i8cVar.id = tL_messageMediaToDo.todo.list.size() + 1;
                    tL_messageMediaToDo.todo.list.add(i8cVar);
                }
            }
            dl.X(i5, s42Var.k0(), s42Var.f0() + 1, new ho7(this, (qx1) s42Var.n1, tL_messageMediaToDo, (byte) 14));
            return;
        }
        boolean z3 = this.r0;
        vqd vqdVar = this.O;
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
                    qo9 N = vqdVar.N(i10);
                    if (N != null) {
                        View view = N.a;
                        if (view instanceof vx8) {
                            vx8 vx8Var = (vx8) view;
                            if (vx8Var.getTop() > an.M(40.0f)) {
                                ea2 ea2Var = this.R;
                                if (ea2Var != null) {
                                    ea2Var.f();
                                }
                                String M0 = oo6.M0(2131746719, null);
                                ms5 ms5Var = this.S;
                                ms5Var.setText(M0);
                                ms5Var.c(vx8Var.getCheckBox());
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
            ex8 ex8Var = this.C1;
            if (i11 >= length) {
                CharSequence[] charSequenceArr4 = {n0(this.f0)};
                int i12 = s42Var.Q2;
                ArrayList<TLRPC.MessageEntity> Z3 = c57.e0(i12).Z(charSequenceArr4, true, true);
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
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_messageMediaPoll.poll = tL_poll;
                tL_poll.multiple_choice = this.q0;
                tL_poll.quiz = this.r0;
                tL_poll.public_voters = !this.p0;
                tL_poll.open_answers = this.l0;
                tL_poll.revoting_disabled = !this.j0;
                tL_poll.shuffle_answers = this.k0;
                tL_poll.subscribers_only = this.b1.a;
                if (this.c1.a) {
                    ArrayList arrayList = this.e1;
                    if (!arrayList.isEmpty()) {
                        TLRPC.Poll poll = tL_messageMediaPoll.poll;
                        poll.flags |= TLObject.FLAG_12;
                        poll.countries_iso2.addAll(arrayList);
                    }
                }
                TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                poll2.creator = true;
                int i14 = this.m0;
                if (i14 != 0) {
                    poll2.hide_results_until_close = this.o0;
                    poll2.close_period = i14;
                    poll2.flags |= 16;
                } else {
                    int i15 = this.n0;
                    if (i15 != 0) {
                        poll2.hide_results_until_close = this.o0;
                        poll2.close_date = i15;
                        poll2.flags |= 32;
                    }
                }
                poll2.question = new TLRPC.TL_textWithEntities();
                tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                tL_messageMediaPoll.poll.question.entities = Z3;
                ArrayList arrayList2 = new ArrayList(this.b0);
                int i16 = 0;
                while (i16 < charSequenceArr.length) {
                    if (TextUtils.isEmpty(n0(charSequenceArr[i16]))) {
                        ex8Var.h(tL_messageMediaPoll.poll.answers.size());
                        i2 = i3;
                    } else {
                        CharSequence[] charSequenceArr5 = new CharSequence[i4];
                        charSequenceArr5[i3] = n0(charSequenceArr[i16]);
                        ArrayList<TLRPC.MessageEntity> Z4 = c57.e0(i12).Z(charSequenceArr5, i4, i4);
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
                tL_messageMediaPoll.results = new TLRPC.TL_pollResults();
                CharSequence n0 = n0(this.h0);
                if (n0 != null) {
                    tL_messageMediaPoll.results.solution = n0.toString();
                    CharSequence[] charSequenceArr6 = new CharSequence[1];
                    charSequenceArr6[i19] = n0;
                    ArrayList<TLRPC.MessageEntity> Z5 = c57.e0(i12).Z(charSequenceArr6, true, true);
                    if (Z5 != null && !Z5.isEmpty()) {
                        tL_messageMediaPoll.results.solution_entities = Z5;
                    }
                    if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                        tL_messageMediaPoll.results.flags |= 16;
                    }
                }
                dl.X(i12, s42Var.k0(), s42Var.f0() + 1, new bx0((Object) this, s42Var.n1, (Object) tL_messageMediaPoll, (Object) arrayList2, (byte) 6));
                return;
            }
            if (TextUtils.isEmpty(n0(charSequenceArr[i11])) && ex8Var.b(i11) != null) {
                this.k1 = true;
                this.l1 = i11;
                vqdVar.E0(this.I0 + i11);
                return;
            }
            i11++;
        }
    }

    @Override // g42
    public final void K() {
        la2 la2Var = this.N;
        if (la2Var != null) {
            la2Var.f();
        }
        if (this.a0) {
            o0(false);
            ea2 ea2Var = this.R;
            if (ea2Var != null) {
                ea2Var.f();
            }
            vx8 vx8Var = this.v1;
            if (vx8Var != null) {
                vx8Var.setEmojiButtonVisibility(false);
                this.v1.getTextView().clearFocus();
                an.x1(this.v1.getEditField());
            }
        }
    }

    @Override // g42
    public final void L(int i, int i2) {
        int M;
        boolean z = this.w1;
        s42 s42Var = this.d;
        if (z) {
            M = an.M(52.0f);
            s42Var.M = false;
        } else {
            M = (s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - an.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            s42Var.M = (!this.w0 || s42Var.J || this.p1) ? false : true;
        }
        int i3 = M + s42Var.W.c;
        this.x0 = true;
        int i4 = this.g1;
        vqd vqdVar = this.O;
        if (i4 != i3 || vqdVar.getPaddingBottom() != this.f) {
            this.g1 = i3;
            vqdVar.y1(0, 0, 0, this.f);
            vqdVar.setItemAnimator(null);
            this.N.g(0);
        }
        this.x0 = false;
    }

    @Override // b5b
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        g0();
        if (this.a0) {
            int M = an.M(50.0f);
            s42 s42Var = this.d;
            if (i > M && this.t1 && !an.E && !s42Var.m()) {
                if (z) {
                    this.s1 = i;
                    wp7.f1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    wp7.f1().edit().putInt("kbd_height", this.r1).commit();
                }
            }
            if (this.p1) {
                int i2 = z ? this.s1 : this.r1;
                if (this.w1) {
                    i2 += an.M(120.0f);
                }
                int i3 = i2 + s42Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = s42Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    g0();
                    s42Var.B2.requestLayout();
                    boolean z4 = this.x1;
                    if (z4 != this.w1) {
                        d0(z4 ? -an.M(120.0f) : an.M(120.0f));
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
            vx8 vx8Var = this.v1;
            if (vx8Var != null) {
                z2 = vx8Var.getEditField().isFocused() && (s42Var.J || this.U) && i > 0;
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
                s42Var.B2.requestLayout();
            }
            if (this.t1 && this.V) {
                this.V = false;
                an.r(this.j1);
            }
        }
    }

    @Override // g42
    public final void T(g42 g42Var) {
        s42 s42Var = this.d;
        try {
            s42Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(oo6.M0(2131743501, null));
        } else if (this.t0) {
            setHeaderTitle(oo6.M0(2131747898, null));
        } else {
            setHeaderTitle(oo6.M0(2131747899, null));
        }
        s42Var.D(true);
        this.Q.g1(0, 0);
    }

    @Override // g42
    public final void V() {
        this.O.E0(1);
    }

    @Override // g42
    public final boolean Z() {
        return false;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.Rl));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.Ei));
        hashSet.add(Integer.valueOf(fqd.B6));
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.U6));
        hashSet.add(Integer.valueOf(fqd.V6));
    }

    public final void c0() {
        ea2 ea2Var = this.R;
        if (ea2Var != null) {
            ea2Var.setDelegate(null);
            ea2Var.f();
        }
        this.O.setItemAnimator(this.P);
        int i = this.e0;
        this.d0[i] = false;
        int i2 = i + 1;
        this.e0 = i2;
        int length = this.c0.length;
        la2 la2Var = this.N;
        if (i2 == length) {
            la2Var.s(this.J0);
        }
        la2Var.i(this.J0);
        C0();
        this.z0 = (this.I0 + this.e0) - 1;
        la2Var.g(this.K0);
        la2Var.g(this.P0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new kp1(this, f, (byte) 3));
        ofFloat.addListener(new v92(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i != q28.y0) {
            if (i == q28.r4) {
                i94 i94Var = this.T;
                if (i94Var != null) {
                    i94Var.T.n1();
                }
                vx8 vx8Var = this.v1;
                if (vx8Var != null) {
                    int currentTextColor = vx8Var.getEditField().getCurrentTextColor();
                    this.v1.getEditField().setTextColor(-1);
                    this.v1.getEditField().setTextColor(currentTextColor);
                    return;
                }
                return;
            }
            return;
        }
        dv6 dv6Var = (dv6) objArr[0];
        for (Map.Entry entry : this.i0.b.entrySet()) {
            if (entry.getValue() != null && (webPage = (TLRPC.WebPage) dv6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                entry.setValue(webPage);
            }
        }
        ex8 ex8Var = this.C1;
        int size = ex8Var.a.size();
        for (int i3 = 0; i3 < size; i3++) {
            vw8 vw8Var = (vw8) ex8Var.a.get(i3);
            if (vw8Var instanceof ax8) {
                k0((ax8) vw8Var, true);
            }
        }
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
        qo9 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        tx8 tx8Var = (tx8) N.a;
        if (!z) {
            tx8Var.setChecked(false);
        }
        tx8Var.getCheckBox().a.a(!z, true);
    }

    public final void g0() {
        if (this.U && this.d.J) {
            this.U = false;
        }
    }

    @Override // g42
    public int getButtonsHideOffset() {
        return an.M(70.0f);
    }

    @Override // g42
    public int getCurrentItemTop() {
        View childAt;
        vqd vqdVar = this.O;
        if (vqdVar.getChildCount() <= 1 || (childAt = vqdVar.getChildAt(1)) == null) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View I = vqdVar.I(childAt);
        zm9 zm9Var = (zm9) (I == null ? null : vqdVar.W(I));
        int y = (((int) childAt.getY()) - this.d.W.c) - an.M(20.0f);
        int i = (y <= 0 || zm9Var == null || zm9Var.b() != 1) ? 0 : y;
        if (y < 0 || zm9Var == null || zm9Var.b() != 1) {
            y = i;
        }
        return an.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.q1;
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(17.0f) + getListTopPadding();
    }

    @Override // g42
    public n42 getHeaderSpec() {
        n42 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override // g42
    public int getListTopPadding() {
        return this.g1;
    }

    @Override // g42
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override // g42
    public View getOwnEmojiPanelView() {
        return this.T;
    }

    @Override // g42
    public int getOwnEmojiSearchPadding() {
        if (this.T == null || !this.w1) {
            return 0;
        }
        return an.M(120.0f);
    }

    @Override // g42
    public int getSheetTopMoveDelta() {
        return -an.M(3.0f);
    }

    @Override // g42
    public ArrayList<jrd> getThemeDescriptions() {
        ArrayList<jrd> arrayList = new ArrayList<>();
        int i = fqd.u5;
        vqd vqdVar = this.O;
        arrayList.add(new jrd(vqdVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(vqdVar, 16, new Class[]{fa2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.U6));
        int i2 = fqd.j7;
        arrayList.add(new jrd(vqdVar, 262144, new Class[]{mr5.class}, new String[]{"textView2"}, (Drawable[]) null, (ird) null, i2));
        int i3 = fqd.g6;
        arrayList.add(new jrd(vqdVar, TLObject.FLAG_23, new Class[]{vx8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(vqdVar, TLObject.FLAG_23, new Class[]{vx8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(vqdVar, 262144, new Class[]{vx8.class}, new String[]{"textView2"}, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(vqdVar, 0, new Class[]{vx8.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i3));
        int i4 = fqd.e7;
        arrayList.add(new jrd(vqdVar, 0, new Class[]{vx8.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i4));
        arrayList.add(new jrd(vqdVar, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.G6));
        int i5 = fqd.H6;
        arrayList.add(new jrd(vqdVar, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i5));
        arrayList.add(new jrd(vqdVar, 32, new Class[]{ymd.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, i5));
        arrayList.add(new jrd(vqdVar, 0, new Class[]{ymd.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, i4));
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
            String M0 = oo6.M0(z2 ? 2131752510 : 2131752516, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(z2 ? 2131752511 : 2131752517, null);
            alertDialog$Builder.j(oo6.M0(2131747145, null), new ve(this) { // from class: o92
                public final /* synthetic */ na2 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i2) {
                    byte b3 = b;
                    na2 na2Var = this.b;
                    switch (b3) {
                        case 0:
                            na2Var.d.dismiss();
                            break;
                        default:
                            na2Var.d.D0();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(oo6.M0(2131752532, null), new ve(this) { // from class: o92
                public final /* synthetic */ na2 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i2) {
                    byte b3 = b2;
                    na2 na2Var = this.b;
                    switch (b3) {
                        case 0:
                            na2Var.d.dismiss();
                            break;
                        default:
                            na2Var.d.D0();
                            break;
                    }
                }
            });
            dfVar.setOnCancelListener(new tu0(this, (byte) 5));
            dfVar.R = new n1(this, (byte) 16);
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
            i2 = q28.d4;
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
        s42 s42Var = this.d;
        if (z && !s42Var.J && !this.p1) {
            z3 = true;
        }
        s42Var.M = z3;
        this.m1 = z4;
        s42Var.D(true);
    }

    public final void j0(ymd ymdVar, boolean z) {
        if (this.n0 != 0) {
            ymdVar.q(oo6.M0(2131746694, null), oo6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            ymdVar.q(oo6.M0(2131746696, null), oo6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            ymdVar.q(oo6.M0(2131746694, null), null, z, false);
        }
    }

    public final void k0(ax8 ax8Var, boolean z) {
        TLRPC.Photo photo;
        String str = ax8Var.b;
        q3f q3fVar = this.i0;
        boolean containsKey = q3fVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) q3fVar.b.get(ax8Var.b);
        bp0 bp0Var = ax8Var.s;
        ImageReceiver imageReceiver = ax8Var.a;
        ax8Var.r.a(containsKey || (webPage instanceof TLRPC.TL_webPagePending), z);
        ax8Var.n = webPage;
        if (webPage == null || (photo = webPage.photo) == null) {
            bp0Var.a(false, z);
            imageReceiver.f();
        } else {
            TLRPC.PhotoSize y = gk4.y(photo.sizes, 40, false, null, false);
            imageReceiver.Y(mz5.f(gk4.y(webPage.photo.sizes, an.M(36.0f), false, y, true), webPage.photo), "48_48", mz5.f(y, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            bp0Var.a(true, z);
        }
    }

    public final void l0() {
        if (this.w1) {
            this.T.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
            layoutParams.height -= an.M(120.0f);
            this.T.setLayoutParams(layoutParams);
            this.q1 = layoutParams.height;
            this.x1 = this.w1;
            this.w1 = false;
            d0(-an.M(120.0f));
        }
    }

    @Override // g42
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
    public final void m0(View view, vx8 vx8Var, boolean z) {
        int b;
        ea2 ea2Var;
        e eVar;
        if (view.getTag() == null) {
            view.setTag(1);
            vqd vqdVar = this.O;
            qo9 J = vqdVar.J(vx8Var);
            if (J == null || (b = J.b()) == -1) {
                return;
            }
            int i = b - this.I0;
            ex8 ex8Var = this.C1;
            boolean z2 = ex8Var.b(i) != null;
            s42 s42Var = this.d;
            if (z && z2 && (eVar = s42Var.n1) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, eVar.getParentActivity());
                String M0 = oo6.M0(!this.r0 ? 2131751327 : 2131751325, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(!this.r0 ? 2131751326 : 2131751324, null);
                alertDialog$Builder.j(oo6.M0(2131751521, null), new dg((Object) this, (Object) view, (Object) vx8Var, (byte) 25));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                dfVar.setOnCancelListener(new tu0(view, (byte) 4));
                dfVar.show();
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, null);
                    return;
                }
                return;
            }
            ex8Var.h(i);
            vqdVar.setItemAnimator(this.P);
            la2 la2Var = this.N;
            la2Var.s(b);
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
                la2Var.i((this.I0 + charSequenceArr.length) - 1);
            }
            qo9 N = vqdVar.N(b - 1);
            EditTextBoldCursor textView2 = vx8Var.getTextView();
            if (N != null) {
                View view2 = N.a;
                if (view2 instanceof vx8) {
                    ((vx8) view2).getTextView().requestFocus();
                    textView2.clearFocus();
                    i0();
                    C0();
                    ea2Var = this.R;
                    if (ea2Var != null) {
                        ea2Var.f();
                        ea2Var.setDelegate(null);
                    }
                    la2Var.g(this.K0);
                    la2Var.g(this.P0);
                }
            }
            if (textView2.isFocused()) {
                s42Var.j(textView2);
                o0(true);
            } else if (this.w1) {
                o0(true);
            }
            textView2.clearFocus();
            i0();
            C0();
            ea2Var = this.R;
            if (ea2Var != null) {
            }
            la2Var.g(this.K0);
            la2Var.g(this.P0);
        }
    }

    @Override // g42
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
                i94 i94Var = this.T;
                i94Var.T.I0();
                i94Var.M.scrollTo(0, 0);
                i94Var.C(1);
                i94Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.y();
                }
                this.w1 = false;
                y0(0);
            }
            if (z) {
                i94 i94Var2 = this.T;
                if (i94Var2 == null || i94Var2.getVisibility() != 0) {
                    p0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                ofFloat.addUpdateListener(new s92(this, b));
                this.u1 = true;
                ofFloat.addListener(new v92(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(H1);
                ofFloat.start();
            }
        }
    }

    @Override // g42
    public final boolean p() {
        return this.m1;
    }

    public final void p0() {
        i94 i94Var;
        g22 emojiButton;
        if (!this.p1 && (i94Var = this.T) != null && i94Var.getVisibility() != 8) {
            vx8 vx8Var = this.v1;
            if (vx8Var != null && (emojiButton = vx8Var.getEmojiButton()) != null) {
                emojiButton.j(e22.e, false);
            }
            this.T.setVisibility(8);
        }
        int i = this.q1;
        this.q1 = 0;
        if (i != 0) {
            g0();
        }
    }

    @Override // g42
    public final boolean q() {
        i94 i94Var = this.T;
        return i94Var != null && i94Var.getVisibility() == 0;
    }

    public final void q0(vx8 vx8Var, boolean z) {
        if (this.a0 && z) {
            if (this.v1 == vx8Var && this.p1 && this.w1) {
                l0();
                this.p1 = false;
            }
            vx8 vx8Var2 = this.v1;
            this.v1 = vx8Var;
            vx8Var.setEmojiButtonVisibility(true);
            g22 emojiButton = vx8Var.getEmojiButton();
            e22 e22Var = e22.e;
            emojiButton.j(e22Var, false);
            vqd vqdVar = this.O;
            View I = vqdVar.I(vx8Var);
            qo9 W = I == null ? null : vqdVar.W(I);
            ea2 ea2Var = this.R;
            if (ea2Var != null) {
                ea2Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof vx8) && ea2Var.getDelegate() != view) {
                        ea2Var.setDelegate((vx8) view);
                    }
                }
            }
            if (vx8Var2 == null || vx8Var2 == vx8Var) {
                return;
            }
            if (this.p1) {
                l0();
                o0(false);
                u0();
            }
            vx8Var2.setEmojiButtonVisibility(false);
            vx8Var2.getEmojiButton().j(e22Var, false);
        }
    }

    @Override // g42
    public final int r() {
        return 1;
    }

    public final void r0(vx8 vx8Var) {
        this.v1 = vx8Var;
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

    @Override // g42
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
        this.z1 = v0(eVar, (i == -2 || i == -3) ? 74 : 41026, new p92(this, i, (byte) 0), new sq1(this, (byte) 29));
    }

    public void setDelegate(ma2 ma2Var) {
        this.y0 = ma2Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(int i) {
        s42 s42Var;
        e eVar;
        ex8 ex8Var = this.C1;
        if (ex8Var.b(i) == null) {
            s0(i);
            return;
        }
        vw8 b = ex8Var.b(i);
        if (b == null || (s42Var = this.d) == null || (eVar = s42Var.n1) == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        byte b2 = 1;
        if (b instanceof zw8) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(((zw8) b).b);
            PhotoViewer.s0().U1(parentActivity, null, null);
            PhotoViewer.s0().p1(arrayList, 0, 14, false, new w92(this, i), null);
            return;
        }
        if (b instanceof fx8) {
            fx8 fx8Var = (fx8) b;
            g13.e().m(parentActivity);
            g13.e().l(new re((Object) this, i, (byte) 4));
            g13 e = g13.e();
            TLRPC.Document document = fx8Var.b;
            e.j(document, null, "", null, null, hh7.R2(document) ? 2 : 0, false, fx8Var.c, this.c, q28.d3);
            return;
        }
        if (b instanceof yw8) {
            yw8 yw8Var = (yw8) b;
            A0(i, new zq1(yw8Var.d, an.j0(yw8Var.e, true, true) + " " + yw8Var.f, b2), an.M(240.0f), an.M(60.0f));
            return;
        }
        if (b instanceof dx8) {
            dx8 dx8Var = (dx8) b;
            TLRPC.Document I0 = dx8Var.b.I0();
            A0(i, new q(hh7.B1(I0), hh7.z1(I0) + " - " + oo6.R((int) hh7.K0(I0)), dx8Var, b2), an.M(240.0f), an.M(60.0f));
            return;
        }
        if (b instanceof cx8) {
            A0(i, new u42((cx8) b, b2), an.M(300.0f), (an.M(300.0f) * 9) / 16);
        } else if (!(b instanceof ax8)) {
            s0(i);
        } else {
            ax8 ax8Var = (ax8) b;
            dl.d0(getContext(), this.c, ax8Var.b, ax8Var.n, new p92(this, i, (byte) 1), new q92(this, i, (byte) 0));
        }
    }

    public final void u0() {
        vx8 vx8Var = this.v1;
        s42 s42Var = this.d;
        if (vx8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = vx8Var.getEditField();
            editField.requestFocus();
            s42Var.v(editField);
        }
        y0(an.D ? 0 : 2);
        if (an.D || this.t1 || an.E || s42Var.m()) {
            return;
        }
        this.V = true;
        o1 o1Var = this.j1;
        an.r(o1Var);
        an.i3(o1Var, 100L);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.y1.setColor(fqd.u0(fqd.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // g42
    public final void w() {
        this.W = true;
        s42 s42Var = this.d;
        s42Var.B2.r.remove(this);
        q28.f(s42Var.Q2).n(this, q28.y0);
        if (this.a0) {
            q28.e().n(this, q28.r4);
            i94 i94Var = this.T;
            if (i94Var != null) {
                s42Var.B2.removeView(i94Var);
            }
        }
    }

    public final void w0(int i, vw8 vw8Var) {
        int i2;
        ex8 ex8Var = this.C1;
        if (vw8Var != null) {
            ex8Var.a.put(i, vw8Var);
        } else {
            ex8Var.a.remove(i);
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
            qo9 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof vx8) {
                    ((vx8) view).e.a(vw8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (vw8Var instanceof ax8) {
            ax8 ax8Var = (ax8) vw8Var;
            String str = ax8Var.b;
            ui2 ui2Var = new ui2((Object) this, (Object) vw8Var, (byte) 11);
            q3f q3fVar = this.i0;
            HashMap hashMap = q3fVar.c;
            HashMap hashMap2 = q3fVar.b;
            byte b = 0;
            if (hashMap2.containsKey(str)) {
                ui2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(ui2Var);
                if (!containsKey) {
                    j7d j7dVar = new j7d();
                    j7dVar.message = str;
                    ConnectionsManager.getInstance(q3fVar.a).sendRequestTyped(j7dVar, new oc(b), new pm7(q3fVar, str, (byte) 23));
                }
            }
            k0(ax8Var, false);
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
        if (!(view instanceof vx8)) {
            return;
        }
        vx8 vx8Var = (vx8) view;
        if (i == this.C0) {
            Editable editable = this.g0;
            length = editable != null ? editable.length() : 0;
            f = this.h1;
        } else {
            int i3 = this.B0;
            boolean z = this.M;
            if (i == i3) {
                f = z ? getMessagesController().r4.X2.f() : q28.d4;
                Editable editable2 = this.f0;
                if (editable2 != null) {
                    length = editable2.length();
                }
                length = 0;
            } else {
                if (i == this.E0) {
                    Editable editable3 = this.h0;
                    int length2 = editable3 != null ? editable3.length() : 0;
                    f = q28.d3;
                    i2 = 200 - length2;
                    f2 = f;
                    if (i2 <= f2 - (0.7f * f2)) {
                        vx8Var.setText2("");
                        return;
                    }
                    vx8Var.setText2(String.format("%d", Integer.valueOf(i2)));
                    j4b textView2 = vx8Var.getTextView2();
                    int i4 = i2 < 0 ? fqd.j7 : fqd.u6;
                    hrd.W(textView2, i4, this.c);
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
        g22 emojiButton;
        vx8 vx8Var;
        if (this.a0) {
            byte b = 1;
            s42 s42Var = this.d;
            if (i != 1) {
                vx8 vx8Var2 = this.v1;
                emojiButton = vx8Var2 != null ? vx8Var2.getEmojiButton() : null;
                if (emojiButton != null) {
                    emojiButton.j(e22.e, true);
                }
                i94 i94Var = this.T;
                if (i94Var != null) {
                    this.p1 = false;
                    this.w1 = false;
                    if (an.D || an.E) {
                        i94Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.q1 = 0;
                }
                g0();
                s42Var.B2.requestLayout();
                return;
            }
            i94 i94Var2 = this.T;
            boolean z = i94Var2 != null && i94Var2.getVisibility() == 0;
            i94 i94Var3 = this.T;
            if (i94Var3 != null && i94Var3.g1 != aee.w0) {
                s42Var.B2.removeView(i94Var3);
                this.T = null;
                i94Var3 = null;
            }
            if (i94Var3 == null) {
                i94 i94Var4 = new i94(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                this.T = i94Var4;
                i94Var4.c = 3;
                i94Var4.A0 = false;
                i94Var4.z2 = false;
                i94Var4.setShouldDrawBackground(false);
                i94 i94Var5 = this.T;
                i94Var5.Y0 = false;
                i94Var5.setVisibility(8);
                if (s42Var.m()) {
                    this.T.setForseMultiwindowLayout(true);
                }
                this.T.setDelegate(new u92(this));
                s42Var.B2.addView(this.T);
                this.T.setBottomInset(s42Var.W.e);
            }
            this.T.setVisibility(0);
            this.p1 = true;
            i94 i94Var6 = this.T;
            if (this.r1 <= 0) {
                if (s42Var.m()) {
                    this.r1 = an.M(150.0f);
                } else {
                    this.r1 = wp7.f1().getInt("kbd_height", an.M(200.0f));
                }
            }
            if (this.s1 <= 0) {
                if (s42Var.m()) {
                    this.s1 = an.M(150.0f);
                } else {
                    this.s1 = wp7.f1().getInt("kbd_height_land3", an.M(200.0f));
                }
            }
            int i2 = s42Var.o() ? this.s1 : this.r1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i94Var6.getLayoutParams();
            layoutParams.height = s42Var.W.e + i2;
            i94Var6.setLayoutParams(layoutParams);
            if (!an.E && !s42Var.m() && (vx8Var = this.v1) != null) {
                s42Var.j(vx8Var.getEditField());
            }
            this.q1 = i2;
            g0();
            s42Var.B2.requestLayout();
            vx8 vx8Var3 = this.v1;
            emojiButton = vx8Var3 != null ? vx8Var3.getEmojiButton() : null;
            if (emojiButton != null) {
                emojiButton.j(e22.d, true);
            }
            if (z || this.t1) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
            ofFloat.addUpdateListener(new s92(this, b));
            ofFloat.addListener(new v92(this, b));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(H1);
            ofFloat.start();
        }
    }

    @Override // g42
    public final boolean z() {
        return h0();
    }

    public final void z0(int i) {
        qo9 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof vx8) {
                vx8 vx8Var = (vx8) view;
                if (vx8Var.getTop() > an.M(40.0f)) {
                    ea2 ea2Var = this.R;
                    if (ea2Var != null) {
                        ea2Var.f();
                    }
                    String M0 = oo6.M0(2131746746, null);
                    ms5 ms5Var = this.S;
                    ms5Var.setText(M0);
                    ms5Var.c(vx8Var.getCheckBox());
                    ImageView imageView = ms5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + an.M(48.0f));
                    ms5Var.setTranslationY(ms5Var.getTranslationY() + an.M(10.0f));
                }
            }
        }
    }
}
