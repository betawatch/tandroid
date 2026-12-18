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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jy8 extends jz0 {
    public static final qn K1 = new qn("placeholderAlpha", (byte) 10);
    public LinearGradient A1;
    public Matrix B1;
    public float C1;
    public float D1;
    public boolean E1;
    public final RectF F1;
    public final TLRPC.TL_messageMediaPoll G1;
    public boolean H1;
    public int I1;
    public int J1;
    public final dy8 k1;
    public final fy8 l1;
    public final Drawable m1;
    public final View n1;
    public final o30 o1;
    public AnimatorSet p1;
    public final ug7 q1;
    public final TLRPC.Poll r1;
    public final TLRPC.InputPeer s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final bn w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy8(Context context, int i, ug7 ug7Var, f6c f6cVar) {
        super(1, f6cVar, context, true);
        TLRPC.Message message;
        ync yncVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        int i3 = 1;
        this.t1 = new HashSet();
        this.u1 = new HashMap();
        this.v1 = new ArrayList();
        this.y1 = new ArrayList();
        this.z1 = new Paint(1);
        this.E1 = true;
        this.F1 = new RectF();
        this.a = i;
        this.w = true;
        D();
        this.q1 = ug7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ug7Var.k.media;
        this.G1 = tL_messageMediaPoll;
        this.r1 = tL_messageMediaPoll.poll;
        this.s1 = ep7.s1(this.a).j1(ug7.B0(ug7Var.k));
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
                this.v1.add(new iy8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.s1;
                tL_messages_getPollVotes.id = this.q1.f1();
                tL_messages_getPollVotes.limit = pollAnswerVoters.voters <= 15 ? 15 : 10;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new bw0((KeyEvent.Callback) this, (Object) numArr, i4, (Object) arrayList, (Object) pollAnswerVoters, (byte) 10)));
                numArr[i4] = valueOf;
                this.y1.add(valueOf);
            }
            i4++;
            i3 = i2;
        }
        A0();
        Collections.sort(this.v1, new cy8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.c5, false), PorterDuff.Mode.MULTIPLY));
        no3 no3Var = new no3(this, context);
        this.b = no3Var;
        no3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i8 = this.v0;
        viewGroup.setPadding(i8, 0, i8, 0);
        dy8 dy8Var = new dy8(this, context);
        this.k1 = dy8Var;
        dy8Var.setSections(false);
        pg3 pg3Var = new pg3();
        pg3Var.c = (short) 150;
        pg3Var.e = (short) 350;
        pg3Var.f = (short) 0;
        pg3Var.g = (short) 0;
        pg3Var.d = (short) 0;
        pg3Var.C = false;
        pg3Var.i = new OvershootInterpolator(1.1f);
        pg3Var.o = i83.h;
        dy8Var.setItemAnimator(pg3Var);
        dy8Var.setClipToPadding(false);
        getContext();
        dy8Var.setLayoutManager(new zs((byte) 12, i3, z));
        dy8Var.setHorizontalScrollBarEnabled(false);
        dy8Var.setVerticalScrollBarEnabled(false);
        dy8Var.setSectionsType(2);
        this.b.addView(dy8Var, zdf.e(-1, -1, 51));
        fy8 fy8Var = new fy8(this, context);
        this.l1 = fy8Var;
        dy8Var.setAdapter(fy8Var);
        m7c.l(dy8Var, 21, j6c.u5, null);
        dy8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        dy8Var.setOnScrollListener(new xu7(this, (byte) 5));
        bn bnVar = new bn(context);
        this.w1 = bnVar;
        bnVar.setTextSize(1, 18.0f);
        bnVar.setTypeface(cm.o());
        bnVar.setPadding(cm.M(21.0f), cm.M(5.0f), cm.M(14.0f), cm.M(21.0f));
        int i9 = j6c.d5;
        m7c.X(bnVar, i9, null);
        bnVar.setTag(-33024);
        bnVar.setLayoutParams(new on9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.r1.question;
        if (tL_textWithEntities2 != null) {
            ug7 ug7Var2 = this.q1;
            if (ug7Var2 != null && ug7Var2.L2 && (message = ug7Var2.k) != null && (yncVar = message.translatedPoll) != null && (tL_textWithEntities = yncVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            v18.i(bnVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            l47.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = m14.m(spannableStringBuilder, bnVar.getPaint().getFontMetricsInt(), false, null, 0);
            ug7.H5(m, tL_textWithEntities2.entities, bnVar.getPaint().getFontMetricsInt(), false);
            bnVar.setText(m);
        }
        o30 o30Var = new o30((byte) 3, context, this);
        this.o1 = o30Var;
        m7c.h(j6c.b5, null, o30Var);
        o30Var.setBackButtonImage(R.drawable.ic_ab_back);
        m7c.l(o30Var, 1, i9, null);
        m7c.l(o30Var, 3, j6c.C5, null);
        m7c.l(o30Var, 5, i9, null);
        m7c.l(o30Var, 6, j6c.yj, null);
        o30Var.setOccupyStatusBar(false);
        o30Var.setAlpha(0.0f);
        o30Var.setTitle(on6.M0(2131746767, null));
        boolean z2 = this.r1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z2) {
            o30Var.setSubtitle(on6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            o30Var.setSubtitle(on6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(o30Var, zdf.c(-2.0f, -1));
        o30Var.setActionBarMenuOnItemClick(new t36(this, (byte) 24));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        m7c.h(j6c.P5, null, view);
        this.b.addView(view, zdf.c(1.0f, -1));
    }

    public final void A0() {
        HashMap hashMap = this.u1;
        hashMap.clear();
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.q1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.v1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            iy8 iy8Var = (iy8) arrayList2.get(i3);
            gy8 gy8Var = new gy8();
            arrayList.add(gy8Var);
            hashMap.put(iy8Var, gy8Var);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(iy8Var.d, tL_messageMediaPoll.results.results.get(i4).option)) {
                            float f = (r14.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            gy8Var.a = f - i5;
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
        Collections.sort(arrayList, new ku7((byte) 9));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((gy8) arrayList.get(i6)).getClass();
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
        int h;
        AnimatorSet animatorSet;
        dy8 dy8Var = this.k1;
        if (dy8Var.getChildCount() <= 0) {
            int paddingTop = dy8Var.getPaddingTop();
            this.x1 = paddingTop;
            dy8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = dy8Var.getChildAt(0);
        lm9 lm9Var = (lm9) dy8Var.J(childAt);
        int top = childAt.getTop();
        int M = cm.M(7.0f);
        if (top < cm.M(7.0f) || lm9Var == null || lm9Var.b() != 0) {
            top = M;
        }
        boolean z = top <= cm.M(12.0f);
        o30 o30Var = this.o1;
        Object tag = o30Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                o30Var.setTag(num);
                animatorSet = this.p1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.p1 = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.p1 = animatorSet2;
                animatorSet2.setDuration(180L);
                AnimatorSet animatorSet3 = this.p1;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(o30Var, (Property<o30, Float>) property, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.n1, (Property<View, Float>) property, z ? 1.0f : 0.0f));
                this.p1.addListener(new ra8(this, (byte) 22));
                this.p1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dy8Var.getLayoutParams();
            h = fr1.h(11.0f, layoutParams.topMargin, top);
            if (this.x1 == h) {
                this.x1 = h;
                dy8Var.setTopGlowOffset(h - layoutParams.topMargin);
                this.b.invalidate();
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            o30Var.setTag(num);
            animatorSet = this.p1;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.p1 = animatorSet22;
            animatorSet22.setDuration(180L);
            AnimatorSet animatorSet32 = this.p1;
            Property property2 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(o30Var, (Property<o30, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.n1, (Property<View, Float>) property2, z ? 1.0f : 0.0f));
            this.p1.addListener(new ra8(this, (byte) 22));
            this.p1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) dy8Var.getLayoutParams();
        h = fr1.h(11.0f, layoutParams2.topMargin, top);
        if (this.x1 == h) {
        }
    }

    @Override // jz0
    public final void C() {
        ArrayList arrayList = this.y1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.C();
    }

    public final void C0() {
        Paint paint = this.z1;
        if (paint == null) {
            return;
        }
        int v0 = j6c.v0(null, j6c.b5, false);
        int v02 = j6c.v0(null, j6c.c5, false);
        int x0 = cm.x0(v02, v0);
        paint.setColor(v02);
        float M = cm.M(500.0f);
        this.D1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, x0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.A1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.B1 = matrix;
        this.A1.setLocalMatrix(matrix);
    }

    @Override // jz0
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        l20 l20Var = new l20(this, (byte) 13);
        arrayList.add(new o7c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = j6c.b5;
        arrayList.add(new o7c(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (n7c) null, i));
        arrayList.add(new o7c(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.d5));
        dy8 dy8Var = this.k1;
        arrayList.add(new o7c(dy8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, l20Var, i));
        arrayList.add(new o7c(dy8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, l20Var, j6c.c5));
        arrayList.add(new o7c(dy8Var, 0, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.k6));
        arrayList.add(new o7c(dy8Var, 0, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.H6));
        return arrayList;
    }

    @Override // jz0
    public final void k0() {
        try {
            super.k0();
            int v0 = j6c.v0(null, j6c.c5, false);
            int v02 = j6c.v0(null, j6c.b5, false);
            if (this.H1 && v0 == this.I1 && v02 == this.J1) {
                return;
            }
            this.H1 = true;
            this.I1 = v0;
            this.J1 = v02;
            Drawable drawable = this.m1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            C0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // jz0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
    }

    public final void x0(View view) {
        dy8 dy8Var;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            dy8Var = this.k1;
            int i2 = 0;
            if (i >= dy8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? dy8Var.getPinnedHeader() : dy8Var.getChildAt(i);
            if ((pinnedHeader instanceof hy8) && (pinnedHeader.getTag(R.id.object_tag) instanceof iy8)) {
                hy8 hy8Var = (hy8) pinnedHeader;
                iy8 iy8Var = (iy8) pinnedHeader.getTag(R.id.object_tag);
                TLRPC.Poll poll = this.r1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (!Arrays.equals(pollAnswer.option, iy8Var.d) || ((gy8) this.u1.get(iy8Var)) == null) {
                            i3++;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            ug7 ug7Var = this.q1;
                            if (ug7Var != null && ug7Var.L2 && (message = ug7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= ug7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) ug7Var.k.translatedPoll.b.get(i2);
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
                            hy8Var.a(str, arrayList, y0(iy8Var.d), iy8Var.a, iy8Var.a(), true);
                            hy8Var.setTag(R.id.object_tag, iy8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = dy8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(dy8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(dy8Var.getMeasuredHeight(), 0));
            View view3 = dy8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), dy8Var.t1.getMeasuredHeight());
            dy8Var.invalidate();
        }
        dy8Var.invalidate();
    }

    public final int y0(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.v1;
            if (i >= arrayList.size()) {
                break;
            }
            iy8 iy8Var = (iy8) arrayList.get(i);
            if (iy8Var != null) {
                i2 += iy8Var.a;
                if (Arrays.equals(iy8Var.d, bArr)) {
                    i3 += iy8Var.a;
                }
            }
            i++;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = this.G1;
        if (tL_messageMediaPoll.poll.multiple_choice) {
            i2 = tL_messageMediaPoll.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }
}
