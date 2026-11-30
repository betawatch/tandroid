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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements hqb {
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
    public final kqb W;
    public byte a;
    public boolean a0;
    public final ve1 b;
    public final ArrayList b0;
    public final TextView c;
    public final ArrayList c0;
    public final TextView d;
    public final ArrayList d0;
    public final ImageView e;
    public int e0;
    public final m49 f;
    public StaticLayout f0;
    public StaticLayout g0;
    public final de0 h;
    public float h0;
    public float i0;
    public final LinearLayout n;
    public int r;
    public final org.telegram.ui.ActionBar.e s;
    public Object w;
    public Object x;
    public final int y;

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, kqb kqbVar) {
        super(context);
        this.a = (byte) 0;
        this.y = pdc.t0;
        this.L = -1;
        this.U = 1;
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = gl.M(8.0f);
        this.h0 = 1.0f;
        this.W = kqbVar;
        this.s = eVar;
        this.S = z;
        ve1 ve1Var = new ve1(this, context, kqbVar);
        this.b = ve1Var;
        ve1Var.setTextSize(1, 15.0f);
        int i = pqb.yj;
        nrb.X(ve1Var, i, kqbVar);
        int i2 = pqb.xj;
        nrb.G(ve1Var, i2, kqbVar);
        ve1Var.setMovementMethod(new ubc(this));
        addView(ve1Var, que.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        nrb.X(textView, i, kqbVar);
        nrb.G(textView, i2, kqbVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new cl((byte) 0));
        addView(textView, que.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        m49 m49Var = new m49(context);
        this.f = m49Var;
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = pqb.wj;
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
        addView(m49Var, que.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.h = de0Var;
        de0Var.setRoundRadius(gl.M(15.0f));
        addView(de0Var, que.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(pqb.Y(pqb.v0(i2, kqbVar) & 587202559, gl.M(2.0f), gl.M(2.0f)));
        addView(linearLayout, que.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new tbc(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, que.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        ks2.t(textView2, 1, 14.0f);
        km8.x(textView2, i2, kqbVar, null, 2131743532);
        linearLayout.addView(textView2, que.t(-2, -2, 19, 6, 4, 8, 4));
        this.G = new RectF(gl.M(15.0f), gl.M(15.0f), gl.M(33.0f), gl.M(33.0f));
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(pqb.v0(i, kqbVar));
        TextPaint textPaint = new TextPaint(1);
        this.E = textPaint;
        textPaint.setTextSize(gl.M(12.0f));
        textPaint.setTypeface(gl.o());
        textPaint.setColor(pqb.v0(i, kqbVar));
        setWillNotDraw(false);
        this.V = pqb.b0(gl.M(10.0f), pqb.v0(i3, kqbVar));
        setOnTouchListener(new ltb((byte) 4));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.wj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.L;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && ce7.s1(this.y).G0.isEmpty()) || (i = this.L) == 83 || i == 85) {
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
                    ce7 s1 = ce7.s1(this.y);
                    int i4 = this.L;
                    boolean z2 = i4 == 0 || i4 == 26;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) s1.R.f(longValue);
                    if (dialog != null) {
                        if (z2) {
                            s1.v0.l(longValue);
                        } else {
                            s1.u0.l(longValue);
                            if (!z) {
                                s1.y.add(dialog);
                                s1.h5(null);
                            }
                        }
                        if (!z) {
                            s1.getNotificationCenter().k(ep7.r, Boolean.TRUE);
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
            animatorSet.addListener(new epb(this, (byte) 11));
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
        float measuredHeight = (getMeasuredHeight() - this.i0) + gl.M(9.0f);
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
        pqb.A1(-115203550, this.V);
        ve1 ve1Var = this.b;
        nrb.q(ve1Var);
        int i3 = pqb.xj;
        kqb kqbVar = this.W;
        nrb.G(ve1Var, i3, kqbVar);
        TextView textView = this.c;
        nrb.q(textView);
        nrb.G(textView, i3, kqbVar);
        ve1Var.setTextColor(-1);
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
        m49 m49Var = this.f;
        m49Var.h(-14540254, "info1");
        m49Var.h(-14540254, "info2");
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
        int v0 = pqb.v0(i, this.W);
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x1738  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x175a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x183c  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x171c  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x1795  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        ve1 ve1Var;
        boolean z;
        TextView textView;
        int i2;
        long j;
        int i3;
        int M;
        CharSequence T2;
        int i4;
        SpannableStringBuilder S2;
        SpannableStringBuilder S22;
        CharSequence L0;
        String L02;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        if (!gl.D3() && ((i8 = this.L) == 52 || i8 == 56 || i8 == 57 || i8 == 58 || i8 == 59 || i8 == 60 || i8 == 80 || i8 == 33)) {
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
        String L03 = sc6.L0(2131743532);
        TextView textView2 = this.d;
        textView2.setText(L03);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        m49 m49Var = this.f;
        m49Var.setPadding(0, 0, 0, 0);
        m49Var.setScaleX(1.0f);
        m49Var.setScaleY(1.0f);
        ve1 ve1Var2 = this.b;
        ve1Var2.setTextSize(1, 15.0f);
        de0 de0Var = this.h;
        de0Var.setVisibility(8);
        ve1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = gl.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ve1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = gl.M(13.0f);
        layoutParams.bottomMargin = 0;
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) m49Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = gl.M(3.0f);
        layoutParams2.width = gl.M(54.0f);
        layoutParams2.height = -2;
        ve1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new tbc(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new ltb((byte) 5));
            movementMethod = null;
        }
        ve1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i9 = this.y;
        int i10 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                T2 = sc6.L0(2131745002);
                CharSequence Q2 = gl.Q2(sc6.L0(2131745001), runnable);
                this.N = null;
                this.H = 4000L;
                L0 = Q2;
                i4 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                T2 = sc6.L0(2131745941);
                L0 = sc6.Y(2131745926, "ReportSentInfo", new Object[0]);
                this.H = 4000L;
                i4 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    TLRPC.User user = (TLRPC.User) obj;
                    SpannableStringBuilder T22 = fd2.W((TLRPC.Chat) obj2) ? gl.T2(sc6.Y(2131743123, "VoipChannelInvitedUser", cec.j(user))) : gl.T2(sc6.Y(2131743015, "VoipGroupInvitedUser", cec.j(user)));
                    rb0 rb0Var = new rb0();
                    rb0Var.s(gl.M(12.0f));
                    rb0Var.q(user);
                    de0Var.g(user, rb0Var);
                    de0Var.setVisibility(0);
                    this.H = 3000L;
                    T2 = T22;
                } else if (i == 44) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) obj;
                        T2 = fd2.W(chat) ? gl.T2(sc6.Z(2131743094, cec.j(user2))) : gl.T2(sc6.Z(2131743071, cec.j(user2)));
                    } else if (obj instanceof TLRPC.Chat) {
                        boolean W = fd2.W(chat);
                        String str2 = ((TLRPC.Chat) obj).title;
                        T2 = W ? gl.T2(sc6.Z(2131743131, str2)) : gl.T2(sc6.Z(2131743088, str2));
                    } else {
                        T2 = "";
                    }
                    rb0 rb0Var2 = new rb0();
                    rb0Var2.s(gl.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    rb0Var2.o(tLObject);
                    de0Var.g(tLObject, rb0Var2);
                    de0Var.setVisibility(0);
                    this.H = 3000L;
                } else if (i == 37) {
                    rb0 rb0Var3 = new rb0();
                    rb0Var3.s(gl.M(12.0f));
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user3 = (TLRPC.User) obj;
                        rb0Var3.q(user3);
                        de0Var.g(user3, rb0Var3);
                        str = uv2.n(user3.first_name, user3.last_name);
                    } else {
                        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                        rb0Var3.p(chat2);
                        de0Var.g(chat2, rb0Var3);
                        str = chat2.title;
                    }
                    if (fd2.W((TLRPC.Chat) obj2)) {
                        i6 = 0;
                        T2 = gl.T2(sc6.Y(2131743095, "VoipChannelUserChanged", str));
                    } else {
                        i6 = 0;
                        T2 = gl.T2(sc6.Y(2131742956, "VoipGroupUserChanged", str));
                    }
                    de0Var.setVisibility(i6);
                    this.H = 3000L;
                } else {
                    if (i == 33) {
                        T2 = sc6.L0(2131743033);
                        this.H = 3000L;
                        ve1Var = ve1Var2;
                        i4 = R.raw.voip_invite;
                    } else if (i == 77) {
                        T2 = (CharSequence) obj;
                        this.H = 5000L;
                        if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                            ve1Var = ve1Var2;
                        } else {
                            setOnTouchListener(null);
                            ve1Var = ve1Var2;
                            ve1Var.setMovementMethod(null);
                            setOnClickListener(new slb(this, (TLRPC.Message) obj2, (byte) 8));
                        }
                        i4 = R.raw.payment_success;
                    } else {
                        ve1Var = ve1Var2;
                        if (i == 30) {
                            T2 = gl.T2(sc6.Y(2131742958, "VoipGroupUserCantNowSpeak", obj instanceof TLRPC.User ? cec.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                            this.H = 3000L;
                        } else if (i == 35) {
                            T2 = gl.T2(sc6.Y(2131742957, "VoipGroupUserCantNowSpeakForYou", obj instanceof TLRPC.User ? cec.j((TLRPC.User) obj) : obj instanceof TLRPC.Chat ? ((TLRPC.Chat) obj).title : ""));
                            this.H = 3000L;
                        } else {
                            if (i == 31) {
                                T2 = gl.T2(sc6.Y(2131742960, "VoipGroupUserCanNowSpeak", obj instanceof TLRPC.User ? cec.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                this.H = 3000L;
                            } else if (i == 38) {
                                T2 = obj instanceof TLRPC.Chat ? gl.T2(sc6.Y(2131742948, "VoipGroupYouCanNowSpeakIn", ((TLRPC.Chat) obj).title)) : gl.T2(sc6.L0(2131742949));
                                this.H = 3000L;
                                i4 = R.raw.voip_allow_talk;
                            } else if (i == 42) {
                                T2 = fd2.W((TLRPC.Chat) obj) ? gl.T2(sc6.L0(2131743104)) : gl.T2(sc6.L0(2131742979));
                                this.H = 3000L;
                                i4 = R.raw.ic_mute;
                            } else if (i == 43) {
                                T2 = fd2.W((TLRPC.Chat) obj) ? gl.T2(sc6.L0(2131743103)) : gl.T2(sc6.L0(2131742978));
                                this.H = 3000L;
                                i4 = R.raw.ic_unmute;
                            } else {
                                int i11 = this.L;
                                if (i11 == 39 || i11 == 100) {
                                    T2 = gl.T2(sc6.L0(i11 == 39 ? 2131743041 : 2131742952));
                                    this.H = 3000L;
                                    i4 = R.raw.voip_record_start;
                                } else if (i11 == 40 || i11 == 101) {
                                    String L04 = sc6.L0(i11 == 40 ? 2131743042 : 2131742953);
                                    this.H = 4000L;
                                    ve1Var.setMovementMethod(new cl((byte) 0));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L04);
                                    int indexOf = L04.indexOf("**");
                                    int lastIndexOf = L04.lastIndexOf("**");
                                    if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                        spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                        try {
                                            spannableStringBuilder.setSpan(new xac("tg://openmessage?user_id=" + pdc.h(i9).e()), indexOf, lastIndexOf - 2, 33);
                                        } catch (Exception e) {
                                            yc4.f(e);
                                        }
                                    }
                                    i4 = R.raw.voip_record_saved;
                                    T2 = spannableStringBuilder;
                                } else if (i == 36) {
                                    T2 = gl.T2(sc6.Y(2131742959, "VoipGroupUserCanNowSpeakForYou", obj instanceof TLRPC.User ? cec.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                    this.H = 3000L;
                                } else if (i == 32 || i == 102) {
                                    String j2 = obj instanceof TLRPC.User ? cec.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title;
                                    T2 = i == 102 ? gl.T2(sc6.Z(2131743068, j2)) : gl.T2(sc6.Z(2131742988, j2));
                                    this.H = 3000L;
                                    i4 = R.raw.ic_ban;
                                } else {
                                    if (i == 9 || i == 10) {
                                        TLRPC.User user4 = (TLRPC.User) obj;
                                        T2 = i == 9 ? gl.T2(sc6.Y(2131751252, "EditAdminTransferChannelToast", cec.j(user4))) : gl.T2(sc6.Y(2131751251, "EditAdminTransferGroupToast", cec.j(user4)));
                                    } else if (i == 8) {
                                        T2 = sc6.Y(2131747553, "NowInContacts", cec.j((TLRPC.User) obj));
                                    } else if (i == 87) {
                                        T2 = sc6.Z(2131746329, new Object[0]);
                                    } else if (i == 22) {
                                        if (fg3.D(longValue)) {
                                            T2 = obj == null ? sc6.L0(2131748456) : sc6.L0(2131748455);
                                        } else {
                                            TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(-longValue));
                                            T2 = (!fd2.T(M0) || M0.megagroup) ? obj == null ? sc6.L0(2131748458) : sc6.L0(2131748457) : obj == null ? sc6.L0(2131748460) : sc6.L0(2131748459);
                                        }
                                    } else if (i == 23) {
                                        T2 = sc6.L0(2131752152);
                                    } else {
                                        if (i == 6) {
                                            T2 = sc6.L0(2131754154);
                                            L0 = sc6.L0(2131754153);
                                            i4 = R.raw.chats_swipearchive;
                                            i10 = 48;
                                        } else {
                                            if (i11 == 13) {
                                                L02 = sc6.L0(2131746163);
                                                L0 = sc6.L0(2131746162);
                                                i5 = R.raw.wallet_congrats;
                                            } else {
                                                if (i11 != 14) {
                                                    if (i == 7) {
                                                        T2 = sc6.L0(2131754137);
                                                        if (ce7.s1(i9).G0.isEmpty()) {
                                                            L0 = sc6.L0(2131754136);
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        L0 = null;
                                                        i4 = R.raw.chats_infotip;
                                                    } else if (i == 20 || i == 21) {
                                                        id7 id7Var = (id7) obj2;
                                                        Spannable y5 = y57.y5(ve1Var.getPaint().getFontMetricsInt(), yv3.l(id7Var.b, ve1Var.getPaint().getFontMetricsInt(), false), id7Var.c);
                                                        this.a = id7Var.n ? (byte) 26 : (byte) 0;
                                                        if (longValue != 0) {
                                                            if (fg3.B(longValue)) {
                                                                longValue = ce7.s1(i9).a1(Integer.valueOf(fg3.h(longValue))).user_id;
                                                            }
                                                            if (fg3.D(longValue)) {
                                                                TLRPC.User X1 = ce7.s1(i9).X1(Long.valueOf(longValue));
                                                                String j3 = cec.j(X1);
                                                                if (cec.D(X1)) {
                                                                    j3 = sc6.L0(2131745621);
                                                                } else if (cec.B(X1)) {
                                                                    j3 = sc6.L0(2131745985);
                                                                }
                                                                S22 = i == 20 ? gl.S2(sc6.U(2131750650, j3, y5)) : gl.S2(sc6.U(2131750649, j3, y5));
                                                            } else {
                                                                TLRPC.Chat M02 = ce7.s1(i9).M0(Long.valueOf(-longValue));
                                                                S22 = i == 20 ? gl.S2(sc6.U(2131750756, M02.title, y5)) : gl.S2(sc6.U(2131750755, M02.title, y5));
                                                            }
                                                            S2 = S22;
                                                        } else {
                                                            S2 = i == 20 ? gl.S2(sc6.U(2131750752, sc6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), y5)) : gl.S2(sc6.U(2131750751, sc6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), y5));
                                                        }
                                                        i4 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                        T2 = S2;
                                                    } else if (i == 19) {
                                                        T2 = this.T;
                                                        i4 = R.raw.ic_delete;
                                                    } else if (i == 82) {
                                                        T2 = sc6.L0(((rp6) obj).b ? 2131753939 : 2131753944);
                                                        i4 = 0;
                                                    } else if (i == 78 || i == 79) {
                                                        int intValue = ((Integer) obj).intValue();
                                                        T2 = i == 78 ? sc6.G(intValue, "PinnedDialogsCount", new Object[0]) : sc6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                        i4 = this.L == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                        if (obj2 instanceof Integer) {
                                                            this.H = ((Integer) obj2).intValue();
                                                        }
                                                    } else {
                                                        T2 = i == 3 ? sc6.L0(2131752203) : sc6.L0(2131752138);
                                                        if (ce7.s1(i9).G0.isEmpty()) {
                                                            L0 = sc6.L0(2131752202);
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        L0 = null;
                                                        i4 = R.raw.chats_infotip;
                                                    }
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append((Object) ve1Var.getText());
                                                    sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                    gl.h2(sb.toString());
                                                    if (!e()) {
                                                        int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                        if (measuredWidth == 0) {
                                                            measuredWidth = gl.q.x;
                                                        }
                                                        measureChildWithMargins(textView3, km8.f(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                        this.r = gl.M(37.0f) + textView3.getMeasuredHeight();
                                                    } else if (c()) {
                                                        this.r = gl.M(52.0f);
                                                    } else if (getParent() instanceof ViewGroup) {
                                                        ViewGroup viewGroup = (ViewGroup) getParent();
                                                        int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                        if (measuredWidth2 <= 0) {
                                                            measuredWidth2 = gl.q.x;
                                                        }
                                                        View view = ve1Var;
                                                        measureChildWithMargins(view, km8.f(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                        int measuredHeight = view.getMeasuredHeight();
                                                        int i12 = this.L;
                                                        int M2 = gl.M((i12 == 16 || i12 == 17 || i12 == 18 || i12 == 84 || i12 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                        this.r = M2;
                                                        int i13 = this.L;
                                                        if (i13 == 18) {
                                                            this.r = Math.max(M2, gl.M(52.0f));
                                                        } else if (i13 == 25) {
                                                            this.r = Math.max(M2, gl.M(50.0f));
                                                        } else if (z) {
                                                            this.r = M2 - gl.M(8.0f);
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
                                                L02 = sc6.L0(2131746161);
                                                L0 = sc6.L0(2131746160);
                                                i5 = R.raw.wallet_science;
                                            }
                                            i10 = 44;
                                            T2 = L02;
                                            i4 = i5;
                                        }
                                        ve1Var.setText(T2);
                                        if (i4 == 0) {
                                            m49Var.e(i4, i10, i10);
                                            j49 animatedDrawable = m49Var.getAnimatedDrawable();
                                            animatedDrawable.h = false;
                                            animatedDrawable.K(animatedDrawable.n());
                                            m49Var.setVisibility(0);
                                            m49Var.setProgress(0.0f);
                                            m49Var.d();
                                        } else {
                                            m49Var.setVisibility(8);
                                        }
                                        if (L0 == null) {
                                            layoutParams.leftMargin = gl.M(58.0f);
                                            layoutParams.topMargin = gl.M(6.0f);
                                            layoutParams.rightMargin = gl.M(8.0f);
                                            ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = gl.M(8.0f);
                                            textView3.setText(L0);
                                            textView3.setVisibility(0);
                                            ve1Var.setTextSize(1, 14.0f);
                                            ve1Var.setTypeface(gl.o());
                                            i7 = 8;
                                        } else {
                                            layoutParams.leftMargin = gl.M(58.0f);
                                            layoutParams.topMargin = gl.M(13.0f);
                                            layoutParams.rightMargin = gl.M(8.0f);
                                            i7 = 8;
                                            textView3.setVisibility(8);
                                            ve1Var.setTextSize(1, 15.0f);
                                            ve1Var.setTypeface(Typeface.DEFAULT);
                                        }
                                        linearLayout.setVisibility(i7);
                                    }
                                    i4 = R.raw.contact_check;
                                }
                            }
                            i4 = R.raw.voip_unmuted;
                        }
                        i4 = R.raw.voip_muted;
                    }
                    L0 = null;
                    ve1Var.setText(T2);
                    if (i4 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i7);
                }
                ve1Var = ve1Var2;
                i4 = 0;
                L0 = null;
                ve1Var.setText(T2);
                if (i4 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i7);
            }
            ve1Var = ve1Var2;
            ve1Var.setText(T2);
            if (i4 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i7);
        } else {
            ve1Var = ve1Var2;
            int i14 = this.L;
            kqb kqbVar = this.W;
            if (i14 == 45 || i14 == 46 || i14 == 47 || i14 == 52 || i14 == 53 || i14 == 54 || i14 == 55 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 71 || i14 == 70 || i14 == 75 || i14 == 76 || i14 == 41 || i14 == 78 || i14 == 79 || i14 == 61 || i14 == 80) {
                imageView.setVisibility(8);
                m49Var.setVisibility(0);
                ve1Var.setTypeface(Typeface.DEFAULT);
                int i15 = this.L;
                long j4 = -1;
                if (i15 == 76) {
                    ve1Var.setText(sc6.L0(2131752854));
                    m49Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = gl.M(9.0f);
                    ve1Var.setTextSize(1, 14.0f);
                    textView = textView2;
                    z = true;
                } else {
                    z = true;
                    if (i15 == 75) {
                        ve1Var.setText(sc6.L0(2131749322));
                        m49Var.e(R.raw.chats_infotip, 36, 36);
                        layoutParams.topMargin = gl.M(9.0f);
                        ve1Var.setTextSize(1, 14.0f);
                    } else {
                        if (i == 70) {
                            int intValue2 = ((Integer) obj2).intValue();
                            textView3.setSingleLine(false);
                            ve1Var.setText(sc6.Y(2131753839, "AutoDeleteHintOnText", sc6.c0(intValue2)));
                            m49Var.e(R.raw.fire_on, 36, 36);
                            layoutParams.topMargin = gl.M(9.0f);
                            this.H = 4000L;
                            m49Var.setPadding(0, 0, 0, gl.M(3.0f));
                        } else {
                            if (i15 == 71) {
                                ve1Var.setText(sc6.L0(2131753840));
                                m49Var.e(R.raw.fire_off, 36, 36);
                                ve1Var.setTextSize(1, 14.0f);
                                this.H = 3000L;
                                m49Var.setPadding(0, 0, 0, gl.M(4.0f));
                            } else if (i15 == 45) {
                                ve1Var.setText(sc6.L0(2131748990));
                                m49Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = gl.M(9.0f);
                                z = true;
                                ve1Var.setTextSize(1, 14.0f);
                            } else if (i15 == 46) {
                                ve1Var.setText(sc6.L0(2131748989));
                                m49Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = gl.M(9.0f);
                                ve1Var.setTextSize(1, 14.0f);
                            } else if (i15 == 47) {
                                ve1Var.setText(sc6.L0(2131748967));
                                m49Var.e(R.raw.imported, 36, 36);
                                m49Var.setPadding(0, 0, 0, gl.M(5.0f));
                                layoutParams.topMargin = gl.M(9.0f);
                                ve1Var.setTextSize(1, 14.0f);
                            } else {
                                if (i15 == 52 || i15 == 56 || i15 == 57 || i15 == 58 || i15 == 59 || i15 == 60 || i15 == 80) {
                                    textView = textView2;
                                    if (!gl.D3()) {
                                        return;
                                    }
                                    int i16 = this.L;
                                    if (i16 == 80) {
                                        ve1Var.setText(sc6.L0(2131751160));
                                    } else if (i16 == 60) {
                                        ve1Var.setText(sc6.L0(2131747014));
                                    } else if (i16 == 56) {
                                        ve1Var.setText(sc6.L0(2131743312));
                                    } else if (i16 == 57) {
                                        ve1Var.setText(sc6.L0(2131749108));
                                    } else if (i16 == 52) {
                                        ve1Var.setText(sc6.L0(2131748335));
                                    } else if (i16 == 59) {
                                        ve1Var.setText(sc6.L0(2131748667));
                                        i2 = R.raw.voip_invite;
                                        m49Var.e(i2, 30, 30);
                                        this.H = 3000L;
                                        ve1Var.setTextSize(1, 15.0f);
                                    } else {
                                        ve1Var.setText(sc6.L0(2131743839));
                                    }
                                    i2 = R.raw.copy;
                                    m49Var.e(i2, 30, 30);
                                    this.H = 3000L;
                                    ve1Var.setTextSize(1, 15.0f);
                                } else if (i15 == 54) {
                                    ve1Var.setText(sc6.L0(2131752300));
                                    m49Var.e(R.raw.silent_unmute, 30, 30);
                                    this.H = 3000L;
                                    ve1Var.setTextSize(1, 15.0f);
                                } else {
                                    textView = textView2;
                                    if (i15 == 55) {
                                        ve1Var.setText(sc6.L0(2131752301));
                                        m49Var.e(R.raw.silent_mute, 30, 30);
                                        this.H = 3000L;
                                        ve1Var.setTextSize(1, 15.0f);
                                    } else if (i15 == 41) {
                                        if (obj2 != null) {
                                            ve1Var.setText(gl.T2(sc6.Y(2131748933, "InvLinkToChats", sc6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        } else if (longValue == pdc.h(i9).n) {
                                            ve1Var.setText(gl.T2(sc6.L0(2131748931)));
                                        } else if (fg3.y(longValue)) {
                                            ve1Var.setText(gl.T2(sc6.Y(2131748932, "InvLinkToGroup", ce7.s1(i9).M0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            ve1Var.setText(gl.T2(sc6.Y(2131748930, "InvLinkToUser", cec.j(ce7.s1(i9).X1(l)))));
                                        }
                                        m49Var.e(R.raw.contact_check, 36, 36);
                                        this.H = 3000L;
                                    } else if (i15 == 53) {
                                        Integer num = (Integer) obj;
                                        if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                            int intValue3 = ((Integer) obj2).intValue();
                                            if (num.intValue() == 1) {
                                                ve1Var.setText(gl.T2(sc6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                            } else {
                                                ve1Var.setText(gl.T2(sc6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                            }
                                            m49Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == pdc.h(i9).n) {
                                            if (num.intValue() == 1) {
                                                ve1Var = ve1Var;
                                                ve1Var.setText(gl.Q2(sc6.L0(2131750451), new jc((byte) 15)));
                                            } else {
                                                ve1Var = ve1Var;
                                                ve1Var.setText(gl.Q2(sc6.L0(2131750444), new jc((byte) 15)));
                                            }
                                            m49Var.e(R.raw.saved_messages, 30, 30);
                                            this.H = 3000L;
                                        } else {
                                            ve1Var = ve1Var;
                                            if (fg3.y(longValue)) {
                                                TLRPC.Chat M03 = ce7.s1(i9).M0(Long.valueOf(-longValue));
                                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                                String j5 = fd2.p0(M03) ? pp4.j(i9, M03, false) : null;
                                                if (num.intValue() == 1) {
                                                    if (j5 == null) {
                                                        j5 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                    }
                                                    ve1Var.setText(gl.T2(sc6.Y(2131750455, "FwdMessageToGroup", j5)));
                                                } else {
                                                    if (j5 == null) {
                                                        j5 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                    }
                                                    ve1Var.setText(gl.T2(sc6.Y(2131750448, "FwdMessagesToGroup", j5)));
                                                }
                                            } else {
                                                TLRPC.User X12 = ce7.s1(i9).X1(l);
                                                if (num.intValue() == 1) {
                                                    ve1Var.setText(gl.T2(sc6.Y(2131750450, "FwdMessageToUser", cec.j(X12))));
                                                } else {
                                                    ve1Var.setText(gl.T2(sc6.Y(2131750443, "FwdMessagesToUser", cec.j(X12))));
                                                }
                                            }
                                            m49Var.e(R.raw.forward, 30, 30);
                                        }
                                        j4 = 300;
                                        this.H = 3000L;
                                    } else if (i15 == 61) {
                                        if (obj2 != null) {
                                            ve1Var.setText(gl.T2(sc6.Y(2131753722, "BackgroundToChats", sc6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                            m49Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == pdc.h(i9).n) {
                                            ve1Var.setText(gl.T2(sc6.L0(2131753720)));
                                            m49Var.e(R.raw.saved_messages, 30, 30);
                                        } else {
                                            if (fg3.y(longValue)) {
                                                ve1Var.setText(gl.T2(sc6.Y(2131753721, "BackgroundToGroup", ce7.s1(i9).M0(Long.valueOf(-longValue)).title)));
                                            } else {
                                                ve1Var.setText(gl.T2(sc6.Y(2131753719, "BackgroundToUser", cec.j(ce7.s1(i9).X1(l)))));
                                            }
                                            m49Var.e(R.raw.forward, 30, 30);
                                        }
                                        this.H = 3000L;
                                    }
                                }
                                j = j4;
                                i3 = 8;
                                z = false;
                                textView3.setVisibility(i3);
                                nrb.X(textView, pqb.xj, kqbVar);
                                linearLayout.setVisibility(i3);
                                layoutParams.leftMargin = gl.M(58.0f);
                                layoutParams.rightMargin = gl.M(8.0f);
                                m49Var.setProgress(0.0f);
                                m49Var.d();
                                if (j > 0) {
                                    m49Var.postDelayed(new l1c(this, (byte) 9), j);
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((Object) ve1Var.getText());
                                if (textView3.getVisibility() == 0) {
                                }
                                sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                gl.h2(sb2.toString());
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
                            nrb.X(textView, pqb.xj, kqbVar);
                            linearLayout.setVisibility(i3);
                            layoutParams.leftMargin = gl.M(58.0f);
                            layoutParams.rightMargin = gl.M(8.0f);
                            m49Var.setProgress(0.0f);
                            m49Var.d();
                            if (j > 0) {
                            }
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append((Object) ve1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            gl.h2(sb22.toString());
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
                        nrb.X(textView, pqb.xj, kqbVar);
                        linearLayout.setVisibility(i3);
                        layoutParams.leftMargin = gl.M(58.0f);
                        layoutParams.rightMargin = gl.M(8.0f);
                        m49Var.setProgress(0.0f);
                        m49Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb222 = new StringBuilder();
                        sb222.append((Object) ve1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        gl.h2(sb222.toString());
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
                nrb.X(textView, pqb.xj, kqbVar);
                linearLayout.setVisibility(i3);
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.rightMargin = gl.M(8.0f);
                m49Var.setProgress(0.0f);
                m49Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) ve1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                gl.h2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i14 == 24 || i14 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                TLRPC.User user5 = (TLRPC.User) obj2;
                imageView.setVisibility(8);
                m49Var.setVisibility(0);
                if (intValue4 != 0) {
                    ve1Var.setTypeface(gl.o());
                    ve1Var.setTextSize(1, 14.0f);
                    m49Var.a.clear();
                    int i17 = pqb.yj;
                    i(i17, "BODY", false);
                    i(i17, "Wibe Big", false);
                    i(i17, "Wibe Big 3", false);
                    i(i17, "Wibe Small", false);
                    ve1Var.setText(sc6.L0(2131746335));
                    m49Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (user5 != null) {
                        textView3.setText(sc6.Y(2131746333, "ProximityAlertSetInfoUser", cec.j(user5), sc6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(sc6.Y(2131746334, "ProximityAlertSetInfoGroup2", sc6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = gl.M(6.0f);
                } else {
                    ve1Var.setTypeface(Typeface.DEFAULT);
                    ve1Var.setTextSize(1, 15.0f);
                    m49Var.a.clear();
                    int i18 = pqb.yj;
                    i(i18, "Body Main", false);
                    i(i18, "Body Top", false);
                    i(i18, "Line", false);
                    i(i18, "Curve Big", false);
                    i(i18, "Curve Small", false);
                    layoutParams.topMargin = gl.M(14.0f);
                    ve1Var.setText(sc6.L0(2131746336));
                    m49Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    nrb.X(textView2, pqb.xj, kqbVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = gl.M(58.0f);
                m49Var.setProgress(0.0f);
                m49Var.d();
            } else if (i14 == 11) {
                ve1Var.setText(sc6.L0(2131753871));
                m49Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.topMargin = gl.M(6.0f);
                textView3.setText(((TLRPC.TL_authorization) obj).app_name);
                textView3.setVisibility(0);
                ve1Var.setTextSize(1, 14.0f);
                ve1Var.setTypeface(gl.o());
                nrb.X(textView2, pqb.p7, kqbVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                m49Var.setVisibility(0);
                m49Var.setProgress(0.0f);
                m49Var.d();
            } else if (i14 == 15) {
                this.H = 10000L;
                textView2.setText(sc6.L0(2131747536));
                ve1Var.setText(sc6.L0(2131750759));
                m49Var.e(R.raw.filter_new, 36, 36);
                int M3 = gl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = gl.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L05 = sc6.L0(2131750760);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L05);
                int indexOf2 = L05.indexOf(42);
                int lastIndexOf2 = L05.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new xac("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                m49Var.setVisibility(0);
                m49Var.setProgress(0.0f);
                m49Var.d();
            } else if (i14 == 16 || i14 == 17) {
                this.H = 4000L;
                ve1Var.setTextSize(1, 14.0f);
                ve1Var.setGravity(16);
                ve1Var.setMinHeight(gl.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    ve1Var.setText(gl.T2(sc6.L0(2131751407)));
                    m49Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        ve1Var.setText(gl.T2(sc6.L0(2131751635)));
                    } else {
                        String K0 = sc6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            ve1Var.setText(yv3.l(sc6.Y(2131751408, "DiceEmojiInfo", str3), ve1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            ve1Var.setText(yv3.l(K0, ve1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    m49Var.setImageDrawable(yv3.g(str3));
                    m49Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = gl.M(14.0f);
                    layoutParams.bottomMargin = gl.M(14.0f);
                    layoutParams2.leftMargin = gl.M(14.0f);
                    layoutParams2.width = gl.M(26.0f);
                    layoutParams2.height = gl.M(26.0f);
                }
                textView2.setText(sc6.L0(2131745347));
                if (this.L == 16) {
                    M = gl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                    textView2.setVisibility(0);
                    nrb.X(textView2, pqb.xj, kqbVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    M = gl.M(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.rightMargin = M;
                layoutParams.topMargin = gl.M(6.0f);
                layoutParams.bottomMargin = gl.M(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                m49Var.setVisibility(0);
            } else if (i14 == 18) {
                this.H = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                ve1Var.setTextSize(1, 14.0f);
                ve1Var.setGravity(16);
                ve1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.rightMargin = gl.M(8.0f);
                layoutParams.topMargin = gl.M(6.0f);
                layoutParams.bottomMargin = gl.M(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int M4 = gl.M(8.0f);
                layoutParams2.bottomMargin = M4;
                layoutParams2.topMargin = M4;
                m49Var.setVisibility(0);
                m49Var.e(R.raw.chats_infotip, 36, 36);
                m49Var.setProgress(0.0f);
                m49Var.d();
                ve1Var.setMovementMethod(new cl((byte) 0));
            } else if (i14 == 12) {
                ve1Var.setText(sc6.L0(2131751967));
                m49Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.rightMargin = gl.M(48.0f);
                layoutParams.topMargin = gl.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = gl.M(48.0f);
                String L06 = sc6.L0(2131751966);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L06);
                int indexOf3 = L06.indexOf(42);
                int lastIndexOf3 = L06.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new xac("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                m49Var.setVisibility(0);
            } else if (i14 == 84) {
                ve1Var.setVisibility(0);
                ve1Var.setTextSize(1, 15.0f);
                ve1Var.setTypeface(Typeface.DEFAULT);
                ve1Var.setText(gl.T2(sc6.L0(2131743502)));
                m49Var.setVisibility(0);
                m49Var.e(R.raw.voice_to_text, 36, 36);
                m49Var.setProgress(0.0f);
                m49Var.d();
                textView2.setText(sc6.L0(2131746754));
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.rightMargin = gl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                int M5 = gl.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                de0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i14 == 85) {
                ve1Var.setVisibility(0);
                ve1Var.setTextSize(1, 15.0f);
                ve1Var.setTypeface(gl.o());
                ve1Var.setText(sc6.L0(2131743951));
                m49Var.setVisibility(0);
                m49Var.e(R.raw.hint_swipe_reply, 64, 64);
                m49Var.setProgress(0.0f);
                m49Var.d();
                textView3.setVisibility(0);
                textView3.setText(sc6.L0(2131743950));
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.rightMargin = gl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.topMargin = gl.M(6.0f);
                layoutParams.height = -2;
                de0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i14 == 90 || i14 == 91 || i14 == 92 || i14 == 93 || i14 == 94) {
                switch (i14) {
                    case ep7.a1 /* 90 */:
                        ve1Var.setText(sc6.G((int) on0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case ep7.b1 /* 91 */:
                        ve1Var.setText(sc6.L0(2131753257));
                        break;
                    case ep7.c1 /* 92 */:
                        ve1Var.setText(sc6.G((int) on0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case ep7.d1 /* 93 */:
                        ve1Var.setText(gl.T2(sc6.G(on0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case ep7.e1 /* 94 */:
                        ve1Var.setText(sc6.L0(2131753318));
                        break;
                }
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.rightMargin = gl.M(8.0f);
                ve1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                ve1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                m49Var.setVisibility(0);
                m49Var.e(R.raw.chats_infotip, 36, 36);
                m49Var.setProgress(0.0f);
                m49Var.d();
            } else {
                int i19 = 2;
                if (i14 != 2) {
                    if (i14 == 4) {
                        i19 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = gl.M(58.0f);
                        rp6 rp6Var = (rp6) obj;
                        ve1Var.setText(sc6.L0(rp6Var.b ? 2131753939 : 2131753944));
                        linearLayout.setVisibility(0);
                        ve1Var.setTextSize(1, 15.0f);
                        ve1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        de0Var.setVisibility(0);
                        de0Var.setRoundRadius(gl.M(2.0f));
                        String str4 = rp6Var.c;
                        if (str4 != null) {
                            de0Var.p(str4, null, pqb.R4);
                        } else if (rp6Var.I != null) {
                            de0Var.s(rp6Var.J, rp6Var.K, true);
                            boolean z3 = rp6Var.b;
                            int i20 = rp6Var.C;
                            if (z3) {
                                StringBuilder m = ck9.m(i20, "vthumb://", ":");
                                m.append(rp6Var.I);
                                de0Var.p(m.toString(), null, pqb.R4);
                            } else {
                                StringBuilder m2 = ck9.m(i20, "thumb://", ":");
                                m2.append(rp6Var.I);
                                de0Var.p(m2.toString(), null, pqb.R4);
                            }
                        } else {
                            de0Var.setImageDrawable(pqb.R4);
                        }
                    } else {
                        layoutParams.leftMargin = gl.M(45.0f);
                        layoutParams.topMargin = gl.M(13.0f);
                        layoutParams.rightMargin = 0;
                        ve1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        ve1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        m49Var.setVisibility(8);
                        int i21 = this.L;
                        if (i21 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = gl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                                layoutParams.leftMargin = gl.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = gl.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = gl.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                ve1Var.setText(sc6.Y(2131750615, "FolderLinkDeletedTitle", str5));
                                ve1Var.setTypeface(gl.o());
                                textView3.setVisibility(0);
                                textView3.setText(sc6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                ve1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                ve1Var.setText(gl.T2(sc6.Y(2131750619, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i21 == 81 || i21 == 0 || i21 == 26) {
                            ve1Var.setText(sc6.L0(2131749039));
                        } else if (i21 == 27) {
                            ve1Var.setText(sc6.L0(2131752137));
                        } else if (i21 == 95) {
                            if (fg3.y(longValue)) {
                                TLRPC.Chat M04 = ce7.s1(i9).M0(Long.valueOf(-longValue));
                                if (fd2.p0(M04)) {
                                    ve1Var.setText(sc6.L0(2131748095));
                                } else if (!fd2.T(M04) || M04.megagroup) {
                                    ve1Var.setText(sc6.L0(2131749176));
                                } else {
                                    ve1Var.setText(sc6.L0(2131752352));
                                }
                            } else {
                                ve1Var.setText(sc6.L0(2131752199));
                            }
                        } else if (fg3.y(longValue)) {
                            TLRPC.Chat M05 = ce7.s1(i9).M0(Long.valueOf(-longValue));
                            if (fd2.p0(M05)) {
                                ve1Var.setText(sc6.L0(2131748095));
                            } else if (!fd2.T(M05) || M05.megagroup) {
                                ve1Var.setText(sc6.L0(2131749195));
                            } else {
                                ve1Var.setText(sc6.L0(2131752383));
                            }
                        } else {
                            ve1Var.setText(sc6.L0(2131752199));
                        }
                        if (this.L != 81) {
                            for (int i22 = 0; i22 < arrayList.size(); i22++) {
                                ce7 s1 = ce7.s1(i9);
                                long longValue2 = ((Long) arrayList.get(i22)).longValue();
                                int i23 = this.L;
                                s1.a(longValue2, i23 == 0 || i23 == 26);
                            }
                        }
                    }
                }
                if (i == i19) {
                    ve1Var.setText(sc6.L0(2131752203));
                } else {
                    ve1Var.setText(sc6.L0(2131752138));
                }
                layoutParams.leftMargin = gl.M(58.0f);
                layoutParams.topMargin = gl.M(13.0f);
                layoutParams.rightMargin = 0;
                ve1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                ve1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                m49Var.setVisibility(0);
                m49Var.e(R.raw.chats_archived, 36, 36);
                m49Var.setProgress(0.0f);
                m49Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) ve1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        gl.h2(sb22222.toString());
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
            float measuredHeight = (getMeasuredHeight() - this.i0) + this.e0 + gl.M(1.0f);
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
                    canvas.translate(rectF.centerX() - (this.K / 2), (gl.M(10.0f) * this.h0) + gl.M(17.2f));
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
                canvas.translate(rectF.centerX() - (this.K / 2), uv6.B(1.0f, this.h0, gl.M(10.0f), gl.M(17.2f)));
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
            setTranslationY(((this.i0 - this.e0) + gl.M(8.0f)) - this.Q);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            setTranslationY(((f - this.e0) + gl.M(8.0f)) - this.Q);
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

    @Override // hqb
    public final void updateColors() {
        kqb kqbVar;
        ArrayList arrayList = this.b0;
        try {
            if (this.a0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                kqbVar = this.W;
                if (i >= size) {
                    break;
                }
                int v0 = pqb.v0(((Integer) this.c0.get(i)).intValue(), kqbVar);
                m49 m49Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.d0.get(i)).booleanValue()) {
                    v0 |= -16777216;
                }
                m49Var.h(v0, str);
                i++;
            }
            Paint paint = this.F;
            int i2 = pqb.yj;
            paint.setColor(pqb.v0(i2, kqbVar));
            this.E.setColor(pqb.v0(i2, kqbVar));
            pqb.A1(pqb.v0(pqb.wj, kqbVar), this.V);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                pqb.F1(linearLayout.getBackground(), pqb.v0(pqb.xj, kqbVar) & 587202559, true);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(ftb ftbVar, Context context) {
        this(context, ftbVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
