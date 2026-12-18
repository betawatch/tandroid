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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements c6c {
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
    public final ah1 b;
    public final ShapeDrawable b0;
    public final TextView c;
    public final f6c c0;
    public final TextView d;
    public boolean d0;
    public final ImageView e;
    public final ArrayList e0;
    public final ei9 f;
    public final ArrayList f0;
    public final ArrayList g0;
    public final xf0 h;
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

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, f6c f6cVar) {
        super(context);
        this.a = (byte) 0;
        this.y = ztc.w0;
        this.O = -1;
        this.a0 = 1;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = cm.M(8.0f);
        this.k0 = 1.0f;
        this.c0 = f6cVar;
        this.s = eVar;
        this.V = z;
        ah1 ah1Var = new ah1(this, context, f6cVar);
        this.b = ah1Var;
        ah1Var.setTextSize(1, 15.0f);
        int i = j6c.qj;
        m7c.X(ah1Var, i, f6cVar);
        int i2 = j6c.pj;
        m7c.G(ah1Var, i2, f6cVar);
        ah1Var.setMovementMethod(new csc(this));
        addView(ah1Var, zdf.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        m7c.X(textView, i, f6cVar);
        m7c.G(textView, i2, f6cVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new yl((byte) 0));
        addView(textView, zdf.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        ei9 ei9Var = new ei9(context);
        this.f = ei9Var;
        ei9Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = j6c.oj;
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
        addView(ei9Var, zdf.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.h = xf0Var;
        xf0Var.setRoundRadius(cm.M(15.0f));
        addView(xf0Var, zdf.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(j6c.V(j6c.u0(i2, f6cVar) & 587202559, cm.M(2.0f), cm.M(2.0f)));
        addView(linearLayout, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new asc(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, zdf.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        xv2.t(textView2, 1, 14.0f);
        wz8.y(textView2, i2, f6cVar, null, 2131743407);
        linearLayout.addView(textView2, zdf.t(-2, -2, 19, 6, 4, 8, 4));
        this.J = new RectF(cm.M(15.0f), cm.M(15.0f), cm.M(33.0f), cm.M(33.0f));
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(j6c.u0(i, f6cVar));
        TextPaint textPaint = new TextPaint(1);
        this.H = textPaint;
        textPaint.setTextSize(cm.M(12.0f));
        textPaint.setTypeface(cm.o());
        textPaint.setColor(j6c.u0(i, f6cVar));
        setWillNotDraw(false);
        this.b0 = j6c.Y(cm.M(10.0f), j6c.u0(i3, f6cVar));
        setOnTouchListener(new a72((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.oj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.O;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && ep7.s1(this.y).L0.isEmpty()) || (i = this.O) == 83 || i == 85) {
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
                    ep7 s1 = ep7.s1(this.y);
                    int i4 = this.O;
                    boolean z2 = i4 == 0 || i4 == 26;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) s1.W.f(longValue);
                    if (dialog != null) {
                        if (z2) {
                            s1.A0.l(longValue);
                        } else {
                            s1.z0.l(longValue);
                            if (!z) {
                                s1.y.add(dialog);
                                s1.i5(null);
                            }
                        }
                        if (!z) {
                            s1.getNotificationCenter().k(v18.r, Boolean.TRUE);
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
            animatorSet.addListener(new ckb(this, (byte) 20));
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
        float measuredHeight = (getMeasuredHeight() - this.l0) + cm.M(9.0f);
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
        j6c.A1(-115203550, this.b0);
        ah1 ah1Var = this.b;
        m7c.q(ah1Var);
        int i3 = j6c.pj;
        f6c f6cVar = this.c0;
        m7c.G(ah1Var, i3, f6cVar);
        TextView textView = this.c;
        m7c.q(textView);
        m7c.G(textView, i3, f6cVar);
        ah1Var.setTextColor(-1);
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
        ei9 ei9Var = this.f;
        ei9Var.h(-14540254, "info1");
        ei9Var.h(-14540254, "info2");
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
        int u0 = j6c.u0(i, this.c0);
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
    /* JADX WARN: Removed duplicated region for block: B:45:0x173e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1760  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x1844  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x1723  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x179b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        ah1 ah1Var;
        boolean z;
        TextView textView;
        int i2;
        long j;
        int i3;
        int M;
        CharSequence V2;
        int i4;
        SpannableStringBuilder U2;
        SpannableStringBuilder U22;
        CharSequence L0;
        String str;
        int i5;
        int i6;
        int i7;
        if (!cm.F3() && ((i7 = this.O) == 52 || i7 == 56 || i7 == 57 || i7 == 58 || i7 == 59 || i7 == 60 || i7 == 80 || i7 == 33)) {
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
        String L02 = on6.L0(2131743407);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        ei9 ei9Var = this.f;
        ei9Var.setPadding(0, 0, 0, 0);
        ei9Var.setScaleX(1.0f);
        ei9Var.setScaleY(1.0f);
        ah1 ah1Var2 = this.b;
        ah1Var2.setTextSize(1, 15.0f);
        xf0 xf0Var = this.h;
        xf0Var.setVisibility(8);
        ah1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = cm.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ah1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = cm.M(13.0f);
        layoutParams.bottomMargin = 0;
        ei9Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ei9Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = cm.M(3.0f);
        layoutParams2.width = cm.M(54.0f);
        layoutParams2.height = -2;
        ah1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new asc(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new bsc((byte) 0));
            movementMethod = null;
        }
        ah1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i8 = this.y;
        int i9 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                V2 = on6.L0(2131744880);
                CharSequence S2 = cm.S2(on6.L0(2131744879), runnable);
                this.Q = null;
                this.K = 4000L;
                L0 = S2;
                i4 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                V2 = on6.L0(2131745826);
                L0 = on6.Y(2131745811, "ReportSentInfo", new Object[0]);
                this.K = 4000L;
                i4 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    TLRPC.User user = (TLRPC.User) obj;
                    SpannableStringBuilder V22 = dg2.W((TLRPC.Chat) obj2) ? cm.V2(on6.Y(2131742997, "VoipChannelInvitedUser", muc.j(user))) : cm.V2(on6.Y(2131742889, "VoipGroupInvitedUser", muc.j(user)));
                    ld0 ld0Var = new ld0();
                    ld0Var.s(cm.M(12.0f));
                    ld0Var.q(user);
                    xf0Var.g(user, ld0Var);
                    xf0Var.setVisibility(0);
                    this.K = 3000L;
                    V2 = V22;
                } else if (i == 44) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) obj;
                        V2 = dg2.W(chat) ? cm.V2(on6.Z(2131742968, muc.j(user2))) : cm.V2(on6.Z(2131742945, muc.j(user2)));
                    } else if (obj instanceof TLRPC.Chat) {
                        boolean W = dg2.W(chat);
                        String str2 = ((TLRPC.Chat) obj).title;
                        V2 = W ? cm.V2(on6.Z(2131743005, str2)) : cm.V2(on6.Z(2131742962, str2));
                    } else {
                        V2 = "";
                    }
                    ld0 ld0Var2 = new ld0();
                    ld0Var2.s(cm.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    ld0Var2.o(tLObject);
                    xf0Var.g(tLObject, ld0Var2);
                    xf0Var.setVisibility(0);
                    this.K = 3000L;
                } else if (i == 37) {
                    ld0 ld0Var3 = new ld0();
                    ld0Var3.s(cm.M(12.0f));
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user3 = (TLRPC.User) obj;
                        ld0Var3.q(user3);
                        xf0Var.g(user3, ld0Var3);
                        str = gz2.n(user3.first_name, user3.last_name);
                    } else {
                        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                        ld0Var3.p(chat2);
                        xf0Var.g(chat2, ld0Var3);
                        str = chat2.title;
                    }
                    if (dg2.W((TLRPC.Chat) obj2)) {
                        i5 = 0;
                        V2 = cm.V2(on6.Y(2131742969, "VoipChannelUserChanged", str));
                    } else {
                        i5 = 0;
                        V2 = cm.V2(on6.Y(2131742830, "VoipGroupUserChanged", str));
                    }
                    xf0Var.setVisibility(i5);
                    this.K = 3000L;
                } else {
                    if (i == 33) {
                        V2 = on6.L0(2131742907);
                        this.K = 3000L;
                        ah1Var = ah1Var2;
                        i4 = R.raw.voip_invite;
                    } else {
                        byte b = 10;
                        if (i == 77) {
                            V2 = (CharSequence) obj;
                            this.K = 5000L;
                            if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                                ah1Var = ah1Var2;
                            } else {
                                setOnTouchListener(null);
                                ah1Var = ah1Var2;
                                ah1Var.setMovementMethod(null);
                                setOnClickListener(new n0c(this, (TLRPC.Message) obj2, b));
                            }
                            i4 = R.raw.payment_success;
                        } else {
                            ah1Var = ah1Var2;
                            if (i == 30) {
                                V2 = cm.V2(on6.Y(2131742832, "VoipGroupUserCantNowSpeak", obj instanceof TLRPC.User ? muc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                this.K = 3000L;
                            } else if (i == 35) {
                                V2 = cm.V2(on6.Y(2131742831, "VoipGroupUserCantNowSpeakForYou", obj instanceof TLRPC.User ? muc.j((TLRPC.User) obj) : obj instanceof TLRPC.Chat ? ((TLRPC.Chat) obj).title : ""));
                                this.K = 3000L;
                            } else {
                                if (i == 31) {
                                    V2 = cm.V2(on6.Y(2131742834, "VoipGroupUserCanNowSpeak", obj instanceof TLRPC.User ? muc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                    this.K = 3000L;
                                } else if (i == 38) {
                                    V2 = obj instanceof TLRPC.Chat ? cm.V2(on6.Y(2131742822, "VoipGroupYouCanNowSpeakIn", ((TLRPC.Chat) obj).title)) : cm.V2(on6.L0(2131742823));
                                    this.K = 3000L;
                                    i4 = R.raw.voip_allow_talk;
                                } else if (i == 42) {
                                    V2 = dg2.W((TLRPC.Chat) obj) ? cm.V2(on6.L0(2131742978)) : cm.V2(on6.L0(2131742853));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_mute;
                                } else if (i == 43) {
                                    V2 = dg2.W((TLRPC.Chat) obj) ? cm.V2(on6.L0(2131742977)) : cm.V2(on6.L0(2131742852));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_unmute;
                                } else {
                                    int i10 = this.O;
                                    if (i10 == 39 || i10 == 100) {
                                        V2 = cm.V2(on6.L0(i10 == 39 ? 2131742915 : 2131742826));
                                        this.K = 3000L;
                                        i4 = R.raw.voip_record_start;
                                    } else if (i10 == 40 || i10 == 101) {
                                        String L03 = on6.L0(i10 == 40 ? 2131742916 : 2131742827);
                                        this.K = 4000L;
                                        ah1Var.setMovementMethod(new yl((byte) 0));
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                        int indexOf = L03.indexOf("**");
                                        int lastIndexOf = L03.lastIndexOf("**");
                                        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                            try {
                                                spannableStringBuilder.setSpan(new drc("tg://openmessage?user_id=" + ztc.h(i8).e()), indexOf, lastIndexOf - 2, 33);
                                            } catch (Exception e) {
                                                pj4.f(e);
                                            }
                                        }
                                        i4 = R.raw.voip_record_saved;
                                        V2 = spannableStringBuilder;
                                    } else if (i == 36) {
                                        V2 = cm.V2(on6.Y(2131742833, "VoipGroupUserCanNowSpeakForYou", obj instanceof TLRPC.User ? muc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                        this.K = 3000L;
                                    } else if (i == 32 || i == 102) {
                                        String j2 = obj instanceof TLRPC.User ? muc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title;
                                        V2 = i == 102 ? cm.V2(on6.Z(2131742942, j2)) : cm.V2(on6.Z(2131742862, j2));
                                        this.K = 3000L;
                                        i4 = R.raw.ic_ban;
                                    } else if (i == 9 || i == 10) {
                                        TLRPC.User user4 = (TLRPC.User) obj;
                                        V2 = i == 9 ? cm.V2(on6.Y(2131751254, "EditAdminTransferChannelToast", muc.j(user4))) : cm.V2(on6.Y(2131751253, "EditAdminTransferGroupToast", muc.j(user4)));
                                        i4 = R.raw.contact_check;
                                    } else {
                                        if (i == 8) {
                                            V2 = on6.Y(2131747440, "NowInContacts", muc.j((TLRPC.User) obj));
                                        } else if (i == 87) {
                                            V2 = on6.Z(2131746216, new Object[0]);
                                        } else if (i == 22) {
                                            if (gl3.D(longValue)) {
                                                V2 = obj == null ? on6.L0(2131748392) : on6.L0(2131748391);
                                            } else {
                                                TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(-longValue));
                                                V2 = (!dg2.T(M0) || M0.megagroup) ? obj == null ? on6.L0(2131748394) : on6.L0(2131748393) : obj == null ? on6.L0(2131748396) : on6.L0(2131748395);
                                            }
                                        } else if (i == 23) {
                                            V2 = on6.L0(2131752154);
                                        } else {
                                            if (i == 6) {
                                                V2 = on6.L0(2131754154);
                                                L0 = on6.L0(2131754153);
                                                i4 = R.raw.chats_swipearchive;
                                                i9 = 48;
                                            } else {
                                                if (i10 == 13) {
                                                    V2 = on6.L0(2131746050);
                                                    L0 = on6.L0(2131746049);
                                                    i4 = R.raw.wallet_congrats;
                                                } else {
                                                    if (i10 != 14) {
                                                        if (i == 7) {
                                                            V2 = on6.L0(2131754137);
                                                            if (ep7.s1(i8).L0.isEmpty()) {
                                                                L0 = on6.L0(2131754136);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        } else if (i == 20 || i == 21) {
                                                            ko7 ko7Var = (ko7) obj2;
                                                            Spannable H5 = ug7.H5(m14.l(ko7Var.b, ah1Var.getPaint().getFontMetricsInt(), false), ko7Var.c, ah1Var.getPaint().getFontMetricsInt(), false);
                                                            this.a = ko7Var.n ? (byte) 26 : (byte) 0;
                                                            if (longValue != 0) {
                                                                if (gl3.B(longValue)) {
                                                                    longValue = ep7.s1(i8).a1(Integer.valueOf(gl3.h(longValue))).user_id;
                                                                }
                                                                if (gl3.D(longValue)) {
                                                                    TLRPC.User X1 = ep7.s1(i8).X1(Long.valueOf(longValue));
                                                                    String j3 = muc.j(X1);
                                                                    if (muc.D(X1)) {
                                                                        j3 = on6.L0(2131745505);
                                                                    } else if (muc.B(X1)) {
                                                                        j3 = on6.L0(2131745870);
                                                                    }
                                                                    U22 = i == 20 ? cm.U2(on6.U(2131750652, j3, H5)) : cm.U2(on6.U(2131750651, j3, H5));
                                                                } else {
                                                                    TLRPC.Chat M02 = ep7.s1(i8).M0(Long.valueOf(-longValue));
                                                                    U22 = i == 20 ? cm.U2(on6.U(2131750758, M02.title, H5)) : cm.U2(on6.U(2131750757, M02.title, H5));
                                                                }
                                                                U2 = U22;
                                                            } else {
                                                                U2 = i == 20 ? cm.U2(on6.U(2131750754, on6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), H5)) : cm.U2(on6.U(2131750753, on6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), H5));
                                                            }
                                                            i4 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                            V2 = U2;
                                                        } else if (i == 19) {
                                                            V2 = this.W;
                                                            i4 = R.raw.ic_delete;
                                                        } else if (i == 82) {
                                                            V2 = on6.L0(((p07) obj).b ? 2131753939 : 2131753944);
                                                            i4 = 0;
                                                        } else if (i == 78 || i == 79) {
                                                            int intValue = ((Integer) obj).intValue();
                                                            V2 = i == 78 ? on6.G(intValue, "PinnedDialogsCount", new Object[0]) : on6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                            i4 = this.O == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                            if (obj2 instanceof Integer) {
                                                                this.K = ((Integer) obj2).intValue();
                                                            }
                                                        } else {
                                                            V2 = i == 3 ? on6.L0(2131752205) : on6.L0(2131752140);
                                                            if (ep7.s1(i8).L0.isEmpty()) {
                                                                L0 = on6.L0(2131752204);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append((Object) ah1Var.getText());
                                                        sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                        cm.j2(sb.toString());
                                                        if (!e()) {
                                                            int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                            if (measuredWidth == 0) {
                                                                measuredWidth = cm.q.x;
                                                            }
                                                            measureChildWithMargins(textView3, wz8.f(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                            this.r = cm.M(37.0f) + textView3.getMeasuredHeight();
                                                        } else if (c()) {
                                                            this.r = cm.M(52.0f);
                                                        } else if (getParent() instanceof ViewGroup) {
                                                            ViewGroup viewGroup = (ViewGroup) getParent();
                                                            int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                            if (measuredWidth2 <= 0) {
                                                                measuredWidth2 = cm.q.x;
                                                            }
                                                            View view = ah1Var;
                                                            measureChildWithMargins(view, wz8.f(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                            int measuredHeight = view.getMeasuredHeight();
                                                            int i11 = this.O;
                                                            int M2 = cm.M((i11 == 16 || i11 == 17 || i11 == 18 || i11 == 84 || i11 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                            this.r = M2;
                                                            int i12 = this.O;
                                                            if (i12 == 18) {
                                                                this.r = Math.max(M2, cm.M(52.0f));
                                                            } else if (i12 == 25) {
                                                                this.r = Math.max(M2, cm.M(50.0f));
                                                            } else if (z) {
                                                                this.r = M2 - cm.M(8.0f);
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
                                                    V2 = on6.L0(2131746048);
                                                    L0 = on6.L0(2131746047);
                                                    i4 = R.raw.wallet_science;
                                                }
                                                i9 = 44;
                                            }
                                            ah1Var.setText(V2);
                                            if (i4 == 0) {
                                                ei9Var.e(i4, i9, i9);
                                                bi9 animatedDrawable = ei9Var.getAnimatedDrawable();
                                                animatedDrawable.h = false;
                                                animatedDrawable.L(animatedDrawable.o());
                                                ei9Var.setVisibility(0);
                                                ei9Var.setProgress(0.0f);
                                                ei9Var.d();
                                            } else {
                                                ei9Var.setVisibility(8);
                                            }
                                            if (L0 == null) {
                                                layoutParams.leftMargin = cm.M(58.0f);
                                                layoutParams.topMargin = cm.M(6.0f);
                                                layoutParams.rightMargin = cm.M(8.0f);
                                                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = cm.M(8.0f);
                                                textView3.setText(L0);
                                                textView3.setVisibility(0);
                                                ah1Var.setTextSize(1, 14.0f);
                                                ah1Var.setTypeface(cm.o());
                                                i6 = 8;
                                            } else {
                                                layoutParams.leftMargin = cm.M(58.0f);
                                                layoutParams.topMargin = cm.M(13.0f);
                                                layoutParams.rightMargin = cm.M(8.0f);
                                                i6 = 8;
                                                textView3.setVisibility(8);
                                                ah1Var.setTextSize(1, 15.0f);
                                                ah1Var.setTypeface(Typeface.DEFAULT);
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
                    ah1Var.setText(V2);
                    if (i4 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i6);
                }
                ah1Var = ah1Var2;
                i4 = 0;
                L0 = null;
                ah1Var.setText(V2);
                if (i4 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i6);
            }
            ah1Var = ah1Var2;
            ah1Var.setText(V2);
            if (i4 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i6);
        } else {
            ah1Var = ah1Var2;
            int i13 = this.O;
            f6c f6cVar = this.c0;
            if (i13 == 45 || i13 == 46 || i13 == 47 || i13 == 52 || i13 == 53 || i13 == 54 || i13 == 55 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 71 || i13 == 70 || i13 == 75 || i13 == 76 || i13 == 41 || i13 == 78 || i13 == 79 || i13 == 61 || i13 == 80) {
                imageView.setVisibility(8);
                ei9Var.setVisibility(0);
                ah1Var.setTypeface(Typeface.DEFAULT);
                int i14 = this.O;
                long j4 = -1;
                if (i14 == 76) {
                    ah1Var.setText(on6.L0(2131752856));
                    ei9Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = cm.M(9.0f);
                    ah1Var.setTextSize(1, 14.0f);
                    textView = textView2;
                    z = true;
                } else {
                    z = true;
                    if (i14 == 75) {
                        ah1Var.setText(on6.L0(2131749261));
                        ei9Var.e(R.raw.chats_infotip, 36, 36);
                        layoutParams.topMargin = cm.M(9.0f);
                        ah1Var.setTextSize(1, 14.0f);
                    } else {
                        if (i == 70) {
                            int intValue2 = ((Integer) obj2).intValue();
                            textView3.setSingleLine(false);
                            ah1Var.setText(on6.Y(2131753840, "AutoDeleteHintOnText", on6.c0(intValue2)));
                            ei9Var.e(R.raw.fire_on, 36, 36);
                            layoutParams.topMargin = cm.M(9.0f);
                            this.K = 4000L;
                            ei9Var.setPadding(0, 0, 0, cm.M(3.0f));
                        } else {
                            if (i14 == 71) {
                                ah1Var.setText(on6.L0(2131753841));
                                ei9Var.e(R.raw.fire_off, 36, 36);
                                ah1Var.setTextSize(1, 14.0f);
                                this.K = 3000L;
                                ei9Var.setPadding(0, 0, 0, cm.M(4.0f));
                            } else if (i14 == 45) {
                                ah1Var.setText(on6.L0(2131748929));
                                ei9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = cm.M(9.0f);
                                z = true;
                                ah1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 46) {
                                ah1Var.setText(on6.L0(2131748928));
                                ei9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = cm.M(9.0f);
                                ah1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 47) {
                                ah1Var.setText(on6.L0(2131748906));
                                ei9Var.e(R.raw.imported, 36, 36);
                                ei9Var.setPadding(0, 0, 0, cm.M(5.0f));
                                layoutParams.topMargin = cm.M(9.0f);
                                ah1Var.setTextSize(1, 14.0f);
                            } else {
                                if (i14 == 52 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 80) {
                                    textView = textView2;
                                    if (!cm.F3()) {
                                        return;
                                    }
                                    int i15 = this.O;
                                    if (i15 == 80) {
                                        ah1Var.setText(on6.L0(2131751162));
                                    } else if (i15 == 60) {
                                        ah1Var.setText(on6.L0(2131746901));
                                    } else if (i15 == 56) {
                                        ah1Var.setText(on6.L0(2131743187));
                                    } else if (i15 == 57) {
                                        ah1Var.setText(on6.L0(2131749047));
                                    } else if (i15 == 52) {
                                        ah1Var.setText(on6.L0(2131748271));
                                    } else if (i15 == 59) {
                                        ah1Var.setText(on6.L0(2131748603));
                                        i2 = R.raw.voip_invite;
                                        ei9Var.e(i2, 30, 30);
                                        this.K = 3000L;
                                        ah1Var.setTextSize(1, 15.0f);
                                    } else {
                                        ah1Var.setText(on6.L0(2131743714));
                                    }
                                    i2 = R.raw.copy;
                                    ei9Var.e(i2, 30, 30);
                                    this.K = 3000L;
                                    ah1Var.setTextSize(1, 15.0f);
                                } else if (i14 == 54) {
                                    ah1Var.setText(on6.L0(2131752302));
                                    ei9Var.e(R.raw.silent_unmute, 30, 30);
                                    this.K = 3000L;
                                    ah1Var.setTextSize(1, 15.0f);
                                } else {
                                    textView = textView2;
                                    if (i14 == 55) {
                                        ah1Var.setText(on6.L0(2131752303));
                                        ei9Var.e(R.raw.silent_mute, 30, 30);
                                        this.K = 3000L;
                                        ah1Var.setTextSize(1, 15.0f);
                                    } else if (i14 == 41) {
                                        if (obj2 != null) {
                                            ah1Var.setText(cm.V2(on6.Y(2131748872, "InvLinkToChats", on6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        } else if (longValue == ztc.h(i8).n) {
                                            ah1Var.setText(cm.V2(on6.L0(2131748870)));
                                        } else if (gl3.y(longValue)) {
                                            ah1Var.setText(cm.V2(on6.Y(2131748871, "InvLinkToGroup", ep7.s1(i8).M0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            ah1Var.setText(cm.V2(on6.Y(2131748869, "InvLinkToUser", muc.j(ep7.s1(i8).X1(l)))));
                                        }
                                        ei9Var.e(R.raw.contact_check, 36, 36);
                                        this.K = 3000L;
                                    } else if (i14 == 53) {
                                        Integer num = (Integer) obj;
                                        if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                            int intValue3 = ((Integer) obj2).intValue();
                                            if (num.intValue() == 1) {
                                                ah1Var.setText(cm.V2(on6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                            } else {
                                                ah1Var.setText(cm.V2(on6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                            }
                                            ei9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == ztc.h(i8).n) {
                                            if (num.intValue() == 1) {
                                                ah1Var = ah1Var;
                                                ah1Var.setText(cm.S2(on6.L0(2131750425), new vc((byte) 15)));
                                            } else {
                                                ah1Var = ah1Var;
                                                ah1Var.setText(cm.S2(on6.L0(2131750418), new vc((byte) 15)));
                                            }
                                            ei9Var.e(R.raw.saved_messages, 30, 30);
                                            this.K = 3000L;
                                        } else {
                                            ah1Var = ah1Var;
                                            if (gl3.y(longValue)) {
                                                TLRPC.Chat M03 = ep7.s1(i8).M0(Long.valueOf(-longValue));
                                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                                String i16 = dg2.p0(M03) ? lw4.i(i8, M03, false) : null;
                                                if (num.intValue() == 1) {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                    }
                                                    ah1Var.setText(cm.V2(on6.Y(2131750429, "FwdMessageToGroup", i16)));
                                                } else {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                    }
                                                    ah1Var.setText(cm.V2(on6.Y(2131750422, "FwdMessagesToGroup", i16)));
                                                }
                                            } else {
                                                TLRPC.User X12 = ep7.s1(i8).X1(l);
                                                if (num.intValue() == 1) {
                                                    ah1Var.setText(cm.V2(on6.Y(2131750424, "FwdMessageToUser", muc.j(X12))));
                                                } else {
                                                    ah1Var.setText(cm.V2(on6.Y(2131750417, "FwdMessagesToUser", muc.j(X12))));
                                                }
                                            }
                                            ei9Var.e(R.raw.forward, 30, 30);
                                        }
                                        j4 = 300;
                                        this.K = 3000L;
                                    } else if (i14 == 61) {
                                        if (obj2 != null) {
                                            ah1Var.setText(cm.V2(on6.Y(2131753723, "BackgroundToChats", on6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                            ei9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == ztc.h(i8).n) {
                                            ah1Var.setText(cm.V2(on6.L0(2131753721)));
                                            ei9Var.e(R.raw.saved_messages, 30, 30);
                                        } else {
                                            if (gl3.y(longValue)) {
                                                ah1Var.setText(cm.V2(on6.Y(2131753722, "BackgroundToGroup", ep7.s1(i8).M0(Long.valueOf(-longValue)).title)));
                                            } else {
                                                ah1Var.setText(cm.V2(on6.Y(2131753720, "BackgroundToUser", muc.j(ep7.s1(i8).X1(l)))));
                                            }
                                            ei9Var.e(R.raw.forward, 30, 30);
                                        }
                                        this.K = 3000L;
                                    }
                                }
                                j = j4;
                                i3 = 8;
                                z = false;
                                textView3.setVisibility(i3);
                                m7c.X(textView, j6c.pj, f6cVar);
                                linearLayout.setVisibility(i3);
                                layoutParams.leftMargin = cm.M(58.0f);
                                layoutParams.rightMargin = cm.M(8.0f);
                                ei9Var.setProgress(0.0f);
                                ei9Var.d();
                                if (j > 0) {
                                    ei9Var.postDelayed(new noc(this, (byte) 3), j);
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((Object) ah1Var.getText());
                                if (textView3.getVisibility() == 0) {
                                }
                                sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                cm.j2(sb2.toString());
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
                            m7c.X(textView, j6c.pj, f6cVar);
                            linearLayout.setVisibility(i3);
                            layoutParams.leftMargin = cm.M(58.0f);
                            layoutParams.rightMargin = cm.M(8.0f);
                            ei9Var.setProgress(0.0f);
                            ei9Var.d();
                            if (j > 0) {
                            }
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append((Object) ah1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            cm.j2(sb22.toString());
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
                        m7c.X(textView, j6c.pj, f6cVar);
                        linearLayout.setVisibility(i3);
                        layoutParams.leftMargin = cm.M(58.0f);
                        layoutParams.rightMargin = cm.M(8.0f);
                        ei9Var.setProgress(0.0f);
                        ei9Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb222 = new StringBuilder();
                        sb222.append((Object) ah1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        cm.j2(sb222.toString());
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
                m7c.X(textView, j6c.pj, f6cVar);
                linearLayout.setVisibility(i3);
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.rightMargin = cm.M(8.0f);
                ei9Var.setProgress(0.0f);
                ei9Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) ah1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                cm.j2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i13 == 24 || i13 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                TLRPC.User user5 = (TLRPC.User) obj2;
                imageView.setVisibility(8);
                ei9Var.setVisibility(0);
                if (intValue4 != 0) {
                    ah1Var.setTypeface(cm.o());
                    ah1Var.setTextSize(1, 14.0f);
                    ei9Var.a.clear();
                    int i17 = j6c.qj;
                    i(i17, "BODY", false);
                    i(i17, "Wibe Big", false);
                    i(i17, "Wibe Big 3", false);
                    i(i17, "Wibe Small", false);
                    ah1Var.setText(on6.L0(2131746222));
                    ei9Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (user5 != null) {
                        textView3.setText(on6.Y(2131746220, "ProximityAlertSetInfoUser", muc.j(user5), on6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(on6.Y(2131746221, "ProximityAlertSetInfoGroup2", on6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = cm.M(6.0f);
                } else {
                    ah1Var.setTypeface(Typeface.DEFAULT);
                    ah1Var.setTextSize(1, 15.0f);
                    ei9Var.a.clear();
                    int i18 = j6c.qj;
                    i(i18, "Body Main", false);
                    i(i18, "Body Top", false);
                    i(i18, "Line", false);
                    i(i18, "Curve Big", false);
                    i(i18, "Curve Small", false);
                    layoutParams.topMargin = cm.M(14.0f);
                    ah1Var.setText(on6.L0(2131746223));
                    ei9Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    m7c.X(textView2, j6c.pj, f6cVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = cm.M(58.0f);
                ei9Var.setProgress(0.0f);
                ei9Var.d();
            } else if (i13 == 11) {
                ah1Var.setText(on6.L0(2131753872));
                ei9Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.topMargin = cm.M(6.0f);
                textView3.setText(((TLRPC.TL_authorization) obj).app_name);
                textView3.setVisibility(0);
                ah1Var.setTextSize(1, 14.0f);
                ah1Var.setTypeface(cm.o());
                m7c.X(textView2, j6c.j7, f6cVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                ei9Var.setVisibility(0);
                ei9Var.setProgress(0.0f);
                ei9Var.d();
            } else if (i13 == 15) {
                this.K = 10000L;
                textView2.setText(on6.L0(2131747423));
                ah1Var.setText(on6.L0(2131750761));
                ei9Var.e(R.raw.filter_new, 36, 36);
                int M3 = cm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = cm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L04 = on6.L0(2131750762);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new drc("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                ei9Var.setVisibility(0);
                ei9Var.setProgress(0.0f);
                ei9Var.d();
            } else if (i13 == 16 || i13 == 17) {
                this.K = 4000L;
                ah1Var.setTextSize(1, 14.0f);
                ah1Var.setGravity(16);
                ah1Var.setMinHeight(cm.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    ah1Var.setText(cm.V2(on6.L0(2131751409)));
                    ei9Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        ah1Var.setText(cm.V2(on6.L0(2131751637)));
                    } else {
                        String K0 = on6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            ah1Var.setText(m14.l(on6.Y(2131751410, "DiceEmojiInfo", str3), ah1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            ah1Var.setText(m14.l(K0, ah1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    ei9Var.setImageDrawable(m14.g(str3));
                    ei9Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = cm.M(14.0f);
                    layoutParams.bottomMargin = cm.M(14.0f);
                    layoutParams2.leftMargin = cm.M(14.0f);
                    layoutParams2.width = cm.M(26.0f);
                    layoutParams2.height = cm.M(26.0f);
                }
                textView2.setText(on6.L0(2131745225));
                if (this.O == 16) {
                    M = cm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                    textView2.setVisibility(0);
                    m7c.X(textView2, j6c.pj, f6cVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    M = cm.M(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.rightMargin = M;
                layoutParams.topMargin = cm.M(6.0f);
                layoutParams.bottomMargin = cm.M(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                ei9Var.setVisibility(0);
            } else if (i13 == 18) {
                this.K = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                ah1Var.setTextSize(1, 14.0f);
                ah1Var.setGravity(16);
                ah1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.rightMargin = cm.M(8.0f);
                layoutParams.topMargin = cm.M(6.0f);
                layoutParams.bottomMargin = cm.M(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int M4 = cm.M(8.0f);
                layoutParams2.bottomMargin = M4;
                layoutParams2.topMargin = M4;
                ei9Var.setVisibility(0);
                ei9Var.e(R.raw.chats_infotip, 36, 36);
                ei9Var.setProgress(0.0f);
                ei9Var.d();
                ah1Var.setMovementMethod(new yl((byte) 0));
            } else if (i13 == 12) {
                ah1Var.setText(on6.L0(2131751969));
                ei9Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.rightMargin = cm.M(48.0f);
                layoutParams.topMargin = cm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = cm.M(48.0f);
                String L05 = on6.L0(2131751968);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new drc("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                ei9Var.setVisibility(0);
            } else if (i13 == 84) {
                ah1Var.setVisibility(0);
                ah1Var.setTextSize(1, 15.0f);
                ah1Var.setTypeface(Typeface.DEFAULT);
                ah1Var.setText(cm.V2(on6.L0(2131743377)));
                ei9Var.setVisibility(0);
                ei9Var.e(R.raw.voice_to_text, 36, 36);
                ei9Var.setProgress(0.0f);
                ei9Var.d();
                textView2.setText(on6.L0(2131746641));
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.rightMargin = cm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                int M5 = cm.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                xf0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i13 == 85) {
                ah1Var.setVisibility(0);
                ah1Var.setTextSize(1, 15.0f);
                ah1Var.setTypeface(cm.o());
                ah1Var.setText(on6.L0(2131743826));
                ei9Var.setVisibility(0);
                ei9Var.e(R.raw.hint_swipe_reply, 64, 64);
                ei9Var.setProgress(0.0f);
                ei9Var.d();
                textView3.setVisibility(0);
                textView3.setText(on6.L0(2131743825));
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.rightMargin = cm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.topMargin = cm.M(6.0f);
                layoutParams.height = -2;
                xf0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i13 == 90 || i13 == 91 || i13 == 92 || i13 == 93 || i13 == 94) {
                switch (i13) {
                    case v18.a1 /* 90 */:
                        ah1Var.setText(on6.G((int) np0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case v18.b1 /* 91 */:
                        ah1Var.setText(on6.L0(2131753259));
                        break;
                    case v18.c1 /* 92 */:
                        ah1Var.setText(on6.G((int) np0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case v18.d1 /* 93 */:
                        ah1Var.setText(cm.V2(on6.G(np0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case v18.e1 /* 94 */:
                        ah1Var.setText(on6.L0(2131753320));
                        break;
                }
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.rightMargin = cm.M(8.0f);
                ah1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                ah1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                ei9Var.setVisibility(0);
                ei9Var.e(R.raw.chats_infotip, 36, 36);
                ei9Var.setProgress(0.0f);
                ei9Var.d();
            } else {
                int i19 = 2;
                if (i13 != 2) {
                    if (i13 == 4) {
                        i19 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = cm.M(58.0f);
                        p07 p07Var = (p07) obj;
                        ah1Var.setText(on6.L0(p07Var.b ? 2131753939 : 2131753944));
                        linearLayout.setVisibility(0);
                        ah1Var.setTextSize(1, 15.0f);
                        ah1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        xf0Var.setVisibility(0);
                        xf0Var.setRoundRadius(cm.M(2.0f));
                        String str4 = p07Var.c;
                        if (str4 != null) {
                            xf0Var.p(str4, null, j6c.L4);
                        } else if (p07Var.I != null) {
                            xf0Var.s(p07Var.J, p07Var.K, true);
                            boolean z3 = p07Var.b;
                            int i20 = p07Var.C;
                            if (z3) {
                                StringBuilder m = le9.m(i20, "vthumb://", ":");
                                m.append(p07Var.I);
                                xf0Var.p(m.toString(), null, j6c.L4);
                            } else {
                                StringBuilder m2 = le9.m(i20, "thumb://", ":");
                                m2.append(p07Var.I);
                                xf0Var.p(m2.toString(), null, j6c.L4);
                            }
                        } else {
                            xf0Var.setImageDrawable(j6c.L4);
                        }
                    } else {
                        layoutParams.leftMargin = cm.M(45.0f);
                        layoutParams.topMargin = cm.M(13.0f);
                        layoutParams.rightMargin = 0;
                        ah1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        ah1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        ei9Var.setVisibility(8);
                        int i21 = this.O;
                        if (i21 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = cm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                                layoutParams.leftMargin = cm.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = cm.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = cm.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                ah1Var.setText(on6.Y(2131750617, "FolderLinkDeletedTitle", str5));
                                ah1Var.setTypeface(cm.o());
                                textView3.setVisibility(0);
                                textView3.setText(on6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                ah1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                ah1Var.setText(cm.V2(on6.Y(2131750621, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i21 == 81 || i21 == 0 || i21 == 26) {
                            ah1Var.setText(on6.L0(2131748978));
                        } else if (i21 == 27) {
                            ah1Var.setText(on6.L0(2131752139));
                        } else if (i21 == 95) {
                            if (gl3.y(longValue)) {
                                TLRPC.Chat M04 = ep7.s1(i8).M0(Long.valueOf(-longValue));
                                if (dg2.p0(M04)) {
                                    ah1Var.setText(on6.L0(2131748024));
                                } else if (!dg2.T(M04) || M04.megagroup) {
                                    ah1Var.setText(on6.L0(2131749115));
                                } else {
                                    ah1Var.setText(on6.L0(2131752354));
                                }
                            } else {
                                ah1Var.setText(on6.L0(2131752201));
                            }
                        } else if (gl3.y(longValue)) {
                            TLRPC.Chat M05 = ep7.s1(i8).M0(Long.valueOf(-longValue));
                            if (dg2.p0(M05)) {
                                ah1Var.setText(on6.L0(2131748024));
                            } else if (!dg2.T(M05) || M05.megagroup) {
                                ah1Var.setText(on6.L0(2131749134));
                            } else {
                                ah1Var.setText(on6.L0(2131752385));
                            }
                        } else {
                            ah1Var.setText(on6.L0(2131752201));
                        }
                        if (this.O != 81) {
                            for (int i22 = 0; i22 < arrayList.size(); i22++) {
                                ep7 s1 = ep7.s1(i8);
                                long longValue2 = ((Long) arrayList.get(i22)).longValue();
                                int i23 = this.O;
                                s1.a(longValue2, i23 == 0 || i23 == 26);
                            }
                        }
                    }
                }
                if (i == i19) {
                    ah1Var.setText(on6.L0(2131752205));
                } else {
                    ah1Var.setText(on6.L0(2131752140));
                }
                layoutParams.leftMargin = cm.M(58.0f);
                layoutParams.topMargin = cm.M(13.0f);
                layoutParams.rightMargin = 0;
                ah1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                ah1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                ei9Var.setVisibility(0);
                ei9Var.e(R.raw.chats_archived, 36, 36);
                ei9Var.setProgress(0.0f);
                ei9Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) ah1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        cm.j2(sb22222.toString());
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
            float measuredHeight = (getMeasuredHeight() - this.l0) + this.h0 + cm.M(1.0f);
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
                    canvas.translate(rectF.centerX() - (this.N / 2), (cm.M(10.0f) * this.k0) + cm.M(17.2f));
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
                canvas.translate(rectF.centerX() - (this.N / 2), le9.e(1.0f, this.k0, cm.M(10.0f), cm.M(17.2f)));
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
            setTranslationY(((this.l0 - this.h0) + cm.M(8.0f)) - this.T);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            setTranslationY(((f - this.h0) + cm.M(8.0f)) - this.T);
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

    @Override // c6c
    public final void updateColors() {
        f6c f6cVar;
        ArrayList arrayList = this.e0;
        try {
            if (this.d0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                f6cVar = this.c0;
                if (i >= size) {
                    break;
                }
                int u0 = j6c.u0(((Integer) this.f0.get(i)).intValue(), f6cVar);
                ei9 ei9Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.g0.get(i)).booleanValue()) {
                    u0 |= -16777216;
                }
                ei9Var.h(u0, str);
                i++;
            }
            Paint paint = this.I;
            int i2 = j6c.qj;
            paint.setColor(j6c.u0(i2, f6cVar));
            this.H.setColor(j6c.u0(i2, f6cVar));
            j6c.A1(j6c.u0(j6c.oj, f6cVar), this.b0);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                j6c.F1(linearLayout.getBackground(), j6c.u0(j6c.pj, f6cVar) & 587202559, true);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(f9c f9cVar, Context context) {
        this(context, f9cVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
