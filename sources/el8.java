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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class el8 extends ny0 {
    public static final eo K1 = new eo("placeholderAlpha", (byte) 10);
    public LinearGradient A1;
    public Matrix B1;
    public float C1;
    public float D1;
    public boolean E1;
    public final RectF F1;
    public final bfc G1;
    public boolean H1;
    public int I1;
    public int J1;
    public final xk8 k1;
    public final al8 l1;
    public final Drawable m1;
    public final View n1;
    public final s30 o1;
    public AnimatorSet p1;
    public final n57 q1;
    public final aoc r1;
    public final r2c s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final on w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    /* JADX WARN: Multi-variable type inference failed */
    public el8(Context context, int i, n57 n57Var, ave aveVar) {
        super(1, aveVar, context, true);
        a9c a9cVar;
        dcf dcfVar;
        h1d h1dVar;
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
        this.q1 = n57Var;
        bfc bfcVar = (bfc) n57Var.k.media;
        this.G1 = bfcVar;
        this.r1 = bfcVar.poll;
        this.s1 = rd7.w1(this.a).n1(n57.E0(n57Var.k));
        ArrayList arrayList = new ArrayList();
        int size = bfcVar.results.results.size();
        Integer[] numArr = new Integer[size];
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            coc cocVar = bfcVar.results.results.get(i2);
            if (cocVar.voters != 0) {
                wpd wpdVar = new wpd();
                int i3 = cocVar.voters;
                i3 = i3 > 15 ? 10 : i3;
                for (int i4 = 0; i4 < i3; i4++) {
                    wpdVar.votes.add(new qfc());
                }
                int i5 = cocVar.voters;
                wpdVar.next_offset = i3 < i5 ? "empty" : null;
                wpdVar.count = i5;
                this.v1.add(new dl8(wpdVar, cocVar.option));
                pbe pbeVar = new pbe();
                pbeVar.peer = this.s1;
                pbeVar.id = this.q1.j1();
                pbeVar.limit = cocVar.voters <= 15 ? 15 : 10;
                pbeVar.option = cocVar.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(pbeVar, new gv0((KeyEvent.Callback) this, (Object) numArr, i2, (Object) arrayList, (Object) cocVar, (byte) 10)));
                numArr[i2] = valueOf;
                this.y1.add(valueOf);
            }
            i2++;
        }
        B0();
        Collections.sort(this.v1, new wk8(this));
        D0();
        Drawable mutate = context.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.c5, false), PorterDuff.Mode.MULTIPLY));
        qj3 qj3Var = new qj3(this, context);
        this.b = qj3Var;
        qj3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i6 = this.v0;
        viewGroup.setPadding(i6, 0, i6, 0);
        xk8 xk8Var = new xk8(this, context);
        this.k1 = xk8Var;
        xk8Var.setSections(false);
        wb3 wb3Var = new wb3();
        wb3Var.c = (short) 150;
        wb3Var.e = (short) 350;
        wb3Var.f = (short) 0;
        wb3Var.g = (short) 0;
        wb3Var.d = (short) 0;
        wb3Var.C = false;
        wb3Var.i = new OvershootInterpolator(1.1f);
        wb3Var.o = q33.h;
        xk8Var.setItemAnimator(wb3Var);
        xk8Var.setClipToPadding(false);
        getContext();
        xk8Var.setLayoutManager(new nt((byte) 12, 1, z));
        xk8Var.setHorizontalScrollBarEnabled(false);
        xk8Var.setVerticalScrollBarEnabled(false);
        xk8Var.setSectionsType(2);
        this.b.addView(xk8Var, f2i.e(-1, -1, 51));
        al8 al8Var = new al8(this, context, null == true ? 1 : 0);
        this.l1 = al8Var;
        xk8Var.setAdapter(al8Var);
        fwe.l(xk8Var, 21, eve.u5, null);
        xk8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        xk8Var.setOnScrollListener(new d67(this, (byte) 8));
        on onVar = new on(context);
        this.w1 = onVar;
        onVar.setTextSize(1, 18.0f);
        onVar.setTypeface(pm.o());
        onVar.setPadding(pm.M(21.0f), pm.M(5.0f), pm.M(14.0f), pm.M(21.0f));
        int i7 = eve.d5;
        fwe.X(onVar, i7, null);
        onVar.setTag(-33024);
        onVar.setLayoutParams(new l89(-1, -2));
        h1d h1dVar2 = this.r1.question;
        if (h1dVar2 != null) {
            n57 n57Var2 = this.q1;
            if (n57Var2 != null && n57Var2.M2 && (a9cVar = n57Var2.k) != null && (dcfVar = a9cVar.translatedPoll) != null && (h1dVar = dcfVar.a) != null) {
                h1dVar2 = h1dVar;
            }
            jq7.i(onVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h1dVar2.text);
            ut6.j(h1dVar2.entities, h1dVar2.text, spannableStringBuilder, -1);
            CharSequence m = lw3.m(spannableStringBuilder, onVar.getPaint().getFontMetricsInt(), false, null, 0);
            n57.Q5(m, h1dVar2.entities, onVar.getPaint().getFontMetricsInt(), false);
            onVar.setText(m);
        }
        s30 s30Var = new s30((byte) 4, context, this);
        this.o1 = s30Var;
        fwe.h(eve.b5, null, s30Var);
        s30Var.setBackButtonImage(R.drawable.ic_ab_back);
        fwe.l(s30Var, 1, i7, null);
        fwe.l(s30Var, 3, eve.C5, null);
        fwe.l(s30Var, 5, i7, null);
        fwe.l(s30Var, 6, eve.yj, null);
        s30Var.setOccupyStatusBar(false);
        s30Var.setAlpha(0.0f);
        s30Var.setTitle(md6.M0(2131746692, null));
        boolean z2 = this.r1.quiz;
        ioc iocVar = bfcVar.results;
        if (z2) {
            s30Var.setSubtitle(md6.G(iocVar.total_voters, "Answer", new Object[0]));
        } else {
            s30Var.setSubtitle(md6.G(iocVar.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(s30Var, f2i.c(-2.0f, -1));
        s30Var.setActionBarMenuOnItemClick(new yk8(this, null == true ? 1 : 0));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        fwe.h(eve.P5, null, view);
        this.b.addView(view, f2i.c(1.0f, -1));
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
            dl8 dl8Var = (dl8) arrayList.get(i);
            if (dl8Var != null) {
                i2 += dl8Var.a;
                if (Arrays.equals(dl8Var.d, bArr)) {
                    i3 += dl8Var.a;
                }
            }
            i++;
        }
        bfc bfcVar = this.G1;
        if (bfcVar.poll.multiple_choice) {
            i2 = bfcVar.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }

    public final void B0() {
        HashMap hashMap = this.u1;
        hashMap.clear();
        bfc bfcVar = (bfc) this.q1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.v1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            dl8 dl8Var = (dl8) arrayList2.get(i3);
            bl8 bl8Var = new bl8();
            arrayList.add(bl8Var);
            hashMap.put(dl8Var, bl8Var);
            if (!bfcVar.results.results.isEmpty()) {
                int size2 = bfcVar.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        if (Arrays.equals(dl8Var.d, bfcVar.results.results.get(i4).option)) {
                            float f = (r14.voters / bfcVar.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            bl8Var.a = f - i5;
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
        Collections.sort(arrayList, new pe7((byte) 13));
        int min = Math.min(i, arrayList.size());
        for (int i6 = 0; i6 < min; i6++) {
            ((bl8) arrayList.get(i6)).getClass();
        }
    }

    @Override // ny0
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
        xk8 xk8Var = this.k1;
        if (xk8Var.getChildCount() <= 0) {
            int paddingTop = xk8Var.getPaddingTop();
            this.x1 = paddingTop;
            xk8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        View childAt = xk8Var.getChildAt(0);
        k79 k79Var = (k79) xk8Var.J(childAt);
        int top = childAt.getTop();
        int M = pm.M(7.0f);
        if (top < pm.M(7.0f) || k79Var == null || k79Var.b() != 0) {
            top = M;
        }
        boolean z = top <= pm.M(12.0f);
        s30 s30Var = this.o1;
        Object tag = s30Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                s30Var.setTag(num);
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(s30Var, (Property<s30, Float>) property, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.n1, (Property<View, Float>) property, z ? 1.0f : 0.0f));
                this.p1.addListener(new rr7(this, (byte) 25));
                this.p1.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) xk8Var.getLayoutParams();
            h = op1.h(11.0f, layoutParams.topMargin, top);
            if (this.x1 == h) {
                this.x1 = h;
                xk8Var.setTopGlowOffset(h - layoutParams.topMargin);
                this.b.invalidate();
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            s30Var.setTag(num);
            animatorSet = this.p1;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.p1 = animatorSet22;
            animatorSet22.setDuration(180L);
            AnimatorSet animatorSet32 = this.p1;
            Property property2 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(s30Var, (Property<s30, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.n1, (Property<View, Float>) property2, z ? 1.0f : 0.0f));
            this.p1.addListener(new rr7(this, (byte) 25));
            this.p1.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) xk8Var.getLayoutParams();
        h = op1.h(11.0f, layoutParams2.topMargin, top);
        if (this.x1 == h) {
        }
    }

    public final void D0() {
        Paint paint = this.z1;
        if (paint == null) {
            return;
        }
        int v0 = eve.v0(null, eve.b5, false);
        int v02 = eve.v0(null, eve.c5, false);
        int y0 = pm.y0(v02, v0);
        paint.setColor(v02);
        float M = pm.M(500.0f);
        this.D1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, y0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.A1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.B1 = matrix;
        this.A1.setLocalMatrix(matrix);
    }

    @Override // ny0
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        p20 p20Var = new p20(this, (byte) 13);
        arrayList.add(new hwe(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = eve.b5;
        arrayList.add(new hwe(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (gwe) null, i));
        arrayList.add(new hwe(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.d5));
        xk8 xk8Var = this.k1;
        arrayList.add(new hwe(xk8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, p20Var, i));
        arrayList.add(new hwe(xk8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, p20Var, eve.c5));
        arrayList.add(new hwe(xk8Var, 0, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.k6));
        arrayList.add(new hwe(xk8Var, 0, new Class[]{wre.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, eve.H6));
        return arrayList;
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            int v0 = eve.v0(null, eve.c5, false);
            int v02 = eve.v0(null, eve.b5, false);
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
            xc4.g(e, true);
        }
    }

    @Override // ny0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.Y6));
        hashSet.add(Integer.valueOf(eve.Z6));
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final void z0(View view) {
        xk8 xk8Var;
        String str;
        ArrayList<wcc> arrayList;
        a9c a9cVar;
        int i = -2;
        while (true) {
            xk8Var = this.k1;
            int i2 = 0;
            if (i >= xk8Var.getChildCount()) {
                break;
            }
            View pinnedHeader = i == -2 ? view : i == -1 ? xk8Var.getPinnedHeader() : xk8Var.getChildAt(i);
            if ((pinnedHeader instanceof zk8) && (pinnedHeader.getTag(R.id.object_tag) instanceof dl8)) {
                zk8 zk8Var = (zk8) pinnedHeader;
                dl8 dl8Var = (dl8) pinnedHeader.getTag(R.id.object_tag);
                aoc aocVar = this.r1;
                int size = aocVar.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        boc bocVar = aocVar.answers.get(i3);
                        if (!Arrays.equals(bocVar.option, dl8Var.d) || ((bl8) this.u1.get(dl8Var)) == null) {
                            i3++;
                        } else {
                            h1d h1dVar = bocVar.text;
                            n57 n57Var = this.q1;
                            if (n57Var != null && n57Var.M2 && (a9cVar = n57Var.k) != null && a9cVar.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= n57Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    boc bocVar2 = (boc) n57Var.k.translatedPoll.b.get(i2);
                                    if (Arrays.equals(bocVar2.option, bocVar.option)) {
                                        h1dVar = bocVar2.text;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            if (h1dVar == null) {
                                str = "";
                                arrayList = null;
                            } else {
                                str = h1dVar.text;
                                arrayList = h1dVar.entities;
                            }
                            zk8Var.a(str, arrayList, A0(dl8Var.d), dl8Var.a, dl8Var.a(), true);
                            zk8Var.setTag(R.id.object_tag, dl8Var);
                        }
                    }
                }
            }
            i++;
        }
        View view2 = xk8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(xk8Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(xk8Var.getMeasuredHeight(), 0));
            View view3 = xk8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), xk8Var.t1.getMeasuredHeight());
            xk8Var.invalidate();
        }
        xk8Var.invalidate();
    }
}
