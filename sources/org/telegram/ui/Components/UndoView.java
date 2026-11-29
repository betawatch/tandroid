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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements tqb {
    public static final /* synthetic */ int j0 = 0;
    public final TextPaint E;
    public final Paint F;
    public final RectF G;
    public long H;
    public int I;
    public String J;
    public int K;
    public int L;
    public ArrayList M;
    public Runnable N;
    public Runnable O;
    public long P;
    public float Q;
    public boolean R;
    public final boolean S;
    public CharSequence T;
    public int U;
    public final ShapeDrawable V;
    public final wqb W;
    public byte a;
    public boolean a0;
    public final tf1 b;
    public final ArrayList b0;
    public final TextView c;
    public final ArrayList c0;
    public final TextView d;
    public final ArrayList d0;
    public final ImageView e;
    public int e0;
    public final t49 f;
    public StaticLayout f0;
    public StaticLayout g0;
    public final df0 h;
    public float h0;
    public float i0;
    public final LinearLayout n;
    public int r;
    public final org.telegram.ui.ActionBar.e s;
    public Object w;
    public Object x;
    public final int y;

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, wqb wqbVar) {
        super(context);
        this.a = (byte) 0;
        this.y = aec.t0;
        this.L = -1;
        this.U = 1;
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = hm.L(8.0f);
        this.h0 = 1.0f;
        this.W = wqbVar;
        this.s = eVar;
        this.S = z;
        tf1 tf1Var = new tf1(this, context, wqbVar);
        this.b = tf1Var;
        tf1Var.setTextSize(1, 15.0f);
        int i = brb.yj;
        asb.X(tf1Var, i, wqbVar);
        int i2 = brb.xj;
        asb.G(tf1Var, i2, wqbVar);
        tf1Var.setMovementMethod(new fcc(this));
        addView(tf1Var, dve.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        asb.X(textView, i, wqbVar);
        asb.G(textView, i2, wqbVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new dm((byte) 0));
        addView(textView, dve.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        t49 t49Var = new t49(context);
        this.f = t49Var;
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = brb.wj;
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
        addView(t49Var, dve.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context);
        this.h = df0Var;
        df0Var.setRoundRadius(hm.L(15.0f));
        addView(df0Var, dve.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(brb.Y(brb.v0(i2, wqbVar) & 587202559, hm.L(2.0f), hm.L(2.0f)));
        addView(linearLayout, dve.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new ecc(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        asb.s(imageView, i2, wqbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, dve.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        ht2.t(textView2, 1, 14.0f);
        um8.x(textView2, i2, wqbVar, null, 2131743508);
        linearLayout.addView(textView2, dve.t(-2, -2, 19, 6, 4, 8, 4));
        this.G = new RectF(hm.L(15.0f), hm.L(15.0f), hm.L(33.0f), hm.L(33.0f));
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(brb.v0(i, wqbVar));
        TextPaint textPaint = new TextPaint(1);
        this.E = textPaint;
        textPaint.setTextSize(hm.L(12.0f));
        textPaint.setTypeface(hm.o());
        textPaint.setColor(brb.v0(i, wqbVar));
        setWillNotDraw(false);
        this.V = brb.b0(hm.L(10.0f), brb.v0(i3, wqbVar));
        setOnTouchListener(new ytb((byte) 4));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.wj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.L;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && ye7.t1(this.y).G0.isEmpty()) || (i = this.L) == 83 || i == 85) {
            return true;
        }
        return i == 88 && (obj = this.x) != null && ((Integer) obj).intValue() > 0;
    }

    public void d(int i, boolean z) {
        if (getVisibility() == 0 && this.R) {
            this.w = null;
            this.x = null;
            this.R = false;
            Runnable runnable = this.N;
            if (runnable != null) {
                if (z) {
                    runnable.run();
                }
                this.N = null;
            }
            Runnable runnable2 = this.O;
            if (runnable2 != null) {
                if (!z) {
                    runnable2.run();
                }
                this.O = null;
            }
            int i2 = this.L;
            if (i2 == 0 || i2 == 1 || i2 == 95 || i2 == 26 || i2 == 27) {
                for (int i3 = 0; i3 < this.M.size(); i3++) {
                    long longValue = ((Long) this.M.get(i3)).longValue();
                    ye7 t1 = ye7.t1(this.y);
                    int i4 = this.L;
                    boolean z2 = i4 == 0 || i4 == 26;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) t1.R.f(longValue);
                    if (dialog != null) {
                        if (z2) {
                            t1.v0.l(longValue);
                        } else {
                            t1.u0.l(longValue);
                            if (!z) {
                                t1.y.add(dialog);
                                t1.i5(null);
                            }
                        }
                        if (!z) {
                            t1.getNotificationCenter().k(op7.r, Boolean.TRUE);
                        }
                    }
                    g(this.L, longValue);
                }
            }
            boolean z3 = this.S;
            if (i == 0) {
                setEnterOffset((z3 ? -1.0f : 1.0f) * (this.e0 + this.r));
                setVisibility(4);
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            if (i == 1) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this, "enterOffset", (z3 ? -1.0f : 1.0f) * (this.e0 + this.r)));
                animatorSet.setDuration(250L);
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<UndoView, Float>) View.SCALE_X, 0.8f), ObjectAnimator.ofFloat(this, (Property<UndoView, Float>) View.SCALE_Y, 0.8f), ObjectAnimator.ofFloat(this, (Property<UndoView, Float>) View.ALPHA, 0.0f));
                animatorSet.setDuration(180L);
            }
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.addListener(new ocb(this, (byte) 13));
            animatorSet.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.Q == 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        float measuredHeight = (getMeasuredHeight() - this.i0) + hm.L(9.0f);
        if (measuredHeight > 0.0f) {
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
            super.dispatchDraw(canvas);
        }
        canvas.restore();
    }

    public final boolean e() {
        int i = this.L;
        return i == 12 || i == 15 || i == 24 || i == 74 || i == 83;
    }

    public final boolean f() {
        int i = this.L;
        return i == 6 || i == 3 || i == 5 || i == 7 || i == 8 || i == 87 || i == 9 || i == 10 || i == 13 || i == 14 || i == 19 || i == 20 || i == 21 || i == 22 || i == 23 || i == 30 || i == 31 || i == 32 || i == 102 || i == 33 || i == 34 || i == 35 || i == 36 || i == 74 || i == 37 || i == 38 || i == 39 || i == 40 || i == 42 || i == 43 || i == 77 || i == 44 || i == 78 || i == 79 || i == 100 || i == 101 || i == 83;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.V;
    }

    public Object getCurrentInfoObject() {
        return this.w;
    }

    public float getEnterOffset() {
        return this.i0;
    }

    public View getUndoButton() {
        return this.n;
    }

    public final void h(int i, int i2) {
        this.a0 = true;
        brb.A1(-115203550, this.V);
        tf1 tf1Var = this.b;
        asb.q(tf1Var);
        int i3 = brb.xj;
        wqb wqbVar = this.W;
        asb.G(tf1Var, i3, wqbVar);
        TextView textView = this.c;
        asb.q(textView);
        asb.G(textView, i3, wqbVar);
        tf1Var.setTextColor(-1);
        textView.setTextColor(-1);
        ArrayList arrayList = this.b0;
        int indexOf = arrayList.indexOf("info1");
        ArrayList arrayList2 = this.d0;
        ArrayList arrayList3 = this.c0;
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
        t49 t49Var = this.f;
        t49Var.h(-14540254, "info1");
        t49Var.h(-14540254, "info2");
    }

    public final void i(int i, String str, boolean z) {
        ArrayList arrayList = this.b0;
        int indexOf = arrayList.indexOf(str);
        ArrayList arrayList2 = this.d0;
        ArrayList arrayList3 = this.c0;
        if (indexOf >= 0) {
            arrayList3.set(indexOf, Integer.valueOf(i));
            arrayList2.set(indexOf, Boolean.valueOf(z));
        } else {
            arrayList.add(str);
            arrayList3.add(Integer.valueOf(i));
            arrayList2.add(Boolean.valueOf(z));
        }
        int v0 = brb.v0(i, this.W);
        if (z) {
            v0 |= -16777216;
        }
        this.f.h(v0, str);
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
    /* JADX WARN: Removed duplicated region for block: B:45:0x1733  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1755  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x1837  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x1717  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x1790  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        tf1 tf1Var;
        TextView textView;
        int i2;
        boolean z;
        long j;
        int i3;
        int L;
        CharSequence S2;
        int i4;
        SpannableStringBuilder R2;
        SpannableStringBuilder R22;
        CharSequence L0;
        String str;
        int i5;
        int i6;
        int i7;
        if (!hm.C3() && ((i7 = this.L) == 52 || i7 == 56 || i7 == 57 || i7 == 58 || i7 == 59 || i7 == 60 || i7 == 80 || i7 == 33)) {
            return;
        }
        Runnable runnable3 = this.N;
        if (runnable3 != null) {
            runnable3.run();
        }
        this.R = true;
        this.N = runnable;
        this.O = runnable2;
        this.M = arrayList;
        Long l = (Long) arrayList.get(0);
        long longValue = l.longValue();
        this.L = i;
        this.H = 5000L;
        this.w = obj;
        this.x = obj2;
        this.P = SystemClock.elapsedRealtime();
        String L02 = nd6.L0(2131743508);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        t49 t49Var = this.f;
        t49Var.setPadding(0, 0, 0, 0);
        t49Var.setScaleX(1.0f);
        t49Var.setScaleY(1.0f);
        tf1 tf1Var2 = this.b;
        tf1Var2.setTextSize(1, 15.0f);
        df0 df0Var = this.h;
        df0Var.setVisibility(8);
        tf1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = hm.L(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tf1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = hm.L(13.0f);
        layoutParams.bottomMargin = 0;
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) t49Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = hm.L(3.0f);
        layoutParams2.width = hm.L(54.0f);
        layoutParams2.height = -2;
        tf1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new ecc(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new ytb((byte) 5));
            movementMethod = null;
        }
        tf1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i8 = this.y;
        int i9 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                S2 = nd6.L0(2131744978);
                CharSequence P2 = hm.P2(nd6.L0(2131744977), runnable);
                this.N = null;
                this.H = 4000L;
                L0 = P2;
                i4 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                S2 = nd6.L0(2131745917);
                L0 = nd6.Y(2131745902, "ReportSentInfo", new Object[0]);
                this.H = 4000L;
                i4 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    TLRPC.User user = (TLRPC.User) obj;
                    SpannableStringBuilder S22 = de2.W((TLRPC.Chat) obj2) ? hm.S2(nd6.Y(2131743099, "VoipChannelInvitedUser", nec.j(user))) : hm.S2(nd6.Y(2131742991, "VoipGroupInvitedUser", nec.j(user)));
                    rc0 rc0Var = new rc0();
                    rc0Var.s(hm.L(12.0f));
                    rc0Var.q(user);
                    df0Var.g(user, rc0Var);
                    df0Var.setVisibility(0);
                    this.H = 3000L;
                    S2 = S22;
                } else if (i == 44) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) obj;
                        S2 = de2.W(chat) ? hm.S2(nd6.Z(2131743070, nec.j(user2))) : hm.S2(nd6.Z(2131743047, nec.j(user2)));
                    } else if (obj instanceof TLRPC.Chat) {
                        boolean W = de2.W(chat);
                        String str2 = ((TLRPC.Chat) obj).title;
                        S2 = W ? hm.S2(nd6.Z(2131743107, str2)) : hm.S2(nd6.Z(2131743064, str2));
                    } else {
                        S2 = "";
                    }
                    rc0 rc0Var2 = new rc0();
                    rc0Var2.s(hm.L(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    rc0Var2.o(tLObject);
                    df0Var.g(tLObject, rc0Var2);
                    df0Var.setVisibility(0);
                    this.H = 3000L;
                } else if (i == 37) {
                    rc0 rc0Var3 = new rc0();
                    rc0Var3.s(hm.L(12.0f));
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user3 = (TLRPC.User) obj;
                        rc0Var3.q(user3);
                        df0Var.g(user3, rc0Var3);
                        str = rw2.n(user3.first_name, user3.last_name);
                    } else {
                        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                        rc0Var3.p(chat2);
                        df0Var.g(chat2, rc0Var3);
                        str = chat2.title;
                    }
                    if (de2.W((TLRPC.Chat) obj2)) {
                        i5 = 0;
                        S2 = hm.S2(nd6.Y(2131743071, "VoipChannelUserChanged", str));
                    } else {
                        i5 = 0;
                        S2 = hm.S2(nd6.Y(2131742932, "VoipGroupUserChanged", str));
                    }
                    df0Var.setVisibility(i5);
                    this.H = 3000L;
                } else {
                    if (i == 33) {
                        S2 = nd6.L0(2131743009);
                        this.H = 3000L;
                        tf1Var = tf1Var2;
                        i4 = R.raw.voip_invite;
                    } else {
                        byte b = 7;
                        if (i == 77) {
                            S2 = (CharSequence) obj;
                            this.H = 5000L;
                            if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                                tf1Var = tf1Var2;
                            } else {
                                setOnTouchListener(null);
                                tf1Var = tf1Var2;
                                tf1Var.setMovementMethod(null);
                                setOnClickListener(new jmb(this, (TLRPC.Message) obj2, b));
                            }
                            i4 = R.raw.payment_success;
                        } else {
                            tf1Var = tf1Var2;
                            if (i == 30) {
                                S2 = hm.S2(nd6.Y(2131742934, "VoipGroupUserCantNowSpeak", obj instanceof TLRPC.User ? nec.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                this.H = 3000L;
                            } else if (i == 35) {
                                S2 = hm.S2(nd6.Y(2131742933, "VoipGroupUserCantNowSpeakForYou", obj instanceof TLRPC.User ? nec.j((TLRPC.User) obj) : obj instanceof TLRPC.Chat ? ((TLRPC.Chat) obj).title : ""));
                                this.H = 3000L;
                            } else {
                                if (i == 31) {
                                    S2 = hm.S2(nd6.Y(2131742936, "VoipGroupUserCanNowSpeak", obj instanceof TLRPC.User ? nec.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                    this.H = 3000L;
                                } else if (i == 38) {
                                    S2 = obj instanceof TLRPC.Chat ? hm.S2(nd6.Y(2131742924, "VoipGroupYouCanNowSpeakIn", ((TLRPC.Chat) obj).title)) : hm.S2(nd6.L0(2131742925));
                                    this.H = 3000L;
                                    i4 = R.raw.voip_allow_talk;
                                } else if (i == 42) {
                                    S2 = de2.W((TLRPC.Chat) obj) ? hm.S2(nd6.L0(2131743080)) : hm.S2(nd6.L0(2131742955));
                                    this.H = 3000L;
                                    i4 = R.raw.ic_mute;
                                } else if (i == 43) {
                                    S2 = de2.W((TLRPC.Chat) obj) ? hm.S2(nd6.L0(2131743079)) : hm.S2(nd6.L0(2131742954));
                                    this.H = 3000L;
                                    i4 = R.raw.ic_unmute;
                                } else {
                                    int i10 = this.L;
                                    if (i10 == 39 || i10 == 100) {
                                        S2 = hm.S2(nd6.L0(i10 == 39 ? 2131743017 : 2131742928));
                                        this.H = 3000L;
                                        i4 = R.raw.voip_record_start;
                                    } else if (i10 == 40 || i10 == 101) {
                                        String L03 = nd6.L0(i10 == 40 ? 2131743018 : 2131742929);
                                        this.H = 4000L;
                                        tf1Var.setMovementMethod(new dm((byte) 0));
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                        int indexOf = L03.indexOf("**");
                                        int lastIndexOf = L03.lastIndexOf("**");
                                        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                            try {
                                                spannableStringBuilder.setSpan(new ibc("tg://openmessage?user_id=" + aec.h(i8).e()), indexOf, lastIndexOf - 2, 33);
                                            } catch (Exception e) {
                                                fd4.f(e);
                                            }
                                        }
                                        i4 = R.raw.voip_record_saved;
                                        S2 = spannableStringBuilder;
                                    } else if (i == 36) {
                                        S2 = hm.S2(nd6.Y(2131742935, "VoipGroupUserCanNowSpeakForYou", obj instanceof TLRPC.User ? nec.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                        this.H = 3000L;
                                    } else if (i == 32 || i == 102) {
                                        String j2 = obj instanceof TLRPC.User ? nec.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title;
                                        S2 = i == 102 ? hm.S2(nd6.Z(2131743044, j2)) : hm.S2(nd6.Z(2131742964, j2));
                                        this.H = 3000L;
                                        i4 = R.raw.ic_ban;
                                    } else {
                                        if (i == 9 || i == 10) {
                                            TLRPC.User user4 = (TLRPC.User) obj;
                                            S2 = i == 9 ? hm.S2(nd6.Y(2131751228, "EditAdminTransferChannelToast", nec.j(user4))) : hm.S2(nd6.Y(2131751227, "EditAdminTransferGroupToast", nec.j(user4)));
                                        } else if (i == 8) {
                                            S2 = nd6.Y(2131747529, "NowInContacts", nec.j((TLRPC.User) obj));
                                        } else if (i == 87) {
                                            S2 = nd6.Z(2131746305, new Object[0]);
                                        } else if (i == 22) {
                                            if (fh3.D(longValue)) {
                                                S2 = obj == null ? nd6.L0(2131748432) : nd6.L0(2131748431);
                                            } else {
                                                TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-longValue));
                                                S2 = (!de2.T(N0) || N0.megagroup) ? obj == null ? nd6.L0(2131748434) : nd6.L0(2131748433) : obj == null ? nd6.L0(2131748436) : nd6.L0(2131748435);
                                            }
                                        } else if (i == 23) {
                                            S2 = nd6.L0(2131752128);
                                        } else {
                                            if (i == 6) {
                                                S2 = nd6.L0(2131754130);
                                                L0 = nd6.L0(2131754129);
                                                i4 = R.raw.chats_swipearchive;
                                                i9 = 48;
                                            } else {
                                                if (i10 == 13) {
                                                    S2 = nd6.L0(2131746139);
                                                    L0 = nd6.L0(2131746138);
                                                    i4 = R.raw.wallet_congrats;
                                                } else {
                                                    if (i10 != 14) {
                                                        if (i == 7) {
                                                            S2 = nd6.L0(2131754113);
                                                            if (ye7.t1(i8).G0.isEmpty()) {
                                                                L0 = nd6.L0(2131754112);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        } else if (i == 20 || i == 21) {
                                                            ee7 ee7Var = (ee7) obj2;
                                                            Spannable y5 = s67.y5(tf1Var.getPaint().getFontMetricsInt(), uw3.l(ee7Var.b, tf1Var.getPaint().getFontMetricsInt(), false), ee7Var.c);
                                                            this.a = ee7Var.n ? (byte) 26 : (byte) 0;
                                                            if (longValue != 0) {
                                                                if (fh3.B(longValue)) {
                                                                    longValue = ye7.t1(i8).b1(Integer.valueOf(fh3.h(longValue))).user_id;
                                                                }
                                                                if (fh3.D(longValue)) {
                                                                    TLRPC.User Y1 = ye7.t1(i8).Y1(Long.valueOf(longValue));
                                                                    String j3 = nec.j(Y1);
                                                                    if (nec.D(Y1)) {
                                                                        j3 = nd6.L0(2131745597);
                                                                    } else if (nec.B(Y1)) {
                                                                        j3 = nd6.L0(2131745961);
                                                                    }
                                                                    R22 = i == 20 ? hm.R2(nd6.U(2131750626, j3, y5)) : hm.R2(nd6.U(2131750625, j3, y5));
                                                                } else {
                                                                    TLRPC.Chat N02 = ye7.t1(i8).N0(Long.valueOf(-longValue));
                                                                    R22 = i == 20 ? hm.R2(nd6.U(2131750732, N02.title, y5)) : hm.R2(nd6.U(2131750731, N02.title, y5));
                                                                }
                                                                R2 = R22;
                                                            } else {
                                                                R2 = i == 20 ? hm.R2(nd6.U(2131750728, nd6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), y5)) : hm.R2(nd6.U(2131750727, nd6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), y5));
                                                            }
                                                            i4 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                            S2 = R2;
                                                        } else if (i == 19) {
                                                            S2 = this.T;
                                                            i4 = R.raw.ic_delete;
                                                        } else if (i == 82) {
                                                            S2 = nd6.L0(((lq6) obj).b ? 2131753915 : 2131753920);
                                                            i4 = 0;
                                                        } else if (i == 78 || i == 79) {
                                                            int intValue = ((Integer) obj).intValue();
                                                            S2 = i == 78 ? nd6.G(intValue, "PinnedDialogsCount", new Object[0]) : nd6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                            i4 = this.L == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                            if (obj2 instanceof Integer) {
                                                                this.H = ((Integer) obj2).intValue();
                                                            }
                                                        } else {
                                                            S2 = i == 3 ? nd6.L0(2131752179) : nd6.L0(2131752114);
                                                            if (ye7.t1(i8).G0.isEmpty()) {
                                                                L0 = nd6.L0(2131752178);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append((Object) tf1Var.getText());
                                                        sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                        hm.g2(sb.toString());
                                                        if (!e()) {
                                                            int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                            if (measuredWidth == 0) {
                                                                measuredWidth = hm.q.x;
                                                            }
                                                            measureChildWithMargins(textView3, um8.f(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                            this.r = hm.L(37.0f) + textView3.getMeasuredHeight();
                                                        } else if (c()) {
                                                            this.r = hm.L(52.0f);
                                                        } else if (getParent() instanceof ViewGroup) {
                                                            ViewGroup viewGroup = (ViewGroup) getParent();
                                                            int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                            if (measuredWidth2 <= 0) {
                                                                measuredWidth2 = hm.q.x;
                                                            }
                                                            View view = tf1Var;
                                                            measureChildWithMargins(view, um8.f(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                            int measuredHeight = view.getMeasuredHeight();
                                                            int i11 = this.L;
                                                            int L2 = hm.L((i11 == 16 || i11 == 17 || i11 == 18 || i11 == 84 || i11 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                            this.r = L2;
                                                            int i12 = this.L;
                                                            if (i12 == 18) {
                                                                this.r = Math.max(L2, hm.L(52.0f));
                                                            } else if (i12 == 25) {
                                                                this.r = Math.max(L2, hm.L(50.0f));
                                                            } else if (z) {
                                                                this.r = L2 - hm.L(8.0f);
                                                            }
                                                        }
                                                        if (getVisibility() == 0) {
                                                            setVisibility(0);
                                                            setEnterOffset((this.S ? -1.0f : 1.0f) * (this.e0 + this.r));
                                                            AnimatorSet animatorSet = new AnimatorSet();
                                                            boolean z2 = this.S;
                                                            animatorSet.playTogether(ObjectAnimator.ofFloat(this, "enterOffset", (z2 ? -1.0f : 1.0f) * (this.e0 + this.r), z2 ? 1.0f : -1.0f));
                                                            animatorSet.setInterpolator(new DecelerateInterpolator());
                                                            animatorSet.setDuration(180L);
                                                            animatorSet.start();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    S2 = nd6.L0(2131746137);
                                                    L0 = nd6.L0(2131746136);
                                                    i4 = R.raw.wallet_science;
                                                }
                                                i9 = 44;
                                            }
                                            tf1Var.setText(S2);
                                            if (i4 == 0) {
                                                t49Var.e(i4, i9, i9);
                                                q49 animatedDrawable = t49Var.getAnimatedDrawable();
                                                animatedDrawable.h = false;
                                                animatedDrawable.K(animatedDrawable.n());
                                                t49Var.setVisibility(0);
                                                t49Var.setProgress(0.0f);
                                                t49Var.d();
                                            } else {
                                                t49Var.setVisibility(8);
                                            }
                                            if (L0 == null) {
                                                layoutParams.leftMargin = hm.L(58.0f);
                                                layoutParams.topMargin = hm.L(6.0f);
                                                layoutParams.rightMargin = hm.L(8.0f);
                                                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = hm.L(8.0f);
                                                textView3.setText(L0);
                                                textView3.setVisibility(0);
                                                tf1Var.setTextSize(1, 14.0f);
                                                tf1Var.setTypeface(hm.o());
                                                i6 = 8;
                                            } else {
                                                layoutParams.leftMargin = hm.L(58.0f);
                                                layoutParams.topMargin = hm.L(13.0f);
                                                layoutParams.rightMargin = hm.L(8.0f);
                                                i6 = 8;
                                                textView3.setVisibility(8);
                                                tf1Var.setTextSize(1, 15.0f);
                                                tf1Var.setTypeface(Typeface.DEFAULT);
                                            }
                                            linearLayout.setVisibility(i6);
                                        }
                                        i4 = R.raw.contact_check;
                                    }
                                }
                                i4 = R.raw.voip_unmuted;
                            }
                            i4 = R.raw.voip_muted;
                        }
                    }
                    L0 = null;
                    tf1Var.setText(S2);
                    if (i4 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i6);
                }
                tf1Var = tf1Var2;
                i4 = 0;
                L0 = null;
                tf1Var.setText(S2);
                if (i4 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i6);
            }
            tf1Var = tf1Var2;
            tf1Var.setText(S2);
            if (i4 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i6);
        } else {
            tf1Var = tf1Var2;
            int i13 = this.L;
            wqb wqbVar = this.W;
            if (i13 == 45 || i13 == 46 || i13 == 47 || i13 == 52 || i13 == 53 || i13 == 54 || i13 == 55 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 71 || i13 == 70 || i13 == 75 || i13 == 76 || i13 == 41 || i13 == 78 || i13 == 79 || i13 == 61 || i13 == 80) {
                imageView.setVisibility(8);
                t49Var.setVisibility(0);
                tf1Var.setTypeface(Typeface.DEFAULT);
                int i14 = this.L;
                long j4 = -1;
                if (i14 == 76) {
                    tf1Var.setText(nd6.L0(2131752830));
                    t49Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = hm.L(9.0f);
                    z = true;
                    tf1Var.setTextSize(1, 14.0f);
                } else if (i14 == 75) {
                    tf1Var.setText(nd6.L0(2131749298));
                    t49Var.e(R.raw.chats_infotip, 36, 36);
                    layoutParams.topMargin = hm.L(9.0f);
                    tf1Var.setTextSize(1, 14.0f);
                    z = true;
                } else {
                    if (i == 70) {
                        int intValue2 = ((Integer) obj2).intValue();
                        textView3.setSingleLine(false);
                        tf1Var.setText(nd6.Y(2131753815, "AutoDeleteHintOnText", nd6.c0(intValue2)));
                        t49Var.e(R.raw.fire_on, 36, 36);
                        layoutParams.topMargin = hm.L(9.0f);
                        this.H = 4000L;
                        t49Var.setPadding(0, 0, 0, hm.L(3.0f));
                    } else {
                        if (i14 == 71) {
                            tf1Var.setText(nd6.L0(2131753816));
                            t49Var.e(R.raw.fire_off, 36, 36);
                            tf1Var.setTextSize(1, 14.0f);
                            this.H = 3000L;
                            t49Var.setPadding(0, 0, 0, hm.L(4.0f));
                        } else if (i14 == 45) {
                            tf1Var.setText(nd6.L0(2131748966));
                            t49Var.e(R.raw.error, 36, 36);
                            layoutParams.topMargin = hm.L(9.0f);
                            tf1Var.setTextSize(1, 14.0f);
                            z = true;
                        } else if (i14 == 46) {
                            tf1Var.setText(nd6.L0(2131748965));
                            t49Var.e(R.raw.error, 36, 36);
                            layoutParams.topMargin = hm.L(9.0f);
                            tf1Var.setTextSize(1, 14.0f);
                        } else if (i14 == 47) {
                            tf1Var.setText(nd6.L0(2131748943));
                            t49Var.e(R.raw.imported, 36, 36);
                            t49Var.setPadding(0, 0, 0, hm.L(5.0f));
                            layoutParams.topMargin = hm.L(9.0f);
                            tf1Var.setTextSize(1, 14.0f);
                        } else {
                            if (i14 == 52 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 80) {
                                textView = textView2;
                                if (!hm.C3()) {
                                    return;
                                }
                                int i15 = this.L;
                                if (i15 == 80) {
                                    tf1Var.setText(nd6.L0(2131751136));
                                } else if (i15 == 60) {
                                    tf1Var.setText(nd6.L0(2131746990));
                                } else if (i15 == 56) {
                                    tf1Var.setText(nd6.L0(2131743288));
                                } else if (i15 == 57) {
                                    tf1Var.setText(nd6.L0(2131749084));
                                } else if (i15 == 52) {
                                    tf1Var.setText(nd6.L0(2131748311));
                                } else if (i15 == 59) {
                                    tf1Var.setText(nd6.L0(2131748643));
                                    i2 = R.raw.voip_invite;
                                    t49Var.e(i2, 30, 30);
                                    this.H = 3000L;
                                    tf1Var.setTextSize(1, 15.0f);
                                } else {
                                    tf1Var.setText(nd6.L0(2131743815));
                                }
                                i2 = R.raw.copy;
                                t49Var.e(i2, 30, 30);
                                this.H = 3000L;
                                tf1Var.setTextSize(1, 15.0f);
                            } else if (i14 == 54) {
                                tf1Var.setText(nd6.L0(2131752276));
                                t49Var.e(R.raw.silent_unmute, 30, 30);
                                this.H = 3000L;
                                tf1Var.setTextSize(1, 15.0f);
                            } else {
                                textView = textView2;
                                if (i14 == 55) {
                                    tf1Var.setText(nd6.L0(2131752277));
                                    t49Var.e(R.raw.silent_mute, 30, 30);
                                    this.H = 3000L;
                                    tf1Var.setTextSize(1, 15.0f);
                                } else if (i14 == 41) {
                                    if (obj2 != null) {
                                        tf1Var.setText(hm.S2(nd6.Y(2131748909, "InvLinkToChats", nd6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                    } else if (longValue == aec.h(i8).n) {
                                        tf1Var.setText(hm.S2(nd6.L0(2131748907)));
                                    } else if (fh3.y(longValue)) {
                                        tf1Var.setText(hm.S2(nd6.Y(2131748908, "InvLinkToGroup", ye7.t1(i8).N0(Long.valueOf(-longValue)).title)));
                                    } else {
                                        tf1Var.setText(hm.S2(nd6.Y(2131748906, "InvLinkToUser", nec.j(ye7.t1(i8).Y1(l)))));
                                    }
                                    t49Var.e(R.raw.contact_check, 36, 36);
                                    this.H = 3000L;
                                } else if (i14 == 53) {
                                    Integer num = (Integer) obj;
                                    if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                        int intValue3 = ((Integer) obj2).intValue();
                                        if (num.intValue() == 1) {
                                            tf1Var.setText(hm.S2(nd6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                        } else {
                                            tf1Var.setText(hm.S2(nd6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                        }
                                        t49Var.e(R.raw.forward, 30, 30);
                                    } else if (longValue == aec.h(i8).n) {
                                        if (num.intValue() == 1) {
                                            tf1Var.setText(hm.P2(nd6.L0(2131750427), new kd((byte) 15)));
                                        } else {
                                            tf1Var.setText(hm.P2(nd6.L0(2131750420), new kd((byte) 15)));
                                        }
                                        t49Var.e(R.raw.saved_messages, 30, 30);
                                        this.H = 3000L;
                                    } else {
                                        if (fh3.y(longValue)) {
                                            TLRPC.Chat N03 = ye7.t1(i8).N0(Long.valueOf(-longValue));
                                            TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                            String j5 = de2.p0(N03) ? up4.j(i8, N03, false) : null;
                                            if (num.intValue() == 1) {
                                                if (j5 == null) {
                                                    j5 = tL_forumTopic != null ? tL_forumTopic.title : N03.title;
                                                }
                                                tf1Var.setText(hm.S2(nd6.Y(2131750431, "FwdMessageToGroup", j5)));
                                            } else {
                                                if (j5 == null) {
                                                    j5 = tL_forumTopic != null ? tL_forumTopic.title : N03.title;
                                                }
                                                tf1Var.setText(hm.S2(nd6.Y(2131750424, "FwdMessagesToGroup", j5)));
                                            }
                                        } else {
                                            TLRPC.User Y12 = ye7.t1(i8).Y1(l);
                                            if (num.intValue() == 1) {
                                                tf1Var.setText(hm.S2(nd6.Y(2131750426, "FwdMessageToUser", nec.j(Y12))));
                                            } else {
                                                tf1Var.setText(hm.S2(nd6.Y(2131750419, "FwdMessagesToUser", nec.j(Y12))));
                                            }
                                        }
                                        t49Var.e(R.raw.forward, 30, 30);
                                    }
                                    j4 = 300;
                                    this.H = 3000L;
                                } else if (i14 == 61) {
                                    if (obj2 != null) {
                                        tf1Var.setText(hm.S2(nd6.Y(2131753698, "BackgroundToChats", nd6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        t49Var.e(R.raw.forward, 30, 30);
                                    } else if (longValue == aec.h(i8).n) {
                                        tf1Var = tf1Var;
                                        tf1Var.setText(hm.S2(nd6.L0(2131753696)));
                                        t49Var.e(R.raw.saved_messages, 30, 30);
                                    } else {
                                        tf1Var = tf1Var;
                                        if (fh3.y(longValue)) {
                                            tf1Var.setText(hm.S2(nd6.Y(2131753697, "BackgroundToGroup", ye7.t1(i8).N0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            tf1Var.setText(hm.S2(nd6.Y(2131753695, "BackgroundToUser", nec.j(ye7.t1(i8).Y1(l)))));
                                        }
                                        t49Var.e(R.raw.forward, 30, 30);
                                    }
                                    this.H = 3000L;
                                }
                            }
                            j = j4;
                            i3 = 8;
                            z = false;
                            textView3.setVisibility(i3);
                            asb.X(textView, brb.xj, wqbVar);
                            linearLayout.setVisibility(i3);
                            layoutParams.leftMargin = hm.L(58.0f);
                            layoutParams.rightMargin = hm.L(8.0f);
                            t49Var.setProgress(0.0f);
                            t49Var.d();
                            if (j > 0) {
                                t49Var.postDelayed(new l0c(this, (byte) 11), j);
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((Object) tf1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            hm.g2(sb2.toString());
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
                        asb.X(textView, brb.xj, wqbVar);
                        linearLayout.setVisibility(i3);
                        layoutParams.leftMargin = hm.L(58.0f);
                        layoutParams.rightMargin = hm.L(8.0f);
                        t49Var.setProgress(0.0f);
                        t49Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append((Object) tf1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        hm.g2(sb22.toString());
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
                    asb.X(textView, brb.xj, wqbVar);
                    linearLayout.setVisibility(i3);
                    layoutParams.leftMargin = hm.L(58.0f);
                    layoutParams.rightMargin = hm.L(8.0f);
                    t49Var.setProgress(0.0f);
                    t49Var.d();
                    if (j > 0) {
                    }
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append((Object) tf1Var.getText());
                    if (textView3.getVisibility() == 0) {
                    }
                    sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                    hm.g2(sb222.toString());
                    if (!e()) {
                    }
                    if (getVisibility() == 0) {
                    }
                }
                textView = textView2;
                j = -1;
                i3 = 8;
                textView3.setVisibility(i3);
                asb.X(textView, brb.xj, wqbVar);
                linearLayout.setVisibility(i3);
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.rightMargin = hm.L(8.0f);
                t49Var.setProgress(0.0f);
                t49Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) tf1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                hm.g2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i13 == 24 || i13 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                TLRPC.User user5 = (TLRPC.User) obj2;
                imageView.setVisibility(8);
                t49Var.setVisibility(0);
                if (intValue4 != 0) {
                    tf1Var.setTypeface(hm.o());
                    tf1Var.setTextSize(1, 14.0f);
                    t49Var.a.clear();
                    int i16 = brb.yj;
                    i(i16, "BODY", false);
                    i(i16, "Wibe Big", false);
                    i(i16, "Wibe Big 3", false);
                    i(i16, "Wibe Small", false);
                    tf1Var.setText(nd6.L0(2131746311));
                    t49Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (user5 != null) {
                        textView3.setText(nd6.Y(2131746309, "ProximityAlertSetInfoUser", nec.j(user5), nd6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(nd6.Y(2131746310, "ProximityAlertSetInfoGroup2", nd6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = hm.L(6.0f);
                } else {
                    tf1Var.setTypeface(Typeface.DEFAULT);
                    tf1Var.setTextSize(1, 15.0f);
                    t49Var.a.clear();
                    int i17 = brb.yj;
                    i(i17, "Body Main", false);
                    i(i17, "Body Top", false);
                    i(i17, "Line", false);
                    i(i17, "Curve Big", false);
                    i(i17, "Curve Small", false);
                    layoutParams.topMargin = hm.L(14.0f);
                    tf1Var.setText(nd6.L0(2131746312));
                    t49Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    asb.X(textView2, brb.xj, wqbVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = hm.L(58.0f);
                t49Var.setProgress(0.0f);
                t49Var.d();
            } else if (i13 == 11) {
                tf1Var.setText(nd6.L0(2131753847));
                t49Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.topMargin = hm.L(6.0f);
                textView3.setText(((TLRPC.TL_authorization) obj).app_name);
                textView3.setVisibility(0);
                tf1Var.setTextSize(1, 14.0f);
                tf1Var.setTypeface(hm.o());
                asb.X(textView2, brb.p7, wqbVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                t49Var.setVisibility(0);
                t49Var.setProgress(0.0f);
                t49Var.d();
            } else if (i13 == 15) {
                this.H = 10000L;
                textView2.setText(nd6.L0(2131747512));
                tf1Var.setText(nd6.L0(2131750735));
                t49Var.e(R.raw.filter_new, 36, 36);
                int L3 = hm.L(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.rightMargin = L3;
                layoutParams.topMargin = hm.L(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = L3;
                String L04 = nd6.L0(2131750736);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new ibc("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                t49Var.setVisibility(0);
                t49Var.setProgress(0.0f);
                t49Var.d();
            } else if (i13 == 16 || i13 == 17) {
                this.H = 4000L;
                tf1Var.setTextSize(1, 14.0f);
                tf1Var.setGravity(16);
                tf1Var.setMinHeight(hm.L(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    tf1Var.setText(hm.S2(nd6.L0(2131751383)));
                    t49Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        tf1Var.setText(hm.S2(nd6.L0(2131751611)));
                    } else {
                        String K0 = nd6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            tf1Var.setText(uw3.l(nd6.Y(2131751384, "DiceEmojiInfo", str3), tf1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            tf1Var.setText(uw3.l(K0, tf1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    t49Var.setImageDrawable(uw3.g(str3));
                    t49Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = hm.L(14.0f);
                    layoutParams.bottomMargin = hm.L(14.0f);
                    layoutParams2.leftMargin = hm.L(14.0f);
                    layoutParams2.width = hm.L(26.0f);
                    layoutParams2.height = hm.L(26.0f);
                }
                textView2.setText(nd6.L0(2131745323));
                if (this.L == 16) {
                    L = hm.L(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                    textView2.setVisibility(0);
                    asb.X(textView2, brb.xj, wqbVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    L = hm.L(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.rightMargin = L;
                layoutParams.topMargin = hm.L(6.0f);
                layoutParams.bottomMargin = hm.L(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                t49Var.setVisibility(0);
            } else if (i13 == 18) {
                this.H = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                tf1Var.setTextSize(1, 14.0f);
                tf1Var.setGravity(16);
                tf1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.rightMargin = hm.L(8.0f);
                layoutParams.topMargin = hm.L(6.0f);
                layoutParams.bottomMargin = hm.L(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int L4 = hm.L(8.0f);
                layoutParams2.bottomMargin = L4;
                layoutParams2.topMargin = L4;
                t49Var.setVisibility(0);
                t49Var.e(R.raw.chats_infotip, 36, 36);
                t49Var.setProgress(0.0f);
                t49Var.d();
                tf1Var.setMovementMethod(new dm((byte) 0));
            } else if (i13 == 12) {
                tf1Var.setText(nd6.L0(2131751943));
                t49Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.rightMargin = hm.L(48.0f);
                layoutParams.topMargin = hm.L(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = hm.L(48.0f);
                String L05 = nd6.L0(2131751942);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new ibc("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                t49Var.setVisibility(0);
            } else if (i13 == 84) {
                tf1Var.setVisibility(0);
                tf1Var.setTextSize(1, 15.0f);
                tf1Var.setTypeface(Typeface.DEFAULT);
                tf1Var.setText(hm.S2(nd6.L0(2131743478)));
                t49Var.setVisibility(0);
                t49Var.e(R.raw.voice_to_text, 36, 36);
                t49Var.setProgress(0.0f);
                t49Var.d();
                textView2.setText(nd6.L0(2131746730));
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.rightMargin = hm.L(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                int L5 = hm.L(6.0f);
                layoutParams.bottomMargin = L5;
                layoutParams.topMargin = L5;
                layoutParams.height = -2;
                df0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i13 == 85) {
                tf1Var.setVisibility(0);
                tf1Var.setTextSize(1, 15.0f);
                tf1Var.setTypeface(hm.o());
                tf1Var.setText(nd6.L0(2131743927));
                t49Var.setVisibility(0);
                t49Var.e(R.raw.hint_swipe_reply, 64, 64);
                t49Var.setProgress(0.0f);
                t49Var.d();
                textView3.setVisibility(0);
                textView3.setText(nd6.L0(2131743926));
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.rightMargin = hm.L(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.topMargin = hm.L(6.0f);
                layoutParams.height = -2;
                df0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i13 == 90 || i13 == 91 || i13 == 92 || i13 == 93 || i13 == 94) {
                switch (i13) {
                    case op7.a1 /* 90 */:
                        tf1Var.setText(nd6.G((int) oo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case op7.b1 /* 91 */:
                        tf1Var.setText(nd6.L0(2131753233));
                        break;
                    case op7.c1 /* 92 */:
                        tf1Var.setText(nd6.G((int) oo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case op7.d1 /* 93 */:
                        tf1Var.setText(hm.S2(nd6.G(oo0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case op7.e1 /* 94 */:
                        tf1Var.setText(nd6.L0(2131753294));
                        break;
                }
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.rightMargin = hm.L(8.0f);
                tf1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                tf1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                t49Var.setVisibility(0);
                t49Var.e(R.raw.chats_infotip, 36, 36);
                t49Var.setProgress(0.0f);
                t49Var.d();
            } else {
                int i18 = 2;
                if (i13 != 2) {
                    if (i13 == 4) {
                        i18 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = hm.L(58.0f);
                        lq6 lq6Var = (lq6) obj;
                        tf1Var.setText(nd6.L0(lq6Var.b ? 2131753915 : 2131753920));
                        linearLayout.setVisibility(0);
                        tf1Var.setTextSize(1, 15.0f);
                        tf1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        df0Var.setVisibility(0);
                        df0Var.setRoundRadius(hm.L(2.0f));
                        String str4 = lq6Var.c;
                        if (str4 != null) {
                            df0Var.p(str4, null, brb.R4);
                        } else if (lq6Var.I != null) {
                            df0Var.s(lq6Var.J, lq6Var.K, true);
                            boolean z3 = lq6Var.b;
                            int i19 = lq6Var.C;
                            if (z3) {
                                StringBuilder m = mk9.m(i19, "vthumb://", ":");
                                m.append(lq6Var.I);
                                df0Var.p(m.toString(), null, brb.R4);
                            } else {
                                StringBuilder m2 = mk9.m(i19, "thumb://", ":");
                                m2.append(lq6Var.I);
                                df0Var.p(m2.toString(), null, brb.R4);
                            }
                        } else {
                            df0Var.setImageDrawable(brb.R4);
                        }
                    } else {
                        layoutParams.leftMargin = hm.L(45.0f);
                        layoutParams.topMargin = hm.L(13.0f);
                        layoutParams.rightMargin = 0;
                        tf1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        tf1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        t49Var.setVisibility(8);
                        int i20 = this.L;
                        if (i20 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int L6 = hm.L(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                                layoutParams.leftMargin = hm.L(48.0f);
                                layoutParams.rightMargin = L6;
                                layoutParams.topMargin = hm.L(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = hm.L(48.0f);
                                layoutParams3.rightMargin = L6;
                                tf1Var.setText(nd6.Y(2131750591, "FolderLinkDeletedTitle", str5));
                                tf1Var.setTypeface(hm.o());
                                textView3.setVisibility(0);
                                textView3.setText(nd6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                tf1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                tf1Var.setText(hm.S2(nd6.Y(2131750595, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i20 == 81 || i20 == 0 || i20 == 26) {
                            tf1Var.setText(nd6.L0(2131749015));
                        } else if (i20 == 27) {
                            tf1Var.setText(nd6.L0(2131752113));
                        } else if (i20 == 95) {
                            if (fh3.y(longValue)) {
                                TLRPC.Chat N04 = ye7.t1(i8).N0(Long.valueOf(-longValue));
                                if (de2.p0(N04)) {
                                    tf1Var.setText(nd6.L0(2131748071));
                                } else if (!de2.T(N04) || N04.megagroup) {
                                    tf1Var.setText(nd6.L0(2131749152));
                                } else {
                                    tf1Var.setText(nd6.L0(2131752328));
                                }
                            } else {
                                tf1Var.setText(nd6.L0(2131752175));
                            }
                        } else if (fh3.y(longValue)) {
                            TLRPC.Chat N05 = ye7.t1(i8).N0(Long.valueOf(-longValue));
                            if (de2.p0(N05)) {
                                tf1Var.setText(nd6.L0(2131748071));
                            } else if (!de2.T(N05) || N05.megagroup) {
                                tf1Var.setText(nd6.L0(2131749171));
                            } else {
                                tf1Var.setText(nd6.L0(2131752359));
                            }
                        } else {
                            tf1Var.setText(nd6.L0(2131752175));
                        }
                        if (this.L != 81) {
                            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                                ye7 t1 = ye7.t1(i8);
                                long longValue2 = ((Long) arrayList.get(i21)).longValue();
                                int i22 = this.L;
                                t1.a(longValue2, i22 == 0 || i22 == 26);
                            }
                        }
                    }
                }
                if (i == i18) {
                    tf1Var.setText(nd6.L0(2131752179));
                } else {
                    tf1Var.setText(nd6.L0(2131752114));
                }
                layoutParams.leftMargin = hm.L(58.0f);
                layoutParams.topMargin = hm.L(13.0f);
                layoutParams.rightMargin = 0;
                tf1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                tf1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                t49Var.setVisibility(0);
                t49Var.e(R.raw.chats_archived, 36, 36);
                t49Var.setProgress(0.0f);
                t49Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) tf1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        hm.g2(sb22222.toString());
        if (!e()) {
        }
        if (getVisibility() == 0) {
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f = this.Q;
        ShapeDrawable shapeDrawable = this.V;
        if (f != 0.0f) {
            canvas.save();
            float measuredHeight = (getMeasuredHeight() - this.i0) + this.e0 + hm.L(1.0f);
            if (measuredHeight > 0.0f) {
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), measuredHeight);
                super.dispatchDraw(canvas);
            }
            shapeDrawable.draw(canvas);
            canvas.restore();
        } else {
            shapeDrawable.draw(canvas);
        }
        int i = this.L;
        if (i == 1 || i == 95 || i == 0 || i == 27 || i == 26 || i == 81 || i == 88) {
            int ceil = this.H > 0 ? (int) Math.ceil(r10 / 1000.0f) : 0;
            int i2 = this.I;
            TextPaint textPaint = this.E;
            if (i2 != ceil) {
                this.I = ceil;
                this.J = String.format("%d", Integer.valueOf(Math.max(1, ceil)));
                StaticLayout staticLayout = this.f0;
                if (staticLayout != null) {
                    this.g0 = staticLayout;
                    this.h0 = 0.0f;
                }
                this.K = (int) Math.ceil(textPaint.measureText(r2));
                this.f0 = new StaticLayout(this.J, textPaint, ConnectionsManager.DEFAULT_DATACENTER_ID, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            float f2 = this.h0;
            if (f2 < 1.0f) {
                float f3 = f2 + 0.10666667f;
                this.h0 = f3;
                if (f3 > 1.0f) {
                    this.h0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            int alpha = textPaint.getAlpha();
            StaticLayout staticLayout2 = this.g0;
            RectF rectF = this.G;
            if (staticLayout2 != null) {
                float f4 = this.h0;
                if (f4 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0f - f4) * alpha));
                    canvas.save();
                    canvas.translate(rectF.centerX() - (this.K / 2), (hm.L(10.0f) * this.h0) + hm.L(17.2f));
                    this.g0.draw(canvas);
                    textPaint.setAlpha(alpha);
                    canvas.restore();
                }
            }
            if (this.f0 != null) {
                float f5 = this.h0;
                if (f5 != 1.0f) {
                    textPaint.setAlpha((int) (alpha * f5));
                }
                canvas.save();
                canvas.translate(rectF.centerX() - (this.K / 2), ow6.B(1.0f, this.h0, hm.L(10.0f), hm.L(17.2f)));
                this.f0.draw(canvas);
                if (this.h0 != 1.0f) {
                    textPaint.setAlpha(alpha);
                }
                canvas.restore();
            }
            canvas.drawArc(rectF, -90.0f, (this.H / 5000.0f) * (-360.0f), false, this.F);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.H - (elapsedRealtime - this.P);
        this.H = j;
        this.P = elapsedRealtime;
        if (j <= 0) {
            d(this.U, true);
        }
        if (this.L != 82) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.r, TLObject.FLAG_30));
        this.V.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAdditionalTranslationY(float f) {
        if (this.Q != f) {
            this.Q = f;
            setTranslationY(((this.i0 - this.e0) + hm.L(8.0f)) - this.Q);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            setTranslationY(((f - this.e0) + hm.L(8.0f)) - this.Q);
            invalidate();
        }
    }

    public void setEnterOffsetMargin(int i) {
        this.e0 = i;
    }

    public void setHideAnimationType(int i) {
        this.U = i;
    }

    public void setInfoText(CharSequence charSequence) {
        this.T = charSequence;
    }

    @Override // tqb
    public final void updateColors() {
        wqb wqbVar;
        ArrayList arrayList = this.b0;
        try {
            if (this.a0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                wqbVar = this.W;
                if (i >= size) {
                    break;
                }
                int v0 = brb.v0(((Integer) this.c0.get(i)).intValue(), wqbVar);
                t49 t49Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.d0.get(i)).booleanValue()) {
                    v0 |= -16777216;
                }
                t49Var.h(v0, str);
                i++;
            }
            Paint paint = this.F;
            int i2 = brb.yj;
            paint.setColor(brb.v0(i2, wqbVar));
            this.E.setColor(brb.v0(i2, wqbVar));
            brb.A1(brb.v0(brb.wj, wqbVar), this.V);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                brb.F1(linearLayout.getBackground(), brb.v0(brb.xj, wqbVar) & 587202559, true);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(stb stbVar, Context context) {
        this(context, stbVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
