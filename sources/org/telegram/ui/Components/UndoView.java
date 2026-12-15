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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements zxb {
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
    public final cyb W;
    public byte a;
    public boolean a0;
    public final gg1 b;
    public final ArrayList b0;
    public final TextView c;
    public final ArrayList c0;
    public final TextView d;
    public final ArrayList d0;
    public final ImageView e;
    public int e0;
    public final jb9 f;
    public StaticLayout f0;
    public StaticLayout g0;
    public final mf0 h;
    public float h0;
    public float i0;
    public final LinearLayout n;
    public int r;
    public final org.telegram.ui.ActionBar.e s;
    public Object w;
    public Object x;
    public final int y;

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, cyb cybVar) {
        super(context);
        this.a = (byte) 0;
        this.y = ilc.t0;
        this.L = -1;
        this.U = 1;
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = bm.M(8.0f);
        this.h0 = 1.0f;
        this.W = cybVar;
        this.s = eVar;
        this.S = z;
        gg1 gg1Var = new gg1(this, context, cybVar);
        this.b = gg1Var;
        gg1Var.setTextSize(1, 15.0f);
        int i = gyb.qj;
        izb.X(gg1Var, i, cybVar);
        int i2 = gyb.pj;
        izb.G(gg1Var, i2, cybVar);
        gg1Var.setMovementMethod(new njc(this));
        addView(gg1Var, l3f.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        izb.X(textView, i, cybVar);
        izb.G(textView, i2, cybVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new xl((byte) 0));
        addView(textView, l3f.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        jb9 jb9Var = new jb9(context);
        this.f = jb9Var;
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = gyb.oj;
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
        addView(jb9Var, l3f.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.h = mf0Var;
        mf0Var.setRoundRadius(bm.M(15.0f));
        addView(mf0Var, l3f.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(gyb.V(gyb.u0(i2, cybVar) & 587202559, bm.M(2.0f), bm.M(2.0f)));
        addView(linearLayout, l3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new ljc(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        izb.s(imageView, i2, cybVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, l3f.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        zu2.r(textView2, 1, 14.0f);
        ft8.y(textView2, i2, cybVar, null, 2131743443);
        linearLayout.addView(textView2, l3f.t(-2, -2, 19, 6, 4, 8, 4));
        this.G = new RectF(bm.M(15.0f), bm.M(15.0f), bm.M(33.0f), bm.M(33.0f));
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(gyb.u0(i, cybVar));
        TextPaint textPaint = new TextPaint(1);
        this.E = textPaint;
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        textPaint.setColor(gyb.u0(i, cybVar));
        setWillNotDraw(false);
        this.V = gyb.Y(bm.M(10.0f), gyb.u0(i3, cybVar));
        setOnTouchListener(new y52((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.oj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.L;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && oj7.s1(this.y).I0.isEmpty()) || (i = this.L) == 83 || i == 85) {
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
                    oj7 s1 = oj7.s1(this.y);
                    int i4 = this.L;
                    boolean z2 = i4 == 0 || i4 == 26;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) s1.T.f(longValue);
                    if (dialog != null) {
                        if (z2) {
                            s1.x0.l(longValue);
                        } else {
                            s1.w0.l(longValue);
                            if (!z) {
                                s1.y.add(dialog);
                                s1.i5(null);
                            }
                        }
                        if (!z) {
                            s1.getNotificationCenter().k(uv7.r, Boolean.TRUE);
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
            animatorSet.addListener(new kcb(this, (byte) 20));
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
        float measuredHeight = (getMeasuredHeight() - this.i0) + bm.M(9.0f);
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
        gyb.A1(-115203550, this.V);
        gg1 gg1Var = this.b;
        izb.q(gg1Var);
        int i3 = gyb.pj;
        cyb cybVar = this.W;
        izb.G(gg1Var, i3, cybVar);
        TextView textView = this.c;
        izb.q(textView);
        izb.G(textView, i3, cybVar);
        gg1Var.setTextColor(-1);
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
        jb9 jb9Var = this.f;
        jb9Var.h(-14540254, "info1");
        jb9Var.h(-14540254, "info2");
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
        int u0 = gyb.u0(i, this.W);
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
    /* JADX WARN: Removed duplicated region for block: B:45:0x173f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1761  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x1845  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x1723  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x179c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        gg1 gg1Var;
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
        if (!bm.F3() && ((i7 = this.L) == 52 || i7 == 56 || i7 == 57 || i7 == 58 || i7 == 59 || i7 == 60 || i7 == 80 || i7 == 33)) {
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
        String L02 = ki6.L0(2131743443);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        jb9 jb9Var = this.f;
        jb9Var.setPadding(0, 0, 0, 0);
        jb9Var.setScaleX(1.0f);
        jb9Var.setScaleY(1.0f);
        gg1 gg1Var2 = this.b;
        gg1Var2.setTextSize(1, 15.0f);
        mf0 mf0Var = this.h;
        mf0Var.setVisibility(8);
        gg1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = bm.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gg1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = bm.M(13.0f);
        layoutParams.bottomMargin = 0;
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) jb9Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = bm.M(3.0f);
        layoutParams2.width = bm.M(54.0f);
        layoutParams2.height = -2;
        gg1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new ljc(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new mjc((byte) 0));
            movementMethod = null;
        }
        gg1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i8 = this.y;
        int i9 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                V2 = ki6.L0(2131744916);
                CharSequence S2 = bm.S2(ki6.L0(2131744915), runnable);
                this.N = null;
                this.H = 4000L;
                L0 = S2;
                i4 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                V2 = ki6.L0(2131745862);
                L0 = ki6.Y(2131745847, "ReportSentInfo", new Object[0]);
                this.H = 4000L;
                i4 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    TLRPC.User user = (TLRPC.User) obj;
                    SpannableStringBuilder V22 = bf2.W((TLRPC.Chat) obj2) ? bm.V2(ki6.Y(2131743033, "VoipChannelInvitedUser", wlc.j(user))) : bm.V2(ki6.Y(2131742925, "VoipGroupInvitedUser", wlc.j(user)));
                    ad0 ad0Var = new ad0();
                    ad0Var.s(bm.M(12.0f));
                    ad0Var.q(user);
                    mf0Var.g(user, ad0Var);
                    mf0Var.setVisibility(0);
                    this.H = 3000L;
                    V2 = V22;
                } else if (i == 44) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) obj;
                        V2 = bf2.W(chat) ? bm.V2(ki6.Z(2131743004, wlc.j(user2))) : bm.V2(ki6.Z(2131742981, wlc.j(user2)));
                    } else if (obj instanceof TLRPC.Chat) {
                        boolean W = bf2.W(chat);
                        String str2 = ((TLRPC.Chat) obj).title;
                        V2 = W ? bm.V2(ki6.Z(2131743041, str2)) : bm.V2(ki6.Z(2131742998, str2));
                    } else {
                        V2 = "";
                    }
                    ad0 ad0Var2 = new ad0();
                    ad0Var2.s(bm.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    ad0Var2.o(tLObject);
                    mf0Var.g(tLObject, ad0Var2);
                    mf0Var.setVisibility(0);
                    this.H = 3000L;
                } else if (i == 37) {
                    ad0 ad0Var3 = new ad0();
                    ad0Var3.s(bm.M(12.0f));
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user3 = (TLRPC.User) obj;
                        ad0Var3.q(user3);
                        mf0Var.g(user3, ad0Var3);
                        str = by2.n(user3.first_name, user3.last_name);
                    } else {
                        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                        ad0Var3.p(chat2);
                        mf0Var.g(chat2, ad0Var3);
                        str = chat2.title;
                    }
                    if (bf2.W((TLRPC.Chat) obj2)) {
                        i5 = 0;
                        V2 = bm.V2(ki6.Y(2131743005, "VoipChannelUserChanged", str));
                    } else {
                        i5 = 0;
                        V2 = bm.V2(ki6.Y(2131742866, "VoipGroupUserChanged", str));
                    }
                    mf0Var.setVisibility(i5);
                    this.H = 3000L;
                } else {
                    if (i == 33) {
                        V2 = ki6.L0(2131742943);
                        this.H = 3000L;
                        gg1Var = gg1Var2;
                        i4 = R.raw.voip_invite;
                    } else {
                        byte b = 10;
                        if (i == 77) {
                            V2 = (CharSequence) obj;
                            this.H = 5000L;
                            if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                                gg1Var = gg1Var2;
                            } else {
                                setOnTouchListener(null);
                                gg1Var = gg1Var2;
                                gg1Var.setMovementMethod(null);
                                setOnClickListener(new msb(this, (TLRPC.Message) obj2, b));
                            }
                            i4 = R.raw.payment_success;
                        } else {
                            gg1Var = gg1Var2;
                            if (i == 30) {
                                V2 = bm.V2(ki6.Y(2131742868, "VoipGroupUserCantNowSpeak", obj instanceof TLRPC.User ? wlc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                this.H = 3000L;
                            } else if (i == 35) {
                                V2 = bm.V2(ki6.Y(2131742867, "VoipGroupUserCantNowSpeakForYou", obj instanceof TLRPC.User ? wlc.j((TLRPC.User) obj) : obj instanceof TLRPC.Chat ? ((TLRPC.Chat) obj).title : ""));
                                this.H = 3000L;
                            } else {
                                if (i == 31) {
                                    V2 = bm.V2(ki6.Y(2131742870, "VoipGroupUserCanNowSpeak", obj instanceof TLRPC.User ? wlc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                    this.H = 3000L;
                                } else if (i == 38) {
                                    V2 = obj instanceof TLRPC.Chat ? bm.V2(ki6.Y(2131742858, "VoipGroupYouCanNowSpeakIn", ((TLRPC.Chat) obj).title)) : bm.V2(ki6.L0(2131742859));
                                    this.H = 3000L;
                                    i4 = R.raw.voip_allow_talk;
                                } else if (i == 42) {
                                    V2 = bf2.W((TLRPC.Chat) obj) ? bm.V2(ki6.L0(2131743014)) : bm.V2(ki6.L0(2131742889));
                                    this.H = 3000L;
                                    i4 = R.raw.ic_mute;
                                } else if (i == 43) {
                                    V2 = bf2.W((TLRPC.Chat) obj) ? bm.V2(ki6.L0(2131743013)) : bm.V2(ki6.L0(2131742888));
                                    this.H = 3000L;
                                    i4 = R.raw.ic_unmute;
                                } else {
                                    int i10 = this.L;
                                    if (i10 == 39 || i10 == 100) {
                                        V2 = bm.V2(ki6.L0(i10 == 39 ? 2131742951 : 2131742862));
                                        this.H = 3000L;
                                        i4 = R.raw.voip_record_start;
                                    } else if (i10 == 40 || i10 == 101) {
                                        String L03 = ki6.L0(i10 == 40 ? 2131742952 : 2131742863);
                                        this.H = 4000L;
                                        gg1Var.setMovementMethod(new xl((byte) 0));
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                        int indexOf = L03.indexOf("**");
                                        int lastIndexOf = L03.lastIndexOf("**");
                                        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                            try {
                                                spannableStringBuilder.setSpan(new oic("tg://openmessage?user_id=" + ilc.h(i8).e()), indexOf, lastIndexOf - 2, 33);
                                            } catch (Exception e) {
                                                cg4.f(e);
                                            }
                                        }
                                        i4 = R.raw.voip_record_saved;
                                        V2 = spannableStringBuilder;
                                    } else if (i == 36) {
                                        V2 = bm.V2(ki6.Y(2131742869, "VoipGroupUserCanNowSpeakForYou", obj instanceof TLRPC.User ? wlc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                        this.H = 3000L;
                                    } else if (i == 32 || i == 102) {
                                        String j2 = obj instanceof TLRPC.User ? wlc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title;
                                        V2 = i == 102 ? bm.V2(ki6.Z(2131742978, j2)) : bm.V2(ki6.Z(2131742898, j2));
                                        this.H = 3000L;
                                        i4 = R.raw.ic_ban;
                                    } else if (i == 9 || i == 10) {
                                        TLRPC.User user4 = (TLRPC.User) obj;
                                        V2 = i == 9 ? bm.V2(ki6.Y(2131751254, "EditAdminTransferChannelToast", wlc.j(user4))) : bm.V2(ki6.Y(2131751253, "EditAdminTransferGroupToast", wlc.j(user4)));
                                        i4 = R.raw.contact_check;
                                    } else {
                                        if (i == 8) {
                                            V2 = ki6.Y(2131747476, "NowInContacts", wlc.j((TLRPC.User) obj));
                                        } else if (i == 87) {
                                            V2 = ki6.Z(2131746252, new Object[0]);
                                        } else if (i == 22) {
                                            if (si3.D(longValue)) {
                                                V2 = obj == null ? ki6.L0(2131748428) : ki6.L0(2131748427);
                                            } else {
                                                TLRPC.Chat M0 = oj7.s1(ilc.t0).M0(Long.valueOf(-longValue));
                                                V2 = (!bf2.T(M0) || M0.megagroup) ? obj == null ? ki6.L0(2131748430) : ki6.L0(2131748429) : obj == null ? ki6.L0(2131748432) : ki6.L0(2131748431);
                                            }
                                        } else if (i == 23) {
                                            V2 = ki6.L0(2131752154);
                                        } else {
                                            if (i == 6) {
                                                V2 = ki6.L0(2131754154);
                                                L0 = ki6.L0(2131754153);
                                                i4 = R.raw.chats_swipearchive;
                                                i9 = 48;
                                            } else {
                                                if (i10 == 13) {
                                                    V2 = ki6.L0(2131746086);
                                                    L0 = ki6.L0(2131746085);
                                                    i4 = R.raw.wallet_congrats;
                                                } else {
                                                    if (i10 != 14) {
                                                        if (i == 7) {
                                                            V2 = ki6.L0(2131754137);
                                                            if (oj7.s1(i8).I0.isEmpty()) {
                                                                L0 = ki6.L0(2131754136);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        } else if (i == 20 || i == 21) {
                                                            ti7 ti7Var = (ti7) obj2;
                                                            Spannable E5 = db7.E5(ry3.l(ti7Var.b, gg1Var.getPaint().getFontMetricsInt(), false), ti7Var.c, gg1Var.getPaint().getFontMetricsInt(), false);
                                                            this.a = ti7Var.n ? (byte) 26 : (byte) 0;
                                                            if (longValue != 0) {
                                                                if (si3.B(longValue)) {
                                                                    longValue = oj7.s1(i8).a1(Integer.valueOf(si3.h(longValue))).user_id;
                                                                }
                                                                if (si3.D(longValue)) {
                                                                    TLRPC.User X1 = oj7.s1(i8).X1(Long.valueOf(longValue));
                                                                    String j3 = wlc.j(X1);
                                                                    if (wlc.D(X1)) {
                                                                        j3 = ki6.L0(2131745541);
                                                                    } else if (wlc.B(X1)) {
                                                                        j3 = ki6.L0(2131745906);
                                                                    }
                                                                    U22 = i == 20 ? bm.U2(ki6.U(2131750652, j3, E5)) : bm.U2(ki6.U(2131750651, j3, E5));
                                                                } else {
                                                                    TLRPC.Chat M02 = oj7.s1(i8).M0(Long.valueOf(-longValue));
                                                                    U22 = i == 20 ? bm.U2(ki6.U(2131750758, M02.title, E5)) : bm.U2(ki6.U(2131750757, M02.title, E5));
                                                                }
                                                                U2 = U22;
                                                            } else {
                                                                U2 = i == 20 ? bm.U2(ki6.U(2131750754, ki6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), E5)) : bm.U2(ki6.U(2131750753, ki6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), E5));
                                                            }
                                                            i4 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                            V2 = U2;
                                                        } else if (i == 19) {
                                                            V2 = this.T;
                                                            i4 = R.raw.ic_delete;
                                                        } else if (i == 82) {
                                                            V2 = ki6.L0(((wu6) obj).b ? 2131753939 : 2131753944);
                                                            i4 = 0;
                                                        } else if (i == 78 || i == 79) {
                                                            int intValue = ((Integer) obj).intValue();
                                                            V2 = i == 78 ? ki6.G(intValue, "PinnedDialogsCount", new Object[0]) : ki6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                            i4 = this.L == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                            if (obj2 instanceof Integer) {
                                                                this.H = ((Integer) obj2).intValue();
                                                            }
                                                        } else {
                                                            V2 = i == 3 ? ki6.L0(2131752205) : ki6.L0(2131752140);
                                                            if (oj7.s1(i8).I0.isEmpty()) {
                                                                L0 = ki6.L0(2131752204);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append((Object) gg1Var.getText());
                                                        sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                        bm.j2(sb.toString());
                                                        if (!e()) {
                                                            int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                            if (measuredWidth == 0) {
                                                                measuredWidth = bm.q.x;
                                                            }
                                                            measureChildWithMargins(textView3, ft8.f(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                            this.r = bm.M(37.0f) + textView3.getMeasuredHeight();
                                                        } else if (c()) {
                                                            this.r = bm.M(52.0f);
                                                        } else if (getParent() instanceof ViewGroup) {
                                                            ViewGroup viewGroup = (ViewGroup) getParent();
                                                            int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                            if (measuredWidth2 <= 0) {
                                                                measuredWidth2 = bm.q.x;
                                                            }
                                                            View view = gg1Var;
                                                            measureChildWithMargins(view, ft8.f(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                            int measuredHeight = view.getMeasuredHeight();
                                                            int i11 = this.L;
                                                            int M2 = bm.M((i11 == 16 || i11 == 17 || i11 == 18 || i11 == 84 || i11 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                            this.r = M2;
                                                            int i12 = this.L;
                                                            if (i12 == 18) {
                                                                this.r = Math.max(M2, bm.M(52.0f));
                                                            } else if (i12 == 25) {
                                                                this.r = Math.max(M2, bm.M(50.0f));
                                                            } else if (z) {
                                                                this.r = M2 - bm.M(8.0f);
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
                                                    V2 = ki6.L0(2131746084);
                                                    L0 = ki6.L0(2131746083);
                                                    i4 = R.raw.wallet_science;
                                                }
                                                i9 = 44;
                                            }
                                            gg1Var.setText(V2);
                                            if (i4 == 0) {
                                                jb9Var.e(i4, i9, i9);
                                                gb9 animatedDrawable = jb9Var.getAnimatedDrawable();
                                                animatedDrawable.h = false;
                                                animatedDrawable.L(animatedDrawable.o());
                                                jb9Var.setVisibility(0);
                                                jb9Var.setProgress(0.0f);
                                                jb9Var.d();
                                            } else {
                                                jb9Var.setVisibility(8);
                                            }
                                            if (L0 == null) {
                                                layoutParams.leftMargin = bm.M(58.0f);
                                                layoutParams.topMargin = bm.M(6.0f);
                                                layoutParams.rightMargin = bm.M(8.0f);
                                                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = bm.M(8.0f);
                                                textView3.setText(L0);
                                                textView3.setVisibility(0);
                                                gg1Var.setTextSize(1, 14.0f);
                                                gg1Var.setTypeface(bm.o());
                                                i6 = 8;
                                            } else {
                                                layoutParams.leftMargin = bm.M(58.0f);
                                                layoutParams.topMargin = bm.M(13.0f);
                                                layoutParams.rightMargin = bm.M(8.0f);
                                                i6 = 8;
                                                textView3.setVisibility(8);
                                                gg1Var.setTextSize(1, 15.0f);
                                                gg1Var.setTypeface(Typeface.DEFAULT);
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
                    gg1Var.setText(V2);
                    if (i4 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i6);
                }
                gg1Var = gg1Var2;
                i4 = 0;
                L0 = null;
                gg1Var.setText(V2);
                if (i4 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i6);
            }
            gg1Var = gg1Var2;
            gg1Var.setText(V2);
            if (i4 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i6);
        } else {
            gg1Var = gg1Var2;
            int i13 = this.L;
            cyb cybVar = this.W;
            if (i13 == 45 || i13 == 46 || i13 == 47 || i13 == 52 || i13 == 53 || i13 == 54 || i13 == 55 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 71 || i13 == 70 || i13 == 75 || i13 == 76 || i13 == 41 || i13 == 78 || i13 == 79 || i13 == 61 || i13 == 80) {
                imageView.setVisibility(8);
                jb9Var.setVisibility(0);
                gg1Var.setTypeface(Typeface.DEFAULT);
                int i14 = this.L;
                long j4 = -1;
                if (i14 == 76) {
                    gg1Var.setText(ki6.L0(2131752856));
                    jb9Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = bm.M(9.0f);
                    gg1Var.setTextSize(1, 14.0f);
                    textView = textView2;
                    z = true;
                } else {
                    z = true;
                    if (i14 == 75) {
                        gg1Var.setText(ki6.L0(2131749297));
                        jb9Var.e(R.raw.chats_infotip, 36, 36);
                        layoutParams.topMargin = bm.M(9.0f);
                        gg1Var.setTextSize(1, 14.0f);
                    } else {
                        if (i == 70) {
                            int intValue2 = ((Integer) obj2).intValue();
                            textView3.setSingleLine(false);
                            gg1Var.setText(ki6.Y(2131753840, "AutoDeleteHintOnText", ki6.c0(intValue2)));
                            jb9Var.e(R.raw.fire_on, 36, 36);
                            layoutParams.topMargin = bm.M(9.0f);
                            this.H = 4000L;
                            jb9Var.setPadding(0, 0, 0, bm.M(3.0f));
                        } else {
                            if (i14 == 71) {
                                gg1Var.setText(ki6.L0(2131753841));
                                jb9Var.e(R.raw.fire_off, 36, 36);
                                gg1Var.setTextSize(1, 14.0f);
                                this.H = 3000L;
                                jb9Var.setPadding(0, 0, 0, bm.M(4.0f));
                            } else if (i14 == 45) {
                                gg1Var.setText(ki6.L0(2131748965));
                                jb9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = bm.M(9.0f);
                                z = true;
                                gg1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 46) {
                                gg1Var.setText(ki6.L0(2131748964));
                                jb9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = bm.M(9.0f);
                                gg1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 47) {
                                gg1Var.setText(ki6.L0(2131748942));
                                jb9Var.e(R.raw.imported, 36, 36);
                                jb9Var.setPadding(0, 0, 0, bm.M(5.0f));
                                layoutParams.topMargin = bm.M(9.0f);
                                gg1Var.setTextSize(1, 14.0f);
                            } else {
                                if (i14 == 52 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 80) {
                                    textView = textView2;
                                    if (!bm.F3()) {
                                        return;
                                    }
                                    int i15 = this.L;
                                    if (i15 == 80) {
                                        gg1Var.setText(ki6.L0(2131751162));
                                    } else if (i15 == 60) {
                                        gg1Var.setText(ki6.L0(2131746937));
                                    } else if (i15 == 56) {
                                        gg1Var.setText(ki6.L0(2131743223));
                                    } else if (i15 == 57) {
                                        gg1Var.setText(ki6.L0(2131749083));
                                    } else if (i15 == 52) {
                                        gg1Var.setText(ki6.L0(2131748307));
                                    } else if (i15 == 59) {
                                        gg1Var.setText(ki6.L0(2131748639));
                                        i2 = R.raw.voip_invite;
                                        jb9Var.e(i2, 30, 30);
                                        this.H = 3000L;
                                        gg1Var.setTextSize(1, 15.0f);
                                    } else {
                                        gg1Var.setText(ki6.L0(2131743750));
                                    }
                                    i2 = R.raw.copy;
                                    jb9Var.e(i2, 30, 30);
                                    this.H = 3000L;
                                    gg1Var.setTextSize(1, 15.0f);
                                } else if (i14 == 54) {
                                    gg1Var.setText(ki6.L0(2131752302));
                                    jb9Var.e(R.raw.silent_unmute, 30, 30);
                                    this.H = 3000L;
                                    gg1Var.setTextSize(1, 15.0f);
                                } else {
                                    textView = textView2;
                                    if (i14 == 55) {
                                        gg1Var.setText(ki6.L0(2131752303));
                                        jb9Var.e(R.raw.silent_mute, 30, 30);
                                        this.H = 3000L;
                                        gg1Var.setTextSize(1, 15.0f);
                                    } else if (i14 == 41) {
                                        if (obj2 != null) {
                                            gg1Var.setText(bm.V2(ki6.Y(2131748908, "InvLinkToChats", ki6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        } else if (longValue == ilc.h(i8).n) {
                                            gg1Var.setText(bm.V2(ki6.L0(2131748906)));
                                        } else if (si3.y(longValue)) {
                                            gg1Var.setText(bm.V2(ki6.Y(2131748907, "InvLinkToGroup", oj7.s1(i8).M0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            gg1Var.setText(bm.V2(ki6.Y(2131748905, "InvLinkToUser", wlc.j(oj7.s1(i8).X1(l)))));
                                        }
                                        jb9Var.e(R.raw.contact_check, 36, 36);
                                        this.H = 3000L;
                                    } else if (i14 == 53) {
                                        Integer num = (Integer) obj;
                                        if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                            int intValue3 = ((Integer) obj2).intValue();
                                            if (num.intValue() == 1) {
                                                gg1Var.setText(bm.V2(ki6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                            } else {
                                                gg1Var.setText(bm.V2(ki6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                            }
                                            jb9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == ilc.h(i8).n) {
                                            if (num.intValue() == 1) {
                                                gg1Var = gg1Var;
                                                gg1Var.setText(bm.S2(ki6.L0(2131750449), new vc((byte) 15)));
                                            } else {
                                                gg1Var = gg1Var;
                                                gg1Var.setText(bm.S2(ki6.L0(2131750442), new vc((byte) 15)));
                                            }
                                            jb9Var.e(R.raw.saved_messages, 30, 30);
                                            this.H = 3000L;
                                        } else {
                                            gg1Var = gg1Var;
                                            if (si3.y(longValue)) {
                                                TLRPC.Chat M03 = oj7.s1(i8).M0(Long.valueOf(-longValue));
                                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                                String i16 = bf2.p0(M03) ? ps4.i(i8, M03, false) : null;
                                                if (num.intValue() == 1) {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                    }
                                                    gg1Var.setText(bm.V2(ki6.Y(2131750453, "FwdMessageToGroup", i16)));
                                                } else {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                    }
                                                    gg1Var.setText(bm.V2(ki6.Y(2131750446, "FwdMessagesToGroup", i16)));
                                                }
                                            } else {
                                                TLRPC.User X12 = oj7.s1(i8).X1(l);
                                                if (num.intValue() == 1) {
                                                    gg1Var.setText(bm.V2(ki6.Y(2131750448, "FwdMessageToUser", wlc.j(X12))));
                                                } else {
                                                    gg1Var.setText(bm.V2(ki6.Y(2131750441, "FwdMessagesToUser", wlc.j(X12))));
                                                }
                                            }
                                            jb9Var.e(R.raw.forward, 30, 30);
                                        }
                                        j4 = 300;
                                        this.H = 3000L;
                                    } else if (i14 == 61) {
                                        if (obj2 != null) {
                                            gg1Var.setText(bm.V2(ki6.Y(2131753723, "BackgroundToChats", ki6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                            jb9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == ilc.h(i8).n) {
                                            gg1Var.setText(bm.V2(ki6.L0(2131753721)));
                                            jb9Var.e(R.raw.saved_messages, 30, 30);
                                        } else {
                                            if (si3.y(longValue)) {
                                                gg1Var.setText(bm.V2(ki6.Y(2131753722, "BackgroundToGroup", oj7.s1(i8).M0(Long.valueOf(-longValue)).title)));
                                            } else {
                                                gg1Var.setText(bm.V2(ki6.Y(2131753720, "BackgroundToUser", wlc.j(oj7.s1(i8).X1(l)))));
                                            }
                                            jb9Var.e(R.raw.forward, 30, 30);
                                        }
                                        this.H = 3000L;
                                    }
                                }
                                j = j4;
                                i3 = 8;
                                z = false;
                                textView3.setVisibility(i3);
                                izb.X(textView, gyb.pj, cybVar);
                                linearLayout.setVisibility(i3);
                                layoutParams.leftMargin = bm.M(58.0f);
                                layoutParams.rightMargin = bm.M(8.0f);
                                jb9Var.setProgress(0.0f);
                                jb9Var.d();
                                if (j > 0) {
                                    jb9Var.postDelayed(new wrb(this, (byte) 27), j);
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((Object) gg1Var.getText());
                                if (textView3.getVisibility() == 0) {
                                }
                                sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                bm.j2(sb2.toString());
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
                            izb.X(textView, gyb.pj, cybVar);
                            linearLayout.setVisibility(i3);
                            layoutParams.leftMargin = bm.M(58.0f);
                            layoutParams.rightMargin = bm.M(8.0f);
                            jb9Var.setProgress(0.0f);
                            jb9Var.d();
                            if (j > 0) {
                            }
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append((Object) gg1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            bm.j2(sb22.toString());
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
                        izb.X(textView, gyb.pj, cybVar);
                        linearLayout.setVisibility(i3);
                        layoutParams.leftMargin = bm.M(58.0f);
                        layoutParams.rightMargin = bm.M(8.0f);
                        jb9Var.setProgress(0.0f);
                        jb9Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb222 = new StringBuilder();
                        sb222.append((Object) gg1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        bm.j2(sb222.toString());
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
                izb.X(textView, gyb.pj, cybVar);
                linearLayout.setVisibility(i3);
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(8.0f);
                jb9Var.setProgress(0.0f);
                jb9Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) gg1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                bm.j2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i13 == 24 || i13 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                TLRPC.User user5 = (TLRPC.User) obj2;
                imageView.setVisibility(8);
                jb9Var.setVisibility(0);
                if (intValue4 != 0) {
                    gg1Var.setTypeface(bm.o());
                    gg1Var.setTextSize(1, 14.0f);
                    jb9Var.a.clear();
                    int i17 = gyb.qj;
                    i(i17, "BODY", false);
                    i(i17, "Wibe Big", false);
                    i(i17, "Wibe Big 3", false);
                    i(i17, "Wibe Small", false);
                    gg1Var.setText(ki6.L0(2131746258));
                    jb9Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (user5 != null) {
                        textView3.setText(ki6.Y(2131746256, "ProximityAlertSetInfoUser", wlc.j(user5), ki6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(ki6.Y(2131746257, "ProximityAlertSetInfoGroup2", ki6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = bm.M(6.0f);
                } else {
                    gg1Var.setTypeface(Typeface.DEFAULT);
                    gg1Var.setTextSize(1, 15.0f);
                    jb9Var.a.clear();
                    int i18 = gyb.qj;
                    i(i18, "Body Main", false);
                    i(i18, "Body Top", false);
                    i(i18, "Line", false);
                    i(i18, "Curve Big", false);
                    i(i18, "Curve Small", false);
                    layoutParams.topMargin = bm.M(14.0f);
                    gg1Var.setText(ki6.L0(2131746259));
                    jb9Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    izb.X(textView2, gyb.pj, cybVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = bm.M(58.0f);
                jb9Var.setProgress(0.0f);
                jb9Var.d();
            } else if (i13 == 11) {
                gg1Var.setText(ki6.L0(2131753872));
                jb9Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.topMargin = bm.M(6.0f);
                textView3.setText(((TLRPC.TL_authorization) obj).app_name);
                textView3.setVisibility(0);
                gg1Var.setTextSize(1, 14.0f);
                gg1Var.setTypeface(bm.o());
                izb.X(textView2, gyb.j7, cybVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                jb9Var.setVisibility(0);
                jb9Var.setProgress(0.0f);
                jb9Var.d();
            } else if (i13 == 15) {
                this.H = 10000L;
                textView2.setText(ki6.L0(2131747459));
                gg1Var.setText(ki6.L0(2131750761));
                jb9Var.e(R.raw.filter_new, 36, 36);
                int M3 = bm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = bm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L04 = ki6.L0(2131750762);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new oic("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                jb9Var.setVisibility(0);
                jb9Var.setProgress(0.0f);
                jb9Var.d();
            } else if (i13 == 16 || i13 == 17) {
                this.H = 4000L;
                gg1Var.setTextSize(1, 14.0f);
                gg1Var.setGravity(16);
                gg1Var.setMinHeight(bm.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    gg1Var.setText(bm.V2(ki6.L0(2131751409)));
                    jb9Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        gg1Var.setText(bm.V2(ki6.L0(2131751637)));
                    } else {
                        String K0 = ki6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            gg1Var.setText(ry3.l(ki6.Y(2131751410, "DiceEmojiInfo", str3), gg1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            gg1Var.setText(ry3.l(K0, gg1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    jb9Var.setImageDrawable(ry3.g(str3));
                    jb9Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = bm.M(14.0f);
                    layoutParams.bottomMargin = bm.M(14.0f);
                    layoutParams2.leftMargin = bm.M(14.0f);
                    layoutParams2.width = bm.M(26.0f);
                    layoutParams2.height = bm.M(26.0f);
                }
                textView2.setText(ki6.L0(2131745261));
                if (this.L == 16) {
                    M = bm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                    textView2.setVisibility(0);
                    izb.X(textView2, gyb.pj, cybVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    M = bm.M(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = M;
                layoutParams.topMargin = bm.M(6.0f);
                layoutParams.bottomMargin = bm.M(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                jb9Var.setVisibility(0);
            } else if (i13 == 18) {
                this.H = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                gg1Var.setTextSize(1, 14.0f);
                gg1Var.setGravity(16);
                gg1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(8.0f);
                layoutParams.topMargin = bm.M(6.0f);
                layoutParams.bottomMargin = bm.M(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int M4 = bm.M(8.0f);
                layoutParams2.bottomMargin = M4;
                layoutParams2.topMargin = M4;
                jb9Var.setVisibility(0);
                jb9Var.e(R.raw.chats_infotip, 36, 36);
                jb9Var.setProgress(0.0f);
                jb9Var.d();
                gg1Var.setMovementMethod(new xl((byte) 0));
            } else if (i13 == 12) {
                gg1Var.setText(ki6.L0(2131751969));
                jb9Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(48.0f);
                layoutParams.topMargin = bm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = bm.M(48.0f);
                String L05 = ki6.L0(2131751968);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new oic("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                jb9Var.setVisibility(0);
            } else if (i13 == 84) {
                gg1Var.setVisibility(0);
                gg1Var.setTextSize(1, 15.0f);
                gg1Var.setTypeface(Typeface.DEFAULT);
                gg1Var.setText(bm.V2(ki6.L0(2131743413)));
                jb9Var.setVisibility(0);
                jb9Var.e(R.raw.voice_to_text, 36, 36);
                jb9Var.setProgress(0.0f);
                jb9Var.d();
                textView2.setText(ki6.L0(2131746677));
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                int M5 = bm.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                mf0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i13 == 85) {
                gg1Var.setVisibility(0);
                gg1Var.setTextSize(1, 15.0f);
                gg1Var.setTypeface(bm.o());
                gg1Var.setText(ki6.L0(2131743862));
                jb9Var.setVisibility(0);
                jb9Var.e(R.raw.hint_swipe_reply, 64, 64);
                jb9Var.setProgress(0.0f);
                jb9Var.d();
                textView3.setVisibility(0);
                textView3.setText(ki6.L0(2131743861));
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.topMargin = bm.M(6.0f);
                layoutParams.height = -2;
                mf0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i13 == 90 || i13 == 91 || i13 == 92 || i13 == 93 || i13 == 94) {
                switch (i13) {
                    case uv7.a1 /* 90 */:
                        gg1Var.setText(ki6.G((int) xo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case uv7.b1 /* 91 */:
                        gg1Var.setText(ki6.L0(2131753259));
                        break;
                    case uv7.c1 /* 92 */:
                        gg1Var.setText(ki6.G((int) xo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case uv7.d1 /* 93 */:
                        gg1Var.setText(bm.V2(ki6.G(xo0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case uv7.e1 /* 94 */:
                        gg1Var.setText(ki6.L0(2131753320));
                        break;
                }
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(8.0f);
                gg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                gg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                jb9Var.setVisibility(0);
                jb9Var.e(R.raw.chats_infotip, 36, 36);
                jb9Var.setProgress(0.0f);
                jb9Var.d();
            } else {
                int i19 = 2;
                if (i13 != 2) {
                    if (i13 == 4) {
                        i19 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = bm.M(58.0f);
                        wu6 wu6Var = (wu6) obj;
                        gg1Var.setText(ki6.L0(wu6Var.b ? 2131753939 : 2131753944));
                        linearLayout.setVisibility(0);
                        gg1Var.setTextSize(1, 15.0f);
                        gg1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        mf0Var.setVisibility(0);
                        mf0Var.setRoundRadius(bm.M(2.0f));
                        String str4 = wu6Var.c;
                        if (str4 != null) {
                            mf0Var.p(str4, null, gyb.L4);
                        } else if (wu6Var.I != null) {
                            mf0Var.s(wu6Var.J, wu6Var.K, true);
                            boolean z3 = wu6Var.b;
                            int i20 = wu6Var.C;
                            if (z3) {
                                StringBuilder l2 = ss9.l(i20, "vthumb://", ":");
                                l2.append(wu6Var.I);
                                mf0Var.p(l2.toString(), null, gyb.L4);
                            } else {
                                StringBuilder l3 = ss9.l(i20, "thumb://", ":");
                                l3.append(wu6Var.I);
                                mf0Var.p(l3.toString(), null, gyb.L4);
                            }
                        } else {
                            mf0Var.setImageDrawable(gyb.L4);
                        }
                    } else {
                        layoutParams.leftMargin = bm.M(45.0f);
                        layoutParams.topMargin = bm.M(13.0f);
                        layoutParams.rightMargin = 0;
                        gg1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        gg1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        jb9Var.setVisibility(8);
                        int i21 = this.L;
                        if (i21 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = bm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                                layoutParams.leftMargin = bm.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = bm.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = bm.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                gg1Var.setText(ki6.Y(2131750617, "FolderLinkDeletedTitle", str5));
                                gg1Var.setTypeface(bm.o());
                                textView3.setVisibility(0);
                                textView3.setText(ki6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                gg1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                gg1Var.setText(bm.V2(ki6.Y(2131750621, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i21 == 81 || i21 == 0 || i21 == 26) {
                            gg1Var.setText(ki6.L0(2131749014));
                        } else if (i21 == 27) {
                            gg1Var.setText(ki6.L0(2131752139));
                        } else if (i21 == 95) {
                            if (si3.y(longValue)) {
                                TLRPC.Chat M04 = oj7.s1(i8).M0(Long.valueOf(-longValue));
                                if (bf2.p0(M04)) {
                                    gg1Var.setText(ki6.L0(2131748060));
                                } else if (!bf2.T(M04) || M04.megagroup) {
                                    gg1Var.setText(ki6.L0(2131749151));
                                } else {
                                    gg1Var.setText(ki6.L0(2131752354));
                                }
                            } else {
                                gg1Var.setText(ki6.L0(2131752201));
                            }
                        } else if (si3.y(longValue)) {
                            TLRPC.Chat M05 = oj7.s1(i8).M0(Long.valueOf(-longValue));
                            if (bf2.p0(M05)) {
                                gg1Var.setText(ki6.L0(2131748060));
                            } else if (!bf2.T(M05) || M05.megagroup) {
                                gg1Var.setText(ki6.L0(2131749170));
                            } else {
                                gg1Var.setText(ki6.L0(2131752385));
                            }
                        } else {
                            gg1Var.setText(ki6.L0(2131752201));
                        }
                        if (this.L != 81) {
                            for (int i22 = 0; i22 < arrayList.size(); i22++) {
                                oj7 s1 = oj7.s1(i8);
                                long longValue2 = ((Long) arrayList.get(i22)).longValue();
                                int i23 = this.L;
                                s1.a(longValue2, i23 == 0 || i23 == 26);
                            }
                        }
                    }
                }
                if (i == i19) {
                    gg1Var.setText(ki6.L0(2131752205));
                } else {
                    gg1Var.setText(ki6.L0(2131752140));
                }
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.topMargin = bm.M(13.0f);
                layoutParams.rightMargin = 0;
                gg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                gg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                jb9Var.setVisibility(0);
                jb9Var.e(R.raw.chats_archived, 36, 36);
                jb9Var.setProgress(0.0f);
                jb9Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) gg1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        bm.j2(sb22222.toString());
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
            float measuredHeight = (getMeasuredHeight() - this.i0) + this.e0 + bm.M(1.0f);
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
                    canvas.translate(rectF.centerX() - (this.K / 2), (bm.M(10.0f) * this.h0) + bm.M(17.2f));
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
                canvas.translate(rectF.centerX() - (this.K / 2), g37.z(1.0f, this.h0, bm.M(10.0f), bm.M(17.2f)));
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
            setTranslationY(((this.i0 - this.e0) + bm.M(8.0f)) - this.Q);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            setTranslationY(((f - this.e0) + bm.M(8.0f)) - this.Q);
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

    @Override // zxb
    public final void updateColors() {
        cyb cybVar;
        ArrayList arrayList = this.b0;
        try {
            if (this.a0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                cybVar = this.W;
                if (i >= size) {
                    break;
                }
                int u0 = gyb.u0(((Integer) this.c0.get(i)).intValue(), cybVar);
                jb9 jb9Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.d0.get(i)).booleanValue()) {
                    u0 |= -16777216;
                }
                jb9Var.h(u0, str);
                i++;
            }
            Paint paint = this.F;
            int i2 = gyb.qj;
            paint.setColor(gyb.u0(i2, cybVar));
            this.E.setColor(gyb.u0(i2, cybVar));
            gyb.A1(gyb.u0(gyb.oj, cybVar), this.V);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                gyb.F1(linearLayout.getBackground(), gyb.u0(gyb.pj, cybVar) & 587202559, true);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(a1c a1cVar, Context context) {
        this(context, a1cVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
