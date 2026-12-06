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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t82 extends p22 implements kvb, jua, ut7 {
    public static final n63 E1 = uc2.V;
    public int A0;
    public Drawable A1;
    public int B0;
    public Drawable B1;
    public int C0;
    public int C1;
    public int D0;
    public int D1;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public final boolean J;
    public int J0;
    public final v30 K;
    public int K0;
    public final iwb L;
    public int L0;
    public final j82 M;
    public int M0;
    public final d42 N;
    public int N0;
    public final l82 O;
    public int O0;
    public final vk5 P;
    public int P0;
    public w44 Q;
    public int Q0;
    public boolean R;
    public int R0;
    public boolean S;
    public int S0;
    public boolean T;
    public int T0;
    public final boolean U;
    public int U0;
    public final int V;
    public int V0;
    public final CharSequence[] W;
    public int W0;
    public int X0;
    public final zkc Y0;
    public final zkc Z0;
    public final boolean[] a0;
    public final zkc[] a1;
    public int b0;
    public final ArrayList b1;
    public Editable c0;
    public int c1;
    public Editable d0;
    public int d1;
    public Editable e0;
    public final int e1;
    public final l6d f0;
    public final int[] f1;
    public boolean g0;
    public final p1 g1;
    public boolean h0;
    public boolean h1;
    public boolean i0;
    public int i1;
    public int j0;
    public boolean j1;
    public int k0;
    public int k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public boolean n0;
    public int n1;
    public boolean o0;
    public int o1;
    public boolean p0;
    public int p1;
    public final boolean q0;
    public boolean q1;
    public boolean r0;
    public boolean r1;
    public boolean s0;
    public to8 s1;
    public boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public s82 v0;
    public final Paint v1;
    public int w0;
    public j51 w1;
    public boolean x0;
    public wd x1;
    public int y0;
    public int y1;
    public int z0;
    public final co8 z1;

    public t82(b32 b32Var, Context context, boolean z, nvb nvbVar, Boolean bool) {
        super(b32Var, nvbVar, context);
        byte b = 1;
        this.b0 = 1;
        this.g0 = true;
        this.h0 = true;
        this.i0 = true;
        this.n0 = true;
        this.r0 = true;
        this.s0 = true;
        this.w0 = -1;
        zkc zkcVar = new zkc(this);
        this.Y0 = zkcVar;
        zkc zkcVar2 = new zkc(this);
        this.Z0 = zkcVar2;
        this.a1 = new zkc[]{zkcVar, zkcVar2};
        ArrayList arrayList = new ArrayList();
        this.b1 = arrayList;
        this.f1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.g1 = new p1(this, (byte) 19);
        this.h1 = false;
        this.i1 = -1;
        this.t1 = false;
        this.u1 = false;
        Paint paint = new Paint(1);
        this.v1 = paint;
        this.z1 = new co8();
        this.J = z;
        int answersMaxCount = getAnswersMaxCount();
        this.V = answersMaxCount;
        this.W = new CharSequence[answersMaxCount];
        this.a0 = new boolean[answersMaxCount];
        boolean p = uic.h(k5.a(this.d.N2).a).p();
        this.U = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.o0 = booleanValue;
            this.q0 = booleanValue;
            boolean z2 = !booleanValue;
            this.i0 = z2;
            this.g0 = z2;
        }
        B0();
        paint.setColor(svb.w0(svb.Wl, this.c));
        this.d.y2.r.add(this);
        v30 v30Var = new v30(this, context, b);
        this.K = v30Var;
        byte b2 = 3;
        iwb iwbVar = new iwb(context, null, b2);
        this.L = iwbVar;
        setBlur3Capture(iwbVar);
        this.r = true;
        this.n = true;
        j82 j82Var = new j82(this);
        this.M = j82Var;
        iwbVar.setItemAnimator(j82Var);
        arrayList.clear();
        j82Var.m = false;
        j82Var.C = false;
        j82Var.o(n63.h);
        j82Var.n(350L);
        iwbVar.setClipToPadding(false);
        iwbVar.setVerticalScrollBarEnabled(false);
        iwbVar.setSections(true);
        d42 d42Var = new d42(this, ul.M(65.0f) + this.d.T.c, iwbVar, b2);
        this.N = d42Var;
        iwbVar.setLayoutManager(d42Var);
        d42Var.O = true;
        new yy5(new v20(this, b2)).h(iwbVar);
        addView(iwbVar, n0f.e(-1, -1, 51));
        iwbVar.setPreserveFocusAfterLayout(true);
        iwbVar.setAdapter(v30Var);
        iwbVar.setOnItemClickListener(new a82(this, nvbVar, b32Var, context));
        iwbVar.setOnScrollListener(new y(this, (byte) 22));
        vk5 vk5Var = new vk5(context, 4);
        this.P = vk5Var;
        vk5Var.setAlpha(0.0f);
        vk5Var.setVisibility(4);
        addView(vk5Var, n0f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.e1 = qh7.s1(this.d.N2).n4.W.f();
        this.f0 = new l6d(this.d.N2);
        yt7.f(this.d.N2).b(this, yt7.y0);
        if (p) {
            yt7.e().b(this, yt7.n4);
            l82 l82Var = new l82(context, this.d.N2, null, nvbVar);
            this.O = l82Var;
            l82Var.E = true;
            l82Var.F = true;
            l82Var.setHorizontalPadding(ul.M(24.0f));
            addView(l82Var, n0f.e(-2, yt7.p2, 51));
        }
        h0();
    }

    private int getAnswersMaxCount() {
        return this.J ? getMessagesController().n4.I3.f() : getMessagesController().n4.T.f();
    }

    private int getCurrentAccount() {
        b32 b32Var = this.d;
        return b32Var != null ? b32Var.N2 : uic.t0;
    }

    private qh7 getMessagesController() {
        return qh7.s1(getCurrentAccount());
    }

    public static CharSequence m0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence o1 = ul.o1(charSequence);
        while (TextUtils.indexOf(o1, "\n\n\n") >= 0) {
            o1 = TextUtils.replace(o1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(o1, "\n\n\n") == 0) {
            o1 = TextUtils.replace(o1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return o1;
    }

    public static j51 u0(e eVar, int i, mkc mkcVar, hp1 hp1Var) {
        if (eVar == null) {
            return null;
        }
        j51 j51Var = new j51(eVar.getContext(), eVar, eVar.getResourceProvider(), hp1Var);
        j51Var.d3 = new g82(j51Var, mkcVar, eVar);
        j51Var.e3 = new h82(mkcVar, j51Var);
        j51Var.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        j51Var.X0(1, true);
        j51Var.a0(i);
        j51Var.v4 = new y72(mkcVar, (byte) 0);
        j51Var.Y0 = new i82(j51Var, mkcVar, eVar);
        j51Var.Z0 = new l11((Object) mkcVar, (Object) j51Var, (byte) 29);
        j51Var.v0();
        j51Var.v(true, false);
        j51Var.show();
        return j51Var;
    }

    public final void A0() {
        nvb nvbVar = this.c;
        try {
            int w0 = svb.w0(svb.N6, nvbVar);
            int w02 = svb.w0(svb.k7, nvbVar);
            if (w0 == this.C1 && w02 == this.D1) {
                return;
            }
            this.C1 = w0;
            this.D1 = w02;
            Drawable drawable = this.A1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            Drawable drawable2 = this.B1;
            if (drawable2 != null) {
                drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
            }
            iwb iwbVar = this.L;
            if (iwbVar != null) {
                for (int i = 0; i < iwbVar.getChildCount(); i++) {
                    View childAt = iwbVar.getChildAt(i);
                    if (childAt instanceof ksb) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // p22
    public final void B() {
        this.d.E(true);
    }

    public final void B0() {
        int i;
        this.A0 = -1;
        this.B0 = -1;
        this.C0 = -1;
        this.R0 = -1;
        this.N0 = -1;
        this.T0 = -1;
        this.U0 = -1;
        this.V0 = -1;
        this.W0 = -1;
        this.O0 = -1;
        this.Q0 = -1;
        this.P0 = -1;
        this.S0 = -1;
        zkc zkcVar = this.Y0;
        zkcVar.b = -1;
        zkc zkcVar2 = this.Z0;
        zkcVar2.b = -1;
        this.X0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.G0 = -1;
        this.F0 = -1;
        this.J0 = -1;
        this.z0 = -1;
        this.x0 = true;
        int i2 = 3;
        this.c1 = 3;
        this.y0 = 2;
        boolean z = this.J;
        if (!z) {
            this.c1 = 4;
            this.z0 = 3;
            i2 = 4;
        }
        int i3 = i2 + 1;
        this.D0 = i2;
        int i4 = i2 + 2;
        this.c1 = i4;
        this.E0 = i3;
        int i5 = this.b0;
        if (i5 != 0) {
            this.F0 = i4;
            i4 += i5;
            this.c1 = i4;
        }
        if (i5 != this.W.length) {
            int i6 = i4 + 1;
            this.c1 = i6;
            this.G0 = i4;
            i4 = i6;
        }
        this.H0 = i4;
        int i7 = i4 + 2;
        this.c1 = i7;
        this.I0 = i4 + 1;
        if (z) {
            i = i4 + 3;
            this.c1 = i;
            this.L0 = i7;
            if (this.s0) {
                int i8 = i4 + 4;
                this.c1 = i8;
                this.K0 = i;
                i = i8;
            }
        } else {
            TLRPC.Chat chat = ((gw1) this.d.k1).e;
            boolean z2 = se2.T(chat) && !chat.megagroup;
            if (z2) {
                this.m0 = true;
            } else {
                int i9 = this.c1;
                this.c1 = i9 + 1;
                this.N0 = i9;
            }
            int i10 = this.c1;
            int i11 = i10 + 1;
            this.c1 = i11;
            this.R0 = i10;
            if (z2) {
                this.i0 = false;
            } else {
                int i12 = i10 + 2;
                this.c1 = i12;
                this.O0 = i11;
                i11 = i12;
            }
            this.P0 = i11;
            this.Q0 = i11 + 1;
            int i13 = i11 + 3;
            this.c1 = i13;
            this.S0 = i11 + 2;
            if (z2) {
                zkcVar.b = i13;
                i13 = i11 + 5;
                this.c1 = i13;
                zkcVar2.b = i11 + 4;
                if (zkcVar2.a) {
                    int i14 = i11 + 6;
                    this.c1 = i14;
                    this.X0 = i13;
                    i13 = i14;
                }
            }
            int i15 = i13 + 1;
            this.c1 = i15;
            this.T0 = i13;
            if (this.j0 != 0 || this.k0 != 0) {
                this.U0 = i15;
                int i16 = i13 + 3;
                this.V0 = i13 + 2;
                int i17 = i13 + 4;
                this.c1 = i17;
                this.W0 = i16;
                i15 = i17;
            }
            i = i15 + 1;
            this.c1 = i;
            this.J0 = i15;
            if (this.o0) {
                this.A0 = i;
                int i18 = i15 + 3;
                this.B0 = i15 + 2;
                int i19 = i15 + 4;
                this.c1 = i19;
                this.C0 = i18;
                i = i19;
            }
        }
        this.c1 = i + 1;
        this.M0 = i;
    }

    @Override // p22
    public final void D(float f) {
        this.d.E(true);
    }

    @Override // p22
    public final void H(boolean z) {
        l82 l82Var;
        if (z || (l82Var = this.O) == null || this.m1) {
            return;
        }
        l82Var.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // p22
    public final void I(int i) {
        int i2;
        if (i != 40) {
            return;
        }
        boolean z = this.J;
        int i3 = 0;
        int i4 = 1;
        b32 b32Var = this.d;
        CharSequence[] charSequenceArr = this.W;
        if (z) {
            CharSequence[] charSequenceArr2 = {m0(this.c0)};
            int i5 = b32Var.N2;
            ArrayList<TLRPC.MessageEntity> Y = yw6.d0(i5).Y(charSequenceArr2, true, true);
            CharSequence charSequence = charSequenceArr2[0];
            if (Y != null) {
                int size = Y.size();
                for (int i6 = 0; i6 < size; i6++) {
                    TLRPC.MessageEntity messageEntity = Y.get(i6);
                    if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                        messageEntity.length = charSequence.length() - messageEntity.offset;
                    }
                }
            }
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
            TLRPC.TodoList todoList = new TLRPC.TodoList();
            tL_messageMediaToDo.todo = todoList;
            boolean z2 = this.s0;
            todoList.others_can_append = z2 && this.r0;
            todoList.others_can_complete = z2;
            todoList.title = new TLRPC.TL_textWithEntities();
            tL_messageMediaToDo.todo.title.text = charSequence.toString();
            tL_messageMediaToDo.todo.title.entities = Y;
            for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                if (!TextUtils.isEmpty(m0(charSequenceArr[i7]))) {
                    CharSequence[] charSequenceArr3 = {m0(charSequenceArr[i7])};
                    ArrayList<TLRPC.MessageEntity> Y2 = yw6.d0(i5).Y(charSequenceArr3, true, true);
                    CharSequence charSequence2 = charSequenceArr3[0];
                    if (Y2 != null) {
                        int size2 = Y2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            TLRPC.MessageEntity messageEntity2 = Y2.get(i8);
                            if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                            }
                        }
                    }
                    TLRPC.TodoItem todoItem = new TLRPC.TodoItem();
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    todoItem.title = tL_textWithEntities;
                    tL_textWithEntities.text = charSequence2.toString();
                    todoItem.title.entities = Y2;
                    todoItem.id = tL_messageMediaToDo.todo.list.size() + 1;
                    tL_messageMediaToDo.todo.list.add(todoItem);
                }
            }
            xj.X(i5, b32Var.k0(), b32Var.f0() + 1, new yt(this, (gw1) b32Var.k1, tL_messageMediaToDo, (byte) 12));
            return;
        }
        boolean z3 = this.o0;
        iwb iwbVar = this.L;
        boolean[] zArr = this.a0;
        if (z3 && !this.j1) {
            int i9 = 0;
            while (i3 < zArr.length) {
                if (!TextUtils.isEmpty(m0(charSequenceArr[i3])) && zArr[i3]) {
                    i9++;
                }
                i3++;
            }
            if (i9 <= 0) {
                for (int i10 = this.F0; i10 < this.F0 + this.b0; i10++) {
                    ef9 L = iwbVar.L(i10);
                    if (L != null) {
                        View view = L.a;
                        if (view instanceof to8) {
                            to8 to8Var = (to8) view;
                            if (to8Var.getTop() > ul.M(40.0f)) {
                                l82 l82Var = this.O;
                                if (l82Var != null) {
                                    l82Var.f();
                                }
                                String M0 = fg6.M0(2131746830, null);
                                vk5 vk5Var = this.P;
                                vk5Var.setText(M0);
                                vk5Var.c(to8Var.getCheckBox());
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
            co8 co8Var = this.z1;
            if (i11 >= length) {
                CharSequence[] charSequenceArr4 = {m0(this.c0)};
                int i12 = b32Var.N2;
                ArrayList<TLRPC.MessageEntity> Y3 = yw6.d0(i12).Y(charSequenceArr4, true, true);
                CharSequence charSequence3 = charSequenceArr4[0];
                if (Y3 != null) {
                    int size3 = Y3.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        TLRPC.MessageEntity messageEntity3 = Y3.get(i13);
                        if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                            messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                        }
                    }
                }
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_messageMediaPoll.poll = tL_poll;
                tL_poll.multiple_choice = this.n0;
                tL_poll.quiz = this.o0;
                tL_poll.public_voters = !this.m0;
                tL_poll.open_answers = this.i0;
                tL_poll.revoting_disabled = !this.g0;
                tL_poll.shuffle_answers = this.h0;
                tL_poll.subscribers_only = this.Y0.a;
                if (this.Z0.a) {
                    ArrayList arrayList = this.b1;
                    if (!arrayList.isEmpty()) {
                        TLRPC.Poll poll = tL_messageMediaPoll.poll;
                        poll.flags |= TLObject.FLAG_12;
                        poll.countries_iso2.addAll(arrayList);
                    }
                }
                TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                poll2.creator = true;
                int i14 = this.j0;
                if (i14 != 0) {
                    poll2.hide_results_until_close = this.l0;
                    poll2.close_period = i14;
                    poll2.flags |= 16;
                } else {
                    int i15 = this.k0;
                    if (i15 != 0) {
                        poll2.hide_results_until_close = this.l0;
                        poll2.close_date = i15;
                        poll2.flags |= 32;
                    }
                }
                poll2.question = new TLRPC.TL_textWithEntities();
                tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                tL_messageMediaPoll.poll.question.entities = Y3;
                ArrayList arrayList2 = new ArrayList(this.V);
                int i16 = 0;
                while (i16 < charSequenceArr.length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i16]))) {
                        co8Var.h(tL_messageMediaPoll.poll.answers.size());
                        i2 = i3;
                    } else {
                        CharSequence[] charSequenceArr5 = new CharSequence[i4];
                        charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                        ArrayList<TLRPC.MessageEntity> Y4 = yw6.d0(i12).Y(charSequenceArr5, i4, i4);
                        CharSequence charSequence4 = charSequenceArr5[i3];
                        if (Y4 != null) {
                            int size4 = Y4.size();
                            int i17 = i3;
                            while (i17 < size4) {
                                TLRPC.MessageEntity messageEntity4 = Y4.get(i17);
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
                        tL_pollAnswer.text.entities = Y4;
                        byte[] bArr = new byte[1];
                        tL_pollAnswer.option = bArr;
                        bArr[i2] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                        if ((this.n0 || this.o0) && zArr[i16]) {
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
                CharSequence m0 = m0(this.e0);
                if (m0 != null) {
                    tL_messageMediaPoll.results.solution = m0.toString();
                    CharSequence[] charSequenceArr6 = new CharSequence[1];
                    charSequenceArr6[i19] = m0;
                    ArrayList<TLRPC.MessageEntity> Y5 = yw6.d0(i12).Y(charSequenceArr6, true, true);
                    if (Y5 != null && !Y5.isEmpty()) {
                        tL_messageMediaPoll.results.solution_entities = Y5;
                    }
                    if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                        tL_messageMediaPoll.results.flags |= 16;
                    }
                }
                xj.X(i12, b32Var.k0(), b32Var.f0() + 1, new ov0((Object) this, b32Var.k1, (Object) tL_messageMediaPoll, (Object) arrayList2, (byte) 6));
                return;
            }
            if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && co8Var.b(i11) != null) {
                this.h1 = true;
                this.i1 = i11;
                iwbVar.C0(this.F0 + i11);
                return;
            }
            i11++;
        }
    }

    @Override // p22
    public final void L() {
        v30 v30Var = this.K;
        if (v30Var != null) {
            v30Var.f();
        }
        if (this.U) {
            n0(false);
            l82 l82Var = this.O;
            if (l82Var != null) {
                l82Var.f();
            }
            to8 to8Var = this.s1;
            if (to8Var != null) {
                to8Var.setEmojiButtonVisibility(false);
                this.s1.getTextView().clearFocus();
                ul.v1(this.s1.getEditField());
            }
        }
    }

    @Override // jua
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        f0();
        if (this.U) {
            int M = ul.M(50.0f);
            b32 b32Var = this.d;
            if (i > M && this.q1 && !ul.E && !b32Var.m()) {
                if (z) {
                    this.p1 = i;
                    qh7.d1().edit().putInt("kbd_height_land3", this.p1).commit();
                } else {
                    this.o1 = i;
                    qh7.d1().edit().putInt("kbd_height", this.o1).commit();
                }
            }
            if (this.m1) {
                int i2 = z ? this.p1 : this.o1;
                if (this.t1) {
                    i2 += ul.M(120.0f);
                }
                int i3 = i2 + b32Var.T.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = b32Var.g0;
                if (i4 != i5 || layoutParams.height != i3 || this.u1 != this.t1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.Q.setLayoutParams(layoutParams);
                    this.n1 = layoutParams.height;
                    f0();
                    b32Var.y2.requestLayout();
                    boolean z4 = this.u1;
                    if (z4 != this.t1) {
                        d0(z4 ? -ul.M(120.0f) : ul.M(120.0f));
                    }
                    this.u1 = this.t1;
                }
            }
            if (this.k1 == i && this.l1 == z) {
                return;
            }
            this.k1 = i;
            this.l1 = z;
            boolean z5 = this.q1;
            to8 to8Var = this.s1;
            if (to8Var != null) {
                z2 = to8Var.getEditField().isFocused() && (b32Var.G || this.R) && i > 0;
                this.q1 = z2;
            } else {
                this.q1 = false;
                z2 = false;
            }
            if (z2 && this.m1) {
                x0(0);
            }
            if (this.n1 != 0 && !(z3 = this.q1) && z3 != z5 && !this.m1) {
                this.n1 = 0;
                f0();
                b32Var.y2.requestLayout();
            }
            if (this.q1 && this.S) {
                this.S = false;
                ul.r(this.g1);
            }
        }
    }

    @Override // p22
    public final void N(int i, int i2) {
        int M;
        boolean z = this.t1;
        b32 b32Var = this.d;
        if (z) {
            M = ul.M(52.0f);
            b32Var.J = false;
        } else {
            M = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - ul.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            b32Var.J = (!this.t0 || b32Var.G || this.m1) ? false : true;
        }
        int i3 = M + b32Var.T.c;
        this.u0 = true;
        int i4 = this.d1;
        iwb iwbVar = this.L;
        if (i4 != i3 || iwbVar.getPaddingBottom() != this.f) {
            this.d1 = i3;
            iwbVar.x1(0, 0, 0, this.f);
            iwbVar.setItemAnimator(null);
            this.K.g(0);
        }
        this.u0 = false;
    }

    @Override // p22
    public final void T(p22 p22Var) {
        b32 b32Var = this.d;
        try {
            b32Var.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.J) {
            setHeaderTitle(fg6.M0(2131743649, null));
        } else if (this.q0) {
            setHeaderTitle(fg6.M0(2131748008, null));
        } else {
            setHeaderTitle(fg6.M0(2131748009, null));
        }
        b32Var.E(true);
        this.N.g1(0, 0);
    }

    @Override // p22
    public final void V() {
        this.L.C0(1);
    }

    @Override // p22
    public final boolean Z() {
        return false;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Xl));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.Ki));
        hashSet.add(Integer.valueOf(svb.H6));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.a7));
        hashSet.add(Integer.valueOf(svb.b7));
    }

    public final void c0() {
        l82 l82Var = this.O;
        if (l82Var != null) {
            l82Var.setDelegate(null);
            l82Var.f();
        }
        this.L.setItemAnimator(this.M);
        int i = this.b0;
        this.a0[i] = false;
        int i2 = i + 1;
        this.b0 = i2;
        int length = this.W.length;
        v30 v30Var = this.K;
        if (i2 == length) {
            v30Var.r(this.G0);
        }
        v30Var.i(this.G0);
        B0();
        this.w0 = (this.F0 + this.b0) - 1;
        v30Var.g(this.H0);
        v30Var.g(this.M0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new xn1(this, f, (byte) 3));
        ofFloat.addListener(new c82(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(E1);
        ofFloat.start();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i != yt7.y0) {
            if (i == yt7.n4) {
                w44 w44Var = this.Q;
                if (w44Var != null) {
                    w44Var.Q.m1();
                }
                to8 to8Var = this.s1;
                if (to8Var != null) {
                    int currentTextColor = to8Var.getEditField().getCurrentTextColor();
                    this.s1.getEditField().setTextColor(-1);
                    this.s1.getEditField().setTextColor(currentTextColor);
                    return;
                }
                return;
            }
            return;
        }
        qm6 qm6Var = (qm6) objArr[0];
        for (Map.Entry entry : this.f0.b.entrySet()) {
            if (entry.getValue() != null && (webPage = (TLRPC.WebPage) qm6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                entry.setValue(webPage);
            }
        }
        co8 co8Var = this.z1;
        int size = co8Var.a.size();
        for (int i3 = 0; i3 < size; i3++) {
            tn8 tn8Var = (tn8) co8Var.a.get(i3);
            if (tn8Var instanceof yn8) {
                j0((yn8) tn8Var, true);
            }
        }
    }

    public final void e0() {
        boolean z = (this.o0 || this.m0) ? false : true;
        if (!z) {
            this.i0 = false;
        }
        int i = this.O0;
        if (i < 0) {
            return;
        }
        ef9 L = this.L.L(i);
        if (L == null) {
            this.K.g(this.O0);
            return;
        }
        ro8 ro8Var = (ro8) L.a;
        if (!z) {
            ro8Var.setChecked(false);
        }
        ro8Var.getCheckBox().a.a(!z, true);
    }

    public final void f0() {
        if (this.R && this.d.G) {
            this.R = false;
        }
    }

    public final boolean g0() {
        final byte b = 0;
        final byte b2 = 1;
        boolean z = TextUtils.isEmpty(m0(this.c0)) && TextUtils.isEmpty(m0(this.d0)) && TextUtils.isEmpty(m0(this.e0)) && this.z1.a.size() == 0;
        if (z) {
            for (int i = 0; i < this.b0 && (z = TextUtils.isEmpty(m0(this.W[i]))); i++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.k1.getParentActivity());
            boolean z2 = this.J;
            String M0 = fg6.M0(z2 ? 2131752541 : 2131752547, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(z2 ? 2131752542 : 2131752548, null);
            alertDialog$Builder.j(fg6.M0(2131747255, null), new td(this) { // from class: v72
                public final /* synthetic */ t82 b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i2) {
                    byte b3 = b;
                    t82 t82Var = this.b;
                    switch (b3) {
                        case 0:
                            t82Var.d.dismiss();
                            break;
                        default:
                            t82Var.d.D0();
                            break;
                    }
                }
            });
            alertDialog$Builder.g(fg6.M0(2131752563, null), new td(this) { // from class: v72
                public final /* synthetic */ t82 b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i2) {
                    byte b3 = b2;
                    t82 t82Var = this.b;
                    switch (b3) {
                        case 0:
                            t82Var.d.dismiss();
                            break;
                        default:
                            t82Var.d.D0();
                            break;
                    }
                }
            });
            wdVar.setOnCancelListener(new gt0(this, (byte) 5));
            wdVar.O = new o1(this, (byte) 16);
            this.x1 = alertDialog$Builder.o();
        }
        return z;
    }

    @Override // p22
    public int getButtonsHideOffset() {
        return ul.M(70.0f);
    }

    @Override // p22
    public int getCurrentItemTop() {
        View childAt;
        iwb iwbVar = this.L;
        if (iwbVar.getChildCount() <= 1 || (childAt = iwbVar.getChildAt(1)) == null) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View G = iwbVar.G(childAt);
        md9 md9Var = (md9) (G == null ? null : iwbVar.U(G));
        int y = (((int) childAt.getY()) - this.d.T.c) - ul.M(20.0f);
        int i = (y <= 0 || md9Var == null || md9Var.b() != 1) ? 0 : y;
        if (y < 0 || md9Var == null || md9Var.b() != 1) {
            y = i;
        }
        return ul.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.n1;
    }

    @Override // p22
    public int getFirstOffset() {
        return ul.M(17.0f) + getListTopPadding();
    }

    @Override // p22
    public w22 getHeaderSpec() {
        w22 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override // p22
    public int getListTopPadding() {
        return this.d1;
    }

    @Override // p22
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override // p22
    public View getOwnEmojiPanelView() {
        return this.Q;
    }

    @Override // p22
    public int getOwnEmojiSearchPadding() {
        if (this.Q == null || !this.t1) {
            return 0;
        }
        return ul.M(120.0f);
    }

    @Override // p22
    public int getSheetTopMoveDelta() {
        return -ul.M(3.0f);
    }

    @Override // p22
    public ArrayList<swb> getThemeDescriptions() {
        ArrayList<swb> arrayList = new ArrayList<>();
        int i = svb.A5;
        iwb iwbVar = this.L;
        arrayList.add(new swb(iwbVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(iwbVar, 16, new Class[]{m82.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.a7));
        int i2 = svb.p7;
        arrayList.add(new swb(iwbVar, 262144, new Class[]{vj5.class}, new String[]{"textView2"}, (Drawable[]) null, (rwb) null, i2));
        int i3 = svb.m6;
        arrayList.add(new swb(iwbVar, TLObject.FLAG_23, new Class[]{to8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(iwbVar, TLObject.FLAG_23, new Class[]{to8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(iwbVar, 262144, new Class[]{to8.class}, new String[]{"textView2"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(iwbVar, 0, new Class[]{to8.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i3));
        int i4 = svb.k7;
        arrayList.add(new swb(iwbVar, 0, new Class[]{to8.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i4));
        arrayList.add(new swb(iwbVar, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        int i5 = svb.N6;
        arrayList.add(new swb(iwbVar, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i5));
        arrayList.add(new swb(iwbVar, 32, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, i5));
        arrayList.add(new swb(iwbVar, 0, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, i4));
        return arrayList;
    }

    public final void h0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2 = this.o0;
        CharSequence[] charSequenceArr = this.W;
        boolean z3 = false;
        if (z2) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.a0;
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
        if (this.J) {
            i2 = getMessagesController().n4.S2.f();
            i3 = getMessagesController().n4.T2.f();
        } else {
            i2 = yt7.d4;
            i3 = 100;
        }
        boolean z4 = (TextUtils.isEmpty(m0(this.d0)) || this.d0.length() <= this.e1) && (TextUtils.isEmpty(m0(this.e0)) || this.e0.length() <= 200) && !TextUtils.isEmpty(m0(this.c0)) && this.c0.length() <= i2;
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
        if (i6 < 1 || (this.o0 && i < 1)) {
            z4 = false;
        }
        if (TextUtils.isEmpty(this.e0) && TextUtils.isEmpty(this.c0) && TextUtils.isEmpty(this.d0) && !z5 && this.z1.a.size() <= 0) {
            this.t0 = true;
            z = true;
        } else {
            this.t0 = false;
            z = false;
        }
        b32 b32Var = this.d;
        if (z && !b32Var.G && !this.m1) {
            z3 = true;
        }
        b32Var.J = z3;
        this.j1 = z4;
        b32Var.E(true);
    }

    public final void i0(ksb ksbVar, boolean z) {
        if (this.k0 != 0) {
            ksbVar.q(fg6.M0(2131746805, null), fg6.Q(this.k0), z, false);
        } else if (this.j0 != 0) {
            ksbVar.q(fg6.M0(2131746807, null), fg6.G(this.j0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            ksbVar.q(fg6.M0(2131746805, null), null, z, false);
        }
    }

    public final void j0(yn8 yn8Var, boolean z) {
        TLRPC.Photo photo;
        String str = yn8Var.b;
        l6d l6dVar = this.f0;
        boolean containsKey = l6dVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) l6dVar.b.get(yn8Var.b);
        in0 in0Var = yn8Var.s;
        ImageReceiver imageReceiver = yn8Var.a;
        yn8Var.r.a(containsKey || (webPage instanceof TLRPC.TL_webPagePending), z);
        yn8Var.n = webPage;
        if (webPage == null || (photo = webPage.photo) == null) {
            in0Var.a(false, z);
            imageReceiver.f();
        } else {
            TLRPC.PhotoSize x = df4.x(photo.sizes, 40, false, null, false);
            imageReceiver.Z(sr5.f(df4.x(webPage.photo.sizes, ul.M(36.0f), false, x, true), webPage.photo), "48_48", sr5.f(x, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            in0Var.a(true, z);
        }
    }

    public final void k0() {
        if (this.t1) {
            this.Q.s(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
            layoutParams.height -= ul.M(120.0f);
            this.Q.setLayoutParams(layoutParams);
            this.n1 = layoutParams.height;
            this.u1 = this.t1;
            this.t1 = false;
            d0(-ul.M(120.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(View view, to8 to8Var, boolean z) {
        int b;
        l82 l82Var;
        e eVar;
        if (view.getTag() == null) {
            view.setTag(1);
            iwb iwbVar = this.L;
            ef9 H = iwbVar.H(to8Var);
            if (H == null || (b = H.b()) == -1) {
                return;
            }
            int i = b - this.F0;
            co8 co8Var = this.z1;
            boolean z2 = co8Var.b(i) != null;
            b32 b32Var = this.d;
            if (z && z2 && (eVar = b32Var.k1) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, eVar.getParentActivity());
                String M0 = fg6.M0(!this.o0 ? 2131751362 : 2131751360, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(!this.o0 ? 2131751361 : 2131751359, null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new we((Object) this, (Object) view, (Object) to8Var, (byte) 25));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                wdVar.setOnCancelListener(new gt0(view, (byte) 4));
                wdVar.show();
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                    return;
                }
                return;
            }
            co8Var.h(i);
            iwbVar.setItemAnimator(this.M);
            v30 v30Var = this.K;
            v30Var.r(b);
            int i2 = i + 1;
            CharSequence[] charSequenceArr = this.W;
            System.arraycopy(charSequenceArr, i2, charSequenceArr, i, (charSequenceArr.length - 1) - i);
            boolean[] zArr = this.a0;
            System.arraycopy(zArr, i2, zArr, i, (zArr.length - 1) - i);
            charSequenceArr[charSequenceArr.length - 1] = null;
            zArr[zArr.length - 1] = false;
            int i3 = this.b0 - 1;
            this.b0 = i3;
            if (i3 == charSequenceArr.length - 1) {
                v30Var.i((this.F0 + charSequenceArr.length) - 1);
            }
            ef9 L = iwbVar.L(b - 1);
            EditTextBoldCursor textView2 = to8Var.getTextView();
            if (L != null) {
                View view2 = L.a;
                if (view2 instanceof to8) {
                    ((to8) view2).getTextView().requestFocus();
                    textView2.clearFocus();
                    h0();
                    B0();
                    l82Var = this.O;
                    if (l82Var != null) {
                        l82Var.f();
                        l82Var.setDelegate(null);
                    }
                    v30Var.g(this.H0);
                    v30Var.g(this.M0);
                }
            }
            if (textView2.isFocused()) {
                b32Var.j(textView2);
                n0(true);
            } else if (this.t1) {
                n0(true);
            }
            textView2.clearFocus();
            h0();
            B0();
            l82Var = this.O;
            if (l82Var != null) {
            }
            v30Var.g(this.H0);
            v30Var.g(this.M0);
        }
    }

    @Override // p22
    public final boolean m() {
        if (!this.m1) {
            return false;
        }
        n0(true);
        return true;
    }

    @Override // p22
    public final void n() {
        if (this.S || this.m1 || this.r1 || this.t1) {
            return;
        }
        o0();
    }

    public final void n0(boolean z) {
        if (this.U) {
            byte b = 0;
            if (this.m1) {
                w44 w44Var = this.Q;
                w44Var.Q.G0();
                w44Var.J.scrollTo(0, 0);
                w44Var.D(1);
                w44Var.R.g1(0, 0);
                this.Q.s(false);
                if (z) {
                    this.Q.z();
                }
                this.t1 = false;
                x0(0);
            }
            if (z) {
                w44 w44Var2 = this.Q;
                if (w44Var2 == null || w44Var2.getVisibility() != 0) {
                    o0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Q.getMeasuredHeight());
                ofFloat.addUpdateListener(new z72(this, b));
                this.r1 = true;
                ofFloat.addListener(new c82(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(E1);
                ofFloat.start();
            }
        }
    }

    @Override // p22
    public final boolean o() {
        return this.j1;
    }

    public final void o0() {
        w44 w44Var;
        o02 emojiButton;
        if (!this.m1 && (w44Var = this.Q) != null && w44Var.getVisibility() != 8) {
            to8 to8Var = this.s1;
            if (to8Var != null && (emojiButton = to8Var.getEmojiButton()) != null) {
                emojiButton.j(m02.e, false);
            }
            this.Q.setVisibility(8);
        }
        int i = this.n1;
        this.n1 = 0;
        if (i != 0) {
            f0();
        }
    }

    @Override // p22
    public final boolean p() {
        w44 w44Var = this.Q;
        return w44Var != null && w44Var.getVisibility() == 0;
    }

    public final void p0(to8 to8Var, boolean z) {
        if (this.U && z) {
            if (this.s1 == to8Var && this.m1 && this.t1) {
                k0();
                this.m1 = false;
            }
            to8 to8Var2 = this.s1;
            this.s1 = to8Var;
            to8Var.setEmojiButtonVisibility(true);
            o02 emojiButton = to8Var.getEmojiButton();
            m02 m02Var = m02.e;
            emojiButton.j(m02Var, false);
            iwb iwbVar = this.L;
            View G = iwbVar.G(to8Var);
            ef9 U = G == null ? null : iwbVar.U(G);
            l82 l82Var = this.O;
            if (l82Var != null) {
                l82Var.f();
                if (U != null) {
                    View view = U.a;
                    if ((view instanceof to8) && l82Var.getDelegate() != view) {
                        l82Var.setDelegate((to8) view);
                    }
                }
            }
            if (to8Var2 == null || to8Var2 == to8Var) {
                return;
            }
            if (this.m1) {
                k0();
                n0(false);
                t0();
            }
            to8Var2.setEmojiButtonVisibility(false);
            to8Var2.getEmojiButton().j(m02Var, false);
        }
    }

    public final void q0(to8 to8Var) {
        this.s1 = to8Var;
        if (!this.m1) {
            x0(1);
        } else {
            k0();
            t0();
        }
    }

    @Override // p22
    public final int r() {
        return 1;
    }

    public final void r0(int i) {
        this.y1 = i;
        e eVar = this.d.k1;
        this.z1.b(i);
        this.w1 = u0(eVar, (i == -2 || i == -3) ? 74 : 41026, new w72(this, i, (byte) 0), new hp1(this, (byte) 27));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.u0) {
            return;
        }
        super.requestLayout();
    }

    @Override // p22
    public final boolean s() {
        if (!this.m1) {
            return !g0();
        }
        n0(true);
        return true;
    }

    public final void s0(int i) {
        b32 b32Var;
        e eVar;
        co8 co8Var = this.z1;
        if (co8Var.b(i) == null) {
            r0(i);
            return;
        }
        tn8 b = co8Var.b(i);
        if (b == null || (b32Var = this.d) == null || (eVar = b32Var.k1) == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        byte b2 = 1;
        if (b instanceof xn8) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(((xn8) b).b);
            PhotoViewer.r0().T1(parentActivity, null, null);
            PhotoViewer.r0().o1(arrayList, 0, 14, false, new d82(this, i), null);
            return;
        }
        if (b instanceof do8) {
            do8 do8Var = (do8) b;
            ty2.e().m(parentActivity);
            ty2.e().l(new rd((Object) this, i, (byte) 4));
            ty2 e = ty2.e();
            TLRPC.Document document = do8Var.b;
            e.j(document, null, "", null, null, k97.I2(document) ? 2 : 0, false, do8Var.c, this.c, yt7.d3);
            return;
        }
        if (b instanceof wn8) {
            wn8 wn8Var = (wn8) b;
            z0(i, new np1(wn8Var.d, ul.j0(wn8Var.e, true, true) + " " + wn8Var.f, b2), ul.M(240.0f), ul.M(60.0f));
            return;
        }
        if (b instanceof bo8) {
            bo8 bo8Var = (bo8) b;
            TLRPC.Document F0 = bo8Var.b.F0();
            z0(i, new r(k97.y1(F0), k97.w1(F0) + " - " + fg6.R((int) k97.H0(F0)), bo8Var, b2), ul.M(240.0f), ul.M(60.0f));
            return;
        }
        if (b instanceof ao8) {
            z0(i, new d32((ao8) b, b2), ul.M(300.0f), (ul.M(300.0f) * 9) / 16);
        } else if (!(b instanceof yn8)) {
            r0(i);
        } else {
            yn8 yn8Var = (yn8) b;
            xj.d0(getContext(), this.c, yn8Var.b, yn8Var.n, new w72(this, i, (byte) 1), new x72(this, i, (byte) 0));
        }
    }

    public void setDelegate(s82 s82Var) {
        this.v0 = s82Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0() {
        to8 to8Var = this.s1;
        b32 b32Var = this.d;
        if (to8Var != null) {
            this.R = true;
            EditTextBoldCursor editField = to8Var.getEditField();
            editField.requestFocus();
            b32Var.w(editField);
        }
        x0(ul.D ? 0 : 2);
        if (ul.D || this.q1 || ul.E || b32Var.m()) {
            return;
        }
        this.S = true;
        p1 p1Var = this.g1;
        ul.r(p1Var);
        ul.f3(p1Var, 100L);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.v1.setColor(svb.w0(svb.Wl, this.c));
            A0();
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void v0(int i, tn8 tn8Var) {
        int i2;
        co8 co8Var = this.z1;
        if (tn8Var != null) {
            co8Var.a.put(i, tn8Var);
        } else {
            co8Var.a.remove(i);
        }
        if (i == -2) {
            i2 = this.z0;
        } else if (i == -3) {
            i2 = this.B0;
        } else {
            int i3 = this.F0;
            i2 = (i3 < 0 || i < 0 || i >= this.b0) ? -1 : i + i3;
        }
        if (i2 >= 0) {
            ef9 L = this.L.L(i2);
            if (L != null) {
                View view = L.a;
                if (view instanceof to8) {
                    ((to8) view).e.a(tn8Var, true);
                }
            }
            this.K.g(i2);
        }
        if (tn8Var instanceof yn8) {
            yn8 yn8Var = (yn8) tn8Var;
            String str = yn8Var.b;
            lg2 lg2Var = new lg2((Object) this, (Object) tn8Var, (byte) 10);
            l6d l6dVar = this.f0;
            HashMap hashMap = l6dVar.c;
            HashMap hashMap2 = l6dVar.b;
            byte b = 0;
            if (hashMap2.containsKey(str)) {
                lg2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(lg2Var);
                if (!containsKey) {
                    TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                    getwebpagepreview.message = str;
                    ConnectionsManager.getInstance(l6dVar.a).sendRequestTyped(getwebpagepreview, new sc(b), new ff7(l6dVar, str, (byte) 21));
                }
            }
            j0(yn8Var, false);
        }
        h0();
    }

    @Override // p22
    public final void w() {
        this.T = true;
        b32 b32Var = this.d;
        b32Var.y2.r.remove(this);
        yt7.f(b32Var.N2).n(this, yt7.y0);
        if (this.U) {
            yt7.e().n(this, yt7.n4);
            w44 w44Var = this.Q;
            if (w44Var != null) {
                b32Var.y2.removeView(w44Var);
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
        if (!(view instanceof to8)) {
            return;
        }
        to8 to8Var = (to8) view;
        if (i == this.z0) {
            Editable editable = this.d0;
            length = editable != null ? editable.length() : 0;
            f = this.e1;
        } else {
            int i3 = this.y0;
            boolean z = this.J;
            if (i == i3) {
                f = z ? getMessagesController().n4.S2.f() : yt7.d4;
                Editable editable2 = this.c0;
                if (editable2 != null) {
                    length = editable2.length();
                }
                length = 0;
            } else {
                if (i == this.B0) {
                    Editable editable3 = this.e0;
                    int length2 = editable3 != null ? editable3.length() : 0;
                    f = yt7.d3;
                    i2 = 200 - length2;
                    f2 = f;
                    if (i2 <= f2 - (0.7f * f2)) {
                        to8Var.setText2("");
                        return;
                    }
                    to8Var.setText2(String.format("%d", Integer.valueOf(i2)));
                    tta textView2 = to8Var.getTextView2();
                    int i4 = i2 < 0 ? svb.p7 : svb.A6;
                    qwb.W(textView2, i4, this.c);
                    textView2.setTag(Integer.valueOf(i4));
                    return;
                }
                int i5 = this.F0;
                if (i < i5 || i >= this.b0 + i5) {
                    return;
                }
                int i6 = i - i5;
                f = z ? getMessagesController().n4.T2.f() : 100;
                CharSequence charSequence = this.W[i6];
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
        o02 emojiButton;
        to8 to8Var;
        if (this.U) {
            byte b = 1;
            b32 b32Var = this.d;
            if (i != 1) {
                to8 to8Var2 = this.s1;
                emojiButton = to8Var2 != null ? to8Var2.getEmojiButton() : null;
                if (emojiButton != null) {
                    emojiButton.j(m02.e, true);
                }
                w44 w44Var = this.Q;
                if (w44Var != null) {
                    this.m1 = false;
                    this.t1 = false;
                    if (ul.D || ul.E) {
                        w44Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.n1 = 0;
                }
                f0();
                b32Var.y2.requestLayout();
                return;
            }
            w44 w44Var2 = this.Q;
            boolean z = w44Var2 != null && w44Var2.getVisibility() == 0;
            w44 w44Var3 = this.Q;
            if (w44Var3 != null && w44Var3.d1 != uic.t0) {
                b32Var.y2.removeView(w44Var3);
                this.Q = null;
                w44Var3 = null;
            }
            if (w44Var3 == null) {
                w44 w44Var4 = new w44(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                this.Q = w44Var4;
                w44Var4.c = 3;
                w44Var4.x0 = false;
                w44Var4.x2 = false;
                w44Var4.setShouldDrawBackground(false);
                w44 w44Var5 = this.Q;
                w44Var5.V0 = false;
                w44Var5.setVisibility(8);
                if (b32Var.m()) {
                    this.Q.setForseMultiwindowLayout(true);
                }
                this.Q.setDelegate(new b82(this));
                b32Var.y2.addView(this.Q);
                this.Q.setBottomInset(b32Var.T.e);
            }
            this.Q.setVisibility(0);
            this.m1 = true;
            w44 w44Var6 = this.Q;
            if (this.o1 <= 0) {
                if (b32Var.m()) {
                    this.o1 = ul.M(150.0f);
                } else {
                    this.o1 = qh7.d1().getInt("kbd_height", ul.M(200.0f));
                }
            }
            if (this.p1 <= 0) {
                if (b32Var.m()) {
                    this.p1 = ul.M(150.0f);
                } else {
                    this.p1 = qh7.d1().getInt("kbd_height_land3", ul.M(200.0f));
                }
            }
            int i2 = b32Var.o() ? this.p1 : this.o1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w44Var6.getLayoutParams();
            layoutParams.height = b32Var.T.e + i2;
            w44Var6.setLayoutParams(layoutParams);
            if (!ul.E && !b32Var.m() && (to8Var = this.s1) != null) {
                b32Var.j(to8Var.getEditField());
            }
            this.n1 = i2;
            f0();
            b32Var.y2.requestLayout();
            to8 to8Var3 = this.s1;
            emojiButton = to8Var3 != null ? to8Var3.getEmojiButton() : null;
            if (emojiButton != null) {
                emojiButton.j(m02.d, true);
            }
            if (z || this.q1) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n1, 0.0f);
            ofFloat.addUpdateListener(new z72(this, b));
            ofFloat.addListener(new c82(this, b));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(E1);
            ofFloat.start();
        }
    }

    public final void y0(int i) {
        ef9 L = this.L.L(this.F0 + i);
        if (L != null) {
            View view = L.a;
            if (view instanceof to8) {
                to8 to8Var = (to8) view;
                if (to8Var.getTop() > ul.M(40.0f)) {
                    l82 l82Var = this.O;
                    if (l82Var != null) {
                        l82Var.f();
                    }
                    String M0 = fg6.M0(2131746857, null);
                    vk5 vk5Var = this.P;
                    vk5Var.setText(M0);
                    vk5Var.c(to8Var.getCheckBox());
                    ImageView imageView = vk5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + ul.M(48.0f));
                    vk5Var.setTranslationY(vk5Var.getTranslationY() + ul.M(10.0f));
                }
            }
        }
    }

    @Override // p22
    public final boolean z() {
        return g0();
    }

    public final void z0(int i, nkc nkcVar, int i2, int i3) {
        sy5 I = sy5.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(R.drawable.msg_replace, fg6.M0(2131745944, null), new x72(this, i, (byte) 1), false);
        I.b(R.drawable.msg_delete, fg6.M0(2131751556, null), new x72(this, i, (byte) 2), true);
        o1a o1aVar = new o1a(getContext(), this.c);
        I.p = new kn1(o1aVar, (byte) 1);
        I.j0 = ul.M(185.0f);
        I.b0();
        o1aVar.e(I);
        Drawable drawable = (Drawable) nkcVar.a(o1aVar.s);
        lm0 c = o1aVar.n.c(null, null, false);
        c.q(c2e.k(o1aVar.b));
        c.r(ul.M(8.0f));
        c.T.e = true;
        c.s(ul.M(16.0f));
        o1aVar.G = c;
        o1aVar.F = drawable;
        Point point = ul.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - ul.M(8.0f), i5 - ul.M(8.0f), ul.M(8.0f) + i6, ul.M(8.0f) + i7);
        o1aVar.F.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) o1aVar.y.getLayoutParams()).gravity = 1;
        o1aVar.M = true;
        o1aVar.show();
    }
}
