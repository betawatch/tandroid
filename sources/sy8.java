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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sy8 extends d01 {
    public static final po K1 = new po("placeholderAlpha", (byte) 10);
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
    public final ly8 k1;
    public final ny8 l1;
    public final Drawable m1;
    public final View n1;
    public final n40 o1;
    public AnimatorSet p1;
    public final hh7 q1;
    public final TLRPC.Poll r1;
    public final TLRPC.InputPeer s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final zn w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    public sy8(Context context, int i, hh7 hh7Var, bqd bqdVar) {
        super(1, bqdVar, context, true);
        TLRPC.Message message;
        w7e w7eVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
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
        this.q1 = hh7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) hh7Var.k.media;
        this.G1 = tL_messageMediaPoll;
        this.r1 = tL_messageMediaPoll.poll;
        this.s1 = wp7.w1(this.a).n1(hh7.E0(hh7Var.k));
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
                this.v1.add(new ry8(tL_messages_votesList, pollAnswerVoters.option));
                e6d e6dVar = new e6d();
                e6dVar.peer = this.s1;
                e6dVar.id = this.q1.i1();
                e6dVar.limit = pollAnswerVoters.voters <= 15 ? 15 : 10;
                e6dVar.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(e6dVar, new vw0((KeyEvent.Callback) this, (Object) numArr, i2, (Object) arrayList, (Object) pollAnswerVoters, (byte) 10)));
                numArr[i2] = valueOf;
                this.y1.add(valueOf);
            }
            i2++;
        }
        B0();
        Collections.sort(this.v1, new ky8(this));
        D0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.c5, false), PorterDuff.Mode.MULTIPLY));
        kp3 kp3Var = new kp3(this, context);
        this.b = kp3Var;
        kp3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i6 = this.v0;
        viewGroup.setPadding(i6, 0, i6, 0);
        ly8 ly8Var = new ly8(this, context);
        this.k1 = ly8Var;
        ly8Var.setSections(false);
        kh3 kh3Var = new kh3();
        kh3Var.c = (short) 150;
        kh3Var.e = (short) 350;
        kh3Var.f = (short) 0;
        kh3Var.g = (short) 0;
        kh3Var.d = (short) 0;
        kh3Var.C = false;
        kh3Var.i = new OvershootInterpolator(1.1f);
        kh3Var.o = c93.h;
        ly8Var.setItemAnimator(kh3Var);
        ly8Var.setClipToPadding(false);
        getContext();
        ly8Var.setLayoutManager(new yt((byte) 12, 1, z));
        ly8Var.setHorizontalScrollBarEnabled(false);
        ly8Var.setVerticalScrollBarEnabled(false);
        ly8Var.setSectionsType(2);
        this.b.addView(ly8Var, hyg.e(-1, -1, 51));
        ny8 ny8Var = new ny8(this, context);
        this.l1 = ny8Var;
        ly8Var.setAdapter(ny8Var);
        hrd.l(ly8Var, 21, fqd.u5, null);
        ly8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        ly8Var.setOnScrollListener(new nj7(this, (byte) 6));
        zn znVar = new zn(context);
        this.w1 = znVar;
        znVar.setTextSize(1, 18.0f);
        znVar.setTypeface(an.o());
        znVar.setPadding(an.M(21.0f), an.M(5.0f), an.M(14.0f), an.M(21.0f));
        int i7 = fqd.d5;
        hrd.X(znVar, i7, null);
        znVar.setTag(-33024);
        znVar.setLayoutParams(new co9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.r1.question;
        if (tL_textWithEntities2 != null) {
            hh7 hh7Var2 = this.q1;
            if (hh7Var2 != null && hh7Var2.M2 && (message = hh7Var2.k) != null && (w7eVar = message.translatedPoll) != null && (tL_textWithEntities = w7eVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            q28.i(znVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            c57.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = o24.m(spannableStringBuilder, znVar.getPaint().getFontMetricsInt(), false, null, 0);
            hh7.O5(m, tL_textWithEntities2.entities, znVar.getPaint().getFontMetricsInt(), false);
            znVar.setText(m);
        }
        n40 n40Var = new n40((byte) 3, context, this);
        this.o1 = n40Var;
        hrd.h(fqd.b5, null, n40Var);
        n40Var.setBackButtonImage(R.drawable.ic_ab_back);
        hrd.l(n40Var, 1, i7, null);
        hrd.l(n40Var, 3, fqd.C5, null);
        hrd.l(n40Var, 5, i7, null);
        hrd.l(n40Var, 6, fqd.yj, null);
        n40Var.setOccupyStatusBar(false);
        n40Var.setAlpha(0.0f);
        n40Var.setTitle(oo6.M0(2131746725, null));
        boolean z2 = this.r1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z2) {
            n40Var.setSubtitle(oo6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            n40Var.setSubtitle(oo6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(n40Var, hyg.c(-2.0f, -1));
        n40Var.setActionBarMenuOnItemClick(new r46(this, (byte) 23));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        hrd.h(fqd.P5, null, view);
        this.b.addView(view, hyg.c(1.0f, -1));
    }

    public final int A0(byte[] bArr) {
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
            ry8 ry8Var = (ry8) arrayList.get(i);
            if (ry8Var != null) {
                i2 += ry8Var.a;
                if (Arrays.equals(ry8Var.d, bArr)) {
                    i3 += ry8Var.a;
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

    public final void B0() {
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
            ry8 ry8Var = (ry8) arrayList2.get(i3);
            oy8 oy8Var = new oy8();
            arrayList.add(oy8Var);
            hashMap.put(ry8Var, oy8Var);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(ry8Var.d, tL_messageMediaPoll.results.results.get(i4).option)) {
                            float f = (r14.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            oy8Var.a = f - i5;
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
        Collections.sort(arrayList, new ev7((byte) 9));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((oy8) arrayList.get(i6)).getClass();
        }
    }

    @Override // d01
    public final void C() {
        ArrayList arrayList = this.y1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.C();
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
        int h;
        AnimatorSet animatorSet;
        ly8 ly8Var = this.k1;
        if (ly8Var.getChildCount() <= 0) {
            int paddingTop = ly8Var.getPaddingTop();
            this.x1 = paddingTop;
            ly8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = ly8Var.getChildAt(0);
        zm9 zm9Var = (zm9) ly8Var.J(childAt);
        int top = childAt.getTop();
        int M = an.M(7.0f);
        if (top < an.M(7.0f) || zm9Var == null || zm9Var.b() != 0) {
            top = M;
        }
        boolean z = top <= an.M(12.0f);
        n40 n40Var = this.o1;
        Object tag = n40Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                n40Var.setTag(num);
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(n40Var, (Property<n40, Float>) property, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.n1, (Property<View, Float>) property, z ? 1.0f : 0.0f));
                this.p1.addListener(new v48(this, (byte) 24));
                this.p1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ly8Var.getLayoutParams();
            h = wr1.h(11.0f, layoutParams.topMargin, top);
            if (this.x1 == h) {
                this.x1 = h;
                ly8Var.setTopGlowOffset(h - layoutParams.topMargin);
                this.b.invalidate();
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            n40Var.setTag(num);
            animatorSet = this.p1;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.p1 = animatorSet22;
            animatorSet22.setDuration(180L);
            AnimatorSet animatorSet32 = this.p1;
            Property property2 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(n40Var, (Property<n40, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.n1, (Property<View, Float>) property2, z ? 1.0f : 0.0f));
            this.p1.addListener(new v48(this, (byte) 24));
            this.p1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ly8Var.getLayoutParams();
        h = wr1.h(11.0f, layoutParams2.topMargin, top);
        if (this.x1 == h) {
        }
    }

    public final void D0() {
        Paint paint = this.z1;
        if (paint == null) {
            return;
        }
        int v0 = fqd.v0(null, fqd.b5, false);
        int v02 = fqd.v0(null, fqd.c5, false);
        int y0 = an.y0(v02, v0);
        paint.setColor(v02);
        float M = an.M(500.0f);
        this.D1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, y0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.A1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.B1 = matrix;
        this.A1.setLocalMatrix(matrix);
    }

    @Override // d01
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 13);
        arrayList.add(new jrd(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = fqd.b5;
        arrayList.add(new jrd(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (ird) null, i));
        arrayList.add(new jrd(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.d5));
        ly8 ly8Var = this.k1;
        arrayList.add(new jrd(ly8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, k30Var, i));
        arrayList.add(new jrd(ly8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, k30Var, fqd.c5));
        arrayList.add(new jrd(ly8Var, 0, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.k6));
        arrayList.add(new jrd(ly8Var, 0, new Class[]{ymd.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.H6));
        return arrayList;
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            int v0 = fqd.v0(null, fqd.c5, false);
            int v02 = fqd.v0(null, fqd.b5, false);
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
            D0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.Y6));
        hashSet.add(Integer.valueOf(fqd.Z6));
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0(View view) {
        ly8 ly8Var;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            ly8Var = this.k1;
            int i2 = 0;
            if (i >= ly8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? ly8Var.getPinnedHeader() : ly8Var.getChildAt(i);
            if ((pinnedHeader instanceof qy8) && (pinnedHeader.getTag(R.id.object_tag) instanceof ry8)) {
                qy8 qy8Var = (qy8) pinnedHeader;
                ry8 ry8Var = (ry8) pinnedHeader.getTag(R.id.object_tag);
                TLRPC.Poll poll = this.r1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (!Arrays.equals(pollAnswer.option, ry8Var.d) || ((oy8) this.u1.get(ry8Var)) == null) {
                            i3++;
                        } else {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            hh7 hh7Var = this.q1;
                            if (hh7Var != null && hh7Var.M2 && (message = hh7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= hh7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) hh7Var.k.translatedPoll.b.get(i2);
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
                            qy8Var.a(str, arrayList, A0(ry8Var.d), ry8Var.a, ry8Var.a(), true);
                            qy8Var.setTag(R.id.object_tag, ry8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = ly8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(ly8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ly8Var.getMeasuredHeight(), 0));
            View view3 = ly8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), ly8Var.t1.getMeasuredHeight());
            ly8Var.invalidate();
        }
        ly8Var.invalidate();
    }
}
