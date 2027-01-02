package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.text.style.CharacterStyle;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements xue {
    public static final /* synthetic */ int m0 = 0;
    public final TextPaint H;
    public final Paint I;
    public final RectF J;
    public long K;
    public int L;
    public String M;
    public int N;
    public int O;
    public ArrayList P;
    public Runnable Q;
    public Runnable R;
    public long S;
    public float T;
    public boolean U;
    public final boolean V;
    public CharSequence W;
    public byte a;
    public int a0;
    public final qf1 b;
    public final ShapeDrawable b0;
    public final TextView c;
    public final ave c0;
    public final TextView d;
    public boolean d0;
    public final ImageView e;
    public final ArrayList e0;
    public final p39 f;
    public final ArrayList f0;
    public final ArrayList g0;
    public final vf0 h;
    public int h0;
    public StaticLayout i0;
    public StaticLayout j0;
    public float k0;
    public float l0;
    public final LinearLayout n;
    public int r;
    public final org.telegram.ui.ActionBar.e s;
    public Object w;
    public Object x;
    public final int y;

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, ave aveVar) {
        super(context);
        this.a = (byte) 0;
        this.y = yhf.w0;
        this.O = -1;
        this.a0 = 1;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = pm.M(8.0f);
        this.k0 = 1.0f;
        this.c0 = aveVar;
        this.s = eVar;
        this.V = z;
        qf1 qf1Var = new qf1(this, context, aveVar);
        this.b = qf1Var;
        qf1Var.setTextSize(1, 15.0f);
        int i = eve.qj;
        fwe.X(qf1Var, i, aveVar);
        int i2 = eve.pj;
        fwe.G(qf1Var, i2, aveVar);
        qf1Var.setMovementMethod(new bgf(this));
        addView(qf1Var, f2i.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        fwe.X(textView, i, aveVar);
        fwe.G(textView, i2, aveVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new lm((byte) 0));
        addView(textView, f2i.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        p39 p39Var = new p39(context);
        this.f = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = eve.oj;
        i(i3, "info1", true);
        i(i3, "info2", true);
        i(i, "luc12", false);
        i(i, "luc11", false);
        i(i, "luc10", false);
        i(i, "luc9", false);
        i(i, "luc8", false);
        i(i, "luc7", false);
        i(i, "luc6", false);
        i(i, "luc5", false);
        i(i, "luc4", false);
        i(i, "luc3", false);
        i(i, "luc2", false);
        i(i, "luc1", false);
        i(i, "Oval", false);
        addView(p39Var, f2i.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        this.h = vf0Var;
        vf0Var.setRoundRadius(pm.M(15.0f));
        addView(vf0Var, f2i.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(eve.W(eve.u0(i2, aveVar) & 587202559, pm.M(2.0f), pm.M(2.0f)));
        addView(linearLayout, f2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new zff(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        fwe.s(imageView, i2, aveVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, f2i.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        sr2.s(textView2, 1, 14.0f);
        qm8.y(textView2, i2, aveVar, null, 2131743236);
        linearLayout.addView(textView2, f2i.t(-2, -2, 19, 6, 4, 8, 4));
        this.J = new RectF(pm.M(15.0f), pm.M(15.0f), pm.M(33.0f), pm.M(33.0f));
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(eve.u0(i, aveVar));
        TextPaint textPaint = new TextPaint(1);
        this.H = textPaint;
        textPaint.setTextSize(pm.M(12.0f));
        textPaint.setTypeface(pm.o());
        textPaint.setColor(eve.u0(i, aveVar));
        setWillNotDraw(false);
        this.b0 = eve.Z(pm.M(10.0f), eve.u0(i3, aveVar));
        setOnTouchListener(new a42((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.oj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.O;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && rd7.w1(this.y).L0.isEmpty()) || (i = this.O) == 83 || i == 85) {
            return true;
        }
        return i == 88 && (obj = this.x) != null && ((Integer) obj).intValue() > 0;
    }

    public void d(boolean z, int i) {
        if (getVisibility() == 0 && this.U) {
            this.w = null;
            this.x = null;
            this.U = false;
            Runnable runnable = this.Q;
            if (runnable != null) {
                if (z) {
                    runnable.run();
                }
                this.Q = null;
            }
            Runnable runnable2 = this.R;
            if (runnable2 != null) {
                if (!z) {
                    runnable2.run();
                }
                this.R = null;
            }
            int i2 = this.O;
            if (i2 == 0 || i2 == 1 || i2 == 95 || i2 == 26 || i2 == 27) {
                for (int i3 = 0; i3 < this.P.size(); i3++) {
                    long longValue = ((Long) this.P.get(i3)).longValue();
                    rd7 w1 = rd7.w1(this.y);
                    int i4 = this.O;
                    boolean z2 = i4 == 0 || i4 == 26;
                    krb krbVar = (krb) w1.W.f(longValue);
                    if (krbVar != null) {
                        if (z2) {
                            w1.A0.l(longValue);
                        } else {
                            w1.z0.l(longValue);
                            if (!z) {
                                w1.y.add(krbVar);
                                w1.m5(null);
                            }
                        }
                        if (!z) {
                            w1.getNotificationCenter().k(jq7.r, Boolean.TRUE);
                        }
                    }
                    g(longValue, this.O);
                }
            }
            boolean z3 = this.V;
            if (i == 0) {
                setEnterOffset((z3 ? -1.0f : 1.0f) * (this.h0 + this.r));
                setVisibility(4);
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            if (i == 1) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this, "enterOffset", (z3 ? -1.0f : 1.0f) * (this.h0 + this.r)));
                animatorSet.setDuration(250L);
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<UndoView, Float>) View.SCALE_X, 0.8f), ObjectAnimator.ofFloat(this, (Property<UndoView, Float>) View.SCALE_Y, 0.8f), ObjectAnimator.ofFloat(this, (Property<UndoView, Float>) View.ALPHA, 0.0f));
                animatorSet.setDuration(180L);
            }
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.addListener(new qna(this, (byte) 24));
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.T == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        float measuredHeight = (getMeasuredHeight() - this.l0) + pm.M(9.0f);
        if (measuredHeight > 0.0f) {
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
            super.dispatchDraw(canvas);
        }
        canvas.restore();
    }

    public final boolean e() {
        int i = this.O;
        return i == 12 || i == 15 || i == 24 || i == 74 || i == 83;
    }

    public final boolean f() {
        int i = this.O;
        return i == 6 || i == 3 || i == 5 || i == 7 || i == 8 || i == 87 || i == 9 || i == 10 || i == 13 || i == 14 || i == 19 || i == 20 || i == 21 || i == 22 || i == 23 || i == 30 || i == 31 || i == 32 || i == 102 || i == 33 || i == 34 || i == 35 || i == 36 || i == 74 || i == 37 || i == 38 || i == 39 || i == 40 || i == 42 || i == 43 || i == 77 || i == 44 || i == 78 || i == 79 || i == 100 || i == 101 || i == 83;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.b0;
    }

    public Object getCurrentInfoObject() {
        return this.w;
    }

    public float getEnterOffset() {
        return this.l0;
    }

    public View getUndoButton() {
        return this.n;
    }

    public final void h(int i, int i2) {
        this.d0 = true;
        eve.B1(-115203550, this.b0);
        qf1 qf1Var = this.b;
        fwe.q(qf1Var);
        int i3 = eve.pj;
        ave aveVar = this.c0;
        fwe.G(qf1Var, i3, aveVar);
        TextView textView = this.c;
        fwe.q(textView);
        fwe.G(textView, i3, aveVar);
        qf1Var.setTextColor(-1);
        textView.setTextColor(-1);
        ArrayList arrayList = this.e0;
        int indexOf = arrayList.indexOf("info1");
        ArrayList arrayList2 = this.g0;
        ArrayList arrayList3 = this.f0;
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            arrayList3.remove(indexOf);
            arrayList2.remove(indexOf);
        }
        int indexOf2 = arrayList.indexOf("info2");
        if (indexOf2 >= 0) {
            arrayList.remove(indexOf2);
            arrayList3.remove(indexOf2);
            arrayList2.remove(indexOf2);
        }
        p39 p39Var = this.f;
        p39Var.h(-14540254, "info1");
        p39Var.h(-14540254, "info2");
    }

    public final void i(int i, String str, boolean z) {
        ArrayList arrayList = this.e0;
        int indexOf = arrayList.indexOf(str);
        ArrayList arrayList2 = this.g0;
        ArrayList arrayList3 = this.f0;
        if (indexOf >= 0) {
            arrayList3.set(indexOf, Integer.valueOf(i));
            arrayList2.set(indexOf, Boolean.valueOf(z));
        } else {
            arrayList.add(str);
            arrayList3.add(Integer.valueOf(i));
            arrayList2.add(Boolean.valueOf(z));
        }
        int u0 = eve.u0(i, this.c0);
        if (z) {
            u0 |= -16777216;
        }
        this.f.h(u0, str);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.b.invalidate();
        this.f.invalidate();
    }

    public final void j(int i, long j, Runnable runnable) {
        k(j, i, null, null, runnable, null);
    }

    public void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(j));
        n(arrayList, i, obj, obj2, runnable, runnable2);
    }

    public final void l(long j, int i, Runnable runnable, Runnable runnable2) {
        k(j, i, null, null, runnable, runnable2);
    }

    public final void m(long j, Object obj, int i) {
        k(j, i, obj, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x170b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x172d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x180f  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x16ef  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x1768  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        qf1 qf1Var;
        TextView textView;
        int i2;
        boolean z;
        long j;
        int i3;
        int M;
        CharSequence X2;
        int i4;
        SpannableStringBuilder W2;
        SpannableStringBuilder W22;
        CharSequence L0;
        String str;
        int i5;
        int i6;
        int i7;
        if (!pm.H3() && ((i7 = this.O) == 52 || i7 == 56 || i7 == 57 || i7 == 58 || i7 == 59 || i7 == 60 || i7 == 80 || i7 == 33)) {
            return;
        }
        Runnable runnable3 = this.Q;
        if (runnable3 != null) {
            runnable3.run();
        }
        this.U = true;
        this.Q = runnable;
        this.R = runnable2;
        this.P = arrayList;
        Long l = (Long) arrayList.get(0);
        long longValue = l.longValue();
        this.O = i;
        this.K = 5000L;
        this.w = obj;
        this.x = obj2;
        this.S = SystemClock.elapsedRealtime();
        String L02 = md6.L0(2131743236);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        p39 p39Var = this.f;
        p39Var.setPadding(0, 0, 0, 0);
        p39Var.setScaleX(1.0f);
        p39Var.setScaleY(1.0f);
        qf1 qf1Var2 = this.b;
        qf1Var2.setTextSize(1, 15.0f);
        vf0 vf0Var = this.h;
        vf0Var.setVisibility(8);
        qf1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = pm.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) qf1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = pm.M(13.0f);
        layoutParams.bottomMargin = 0;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) p39Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = pm.M(3.0f);
        layoutParams2.width = pm.M(54.0f);
        layoutParams2.height = -2;
        qf1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new zff(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new agf((byte) 0));
            movementMethod = null;
        }
        qf1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i8 = this.y;
        int i9 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                X2 = md6.L0(2131744773);
                CharSequence U2 = pm.U2(md6.L0(2131744772), runnable);
                this.Q = null;
                this.K = 4000L;
                L0 = U2;
                i4 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                X2 = md6.L0(2131745751);
                L0 = md6.Y(2131745736, "ReportSentInfo", new Object[0]);
                this.K = 4000L;
                i4 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    w8d w8dVar = (w8d) obj;
                    SpannableStringBuilder X22 = lc2.W((jlb) obj2) ? pm.X2(md6.Y(2131742825, "VoipChannelInvitedUser", hif.j(w8dVar))) : pm.X2(md6.Y(2131742717, "VoipGroupInvitedUser", hif.j(w8dVar)));
                    md0 md0Var = new md0();
                    md0Var.s(pm.M(12.0f));
                    md0Var.p(w8dVar);
                    vf0Var.h(w8dVar, md0Var);
                    vf0Var.setVisibility(0);
                    this.K = 3000L;
                    X2 = X22;
                } else if (i == 44) {
                    jlb jlbVar = (jlb) obj2;
                    if (obj instanceof w8d) {
                        w8d w8dVar2 = (w8d) obj;
                        X2 = lc2.W(jlbVar) ? pm.X2(md6.Z(2131742796, hif.j(w8dVar2))) : pm.X2(md6.Z(2131742773, hif.j(w8dVar2)));
                    } else if (obj instanceof jlb) {
                        boolean W = lc2.W(jlbVar);
                        String str2 = ((jlb) obj).title;
                        X2 = W ? pm.X2(md6.Z(2131742833, str2)) : pm.X2(md6.Z(2131742790, str2));
                    } else {
                        X2 = "";
                    }
                    md0 md0Var2 = new md0();
                    md0Var2.s(pm.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    md0Var2.q(tLObject);
                    vf0Var.h(tLObject, md0Var2);
                    vf0Var.setVisibility(0);
                    this.K = 3000L;
                } else if (i == 37) {
                    md0 md0Var3 = new md0();
                    md0Var3.s(pm.M(12.0f));
                    if (obj instanceof w8d) {
                        w8d w8dVar3 = (w8d) obj;
                        md0Var3.p(w8dVar3);
                        vf0Var.h(w8dVar3, md0Var3);
                        str = wu2.o(w8dVar3.first_name, w8dVar3.last_name);
                    } else {
                        jlb jlbVar2 = (jlb) obj;
                        md0Var3.o(jlbVar2);
                        vf0Var.h(jlbVar2, md0Var3);
                        str = jlbVar2.title;
                    }
                    if (lc2.W((jlb) obj2)) {
                        i5 = 0;
                        X2 = pm.X2(md6.Y(2131742797, "VoipChannelUserChanged", str));
                    } else {
                        i5 = 0;
                        X2 = pm.X2(md6.Y(2131742658, "VoipGroupUserChanged", str));
                    }
                    vf0Var.setVisibility(i5);
                    this.K = 3000L;
                } else {
                    if (i == 33) {
                        X2 = md6.L0(2131742735);
                        this.K = 3000L;
                        qf1Var = qf1Var2;
                        i4 = R.raw.voip_invite;
                    } else {
                        byte b = 9;
                        if (i == 77) {
                            X2 = (CharSequence) obj;
                            this.K = 5000L;
                            if (this.s == null || !(obj2 instanceof a9c)) {
                                qf1Var = qf1Var2;
                            } else {
                                setOnTouchListener(null);
                                qf1Var = qf1Var2;
                                qf1Var.setMovementMethod(null);
                                setOnClickListener(new ppe(this, (a9c) obj2, b));
                            }
                            i4 = R.raw.payment_success;
                        } else {
                            qf1Var = qf1Var2;
                            if (i == 30) {
                                X2 = pm.X2(md6.Y(2131742660, "VoipGroupUserCantNowSpeak", obj instanceof w8d ? hif.j((w8d) obj) : ((jlb) obj).title));
                                this.K = 3000L;
                            } else if (i == 35) {
                                X2 = pm.X2(md6.Y(2131742659, "VoipGroupUserCantNowSpeakForYou", obj instanceof w8d ? hif.j((w8d) obj) : obj instanceof jlb ? ((jlb) obj).title : ""));
                                this.K = 3000L;
                            } else {
                                if (i == 31) {
                                    X2 = pm.X2(md6.Y(2131742662, "VoipGroupUserCanNowSpeak", obj instanceof w8d ? hif.j((w8d) obj) : ((jlb) obj).title));
                                    this.K = 3000L;
                                } else if (i == 38) {
                                    X2 = obj instanceof jlb ? pm.X2(md6.Y(2131742650, "VoipGroupYouCanNowSpeakIn", ((jlb) obj).title)) : pm.X2(md6.L0(2131742651));
                                    this.K = 3000L;
                                    i4 = R.raw.voip_allow_talk;
                                } else if (i == 42) {
                                    X2 = lc2.W((jlb) obj) ? pm.X2(md6.L0(2131742806)) : pm.X2(md6.L0(2131742681));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_mute;
                                } else if (i == 43) {
                                    X2 = lc2.W((jlb) obj) ? pm.X2(md6.L0(2131742805)) : pm.X2(md6.L0(2131742680));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_unmute;
                                } else {
                                    int i10 = this.O;
                                    if (i10 == 39 || i10 == 100) {
                                        X2 = pm.X2(md6.L0(i10 == 39 ? 2131742743 : 2131742654));
                                        this.K = 3000L;
                                        i4 = R.raw.voip_record_start;
                                    } else if (i10 == 40 || i10 == 101) {
                                        String L03 = md6.L0(i10 == 40 ? 2131742744 : 2131742655);
                                        this.K = 4000L;
                                        qf1Var.setMovementMethod(new lm((byte) 0));
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                        int indexOf = L03.indexOf("**");
                                        int lastIndexOf = L03.lastIndexOf("**");
                                        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                            try {
                                                spannableStringBuilder.setSpan(new dff("tg://openmessage?user_id=" + yhf.h(i8).e()), indexOf, lastIndexOf - 2, 33);
                                            } catch (Exception e) {
                                                xc4.f(e);
                                            }
                                        }
                                        i4 = R.raw.voip_record_saved;
                                        X2 = spannableStringBuilder;
                                    } else if (i == 36) {
                                        X2 = pm.X2(md6.Y(2131742661, "VoipGroupUserCanNowSpeakForYou", obj instanceof w8d ? hif.j((w8d) obj) : ((jlb) obj).title));
                                        this.K = 3000L;
                                    } else if (i == 32 || i == 102) {
                                        String j2 = obj instanceof w8d ? hif.j((w8d) obj) : ((jlb) obj).title;
                                        X2 = i == 102 ? pm.X2(md6.Z(2131742770, j2)) : pm.X2(md6.Z(2131742690, j2));
                                        this.K = 3000L;
                                        i4 = R.raw.ic_ban;
                                    } else if (i == 9 || i == 10) {
                                        w8d w8dVar4 = (w8d) obj;
                                        X2 = i == 9 ? pm.X2(md6.Y(2131751218, "EditAdminTransferChannelToast", hif.j(w8dVar4))) : pm.X2(md6.Y(2131751217, "EditAdminTransferGroupToast", hif.j(w8dVar4)));
                                        i4 = R.raw.contact_check;
                                    } else {
                                        if (i == 8) {
                                            X2 = md6.Y(2131747366, "NowInContacts", hif.j((w8d) obj));
                                        } else if (i == 87) {
                                            X2 = md6.Z(2131746141, new Object[0]);
                                        } else if (i == 22) {
                                            if (pth.D(longValue)) {
                                                X2 = obj == null ? md6.L0(2131748316) : md6.L0(2131748315);
                                            } else {
                                                jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(-longValue));
                                                X2 = (!lc2.T(O0) || O0.megagroup) ? obj == null ? md6.L0(2131748318) : md6.L0(2131748317) : obj == null ? md6.L0(2131748320) : md6.L0(2131748319);
                                            }
                                        } else if (i == 23) {
                                            X2 = md6.L0(2131752118);
                                        } else {
                                            if (i == 6) {
                                                X2 = md6.L0(2131754122);
                                                L0 = md6.L0(2131754121);
                                                i4 = R.raw.chats_swipearchive;
                                                i9 = 48;
                                            } else {
                                                if (i10 == 13) {
                                                    X2 = md6.L0(2131745975);
                                                    L0 = md6.L0(2131745974);
                                                    i4 = R.raw.wallet_congrats;
                                                } else {
                                                    if (i10 != 14) {
                                                        if (i == 7) {
                                                            X2 = md6.L0(2131754105);
                                                            if (rd7.w1(i8).L0.isEmpty()) {
                                                                L0 = md6.L0(2131754104);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        } else if (i == 20 || i == 21) {
                                                            xc7 xc7Var = (xc7) obj2;
                                                            Spannable Q5 = n57.Q5(lw3.l(xc7Var.b, qf1Var.getPaint().getFontMetricsInt(), false), xc7Var.c, qf1Var.getPaint().getFontMetricsInt(), false);
                                                            this.a = xc7Var.n ? (byte) 26 : (byte) 0;
                                                            if (longValue != 0) {
                                                                if (pth.B(longValue)) {
                                                                    longValue = rd7.w1(i8).c1(Integer.valueOf(pth.h(longValue))).user_id;
                                                                }
                                                                if (pth.D(longValue)) {
                                                                    w8d b2 = rd7.w1(i8).b2(Long.valueOf(longValue));
                                                                    String j3 = hif.j(b2);
                                                                    if (hif.D(b2)) {
                                                                        j3 = md6.L0(2131745430);
                                                                    } else if (hif.B(b2)) {
                                                                        j3 = md6.L0(2131745795);
                                                                    }
                                                                    W22 = i == 20 ? pm.W2(md6.U(2131750616, j3, Q5)) : pm.W2(md6.U(2131750615, j3, Q5));
                                                                } else {
                                                                    jlb O02 = rd7.w1(i8).O0(Long.valueOf(-longValue));
                                                                    W22 = i == 20 ? pm.W2(md6.U(2131750722, O02.title, Q5)) : pm.W2(md6.U(2131750721, O02.title, Q5));
                                                                }
                                                                W2 = W22;
                                                            } else {
                                                                W2 = i == 20 ? pm.W2(md6.U(2131750718, md6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), Q5)) : pm.W2(md6.U(2131750717, md6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), Q5));
                                                            }
                                                            i4 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                            X2 = W2;
                                                        } else if (i == 19) {
                                                            X2 = this.W;
                                                            i4 = R.raw.ic_delete;
                                                        } else if (i == 82) {
                                                            X2 = md6.L0(((vp6) obj).b ? 2131753907 : 2131753912);
                                                            i4 = 0;
                                                        } else if (i == 78 || i == 79) {
                                                            int intValue = ((Integer) obj).intValue();
                                                            X2 = i == 78 ? md6.G(intValue, "PinnedDialogsCount", new Object[0]) : md6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                            i4 = this.O == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                            if (obj2 instanceof Integer) {
                                                                this.K = ((Integer) obj2).intValue();
                                                            }
                                                        } else {
                                                            X2 = i == 3 ? md6.L0(2131752170) : md6.L0(2131752104);
                                                            if (rd7.w1(i8).L0.isEmpty()) {
                                                                L0 = md6.L0(2131752169);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append((Object) qf1Var.getText());
                                                        sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                        pm.k2(sb.toString());
                                                        if (!e()) {
                                                            int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                            if (measuredWidth == 0) {
                                                                measuredWidth = pm.q.x;
                                                            }
                                                            measureChildWithMargins(textView3, qm8.g(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                            this.r = pm.M(37.0f) + textView3.getMeasuredHeight();
                                                        } else if (c()) {
                                                            this.r = pm.M(52.0f);
                                                        } else if (getParent() instanceof ViewGroup) {
                                                            ViewGroup viewGroup = (ViewGroup) getParent();
                                                            int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                            if (measuredWidth2 <= 0) {
                                                                measuredWidth2 = pm.q.x;
                                                            }
                                                            View view = qf1Var;
                                                            measureChildWithMargins(view, qm8.g(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                            int measuredHeight = view.getMeasuredHeight();
                                                            int i11 = this.O;
                                                            int M2 = pm.M((i11 == 16 || i11 == 17 || i11 == 18 || i11 == 84 || i11 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                            this.r = M2;
                                                            int i12 = this.O;
                                                            if (i12 == 18) {
                                                                this.r = Math.max(M2, pm.M(52.0f));
                                                            } else if (i12 == 25) {
                                                                this.r = Math.max(M2, pm.M(50.0f));
                                                            } else if (z) {
                                                                this.r = M2 - pm.M(8.0f);
                                                            }
                                                        }
                                                        if (getVisibility() == 0) {
                                                            setVisibility(0);
                                                            setEnterOffset((this.V ? -1.0f : 1.0f) * (this.h0 + this.r));
                                                            AnimatorSet animatorSet = new AnimatorSet();
                                                            boolean z2 = this.V;
                                                            animatorSet.playTogether(ObjectAnimator.ofFloat(this, "enterOffset", (z2 ? -1.0f : 1.0f) * (this.h0 + this.r), z2 ? 1.0f : -1.0f));
                                                            animatorSet.setInterpolator(new DecelerateInterpolator());
                                                            animatorSet.setDuration(180L);
                                                            animatorSet.start();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    X2 = md6.L0(2131745973);
                                                    L0 = md6.L0(2131745972);
                                                    i4 = R.raw.wallet_science;
                                                }
                                                i9 = 44;
                                            }
                                            qf1Var.setText(X2);
                                            if (i4 == 0) {
                                                p39Var.e(i4, i9, i9);
                                                n39 animatedDrawable = p39Var.getAnimatedDrawable();
                                                animatedDrawable.h = false;
                                                animatedDrawable.L(animatedDrawable.o());
                                                p39Var.setVisibility(0);
                                                p39Var.setProgress(0.0f);
                                                p39Var.d();
                                            } else {
                                                p39Var.setVisibility(8);
                                            }
                                            if (L0 == null) {
                                                layoutParams.leftMargin = pm.M(58.0f);
                                                layoutParams.topMargin = pm.M(6.0f);
                                                layoutParams.rightMargin = pm.M(8.0f);
                                                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = pm.M(8.0f);
                                                textView3.setText(L0);
                                                textView3.setVisibility(0);
                                                qf1Var.setTextSize(1, 14.0f);
                                                qf1Var.setTypeface(pm.o());
                                                i6 = 8;
                                            } else {
                                                layoutParams.leftMargin = pm.M(58.0f);
                                                layoutParams.topMargin = pm.M(13.0f);
                                                layoutParams.rightMargin = pm.M(8.0f);
                                                i6 = 8;
                                                textView3.setVisibility(8);
                                                qf1Var.setTextSize(1, 15.0f);
                                                qf1Var.setTypeface(Typeface.DEFAULT);
                                            }
                                            linearLayout.setVisibility(i6);
                                        }
                                        i4 = R.raw.contact_check;
                                    }
                                    i9 = 36;
                                }
                                i4 = R.raw.voip_unmuted;
                            }
                            i4 = R.raw.voip_muted;
                        }
                    }
                    L0 = null;
                    qf1Var.setText(X2);
                    if (i4 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i6);
                }
                qf1Var = qf1Var2;
                i4 = 0;
                L0 = null;
                qf1Var.setText(X2);
                if (i4 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i6);
            }
            qf1Var = qf1Var2;
            qf1Var.setText(X2);
            if (i4 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i6);
        } else {
            qf1Var = qf1Var2;
            int i13 = this.O;
            ave aveVar = this.c0;
            if (i13 == 45 || i13 == 46 || i13 == 47 || i13 == 52 || i13 == 53 || i13 == 54 || i13 == 55 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 71 || i13 == 70 || i13 == 75 || i13 == 76 || i13 == 41 || i13 == 78 || i13 == 79 || i13 == 61 || i13 == 80) {
                imageView.setVisibility(8);
                p39Var.setVisibility(0);
                qf1Var.setTypeface(Typeface.DEFAULT);
                int i14 = this.O;
                long j4 = -1;
                if (i14 == 76) {
                    qf1Var.setText(md6.L0(2131752824));
                    p39Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = pm.M(9.0f);
                    z = true;
                    qf1Var.setTextSize(1, 14.0f);
                } else if (i14 == 75) {
                    qf1Var.setText(md6.L0(2131749218));
                    p39Var.e(R.raw.chats_infotip, 36, 36);
                    layoutParams.topMargin = pm.M(9.0f);
                    qf1Var.setTextSize(1, 14.0f);
                    z = true;
                } else {
                    if (i == 70) {
                        int intValue2 = ((Integer) obj2).intValue();
                        textView3.setSingleLine(false);
                        qf1Var.setText(md6.Y(2131753808, "AutoDeleteHintOnText", md6.c0(intValue2)));
                        p39Var.e(R.raw.fire_on, 36, 36);
                        layoutParams.topMargin = pm.M(9.0f);
                        this.K = 4000L;
                        p39Var.setPadding(0, 0, 0, pm.M(3.0f));
                    } else {
                        if (i14 == 71) {
                            qf1Var.setText(md6.L0(2131753809));
                            p39Var.e(R.raw.fire_off, 36, 36);
                            qf1Var.setTextSize(1, 14.0f);
                            this.K = 3000L;
                            p39Var.setPadding(0, 0, 0, pm.M(4.0f));
                        } else if (i14 == 45) {
                            qf1Var.setText(md6.L0(2131748886));
                            p39Var.e(R.raw.error, 36, 36);
                            layoutParams.topMargin = pm.M(9.0f);
                            qf1Var.setTextSize(1, 14.0f);
                            z = true;
                        } else if (i14 == 46) {
                            qf1Var.setText(md6.L0(2131748885));
                            p39Var.e(R.raw.error, 36, 36);
                            layoutParams.topMargin = pm.M(9.0f);
                            qf1Var.setTextSize(1, 14.0f);
                        } else if (i14 == 47) {
                            qf1Var.setText(md6.L0(2131748863));
                            p39Var.e(R.raw.imported, 36, 36);
                            p39Var.setPadding(0, 0, 0, pm.M(5.0f));
                            layoutParams.topMargin = pm.M(9.0f);
                            qf1Var.setTextSize(1, 14.0f);
                        } else {
                            if (i14 == 52 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 80) {
                                textView = textView2;
                                if (!pm.H3()) {
                                    return;
                                }
                                int i15 = this.O;
                                if (i15 == 80) {
                                    qf1Var.setText(md6.L0(2131751126));
                                } else if (i15 == 60) {
                                    qf1Var.setText(md6.L0(2131746827));
                                } else if (i15 == 56) {
                                    qf1Var.setText(md6.L0(2131743016));
                                } else if (i15 == 57) {
                                    qf1Var.setText(md6.L0(2131749004));
                                } else if (i15 == 52) {
                                    qf1Var.setText(md6.L0(2131748195));
                                } else if (i15 == 59) {
                                    qf1Var.setText(md6.L0(2131748557));
                                    i2 = R.raw.voip_invite;
                                    p39Var.e(i2, 30, 30);
                                    this.K = 3000L;
                                    qf1Var.setTextSize(1, 15.0f);
                                } else {
                                    qf1Var.setText(md6.L0(2131743545));
                                }
                                i2 = R.raw.copy;
                                p39Var.e(i2, 30, 30);
                                this.K = 3000L;
                                qf1Var.setTextSize(1, 15.0f);
                            } else if (i14 == 54) {
                                qf1Var.setText(md6.L0(2131752267));
                                p39Var.e(R.raw.silent_unmute, 30, 30);
                                this.K = 3000L;
                                qf1Var.setTextSize(1, 15.0f);
                            } else {
                                textView = textView2;
                                if (i14 == 55) {
                                    qf1Var.setText(md6.L0(2131752268));
                                    p39Var.e(R.raw.silent_mute, 30, 30);
                                    this.K = 3000L;
                                    qf1Var.setTextSize(1, 15.0f);
                                } else if (i14 == 41) {
                                    if (obj2 != null) {
                                        qf1Var.setText(pm.X2(md6.Y(2131748829, "InvLinkToChats", md6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                    } else if (longValue == yhf.h(i8).n) {
                                        qf1Var.setText(pm.X2(md6.L0(2131748827)));
                                    } else if (pth.y(longValue)) {
                                        qf1Var.setText(pm.X2(md6.Y(2131748828, "InvLinkToGroup", rd7.w1(i8).O0(Long.valueOf(-longValue)).title)));
                                    } else {
                                        qf1Var.setText(pm.X2(md6.Y(2131748826, "InvLinkToUser", hif.j(rd7.w1(i8).b2(l)))));
                                    }
                                    p39Var.e(R.raw.contact_check, 36, 36);
                                    this.K = 3000L;
                                } else if (i14 == 53) {
                                    Integer num = (Integer) obj;
                                    if (obj2 != null && !(obj2 instanceof xvb)) {
                                        int intValue3 = ((Integer) obj2).intValue();
                                        if (num.intValue() == 1) {
                                            qf1Var.setText(pm.X2(md6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                        } else {
                                            qf1Var.setText(pm.X2(md6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                        }
                                        p39Var.e(R.raw.forward, 30, 30);
                                    } else if (longValue == yhf.h(i8).n) {
                                        if (num.intValue() == 1) {
                                            qf1Var.setText(pm.U2(md6.L0(2131750378), new ud((byte) 15)));
                                        } else {
                                            qf1Var.setText(pm.U2(md6.L0(2131750371), new ud((byte) 15)));
                                        }
                                        p39Var.e(R.raw.saved_messages, 30, 30);
                                        this.K = 3000L;
                                    } else {
                                        if (pth.y(longValue)) {
                                            jlb O03 = rd7.w1(i8).O0(Long.valueOf(-longValue));
                                            xvb xvbVar = (xvb) obj2;
                                            String i16 = lc2.p0(O03) ? dp4.i(i8, O03, false) : null;
                                            if (num.intValue() == 1) {
                                                if (i16 == null) {
                                                    i16 = xvbVar != null ? xvbVar.title : O03.title;
                                                }
                                                qf1Var.setText(pm.X2(md6.Y(2131750382, "FwdMessageToGroup", i16)));
                                            } else {
                                                if (i16 == null) {
                                                    i16 = xvbVar != null ? xvbVar.title : O03.title;
                                                }
                                                qf1Var.setText(pm.X2(md6.Y(2131750375, "FwdMessagesToGroup", i16)));
                                            }
                                        } else {
                                            w8d b22 = rd7.w1(i8).b2(l);
                                            if (num.intValue() == 1) {
                                                qf1Var.setText(pm.X2(md6.Y(2131750377, "FwdMessageToUser", hif.j(b22))));
                                            } else {
                                                qf1Var.setText(pm.X2(md6.Y(2131750370, "FwdMessagesToUser", hif.j(b22))));
                                            }
                                        }
                                        p39Var.e(R.raw.forward, 30, 30);
                                    }
                                    j4 = 300;
                                    this.K = 3000L;
                                } else if (i14 == 61) {
                                    if (obj2 != null) {
                                        qf1Var.setText(pm.X2(md6.Y(2131753691, "BackgroundToChats", md6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        p39Var.e(R.raw.forward, 30, 30);
                                    } else if (longValue == yhf.h(i8).n) {
                                        qf1Var = qf1Var;
                                        qf1Var.setText(pm.X2(md6.L0(2131753689)));
                                        p39Var.e(R.raw.saved_messages, 30, 30);
                                    } else {
                                        qf1Var = qf1Var;
                                        if (pth.y(longValue)) {
                                            qf1Var.setText(pm.X2(md6.Y(2131753690, "BackgroundToGroup", rd7.w1(i8).O0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            qf1Var.setText(pm.X2(md6.Y(2131753688, "BackgroundToUser", hif.j(rd7.w1(i8).b2(l)))));
                                        }
                                        p39Var.e(R.raw.forward, 30, 30);
                                    }
                                    this.K = 3000L;
                                }
                            }
                            j = j4;
                            i3 = 8;
                            z = false;
                            textView3.setVisibility(i3);
                            fwe.X(textView, eve.pj, aveVar);
                            linearLayout.setVisibility(i3);
                            layoutParams.leftMargin = pm.M(58.0f);
                            layoutParams.rightMargin = pm.M(8.0f);
                            p39Var.setProgress(0.0f);
                            p39Var.d();
                            if (j > 0) {
                                p39Var.postDelayed(new t9f(this, (byte) 11), j);
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((Object) qf1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            pm.k2(sb2.toString());
                            if (!e()) {
                            }
                            if (getVisibility() == 0) {
                            }
                        }
                        textView = textView2;
                        j = j4;
                        i3 = 8;
                        z = false;
                        textView3.setVisibility(i3);
                        fwe.X(textView, eve.pj, aveVar);
                        linearLayout.setVisibility(i3);
                        layoutParams.leftMargin = pm.M(58.0f);
                        layoutParams.rightMargin = pm.M(8.0f);
                        p39Var.setProgress(0.0f);
                        p39Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append((Object) qf1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        pm.k2(sb22.toString());
                        if (!e()) {
                        }
                        if (getVisibility() == 0) {
                        }
                    }
                    textView = textView2;
                    j = -1;
                    i3 = 8;
                    z = true;
                    textView3.setVisibility(i3);
                    fwe.X(textView, eve.pj, aveVar);
                    linearLayout.setVisibility(i3);
                    layoutParams.leftMargin = pm.M(58.0f);
                    layoutParams.rightMargin = pm.M(8.0f);
                    p39Var.setProgress(0.0f);
                    p39Var.d();
                    if (j > 0) {
                    }
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append((Object) qf1Var.getText());
                    if (textView3.getVisibility() == 0) {
                    }
                    sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                    pm.k2(sb222.toString());
                    if (!e()) {
                    }
                    if (getVisibility() == 0) {
                    }
                }
                textView = textView2;
                j = -1;
                i3 = 8;
                textView3.setVisibility(i3);
                fwe.X(textView, eve.pj, aveVar);
                linearLayout.setVisibility(i3);
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.rightMargin = pm.M(8.0f);
                p39Var.setProgress(0.0f);
                p39Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) qf1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                pm.k2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i13 == 24 || i13 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                w8d w8dVar5 = (w8d) obj2;
                imageView.setVisibility(8);
                p39Var.setVisibility(0);
                if (intValue4 != 0) {
                    qf1Var.setTypeface(pm.o());
                    qf1Var.setTextSize(1, 14.0f);
                    p39Var.a.clear();
                    int i17 = eve.qj;
                    i(i17, "BODY", false);
                    i(i17, "Wibe Big", false);
                    i(i17, "Wibe Big 3", false);
                    i(i17, "Wibe Small", false);
                    qf1Var.setText(md6.L0(2131746147));
                    p39Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (w8dVar5 != null) {
                        textView3.setText(md6.Y(2131746145, "ProximityAlertSetInfoUser", hif.j(w8dVar5), md6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(md6.Y(2131746146, "ProximityAlertSetInfoGroup2", md6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = pm.M(6.0f);
                } else {
                    qf1Var.setTypeface(Typeface.DEFAULT);
                    qf1Var.setTextSize(1, 15.0f);
                    p39Var.a.clear();
                    int i18 = eve.qj;
                    i(i18, "Body Main", false);
                    i(i18, "Body Top", false);
                    i(i18, "Line", false);
                    i(i18, "Curve Big", false);
                    i(i18, "Curve Small", false);
                    layoutParams.topMargin = pm.M(14.0f);
                    qf1Var.setText(md6.L0(2131746148));
                    p39Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    fwe.X(textView2, eve.pj, aveVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = pm.M(58.0f);
                p39Var.setProgress(0.0f);
                p39Var.d();
            } else if (i13 == 11) {
                qf1Var.setText(md6.L0(2131753840));
                p39Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.topMargin = pm.M(6.0f);
                textView3.setText(((qfb) obj).app_name);
                textView3.setVisibility(0);
                qf1Var.setTextSize(1, 14.0f);
                qf1Var.setTypeface(pm.o());
                fwe.X(textView2, eve.j7, aveVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                p39Var.setVisibility(0);
                p39Var.setProgress(0.0f);
                p39Var.d();
            } else if (i13 == 15) {
                this.K = 10000L;
                textView2.setText(md6.L0(2131747349));
                qf1Var.setText(md6.L0(2131750725));
                p39Var.e(R.raw.filter_new, 36, 36);
                int M3 = pm.M(26.0f) + ((int) Math.ceil(qm8.e(textView2, textView2.getPaint())));
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = pm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L04 = md6.L0(2131750726);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new dff("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                p39Var.setVisibility(0);
                p39Var.setProgress(0.0f);
                p39Var.d();
            } else if (i13 == 16 || i13 == 17) {
                this.K = 4000L;
                qf1Var.setTextSize(1, 14.0f);
                qf1Var.setGravity(16);
                qf1Var.setMinHeight(pm.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    qf1Var.setText(pm.X2(md6.L0(2131751373)));
                    p39Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        qf1Var.setText(pm.X2(md6.L0(2131751601)));
                    } else {
                        String K0 = md6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            qf1Var.setText(lw3.l(md6.Y(2131751374, "DiceEmojiInfo", str3), qf1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            qf1Var.setText(lw3.l(K0, qf1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    p39Var.setImageDrawable(lw3.g(str3));
                    p39Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = pm.M(14.0f);
                    layoutParams.bottomMargin = pm.M(14.0f);
                    layoutParams2.leftMargin = pm.M(14.0f);
                    layoutParams2.width = pm.M(26.0f);
                    layoutParams2.height = pm.M(26.0f);
                }
                textView2.setText(md6.L0(2131745150));
                if (this.O == 16) {
                    M = pm.M(26.0f) + ((int) Math.ceil(qm8.e(textView2, textView2.getPaint())));
                    textView2.setVisibility(0);
                    fwe.X(textView2, eve.pj, aveVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    M = pm.M(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.rightMargin = M;
                layoutParams.topMargin = pm.M(6.0f);
                layoutParams.bottomMargin = pm.M(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                p39Var.setVisibility(0);
            } else if (i13 == 18) {
                this.K = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                qf1Var.setTextSize(1, 14.0f);
                qf1Var.setGravity(16);
                qf1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.rightMargin = pm.M(8.0f);
                layoutParams.topMargin = pm.M(6.0f);
                layoutParams.bottomMargin = pm.M(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int M4 = pm.M(8.0f);
                layoutParams2.bottomMargin = M4;
                layoutParams2.topMargin = M4;
                p39Var.setVisibility(0);
                p39Var.e(R.raw.chats_infotip, 36, 36);
                p39Var.setProgress(0.0f);
                p39Var.d();
                qf1Var.setMovementMethod(new lm((byte) 0));
            } else if (i13 == 12) {
                qf1Var.setText(md6.L0(2131751933));
                p39Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.rightMargin = pm.M(48.0f);
                layoutParams.topMargin = pm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = pm.M(48.0f);
                String L05 = md6.L0(2131751932);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new dff("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                p39Var.setVisibility(0);
            } else if (i13 == 84) {
                qf1Var.setVisibility(0);
                qf1Var.setTextSize(1, 15.0f);
                qf1Var.setTypeface(Typeface.DEFAULT);
                qf1Var.setText(pm.X2(md6.L0(2131743206)));
                p39Var.setVisibility(0);
                p39Var.e(R.raw.voice_to_text, 36, 36);
                p39Var.setProgress(0.0f);
                p39Var.d();
                textView2.setText(md6.L0(2131746566));
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.rightMargin = pm.M(26.0f) + ((int) Math.ceil(qm8.e(textView2, textView2.getPaint())));
                int M5 = pm.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                vf0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i13 == 85) {
                qf1Var.setVisibility(0);
                qf1Var.setTextSize(1, 15.0f);
                qf1Var.setTypeface(pm.o());
                qf1Var.setText(md6.L0(2131743657));
                p39Var.setVisibility(0);
                p39Var.e(R.raw.hint_swipe_reply, 64, 64);
                p39Var.setProgress(0.0f);
                p39Var.d();
                textView3.setVisibility(0);
                textView3.setText(md6.L0(2131743656));
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.rightMargin = pm.M(26.0f) + ((int) Math.ceil(qm8.e(textView2, textView2.getPaint())));
                layoutParams.topMargin = pm.M(6.0f);
                layoutParams.height = -2;
                vf0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i13 == 90 || i13 == 91 || i13 == 92 || i13 == 93 || i13 == 94) {
                switch (i13) {
                    case jq7.a1 /* 90 */:
                        qf1Var.setText(md6.G((int) cp0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case jq7.b1 /* 91 */:
                        qf1Var.setText(md6.L0(2131753227));
                        break;
                    case jq7.c1 /* 92 */:
                        qf1Var.setText(md6.G((int) cp0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case jq7.d1 /* 93 */:
                        qf1Var.setText(pm.X2(md6.G(cp0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case jq7.e1 /* 94 */:
                        qf1Var.setText(md6.L0(2131753288));
                        break;
                }
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.rightMargin = pm.M(8.0f);
                qf1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                qf1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                p39Var.setVisibility(0);
                p39Var.e(R.raw.chats_infotip, 36, 36);
                p39Var.setProgress(0.0f);
                p39Var.d();
            } else {
                int i19 = 2;
                if (i13 != 2) {
                    if (i13 == 4) {
                        i19 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = pm.M(58.0f);
                        vp6 vp6Var = (vp6) obj;
                        qf1Var.setText(md6.L0(vp6Var.b ? 2131753907 : 2131753912));
                        linearLayout.setVisibility(0);
                        qf1Var.setTextSize(1, 15.0f);
                        qf1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        vf0Var.setVisibility(0);
                        vf0Var.setRoundRadius(pm.M(2.0f));
                        String str4 = vp6Var.c;
                        if (str4 != null) {
                            vf0Var.p(str4, null, eve.L4);
                        } else if (vp6Var.I != null) {
                            vf0Var.s(vp6Var.J, vp6Var.K, true);
                            boolean z3 = vp6Var.b;
                            int i20 = vp6Var.C;
                            if (z3) {
                                StringBuilder m = dja.m(i20, "vthumb://", ":");
                                m.append(vp6Var.I);
                                vf0Var.p(m.toString(), null, eve.L4);
                            } else {
                                StringBuilder m2 = dja.m(i20, "thumb://", ":");
                                m2.append(vp6Var.I);
                                vf0Var.p(m2.toString(), null, eve.L4);
                            }
                        } else {
                            vf0Var.setImageDrawable(eve.L4);
                        }
                    } else {
                        layoutParams.leftMargin = pm.M(45.0f);
                        layoutParams.topMargin = pm.M(13.0f);
                        layoutParams.rightMargin = 0;
                        qf1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        qf1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        p39Var.setVisibility(8);
                        int i21 = this.O;
                        if (i21 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = pm.M(26.0f) + ((int) Math.ceil(qm8.e(textView2, textView2.getPaint())));
                                layoutParams.leftMargin = pm.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = pm.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = pm.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                qf1Var.setText(md6.Y(2131750581, "FolderLinkDeletedTitle", str5));
                                qf1Var.setTypeface(pm.o());
                                textView3.setVisibility(0);
                                textView3.setText(md6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                qf1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                qf1Var.setText(pm.X2(md6.Y(2131750585, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i21 == 81 || i21 == 0 || i21 == 26) {
                            qf1Var.setText(md6.L0(2131748935));
                        } else if (i21 == 27) {
                            qf1Var.setText(md6.L0(2131752103));
                        } else if (i21 == 95) {
                            if (pth.y(longValue)) {
                                jlb O04 = rd7.w1(i8).O0(Long.valueOf(-longValue));
                                if (lc2.p0(O04)) {
                                    qf1Var.setText(md6.L0(2131747950));
                                } else if (!lc2.T(O04) || O04.megagroup) {
                                    qf1Var.setText(md6.L0(2131749072));
                                } else {
                                    qf1Var.setText(md6.L0(2131752319));
                                }
                            } else {
                                qf1Var.setText(md6.L0(2131752166));
                            }
                        } else if (pth.y(longValue)) {
                            jlb O05 = rd7.w1(i8).O0(Long.valueOf(-longValue));
                            if (lc2.p0(O05)) {
                                qf1Var.setText(md6.L0(2131747950));
                            } else if (!lc2.T(O05) || O05.megagroup) {
                                qf1Var.setText(md6.L0(2131749091));
                            } else {
                                qf1Var.setText(md6.L0(2131752350));
                            }
                        } else {
                            qf1Var.setText(md6.L0(2131752166));
                        }
                        if (this.O != 81) {
                            for (int i22 = 0; i22 < arrayList.size(); i22++) {
                                rd7 w1 = rd7.w1(i8);
                                long longValue2 = ((Long) arrayList.get(i22)).longValue();
                                int i23 = this.O;
                                w1.a(longValue2, i23 == 0 || i23 == 26);
                            }
                        }
                    }
                }
                if (i == i19) {
                    qf1Var.setText(md6.L0(2131752170));
                } else {
                    qf1Var.setText(md6.L0(2131752104));
                }
                layoutParams.leftMargin = pm.M(58.0f);
                layoutParams.topMargin = pm.M(13.0f);
                layoutParams.rightMargin = 0;
                qf1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                qf1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                p39Var.setVisibility(0);
                p39Var.e(R.raw.chats_archived, 36, 36);
                p39Var.setProgress(0.0f);
                p39Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) qf1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        pm.k2(sb22222.toString());
        if (!e()) {
        }
        if (getVisibility() == 0) {
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.T;
        ShapeDrawable shapeDrawable = this.b0;
        if (f != 0.0f) {
            canvas.save();
            float measuredHeight = (getMeasuredHeight() - this.l0) + this.h0 + pm.M(1.0f);
            if (measuredHeight > 0.0f) {
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
                super.dispatchDraw(canvas);
            }
            shapeDrawable.draw(canvas);
            canvas.restore();
        } else {
            shapeDrawable.draw(canvas);
        }
        int i = this.O;
        if (i == 1 || i == 95 || i == 0 || i == 27 || i == 26 || i == 81 || i == 88) {
            int ceil = this.K > 0 ? (int) Math.ceil(r10 / 1000.0f) : 0;
            int i2 = this.L;
            TextPaint textPaint = this.H;
            if (i2 != ceil) {
                this.L = ceil;
                this.M = String.format("%d", Integer.valueOf(Math.max(1, ceil)));
                StaticLayout staticLayout = this.i0;
                if (staticLayout != null) {
                    this.j0 = staticLayout;
                    this.k0 = 0.0f;
                }
                this.N = (int) Math.ceil(textPaint.measureText(r2));
                this.i0 = new StaticLayout(this.M, textPaint, ConnectionsManager.DEFAULT_DATACENTER_ID, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            float f2 = this.k0;
            if (f2 < 1.0f) {
                float f3 = f2 + 0.10666667f;
                this.k0 = f3;
                if (f3 > 1.0f) {
                    this.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            int alpha = textPaint.getAlpha();
            StaticLayout staticLayout2 = this.j0;
            RectF rectF = this.J;
            if (staticLayout2 != null) {
                float f4 = this.k0;
                if (f4 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0f - f4) * alpha));
                    canvas.save();
                    canvas.translate(rectF.centerX() - (this.N / 2), (pm.M(10.0f) * this.k0) + pm.M(17.2f));
                    this.j0.draw(canvas);
                    textPaint.setAlpha(alpha);
                    canvas.restore();
                }
            }
            if (this.i0 != null) {
                float f5 = this.k0;
                if (f5 != 1.0f) {
                    textPaint.setAlpha((int) (alpha * f5));
                }
                canvas.save();
                canvas.translate(rectF.centerX() - (this.N / 2), s98.t(1.0f, this.k0, pm.M(10.0f), pm.M(17.2f)));
                this.i0.draw(canvas);
                if (this.k0 != 1.0f) {
                    textPaint.setAlpha(alpha);
                }
                canvas.restore();
            }
            canvas.drawArc(rectF, -90.0f, (this.K / 5000.0f) * (-360.0f), false, this.I);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.K - (elapsedRealtime - this.S);
        this.K = j;
        this.S = elapsedRealtime;
        if (j <= 0) {
            d(true, this.a0);
        }
        if (this.O != 82) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.r, TLObject.FLAG_30));
        this.b0.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAdditionalTranslationY(float f) {
        if (this.T != f) {
            this.T = f;
            setTranslationY(((this.l0 - this.h0) + pm.M(8.0f)) - this.T);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            setTranslationY(((f - this.h0) + pm.M(8.0f)) - this.T);
            invalidate();
        }
    }

    public void setEnterOffsetMargin(int i) {
        this.h0 = i;
    }

    public void setHideAnimationType(int i) {
        this.a0 = i;
    }

    public void setInfoText(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override // xue
    public final void updateColors() {
        ave aveVar;
        ArrayList arrayList = this.e0;
        try {
            if (this.d0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                aveVar = this.c0;
                if (i >= size) {
                    break;
                }
                int u0 = eve.u0(((Integer) this.f0.get(i)).intValue(), aveVar);
                p39 p39Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.g0.get(i)).booleanValue()) {
                    u0 |= -16777216;
                }
                p39Var.h(u0, str);
                i++;
            }
            Paint paint = this.I;
            int i2 = eve.qj;
            paint.setColor(eve.u0(i2, aveVar));
            this.H.setColor(eve.u0(i2, aveVar));
            eve.B1(eve.u0(eve.oj, aveVar), this.b0);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                eve.G1(linearLayout.getBackground(), eve.u0(eve.pj, aveVar) & 587202559, true);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(long j, int i) {
    }

    public UndoView(oxe oxeVar, Context context) {
        this(context, oxeVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
