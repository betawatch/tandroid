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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sr8 extends vy0 {
    public static final pn H1 = new pn("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final mr8 h1;
    public final or8 i1;
    public final Drawable j1;
    public final View k1;
    public final e30 l1;
    public AnimatorSet m1;
    public final db7 n1;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr8(Context context, int i, db7 db7Var, cyb cybVar) {
        super(1, cybVar, context, true);
        TLRPC.Message message;
        ifc ifcVar;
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
        this.n1 = db7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) db7Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = oj7.s1(this.a).j1(db7.B0(db7Var.k));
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
                this.s1.add(new rr8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.p1;
                tL_messages_getPollVotes.id = this.n1.f1();
                tL_messages_getPollVotes.limit = pollAnswerVoters.voters <= 15 ? 15 : 10;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new nv0((KeyEvent.Callback) this, (Object) numArr, i4, (Object) arrayList, (Object) pollAnswerVoters, (byte) 10)));
                numArr[i4] = valueOf;
                this.v1.add(valueOf);
            }
            i4++;
            i3 = i2;
        }
        A0();
        Collections.sort(this.s1, new lr8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(gyb.v0(null, gyb.c5, false), PorterDuff.Mode.MULTIPLY));
        am3 am3Var = new am3(this, context);
        this.b = am3Var;
        am3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i8 = this.s0;
        viewGroup.setPadding(i8, 0, i8, 0);
        mr8 mr8Var = new mr8(this, context);
        this.h1 = mr8Var;
        mr8Var.setSections(false);
        ve3 ve3Var = new ve3();
        ve3Var.c = (short) 150;
        ve3Var.e = (short) 350;
        ve3Var.f = (short) 0;
        ve3Var.g = (short) 0;
        ve3Var.d = (short) 0;
        ve3Var.C = false;
        ve3Var.i = new OvershootInterpolator(1.1f);
        ve3Var.o = f73.h;
        mr8Var.setItemAnimator(ve3Var);
        mr8Var.setClipToPadding(false);
        getContext();
        mr8Var.setLayoutManager(new ys((byte) 12, i3, z));
        mr8Var.setHorizontalScrollBarEnabled(false);
        mr8Var.setVerticalScrollBarEnabled(false);
        mr8Var.setSectionsType(2);
        this.b.addView(mr8Var, l3f.e(-1, -1, 51));
        or8 or8Var = new or8(this, context);
        this.i1 = or8Var;
        mr8Var.setAdapter(or8Var);
        izb.l(mr8Var, 21, gyb.u5, null);
        mr8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        mr8Var.setOnScrollListener(new cp7(this, (byte) 5));
        an anVar = new an(context);
        this.t1 = anVar;
        anVar.setTextSize(1, 18.0f);
        anVar.setTypeface(bm.o());
        anVar.setPadding(bm.M(21.0f), bm.M(5.0f), bm.M(14.0f), bm.M(21.0f));
        int i9 = gyb.d5;
        izb.X(anVar, i9, null);
        anVar.setTag(-33024);
        anVar.setLayoutParams(new tg9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            db7 db7Var2 = this.n1;
            if (db7Var2 != null && db7Var2.L2 && (message = db7Var2.k) != null && (ifcVar = message.translatedPoll) != null && (tL_textWithEntities = ifcVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            uv7.i(anVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            sy6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = ry3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0);
            db7.E5(m, tL_textWithEntities2.entities, anVar.getPaint().getFontMetricsInt(), false);
            anVar.setText(m);
        }
        e30 e30Var = new e30((byte) 3, context, this);
        this.l1 = e30Var;
        izb.h(gyb.b5, null, e30Var);
        e30Var.setBackButtonImage(R.drawable.ic_ab_back);
        izb.l(e30Var, 1, i9, null);
        izb.l(e30Var, 3, gyb.C5, null);
        izb.l(e30Var, 5, i9, null);
        izb.l(e30Var, 6, gyb.yj, null);
        e30Var.setOccupyStatusBar(false);
        e30Var.setAlpha(0.0f);
        e30Var.setTitle(ki6.M0(2131746803, null));
        boolean z2 = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z2) {
            e30Var.setSubtitle(ki6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            e30Var.setSubtitle(ki6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(e30Var, l3f.c(-2.0f, -1));
        e30Var.setActionBarMenuOnItemClick(new qy5(this, (byte) 23));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        izb.h(gyb.P5, null, view);
        this.b.addView(view, l3f.c(1.0f, -1));
    }

    @Override // vy0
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
            rr8 rr8Var = (rr8) arrayList2.get(i3);
            pr8 pr8Var = new pr8();
            arrayList.add(pr8Var);
            hashMap.put(rr8Var, pr8Var);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(rr8Var.d, tL_messageMediaPoll.results.results.get(i4).option)) {
                            float f = (r14.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            pr8Var.a = f - i5;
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
        Collections.sort(arrayList, new qs7((byte) 8));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((pr8) arrayList.get(i6)).getClass();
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
        int k;
        AnimatorSet animatorSet;
        mr8 mr8Var = this.h1;
        if (mr8Var.getChildCount() <= 0) {
            int paddingTop = mr8Var.getPaddingTop();
            this.u1 = paddingTop;
            mr8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = mr8Var.getChildAt(0);
        qf9 qf9Var = (qf9) mr8Var.I(childAt);
        int top = childAt.getTop();
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || qf9Var == null || qf9Var.b() != 0) {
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
                this.m1.addListener(new e48(this, (byte) 22));
                this.m1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mr8Var.getLayoutParams();
            k = ds1.k(11.0f, layoutParams.topMargin, top);
            if (this.u1 == k) {
                this.u1 = k;
                mr8Var.setTopGlowOffset(k - layoutParams.topMargin);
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
            this.m1.addListener(new e48(this, (byte) 22));
            this.m1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) mr8Var.getLayoutParams();
        k = ds1.k(11.0f, layoutParams2.topMargin, top);
        if (this.u1 == k) {
        }
    }

    public final void C0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int v0 = gyb.v0(null, gyb.b5, false);
        int v02 = gyb.v0(null, gyb.c5, false);
        int x0 = bm.x0(v02, v0);
        paint.setColor(v02);
        float M = bm.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, x0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.x1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.y1 = matrix;
        this.x1.setLocalMatrix(matrix);
    }

    @Override // vy0
    public final void F() {
        ArrayList arrayList = this.v1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.F();
    }

    @Override // vy0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 13);
        arrayList.add(new kzb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = gyb.b5;
        arrayList.add(new kzb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (jzb) null, i));
        arrayList.add(new kzb(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.d5));
        mr8 mr8Var = this.h1;
        arrayList.add(new kzb(mr8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, i));
        arrayList.add(new kzb(mr8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, b20Var, gyb.c5));
        arrayList.add(new kzb(mr8Var, 0, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.k6));
        arrayList.add(new kzb(mr8Var, 0, new Class[]{avb.class}, new String[]{"imageView"}, (Drawable[]) null, (jzb) null, gyb.H6));
        return arrayList;
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            int v0 = gyb.v0(null, gyb.c5, false);
            int v02 = gyb.v0(null, gyb.b5, false);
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
            C0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // vy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.Y6));
        hashSet.add(Integer.valueOf(gyb.Z6));
    }

    public final void y0(View view) {
        mr8 mr8Var;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            mr8Var = this.h1;
            int i2 = 0;
            if (i >= mr8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? mr8Var.getPinnedHeader() : mr8Var.getChildAt(i);
            if ((pinnedHeader instanceof qr8) && (pinnedHeader.getTag(R.id.object_tag) instanceof rr8)) {
                qr8 qr8Var = (qr8) pinnedHeader;
                rr8 rr8Var = (rr8) pinnedHeader.getTag(R.id.object_tag);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (!Arrays.equals(pollAnswer.option, rr8Var.d) || ((pr8) this.r1.get(rr8Var)) == null) {
                            i3++;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            db7 db7Var = this.n1;
                            if (db7Var != null && db7Var.L2 && (message = db7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= db7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) db7Var.k.translatedPoll.b.get(i2);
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
                            qr8Var.a(str, arrayList, z0(rr8Var.d), rr8Var.a, rr8Var.a(), true);
                            qr8Var.setTag(R.id.object_tag, rr8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = mr8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(mr8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(mr8Var.getMeasuredHeight(), 0));
            View view3 = mr8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), mr8Var.q1.getMeasuredHeight());
            mr8Var.invalidate();
        }
        mr8Var.invalidate();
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
            rr8 rr8Var = (rr8) arrayList.get(i);
            if (rr8Var != null) {
                i2 += rr8Var.a;
                if (Arrays.equals(rr8Var.d, bArr)) {
                    i3 += rr8Var.a;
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
