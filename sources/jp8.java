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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jp8 extends ly0 {
    public static final dn H1 = new dn("placeholderAlpha", (byte) 10);
    public float A1;
    public boolean B1;
    public final RectF C1;
    public final TLRPC.TL_messageMediaPoll D1;
    public boolean E1;
    public int F1;
    public int G1;
    public final dp8 h1;
    public final fp8 i1;
    public final Drawable j1;
    public final View k1;
    public final v20 l1;
    public AnimatorSet m1;
    public final e97 n1;
    public final TLRPC.Poll o1;
    public final TLRPC.InputPeer p1;
    public final HashSet q1;
    public final HashMap r1;
    public final ArrayList s1;
    public final om t1;
    public int u1;
    public final ArrayList v1;
    public final Paint w1;
    public LinearGradient x1;
    public Matrix y1;
    public float z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp8(Context context, int i, e97 e97Var, hvb hvbVar) {
        super(1, hvbVar, context, true);
        TLRPC.Message message;
        kcc kccVar;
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
        F();
        this.n1 = e97Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) e97Var.k.media;
        this.D1 = tL_messageMediaPoll;
        this.o1 = tL_messageMediaPoll.poll;
        this.p1 = kh7.s1(this.a).j1(e97.B0(e97Var.k));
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
                this.s1.add(new ip8(tL_messages_votesList, pollAnswerVoters.option));
                TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                tL_messages_getPollVotes.peer = this.p1;
                tL_messages_getPollVotes.id = this.n1.f1();
                tL_messages_getPollVotes.limit = pollAnswerVoters.voters <= 15 ? 15 : 10;
                tL_messages_getPollVotes.flags |= 1;
                tL_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getPollVotes, new dv0((KeyEvent.Callback) this, (Object) numArr, i4, (Object) arrayList, (Object) pollAnswerVoters, (byte) 10)));
                numArr[i4] = valueOf;
                this.v1.add(valueOf);
            }
            i4++;
            i3 = i2;
        }
        A0();
        Collections.sort(this.s1, new cp8(this));
        C0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.j1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.i5, false), PorterDuff.Mode.MULTIPLY));
        dl3 dl3Var = new dl3(this, context);
        this.b = dl3Var;
        dl3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i8 = this.s0;
        viewGroup.setPadding(i8, 0, i8, 0);
        dp8 dp8Var = new dp8(this, context);
        this.h1 = dp8Var;
        dp8Var.setSections(false);
        yd3 yd3Var = new yd3();
        yd3Var.c = (short) 150;
        yd3Var.e = (short) 350;
        yd3Var.f = (short) 0;
        yd3Var.g = (short) 0;
        yd3Var.d = (short) 0;
        yd3Var.C = false;
        yd3Var.i = new OvershootInterpolator(1.1f);
        yd3Var.o = j63.h;
        dp8Var.setItemAnimator(yd3Var);
        dp8Var.setClipToPadding(false);
        getContext();
        dp8Var.setLayoutManager(new ms((byte) 12, i3, z));
        dp8Var.setHorizontalScrollBarEnabled(false);
        dp8Var.setVerticalScrollBarEnabled(false);
        dp8Var.setSectionsType(2);
        this.b.addView(dp8Var, j0f.e(-1, -1, 51));
        fp8 fp8Var = new fp8(this, context);
        this.i1 = fp8Var;
        dp8Var.setAdapter(fp8Var);
        jwb.l(dp8Var, 21, lvb.A5, null);
        dp8Var.setOnItemClickListener(new l0(this, context, (byte) 18));
        dp8Var.setOnScrollListener(new qr7(this, (byte) 4));
        om omVar = new om(context);
        this.t1 = omVar;
        omVar.setTextSize(1, 18.0f);
        omVar.setTypeface(pl.o());
        omVar.setPadding(pl.M(21.0f), pl.M(5.0f), pl.M(14.0f), pl.M(21.0f));
        int i9 = lvb.j5;
        jwb.X(omVar, i9, null);
        omVar.setTag(-33024);
        omVar.setLayoutParams(new ge9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.o1.question;
        if (tL_textWithEntities2 != null) {
            e97 e97Var2 = this.n1;
            if (e97Var2 != null && e97Var2.L2 && (message = e97Var2.k) != null && (kccVar = message.translatedPoll) != null && (tL_textWithEntities = kccVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            rt7.i(omVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            sw6.h(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = ux3.m(spannableStringBuilder, omVar.getPaint().getFontMetricsInt(), false, null, 0);
            e97.C5(m, tL_textWithEntities2.entities, omVar.getPaint().getFontMetricsInt(), false);
            omVar.setText(m);
        }
        v20 v20Var = new v20((byte) 3, context, this);
        this.l1 = v20Var;
        jwb.h(lvb.h5, null, v20Var);
        v20Var.setBackButtonImage(R.drawable.ic_ab_back);
        jwb.l(v20Var, 1, i9, null);
        jwb.l(v20Var, 3, lvb.I5, null);
        jwb.l(v20Var, 5, i9, null);
        jwb.l(v20Var, 6, lvb.Gj, null);
        v20Var.setOccupyStatusBar(false);
        v20Var.setAlpha(0.0f);
        v20Var.setTitle(ag6.M0(2131746835, null));
        boolean z2 = this.o1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z2) {
            v20Var.setSubtitle(ag6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            v20Var.setSubtitle(ag6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(v20Var, j0f.c(-2.0f, -1));
        v20Var.setActionBarMenuOnItemClick(new hw5(this, (byte) 23));
        View view = new View(context);
        this.k1 = view;
        view.setAlpha(0.0f);
        jwb.h(lvb.V5, null, view);
        this.b.addView(view, j0f.c(1.0f, -1));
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
            ip8 ip8Var = (ip8) arrayList2.get(i3);
            gp8 gp8Var = new gp8();
            arrayList.add(gp8Var);
            hashMap.put(ip8Var, gp8Var);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(ip8Var.d, tL_messageMediaPoll.results.results.get(i4).option)) {
                            float f = (r14.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            gp8Var.a = f - i5;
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
        Collections.sort(arrayList, new cr7((byte) 7));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((gp8) arrayList.get(i6)).getClass();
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
        dp8 dp8Var = this.h1;
        if (dp8Var.getChildCount() <= 0) {
            int paddingTop = dp8Var.getPaddingTop();
            this.u1 = paddingTop;
            dp8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = dp8Var.getChildAt(0);
        dd9 dd9Var = (dd9) dp8Var.H(childAt);
        int top = childAt.getTop();
        int M = pl.M(7.0f);
        if (top < pl.M(7.0f) || dd9Var == null || dd9Var.b() != 0) {
            top = M;
        }
        boolean z = top <= pl.M(12.0f);
        v20 v20Var = this.l1;
        Object tag = v20Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                v20Var.setTag(num);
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(v20Var, (Property<v20, Float>) property, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property, z ? 1.0f : 0.0f));
                this.m1.addListener(new e58(this, (byte) 19));
                this.m1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dp8Var.getLayoutParams();
            A = a10.A(11.0f, layoutParams.topMargin, top);
            if (this.u1 == A) {
                this.u1 = A;
                dp8Var.setTopGlowOffset(A - layoutParams.topMargin);
                this.b.invalidate();
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            v20Var.setTag(num);
            animatorSet = this.m1;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.m1 = animatorSet22;
            animatorSet22.setDuration(180L);
            AnimatorSet animatorSet32 = this.m1;
            Property property2 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(v20Var, (Property<v20, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property2, z ? 1.0f : 0.0f));
            this.m1.addListener(new e58(this, (byte) 19));
            this.m1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) dp8Var.getLayoutParams();
        A = a10.A(11.0f, layoutParams2.topMargin, top);
        if (this.u1 == A) {
        }
    }

    public final void C0() {
        Paint paint = this.w1;
        if (paint == null) {
            return;
        }
        int w0 = lvb.w0(null, lvb.h5, false);
        int w02 = lvb.w0(null, lvb.i5, false);
        int x0 = pl.x0(w02, w0);
        paint.setColor(w02);
        float M = pl.M(500.0f);
        this.A1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{w02, x0, w02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.x1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.y1 = matrix;
        this.x1.setLocalMatrix(matrix);
    }

    @Override // ly0
    public final void E() {
        ArrayList arrayList = this.v1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.E();
    }

    @Override // ly0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        s10 s10Var = new s10(this, (byte) 13);
        arrayList.add(new lwb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.zj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.j1};
        int i = lvb.h5;
        arrayList.add(new lwb(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (kwb) null, i));
        arrayList.add(new lwb(this.l1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.j5));
        dp8 dp8Var = this.h1;
        arrayList.add(new lwb(dp8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, s10Var, i));
        arrayList.add(new lwb(dp8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, s10Var, lvb.i5));
        arrayList.add(new lwb(dp8Var, 0, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.q6));
        arrayList.add(new lwb(dp8Var, 0, new Class[]{dsb.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.N6));
        return arrayList;
    }

    @Override // ly0
    public final void l0() {
        try {
            super.l0();
            int w0 = lvb.w0(null, lvb.i5, false);
            int w02 = lvb.w0(null, lvb.h5, false);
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
            ef4.g(e, true);
        }
    }

    @Override // ly0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
    }

    public final void y0(View view) {
        dp8 dp8Var;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            dp8Var = this.h1;
            int i2 = 0;
            if (i >= dp8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? dp8Var.getPinnedHeader() : dp8Var.getChildAt(i);
            if ((pinnedHeader instanceof hp8) && (pinnedHeader.getTag(R.id.object_tag) instanceof ip8)) {
                hp8 hp8Var = (hp8) pinnedHeader;
                ip8 ip8Var = (ip8) pinnedHeader.getTag(R.id.object_tag);
                TLRPC.Poll poll = this.o1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (!Arrays.equals(pollAnswer.option, ip8Var.d) || ((gp8) this.r1.get(ip8Var)) == null) {
                            i3++;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            e97 e97Var = this.n1;
                            if (e97Var != null && e97Var.L2 && (message = e97Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= e97Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) e97Var.k.translatedPoll.b.get(i2);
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
                            hp8Var.a(str, arrayList, z0(ip8Var.d), ip8Var.a, ip8Var.a(), true);
                            hp8Var.setTag(R.id.object_tag, ip8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = dp8Var.q1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(dp8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(dp8Var.getMeasuredHeight(), 0));
            View view3 = dp8Var.q1;
            view3.layout(0, 0, view3.getMeasuredWidth(), dp8Var.q1.getMeasuredHeight());
            dp8Var.invalidate();
        }
        dp8Var.invalidate();
    }

    @Override // ly0
    public final boolean z() {
        return false;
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
            ip8 ip8Var = (ip8) arrayList.get(i);
            if (ip8Var != null) {
                i2 += ip8Var.a;
                if (Arrays.equals(ip8Var.d, bArr)) {
                    i3 += ip8Var.a;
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
