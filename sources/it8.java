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
import org.telegram.tlgen.TLMethod_messages_getPollVotes;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class it8 extends ry0 {
    public static final pn H1 = new pn("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final ct8 h1;
    public final et8 i1;
    public final Drawable j1;
    public final View k1;
    public final e30 l1;
    public AnimatorSet m1;
    public final fc7 n1;
    public final TLRPC.Poll o1;
    public final TLRPC.InputPeer p1;
    public final HashSet q1;
    public final HashMap r1;
    public final ArrayList s1;
    public final an t1;
    public int u1;
    public final ArrayList v1;
    public final Paint w1;
    public LinearGradient x1;
    public Matrix y1;
    public float z1;

    public it8(Context context, int i, fc7 fc7Var, k0c k0cVar) {
        super(1, k0cVar, context, true);
        TLRPC.Message message;
        xhc xhcVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        this.q1 = new HashSet();
        this.r1 = new HashMap();
        this.s1 = new ArrayList();
        this.v1 = new ArrayList();
        this.w1 = new Paint(1);
        this.B1 = true;
        this.C1 = new RectF();
        this.a = i;
        this.w = true;
        F();
        this.n1 = fc7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) fc7Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = pk7.u1(this.a).l1(fc7.E0(fc7Var.k));
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        Integer[] numArr = new Integer[size];
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i2);
            if (pollAnswerVoters.voters != 0) {
                TLRPC.TL_messages_votesList tL_messages_votesList = new TLRPC.TL_messages_votesList();
                int i3 = pollAnswerVoters.voters;
                i3 = i3 > 15 ? 10 : i3;
                for (int i4 = 0; i4 < i3; i4++) {
                    tL_messages_votesList.votes.add(new TLRPC.TL_messagePeerVoteInputOption());
                }
                int i5 = pollAnswerVoters.voters;
                tL_messages_votesList.next_offset = i3 < i5 ? "empty" : null;
                tL_messages_votesList.count = i5;
                this.s1.add(new ht8(tL_messages_votesList, pollAnswerVoters.option));
                TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                tLMethod_messages_getPollVotes.peer = this.p1;
                tLMethod_messages_getPollVotes.id = this.n1.i1();
                tLMethod_messages_getPollVotes.limit = pollAnswerVoters.voters <= 15 ? 15 : 10;
                tLMethod_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getPollVotes, new jv0((KeyEvent.Callback) this, (Object) numArr, i2, (Object) arrayList, (Object) pollAnswerVoters, (byte) 10)));
                numArr[i2] = valueOf;
                this.v1.add(valueOf);
            }
            i2++;
        }
        B0();
        Collections.sort(this.s1, new bt8(this));
        D0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.c5, false), PorterDuff.Mode.MULTIPLY));
        zl3 zl3Var = new zl3(this, context);
        this.b = zl3Var;
        zl3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i6 = this.s0;
        viewGroup.setPadding(i6, 0, i6, 0);
        ct8 ct8Var = new ct8(this, context);
        this.h1 = ct8Var;
        ct8Var.setSections(false);
        qe3 qe3Var = new qe3();
        qe3Var.c = (short) 150;
        qe3Var.e = (short) 350;
        qe3Var.f = (short) 0;
        qe3Var.g = (short) 0;
        qe3Var.d = (short) 0;
        qe3Var.C = false;
        qe3Var.i = new OvershootInterpolator(1.1f);
        qe3Var.o = a73.h;
        ct8Var.setItemAnimator(qe3Var);
        ct8Var.setClipToPadding(false);
        getContext();
        ct8Var.setLayoutManager(new ys((byte) 12, 1, z));
        ct8Var.setHorizontalScrollBarEnabled(false);
        ct8Var.setVerticalScrollBarEnabled(false);
        ct8Var.setSectionsType(2);
        this.b.addView(ct8Var, n6f.e(-1, -1, 51));
        et8 et8Var = new et8(this, context);
        this.i1 = et8Var;
        ct8Var.setAdapter(et8Var);
        r1c.l(ct8Var, 21, p0c.u5, null);
        ct8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        ct8Var.setOnScrollListener(new eq7(this, (byte) 5));
        an anVar = new an(context);
        this.t1 = anVar;
        anVar.setTextSize(1, 18.0f);
        anVar.setTypeface(bm.o());
        anVar.setPadding(bm.M(21.0f), bm.M(5.0f), bm.M(14.0f), bm.M(21.0f));
        int i7 = p0c.d5;
        r1c.X(anVar, i7, null);
        anVar.setTag(-33024);
        anVar.setLayoutParams(new oi9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            fc7 fc7Var2 = this.n1;
            if (fc7Var2 != null && fc7Var2.M2 && (message = fc7Var2.k) != null && (xhcVar = message.translatedPoll) != null && (tL_textWithEntities = xhcVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            xw7.i(anVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            uz6.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = sy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0);
            fc7.M5(m, tL_textWithEntities2.entities, anVar.getPaint().getFontMetricsInt(), false);
            anVar.setText(m);
        }
        e30 e30Var = new e30((byte) 3, context, this);
        this.l1 = e30Var;
        r1c.h(p0c.b5, null, e30Var);
        e30Var.setBackButtonImage(R.drawable.ic_ab_back);
        r1c.l(e30Var, 1, i7, null);
        r1c.l(e30Var, 3, p0c.C5, null);
        r1c.l(e30Var, 5, i7, null);
        r1c.l(e30Var, 6, p0c.yj, null);
        e30Var.setOccupyStatusBar(false);
        e30Var.setAlpha(0.0f);
        e30Var.setTitle(wi6.M0(2131746753, null));
        boolean z2 = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z2) {
            e30Var.setSubtitle(wi6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            e30Var.setSubtitle(wi6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(e30Var, n6f.c(-2.0f, -1));
        e30Var.setActionBarMenuOnItemClick(new bz5(this, (byte) 24));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        r1c.h(p0c.P5, null, view);
        this.b.addView(view, n6f.c(1.0f, -1));
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public final int A0(byte[] bArr) {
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
            ht8 ht8Var = (ht8) arrayList.get(i);
            if (ht8Var != null) {
                i2 += ht8Var.a;
                if (Arrays.equals(ht8Var.d, bArr)) {
                    i3 += ht8Var.a;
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

    public final void B0() {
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
            ht8 ht8Var = (ht8) arrayList2.get(i3);
            ft8 ft8Var = new ft8();
            arrayList.add(ft8Var);
            hashMap.put(ht8Var, ft8Var);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(ht8Var.d, tL_messageMediaPoll.results.results.get(i4).option)) {
                            float f = (r14.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            ft8Var.a = f - i5;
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
        Collections.sort(arrayList, new wt7((byte) 8));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((ft8) arrayList.get(i6)).getClass();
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
    public final void C0() {
        Integer num;
        int k;
        AnimatorSet animatorSet;
        ct8 ct8Var = this.h1;
        if (ct8Var.getChildCount() <= 0) {
            int paddingTop = ct8Var.getPaddingTop();
            this.u1 = paddingTop;
            ct8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = ct8Var.getChildAt(0);
        lh9 lh9Var = (lh9) ct8Var.J(childAt);
        int top = childAt.getTop();
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || lh9Var == null || lh9Var.b() != 0) {
            top = M;
        }
        boolean z = top <= bm.M(12.0f);
        e30 e30Var = this.l1;
        Object tag = e30Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                e30Var.setTag(num);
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(e30Var, (Property<e30, Float>) property, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property, z ? 1.0f : 0.0f));
                this.m1.addListener(new t58(this, (byte) 22));
                this.m1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ct8Var.getLayoutParams();
            k = xr1.k(11.0f, layoutParams.topMargin, top);
            if (this.u1 == k) {
                this.u1 = k;
                ct8Var.setTopGlowOffset(k - layoutParams.topMargin);
                this.b.invalidate();
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            e30Var.setTag(num);
            animatorSet = this.m1;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.m1 = animatorSet22;
            animatorSet22.setDuration(180L);
            AnimatorSet animatorSet32 = this.m1;
            Property property2 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(e30Var, (Property<e30, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property2, z ? 1.0f : 0.0f));
            this.m1.addListener(new t58(this, (byte) 22));
            this.m1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ct8Var.getLayoutParams();
        k = xr1.k(11.0f, layoutParams2.topMargin, top);
        if (this.u1 == k) {
        }
    }

    public final void D0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int v0 = p0c.v0(null, p0c.b5, false);
        int v02 = p0c.v0(null, p0c.c5, false);
        int y0 = bm.y0(v02, v0);
        paint.setColor(v02);
        float M = bm.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, y0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.x1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.y1 = matrix;
        this.x1.setLocalMatrix(matrix);
    }

    @Override // ry0
    public final void E() {
        ArrayList arrayList = this.v1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.E();
    }

    @Override // ry0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 13);
        arrayList.add(new t1c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = p0c.b5;
        arrayList.add(new t1c(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (s1c) null, i));
        arrayList.add(new t1c(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.d5));
        ct8 ct8Var = this.h1;
        arrayList.add(new t1c(ct8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, i));
        arrayList.add(new t1c(ct8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, p0c.c5));
        arrayList.add(new t1c(ct8Var, 0, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.k6));
        arrayList.add(new t1c(ct8Var, 0, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.H6));
        return arrayList;
    }

    @Override // ry0
    public final void l0() {
        try {
            super.l0();
            int v0 = p0c.v0(null, p0c.c5, false);
            int v02 = p0c.v0(null, p0c.b5, false);
            if (this.E1 && v0 == this.F1 && v02 == this.G1) {
                return;
            }
            this.E1 = true;
            this.F1 = v0;
            this.G1 = v02;
            Drawable drawable = this.j1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            D0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ry0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
    }

    public final void z0(View view) {
        ct8 ct8Var;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            ct8Var = this.h1;
            int i2 = 0;
            if (i >= ct8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? ct8Var.getPinnedHeader() : ct8Var.getChildAt(i);
            if ((pinnedHeader instanceof gt8) && (pinnedHeader.getTag(R.id.object_tag) instanceof ht8)) {
                gt8 gt8Var = (gt8) pinnedHeader;
                ht8 ht8Var = (ht8) pinnedHeader.getTag(R.id.object_tag);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (!Arrays.equals(pollAnswer.option, ht8Var.d) || ((ft8) this.r1.get(ht8Var)) == null) {
                            i3++;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            fc7 fc7Var = this.n1;
                            if (fc7Var != null && fc7Var.M2 && (message = fc7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= fc7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) fc7Var.k.translatedPoll.b.get(i2);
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
                            gt8Var.a(str, arrayList, A0(ht8Var.d), ht8Var.a, ht8Var.a(), true);
                            gt8Var.setTag(R.id.object_tag, ht8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = ct8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(ct8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ct8Var.getMeasuredHeight(), 0));
            View view3 = ct8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), ct8Var.q1.getMeasuredHeight());
            ct8Var.invalidate();
        }
        ct8Var.invalidate();
    }
}
