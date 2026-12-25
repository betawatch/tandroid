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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements w6c {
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
    public final wh1 b;
    public final ShapeDrawable b0;
    public final TextView c;
    public final z6c c0;
    public final TextView d;
    public boolean d0;
    public final ImageView e;
    public final ArrayList e0;
    public final yi9 f;
    public final ArrayList f0;
    public final ArrayList g0;
    public final yg0 h;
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

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, z6c z6cVar) {
        super(context);
        this.a = (byte) 0;
        this.y = yuc.w0;
        this.O = -1;
        this.a0 = 1;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = cn.M(8.0f);
        this.k0 = 1.0f;
        this.c0 = z6cVar;
        this.s = eVar;
        this.V = z;
        wh1 wh1Var = new wh1(this, context, z6cVar);
        this.b = wh1Var;
        wh1Var.setTextSize(1, 15.0f);
        int i = d7c.qj;
        f8c.X(wh1Var, i, z6cVar);
        int i2 = d7c.pj;
        f8c.G(wh1Var, i2, z6cVar);
        wh1Var.setMovementMethod(new btc(this));
        addView(wh1Var, eff.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        f8c.X(textView, i, z6cVar);
        f8c.G(textView, i2, z6cVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new ym((byte) 0));
        addView(textView, eff.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        yi9 yi9Var = new yi9(context);
        this.f = yi9Var;
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = d7c.oj;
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
        addView(yi9Var, eff.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.h = yg0Var;
        yg0Var.setRoundRadius(cn.M(15.0f));
        addView(yg0Var, eff.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(d7c.W(d7c.u0(i2, z6cVar) & 587202559, cn.M(2.0f), cn.M(2.0f)));
        addView(linearLayout, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new zsc(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, eff.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        yw2.t(textView2, 1, 14.0f);
        k09.y(textView2, i2, z6cVar, null, 2131743334);
        linearLayout.addView(textView2, eff.t(-2, -2, 19, 6, 4, 8, 4));
        this.J = new RectF(cn.M(15.0f), cn.M(15.0f), cn.M(33.0f), cn.M(33.0f));
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(d7c.u0(i, z6cVar));
        TextPaint textPaint = new TextPaint(1);
        this.H = textPaint;
        textPaint.setTextSize(cn.M(12.0f));
        textPaint.setTypeface(cn.o());
        textPaint.setColor(d7c.u0(i, z6cVar));
        setWillNotDraw(false);
        this.b0 = d7c.Z(cn.M(10.0f), d7c.u0(i3, z6cVar));
        setOnTouchListener(new v72((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.oj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.O;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && cq7.w1(this.y).L0.isEmpty()) || (i = this.O) == 83 || i == 85) {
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
                    cq7 w1 = cq7.w1(this.y);
                    int i4 = this.O;
                    boolean z2 = i4 == 0 || i4 == 26;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) w1.W.f(longValue);
                    if (dialog != null) {
                        if (z2) {
                            w1.A0.l(longValue);
                        } else {
                            w1.z0.l(longValue);
                            if (!z) {
                                w1.y.add(dialog);
                                w1.n5(null);
                            }
                        }
                        if (!z) {
                            w1.getNotificationCenter().k(v28.r, Boolean.TRUE);
                        }
                    }
                    g(this.O, longValue);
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
            animatorSet.addListener(new rhb(this, (byte) 22));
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
        float measuredHeight = (getMeasuredHeight() - this.l0) + cn.M(9.0f);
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
        d7c.B1(-115203550, this.b0);
        wh1 wh1Var = this.b;
        f8c.q(wh1Var);
        int i3 = d7c.pj;
        z6c z6cVar = this.c0;
        f8c.G(wh1Var, i3, z6cVar);
        TextView textView = this.c;
        f8c.q(textView);
        f8c.G(textView, i3, z6cVar);
        wh1Var.setTextColor(-1);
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
        yi9 yi9Var = this.f;
        yi9Var.h(-14540254, "info1");
        yi9Var.h(-14540254, "info2");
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
        int u0 = d7c.u0(i, this.c0);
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
    /* JADX WARN: Removed duplicated region for block: B:45:0x1715  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1737  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x181b  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x16fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x1772  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        wh1 wh1Var;
        boolean z;
        TextView textView;
        int i2;
        long j;
        byte b;
        int M;
        CharSequence W2;
        int i3;
        SpannableStringBuilder V2;
        SpannableStringBuilder V22;
        CharSequence L0;
        String str;
        int i4;
        int i5;
        int i6;
        if (!cn.G3() && ((i6 = this.O) == 52 || i6 == 56 || i6 == 57 || i6 == 58 || i6 == 59 || i6 == 60 || i6 == 80 || i6 == 33)) {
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
        String L02 = uo6.L0(2131743334);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        yi9 yi9Var = this.f;
        yi9Var.setPadding(0, 0, 0, 0);
        yi9Var.setScaleX(1.0f);
        yi9Var.setScaleY(1.0f);
        wh1 wh1Var2 = this.b;
        wh1Var2.setTextSize(1, 15.0f);
        yg0 yg0Var = this.h;
        yg0Var.setVisibility(8);
        wh1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = cn.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wh1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = cn.M(13.0f);
        layoutParams.bottomMargin = 0;
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) yi9Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = cn.M(3.0f);
        layoutParams2.width = cn.M(54.0f);
        layoutParams2.height = -2;
        wh1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new zsc(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new atc((byte) 0));
            movementMethod = null;
        }
        wh1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i7 = this.y;
        int i8 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                W2 = uo6.L0(2131744809);
                CharSequence T2 = cn.T2(uo6.L0(2131744808), runnable);
                this.Q = null;
                this.K = 4000L;
                L0 = T2;
                i3 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                W2 = uo6.L0(2131745784);
                L0 = uo6.Y(2131745769, "ReportSentInfo", new Object[0]);
                this.K = 4000L;
                i3 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    TLRPC.User user = (TLRPC.User) obj;
                    SpannableStringBuilder W22 = fh2.W((TLRPC.Chat) obj2) ? cn.W2(uo6.Y(2131742924, "VoipChannelInvitedUser", lvc.j(user))) : cn.W2(uo6.Y(2131742816, "VoipGroupInvitedUser", lvc.j(user)));
                    le0 le0Var = new le0();
                    le0Var.s(cn.M(12.0f));
                    le0Var.q(user);
                    yg0Var.g(user, le0Var);
                    yg0Var.setVisibility(0);
                    this.K = 3000L;
                    W2 = W22;
                } else if (i == 44) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) obj;
                        W2 = fh2.W(chat) ? cn.W2(uo6.Z(2131742895, lvc.j(user2))) : cn.W2(uo6.Z(2131742872, lvc.j(user2)));
                    } else if (obj instanceof TLRPC.Chat) {
                        boolean W = fh2.W(chat);
                        String str2 = ((TLRPC.Chat) obj).title;
                        W2 = W ? cn.W2(uo6.Z(2131742932, str2)) : cn.W2(uo6.Z(2131742889, str2));
                    } else {
                        W2 = "";
                    }
                    le0 le0Var2 = new le0();
                    le0Var2.s(cn.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    le0Var2.o(tLObject);
                    yg0Var.g(tLObject, le0Var2);
                    yg0Var.setVisibility(0);
                    this.K = 3000L;
                } else if (i == 37) {
                    le0 le0Var3 = new le0();
                    le0Var3.s(cn.M(12.0f));
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user3 = (TLRPC.User) obj;
                        le0Var3.q(user3);
                        yg0Var.g(user3, le0Var3);
                        str = h03.n(user3.first_name, user3.last_name);
                    } else {
                        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                        le0Var3.p(chat2);
                        yg0Var.g(chat2, le0Var3);
                        str = chat2.title;
                    }
                    if (fh2.W((TLRPC.Chat) obj2)) {
                        i4 = 0;
                        W2 = cn.W2(uo6.Y(2131742896, "VoipChannelUserChanged", str));
                    } else {
                        i4 = 0;
                        W2 = cn.W2(uo6.Y(2131742757, "VoipGroupUserChanged", str));
                    }
                    yg0Var.setVisibility(i4);
                    this.K = 3000L;
                } else {
                    if (i == 33) {
                        W2 = uo6.L0(2131742834);
                        this.K = 3000L;
                        wh1Var = wh1Var2;
                        i3 = R.raw.voip_invite;
                    } else {
                        byte b2 = 10;
                        if (i == 77) {
                            W2 = (CharSequence) obj;
                            this.K = 5000L;
                            if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                                wh1Var = wh1Var2;
                            } else {
                                setOnTouchListener(null);
                                wh1Var = wh1Var2;
                                wh1Var.setMovementMethod(null);
                                setOnClickListener(new i1c(this, (TLRPC.Message) obj2, b2));
                            }
                            i3 = R.raw.payment_success;
                        } else {
                            wh1Var = wh1Var2;
                            if (i == 30) {
                                W2 = cn.W2(uo6.Y(2131742759, "VoipGroupUserCantNowSpeak", obj instanceof TLRPC.User ? lvc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                this.K = 3000L;
                            } else if (i == 35) {
                                W2 = cn.W2(uo6.Y(2131742758, "VoipGroupUserCantNowSpeakForYou", obj instanceof TLRPC.User ? lvc.j((TLRPC.User) obj) : obj instanceof TLRPC.Chat ? ((TLRPC.Chat) obj).title : ""));
                                this.K = 3000L;
                            } else {
                                if (i == 31) {
                                    W2 = cn.W2(uo6.Y(2131742761, "VoipGroupUserCanNowSpeak", obj instanceof TLRPC.User ? lvc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                    this.K = 3000L;
                                } else if (i == 38) {
                                    W2 = obj instanceof TLRPC.Chat ? cn.W2(uo6.Y(2131742749, "VoipGroupYouCanNowSpeakIn", ((TLRPC.Chat) obj).title)) : cn.W2(uo6.L0(2131742750));
                                    this.K = 3000L;
                                    i3 = R.raw.voip_allow_talk;
                                } else if (i == 42) {
                                    W2 = fh2.W((TLRPC.Chat) obj) ? cn.W2(uo6.L0(2131742905)) : cn.W2(uo6.L0(2131742780));
                                    this.K = 3000L;
                                    i3 = R.raw.ic_mute;
                                } else if (i == 43) {
                                    W2 = fh2.W((TLRPC.Chat) obj) ? cn.W2(uo6.L0(2131742904)) : cn.W2(uo6.L0(2131742779));
                                    this.K = 3000L;
                                    i3 = R.raw.ic_unmute;
                                } else {
                                    int i9 = this.O;
                                    if (i9 == 39 || i9 == 100) {
                                        W2 = cn.W2(uo6.L0(i9 == 39 ? 2131742842 : 2131742753));
                                        this.K = 3000L;
                                        i3 = R.raw.voip_record_start;
                                    } else if (i9 == 40 || i9 == 101) {
                                        String L03 = uo6.L0(i9 == 40 ? 2131742843 : 2131742754);
                                        this.K = 4000L;
                                        wh1Var.setMovementMethod(new ym((byte) 0));
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                        int indexOf = L03.indexOf("**");
                                        int lastIndexOf = L03.lastIndexOf("**");
                                        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                            try {
                                                spannableStringBuilder.setSpan(new csc("tg://openmessage?user_id=" + yuc.h(i7).e()), indexOf, lastIndexOf - 2, 33);
                                            } catch (Exception e) {
                                                rk4.f(e);
                                            }
                                        }
                                        i3 = R.raw.voip_record_saved;
                                        W2 = spannableStringBuilder;
                                    } else if (i == 36) {
                                        W2 = cn.W2(uo6.Y(2131742760, "VoipGroupUserCanNowSpeakForYou", obj instanceof TLRPC.User ? lvc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                        this.K = 3000L;
                                    } else if (i == 32 || i == 102) {
                                        String j2 = obj instanceof TLRPC.User ? lvc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title;
                                        W2 = i == 102 ? cn.W2(uo6.Z(2131742869, j2)) : cn.W2(uo6.Z(2131742789, j2));
                                        this.K = 3000L;
                                        i3 = R.raw.ic_ban;
                                    } else if (i == 9 || i == 10) {
                                        TLRPC.User user4 = (TLRPC.User) obj;
                                        W2 = i == 9 ? cn.W2(uo6.Y(2131751218, "EditAdminTransferChannelToast", lvc.j(user4))) : cn.W2(uo6.Y(2131751217, "EditAdminTransferGroupToast", lvc.j(user4)));
                                        i3 = R.raw.contact_check;
                                    } else {
                                        if (i == 8) {
                                            W2 = uo6.Y(2131747399, "NowInContacts", lvc.j((TLRPC.User) obj));
                                        } else if (i == 87) {
                                            W2 = uo6.Z(2131746174, new Object[0]);
                                        } else if (i == 22) {
                                            if (im3.D(longValue)) {
                                                W2 = obj == null ? uo6.L0(2131748349) : uo6.L0(2131748348);
                                            } else {
                                                TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-longValue));
                                                W2 = (!fh2.T(O0) || O0.megagroup) ? obj == null ? uo6.L0(2131748351) : uo6.L0(2131748350) : obj == null ? uo6.L0(2131748353) : uo6.L0(2131748352);
                                            }
                                        } else if (i == 23) {
                                            W2 = uo6.L0(2131752118);
                                        } else {
                                            if (i == 6) {
                                                W2 = uo6.L0(2131754122);
                                                L0 = uo6.L0(2131754121);
                                                i3 = R.raw.chats_swipearchive;
                                                i8 = 48;
                                            } else {
                                                if (i9 == 13) {
                                                    W2 = uo6.L0(2131746008);
                                                    L0 = uo6.L0(2131746007);
                                                    i3 = R.raw.wallet_congrats;
                                                } else {
                                                    if (i9 != 14) {
                                                        if (i == 7) {
                                                            W2 = uo6.L0(2131754105);
                                                            if (cq7.w1(i7).L0.isEmpty()) {
                                                                L0 = uo6.L0(2131754104);
                                                                i3 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i3 = R.raw.chats_infotip;
                                                        } else if (i == 20 || i == 21) {
                                                            ip7 ip7Var = (ip7) obj2;
                                                            Spannable O5 = qh7.O5(s24.l(ip7Var.b, wh1Var.getPaint().getFontMetricsInt(), false), ip7Var.c, wh1Var.getPaint().getFontMetricsInt(), false);
                                                            this.a = ip7Var.n ? (byte) 26 : (byte) 0;
                                                            if (longValue != 0) {
                                                                if (im3.B(longValue)) {
                                                                    longValue = cq7.w1(i7).c1(Integer.valueOf(im3.h(longValue))).user_id;
                                                                }
                                                                if (im3.D(longValue)) {
                                                                    TLRPC.User b22 = cq7.w1(i7).b2(Long.valueOf(longValue));
                                                                    String j3 = lvc.j(b22);
                                                                    if (lvc.D(b22)) {
                                                                        j3 = uo6.L0(2131745463);
                                                                    } else if (lvc.B(b22)) {
                                                                        j3 = uo6.L0(2131745828);
                                                                    }
                                                                    V22 = i == 20 ? cn.V2(uo6.U(2131750616, j3, O5)) : cn.V2(uo6.U(2131750615, j3, O5));
                                                                } else {
                                                                    TLRPC.Chat O02 = cq7.w1(i7).O0(Long.valueOf(-longValue));
                                                                    V22 = i == 20 ? cn.V2(uo6.U(2131750722, O02.title, O5)) : cn.V2(uo6.U(2131750721, O02.title, O5));
                                                                }
                                                                V2 = V22;
                                                            } else {
                                                                V2 = i == 20 ? cn.V2(uo6.U(2131750718, uo6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), O5)) : cn.V2(uo6.U(2131750717, uo6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), O5));
                                                            }
                                                            i3 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                            W2 = V2;
                                                        } else if (i == 19) {
                                                            W2 = this.W;
                                                            i3 = R.raw.ic_delete;
                                                        } else if (i == 82) {
                                                            W2 = uo6.L0(((l17) obj).b ? 2131753907 : 2131753912);
                                                            i3 = 0;
                                                        } else if (i == 78 || i == 79) {
                                                            int intValue = ((Integer) obj).intValue();
                                                            W2 = i == 78 ? uo6.G(intValue, "PinnedDialogsCount", new Object[0]) : uo6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                            i3 = this.O == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                            if (obj2 instanceof Integer) {
                                                                this.K = ((Integer) obj2).intValue();
                                                            }
                                                        } else {
                                                            W2 = i == 3 ? uo6.L0(2131752170) : uo6.L0(2131752104);
                                                            if (cq7.w1(i7).L0.isEmpty()) {
                                                                L0 = uo6.L0(2131752169);
                                                                i3 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i3 = R.raw.chats_infotip;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append((Object) wh1Var.getText());
                                                        sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                        cn.k2(sb.toString());
                                                        if (!e()) {
                                                            int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                            if (measuredWidth == 0) {
                                                                measuredWidth = cn.q.x;
                                                            }
                                                            measureChildWithMargins(textView3, k09.g(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                            this.r = cn.M(37.0f) + textView3.getMeasuredHeight();
                                                        } else if (c()) {
                                                            this.r = cn.M(52.0f);
                                                        } else if (getParent() instanceof ViewGroup) {
                                                            ViewGroup viewGroup = (ViewGroup) getParent();
                                                            int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                            if (measuredWidth2 <= 0) {
                                                                measuredWidth2 = cn.q.x;
                                                            }
                                                            View view = wh1Var;
                                                            measureChildWithMargins(view, k09.g(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                            int measuredHeight = view.getMeasuredHeight();
                                                            int i10 = this.O;
                                                            int M2 = cn.M((i10 == 16 || i10 == 17 || i10 == 18 || i10 == 84 || i10 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                            this.r = M2;
                                                            int i11 = this.O;
                                                            if (i11 == 18) {
                                                                this.r = Math.max(M2, cn.M(52.0f));
                                                            } else if (i11 == 25) {
                                                                this.r = Math.max(M2, cn.M(50.0f));
                                                            } else if (z) {
                                                                this.r = M2 - cn.M(8.0f);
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
                                                    W2 = uo6.L0(2131746006);
                                                    L0 = uo6.L0(2131746005);
                                                    i3 = R.raw.wallet_science;
                                                }
                                                i8 = 44;
                                            }
                                            wh1Var.setText(W2);
                                            if (i3 == 0) {
                                                yi9Var.e(i3, i8, i8);
                                                vi9 animatedDrawable = yi9Var.getAnimatedDrawable();
                                                animatedDrawable.h = false;
                                                animatedDrawable.L(animatedDrawable.o());
                                                yi9Var.setVisibility(0);
                                                yi9Var.setProgress(0.0f);
                                                yi9Var.d();
                                            } else {
                                                yi9Var.setVisibility(8);
                                            }
                                            if (L0 == null) {
                                                layoutParams.leftMargin = cn.M(58.0f);
                                                layoutParams.topMargin = cn.M(6.0f);
                                                layoutParams.rightMargin = cn.M(8.0f);
                                                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = cn.M(8.0f);
                                                textView3.setText(L0);
                                                textView3.setVisibility(0);
                                                wh1Var.setTextSize(1, 14.0f);
                                                wh1Var.setTypeface(cn.o());
                                                i5 = 8;
                                            } else {
                                                layoutParams.leftMargin = cn.M(58.0f);
                                                layoutParams.topMargin = cn.M(13.0f);
                                                layoutParams.rightMargin = cn.M(8.0f);
                                                i5 = 8;
                                                textView3.setVisibility(8);
                                                wh1Var.setTextSize(1, 15.0f);
                                                wh1Var.setTypeface(Typeface.DEFAULT);
                                            }
                                            linearLayout.setVisibility(i5);
                                        }
                                        i3 = R.raw.contact_check;
                                    }
                                    i8 = 36;
                                }
                                i3 = R.raw.voip_unmuted;
                            }
                            i3 = R.raw.voip_muted;
                        }
                    }
                    L0 = null;
                    wh1Var.setText(W2);
                    if (i3 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i5);
                }
                wh1Var = wh1Var2;
                i3 = 0;
                L0 = null;
                wh1Var.setText(W2);
                if (i3 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i5);
            }
            wh1Var = wh1Var2;
            wh1Var.setText(W2);
            if (i3 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i5);
        } else {
            wh1Var = wh1Var2;
            int i12 = this.O;
            z6c z6cVar = this.c0;
            if (i12 == 45 || i12 == 46 || i12 == 47 || i12 == 52 || i12 == 53 || i12 == 54 || i12 == 55 || i12 == 56 || i12 == 57 || i12 == 58 || i12 == 59 || i12 == 60 || i12 == 71 || i12 == 70 || i12 == 75 || i12 == 76 || i12 == 41 || i12 == 78 || i12 == 79 || i12 == 61 || i12 == 80) {
                imageView.setVisibility(8);
                yi9Var.setVisibility(0);
                wh1Var.setTypeface(Typeface.DEFAULT);
                int i13 = this.O;
                long j4 = -1;
                if (i13 == 76) {
                    wh1Var.setText(uo6.L0(2131752824));
                    yi9Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = cn.M(9.0f);
                    wh1Var.setTextSize(1, 14.0f);
                    textView = textView2;
                    z = true;
                } else {
                    z = true;
                    if (i13 == 75) {
                        wh1Var.setText(uo6.L0(2131749218));
                        yi9Var.e(R.raw.chats_infotip, 36, 36);
                        layoutParams.topMargin = cn.M(9.0f);
                        wh1Var.setTextSize(1, 14.0f);
                    } else {
                        if (i == 70) {
                            int intValue2 = ((Integer) obj2).intValue();
                            textView3.setSingleLine(false);
                            wh1Var.setText(uo6.Y(2131753808, "AutoDeleteHintOnText", uo6.c0(intValue2)));
                            yi9Var.e(R.raw.fire_on, 36, 36);
                            layoutParams.topMargin = cn.M(9.0f);
                            this.K = 4000L;
                            yi9Var.setPadding(0, 0, 0, cn.M(3.0f));
                        } else {
                            if (i13 == 71) {
                                wh1Var.setText(uo6.L0(2131753809));
                                yi9Var.e(R.raw.fire_off, 36, 36);
                                wh1Var.setTextSize(1, 14.0f);
                                this.K = 3000L;
                                yi9Var.setPadding(0, 0, 0, cn.M(4.0f));
                            } else if (i13 == 45) {
                                wh1Var.setText(uo6.L0(2131748886));
                                yi9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = cn.M(9.0f);
                                z = true;
                                wh1Var.setTextSize(1, 14.0f);
                            } else if (i13 == 46) {
                                wh1Var.setText(uo6.L0(2131748885));
                                yi9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = cn.M(9.0f);
                                wh1Var.setTextSize(1, 14.0f);
                            } else if (i13 == 47) {
                                wh1Var.setText(uo6.L0(2131748863));
                                yi9Var.e(R.raw.imported, 36, 36);
                                yi9Var.setPadding(0, 0, 0, cn.M(5.0f));
                                layoutParams.topMargin = cn.M(9.0f);
                                wh1Var.setTextSize(1, 14.0f);
                            } else {
                                if (i13 == 52 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 80) {
                                    textView = textView2;
                                    if (!cn.G3()) {
                                        return;
                                    }
                                    int i14 = this.O;
                                    if (i14 == 80) {
                                        wh1Var.setText(uo6.L0(2131751126));
                                    } else if (i14 == 60) {
                                        wh1Var.setText(uo6.L0(2131746860));
                                    } else if (i14 == 56) {
                                        wh1Var.setText(uo6.L0(2131743114));
                                    } else if (i14 == 57) {
                                        wh1Var.setText(uo6.L0(2131749004));
                                    } else if (i14 == 52) {
                                        wh1Var.setText(uo6.L0(2131748228));
                                    } else if (i14 == 59) {
                                        wh1Var.setText(uo6.L0(2131748560));
                                        i2 = R.raw.voip_invite;
                                        yi9Var.e(i2, 30, 30);
                                        this.K = 3000L;
                                        wh1Var.setTextSize(1, 15.0f);
                                    } else {
                                        wh1Var.setText(uo6.L0(2131743643));
                                    }
                                    i2 = R.raw.copy;
                                    yi9Var.e(i2, 30, 30);
                                    this.K = 3000L;
                                    wh1Var.setTextSize(1, 15.0f);
                                } else if (i13 == 54) {
                                    wh1Var.setText(uo6.L0(2131752267));
                                    yi9Var.e(R.raw.silent_unmute, 30, 30);
                                    this.K = 3000L;
                                    wh1Var.setTextSize(1, 15.0f);
                                } else {
                                    textView = textView2;
                                    if (i13 == 55) {
                                        wh1Var.setText(uo6.L0(2131752268));
                                        yi9Var.e(R.raw.silent_mute, 30, 30);
                                        this.K = 3000L;
                                        wh1Var.setTextSize(1, 15.0f);
                                    } else if (i13 == 41) {
                                        if (obj2 != null) {
                                            wh1Var.setText(cn.W2(uo6.Y(2131748829, "InvLinkToChats", uo6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        } else if (longValue == yuc.h(i7).n) {
                                            wh1Var.setText(cn.W2(uo6.L0(2131748827)));
                                        } else if (im3.y(longValue)) {
                                            wh1Var.setText(cn.W2(uo6.Y(2131748828, "InvLinkToGroup", cq7.w1(i7).O0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            wh1Var.setText(cn.W2(uo6.Y(2131748826, "InvLinkToUser", lvc.j(cq7.w1(i7).b2(l)))));
                                        }
                                        yi9Var.e(R.raw.contact_check, 36, 36);
                                        this.K = 3000L;
                                    } else if (i13 == 53) {
                                        Integer num = (Integer) obj;
                                        if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                            int intValue3 = ((Integer) obj2).intValue();
                                            if (num.intValue() == 1) {
                                                wh1Var.setText(cn.W2(uo6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                            } else {
                                                wh1Var.setText(cn.W2(uo6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                            }
                                            yi9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == yuc.h(i7).n) {
                                            if (num.intValue() == 1) {
                                                wh1Var = wh1Var;
                                                wh1Var.setText(cn.T2(uo6.L0(2131750378), new wd((byte) 15)));
                                            } else {
                                                wh1Var = wh1Var;
                                                wh1Var.setText(cn.T2(uo6.L0(2131750371), new wd((byte) 15)));
                                            }
                                            yi9Var.e(R.raw.saved_messages, 30, 30);
                                            this.K = 3000L;
                                        } else {
                                            wh1Var = wh1Var;
                                            if (im3.y(longValue)) {
                                                TLRPC.Chat O03 = cq7.w1(i7).O0(Long.valueOf(-longValue));
                                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                                String i15 = fh2.p0(O03) ? nx4.i(i7, O03, false) : null;
                                                if (num.intValue() == 1) {
                                                    if (i15 == null) {
                                                        i15 = tL_forumTopic != null ? tL_forumTopic.title : O03.title;
                                                    }
                                                    wh1Var.setText(cn.W2(uo6.Y(2131750382, "FwdMessageToGroup", i15)));
                                                } else {
                                                    if (i15 == null) {
                                                        i15 = tL_forumTopic != null ? tL_forumTopic.title : O03.title;
                                                    }
                                                    wh1Var.setText(cn.W2(uo6.Y(2131750375, "FwdMessagesToGroup", i15)));
                                                }
                                            } else {
                                                TLRPC.User b23 = cq7.w1(i7).b2(l);
                                                if (num.intValue() == 1) {
                                                    wh1Var.setText(cn.W2(uo6.Y(2131750377, "FwdMessageToUser", lvc.j(b23))));
                                                } else {
                                                    wh1Var.setText(cn.W2(uo6.Y(2131750370, "FwdMessagesToUser", lvc.j(b23))));
                                                }
                                            }
                                            yi9Var.e(R.raw.forward, 30, 30);
                                        }
                                        j4 = 300;
                                        this.K = 3000L;
                                    } else if (i13 == 61) {
                                        if (obj2 != null) {
                                            wh1Var.setText(cn.W2(uo6.Y(2131753691, "BackgroundToChats", uo6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                            yi9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == yuc.h(i7).n) {
                                            wh1Var.setText(cn.W2(uo6.L0(2131753689)));
                                            yi9Var.e(R.raw.saved_messages, 30, 30);
                                        } else {
                                            if (im3.y(longValue)) {
                                                wh1Var.setText(cn.W2(uo6.Y(2131753690, "BackgroundToGroup", cq7.w1(i7).O0(Long.valueOf(-longValue)).title)));
                                            } else {
                                                wh1Var.setText(cn.W2(uo6.Y(2131753688, "BackgroundToUser", lvc.j(cq7.w1(i7).b2(l)))));
                                            }
                                            yi9Var.e(R.raw.forward, 30, 30);
                                        }
                                        this.K = 3000L;
                                    }
                                }
                                j = j4;
                                b = 8;
                                z = false;
                                textView3.setVisibility(b);
                                f8c.X(textView, d7c.pj, z6cVar);
                                linearLayout.setVisibility(b);
                                layoutParams.leftMargin = cn.M(58.0f);
                                layoutParams.rightMargin = cn.M(8.0f);
                                yi9Var.setProgress(0.0f);
                                yi9Var.d();
                                if (j > 0) {
                                    yi9Var.postDelayed(new ulc(this, b), j);
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((Object) wh1Var.getText());
                                if (textView3.getVisibility() == 0) {
                                }
                                sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                cn.k2(sb2.toString());
                                if (!e()) {
                                }
                                if (getVisibility() == 0) {
                                }
                            }
                            textView = textView2;
                            j = j4;
                            b = 8;
                            z = false;
                            textView3.setVisibility(b);
                            f8c.X(textView, d7c.pj, z6cVar);
                            linearLayout.setVisibility(b);
                            layoutParams.leftMargin = cn.M(58.0f);
                            layoutParams.rightMargin = cn.M(8.0f);
                            yi9Var.setProgress(0.0f);
                            yi9Var.d();
                            if (j > 0) {
                            }
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append((Object) wh1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            cn.k2(sb22.toString());
                            if (!e()) {
                            }
                            if (getVisibility() == 0) {
                            }
                        }
                        textView = textView2;
                        j = -1;
                        b = 8;
                        z = true;
                        textView3.setVisibility(b);
                        f8c.X(textView, d7c.pj, z6cVar);
                        linearLayout.setVisibility(b);
                        layoutParams.leftMargin = cn.M(58.0f);
                        layoutParams.rightMargin = cn.M(8.0f);
                        yi9Var.setProgress(0.0f);
                        yi9Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb222 = new StringBuilder();
                        sb222.append((Object) wh1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        cn.k2(sb222.toString());
                        if (!e()) {
                        }
                        if (getVisibility() == 0) {
                        }
                    }
                    textView = textView2;
                }
                j = -1;
                b = 8;
                textView3.setVisibility(b);
                f8c.X(textView, d7c.pj, z6cVar);
                linearLayout.setVisibility(b);
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.rightMargin = cn.M(8.0f);
                yi9Var.setProgress(0.0f);
                yi9Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) wh1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                cn.k2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i12 == 24 || i12 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                TLRPC.User user5 = (TLRPC.User) obj2;
                imageView.setVisibility(8);
                yi9Var.setVisibility(0);
                if (intValue4 != 0) {
                    wh1Var.setTypeface(cn.o());
                    wh1Var.setTextSize(1, 14.0f);
                    yi9Var.a.clear();
                    int i16 = d7c.qj;
                    i(i16, "BODY", false);
                    i(i16, "Wibe Big", false);
                    i(i16, "Wibe Big 3", false);
                    i(i16, "Wibe Small", false);
                    wh1Var.setText(uo6.L0(2131746180));
                    yi9Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (user5 != null) {
                        textView3.setText(uo6.Y(2131746178, "ProximityAlertSetInfoUser", lvc.j(user5), uo6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(uo6.Y(2131746179, "ProximityAlertSetInfoGroup2", uo6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = cn.M(6.0f);
                } else {
                    wh1Var.setTypeface(Typeface.DEFAULT);
                    wh1Var.setTextSize(1, 15.0f);
                    yi9Var.a.clear();
                    int i17 = d7c.qj;
                    i(i17, "Body Main", false);
                    i(i17, "Body Top", false);
                    i(i17, "Line", false);
                    i(i17, "Curve Big", false);
                    i(i17, "Curve Small", false);
                    layoutParams.topMargin = cn.M(14.0f);
                    wh1Var.setText(uo6.L0(2131746181));
                    yi9Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    f8c.X(textView2, d7c.pj, z6cVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = cn.M(58.0f);
                yi9Var.setProgress(0.0f);
                yi9Var.d();
            } else if (i12 == 11) {
                wh1Var.setText(uo6.L0(2131753840));
                yi9Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.topMargin = cn.M(6.0f);
                textView3.setText(((TLRPC.TL_authorization) obj).app_name);
                textView3.setVisibility(0);
                wh1Var.setTextSize(1, 14.0f);
                wh1Var.setTypeface(cn.o());
                f8c.X(textView2, d7c.j7, z6cVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                yi9Var.setVisibility(0);
                yi9Var.setProgress(0.0f);
                yi9Var.d();
            } else if (i12 == 15) {
                this.K = 10000L;
                textView2.setText(uo6.L0(2131747382));
                wh1Var.setText(uo6.L0(2131750725));
                yi9Var.e(R.raw.filter_new, 36, 36);
                int M3 = cn.M(26.0f) + ((int) Math.ceil(k09.e(textView2, textView2.getPaint())));
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = cn.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L04 = uo6.L0(2131750726);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new csc("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                yi9Var.setVisibility(0);
                yi9Var.setProgress(0.0f);
                yi9Var.d();
            } else if (i12 == 16 || i12 == 17) {
                this.K = 4000L;
                wh1Var.setTextSize(1, 14.0f);
                wh1Var.setGravity(16);
                wh1Var.setMinHeight(cn.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    wh1Var.setText(cn.W2(uo6.L0(2131751373)));
                    yi9Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        wh1Var.setText(cn.W2(uo6.L0(2131751601)));
                    } else {
                        String K0 = uo6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            wh1Var.setText(s24.l(uo6.Y(2131751374, "DiceEmojiInfo", str3), wh1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            wh1Var.setText(s24.l(K0, wh1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    yi9Var.setImageDrawable(s24.g(str3));
                    yi9Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = cn.M(14.0f);
                    layoutParams.bottomMargin = cn.M(14.0f);
                    layoutParams2.leftMargin = cn.M(14.0f);
                    layoutParams2.width = cn.M(26.0f);
                    layoutParams2.height = cn.M(26.0f);
                }
                textView2.setText(uo6.L0(2131745183));
                if (this.O == 16) {
                    M = cn.M(26.0f) + ((int) Math.ceil(k09.e(textView2, textView2.getPaint())));
                    textView2.setVisibility(0);
                    f8c.X(textView2, d7c.pj, z6cVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    M = cn.M(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.rightMargin = M;
                layoutParams.topMargin = cn.M(6.0f);
                layoutParams.bottomMargin = cn.M(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                yi9Var.setVisibility(0);
            } else if (i12 == 18) {
                this.K = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                wh1Var.setTextSize(1, 14.0f);
                wh1Var.setGravity(16);
                wh1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.rightMargin = cn.M(8.0f);
                layoutParams.topMargin = cn.M(6.0f);
                layoutParams.bottomMargin = cn.M(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int M4 = cn.M(8.0f);
                layoutParams2.bottomMargin = M4;
                layoutParams2.topMargin = M4;
                yi9Var.setVisibility(0);
                yi9Var.e(R.raw.chats_infotip, 36, 36);
                yi9Var.setProgress(0.0f);
                yi9Var.d();
                wh1Var.setMovementMethod(new ym((byte) 0));
            } else if (i12 == 12) {
                wh1Var.setText(uo6.L0(2131751933));
                yi9Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.rightMargin = cn.M(48.0f);
                layoutParams.topMargin = cn.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = cn.M(48.0f);
                String L05 = uo6.L0(2131751932);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new csc("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                yi9Var.setVisibility(0);
            } else if (i12 == 84) {
                wh1Var.setVisibility(0);
                wh1Var.setTextSize(1, 15.0f);
                wh1Var.setTypeface(Typeface.DEFAULT);
                wh1Var.setText(cn.W2(uo6.L0(2131743304)));
                yi9Var.setVisibility(0);
                yi9Var.e(R.raw.voice_to_text, 36, 36);
                yi9Var.setProgress(0.0f);
                yi9Var.d();
                textView2.setText(uo6.L0(2131746599));
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.rightMargin = cn.M(26.0f) + ((int) Math.ceil(k09.e(textView2, textView2.getPaint())));
                int M5 = cn.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                yg0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i12 == 85) {
                wh1Var.setVisibility(0);
                wh1Var.setTextSize(1, 15.0f);
                wh1Var.setTypeface(cn.o());
                wh1Var.setText(uo6.L0(2131743755));
                yi9Var.setVisibility(0);
                yi9Var.e(R.raw.hint_swipe_reply, 64, 64);
                yi9Var.setProgress(0.0f);
                yi9Var.d();
                textView3.setVisibility(0);
                textView3.setText(uo6.L0(2131743754));
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.rightMargin = cn.M(26.0f) + ((int) Math.ceil(k09.e(textView2, textView2.getPaint())));
                layoutParams.topMargin = cn.M(6.0f);
                layoutParams.height = -2;
                yg0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i12 == 90 || i12 == 91 || i12 == 92 || i12 == 93 || i12 == 94) {
                switch (i12) {
                    case v28.a1 /* 90 */:
                        wh1Var.setText(uo6.G((int) mq0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case v28.b1 /* 91 */:
                        wh1Var.setText(uo6.L0(2131753227));
                        break;
                    case v28.c1 /* 92 */:
                        wh1Var.setText(uo6.G((int) mq0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case v28.d1 /* 93 */:
                        wh1Var.setText(cn.W2(uo6.G(mq0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case v28.e1 /* 94 */:
                        wh1Var.setText(uo6.L0(2131753288));
                        break;
                }
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.rightMargin = cn.M(8.0f);
                wh1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                wh1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                yi9Var.setVisibility(0);
                yi9Var.e(R.raw.chats_infotip, 36, 36);
                yi9Var.setProgress(0.0f);
                yi9Var.d();
            } else {
                int i18 = 2;
                if (i12 != 2) {
                    if (i12 == 4) {
                        i18 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = cn.M(58.0f);
                        l17 l17Var = (l17) obj;
                        wh1Var.setText(uo6.L0(l17Var.b ? 2131753907 : 2131753912));
                        linearLayout.setVisibility(0);
                        wh1Var.setTextSize(1, 15.0f);
                        wh1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        yg0Var.setVisibility(0);
                        yg0Var.setRoundRadius(cn.M(2.0f));
                        String str4 = l17Var.c;
                        if (str4 != null) {
                            yg0Var.p(str4, null, d7c.L4);
                        } else if (l17Var.I != null) {
                            yg0Var.s(l17Var.J, l17Var.K, true);
                            boolean z3 = l17Var.b;
                            int i19 = l17Var.C;
                            if (z3) {
                                StringBuilder l2 = bxb.l(i19, "vthumb://", ":");
                                l2.append(l17Var.I);
                                yg0Var.p(l2.toString(), null, d7c.L4);
                            } else {
                                StringBuilder l3 = bxb.l(i19, "thumb://", ":");
                                l3.append(l17Var.I);
                                yg0Var.p(l3.toString(), null, d7c.L4);
                            }
                        } else {
                            yg0Var.setImageDrawable(d7c.L4);
                        }
                    } else {
                        layoutParams.leftMargin = cn.M(45.0f);
                        layoutParams.topMargin = cn.M(13.0f);
                        layoutParams.rightMargin = 0;
                        wh1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        wh1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        yi9Var.setVisibility(8);
                        int i20 = this.O;
                        if (i20 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = cn.M(26.0f) + ((int) Math.ceil(k09.e(textView2, textView2.getPaint())));
                                layoutParams.leftMargin = cn.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = cn.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = cn.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                wh1Var.setText(uo6.Y(2131750581, "FolderLinkDeletedTitle", str5));
                                wh1Var.setTypeface(cn.o());
                                textView3.setVisibility(0);
                                textView3.setText(uo6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                wh1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                wh1Var.setText(cn.W2(uo6.Y(2131750585, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i20 == 81 || i20 == 0 || i20 == 26) {
                            wh1Var.setText(uo6.L0(2131748935));
                        } else if (i20 == 27) {
                            wh1Var.setText(uo6.L0(2131752103));
                        } else if (i20 == 95) {
                            if (im3.y(longValue)) {
                                TLRPC.Chat O04 = cq7.w1(i7).O0(Long.valueOf(-longValue));
                                if (fh2.p0(O04)) {
                                    wh1Var.setText(uo6.L0(2131747983));
                                } else if (!fh2.T(O04) || O04.megagroup) {
                                    wh1Var.setText(uo6.L0(2131749072));
                                } else {
                                    wh1Var.setText(uo6.L0(2131752319));
                                }
                            } else {
                                wh1Var.setText(uo6.L0(2131752166));
                            }
                        } else if (im3.y(longValue)) {
                            TLRPC.Chat O05 = cq7.w1(i7).O0(Long.valueOf(-longValue));
                            if (fh2.p0(O05)) {
                                wh1Var.setText(uo6.L0(2131747983));
                            } else if (!fh2.T(O05) || O05.megagroup) {
                                wh1Var.setText(uo6.L0(2131749091));
                            } else {
                                wh1Var.setText(uo6.L0(2131752350));
                            }
                        } else {
                            wh1Var.setText(uo6.L0(2131752166));
                        }
                        if (this.O != 81) {
                            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                                cq7 w1 = cq7.w1(i7);
                                long longValue2 = ((Long) arrayList.get(i21)).longValue();
                                int i22 = this.O;
                                w1.a(longValue2, i22 == 0 || i22 == 26);
                            }
                        }
                    }
                }
                if (i == i18) {
                    wh1Var.setText(uo6.L0(2131752170));
                } else {
                    wh1Var.setText(uo6.L0(2131752104));
                }
                layoutParams.leftMargin = cn.M(58.0f);
                layoutParams.topMargin = cn.M(13.0f);
                layoutParams.rightMargin = 0;
                wh1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                wh1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                yi9Var.setVisibility(0);
                yi9Var.e(R.raw.chats_archived, 36, 36);
                yi9Var.setProgress(0.0f);
                yi9Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) wh1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        cn.k2(sb22222.toString());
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
            float measuredHeight = (getMeasuredHeight() - this.l0) + this.h0 + cn.M(1.0f);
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
                    canvas.translate(rectF.centerX() - (this.N / 2), (cn.M(10.0f) * this.k0) + cn.M(17.2f));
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
                canvas.translate(rectF.centerX() - (this.N / 2), hd9.d(1.0f, this.k0, cn.M(10.0f), cn.M(17.2f)));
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
            setTranslationY(((this.l0 - this.h0) + cn.M(8.0f)) - this.T);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            setTranslationY(((f - this.h0) + cn.M(8.0f)) - this.T);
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

    @Override // w6c
    public final void updateColors() {
        z6c z6cVar;
        ArrayList arrayList = this.e0;
        try {
            if (this.d0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                z6cVar = this.c0;
                if (i >= size) {
                    break;
                }
                int u0 = d7c.u0(((Integer) this.f0.get(i)).intValue(), z6cVar);
                yi9 yi9Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.g0.get(i)).booleanValue()) {
                    u0 |= -16777216;
                }
                yi9Var.h(u0, str);
                i++;
            }
            Paint paint = this.I;
            int i2 = d7c.qj;
            paint.setColor(d7c.u0(i2, z6cVar));
            this.H.setColor(d7c.u0(i2, z6cVar));
            d7c.B1(d7c.u0(d7c.oj, z6cVar), this.b0);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                d7c.G1(linearLayout.getBackground(), d7c.u0(d7c.pj, z6cVar) & 587202559, true);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(y9c y9cVar, Context context) {
        this(context, y9cVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
