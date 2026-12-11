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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements bwb {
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
    public final ewb W;
    public byte a;
    public boolean a0;
    public final cg1 b;
    public final ArrayList b0;
    public final TextView c;
    public final ArrayList c0;
    public final TextView d;
    public final ArrayList d0;
    public final ImageView e;
    public int e0;
    public final ca9 f;
    public StaticLayout f0;
    public StaticLayout g0;
    public final lf0 h;
    public float h0;
    public float i0;
    public final LinearLayout n;
    public int r;
    public final org.telegram.ui.ActionBar.e s;
    public Object w;
    public Object x;
    public final int y;

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, ewb ewbVar) {
        super(context);
        this.a = (byte) 0;
        this.y = djc.t0;
        this.L = -1;
        this.U = 1;
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = am.M(8.0f);
        this.h0 = 1.0f;
        this.W = ewbVar;
        this.s = eVar;
        this.S = z;
        cg1 cg1Var = new cg1(this, context, ewbVar);
        this.b = cg1Var;
        cg1Var.setTextSize(1, 15.0f);
        int i = jwb.wj;
        hxb.X(cg1Var, i, ewbVar);
        int i2 = jwb.vj;
        hxb.G(cg1Var, i2, ewbVar);
        cg1Var.setMovementMethod(new jhc(this));
        addView(cg1Var, b1f.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        hxb.X(textView, i, ewbVar);
        hxb.G(textView, i2, ewbVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new wl((byte) 0));
        addView(textView, b1f.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        ca9 ca9Var = new ca9(context);
        this.f = ca9Var;
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = jwb.uj;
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
        addView(ca9Var, b1f.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.h = lf0Var;
        lf0Var.setRoundRadius(am.M(15.0f));
        addView(lf0Var, b1f.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(jwb.Y(jwb.w0(i2, ewbVar) & 587202559, am.M(2.0f), am.M(2.0f)));
        addView(linearLayout, b1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new hhc(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, b1f.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        ku2.s(textView2, 1, 14.0f);
        zr8.x(textView2, i2, ewbVar, null, 2131743459);
        linearLayout.addView(textView2, b1f.t(-2, -2, 19, 6, 4, 8, 4));
        this.G = new RectF(am.M(15.0f), am.M(15.0f), am.M(33.0f), am.M(33.0f));
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(jwb.w0(i, ewbVar));
        TextPaint textPaint = new TextPaint(1);
        this.E = textPaint;
        textPaint.setTextSize(am.M(12.0f));
        textPaint.setTypeface(am.o());
        textPaint.setColor(jwb.w0(i, ewbVar));
        setWillNotDraw(false);
        this.V = jwb.b0(am.M(10.0f), jwb.w0(i3, ewbVar));
        setOnTouchListener(new y52((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.uj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.L;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && li7.s1(this.y).I0.isEmpty()) || (i = this.L) == 83 || i == 85) {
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
                    li7 s1 = li7.s1(this.y);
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
                            s1.getNotificationCenter().k(ru7.r, Boolean.TRUE);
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
            animatorSet.addListener(new ocb(this, (byte) 18));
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
        float measuredHeight = (getMeasuredHeight() - this.i0) + am.M(9.0f);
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
        jwb.C1(-115203550, this.V);
        cg1 cg1Var = this.b;
        hxb.q(cg1Var);
        int i3 = jwb.vj;
        ewb ewbVar = this.W;
        hxb.G(cg1Var, i3, ewbVar);
        TextView textView = this.c;
        hxb.q(textView);
        hxb.G(textView, i3, ewbVar);
        cg1Var.setTextColor(-1);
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
        ca9 ca9Var = this.f;
        ca9Var.h(-14540254, "info1");
        ca9Var.h(-14540254, "info2");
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
        int w0 = jwb.w0(i, this.W);
        if (z) {
            w0 |= -16777216;
        }
        this.f.h(w0, str);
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x1737  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1759  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x183b  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x171b  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x1794  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        cg1 cg1Var;
        TextView textView;
        boolean z;
        long j;
        int i2;
        int M;
        CharSequence V2;
        int i3;
        SpannableStringBuilder U2;
        SpannableStringBuilder U22;
        CharSequence L0;
        String str;
        int i4;
        int i5;
        int i6;
        if (!am.F3() && ((i6 = this.L) == 52 || i6 == 56 || i6 == 57 || i6 == 58 || i6 == 59 || i6 == 60 || i6 == 80 || i6 == 33)) {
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
        String L02 = jh6.L0(2131743459);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        ca9 ca9Var = this.f;
        ca9Var.setPadding(0, 0, 0, 0);
        ca9Var.setScaleX(1.0f);
        ca9Var.setScaleY(1.0f);
        cg1 cg1Var2 = this.b;
        cg1Var2.setTextSize(1, 15.0f);
        lf0 lf0Var = this.h;
        lf0Var.setVisibility(8);
        cg1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = am.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cg1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = am.M(13.0f);
        layoutParams.bottomMargin = 0;
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ca9Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = am.M(3.0f);
        layoutParams2.width = am.M(54.0f);
        layoutParams2.height = -2;
        cg1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new hhc(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new ihc((byte) 0));
            movementMethod = null;
        }
        cg1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        int i7 = R.raw.voip_invite;
        LinearLayout linearLayout = this.n;
        int i8 = this.y;
        int i9 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                V2 = jh6.L0(2131744932);
                CharSequence S2 = am.S2(jh6.L0(2131744931), runnable);
                this.N = null;
                this.H = 4000L;
                L0 = S2;
                i3 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                V2 = jh6.L0(2131745878);
                L0 = jh6.Y(2131745863, "ReportSentInfo", new Object[0]);
                this.H = 4000L;
                i3 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    TLRPC.User user = (TLRPC.User) obj;
                    SpannableStringBuilder V22 = ve2.W((TLRPC.Chat) obj2) ? am.V2(jh6.Y(2131743050, "VoipChannelInvitedUser", rjc.j(user))) : am.V2(jh6.Y(2131742942, "VoipGroupInvitedUser", rjc.j(user)));
                    zc0 zc0Var = new zc0();
                    zc0Var.s(am.M(12.0f));
                    zc0Var.q(user);
                    lf0Var.g(user, zc0Var);
                    lf0Var.setVisibility(0);
                    this.H = 3000L;
                    V2 = V22;
                } else if (i == 44) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) obj;
                        V2 = ve2.W(chat) ? am.V2(jh6.Z(2131743021, rjc.j(user2))) : am.V2(jh6.Z(2131742998, rjc.j(user2)));
                    } else if (obj instanceof TLRPC.Chat) {
                        boolean W = ve2.W(chat);
                        String str2 = ((TLRPC.Chat) obj).title;
                        V2 = W ? am.V2(jh6.Z(2131743058, str2)) : am.V2(jh6.Z(2131743015, str2));
                    } else {
                        V2 = "";
                    }
                    zc0 zc0Var2 = new zc0();
                    zc0Var2.s(am.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    zc0Var2.o(tLObject);
                    lf0Var.g(tLObject, zc0Var2);
                    lf0Var.setVisibility(0);
                    this.H = 3000L;
                } else if (i == 37) {
                    zc0 zc0Var3 = new zc0();
                    zc0Var3.s(am.M(12.0f));
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user3 = (TLRPC.User) obj;
                        zc0Var3.q(user3);
                        lf0Var.g(user3, zc0Var3);
                        str = px2.n(user3.first_name, user3.last_name);
                    } else {
                        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                        zc0Var3.p(chat2);
                        lf0Var.g(chat2, zc0Var3);
                        str = chat2.title;
                    }
                    if (ve2.W((TLRPC.Chat) obj2)) {
                        i4 = 0;
                        V2 = am.V2(jh6.Y(2131743022, "VoipChannelUserChanged", str));
                    } else {
                        i4 = 0;
                        V2 = am.V2(jh6.Y(2131742883, "VoipGroupUserChanged", str));
                    }
                    lf0Var.setVisibility(i4);
                    this.H = 3000L;
                } else {
                    if (i == 33) {
                        V2 = jh6.L0(2131742960);
                        this.H = 3000L;
                        i3 = R.raw.voip_invite;
                        cg1Var = cg1Var2;
                    } else if (i == 77) {
                        V2 = (CharSequence) obj;
                        this.H = 5000L;
                        if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                            cg1Var = cg1Var2;
                        } else {
                            setOnTouchListener(null);
                            cg1Var = cg1Var2;
                            cg1Var.setMovementMethod(null);
                            setOnClickListener(new tib(this, (TLRPC.Message) obj2, (byte) 11));
                        }
                        i3 = R.raw.payment_success;
                    } else {
                        cg1Var = cg1Var2;
                        if (i == 30) {
                            V2 = am.V2(jh6.Y(2131742885, "VoipGroupUserCantNowSpeak", obj instanceof TLRPC.User ? rjc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                            this.H = 3000L;
                        } else if (i == 35) {
                            V2 = am.V2(jh6.Y(2131742884, "VoipGroupUserCantNowSpeakForYou", obj instanceof TLRPC.User ? rjc.j((TLRPC.User) obj) : obj instanceof TLRPC.Chat ? ((TLRPC.Chat) obj).title : ""));
                            this.H = 3000L;
                        } else {
                            if (i == 31) {
                                V2 = am.V2(jh6.Y(2131742887, "VoipGroupUserCanNowSpeak", obj instanceof TLRPC.User ? rjc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                this.H = 3000L;
                            } else if (i == 38) {
                                V2 = obj instanceof TLRPC.Chat ? am.V2(jh6.Y(2131742875, "VoipGroupYouCanNowSpeakIn", ((TLRPC.Chat) obj).title)) : am.V2(jh6.L0(2131742876));
                                this.H = 3000L;
                                i3 = R.raw.voip_allow_talk;
                            } else if (i == 42) {
                                V2 = ve2.W((TLRPC.Chat) obj) ? am.V2(jh6.L0(2131743031)) : am.V2(jh6.L0(2131742906));
                                this.H = 3000L;
                                i3 = R.raw.ic_mute;
                            } else if (i == 43) {
                                V2 = ve2.W((TLRPC.Chat) obj) ? am.V2(jh6.L0(2131743030)) : am.V2(jh6.L0(2131742905));
                                this.H = 3000L;
                                i3 = R.raw.ic_unmute;
                            } else {
                                int i10 = this.L;
                                if (i10 == 39 || i10 == 100) {
                                    V2 = am.V2(jh6.L0(i10 == 39 ? 2131742968 : 2131742879));
                                    this.H = 3000L;
                                    i3 = R.raw.voip_record_start;
                                } else if (i10 == 40 || i10 == 101) {
                                    String L03 = jh6.L0(i10 == 40 ? 2131742969 : 2131742880);
                                    this.H = 4000L;
                                    cg1Var.setMovementMethod(new wl((byte) 0));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                    int indexOf = L03.indexOf("**");
                                    int lastIndexOf = L03.lastIndexOf("**");
                                    if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                        spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                        try {
                                            spannableStringBuilder.setSpan(new kgc("tg://openmessage?user_id=" + djc.h(i8).e()), indexOf, lastIndexOf - 2, 33);
                                        } catch (Exception e) {
                                            lf4.f(e);
                                        }
                                    }
                                    i3 = R.raw.voip_record_saved;
                                    V2 = spannableStringBuilder;
                                } else if (i == 36) {
                                    V2 = am.V2(jh6.Y(2131742886, "VoipGroupUserCanNowSpeakForYou", obj instanceof TLRPC.User ? rjc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                    this.H = 3000L;
                                } else if (i == 32 || i == 102) {
                                    String j2 = obj instanceof TLRPC.User ? rjc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title;
                                    V2 = i == 102 ? am.V2(jh6.Z(2131742995, j2)) : am.V2(jh6.Z(2131742915, j2));
                                    this.H = 3000L;
                                    i3 = R.raw.ic_ban;
                                } else {
                                    if (i == 9 || i == 10) {
                                        TLRPC.User user4 = (TLRPC.User) obj;
                                        V2 = i == 9 ? am.V2(jh6.Y(2131751254, "EditAdminTransferChannelToast", rjc.j(user4))) : am.V2(jh6.Y(2131751253, "EditAdminTransferGroupToast", rjc.j(user4)));
                                    } else if (i == 8) {
                                        V2 = jh6.Y(2131747492, "NowInContacts", rjc.j((TLRPC.User) obj));
                                    } else if (i == 87) {
                                        V2 = jh6.Z(2131746268, new Object[0]);
                                    } else if (i == 22) {
                                        if (fi3.D(longValue)) {
                                            V2 = obj == null ? jh6.L0(2131748437) : jh6.L0(2131748436);
                                        } else {
                                            TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(-longValue));
                                            V2 = (!ve2.T(M0) || M0.megagroup) ? obj == null ? jh6.L0(2131748439) : jh6.L0(2131748438) : obj == null ? jh6.L0(2131748441) : jh6.L0(2131748440);
                                        }
                                    } else if (i == 23) {
                                        V2 = jh6.L0(2131752154);
                                    } else {
                                        if (i == 6) {
                                            V2 = jh6.L0(2131754154);
                                            L0 = jh6.L0(2131754153);
                                            i3 = R.raw.chats_swipearchive;
                                            i9 = 48;
                                        } else {
                                            if (i10 == 13) {
                                                V2 = jh6.L0(2131746102);
                                                L0 = jh6.L0(2131746101);
                                                i3 = R.raw.wallet_congrats;
                                            } else {
                                                if (i10 != 14) {
                                                    if (i == 7) {
                                                        V2 = jh6.L0(2131754137);
                                                        if (li7.s1(i8).I0.isEmpty()) {
                                                            L0 = jh6.L0(2131754136);
                                                            i3 = R.raw.chats_infotip;
                                                        }
                                                        L0 = null;
                                                        i3 = R.raw.chats_infotip;
                                                    } else if (i == 20 || i == 21) {
                                                        qh7 qh7Var = (qh7) obj2;
                                                        Spannable B5 = ca7.B5(cg1Var.getPaint().getFontMetricsInt(), ay3.l(qh7Var.b, cg1Var.getPaint().getFontMetricsInt(), false), qh7Var.c);
                                                        this.a = qh7Var.n ? (byte) 26 : (byte) 0;
                                                        if (longValue != 0) {
                                                            if (fi3.B(longValue)) {
                                                                longValue = li7.s1(i8).a1(Integer.valueOf(fi3.h(longValue))).user_id;
                                                            }
                                                            if (fi3.D(longValue)) {
                                                                TLRPC.User X1 = li7.s1(i8).X1(Long.valueOf(longValue));
                                                                String j3 = rjc.j(X1);
                                                                if (rjc.D(X1)) {
                                                                    j3 = jh6.L0(2131745557);
                                                                } else if (rjc.B(X1)) {
                                                                    j3 = jh6.L0(2131745922);
                                                                }
                                                                U22 = i == 20 ? am.U2(jh6.U(2131750652, j3, B5)) : am.U2(jh6.U(2131750651, j3, B5));
                                                            } else {
                                                                TLRPC.Chat M02 = li7.s1(i8).M0(Long.valueOf(-longValue));
                                                                U22 = i == 20 ? am.U2(jh6.U(2131750758, M02.title, B5)) : am.U2(jh6.U(2131750757, M02.title, B5));
                                                            }
                                                            U2 = U22;
                                                        } else {
                                                            U2 = i == 20 ? am.U2(jh6.U(2131750754, jh6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), B5)) : am.U2(jh6.U(2131750753, jh6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), B5));
                                                        }
                                                        i3 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                        V2 = U2;
                                                    } else if (i == 19) {
                                                        V2 = this.T;
                                                        i3 = R.raw.ic_delete;
                                                    } else if (i == 82) {
                                                        V2 = jh6.L0(((vt6) obj).b ? 2131753939 : 2131753944);
                                                        i3 = 0;
                                                    } else if (i == 78 || i == 79) {
                                                        int intValue = ((Integer) obj).intValue();
                                                        V2 = i == 78 ? jh6.G(intValue, "PinnedDialogsCount", new Object[0]) : jh6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                        i3 = this.L == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                        if (obj2 instanceof Integer) {
                                                            this.H = ((Integer) obj2).intValue();
                                                        }
                                                    } else {
                                                        V2 = i == 3 ? jh6.L0(2131752205) : jh6.L0(2131752140);
                                                        if (li7.s1(i8).I0.isEmpty()) {
                                                            L0 = jh6.L0(2131752204);
                                                            i3 = R.raw.chats_infotip;
                                                        }
                                                        L0 = null;
                                                        i3 = R.raw.chats_infotip;
                                                    }
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append((Object) cg1Var.getText());
                                                    sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                    am.j2(sb.toString());
                                                    if (!e()) {
                                                        int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                        if (measuredWidth == 0) {
                                                            measuredWidth = am.q.x;
                                                        }
                                                        measureChildWithMargins(textView3, zr8.f(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                        this.r = am.M(37.0f) + textView3.getMeasuredHeight();
                                                    } else if (c()) {
                                                        this.r = am.M(52.0f);
                                                    } else if (getParent() instanceof ViewGroup) {
                                                        ViewGroup viewGroup = (ViewGroup) getParent();
                                                        int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                        if (measuredWidth2 <= 0) {
                                                            measuredWidth2 = am.q.x;
                                                        }
                                                        View view = cg1Var;
                                                        measureChildWithMargins(view, zr8.f(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                        int measuredHeight = view.getMeasuredHeight();
                                                        int i11 = this.L;
                                                        int M2 = am.M((i11 == 16 || i11 == 17 || i11 == 18 || i11 == 84 || i11 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                        this.r = M2;
                                                        int i12 = this.L;
                                                        if (i12 == 18) {
                                                            this.r = Math.max(M2, am.M(52.0f));
                                                        } else if (i12 == 25) {
                                                            this.r = Math.max(M2, am.M(50.0f));
                                                        } else if (z) {
                                                            this.r = M2 - am.M(8.0f);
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
                                                V2 = jh6.L0(2131746100);
                                                L0 = jh6.L0(2131746099);
                                                i3 = R.raw.wallet_science;
                                            }
                                            i9 = 44;
                                        }
                                        cg1Var.setText(V2);
                                        if (i3 == 0) {
                                            ca9Var.e(i3, i9, i9);
                                            z99 animatedDrawable = ca9Var.getAnimatedDrawable();
                                            animatedDrawable.h = false;
                                            animatedDrawable.L(animatedDrawable.o());
                                            ca9Var.setVisibility(0);
                                            ca9Var.setProgress(0.0f);
                                            ca9Var.d();
                                        } else {
                                            ca9Var.setVisibility(8);
                                        }
                                        if (L0 == null) {
                                            layoutParams.leftMargin = am.M(58.0f);
                                            layoutParams.topMargin = am.M(6.0f);
                                            layoutParams.rightMargin = am.M(8.0f);
                                            ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = am.M(8.0f);
                                            textView3.setText(L0);
                                            textView3.setVisibility(0);
                                            cg1Var.setTextSize(1, 14.0f);
                                            cg1Var.setTypeface(am.o());
                                            i5 = 8;
                                        } else {
                                            layoutParams.leftMargin = am.M(58.0f);
                                            layoutParams.topMargin = am.M(13.0f);
                                            layoutParams.rightMargin = am.M(8.0f);
                                            i5 = 8;
                                            textView3.setVisibility(8);
                                            cg1Var.setTextSize(1, 15.0f);
                                            cg1Var.setTypeface(Typeface.DEFAULT);
                                        }
                                        linearLayout.setVisibility(i5);
                                    }
                                    i3 = R.raw.contact_check;
                                }
                            }
                            i3 = R.raw.voip_unmuted;
                        }
                        i3 = R.raw.voip_muted;
                    }
                    L0 = null;
                    cg1Var.setText(V2);
                    if (i3 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i5);
                }
                cg1Var = cg1Var2;
                i3 = 0;
                L0 = null;
                cg1Var.setText(V2);
                if (i3 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i5);
            }
            cg1Var = cg1Var2;
            cg1Var.setText(V2);
            if (i3 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i5);
        } else {
            cg1Var = cg1Var2;
            int i13 = this.L;
            ewb ewbVar = this.W;
            if (i13 == 45 || i13 == 46 || i13 == 47 || i13 == 52 || i13 == 53 || i13 == 54 || i13 == 55 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 71 || i13 == 70 || i13 == 75 || i13 == 76 || i13 == 41 || i13 == 78 || i13 == 79 || i13 == 61 || i13 == 80) {
                imageView.setVisibility(8);
                ca9Var.setVisibility(0);
                cg1Var.setTypeface(Typeface.DEFAULT);
                int i14 = this.L;
                long j4 = -1;
                if (i14 == 76) {
                    cg1Var.setText(jh6.L0(2131752856));
                    ca9Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = am.M(9.0f);
                    z = true;
                    cg1Var.setTextSize(1, 14.0f);
                } else if (i14 == 75) {
                    cg1Var.setText(jh6.L0(2131749306));
                    ca9Var.e(R.raw.chats_infotip, 36, 36);
                    layoutParams.topMargin = am.M(9.0f);
                    cg1Var.setTextSize(1, 14.0f);
                    z = true;
                } else {
                    if (i == 70) {
                        int intValue2 = ((Integer) obj2).intValue();
                        textView3.setSingleLine(false);
                        cg1Var.setText(jh6.Y(2131753840, "AutoDeleteHintOnText", jh6.c0(intValue2)));
                        ca9Var.e(R.raw.fire_on, 36, 36);
                        layoutParams.topMargin = am.M(9.0f);
                        this.H = 4000L;
                        ca9Var.setPadding(0, 0, 0, am.M(3.0f));
                    } else {
                        if (i14 == 71) {
                            cg1Var.setText(jh6.L0(2131753841));
                            ca9Var.e(R.raw.fire_off, 36, 36);
                            cg1Var.setTextSize(1, 14.0f);
                            this.H = 3000L;
                            ca9Var.setPadding(0, 0, 0, am.M(4.0f));
                        } else if (i14 == 45) {
                            cg1Var.setText(jh6.L0(2131748974));
                            ca9Var.e(R.raw.error, 36, 36);
                            layoutParams.topMargin = am.M(9.0f);
                            cg1Var.setTextSize(1, 14.0f);
                            z = true;
                        } else if (i14 == 46) {
                            cg1Var.setText(jh6.L0(2131748973));
                            ca9Var.e(R.raw.error, 36, 36);
                            layoutParams.topMargin = am.M(9.0f);
                            cg1Var.setTextSize(1, 14.0f);
                        } else if (i14 == 47) {
                            cg1Var.setText(jh6.L0(2131748951));
                            ca9Var.e(R.raw.imported, 36, 36);
                            ca9Var.setPadding(0, 0, 0, am.M(5.0f));
                            layoutParams.topMargin = am.M(9.0f);
                            cg1Var.setTextSize(1, 14.0f);
                        } else {
                            if (i14 == 52 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 80) {
                                textView = textView2;
                                if (!am.F3()) {
                                    return;
                                }
                                int i15 = this.L;
                                if (i15 == 80) {
                                    cg1Var.setText(jh6.L0(2131751162));
                                } else if (i15 == 60) {
                                    cg1Var.setText(jh6.L0(2131746953));
                                } else if (i15 == 56) {
                                    cg1Var.setText(jh6.L0(2131743239));
                                } else if (i15 == 57) {
                                    cg1Var.setText(jh6.L0(2131749092));
                                } else if (i15 == 52) {
                                    cg1Var.setText(jh6.L0(2131748316));
                                } else if (i15 == 59) {
                                    cg1Var.setText(jh6.L0(2131748648));
                                    ca9Var.e(i7, 30, 30);
                                    this.H = 3000L;
                                    cg1Var.setTextSize(1, 15.0f);
                                } else {
                                    cg1Var.setText(jh6.L0(2131743766));
                                }
                                i7 = R.raw.copy;
                                ca9Var.e(i7, 30, 30);
                                this.H = 3000L;
                                cg1Var.setTextSize(1, 15.0f);
                            } else if (i14 == 54) {
                                cg1Var.setText(jh6.L0(2131752302));
                                ca9Var.e(R.raw.silent_unmute, 30, 30);
                                this.H = 3000L;
                                cg1Var.setTextSize(1, 15.0f);
                            } else {
                                textView = textView2;
                                if (i14 == 55) {
                                    cg1Var.setText(jh6.L0(2131752303));
                                    ca9Var.e(R.raw.silent_mute, 30, 30);
                                    this.H = 3000L;
                                    cg1Var.setTextSize(1, 15.0f);
                                } else if (i14 == 41) {
                                    if (obj2 != null) {
                                        cg1Var.setText(am.V2(jh6.Y(2131748917, "InvLinkToChats", jh6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                    } else if (longValue == djc.h(i8).n) {
                                        cg1Var.setText(am.V2(jh6.L0(2131748915)));
                                    } else if (fi3.y(longValue)) {
                                        cg1Var.setText(am.V2(jh6.Y(2131748916, "InvLinkToGroup", li7.s1(i8).M0(Long.valueOf(-longValue)).title)));
                                    } else {
                                        cg1Var.setText(am.V2(jh6.Y(2131748914, "InvLinkToUser", rjc.j(li7.s1(i8).X1(l)))));
                                    }
                                    ca9Var.e(R.raw.contact_check, 36, 36);
                                    this.H = 3000L;
                                } else if (i14 == 53) {
                                    Integer num = (Integer) obj;
                                    if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                        int intValue3 = ((Integer) obj2).intValue();
                                        if (num.intValue() == 1) {
                                            cg1Var.setText(am.V2(jh6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                        } else {
                                            cg1Var.setText(am.V2(jh6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                        }
                                        ca9Var.e(R.raw.forward, 30, 30);
                                    } else if (longValue == djc.h(i8).n) {
                                        if (num.intValue() == 1) {
                                            cg1Var.setText(am.S2(jh6.L0(2131750453), new uc((byte) 15)));
                                        } else {
                                            cg1Var.setText(am.S2(jh6.L0(2131750446), new uc((byte) 15)));
                                        }
                                        ca9Var.e(R.raw.saved_messages, 30, 30);
                                        this.H = 3000L;
                                    } else {
                                        if (fi3.y(longValue)) {
                                            TLRPC.Chat M03 = li7.s1(i8).M0(Long.valueOf(-longValue));
                                            TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                            String j5 = ve2.p0(M03) ? zr4.j(i8, M03, false) : null;
                                            if (num.intValue() == 1) {
                                                if (j5 == null) {
                                                    j5 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                }
                                                cg1Var.setText(am.V2(jh6.Y(2131750457, "FwdMessageToGroup", j5)));
                                            } else {
                                                if (j5 == null) {
                                                    j5 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                }
                                                cg1Var.setText(am.V2(jh6.Y(2131750450, "FwdMessagesToGroup", j5)));
                                            }
                                        } else {
                                            TLRPC.User X12 = li7.s1(i8).X1(l);
                                            if (num.intValue() == 1) {
                                                cg1Var.setText(am.V2(jh6.Y(2131750452, "FwdMessageToUser", rjc.j(X12))));
                                            } else {
                                                cg1Var.setText(am.V2(jh6.Y(2131750445, "FwdMessagesToUser", rjc.j(X12))));
                                            }
                                        }
                                        ca9Var.e(R.raw.forward, 30, 30);
                                    }
                                    j4 = 300;
                                    this.H = 3000L;
                                } else if (i14 == 61) {
                                    if (obj2 != null) {
                                        cg1Var.setText(am.V2(jh6.Y(2131753723, "BackgroundToChats", jh6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        ca9Var.e(R.raw.forward, 30, 30);
                                    } else if (longValue == djc.h(i8).n) {
                                        cg1Var = cg1Var;
                                        cg1Var.setText(am.V2(jh6.L0(2131753721)));
                                        ca9Var.e(R.raw.saved_messages, 30, 30);
                                    } else {
                                        cg1Var = cg1Var;
                                        if (fi3.y(longValue)) {
                                            cg1Var.setText(am.V2(jh6.Y(2131753722, "BackgroundToGroup", li7.s1(i8).M0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            cg1Var.setText(am.V2(jh6.Y(2131753720, "BackgroundToUser", rjc.j(li7.s1(i8).X1(l)))));
                                        }
                                        ca9Var.e(R.raw.forward, 30, 30);
                                    }
                                    this.H = 3000L;
                                }
                            }
                            j = j4;
                            i2 = 8;
                            z = false;
                            textView3.setVisibility(i2);
                            hxb.X(textView, jwb.vj, ewbVar);
                            linearLayout.setVisibility(i2);
                            layoutParams.leftMargin = am.M(58.0f);
                            layoutParams.rightMargin = am.M(8.0f);
                            ca9Var.setProgress(0.0f);
                            ca9Var.d();
                            if (j > 0) {
                                ca9Var.postDelayed(new hub(this, (byte) 23), j);
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((Object) cg1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            am.j2(sb2.toString());
                            if (!e()) {
                            }
                            if (getVisibility() == 0) {
                            }
                        }
                        textView = textView2;
                        j = j4;
                        i2 = 8;
                        z = false;
                        textView3.setVisibility(i2);
                        hxb.X(textView, jwb.vj, ewbVar);
                        linearLayout.setVisibility(i2);
                        layoutParams.leftMargin = am.M(58.0f);
                        layoutParams.rightMargin = am.M(8.0f);
                        ca9Var.setProgress(0.0f);
                        ca9Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append((Object) cg1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        am.j2(sb22.toString());
                        if (!e()) {
                        }
                        if (getVisibility() == 0) {
                        }
                    }
                    textView = textView2;
                    j = -1;
                    i2 = 8;
                    z = true;
                    textView3.setVisibility(i2);
                    hxb.X(textView, jwb.vj, ewbVar);
                    linearLayout.setVisibility(i2);
                    layoutParams.leftMargin = am.M(58.0f);
                    layoutParams.rightMargin = am.M(8.0f);
                    ca9Var.setProgress(0.0f);
                    ca9Var.d();
                    if (j > 0) {
                    }
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append((Object) cg1Var.getText());
                    if (textView3.getVisibility() == 0) {
                    }
                    sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                    am.j2(sb222.toString());
                    if (!e()) {
                    }
                    if (getVisibility() == 0) {
                    }
                }
                textView = textView2;
                j = -1;
                i2 = 8;
                textView3.setVisibility(i2);
                hxb.X(textView, jwb.vj, ewbVar);
                linearLayout.setVisibility(i2);
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.rightMargin = am.M(8.0f);
                ca9Var.setProgress(0.0f);
                ca9Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) cg1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                am.j2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i13 == 24 || i13 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                TLRPC.User user5 = (TLRPC.User) obj2;
                imageView.setVisibility(8);
                ca9Var.setVisibility(0);
                if (intValue4 != 0) {
                    cg1Var.setTypeface(am.o());
                    cg1Var.setTextSize(1, 14.0f);
                    ca9Var.a.clear();
                    int i16 = jwb.wj;
                    i(i16, "BODY", false);
                    i(i16, "Wibe Big", false);
                    i(i16, "Wibe Big 3", false);
                    i(i16, "Wibe Small", false);
                    cg1Var.setText(jh6.L0(2131746274));
                    ca9Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (user5 != null) {
                        textView3.setText(jh6.Y(2131746272, "ProximityAlertSetInfoUser", rjc.j(user5), jh6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(jh6.Y(2131746273, "ProximityAlertSetInfoGroup2", jh6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = am.M(6.0f);
                } else {
                    cg1Var.setTypeface(Typeface.DEFAULT);
                    cg1Var.setTextSize(1, 15.0f);
                    ca9Var.a.clear();
                    int i17 = jwb.wj;
                    i(i17, "Body Main", false);
                    i(i17, "Body Top", false);
                    i(i17, "Line", false);
                    i(i17, "Curve Big", false);
                    i(i17, "Curve Small", false);
                    layoutParams.topMargin = am.M(14.0f);
                    cg1Var.setText(jh6.L0(2131746275));
                    ca9Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    hxb.X(textView2, jwb.vj, ewbVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = am.M(58.0f);
                ca9Var.setProgress(0.0f);
                ca9Var.d();
            } else if (i13 == 11) {
                cg1Var.setText(jh6.L0(2131753872));
                ca9Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.topMargin = am.M(6.0f);
                textView3.setText(((TLRPC.TL_authorization) obj).app_name);
                textView3.setVisibility(0);
                cg1Var.setTextSize(1, 14.0f);
                cg1Var.setTypeface(am.o());
                hxb.X(textView2, jwb.p7, ewbVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                ca9Var.setVisibility(0);
                ca9Var.setProgress(0.0f);
                ca9Var.d();
            } else if (i13 == 15) {
                this.H = 10000L;
                textView2.setText(jh6.L0(2131747475));
                cg1Var.setText(jh6.L0(2131750761));
                ca9Var.e(R.raw.filter_new, 36, 36);
                int M3 = am.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = am.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L04 = jh6.L0(2131750762);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new kgc("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                ca9Var.setVisibility(0);
                ca9Var.setProgress(0.0f);
                ca9Var.d();
            } else if (i13 == 16 || i13 == 17) {
                this.H = 4000L;
                cg1Var.setTextSize(1, 14.0f);
                cg1Var.setGravity(16);
                cg1Var.setMinHeight(am.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    cg1Var.setText(am.V2(jh6.L0(2131751409)));
                    ca9Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        cg1Var.setText(am.V2(jh6.L0(2131751637)));
                    } else {
                        String K0 = jh6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            cg1Var.setText(ay3.l(jh6.Y(2131751410, "DiceEmojiInfo", str3), cg1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            cg1Var.setText(ay3.l(K0, cg1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    ca9Var.setImageDrawable(ay3.g(str3));
                    ca9Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = am.M(14.0f);
                    layoutParams.bottomMargin = am.M(14.0f);
                    layoutParams2.leftMargin = am.M(14.0f);
                    layoutParams2.width = am.M(26.0f);
                    layoutParams2.height = am.M(26.0f);
                }
                textView2.setText(jh6.L0(2131745277));
                if (this.L == 16) {
                    M = am.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                    textView2.setVisibility(0);
                    hxb.X(textView2, jwb.vj, ewbVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    M = am.M(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.rightMargin = M;
                layoutParams.topMargin = am.M(6.0f);
                layoutParams.bottomMargin = am.M(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                ca9Var.setVisibility(0);
            } else if (i13 == 18) {
                this.H = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                cg1Var.setTextSize(1, 14.0f);
                cg1Var.setGravity(16);
                cg1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.rightMargin = am.M(8.0f);
                layoutParams.topMargin = am.M(6.0f);
                layoutParams.bottomMargin = am.M(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int M4 = am.M(8.0f);
                layoutParams2.bottomMargin = M4;
                layoutParams2.topMargin = M4;
                ca9Var.setVisibility(0);
                ca9Var.e(R.raw.chats_infotip, 36, 36);
                ca9Var.setProgress(0.0f);
                ca9Var.d();
                cg1Var.setMovementMethod(new wl((byte) 0));
            } else if (i13 == 12) {
                cg1Var.setText(jh6.L0(2131751969));
                ca9Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.rightMargin = am.M(48.0f);
                layoutParams.topMargin = am.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = am.M(48.0f);
                String L05 = jh6.L0(2131751968);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new kgc("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                ca9Var.setVisibility(0);
            } else if (i13 == 84) {
                cg1Var.setVisibility(0);
                cg1Var.setTextSize(1, 15.0f);
                cg1Var.setTypeface(Typeface.DEFAULT);
                cg1Var.setText(am.V2(jh6.L0(2131743429)));
                ca9Var.setVisibility(0);
                ca9Var.e(R.raw.voice_to_text, 36, 36);
                ca9Var.setProgress(0.0f);
                ca9Var.d();
                textView2.setText(jh6.L0(2131746693));
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.rightMargin = am.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                int M5 = am.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                lf0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i13 == 85) {
                cg1Var.setVisibility(0);
                cg1Var.setTextSize(1, 15.0f);
                cg1Var.setTypeface(am.o());
                cg1Var.setText(jh6.L0(2131743878));
                ca9Var.setVisibility(0);
                ca9Var.e(R.raw.hint_swipe_reply, 64, 64);
                ca9Var.setProgress(0.0f);
                ca9Var.d();
                textView3.setVisibility(0);
                textView3.setText(jh6.L0(2131743877));
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.rightMargin = am.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.topMargin = am.M(6.0f);
                layoutParams.height = -2;
                lf0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i13 == 90 || i13 == 91 || i13 == 92 || i13 == 93 || i13 == 94) {
                switch (i13) {
                    case ru7.a1 /* 90 */:
                        cg1Var.setText(jh6.G((int) xo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case ru7.b1 /* 91 */:
                        cg1Var.setText(jh6.L0(2131753259));
                        break;
                    case ru7.c1 /* 92 */:
                        cg1Var.setText(jh6.G((int) xo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case ru7.d1 /* 93 */:
                        cg1Var.setText(am.V2(jh6.G(xo0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case ru7.e1 /* 94 */:
                        cg1Var.setText(jh6.L0(2131753320));
                        break;
                }
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.rightMargin = am.M(8.0f);
                cg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                cg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                ca9Var.setVisibility(0);
                ca9Var.e(R.raw.chats_infotip, 36, 36);
                ca9Var.setProgress(0.0f);
                ca9Var.d();
            } else {
                int i18 = 2;
                if (i13 != 2) {
                    if (i13 == 4) {
                        i18 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = am.M(58.0f);
                        vt6 vt6Var = (vt6) obj;
                        cg1Var.setText(jh6.L0(vt6Var.b ? 2131753939 : 2131753944));
                        linearLayout.setVisibility(0);
                        cg1Var.setTextSize(1, 15.0f);
                        cg1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        lf0Var.setVisibility(0);
                        lf0Var.setRoundRadius(am.M(2.0f));
                        String str4 = vt6Var.c;
                        if (str4 != null) {
                            lf0Var.p(str4, null, jwb.R4);
                        } else if (vt6Var.I != null) {
                            lf0Var.s(vt6Var.J, vt6Var.K, true);
                            boolean z3 = vt6Var.b;
                            int i19 = vt6Var.C;
                            if (z3) {
                                StringBuilder m = gp9.m(i19, "vthumb://", ":");
                                m.append(vt6Var.I);
                                lf0Var.p(m.toString(), null, jwb.R4);
                            } else {
                                StringBuilder m2 = gp9.m(i19, "thumb://", ":");
                                m2.append(vt6Var.I);
                                lf0Var.p(m2.toString(), null, jwb.R4);
                            }
                        } else {
                            lf0Var.setImageDrawable(jwb.R4);
                        }
                    } else {
                        layoutParams.leftMargin = am.M(45.0f);
                        layoutParams.topMargin = am.M(13.0f);
                        layoutParams.rightMargin = 0;
                        cg1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        cg1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        ca9Var.setVisibility(8);
                        int i20 = this.L;
                        if (i20 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = am.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                                layoutParams.leftMargin = am.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = am.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = am.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                cg1Var.setText(jh6.Y(2131750617, "FolderLinkDeletedTitle", str5));
                                cg1Var.setTypeface(am.o());
                                textView3.setVisibility(0);
                                textView3.setText(jh6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                cg1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                cg1Var.setText(am.V2(jh6.Y(2131750621, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i20 == 81 || i20 == 0 || i20 == 26) {
                            cg1Var.setText(jh6.L0(2131749023));
                        } else if (i20 == 27) {
                            cg1Var.setText(jh6.L0(2131752139));
                        } else if (i20 == 95) {
                            if (fi3.y(longValue)) {
                                TLRPC.Chat M04 = li7.s1(i8).M0(Long.valueOf(-longValue));
                                if (ve2.p0(M04)) {
                                    cg1Var.setText(jh6.L0(2131748076));
                                } else if (!ve2.T(M04) || M04.megagroup) {
                                    cg1Var.setText(jh6.L0(2131749160));
                                } else {
                                    cg1Var.setText(jh6.L0(2131752354));
                                }
                            } else {
                                cg1Var.setText(jh6.L0(2131752201));
                            }
                        } else if (fi3.y(longValue)) {
                            TLRPC.Chat M05 = li7.s1(i8).M0(Long.valueOf(-longValue));
                            if (ve2.p0(M05)) {
                                cg1Var.setText(jh6.L0(2131748076));
                            } else if (!ve2.T(M05) || M05.megagroup) {
                                cg1Var.setText(jh6.L0(2131749179));
                            } else {
                                cg1Var.setText(jh6.L0(2131752385));
                            }
                        } else {
                            cg1Var.setText(jh6.L0(2131752201));
                        }
                        if (this.L != 81) {
                            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                                li7 s1 = li7.s1(i8);
                                long longValue2 = ((Long) arrayList.get(i21)).longValue();
                                int i22 = this.L;
                                s1.a(longValue2, i22 == 0 || i22 == 26);
                            }
                        }
                    }
                }
                if (i == i18) {
                    cg1Var.setText(jh6.L0(2131752205));
                } else {
                    cg1Var.setText(jh6.L0(2131752140));
                }
                layoutParams.leftMargin = am.M(58.0f);
                layoutParams.topMargin = am.M(13.0f);
                layoutParams.rightMargin = 0;
                cg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                cg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                ca9Var.setVisibility(0);
                ca9Var.e(R.raw.chats_archived, 36, 36);
                ca9Var.setProgress(0.0f);
                ca9Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) cg1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        am.j2(sb22222.toString());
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
            float measuredHeight = (getMeasuredHeight() - this.i0) + this.e0 + am.M(1.0f);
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
                    canvas.translate(rectF.centerX() - (this.K / 2), (am.M(10.0f) * this.h0) + am.M(17.2f));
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
                canvas.translate(rectF.centerX() - (this.K / 2), xz6.B(1.0f, this.h0, am.M(10.0f), am.M(17.2f)));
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
            setTranslationY(((this.i0 - this.e0) + am.M(8.0f)) - this.Q);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            setTranslationY(((f - this.e0) + am.M(8.0f)) - this.Q);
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

    @Override // bwb
    public final void updateColors() {
        ewb ewbVar;
        ArrayList arrayList = this.b0;
        try {
            if (this.a0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                ewbVar = this.W;
                if (i >= size) {
                    break;
                }
                int w0 = jwb.w0(((Integer) this.c0.get(i)).intValue(), ewbVar);
                ca9 ca9Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.d0.get(i)).booleanValue()) {
                    w0 |= -16777216;
                }
                ca9Var.h(w0, str);
                i++;
            }
            Paint paint = this.F;
            int i2 = jwb.wj;
            paint.setColor(jwb.w0(i2, ewbVar));
            this.E.setColor(jwb.w0(i2, ewbVar));
            jwb.C1(jwb.w0(jwb.uj, ewbVar), this.V);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                jwb.H1(linearLayout.getBackground(), jwb.w0(jwb.vj, ewbVar) & 587202559, true);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(zyb zybVar, Context context) {
        this(context, zybVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
