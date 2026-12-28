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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements tie {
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
    public final kg1 b;
    public final ShapeDrawable b0;
    public final TextView c;
    public final wie c0;
    public final TextView d;
    public boolean d0;
    public final ImageView e;
    public final ArrayList e0;
    public final sa9 f;
    public final ArrayList f0;
    public final ArrayList g0;
    public final cg0 h;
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

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, wie wieVar) {
        super(context);
        this.a = (byte) 0;
        this.y = b6f.w0;
        this.O = -1;
        this.a0 = 1;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = nm.M(8.0f);
        this.k0 = 1.0f;
        this.c0 = wieVar;
        this.s = eVar;
        this.V = z;
        kg1 kg1Var = new kg1(this, context, wieVar);
        this.b = kg1Var;
        kg1Var.setTextSize(1, 15.0f);
        int i = aje.qj;
        cke.X(kg1Var, i, wieVar);
        int i2 = aje.pj;
        cke.G(kg1Var, i2, wieVar);
        kg1Var.setMovementMethod(new g4f(this));
        addView(kg1Var, nqh.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        cke.X(textView, i, wieVar);
        cke.G(textView, i2, wieVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new jm((byte) 0));
        addView(textView, nqh.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        sa9 sa9Var = new sa9(context);
        this.f = sa9Var;
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = aje.oj;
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
        addView(sa9Var, nqh.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.h = cg0Var;
        cg0Var.setRoundRadius(nm.M(15.0f));
        addView(cg0Var, nqh.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(aje.W(aje.u0(i2, wieVar) & 587202559, nm.M(2.0f), nm.M(2.0f)));
        addView(linearLayout, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new e4f(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, nqh.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        du2.t(textView2, 1, 14.0f);
        vs8.y(textView2, i2, wieVar, null, 2131743334);
        linearLayout.addView(textView2, nqh.t(-2, -2, 19, 6, 4, 8, 4));
        this.J = new RectF(nm.M(15.0f), nm.M(15.0f), nm.M(33.0f), nm.M(33.0f));
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(aje.u0(i, wieVar));
        TextPaint textPaint = new TextPaint(1);
        this.H = textPaint;
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setTypeface(nm.o());
        textPaint.setColor(aje.u0(i, wieVar));
        setWillNotDraw(false);
        this.b0 = aje.Z(nm.M(10.0f), aje.u0(i3, wieVar));
        setOnTouchListener(new q52((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.oj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.O;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && gj7.w1(this.y).L0.isEmpty()) || (i = this.O) == 83 || i == 85) {
            return true;
        }
        return i == 88 && (obj = this.x) != null && ((Integer) obj).intValue() > 0;
    }

    public void d(int i, boolean z) {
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
                    gj7 w1 = gj7.w1(this.y);
                    int i4 = this.O;
                    boolean z2 = i4 == 0 || i4 == 26;
                    yxb yxbVar = (yxb) w1.W.f(longValue);
                    if (yxbVar != null) {
                        if (z2) {
                            w1.A0.l(longValue);
                        } else {
                            w1.z0.l(longValue);
                            if (!z) {
                                w1.y.add(yxbVar);
                                w1.o5(null);
                            }
                        }
                        if (!z) {
                            w1.getNotificationCenter().k(yv7.r, Boolean.TRUE);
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
            animatorSet.addListener(new jxa(this, (byte) 24));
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
        float measuredHeight = (getMeasuredHeight() - this.l0) + nm.M(9.0f);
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
        aje.B1(-115203550, this.b0);
        kg1 kg1Var = this.b;
        cke.q(kg1Var);
        int i3 = aje.pj;
        wie wieVar = this.c0;
        cke.G(kg1Var, i3, wieVar);
        TextView textView = this.c;
        cke.q(textView);
        cke.G(textView, i3, wieVar);
        kg1Var.setTextColor(-1);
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
        sa9 sa9Var = this.f;
        sa9Var.h(-14540254, "info1");
        sa9Var.h(-14540254, "info2");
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
        int u0 = aje.u0(i, this.c0);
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x1717  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1739  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x181d  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x16fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x1774  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        kg1 kg1Var;
        boolean z;
        TextView textView;
        int i2;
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
        if (!nm.H3() && ((i7 = this.O) == 52 || i7 == 56 || i7 == 57 || i7 == 58 || i7 == 59 || i7 == 60 || i7 == 80 || i7 == 33)) {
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
        String L02 = ki6.L0(2131743334);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        sa9 sa9Var = this.f;
        sa9Var.setPadding(0, 0, 0, 0);
        sa9Var.setScaleX(1.0f);
        sa9Var.setScaleY(1.0f);
        kg1 kg1Var2 = this.b;
        kg1Var2.setTextSize(1, 15.0f);
        cg0 cg0Var = this.h;
        cg0Var.setVisibility(8);
        kg1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = nm.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kg1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = nm.M(13.0f);
        layoutParams.bottomMargin = 0;
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sa9Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = nm.M(3.0f);
        layoutParams2.width = nm.M(54.0f);
        layoutParams2.height = -2;
        kg1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new e4f(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new f4f((byte) 0));
            movementMethod = null;
        }
        kg1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i8 = this.y;
        int i9 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                X2 = ki6.L0(2131744809);
                CharSequence U2 = nm.U2(ki6.L0(2131744808), runnable);
                this.Q = null;
                this.K = 4000L;
                L0 = U2;
                i4 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                X2 = ki6.L0(2131745784);
                L0 = ki6.Y(2131745769, "ReportSentInfo", new Object[0]);
                this.K = 4000L;
                i4 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    qzc qzcVar = (qzc) obj;
                    SpannableStringBuilder X22 = pe2.W((tub) obj2) ? nm.X2(ki6.Y(2131742924, "VoipChannelInvitedUser", n6f.j(qzcVar))) : nm.X2(ki6.Y(2131742816, "VoipGroupInvitedUser", n6f.j(qzcVar)));
                    sd0 sd0Var = new sd0();
                    sd0Var.s(nm.M(12.0f));
                    sd0Var.p(qzcVar);
                    cg0Var.g(qzcVar, sd0Var);
                    cg0Var.setVisibility(0);
                    this.K = 3000L;
                    X2 = X22;
                } else if (i == 44) {
                    tub tubVar = (tub) obj2;
                    if (obj instanceof qzc) {
                        qzc qzcVar2 = (qzc) obj;
                        X2 = pe2.W(tubVar) ? nm.X2(ki6.Z(2131742895, n6f.j(qzcVar2))) : nm.X2(ki6.Z(2131742872, n6f.j(qzcVar2)));
                    } else if (obj instanceof tub) {
                        boolean W = pe2.W(tubVar);
                        String str2 = ((tub) obj).title;
                        X2 = W ? nm.X2(ki6.Z(2131742932, str2)) : nm.X2(ki6.Z(2131742889, str2));
                    } else {
                        X2 = "";
                    }
                    sd0 sd0Var2 = new sd0();
                    sd0Var2.s(nm.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    sd0Var2.q(tLObject);
                    cg0Var.g(tLObject, sd0Var2);
                    cg0Var.setVisibility(0);
                    this.K = 3000L;
                } else if (i == 37) {
                    sd0 sd0Var3 = new sd0();
                    sd0Var3.s(nm.M(12.0f));
                    if (obj instanceof qzc) {
                        qzc qzcVar3 = (qzc) obj;
                        sd0Var3.p(qzcVar3);
                        cg0Var.g(qzcVar3, sd0Var3);
                        str = hx2.o(qzcVar3.first_name, qzcVar3.last_name);
                    } else {
                        tub tubVar2 = (tub) obj;
                        sd0Var3.o(tubVar2);
                        cg0Var.g(tubVar2, sd0Var3);
                        str = tubVar2.title;
                    }
                    if (pe2.W((tub) obj2)) {
                        i5 = 0;
                        X2 = nm.X2(ki6.Y(2131742896, "VoipChannelUserChanged", str));
                    } else {
                        i5 = 0;
                        X2 = nm.X2(ki6.Y(2131742757, "VoipGroupUserChanged", str));
                    }
                    cg0Var.setVisibility(i5);
                    this.K = 3000L;
                } else {
                    if (i == 33) {
                        X2 = ki6.L0(2131742834);
                        this.K = 3000L;
                        kg1Var = kg1Var2;
                        i4 = R.raw.voip_invite;
                    } else {
                        byte b = 10;
                        if (i == 77) {
                            X2 = (CharSequence) obj;
                            this.K = 5000L;
                            if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                                kg1Var = kg1Var2;
                            } else {
                                setOnTouchListener(null);
                                kg1Var = kg1Var2;
                                kg1Var.setMovementMethod(null);
                                setOnClickListener(new lde(this, (TLRPC.Message) obj2, b));
                            }
                            i4 = R.raw.payment_success;
                        } else {
                            kg1Var = kg1Var2;
                            if (i == 30) {
                                X2 = nm.X2(ki6.Y(2131742759, "VoipGroupUserCantNowSpeak", obj instanceof qzc ? n6f.j((qzc) obj) : ((tub) obj).title));
                                this.K = 3000L;
                            } else if (i == 35) {
                                X2 = nm.X2(ki6.Y(2131742758, "VoipGroupUserCantNowSpeakForYou", obj instanceof qzc ? n6f.j((qzc) obj) : obj instanceof tub ? ((tub) obj).title : ""));
                                this.K = 3000L;
                            } else {
                                if (i == 31) {
                                    X2 = nm.X2(ki6.Y(2131742761, "VoipGroupUserCanNowSpeak", obj instanceof qzc ? n6f.j((qzc) obj) : ((tub) obj).title));
                                    this.K = 3000L;
                                } else if (i == 38) {
                                    X2 = obj instanceof tub ? nm.X2(ki6.Y(2131742749, "VoipGroupYouCanNowSpeakIn", ((tub) obj).title)) : nm.X2(ki6.L0(2131742750));
                                    this.K = 3000L;
                                    i4 = R.raw.voip_allow_talk;
                                } else if (i == 42) {
                                    X2 = pe2.W((tub) obj) ? nm.X2(ki6.L0(2131742905)) : nm.X2(ki6.L0(2131742780));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_mute;
                                } else if (i == 43) {
                                    X2 = pe2.W((tub) obj) ? nm.X2(ki6.L0(2131742904)) : nm.X2(ki6.L0(2131742779));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_unmute;
                                } else {
                                    int i10 = this.O;
                                    if (i10 == 39 || i10 == 100) {
                                        X2 = nm.X2(ki6.L0(i10 == 39 ? 2131742842 : 2131742753));
                                        this.K = 3000L;
                                        i4 = R.raw.voip_record_start;
                                    } else if (i10 == 40 || i10 == 101) {
                                        String L03 = ki6.L0(i10 == 40 ? 2131742843 : 2131742754);
                                        this.K = 4000L;
                                        kg1Var.setMovementMethod(new jm((byte) 0));
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                        int indexOf = L03.indexOf("**");
                                        int lastIndexOf = L03.lastIndexOf("**");
                                        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                            try {
                                                spannableStringBuilder.setSpan(new h3f("tg://openmessage?user_id=" + b6f.h(i8).e()), indexOf, lastIndexOf - 2, 33);
                                            } catch (Exception e) {
                                                tg4.f(e);
                                            }
                                        }
                                        i4 = R.raw.voip_record_saved;
                                        X2 = spannableStringBuilder;
                                    } else if (i == 36) {
                                        X2 = nm.X2(ki6.Y(2131742760, "VoipGroupUserCanNowSpeakForYou", obj instanceof qzc ? n6f.j((qzc) obj) : ((tub) obj).title));
                                        this.K = 3000L;
                                    } else if (i == 32 || i == 102) {
                                        String j2 = obj instanceof qzc ? n6f.j((qzc) obj) : ((tub) obj).title;
                                        X2 = i == 102 ? nm.X2(ki6.Z(2131742869, j2)) : nm.X2(ki6.Z(2131742789, j2));
                                        this.K = 3000L;
                                        i4 = R.raw.ic_ban;
                                    } else if (i == 9 || i == 10) {
                                        qzc qzcVar4 = (qzc) obj;
                                        X2 = i == 9 ? nm.X2(ki6.Y(2131751218, "EditAdminTransferChannelToast", n6f.j(qzcVar4))) : nm.X2(ki6.Y(2131751217, "EditAdminTransferGroupToast", n6f.j(qzcVar4)));
                                        i4 = R.raw.contact_check;
                                    } else {
                                        if (i == 8) {
                                            X2 = ki6.Y(2131747399, "NowInContacts", n6f.j((qzc) obj));
                                        } else if (i == 87) {
                                            X2 = ki6.Z(2131746174, new Object[0]);
                                        } else if (i == 22) {
                                            if (fj3.D(longValue)) {
                                                X2 = obj == null ? ki6.L0(2131748349) : ki6.L0(2131748348);
                                            } else {
                                                tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-longValue));
                                                X2 = (!pe2.T(O0) || O0.megagroup) ? obj == null ? ki6.L0(2131748351) : ki6.L0(2131748350) : obj == null ? ki6.L0(2131748353) : ki6.L0(2131748352);
                                            }
                                        } else if (i == 23) {
                                            X2 = ki6.L0(2131752118);
                                        } else {
                                            if (i == 6) {
                                                X2 = ki6.L0(2131754122);
                                                L0 = ki6.L0(2131754121);
                                                i4 = R.raw.chats_swipearchive;
                                                i9 = 48;
                                            } else {
                                                if (i10 == 13) {
                                                    X2 = ki6.L0(2131746008);
                                                    L0 = ki6.L0(2131746007);
                                                    i4 = R.raw.wallet_congrats;
                                                } else {
                                                    if (i10 != 14) {
                                                        if (i == 7) {
                                                            X2 = ki6.L0(2131754105);
                                                            if (gj7.w1(i8).L0.isEmpty()) {
                                                                L0 = ki6.L0(2131754104);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        } else if (i == 20 || i == 21) {
                                                            ni7 ni7Var = (ni7) obj2;
                                                            Spannable P5 = xa7.P5(nz3.l(ni7Var.b, kg1Var.getPaint().getFontMetricsInt(), false), ni7Var.c, kg1Var.getPaint().getFontMetricsInt(), false);
                                                            this.a = ni7Var.n ? (byte) 26 : (byte) 0;
                                                            if (longValue != 0) {
                                                                if (fj3.B(longValue)) {
                                                                    longValue = gj7.w1(i8).c1(Integer.valueOf(fj3.h(longValue))).user_id;
                                                                }
                                                                if (fj3.D(longValue)) {
                                                                    qzc b2 = gj7.w1(i8).b2(Long.valueOf(longValue));
                                                                    String j3 = n6f.j(b2);
                                                                    if (n6f.D(b2)) {
                                                                        j3 = ki6.L0(2131745463);
                                                                    } else if (n6f.B(b2)) {
                                                                        j3 = ki6.L0(2131745828);
                                                                    }
                                                                    W22 = i == 20 ? nm.W2(ki6.U(2131750616, j3, P5)) : nm.W2(ki6.U(2131750615, j3, P5));
                                                                } else {
                                                                    tub O02 = gj7.w1(i8).O0(Long.valueOf(-longValue));
                                                                    W22 = i == 20 ? nm.W2(ki6.U(2131750722, O02.title, P5)) : nm.W2(ki6.U(2131750721, O02.title, P5));
                                                                }
                                                                W2 = W22;
                                                            } else {
                                                                W2 = i == 20 ? nm.W2(ki6.U(2131750718, ki6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), P5)) : nm.W2(ki6.U(2131750717, ki6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), P5));
                                                            }
                                                            i4 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                            X2 = W2;
                                                        } else if (i == 19) {
                                                            X2 = this.W;
                                                            i4 = R.raw.ic_delete;
                                                        } else if (i == 82) {
                                                            X2 = ki6.L0(((uu6) obj).b ? 2131753907 : 2131753912);
                                                            i4 = 0;
                                                        } else if (i == 78 || i == 79) {
                                                            int intValue = ((Integer) obj).intValue();
                                                            X2 = i == 78 ? ki6.G(intValue, "PinnedDialogsCount", new Object[0]) : ki6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                            i4 = this.O == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                            if (obj2 instanceof Integer) {
                                                                this.K = ((Integer) obj2).intValue();
                                                            }
                                                        } else {
                                                            X2 = i == 3 ? ki6.L0(2131752170) : ki6.L0(2131752104);
                                                            if (gj7.w1(i8).L0.isEmpty()) {
                                                                L0 = ki6.L0(2131752169);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append((Object) kg1Var.getText());
                                                        sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                        nm.k2(sb.toString());
                                                        if (!e()) {
                                                            int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                            if (measuredWidth == 0) {
                                                                measuredWidth = nm.q.x;
                                                            }
                                                            measureChildWithMargins(textView3, vs8.g(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                            this.r = nm.M(37.0f) + textView3.getMeasuredHeight();
                                                        } else if (c()) {
                                                            this.r = nm.M(52.0f);
                                                        } else if (getParent() instanceof ViewGroup) {
                                                            ViewGroup viewGroup = (ViewGroup) getParent();
                                                            int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                            if (measuredWidth2 <= 0) {
                                                                measuredWidth2 = nm.q.x;
                                                            }
                                                            View view = kg1Var;
                                                            measureChildWithMargins(view, vs8.g(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                            int measuredHeight = view.getMeasuredHeight();
                                                            int i11 = this.O;
                                                            int M2 = nm.M((i11 == 16 || i11 == 17 || i11 == 18 || i11 == 84 || i11 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                            this.r = M2;
                                                            int i12 = this.O;
                                                            if (i12 == 18) {
                                                                this.r = Math.max(M2, nm.M(52.0f));
                                                            } else if (i12 == 25) {
                                                                this.r = Math.max(M2, nm.M(50.0f));
                                                            } else if (z) {
                                                                this.r = M2 - nm.M(8.0f);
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
                                                    X2 = ki6.L0(2131746006);
                                                    L0 = ki6.L0(2131746005);
                                                    i4 = R.raw.wallet_science;
                                                }
                                                i9 = 44;
                                            }
                                            kg1Var.setText(X2);
                                            if (i4 == 0) {
                                                sa9Var.e(i4, i9, i9);
                                                pa9 animatedDrawable = sa9Var.getAnimatedDrawable();
                                                animatedDrawable.h = false;
                                                animatedDrawable.L(animatedDrawable.o());
                                                sa9Var.setVisibility(0);
                                                sa9Var.setProgress(0.0f);
                                                sa9Var.d();
                                            } else {
                                                sa9Var.setVisibility(8);
                                            }
                                            if (L0 == null) {
                                                layoutParams.leftMargin = nm.M(58.0f);
                                                layoutParams.topMargin = nm.M(6.0f);
                                                layoutParams.rightMargin = nm.M(8.0f);
                                                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = nm.M(8.0f);
                                                textView3.setText(L0);
                                                textView3.setVisibility(0);
                                                kg1Var.setTextSize(1, 14.0f);
                                                kg1Var.setTypeface(nm.o());
                                                i6 = 8;
                                            } else {
                                                layoutParams.leftMargin = nm.M(58.0f);
                                                layoutParams.topMargin = nm.M(13.0f);
                                                layoutParams.rightMargin = nm.M(8.0f);
                                                i6 = 8;
                                                textView3.setVisibility(8);
                                                kg1Var.setTextSize(1, 15.0f);
                                                kg1Var.setTypeface(Typeface.DEFAULT);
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
                    kg1Var.setText(X2);
                    if (i4 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i6);
                }
                kg1Var = kg1Var2;
                i4 = 0;
                L0 = null;
                kg1Var.setText(X2);
                if (i4 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i6);
            }
            kg1Var = kg1Var2;
            kg1Var.setText(X2);
            if (i4 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i6);
        } else {
            kg1Var = kg1Var2;
            int i13 = this.O;
            wie wieVar = this.c0;
            if (i13 == 45 || i13 == 46 || i13 == 47 || i13 == 52 || i13 == 53 || i13 == 54 || i13 == 55 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 71 || i13 == 70 || i13 == 75 || i13 == 76 || i13 == 41 || i13 == 78 || i13 == 79 || i13 == 61 || i13 == 80) {
                imageView.setVisibility(8);
                sa9Var.setVisibility(0);
                kg1Var.setTypeface(Typeface.DEFAULT);
                int i14 = this.O;
                long j4 = -1;
                if (i14 == 76) {
                    kg1Var.setText(ki6.L0(2131752824));
                    sa9Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = nm.M(9.0f);
                    kg1Var.setTextSize(1, 14.0f);
                    textView = textView2;
                    z = true;
                } else {
                    z = true;
                    if (i14 == 75) {
                        kg1Var.setText(ki6.L0(2131749218));
                        sa9Var.e(R.raw.chats_infotip, 36, 36);
                        layoutParams.topMargin = nm.M(9.0f);
                        kg1Var.setTextSize(1, 14.0f);
                    } else {
                        if (i == 70) {
                            int intValue2 = ((Integer) obj2).intValue();
                            textView3.setSingleLine(false);
                            kg1Var.setText(ki6.Y(2131753808, "AutoDeleteHintOnText", ki6.c0(intValue2)));
                            sa9Var.e(R.raw.fire_on, 36, 36);
                            layoutParams.topMargin = nm.M(9.0f);
                            this.K = 4000L;
                            sa9Var.setPadding(0, 0, 0, nm.M(3.0f));
                        } else {
                            if (i14 == 71) {
                                kg1Var.setText(ki6.L0(2131753809));
                                sa9Var.e(R.raw.fire_off, 36, 36);
                                kg1Var.setTextSize(1, 14.0f);
                                this.K = 3000L;
                                sa9Var.setPadding(0, 0, 0, nm.M(4.0f));
                            } else if (i14 == 45) {
                                kg1Var.setText(ki6.L0(2131748886));
                                sa9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = nm.M(9.0f);
                                z = true;
                                kg1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 46) {
                                kg1Var.setText(ki6.L0(2131748885));
                                sa9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = nm.M(9.0f);
                                kg1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 47) {
                                kg1Var.setText(ki6.L0(2131748863));
                                sa9Var.e(R.raw.imported, 36, 36);
                                sa9Var.setPadding(0, 0, 0, nm.M(5.0f));
                                layoutParams.topMargin = nm.M(9.0f);
                                kg1Var.setTextSize(1, 14.0f);
                            } else {
                                if (i14 == 52 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 80) {
                                    textView = textView2;
                                    if (!nm.H3()) {
                                        return;
                                    }
                                    int i15 = this.O;
                                    if (i15 == 80) {
                                        kg1Var.setText(ki6.L0(2131751126));
                                    } else if (i15 == 60) {
                                        kg1Var.setText(ki6.L0(2131746860));
                                    } else if (i15 == 56) {
                                        kg1Var.setText(ki6.L0(2131743114));
                                    } else if (i15 == 57) {
                                        kg1Var.setText(ki6.L0(2131749004));
                                    } else if (i15 == 52) {
                                        kg1Var.setText(ki6.L0(2131748228));
                                    } else if (i15 == 59) {
                                        kg1Var.setText(ki6.L0(2131748560));
                                        i2 = R.raw.voip_invite;
                                        sa9Var.e(i2, 30, 30);
                                        this.K = 3000L;
                                        kg1Var.setTextSize(1, 15.0f);
                                    } else {
                                        kg1Var.setText(ki6.L0(2131743643));
                                    }
                                    i2 = R.raw.copy;
                                    sa9Var.e(i2, 30, 30);
                                    this.K = 3000L;
                                    kg1Var.setTextSize(1, 15.0f);
                                } else if (i14 == 54) {
                                    kg1Var.setText(ki6.L0(2131752267));
                                    sa9Var.e(R.raw.silent_unmute, 30, 30);
                                    this.K = 3000L;
                                    kg1Var.setTextSize(1, 15.0f);
                                } else {
                                    textView = textView2;
                                    if (i14 == 55) {
                                        kg1Var.setText(ki6.L0(2131752268));
                                        sa9Var.e(R.raw.silent_mute, 30, 30);
                                        this.K = 3000L;
                                        kg1Var.setTextSize(1, 15.0f);
                                    } else if (i14 == 41) {
                                        if (obj2 != null) {
                                            kg1Var.setText(nm.X2(ki6.Y(2131748829, "InvLinkToChats", ki6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        } else if (longValue == b6f.h(i8).n) {
                                            kg1Var.setText(nm.X2(ki6.L0(2131748827)));
                                        } else if (fj3.y(longValue)) {
                                            kg1Var.setText(nm.X2(ki6.Y(2131748828, "InvLinkToGroup", gj7.w1(i8).O0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            kg1Var.setText(nm.X2(ki6.Y(2131748826, "InvLinkToUser", n6f.j(gj7.w1(i8).b2(l)))));
                                        }
                                        sa9Var.e(R.raw.contact_check, 36, 36);
                                        this.K = 3000L;
                                    } else if (i14 == 53) {
                                        Integer num = (Integer) obj;
                                        if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                            int intValue3 = ((Integer) obj2).intValue();
                                            if (num.intValue() == 1) {
                                                kg1Var.setText(nm.X2(ki6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                            } else {
                                                kg1Var.setText(nm.X2(ki6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                            }
                                            sa9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == b6f.h(i8).n) {
                                            if (num.intValue() == 1) {
                                                kg1Var = kg1Var;
                                                kg1Var.setText(nm.U2(ki6.L0(2131750378), new sd((byte) 15)));
                                            } else {
                                                kg1Var = kg1Var;
                                                kg1Var.setText(nm.U2(ki6.L0(2131750371), new sd((byte) 15)));
                                            }
                                            sa9Var.e(R.raw.saved_messages, 30, 30);
                                            this.K = 3000L;
                                        } else {
                                            kg1Var = kg1Var;
                                            if (fj3.y(longValue)) {
                                                tub O03 = gj7.w1(i8).O0(Long.valueOf(-longValue));
                                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                                String i16 = pe2.p0(O03) ? kt4.i(i8, O03, false) : null;
                                                if (num.intValue() == 1) {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : O03.title;
                                                    }
                                                    kg1Var.setText(nm.X2(ki6.Y(2131750382, "FwdMessageToGroup", i16)));
                                                } else {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : O03.title;
                                                    }
                                                    kg1Var.setText(nm.X2(ki6.Y(2131750375, "FwdMessagesToGroup", i16)));
                                                }
                                            } else {
                                                qzc b22 = gj7.w1(i8).b2(l);
                                                if (num.intValue() == 1) {
                                                    kg1Var.setText(nm.X2(ki6.Y(2131750377, "FwdMessageToUser", n6f.j(b22))));
                                                } else {
                                                    kg1Var.setText(nm.X2(ki6.Y(2131750370, "FwdMessagesToUser", n6f.j(b22))));
                                                }
                                            }
                                            sa9Var.e(R.raw.forward, 30, 30);
                                        }
                                        j4 = 300;
                                        this.K = 3000L;
                                    } else if (i14 == 61) {
                                        if (obj2 != null) {
                                            kg1Var.setText(nm.X2(ki6.Y(2131753691, "BackgroundToChats", ki6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                            sa9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == b6f.h(i8).n) {
                                            kg1Var.setText(nm.X2(ki6.L0(2131753689)));
                                            sa9Var.e(R.raw.saved_messages, 30, 30);
                                        } else {
                                            if (fj3.y(longValue)) {
                                                kg1Var.setText(nm.X2(ki6.Y(2131753690, "BackgroundToGroup", gj7.w1(i8).O0(Long.valueOf(-longValue)).title)));
                                            } else {
                                                kg1Var.setText(nm.X2(ki6.Y(2131753688, "BackgroundToUser", n6f.j(gj7.w1(i8).b2(l)))));
                                            }
                                            sa9Var.e(R.raw.forward, 30, 30);
                                        }
                                        this.K = 3000L;
                                    }
                                }
                                j = j4;
                                i3 = 8;
                                z = false;
                                textView3.setVisibility(i3);
                                cke.X(textView, aje.pj, wieVar);
                                linearLayout.setVisibility(i3);
                                layoutParams.leftMargin = nm.M(58.0f);
                                layoutParams.rightMargin = nm.M(8.0f);
                                sa9Var.setProgress(0.0f);
                                sa9Var.d();
                                if (j > 0) {
                                    sa9Var.postDelayed(new dwe(this, (byte) 9), j);
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((Object) kg1Var.getText());
                                if (textView3.getVisibility() == 0) {
                                }
                                sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                nm.k2(sb2.toString());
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
                            cke.X(textView, aje.pj, wieVar);
                            linearLayout.setVisibility(i3);
                            layoutParams.leftMargin = nm.M(58.0f);
                            layoutParams.rightMargin = nm.M(8.0f);
                            sa9Var.setProgress(0.0f);
                            sa9Var.d();
                            if (j > 0) {
                            }
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append((Object) kg1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            nm.k2(sb22.toString());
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
                        cke.X(textView, aje.pj, wieVar);
                        linearLayout.setVisibility(i3);
                        layoutParams.leftMargin = nm.M(58.0f);
                        layoutParams.rightMargin = nm.M(8.0f);
                        sa9Var.setProgress(0.0f);
                        sa9Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb222 = new StringBuilder();
                        sb222.append((Object) kg1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        nm.k2(sb222.toString());
                        if (!e()) {
                        }
                        if (getVisibility() == 0) {
                        }
                    }
                    textView = textView2;
                }
                j = -1;
                i3 = 8;
                textView3.setVisibility(i3);
                cke.X(textView, aje.pj, wieVar);
                linearLayout.setVisibility(i3);
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(8.0f);
                sa9Var.setProgress(0.0f);
                sa9Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) kg1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                nm.k2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i13 == 24 || i13 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                qzc qzcVar5 = (qzc) obj2;
                imageView.setVisibility(8);
                sa9Var.setVisibility(0);
                if (intValue4 != 0) {
                    kg1Var.setTypeface(nm.o());
                    kg1Var.setTextSize(1, 14.0f);
                    sa9Var.a.clear();
                    int i17 = aje.qj;
                    i(i17, "BODY", false);
                    i(i17, "Wibe Big", false);
                    i(i17, "Wibe Big 3", false);
                    i(i17, "Wibe Small", false);
                    kg1Var.setText(ki6.L0(2131746180));
                    sa9Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (qzcVar5 != null) {
                        textView3.setText(ki6.Y(2131746178, "ProximityAlertSetInfoUser", n6f.j(qzcVar5), ki6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(ki6.Y(2131746179, "ProximityAlertSetInfoGroup2", ki6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = nm.M(6.0f);
                } else {
                    kg1Var.setTypeface(Typeface.DEFAULT);
                    kg1Var.setTextSize(1, 15.0f);
                    sa9Var.a.clear();
                    int i18 = aje.qj;
                    i(i18, "Body Main", false);
                    i(i18, "Body Top", false);
                    i(i18, "Line", false);
                    i(i18, "Curve Big", false);
                    i(i18, "Curve Small", false);
                    layoutParams.topMargin = nm.M(14.0f);
                    kg1Var.setText(ki6.L0(2131746181));
                    sa9Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    cke.X(textView2, aje.pj, wieVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = nm.M(58.0f);
                sa9Var.setProgress(0.0f);
                sa9Var.d();
            } else if (i13 == 11) {
                kg1Var.setText(ki6.L0(2131753840));
                sa9Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.topMargin = nm.M(6.0f);
                textView3.setText(((aqb) obj).app_name);
                textView3.setVisibility(0);
                kg1Var.setTextSize(1, 14.0f);
                kg1Var.setTypeface(nm.o());
                cke.X(textView2, aje.j7, wieVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                sa9Var.setVisibility(0);
                sa9Var.setProgress(0.0f);
                sa9Var.d();
            } else if (i13 == 15) {
                this.K = 10000L;
                textView2.setText(ki6.L0(2131747382));
                kg1Var.setText(ki6.L0(2131750725));
                sa9Var.e(R.raw.filter_new, 36, 36);
                int M3 = nm.M(26.0f) + ((int) Math.ceil(vs8.e(textView2, textView2.getPaint())));
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = nm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L04 = ki6.L0(2131750726);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new h3f("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                sa9Var.setVisibility(0);
                sa9Var.setProgress(0.0f);
                sa9Var.d();
            } else if (i13 == 16 || i13 == 17) {
                this.K = 4000L;
                kg1Var.setTextSize(1, 14.0f);
                kg1Var.setGravity(16);
                kg1Var.setMinHeight(nm.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    kg1Var.setText(nm.X2(ki6.L0(2131751373)));
                    sa9Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        kg1Var.setText(nm.X2(ki6.L0(2131751601)));
                    } else {
                        String K0 = ki6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            kg1Var.setText(nz3.l(ki6.Y(2131751374, "DiceEmojiInfo", str3), kg1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            kg1Var.setText(nz3.l(K0, kg1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    sa9Var.setImageDrawable(nz3.g(str3));
                    sa9Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = nm.M(14.0f);
                    layoutParams.bottomMargin = nm.M(14.0f);
                    layoutParams2.leftMargin = nm.M(14.0f);
                    layoutParams2.width = nm.M(26.0f);
                    layoutParams2.height = nm.M(26.0f);
                }
                textView2.setText(ki6.L0(2131745183));
                if (this.O == 16) {
                    M = nm.M(26.0f) + ((int) Math.ceil(vs8.e(textView2, textView2.getPaint())));
                    textView2.setVisibility(0);
                    cke.X(textView2, aje.pj, wieVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    M = nm.M(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = M;
                layoutParams.topMargin = nm.M(6.0f);
                layoutParams.bottomMargin = nm.M(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                sa9Var.setVisibility(0);
            } else if (i13 == 18) {
                this.K = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                kg1Var.setTextSize(1, 14.0f);
                kg1Var.setGravity(16);
                kg1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(8.0f);
                layoutParams.topMargin = nm.M(6.0f);
                layoutParams.bottomMargin = nm.M(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int M4 = nm.M(8.0f);
                layoutParams2.bottomMargin = M4;
                layoutParams2.topMargin = M4;
                sa9Var.setVisibility(0);
                sa9Var.e(R.raw.chats_infotip, 36, 36);
                sa9Var.setProgress(0.0f);
                sa9Var.d();
                kg1Var.setMovementMethod(new jm((byte) 0));
            } else if (i13 == 12) {
                kg1Var.setText(ki6.L0(2131751933));
                sa9Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(48.0f);
                layoutParams.topMargin = nm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = nm.M(48.0f);
                String L05 = ki6.L0(2131751932);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new h3f("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                sa9Var.setVisibility(0);
            } else if (i13 == 84) {
                kg1Var.setVisibility(0);
                kg1Var.setTextSize(1, 15.0f);
                kg1Var.setTypeface(Typeface.DEFAULT);
                kg1Var.setText(nm.X2(ki6.L0(2131743304)));
                sa9Var.setVisibility(0);
                sa9Var.e(R.raw.voice_to_text, 36, 36);
                sa9Var.setProgress(0.0f);
                sa9Var.d();
                textView2.setText(ki6.L0(2131746599));
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(26.0f) + ((int) Math.ceil(vs8.e(textView2, textView2.getPaint())));
                int M5 = nm.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                cg0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i13 == 85) {
                kg1Var.setVisibility(0);
                kg1Var.setTextSize(1, 15.0f);
                kg1Var.setTypeface(nm.o());
                kg1Var.setText(ki6.L0(2131743755));
                sa9Var.setVisibility(0);
                sa9Var.e(R.raw.hint_swipe_reply, 64, 64);
                sa9Var.setProgress(0.0f);
                sa9Var.d();
                textView3.setVisibility(0);
                textView3.setText(ki6.L0(2131743754));
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(26.0f) + ((int) Math.ceil(vs8.e(textView2, textView2.getPaint())));
                layoutParams.topMargin = nm.M(6.0f);
                layoutParams.height = -2;
                cg0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i13 == 90 || i13 == 91 || i13 == 92 || i13 == 93 || i13 == 94) {
                switch (i13) {
                    case yv7.a1 /* 90 */:
                        kg1Var.setText(ki6.G((int) mp0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case yv7.b1 /* 91 */:
                        kg1Var.setText(ki6.L0(2131753227));
                        break;
                    case yv7.c1 /* 92 */:
                        kg1Var.setText(ki6.G((int) mp0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case yv7.d1 /* 93 */:
                        kg1Var.setText(nm.X2(ki6.G(mp0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case yv7.e1 /* 94 */:
                        kg1Var.setText(ki6.L0(2131753288));
                        break;
                }
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(8.0f);
                kg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                kg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                sa9Var.setVisibility(0);
                sa9Var.e(R.raw.chats_infotip, 36, 36);
                sa9Var.setProgress(0.0f);
                sa9Var.d();
            } else {
                int i19 = 2;
                if (i13 != 2) {
                    if (i13 == 4) {
                        i19 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = nm.M(58.0f);
                        uu6 uu6Var = (uu6) obj;
                        kg1Var.setText(ki6.L0(uu6Var.b ? 2131753907 : 2131753912));
                        linearLayout.setVisibility(0);
                        kg1Var.setTextSize(1, 15.0f);
                        kg1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        cg0Var.setVisibility(0);
                        cg0Var.setRoundRadius(nm.M(2.0f));
                        String str4 = uu6Var.c;
                        if (str4 != null) {
                            cg0Var.p(str4, null, aje.L4);
                        } else if (uu6Var.I != null) {
                            cg0Var.s(uu6Var.J, uu6Var.K, true);
                            boolean z3 = uu6Var.b;
                            int i20 = uu6Var.C;
                            if (z3) {
                                StringBuilder m = emb.m(i20, "vthumb://", ":");
                                m.append(uu6Var.I);
                                cg0Var.p(m.toString(), null, aje.L4);
                            } else {
                                StringBuilder m2 = emb.m(i20, "thumb://", ":");
                                m2.append(uu6Var.I);
                                cg0Var.p(m2.toString(), null, aje.L4);
                            }
                        } else {
                            cg0Var.setImageDrawable(aje.L4);
                        }
                    } else {
                        layoutParams.leftMargin = nm.M(45.0f);
                        layoutParams.topMargin = nm.M(13.0f);
                        layoutParams.rightMargin = 0;
                        kg1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        kg1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        sa9Var.setVisibility(8);
                        int i21 = this.O;
                        if (i21 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = nm.M(26.0f) + ((int) Math.ceil(vs8.e(textView2, textView2.getPaint())));
                                layoutParams.leftMargin = nm.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = nm.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = nm.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                kg1Var.setText(ki6.Y(2131750581, "FolderLinkDeletedTitle", str5));
                                kg1Var.setTypeface(nm.o());
                                textView3.setVisibility(0);
                                textView3.setText(ki6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                kg1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                kg1Var.setText(nm.X2(ki6.Y(2131750585, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i21 == 81 || i21 == 0 || i21 == 26) {
                            kg1Var.setText(ki6.L0(2131748935));
                        } else if (i21 == 27) {
                            kg1Var.setText(ki6.L0(2131752103));
                        } else if (i21 == 95) {
                            if (fj3.y(longValue)) {
                                tub O04 = gj7.w1(i8).O0(Long.valueOf(-longValue));
                                if (pe2.p0(O04)) {
                                    kg1Var.setText(ki6.L0(2131747983));
                                } else if (!pe2.T(O04) || O04.megagroup) {
                                    kg1Var.setText(ki6.L0(2131749072));
                                } else {
                                    kg1Var.setText(ki6.L0(2131752319));
                                }
                            } else {
                                kg1Var.setText(ki6.L0(2131752166));
                            }
                        } else if (fj3.y(longValue)) {
                            tub O05 = gj7.w1(i8).O0(Long.valueOf(-longValue));
                            if (pe2.p0(O05)) {
                                kg1Var.setText(ki6.L0(2131747983));
                            } else if (!pe2.T(O05) || O05.megagroup) {
                                kg1Var.setText(ki6.L0(2131749091));
                            } else {
                                kg1Var.setText(ki6.L0(2131752350));
                            }
                        } else {
                            kg1Var.setText(ki6.L0(2131752166));
                        }
                        if (this.O != 81) {
                            for (int i22 = 0; i22 < arrayList.size(); i22++) {
                                gj7 w1 = gj7.w1(i8);
                                long longValue2 = ((Long) arrayList.get(i22)).longValue();
                                int i23 = this.O;
                                w1.a(longValue2, i23 == 0 || i23 == 26);
                            }
                        }
                    }
                }
                if (i == i19) {
                    kg1Var.setText(ki6.L0(2131752170));
                } else {
                    kg1Var.setText(ki6.L0(2131752104));
                }
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.topMargin = nm.M(13.0f);
                layoutParams.rightMargin = 0;
                kg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                kg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                sa9Var.setVisibility(0);
                sa9Var.e(R.raw.chats_archived, 36, 36);
                sa9Var.setProgress(0.0f);
                sa9Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) kg1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        nm.k2(sb22222.toString());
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
            float measuredHeight = (getMeasuredHeight() - this.l0) + this.h0 + nm.M(1.0f);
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
                    canvas.translate(rectF.centerX() - (this.N / 2), (nm.M(10.0f) * this.k0) + nm.M(17.2f));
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
                canvas.translate(rectF.centerX() - (this.N / 2), g59.d(1.0f, this.k0, nm.M(10.0f), nm.M(17.2f)));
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
            d(this.a0, true);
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
            setTranslationY(((this.l0 - this.h0) + nm.M(8.0f)) - this.T);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            setTranslationY(((f - this.h0) + nm.M(8.0f)) - this.T);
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

    @Override // tie
    public final void updateColors() {
        wie wieVar;
        ArrayList arrayList = this.e0;
        try {
            if (this.d0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                wieVar = this.c0;
                if (i >= size) {
                    break;
                }
                int u0 = aje.u0(((Integer) this.f0.get(i)).intValue(), wieVar);
                sa9 sa9Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.g0.get(i)).booleanValue()) {
                    u0 |= -16777216;
                }
                sa9Var.h(u0, str);
                i++;
            }
            Paint paint = this.I;
            int i2 = aje.qj;
            paint.setColor(aje.u0(i2, wieVar));
            this.H.setColor(aje.u0(i2, wieVar));
            aje.B1(aje.u0(aje.oj, wieVar), this.b0);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                aje.G1(linearLayout.getBackground(), aje.u0(aje.pj, wieVar) & 587202559, true);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(long j, int i) {
    }

    public UndoView(ple pleVar, Context context) {
        this(context, pleVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
