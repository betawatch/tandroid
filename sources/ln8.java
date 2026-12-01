// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ln8 extends yx0 {
    public static final pm H1 = new pm("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final fn8 h1;
    public final hn8 i1;
    public final Drawable j1;
    public final View k1;
    public final h20 l1;
    public AnimatorSet m1;
    public final a87 n1;
    public final TLRPC.Poll o1;
    public final TLRPC.InputPeer p1;
    public final HashSet q1;
    public final HashMap r1;
    public final ArrayList s1;
    public final fm t1;
    public int u1;
    public final ArrayList v1;
    public final Paint w1;
    public LinearGradient x1;
    public Matrix y1;
    public float z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln8(Context context, int i, a87 a87Var, ysb ysbVar) {
        super(1, ysbVar, context, true);
        TLRPC.Message message;
        aac aacVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        int i3 = 1;
        this.q1 = new HashSet();
        this.r1 = new HashMap();
        this.s1 = new ArrayList();
        this.v1 = new ArrayList();
        this.w1 = new Paint(1);
        this.B1 = true;
        this.C1 = new RectF();
        this.a = i;
        this.w = true;
        G();
        this.n1 = a87Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) a87Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = fg7.s1(this.a).j1(a87.B0(a87Var.k));
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        Integer[] numArr = new Integer[size];
        boolean z = false;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                break;
            }
            TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
            if (pollAnswerVoters.voters == 0) {
                i2 = i3;
            } else {
                TLRPC.TL_messages_votesList tL_messages_votesList = new TLRPC.TL_messages_votesList();
                int i5 = pollAnswerVoters.voters;
                i5 = i5 > 15 ? 10 : i5;
                int i6 = 0;
                while (i6 < i5) {
                    tL_messages_votesList.votes.add(new TLRPC.TL_messagePeerVoteInputOption());
                    i6++;
                    i3 = i3;
                }
                i2 = i3;
                int i7 = pollAnswerVoters.voters;
                tL_messages_votesList.next_offset = i5 < i7 ? "empty" : null;
                tL_messages_votesList.count = i7;
                this.s1.add(new kn8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.p1;
                tL_messages_getPollVotes.id = this.n1.e1();
                tL_messages_getPollVotes.limit = pollAnswerVoters.voters <= 15 ? 15 : 10;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new qu0((KeyEvent.Callback) this, (Object) numArr, i4, (Object) arrayList, (Object) pollAnswerVoters, (byte) 10)));
                numArr[i4] = valueOf;
                this.v1.add(valueOf);
            }
            i4++;
            i3 = i2;
        }
        A0();
        Collections.sort(this.s1, new en8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(ctb.w0(null, ctb.i5, false), PorterDuff.Mode.MULTIPLY));
        kk3 kk3Var = new kk3(this, context);
        this.b = kk3Var;
        kk3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i8 = this.s0;
        viewGroup.setPadding(i8, 0, i8, 0);
        fn8 fn8Var = new fn8(this, context);
        this.h1 = fn8Var;
        fn8Var.setSections(false);
        fd3 fd3Var = new fd3();
        fd3Var.c = (short) 150;
        fd3Var.e = (short) 350;
        fd3Var.f = (short) 0;
        fd3Var.g = (short) 0;
        fd3Var.d = (short) 0;
        fd3Var.C = false;
        fd3Var.i = new OvershootInterpolator(1.1f);
        fd3Var.o = q53.h;
        fn8Var.setItemAnimator(fd3Var);
        fn8Var.setClipToPadding(false);
        getContext();
        fn8Var.setLayoutManager(new yr((byte) 12, i3, z));
        fn8Var.setHorizontalScrollBarEnabled(false);
        fn8Var.setVerticalScrollBarEnabled(false);
        fn8Var.setSectionsType(2);
        this.b.addView(fn8Var, uxe.e(-1, -1, 51));
        hn8 hn8Var = new hn8(this, context);
        this.i1 = hn8Var;
        fn8Var.setAdapter(hn8Var);
        aub.l(fn8Var, 21, ctb.A5, null);
        fn8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        byte b = 3;
        fn8Var.setOnScrollListener(new vt7(this, b));
        fm fmVar = new fm(context);
        this.t1 = fmVar;
        fmVar.setTextSize(1, 18.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setPadding(gl.M(21.0f), gl.M(5.0f), gl.M(14.0f), gl.M(21.0f));
        int i9 = ctb.j5;
        aub.X(fmVar, i9, null);
        fmVar.setTag(-33024);
        fmVar.setLayoutParams(new kc9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            a87 a87Var2 = this.n1;
            if (a87Var2 != null && a87Var2.L2 && (message = a87Var2.k) != null && (aacVar = message.translatedPoll) != null && (tL_textWithEntities = aacVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            nr7.i(fmVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            ov6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = zw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0);
            a87.A5(m, tL_textWithEntities2.entities, fmVar.getPaint().getFontMetricsInt(), false);
            fmVar.setText(m);
        }
        h20 h20Var = new h20(b, context, this);
        this.l1 = h20Var;
        aub.h(ctb.h5, null, h20Var);
        h20Var.setBackButtonImage(R.drawable.ic_ab_back);
        aub.l(h20Var, 1, i9, null);
        aub.l(h20Var, 3, ctb.I5, null);
        aub.l(h20Var, 5, i9, null);
        aub.l(h20Var, 6, ctb.Gj, null);
        h20Var.setOccupyStatusBar(false);
        h20Var.setAlpha(0.0f);
        h20Var.setTitle(ve6.M0(2131746880, null));
        boolean z2 = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z2) {
            h20Var.setSubtitle(ve6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            h20Var.setSubtitle(ve6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(h20Var, uxe.c(-2.0f, -1));
        h20Var.setActionBarMenuOnItemClick(new ev5(this, (byte) 23));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        aub.h(ctb.V5, null, view);
        this.b.addView(view, uxe.c(1.0f, -1));
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    public final void A0() {
        HashMap hashMap = this.r1;
        hashMap.clear();
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.n1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.s1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            kn8 kn8Var = (kn8) arrayList2.get(i3);
            in8 in8Var = new in8();
            arrayList.add(in8Var);
            hashMap.put(kn8Var, in8Var);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(kn8Var.d, tL_messageMediaPoll.results.results.get(i4).option)) {
                            float f = (r14.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            in8Var.a = f - i5;
                            if (i2 == 0) {
                                i2 = i5;
                            } else if (i5 != 0 && i2 != i5) {
                                z = true;
                            }
                            i -= i5;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        if (!z || i == 0) {
            return;
        }
        Collections.sort(arrayList, new yp7((byte) 7));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((in8) arrayList.get(i6)).getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0() {
        Integer num;
        int A;
        AnimatorSet animatorSet;
        fn8 fn8Var = this.h1;
        if (fn8Var.getChildCount() <= 0) {
            int paddingTop = fn8Var.getPaddingTop();
            this.u1 = paddingTop;
            fn8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = fn8Var.getChildAt(0);
        db9 db9Var = (db9) fn8Var.H(childAt);
        int top = childAt.getTop();
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || db9Var == null || db9Var.b() != 0) {
            top = M;
        }
        boolean z = top <= gl.M(12.0f);
        h20 h20Var = this.l1;
        Object tag = h20Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                h20Var.setTag(num);
                animatorSet = this.m1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.m1 = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.m1 = animatorSet2;
                animatorSet2.setDuration(180L);
                AnimatorSet animatorSet3 = this.m1;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(h20Var, (Property<h20, Float>) property, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property, z ? 1.0f : 0.0f));
                this.m1.addListener(new ta8(this, (byte) 15));
                this.m1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fn8Var.getLayoutParams();
            A = m00.A(11.0f, layoutParams.topMargin, top);
            if (this.u1 == A) {
                this.u1 = A;
                fn8Var.setTopGlowOffset(A - layoutParams.topMargin);
                this.b.invalidate();
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            h20Var.setTag(num);
            animatorSet = this.m1;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.m1 = animatorSet22;
            animatorSet22.setDuration(180L);
            AnimatorSet animatorSet32 = this.m1;
            Property property2 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(h20Var, (Property<h20, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property2, z ? 1.0f : 0.0f));
            this.m1.addListener(new ta8(this, (byte) 15));
            this.m1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fn8Var.getLayoutParams();
        A = m00.A(11.0f, layoutParams2.topMargin, top);
        if (this.u1 == A) {
        }
    }

    public final void C0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int w0 = ctb.w0(null, ctb.h5, false);
        int w02 = ctb.w0(null, ctb.i5, false);
        int x0 = gl.x0(w02, w0);
        paint.setColor(w02);
        float M = gl.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{w02, x0, w02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.x1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.y1 = matrix;
        this.x1.setLocalMatrix(matrix);
    }

    @Override // yx0
    public final void F() {
        ArrayList arrayList = this.v1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.F();
    }

    @Override // yx0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        e10 e10Var = new e10(this, (byte) 13);
        arrayList.add(new cub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.zj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = ctb.h5;
        arrayList.add(new cub(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (bub) null, i));
        arrayList.add(new cub(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.j5));
        fn8 fn8Var = this.h1;
        arrayList.add(new cub(fn8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, e10Var, i));
        arrayList.add(new cub(fn8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, e10Var, ctb.i5));
        arrayList.add(new cub(fn8Var, 0, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.q6));
        arrayList.add(new cub(fn8Var, 0, new Class[]{vpb.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, ctb.N6));
        return arrayList;
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
            int w0 = ctb.w0(null, ctb.i5, false);
            int w02 = ctb.w0(null, ctb.h5, false);
            if (this.E1 && w0 == this.F1 && w02 == this.G1) {
                return;
            }
            this.E1 = true;
            this.F1 = w0;
            this.G1 = w02;
            Drawable drawable = this.j1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            C0();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // yx0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.e7));
        hashSet.add(Integer.valueOf(ctb.f7));
    }

    public final void y0(View view) {
        fn8 fn8Var;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            fn8Var = this.h1;
            int i2 = 0;
            if (i >= fn8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? fn8Var.getPinnedHeader() : fn8Var.getChildAt(i);
            if ((pinnedHeader instanceof jn8) && (pinnedHeader.getTag(R.id.object_tag) instanceof kn8)) {
                jn8 jn8Var = (jn8) pinnedHeader;
                kn8 kn8Var = (kn8) pinnedHeader.getTag(R.id.object_tag);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (!Arrays.equals(pollAnswer.option, kn8Var.d) || ((in8) this.r1.get(kn8Var)) == null) {
                            i3++;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            a87 a87Var = this.n1;
                            if (a87Var != null && a87Var.L2 && (message = a87Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= a87Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) a87Var.k.translatedPoll.b.get(i2);
                                    if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                                        tL_textWithEntities = pollAnswer2.text;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            if (tL_textWithEntities == null) {
                                str = "";
                                arrayList = null;
                            } else {
                                str = tL_textWithEntities.text;
                                arrayList = tL_textWithEntities.entities;
                            }
                            jn8Var.a(str, arrayList, z0(kn8Var.d), kn8Var.a, kn8Var.a(), true);
                            jn8Var.setTag(R.id.object_tag, kn8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = fn8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(fn8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(fn8Var.getMeasuredHeight(), 0));
            View view3 = fn8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), fn8Var.q1.getMeasuredHeight());
            fn8Var.invalidate();
        }
        fn8Var.invalidate();
    }

    public final int z0(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.s1;
            if (i >= arrayList.size()) {
                break;
            }
            kn8 kn8Var = (kn8) arrayList.get(i);
            if (kn8Var != null) {
                i2 += kn8Var.a;
                if (Arrays.equals(kn8Var.d, bArr)) {
                    i3 += kn8Var.a;
                }
            }
            i++;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = this.D1;
        if (tL_messageMediaPoll.poll.multiple_choice) {
            i2 = tL_messageMediaPoll.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }
}
