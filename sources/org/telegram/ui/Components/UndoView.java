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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements rle {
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
    public final lg1 b;
    public final ShapeDrawable b0;
    public final TextView c;
    public final ule c0;
    public final TextView d;
    public boolean d0;
    public final ImageView e;
    public final ArrayList e0;
    public final lc9 f;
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

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, ule uleVar) {
        super(context);
        this.a = (byte) 0;
        this.y = t9f.w0;
        this.O = -1;
        this.a0 = 1;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = nm.M(8.0f);
        this.k0 = 1.0f;
        this.c0 = uleVar;
        this.s = eVar;
        this.V = z;
        lg1 lg1Var = new lg1(this, context, uleVar);
        this.b = lg1Var;
        lg1Var.setTextSize(1, 15.0f);
        int i = yle.qj;
        ane.X(lg1Var, i, uleVar);
        int i2 = yle.pj;
        ane.G(lg1Var, i2, uleVar);
        lg1Var.setMovementMethod(new x7f(this));
        addView(lg1Var, euh.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        ane.X(textView, i, uleVar);
        ane.G(textView, i2, uleVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new jm((byte) 0));
        addView(textView, euh.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        lc9 lc9Var = new lc9(context);
        this.f = lc9Var;
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = yle.oj;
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
        addView(lc9Var, euh.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.h = cg0Var;
        cg0Var.setRoundRadius(nm.M(15.0f));
        addView(cg0Var, euh.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(yle.W(yle.u0(i2, uleVar) & 587202559, nm.M(2.0f), nm.M(2.0f)));
        addView(linearLayout, euh.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new v7f(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        ane.s(imageView, i2, uleVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, euh.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        eu2.t(textView2, 1, 14.0f);
        nu8.y(textView2, i2, uleVar, null, 2131743300);
        linearLayout.addView(textView2, euh.t(-2, -2, 19, 6, 4, 8, 4));
        this.J = new RectF(nm.M(15.0f), nm.M(15.0f), nm.M(33.0f), nm.M(33.0f));
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(yle.u0(i, uleVar));
        TextPaint textPaint = new TextPaint(1);
        this.H = textPaint;
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setTypeface(nm.o());
        textPaint.setColor(yle.u0(i, uleVar));
        setWillNotDraw(false);
        this.b0 = yle.Z(nm.M(10.0f), yle.u0(i3, uleVar));
        setOnTouchListener(new r52((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.oj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.O;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && mk7.w1(this.y).L0.isEmpty()) || (i = this.O) == 83 || i == 85) {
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
                    mk7 w1 = mk7.w1(this.y);
                    int i4 = this.O;
                    boolean z2 = i4 == 0 || i4 == 26;
                    g0c g0cVar = (g0c) w1.W.f(longValue);
                    if (g0cVar != null) {
                        if (z2) {
                            w1.A0.l(longValue);
                        } else {
                            w1.z0.l(longValue);
                            if (!z) {
                                w1.y.add(g0cVar);
                                w1.m5(null);
                            }
                        }
                        if (!z) {
                            w1.getNotificationCenter().k(ex7.r, Boolean.TRUE);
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
            animatorSet.addListener(new eza(this, (byte) 24));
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
        yle.B1(-115203550, this.b0);
        lg1 lg1Var = this.b;
        ane.q(lg1Var);
        int i3 = yle.pj;
        ule uleVar = this.c0;
        ane.G(lg1Var, i3, uleVar);
        TextView textView = this.c;
        ane.q(textView);
        ane.G(textView, i3, uleVar);
        lg1Var.setTextColor(-1);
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
        lc9 lc9Var = this.f;
        lc9Var.h(-14540254, "info1");
        lc9Var.h(-14540254, "info2");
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
        int u0 = yle.u0(i, this.c0);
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
        lg1 lg1Var;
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
        String L02 = fj6.L0(2131743300);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        lc9 lc9Var = this.f;
        lc9Var.setPadding(0, 0, 0, 0);
        lc9Var.setScaleX(1.0f);
        lc9Var.setScaleY(1.0f);
        lg1 lg1Var2 = this.b;
        lg1Var2.setTextSize(1, 15.0f);
        cg0 cg0Var = this.h;
        cg0Var.setVisibility(8);
        lg1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = nm.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lg1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = nm.M(13.0f);
        layoutParams.bottomMargin = 0;
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lc9Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = nm.M(3.0f);
        layoutParams2.width = nm.M(54.0f);
        layoutParams2.height = -2;
        lg1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new v7f(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new w7f((byte) 0));
            movementMethod = null;
        }
        lg1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i8 = this.y;
        int i9 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                X2 = fj6.L0(2131744776);
                CharSequence U2 = nm.U2(fj6.L0(2131744775), runnable);
                this.Q = null;
                this.K = 4000L;
                L0 = U2;
                i4 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                X2 = fj6.L0(2131745751);
                L0 = fj6.Y(2131745736, "ReportSentInfo", new Object[0]);
                this.K = 4000L;
                i4 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    k2d k2dVar = (k2d) obj;
                    SpannableStringBuilder X22 = qe2.W((bxb) obj2) ? nm.X2(fj6.Y(2131742889, "VoipChannelInvitedUser", faf.j(k2dVar))) : nm.X2(fj6.Y(2131742781, "VoipGroupInvitedUser", faf.j(k2dVar)));
                    sd0 sd0Var = new sd0();
                    sd0Var.s(nm.M(12.0f));
                    sd0Var.p(k2dVar);
                    cg0Var.g(k2dVar, sd0Var);
                    cg0Var.setVisibility(0);
                    this.K = 3000L;
                    X2 = X22;
                } else if (i == 44) {
                    bxb bxbVar = (bxb) obj2;
                    if (obj instanceof k2d) {
                        k2d k2dVar2 = (k2d) obj;
                        X2 = qe2.W(bxbVar) ? nm.X2(fj6.Z(2131742860, faf.j(k2dVar2))) : nm.X2(fj6.Z(2131742837, faf.j(k2dVar2)));
                    } else if (obj instanceof bxb) {
                        boolean W = qe2.W(bxbVar);
                        String str2 = ((bxb) obj).title;
                        X2 = W ? nm.X2(fj6.Z(2131742897, str2)) : nm.X2(fj6.Z(2131742854, str2));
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
                    if (obj instanceof k2d) {
                        k2d k2dVar3 = (k2d) obj;
                        sd0Var3.p(k2dVar3);
                        cg0Var.g(k2dVar3, sd0Var3);
                        str = jx2.o(k2dVar3.first_name, k2dVar3.last_name);
                    } else {
                        bxb bxbVar2 = (bxb) obj;
                        sd0Var3.o(bxbVar2);
                        cg0Var.g(bxbVar2, sd0Var3);
                        str = bxbVar2.title;
                    }
                    if (qe2.W((bxb) obj2)) {
                        i5 = 0;
                        X2 = nm.X2(fj6.Y(2131742861, "VoipChannelUserChanged", str));
                    } else {
                        i5 = 0;
                        X2 = nm.X2(fj6.Y(2131742722, "VoipGroupUserChanged", str));
                    }
                    cg0Var.setVisibility(i5);
                    this.K = 3000L;
                } else {
                    if (i == 33) {
                        X2 = fj6.L0(2131742799);
                        this.K = 3000L;
                        lg1Var = lg1Var2;
                        i4 = R.raw.voip_invite;
                    } else {
                        byte b = 10;
                        if (i == 77) {
                            X2 = (CharSequence) obj;
                            this.K = 5000L;
                            if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                                lg1Var = lg1Var2;
                            } else {
                                setOnTouchListener(null);
                                lg1Var = lg1Var2;
                                lg1Var.setMovementMethod(null);
                                setOnClickListener(new hge(this, (TLRPC.Message) obj2, b));
                            }
                            i4 = R.raw.payment_success;
                        } else {
                            lg1Var = lg1Var2;
                            if (i == 30) {
                                X2 = nm.X2(fj6.Y(2131742724, "VoipGroupUserCantNowSpeak", obj instanceof k2d ? faf.j((k2d) obj) : ((bxb) obj).title));
                                this.K = 3000L;
                            } else if (i == 35) {
                                X2 = nm.X2(fj6.Y(2131742723, "VoipGroupUserCantNowSpeakForYou", obj instanceof k2d ? faf.j((k2d) obj) : obj instanceof bxb ? ((bxb) obj).title : ""));
                                this.K = 3000L;
                            } else {
                                if (i == 31) {
                                    X2 = nm.X2(fj6.Y(2131742726, "VoipGroupUserCanNowSpeak", obj instanceof k2d ? faf.j((k2d) obj) : ((bxb) obj).title));
                                    this.K = 3000L;
                                } else if (i == 38) {
                                    X2 = obj instanceof bxb ? nm.X2(fj6.Y(2131742714, "VoipGroupYouCanNowSpeakIn", ((bxb) obj).title)) : nm.X2(fj6.L0(2131742715));
                                    this.K = 3000L;
                                    i4 = R.raw.voip_allow_talk;
                                } else if (i == 42) {
                                    X2 = qe2.W((bxb) obj) ? nm.X2(fj6.L0(2131742870)) : nm.X2(fj6.L0(2131742745));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_mute;
                                } else if (i == 43) {
                                    X2 = qe2.W((bxb) obj) ? nm.X2(fj6.L0(2131742869)) : nm.X2(fj6.L0(2131742744));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_unmute;
                                } else {
                                    int i10 = this.O;
                                    if (i10 == 39 || i10 == 100) {
                                        X2 = nm.X2(fj6.L0(i10 == 39 ? 2131742807 : 2131742718));
                                        this.K = 3000L;
                                        i4 = R.raw.voip_record_start;
                                    } else if (i10 == 40 || i10 == 101) {
                                        String L03 = fj6.L0(i10 == 40 ? 2131742808 : 2131742719);
                                        this.K = 4000L;
                                        lg1Var.setMovementMethod(new jm((byte) 0));
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                        int indexOf = L03.indexOf("**");
                                        int lastIndexOf = L03.lastIndexOf("**");
                                        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                            try {
                                                spannableStringBuilder.setSpan(new z6f("tg://openmessage?user_id=" + t9f.h(i8).e()), indexOf, lastIndexOf - 2, 33);
                                            } catch (Exception e) {
                                                ug4.f(e);
                                            }
                                        }
                                        i4 = R.raw.voip_record_saved;
                                        X2 = spannableStringBuilder;
                                    } else if (i == 36) {
                                        X2 = nm.X2(fj6.Y(2131742725, "VoipGroupUserCanNowSpeakForYou", obj instanceof k2d ? faf.j((k2d) obj) : ((bxb) obj).title));
                                        this.K = 3000L;
                                    } else if (i == 32 || i == 102) {
                                        String j2 = obj instanceof k2d ? faf.j((k2d) obj) : ((bxb) obj).title;
                                        X2 = i == 102 ? nm.X2(fj6.Z(2131742834, j2)) : nm.X2(fj6.Z(2131742754, j2));
                                        this.K = 3000L;
                                        i4 = R.raw.ic_ban;
                                    } else if (i == 9 || i == 10) {
                                        k2d k2dVar4 = (k2d) obj;
                                        X2 = i == 9 ? nm.X2(fj6.Y(2131751218, "EditAdminTransferChannelToast", faf.j(k2dVar4))) : nm.X2(fj6.Y(2131751217, "EditAdminTransferGroupToast", faf.j(k2dVar4)));
                                        i4 = R.raw.contact_check;
                                    } else {
                                        if (i == 8) {
                                            X2 = fj6.Y(2131747366, "NowInContacts", faf.j((k2d) obj));
                                        } else if (i == 87) {
                                            X2 = fj6.Z(2131746141, new Object[0]);
                                        } else if (i == 22) {
                                            if (gj3.D(longValue)) {
                                                X2 = obj == null ? fj6.L0(2131748316) : fj6.L0(2131748315);
                                            } else {
                                                bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-longValue));
                                                X2 = (!qe2.T(O0) || O0.megagroup) ? obj == null ? fj6.L0(2131748318) : fj6.L0(2131748317) : obj == null ? fj6.L0(2131748320) : fj6.L0(2131748319);
                                            }
                                        } else if (i == 23) {
                                            X2 = fj6.L0(2131752118);
                                        } else {
                                            if (i == 6) {
                                                X2 = fj6.L0(2131754122);
                                                L0 = fj6.L0(2131754121);
                                                i4 = R.raw.chats_swipearchive;
                                                i9 = 48;
                                            } else {
                                                if (i10 == 13) {
                                                    X2 = fj6.L0(2131745975);
                                                    L0 = fj6.L0(2131745974);
                                                    i4 = R.raw.wallet_congrats;
                                                } else {
                                                    if (i10 != 14) {
                                                        if (i == 7) {
                                                            X2 = fj6.L0(2131754105);
                                                            if (mk7.w1(i8).L0.isEmpty()) {
                                                                L0 = fj6.L0(2131754104);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        } else if (i == 20 || i == 21) {
                                                            sj7 sj7Var = (sj7) obj2;
                                                            Spannable Q5 = dc7.Q5(oz3.l(sj7Var.b, lg1Var.getPaint().getFontMetricsInt(), false), sj7Var.c, lg1Var.getPaint().getFontMetricsInt(), false);
                                                            this.a = sj7Var.n ? (byte) 26 : (byte) 0;
                                                            if (longValue != 0) {
                                                                if (gj3.B(longValue)) {
                                                                    longValue = mk7.w1(i8).c1(Integer.valueOf(gj3.h(longValue))).user_id;
                                                                }
                                                                if (gj3.D(longValue)) {
                                                                    k2d b2 = mk7.w1(i8).b2(Long.valueOf(longValue));
                                                                    String j3 = faf.j(b2);
                                                                    if (faf.D(b2)) {
                                                                        j3 = fj6.L0(2131745430);
                                                                    } else if (faf.B(b2)) {
                                                                        j3 = fj6.L0(2131745795);
                                                                    }
                                                                    W22 = i == 20 ? nm.W2(fj6.U(2131750616, j3, Q5)) : nm.W2(fj6.U(2131750615, j3, Q5));
                                                                } else {
                                                                    bxb O02 = mk7.w1(i8).O0(Long.valueOf(-longValue));
                                                                    W22 = i == 20 ? nm.W2(fj6.U(2131750722, O02.title, Q5)) : nm.W2(fj6.U(2131750721, O02.title, Q5));
                                                                }
                                                                W2 = W22;
                                                            } else {
                                                                W2 = i == 20 ? nm.W2(fj6.U(2131750718, fj6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), Q5)) : nm.W2(fj6.U(2131750717, fj6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), Q5));
                                                            }
                                                            i4 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                            X2 = W2;
                                                        } else if (i == 19) {
                                                            X2 = this.W;
                                                            i4 = R.raw.ic_delete;
                                                        } else if (i == 82) {
                                                            X2 = fj6.L0(((bw6) obj).b ? 2131753907 : 2131753912);
                                                            i4 = 0;
                                                        } else if (i == 78 || i == 79) {
                                                            int intValue = ((Integer) obj).intValue();
                                                            X2 = i == 78 ? fj6.G(intValue, "PinnedDialogsCount", new Object[0]) : fj6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                            i4 = this.O == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                            if (obj2 instanceof Integer) {
                                                                this.K = ((Integer) obj2).intValue();
                                                            }
                                                        } else {
                                                            X2 = i == 3 ? fj6.L0(2131752170) : fj6.L0(2131752104);
                                                            if (mk7.w1(i8).L0.isEmpty()) {
                                                                L0 = fj6.L0(2131752169);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append((Object) lg1Var.getText());
                                                        sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                        nm.k2(sb.toString());
                                                        if (!e()) {
                                                            int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                            if (measuredWidth == 0) {
                                                                measuredWidth = nm.q.x;
                                                            }
                                                            measureChildWithMargins(textView3, nu8.g(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                            this.r = nm.M(37.0f) + textView3.getMeasuredHeight();
                                                        } else if (c()) {
                                                            this.r = nm.M(52.0f);
                                                        } else if (getParent() instanceof ViewGroup) {
                                                            ViewGroup viewGroup = (ViewGroup) getParent();
                                                            int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                            if (measuredWidth2 <= 0) {
                                                                measuredWidth2 = nm.q.x;
                                                            }
                                                            View view = lg1Var;
                                                            measureChildWithMargins(view, nu8.g(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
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
                                                    X2 = fj6.L0(2131745973);
                                                    L0 = fj6.L0(2131745972);
                                                    i4 = R.raw.wallet_science;
                                                }
                                                i9 = 44;
                                            }
                                            lg1Var.setText(X2);
                                            if (i4 == 0) {
                                                lc9Var.e(i4, i9, i9);
                                                ic9 animatedDrawable = lc9Var.getAnimatedDrawable();
                                                animatedDrawable.h = false;
                                                animatedDrawable.L(animatedDrawable.o());
                                                lc9Var.setVisibility(0);
                                                lc9Var.setProgress(0.0f);
                                                lc9Var.d();
                                            } else {
                                                lc9Var.setVisibility(8);
                                            }
                                            if (L0 == null) {
                                                layoutParams.leftMargin = nm.M(58.0f);
                                                layoutParams.topMargin = nm.M(6.0f);
                                                layoutParams.rightMargin = nm.M(8.0f);
                                                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = nm.M(8.0f);
                                                textView3.setText(L0);
                                                textView3.setVisibility(0);
                                                lg1Var.setTextSize(1, 14.0f);
                                                lg1Var.setTypeface(nm.o());
                                                i6 = 8;
                                            } else {
                                                layoutParams.leftMargin = nm.M(58.0f);
                                                layoutParams.topMargin = nm.M(13.0f);
                                                layoutParams.rightMargin = nm.M(8.0f);
                                                i6 = 8;
                                                textView3.setVisibility(8);
                                                lg1Var.setTextSize(1, 15.0f);
                                                lg1Var.setTypeface(Typeface.DEFAULT);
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
                    lg1Var.setText(X2);
                    if (i4 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i6);
                }
                lg1Var = lg1Var2;
                i4 = 0;
                L0 = null;
                lg1Var.setText(X2);
                if (i4 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i6);
            }
            lg1Var = lg1Var2;
            lg1Var.setText(X2);
            if (i4 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i6);
        } else {
            lg1Var = lg1Var2;
            int i13 = this.O;
            ule uleVar = this.c0;
            if (i13 == 45 || i13 == 46 || i13 == 47 || i13 == 52 || i13 == 53 || i13 == 54 || i13 == 55 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 71 || i13 == 70 || i13 == 75 || i13 == 76 || i13 == 41 || i13 == 78 || i13 == 79 || i13 == 61 || i13 == 80) {
                imageView.setVisibility(8);
                lc9Var.setVisibility(0);
                lg1Var.setTypeface(Typeface.DEFAULT);
                int i14 = this.O;
                long j4 = -1;
                if (i14 == 76) {
                    lg1Var.setText(fj6.L0(2131752824));
                    lc9Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = nm.M(9.0f);
                    lg1Var.setTextSize(1, 14.0f);
                    textView = textView2;
                    z = true;
                } else {
                    z = true;
                    if (i14 == 75) {
                        lg1Var.setText(fj6.L0(2131749218));
                        lc9Var.e(R.raw.chats_infotip, 36, 36);
                        layoutParams.topMargin = nm.M(9.0f);
                        lg1Var.setTextSize(1, 14.0f);
                    } else {
                        if (i == 70) {
                            int intValue2 = ((Integer) obj2).intValue();
                            textView3.setSingleLine(false);
                            lg1Var.setText(fj6.Y(2131753808, "AutoDeleteHintOnText", fj6.c0(intValue2)));
                            lc9Var.e(R.raw.fire_on, 36, 36);
                            layoutParams.topMargin = nm.M(9.0f);
                            this.K = 4000L;
                            lc9Var.setPadding(0, 0, 0, nm.M(3.0f));
                        } else {
                            if (i14 == 71) {
                                lg1Var.setText(fj6.L0(2131753809));
                                lc9Var.e(R.raw.fire_off, 36, 36);
                                lg1Var.setTextSize(1, 14.0f);
                                this.K = 3000L;
                                lc9Var.setPadding(0, 0, 0, nm.M(4.0f));
                            } else if (i14 == 45) {
                                lg1Var.setText(fj6.L0(2131748886));
                                lc9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = nm.M(9.0f);
                                z = true;
                                lg1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 46) {
                                lg1Var.setText(fj6.L0(2131748885));
                                lc9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = nm.M(9.0f);
                                lg1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 47) {
                                lg1Var.setText(fj6.L0(2131748863));
                                lc9Var.e(R.raw.imported, 36, 36);
                                lc9Var.setPadding(0, 0, 0, nm.M(5.0f));
                                layoutParams.topMargin = nm.M(9.0f);
                                lg1Var.setTextSize(1, 14.0f);
                            } else {
                                if (i14 == 52 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 80) {
                                    textView = textView2;
                                    if (!nm.H3()) {
                                        return;
                                    }
                                    int i15 = this.O;
                                    if (i15 == 80) {
                                        lg1Var.setText(fj6.L0(2131751126));
                                    } else if (i15 == 60) {
                                        lg1Var.setText(fj6.L0(2131746827));
                                    } else if (i15 == 56) {
                                        lg1Var.setText(fj6.L0(2131743080));
                                    } else if (i15 == 57) {
                                        lg1Var.setText(fj6.L0(2131749004));
                                    } else if (i15 == 52) {
                                        lg1Var.setText(fj6.L0(2131748195));
                                    } else if (i15 == 59) {
                                        lg1Var.setText(fj6.L0(2131748557));
                                        i2 = R.raw.voip_invite;
                                        lc9Var.e(i2, 30, 30);
                                        this.K = 3000L;
                                        lg1Var.setTextSize(1, 15.0f);
                                    } else {
                                        lg1Var.setText(fj6.L0(2131743609));
                                    }
                                    i2 = R.raw.copy;
                                    lc9Var.e(i2, 30, 30);
                                    this.K = 3000L;
                                    lg1Var.setTextSize(1, 15.0f);
                                } else if (i14 == 54) {
                                    lg1Var.setText(fj6.L0(2131752267));
                                    lc9Var.e(R.raw.silent_unmute, 30, 30);
                                    this.K = 3000L;
                                    lg1Var.setTextSize(1, 15.0f);
                                } else {
                                    textView = textView2;
                                    if (i14 == 55) {
                                        lg1Var.setText(fj6.L0(2131752268));
                                        lc9Var.e(R.raw.silent_mute, 30, 30);
                                        this.K = 3000L;
                                        lg1Var.setTextSize(1, 15.0f);
                                    } else if (i14 == 41) {
                                        if (obj2 != null) {
                                            lg1Var.setText(nm.X2(fj6.Y(2131748829, "InvLinkToChats", fj6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        } else if (longValue == t9f.h(i8).n) {
                                            lg1Var.setText(nm.X2(fj6.L0(2131748827)));
                                        } else if (gj3.y(longValue)) {
                                            lg1Var.setText(nm.X2(fj6.Y(2131748828, "InvLinkToGroup", mk7.w1(i8).O0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            lg1Var.setText(nm.X2(fj6.Y(2131748826, "InvLinkToUser", faf.j(mk7.w1(i8).b2(l)))));
                                        }
                                        lc9Var.e(R.raw.contact_check, 36, 36);
                                        this.K = 3000L;
                                    } else if (i14 == 53) {
                                        Integer num = (Integer) obj;
                                        if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                            int intValue3 = ((Integer) obj2).intValue();
                                            if (num.intValue() == 1) {
                                                lg1Var.setText(nm.X2(fj6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                            } else {
                                                lg1Var.setText(nm.X2(fj6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                            }
                                            lc9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == t9f.h(i8).n) {
                                            if (num.intValue() == 1) {
                                                lg1Var = lg1Var;
                                                lg1Var.setText(nm.U2(fj6.L0(2131750378), new sd((byte) 15)));
                                            } else {
                                                lg1Var = lg1Var;
                                                lg1Var.setText(nm.U2(fj6.L0(2131750371), new sd((byte) 15)));
                                            }
                                            lc9Var.e(R.raw.saved_messages, 30, 30);
                                            this.K = 3000L;
                                        } else {
                                            lg1Var = lg1Var;
                                            if (gj3.y(longValue)) {
                                                bxb O03 = mk7.w1(i8).O0(Long.valueOf(-longValue));
                                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                                String i16 = qe2.p0(O03) ? lt4.i(i8, O03, false) : null;
                                                if (num.intValue() == 1) {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : O03.title;
                                                    }
                                                    lg1Var.setText(nm.X2(fj6.Y(2131750382, "FwdMessageToGroup", i16)));
                                                } else {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : O03.title;
                                                    }
                                                    lg1Var.setText(nm.X2(fj6.Y(2131750375, "FwdMessagesToGroup", i16)));
                                                }
                                            } else {
                                                k2d b22 = mk7.w1(i8).b2(l);
                                                if (num.intValue() == 1) {
                                                    lg1Var.setText(nm.X2(fj6.Y(2131750377, "FwdMessageToUser", faf.j(b22))));
                                                } else {
                                                    lg1Var.setText(nm.X2(fj6.Y(2131750370, "FwdMessagesToUser", faf.j(b22))));
                                                }
                                            }
                                            lc9Var.e(R.raw.forward, 30, 30);
                                        }
                                        j4 = 300;
                                        this.K = 3000L;
                                    } else if (i14 == 61) {
                                        if (obj2 != null) {
                                            lg1Var.setText(nm.X2(fj6.Y(2131753691, "BackgroundToChats", fj6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                            lc9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == t9f.h(i8).n) {
                                            lg1Var.setText(nm.X2(fj6.L0(2131753689)));
                                            lc9Var.e(R.raw.saved_messages, 30, 30);
                                        } else {
                                            if (gj3.y(longValue)) {
                                                lg1Var.setText(nm.X2(fj6.Y(2131753690, "BackgroundToGroup", mk7.w1(i8).O0(Long.valueOf(-longValue)).title)));
                                            } else {
                                                lg1Var.setText(nm.X2(fj6.Y(2131753688, "BackgroundToUser", faf.j(mk7.w1(i8).b2(l)))));
                                            }
                                            lc9Var.e(R.raw.forward, 30, 30);
                                        }
                                        this.K = 3000L;
                                    }
                                }
                                j = j4;
                                i3 = 8;
                                z = false;
                                textView3.setVisibility(i3);
                                ane.X(textView, yle.pj, uleVar);
                                linearLayout.setVisibility(i3);
                                layoutParams.leftMargin = nm.M(58.0f);
                                layoutParams.rightMargin = nm.M(8.0f);
                                lc9Var.setProgress(0.0f);
                                lc9Var.d();
                                if (j > 0) {
                                    lc9Var.postDelayed(new axe(this, (byte) 15), j);
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((Object) lg1Var.getText());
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
                            ane.X(textView, yle.pj, uleVar);
                            linearLayout.setVisibility(i3);
                            layoutParams.leftMargin = nm.M(58.0f);
                            layoutParams.rightMargin = nm.M(8.0f);
                            lc9Var.setProgress(0.0f);
                            lc9Var.d();
                            if (j > 0) {
                            }
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append((Object) lg1Var.getText());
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
                        ane.X(textView, yle.pj, uleVar);
                        linearLayout.setVisibility(i3);
                        layoutParams.leftMargin = nm.M(58.0f);
                        layoutParams.rightMargin = nm.M(8.0f);
                        lc9Var.setProgress(0.0f);
                        lc9Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb222 = new StringBuilder();
                        sb222.append((Object) lg1Var.getText());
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
                ane.X(textView, yle.pj, uleVar);
                linearLayout.setVisibility(i3);
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(8.0f);
                lc9Var.setProgress(0.0f);
                lc9Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) lg1Var.getText());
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
                k2d k2dVar5 = (k2d) obj2;
                imageView.setVisibility(8);
                lc9Var.setVisibility(0);
                if (intValue4 != 0) {
                    lg1Var.setTypeface(nm.o());
                    lg1Var.setTextSize(1, 14.0f);
                    lc9Var.a.clear();
                    int i17 = yle.qj;
                    i(i17, "BODY", false);
                    i(i17, "Wibe Big", false);
                    i(i17, "Wibe Big 3", false);
                    i(i17, "Wibe Small", false);
                    lg1Var.setText(fj6.L0(2131746147));
                    lc9Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (k2dVar5 != null) {
                        textView3.setText(fj6.Y(2131746145, "ProximityAlertSetInfoUser", faf.j(k2dVar5), fj6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(fj6.Y(2131746146, "ProximityAlertSetInfoGroup2", fj6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = nm.M(6.0f);
                } else {
                    lg1Var.setTypeface(Typeface.DEFAULT);
                    lg1Var.setTextSize(1, 15.0f);
                    lc9Var.a.clear();
                    int i18 = yle.qj;
                    i(i18, "Body Main", false);
                    i(i18, "Body Top", false);
                    i(i18, "Line", false);
                    i(i18, "Curve Big", false);
                    i(i18, "Curve Small", false);
                    layoutParams.topMargin = nm.M(14.0f);
                    lg1Var.setText(fj6.L0(2131746148));
                    lc9Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    ane.X(textView2, yle.pj, uleVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = nm.M(58.0f);
                lc9Var.setProgress(0.0f);
                lc9Var.d();
            } else if (i13 == 11) {
                lg1Var.setText(fj6.L0(2131753840));
                lc9Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.topMargin = nm.M(6.0f);
                textView3.setText(((isb) obj).app_name);
                textView3.setVisibility(0);
                lg1Var.setTextSize(1, 14.0f);
                lg1Var.setTypeface(nm.o());
                ane.X(textView2, yle.j7, uleVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                lc9Var.setVisibility(0);
                lc9Var.setProgress(0.0f);
                lc9Var.d();
            } else if (i13 == 15) {
                this.K = 10000L;
                textView2.setText(fj6.L0(2131747349));
                lg1Var.setText(fj6.L0(2131750725));
                lc9Var.e(R.raw.filter_new, 36, 36);
                int M3 = nm.M(26.0f) + ((int) Math.ceil(nu8.e(textView2, textView2.getPaint())));
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = nm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L04 = fj6.L0(2131750726);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new z6f("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                lc9Var.setVisibility(0);
                lc9Var.setProgress(0.0f);
                lc9Var.d();
            } else if (i13 == 16 || i13 == 17) {
                this.K = 4000L;
                lg1Var.setTextSize(1, 14.0f);
                lg1Var.setGravity(16);
                lg1Var.setMinHeight(nm.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    lg1Var.setText(nm.X2(fj6.L0(2131751373)));
                    lc9Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        lg1Var.setText(nm.X2(fj6.L0(2131751601)));
                    } else {
                        String K0 = fj6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            lg1Var.setText(oz3.l(fj6.Y(2131751374, "DiceEmojiInfo", str3), lg1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            lg1Var.setText(oz3.l(K0, lg1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    lc9Var.setImageDrawable(oz3.g(str3));
                    lc9Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = nm.M(14.0f);
                    layoutParams.bottomMargin = nm.M(14.0f);
                    layoutParams2.leftMargin = nm.M(14.0f);
                    layoutParams2.width = nm.M(26.0f);
                    layoutParams2.height = nm.M(26.0f);
                }
                textView2.setText(fj6.L0(2131745150));
                if (this.O == 16) {
                    M = nm.M(26.0f) + ((int) Math.ceil(nu8.e(textView2, textView2.getPaint())));
                    textView2.setVisibility(0);
                    ane.X(textView2, yle.pj, uleVar);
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
                lc9Var.setVisibility(0);
            } else if (i13 == 18) {
                this.K = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                lg1Var.setTextSize(1, 14.0f);
                lg1Var.setGravity(16);
                lg1Var.setText((CharSequence) obj);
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
                lc9Var.setVisibility(0);
                lc9Var.e(R.raw.chats_infotip, 36, 36);
                lc9Var.setProgress(0.0f);
                lc9Var.d();
                lg1Var.setMovementMethod(new jm((byte) 0));
            } else if (i13 == 12) {
                lg1Var.setText(fj6.L0(2131751933));
                lc9Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(48.0f);
                layoutParams.topMargin = nm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = nm.M(48.0f);
                String L05 = fj6.L0(2131751932);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new z6f("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                lc9Var.setVisibility(0);
            } else if (i13 == 84) {
                lg1Var.setVisibility(0);
                lg1Var.setTextSize(1, 15.0f);
                lg1Var.setTypeface(Typeface.DEFAULT);
                lg1Var.setText(nm.X2(fj6.L0(2131743270)));
                lc9Var.setVisibility(0);
                lc9Var.e(R.raw.voice_to_text, 36, 36);
                lc9Var.setProgress(0.0f);
                lc9Var.d();
                textView2.setText(fj6.L0(2131746566));
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(26.0f) + ((int) Math.ceil(nu8.e(textView2, textView2.getPaint())));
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
                lg1Var.setVisibility(0);
                lg1Var.setTextSize(1, 15.0f);
                lg1Var.setTypeface(nm.o());
                lg1Var.setText(fj6.L0(2131743721));
                lc9Var.setVisibility(0);
                lc9Var.e(R.raw.hint_swipe_reply, 64, 64);
                lc9Var.setProgress(0.0f);
                lc9Var.d();
                textView3.setVisibility(0);
                textView3.setText(fj6.L0(2131743720));
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(26.0f) + ((int) Math.ceil(nu8.e(textView2, textView2.getPaint())));
                layoutParams.topMargin = nm.M(6.0f);
                layoutParams.height = -2;
                cg0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i13 == 90 || i13 == 91 || i13 == 92 || i13 == 93 || i13 == 94) {
                switch (i13) {
                    case ex7.a1 /* 90 */:
                        lg1Var.setText(fj6.G((int) mp0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case ex7.b1 /* 91 */:
                        lg1Var.setText(fj6.L0(2131753227));
                        break;
                    case ex7.c1 /* 92 */:
                        lg1Var.setText(fj6.G((int) mp0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case ex7.d1 /* 93 */:
                        lg1Var.setText(nm.X2(fj6.G(mp0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case ex7.e1 /* 94 */:
                        lg1Var.setText(fj6.L0(2131753288));
                        break;
                }
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.rightMargin = nm.M(8.0f);
                lg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                lg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                lc9Var.setVisibility(0);
                lc9Var.e(R.raw.chats_infotip, 36, 36);
                lc9Var.setProgress(0.0f);
                lc9Var.d();
            } else {
                int i19 = 2;
                if (i13 != 2) {
                    if (i13 == 4) {
                        i19 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = nm.M(58.0f);
                        bw6 bw6Var = (bw6) obj;
                        lg1Var.setText(fj6.L0(bw6Var.b ? 2131753907 : 2131753912));
                        linearLayout.setVisibility(0);
                        lg1Var.setTextSize(1, 15.0f);
                        lg1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        cg0Var.setVisibility(0);
                        cg0Var.setRoundRadius(nm.M(2.0f));
                        String str4 = bw6Var.c;
                        if (str4 != null) {
                            cg0Var.p(str4, null, yle.L4);
                        } else if (bw6Var.I != null) {
                            cg0Var.s(bw6Var.J, bw6Var.K, true);
                            boolean z3 = bw6Var.b;
                            int i20 = bw6Var.C;
                            if (z3) {
                                StringBuilder m = mob.m(i20, "vthumb://", ":");
                                m.append(bw6Var.I);
                                cg0Var.p(m.toString(), null, yle.L4);
                            } else {
                                StringBuilder m2 = mob.m(i20, "thumb://", ":");
                                m2.append(bw6Var.I);
                                cg0Var.p(m2.toString(), null, yle.L4);
                            }
                        } else {
                            cg0Var.setImageDrawable(yle.L4);
                        }
                    } else {
                        layoutParams.leftMargin = nm.M(45.0f);
                        layoutParams.topMargin = nm.M(13.0f);
                        layoutParams.rightMargin = 0;
                        lg1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        lg1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        lc9Var.setVisibility(8);
                        int i21 = this.O;
                        if (i21 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = nm.M(26.0f) + ((int) Math.ceil(nu8.e(textView2, textView2.getPaint())));
                                layoutParams.leftMargin = nm.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = nm.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = nm.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                lg1Var.setText(fj6.Y(2131750581, "FolderLinkDeletedTitle", str5));
                                lg1Var.setTypeface(nm.o());
                                textView3.setVisibility(0);
                                textView3.setText(fj6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                lg1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                lg1Var.setText(nm.X2(fj6.Y(2131750585, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i21 == 81 || i21 == 0 || i21 == 26) {
                            lg1Var.setText(fj6.L0(2131748935));
                        } else if (i21 == 27) {
                            lg1Var.setText(fj6.L0(2131752103));
                        } else if (i21 == 95) {
                            if (gj3.y(longValue)) {
                                bxb O04 = mk7.w1(i8).O0(Long.valueOf(-longValue));
                                if (qe2.p0(O04)) {
                                    lg1Var.setText(fj6.L0(2131747950));
                                } else if (!qe2.T(O04) || O04.megagroup) {
                                    lg1Var.setText(fj6.L0(2131749072));
                                } else {
                                    lg1Var.setText(fj6.L0(2131752319));
                                }
                            } else {
                                lg1Var.setText(fj6.L0(2131752166));
                            }
                        } else if (gj3.y(longValue)) {
                            bxb O05 = mk7.w1(i8).O0(Long.valueOf(-longValue));
                            if (qe2.p0(O05)) {
                                lg1Var.setText(fj6.L0(2131747950));
                            } else if (!qe2.T(O05) || O05.megagroup) {
                                lg1Var.setText(fj6.L0(2131749091));
                            } else {
                                lg1Var.setText(fj6.L0(2131752350));
                            }
                        } else {
                            lg1Var.setText(fj6.L0(2131752166));
                        }
                        if (this.O != 81) {
                            for (int i22 = 0; i22 < arrayList.size(); i22++) {
                                mk7 w1 = mk7.w1(i8);
                                long longValue2 = ((Long) arrayList.get(i22)).longValue();
                                int i23 = this.O;
                                w1.a(longValue2, i23 == 0 || i23 == 26);
                            }
                        }
                    }
                }
                if (i == i19) {
                    lg1Var.setText(fj6.L0(2131752170));
                } else {
                    lg1Var.setText(fj6.L0(2131752104));
                }
                layoutParams.leftMargin = nm.M(58.0f);
                layoutParams.topMargin = nm.M(13.0f);
                layoutParams.rightMargin = 0;
                lg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                lg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                lc9Var.setVisibility(0);
                lc9Var.e(R.raw.chats_archived, 36, 36);
                lc9Var.setProgress(0.0f);
                lc9Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) lg1Var.getText());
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
                canvas.translate(rectF.centerX() - (this.N / 2), y69.d(1.0f, this.k0, nm.M(10.0f), nm.M(17.2f)));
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

    @Override // rle
    public final void updateColors() {
        ule uleVar;
        ArrayList arrayList = this.e0;
        try {
            if (this.d0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                uleVar = this.c0;
                if (i >= size) {
                    break;
                }
                int u0 = yle.u0(((Integer) this.f0.get(i)).intValue(), uleVar);
                lc9 lc9Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.g0.get(i)).booleanValue()) {
                    u0 |= -16777216;
                }
                lc9Var.h(u0, str);
                i++;
            }
            Paint paint = this.I;
            int i2 = yle.qj;
            paint.setColor(yle.u0(i2, uleVar));
            this.H.setColor(yle.u0(i2, uleVar));
            yle.B1(yle.u0(yle.oj, uleVar), this.b0);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                yle.G1(linearLayout.getBackground(), yle.u0(yle.pj, uleVar) & 587202559, true);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(long j, int i) {
    }

    public UndoView(ooe ooeVar, Context context) {
        this(context, ooeVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
