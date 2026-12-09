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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements fwb {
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
    public final iwb W;
    public byte a;
    public boolean a0;
    public final eg1 b;
    public final ArrayList b0;
    public final TextView c;
    public final ArrayList c0;
    public final TextView d;
    public final ArrayList d0;
    public final ImageView e;
    public int e0;
    public final la9 f;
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

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, iwb iwbVar) {
        super(context);
        this.a = (byte) 0;
        this.y = njc.t0;
        this.L = -1;
        this.U = 1;
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = bm.M(8.0f);
        this.h0 = 1.0f;
        this.W = iwbVar;
        this.s = eVar;
        this.S = z;
        eg1 eg1Var = new eg1(this, context, iwbVar);
        this.b = eg1Var;
        eg1Var.setTextSize(1, 15.0f);
        int i = nwb.wj;
        lxb.X(eg1Var, i, iwbVar);
        int i2 = nwb.vj;
        lxb.G(eg1Var, i2, iwbVar);
        eg1Var.setMovementMethod(new thc(this));
        addView(eg1Var, k1f.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        lxb.X(textView, i, iwbVar);
        lxb.G(textView, i2, iwbVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new xl((byte) 0));
        addView(textView, k1f.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        la9 la9Var = new la9(context);
        this.f = la9Var;
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = nwb.uj;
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
        addView(la9Var, k1f.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.h = lf0Var;
        lf0Var.setRoundRadius(bm.M(15.0f));
        addView(lf0Var, k1f.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(nwb.Y(nwb.w0(i2, iwbVar) & 587202559, bm.M(2.0f), bm.M(2.0f)));
        addView(linearLayout, k1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new shc(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, k1f.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        lu2.s(textView2, 1, 14.0f);
        js8.x(textView2, i2, iwbVar, null, 2131743473);
        linearLayout.addView(textView2, k1f.t(-2, -2, 19, 6, 4, 8, 4));
        this.G = new RectF(bm.M(15.0f), bm.M(15.0f), bm.M(33.0f), bm.M(33.0f));
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(nwb.w0(i, iwbVar));
        TextPaint textPaint = new TextPaint(1);
        this.E = textPaint;
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setTypeface(bm.o());
        textPaint.setColor(nwb.w0(i, iwbVar));
        setWillNotDraw(false);
        this.V = nwb.b0(bm.M(10.0f), nwb.w0(i3, iwbVar));
        setOnTouchListener(new kzb((byte) 4));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.uj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.L;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && xi7.s1(this.y).I0.isEmpty()) || (i = this.L) == 83 || i == 85) {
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
                    xi7 s1 = xi7.s1(this.y);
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
                            s1.getNotificationCenter().k(dv7.r, Boolean.TRUE);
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
            animatorSet.addListener(new tcb(this, (byte) 19));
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
        nwb.C1(-115203550, this.V);
        eg1 eg1Var = this.b;
        lxb.q(eg1Var);
        int i3 = nwb.vj;
        iwb iwbVar = this.W;
        lxb.G(eg1Var, i3, iwbVar);
        TextView textView = this.c;
        lxb.q(textView);
        lxb.G(textView, i3, iwbVar);
        eg1Var.setTextColor(-1);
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
        la9 la9Var = this.f;
        la9Var.h(-14540254, "info1");
        la9Var.h(-14540254, "info2");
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
        int w0 = nwb.w0(i, this.W);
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
    /* JADX WARN: Removed duplicated region for block: B:45:0x1736  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1758  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x183a  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x171a  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x1793  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        eg1 eg1Var;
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
        String L02;
        int i4;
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
        String L03 = kh6.L0(2131743473);
        TextView textView2 = this.d;
        textView2.setText(L03);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        la9 la9Var = this.f;
        la9Var.setPadding(0, 0, 0, 0);
        la9Var.setScaleX(1.0f);
        la9Var.setScaleY(1.0f);
        eg1 eg1Var2 = this.b;
        eg1Var2.setTextSize(1, 15.0f);
        lf0 lf0Var = this.h;
        lf0Var.setVisibility(8);
        eg1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = bm.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eg1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = bm.M(13.0f);
        layoutParams.bottomMargin = 0;
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) la9Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = bm.M(3.0f);
        layoutParams2.width = bm.M(54.0f);
        layoutParams2.height = -2;
        eg1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new shc(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new kzb((byte) 5));
            movementMethod = null;
        }
        eg1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        int i8 = R.raw.voip_invite;
        LinearLayout linearLayout = this.n;
        int i9 = this.y;
        int i10 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                V2 = kh6.L0(2131744946);
                CharSequence S2 = bm.S2(kh6.L0(2131744945), runnable);
                this.N = null;
                this.H = 4000L;
                L0 = S2;
                i3 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                V2 = kh6.L0(2131745886);
                L0 = kh6.Y(2131745871, "ReportSentInfo", new Object[0]);
                this.H = 4000L;
                i3 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    TLRPC.User user = (TLRPC.User) obj;
                    SpannableStringBuilder V22 = we2.W((TLRPC.Chat) obj2) ? bm.V2(kh6.Y(2131743064, "VoipChannelInvitedUser", bkc.j(user))) : bm.V2(kh6.Y(2131742956, "VoipGroupInvitedUser", bkc.j(user)));
                    zc0 zc0Var = new zc0();
                    zc0Var.s(bm.M(12.0f));
                    zc0Var.q(user);
                    lf0Var.g(user, zc0Var);
                    lf0Var.setVisibility(0);
                    this.H = 3000L;
                    V2 = V22;
                } else if (i == 44) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) obj;
                        V2 = we2.W(chat) ? bm.V2(kh6.Z(2131743035, bkc.j(user2))) : bm.V2(kh6.Z(2131743012, bkc.j(user2)));
                    } else if (obj instanceof TLRPC.Chat) {
                        boolean W = we2.W(chat);
                        String str2 = ((TLRPC.Chat) obj).title;
                        V2 = W ? bm.V2(kh6.Z(2131743072, str2)) : bm.V2(kh6.Z(2131743029, str2));
                    } else {
                        V2 = "";
                    }
                    zc0 zc0Var2 = new zc0();
                    zc0Var2.s(bm.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    zc0Var2.o(tLObject);
                    lf0Var.g(tLObject, zc0Var2);
                    lf0Var.setVisibility(0);
                    this.H = 3000L;
                } else if (i == 37) {
                    zc0 zc0Var3 = new zc0();
                    zc0Var3.s(bm.M(12.0f));
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user3 = (TLRPC.User) obj;
                        zc0Var3.q(user3);
                        lf0Var.g(user3, zc0Var3);
                        str = sx2.n(user3.first_name, user3.last_name);
                    } else {
                        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                        zc0Var3.p(chat2);
                        lf0Var.g(chat2, zc0Var3);
                        str = chat2.title;
                    }
                    if (we2.W((TLRPC.Chat) obj2)) {
                        i5 = 0;
                        V2 = bm.V2(kh6.Y(2131743036, "VoipChannelUserChanged", str));
                    } else {
                        i5 = 0;
                        V2 = bm.V2(kh6.Y(2131742897, "VoipGroupUserChanged", str));
                    }
                    lf0Var.setVisibility(i5);
                    this.H = 3000L;
                } else {
                    if (i == 33) {
                        V2 = kh6.L0(2131742974);
                        this.H = 3000L;
                        i3 = R.raw.voip_invite;
                        eg1Var = eg1Var2;
                    } else if (i == 77) {
                        V2 = (CharSequence) obj;
                        this.H = 5000L;
                        if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                            eg1Var = eg1Var2;
                        } else {
                            setOnTouchListener(null);
                            eg1Var = eg1Var2;
                            eg1Var.setMovementMethod(null);
                            setOnClickListener(new ahb(this, (TLRPC.Message) obj2, (byte) 12));
                        }
                        i3 = R.raw.payment_success;
                    } else {
                        eg1Var = eg1Var2;
                        if (i == 30) {
                            V2 = bm.V2(kh6.Y(2131742899, "VoipGroupUserCantNowSpeak", obj instanceof TLRPC.User ? bkc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                            this.H = 3000L;
                        } else if (i == 35) {
                            V2 = bm.V2(kh6.Y(2131742898, "VoipGroupUserCantNowSpeakForYou", obj instanceof TLRPC.User ? bkc.j((TLRPC.User) obj) : obj instanceof TLRPC.Chat ? ((TLRPC.Chat) obj).title : ""));
                            this.H = 3000L;
                        } else {
                            if (i == 31) {
                                V2 = bm.V2(kh6.Y(2131742901, "VoipGroupUserCanNowSpeak", obj instanceof TLRPC.User ? bkc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                this.H = 3000L;
                            } else if (i == 38) {
                                V2 = obj instanceof TLRPC.Chat ? bm.V2(kh6.Y(2131742889, "VoipGroupYouCanNowSpeakIn", ((TLRPC.Chat) obj).title)) : bm.V2(kh6.L0(2131742890));
                                this.H = 3000L;
                                i3 = R.raw.voip_allow_talk;
                            } else if (i == 42) {
                                V2 = we2.W((TLRPC.Chat) obj) ? bm.V2(kh6.L0(2131743045)) : bm.V2(kh6.L0(2131742920));
                                this.H = 3000L;
                                i3 = R.raw.ic_mute;
                            } else if (i == 43) {
                                V2 = we2.W((TLRPC.Chat) obj) ? bm.V2(kh6.L0(2131743044)) : bm.V2(kh6.L0(2131742919));
                                this.H = 3000L;
                                i3 = R.raw.ic_unmute;
                            } else {
                                int i11 = this.L;
                                if (i11 == 39 || i11 == 100) {
                                    V2 = bm.V2(kh6.L0(i11 == 39 ? 2131742982 : 2131742893));
                                    this.H = 3000L;
                                    i3 = R.raw.voip_record_start;
                                } else if (i11 == 40 || i11 == 101) {
                                    String L04 = kh6.L0(i11 == 40 ? 2131742983 : 2131742894);
                                    this.H = 4000L;
                                    eg1Var.setMovementMethod(new xl((byte) 0));
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L04);
                                    int indexOf = L04.indexOf("**");
                                    int lastIndexOf = L04.lastIndexOf("**");
                                    if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                        spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                        try {
                                            spannableStringBuilder.setSpan(new wgc("tg://openmessage?user_id=" + njc.h(i9).e()), indexOf, lastIndexOf - 2, 33);
                                        } catch (Exception e) {
                                            mf4.f(e);
                                        }
                                    }
                                    i3 = R.raw.voip_record_saved;
                                    V2 = spannableStringBuilder;
                                } else if (i == 36) {
                                    V2 = bm.V2(kh6.Y(2131742900, "VoipGroupUserCanNowSpeakForYou", obj instanceof TLRPC.User ? bkc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                    this.H = 3000L;
                                } else if (i == 32 || i == 102) {
                                    String j2 = obj instanceof TLRPC.User ? bkc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title;
                                    V2 = i == 102 ? bm.V2(kh6.Z(2131743009, j2)) : bm.V2(kh6.Z(2131742929, j2));
                                    this.H = 3000L;
                                    i3 = R.raw.ic_ban;
                                } else {
                                    if (i == 9 || i == 10) {
                                        TLRPC.User user4 = (TLRPC.User) obj;
                                        V2 = i == 9 ? bm.V2(kh6.Y(2131751253, "EditAdminTransferChannelToast", bkc.j(user4))) : bm.V2(kh6.Y(2131751252, "EditAdminTransferGroupToast", bkc.j(user4)));
                                    } else if (i == 8) {
                                        V2 = kh6.Y(2131747500, "NowInContacts", bkc.j((TLRPC.User) obj));
                                    } else if (i == 87) {
                                        V2 = kh6.Z(2131746276, new Object[0]);
                                    } else if (i == 22) {
                                        if (gi3.D(longValue)) {
                                            V2 = obj == null ? kh6.L0(2131748445) : kh6.L0(2131748444);
                                        } else {
                                            TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(-longValue));
                                            V2 = (!we2.T(M0) || M0.megagroup) ? obj == null ? kh6.L0(2131748447) : kh6.L0(2131748446) : obj == null ? kh6.L0(2131748449) : kh6.L0(2131748448);
                                        }
                                    } else if (i == 23) {
                                        V2 = kh6.L0(2131752153);
                                    } else {
                                        if (i == 6) {
                                            V2 = kh6.L0(2131754154);
                                            L0 = kh6.L0(2131754153);
                                            i3 = R.raw.chats_swipearchive;
                                            i10 = 48;
                                        } else {
                                            if (i11 == 13) {
                                                L02 = kh6.L0(2131746110);
                                                L0 = kh6.L0(2131746109);
                                                i4 = R.raw.wallet_congrats;
                                            } else {
                                                if (i11 != 14) {
                                                    if (i == 7) {
                                                        V2 = kh6.L0(2131754137);
                                                        if (xi7.s1(i9).I0.isEmpty()) {
                                                            L0 = kh6.L0(2131754136);
                                                            i3 = R.raw.chats_infotip;
                                                        }
                                                        L0 = null;
                                                        i3 = R.raw.chats_infotip;
                                                    } else if (i == 20 || i == 21) {
                                                        di7 di7Var = (di7) obj2;
                                                        Spannable A5 = pa7.A5(eg1Var.getPaint().getFontMetricsInt(), dy3.l(di7Var.b, eg1Var.getPaint().getFontMetricsInt(), false), di7Var.c);
                                                        this.a = di7Var.n ? (byte) 26 : (byte) 0;
                                                        if (longValue != 0) {
                                                            if (gi3.B(longValue)) {
                                                                longValue = xi7.s1(i9).a1(Integer.valueOf(gi3.h(longValue))).user_id;
                                                            }
                                                            if (gi3.D(longValue)) {
                                                                TLRPC.User X1 = xi7.s1(i9).X1(Long.valueOf(longValue));
                                                                String j3 = bkc.j(X1);
                                                                if (bkc.D(X1)) {
                                                                    j3 = kh6.L0(2131745565);
                                                                } else if (bkc.B(X1)) {
                                                                    j3 = kh6.L0(2131745930);
                                                                }
                                                                U22 = i == 20 ? bm.U2(kh6.U(2131750651, j3, A5)) : bm.U2(kh6.U(2131750650, j3, A5));
                                                            } else {
                                                                TLRPC.Chat M02 = xi7.s1(i9).M0(Long.valueOf(-longValue));
                                                                U22 = i == 20 ? bm.U2(kh6.U(2131750757, M02.title, A5)) : bm.U2(kh6.U(2131750756, M02.title, A5));
                                                            }
                                                            U2 = U22;
                                                        } else {
                                                            U2 = i == 20 ? bm.U2(kh6.U(2131750753, kh6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), A5)) : bm.U2(kh6.U(2131750752, kh6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), A5));
                                                        }
                                                        i3 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                        V2 = U2;
                                                    } else if (i == 19) {
                                                        V2 = this.T;
                                                        i3 = R.raw.ic_delete;
                                                    } else if (i == 82) {
                                                        V2 = kh6.L0(((hu6) obj).b ? 2131753939 : 2131753944);
                                                        i3 = 0;
                                                    } else if (i == 78 || i == 79) {
                                                        int intValue = ((Integer) obj).intValue();
                                                        V2 = i == 78 ? kh6.G(intValue, "PinnedDialogsCount", new Object[0]) : kh6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                        i3 = this.L == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                        if (obj2 instanceof Integer) {
                                                            this.H = ((Integer) obj2).intValue();
                                                        }
                                                    } else {
                                                        V2 = i == 3 ? kh6.L0(2131752204) : kh6.L0(2131752139);
                                                        if (xi7.s1(i9).I0.isEmpty()) {
                                                            L0 = kh6.L0(2131752203);
                                                            i3 = R.raw.chats_infotip;
                                                        }
                                                        L0 = null;
                                                        i3 = R.raw.chats_infotip;
                                                    }
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append((Object) eg1Var.getText());
                                                    sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                    bm.j2(sb.toString());
                                                    if (!e()) {
                                                        int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                        if (measuredWidth == 0) {
                                                            measuredWidth = bm.q.x;
                                                        }
                                                        measureChildWithMargins(textView3, js8.f(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                        this.r = bm.M(37.0f) + textView3.getMeasuredHeight();
                                                    } else if (c()) {
                                                        this.r = bm.M(52.0f);
                                                    } else if (getParent() instanceof ViewGroup) {
                                                        ViewGroup viewGroup = (ViewGroup) getParent();
                                                        int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                        if (measuredWidth2 <= 0) {
                                                            measuredWidth2 = bm.q.x;
                                                        }
                                                        View view = eg1Var;
                                                        measureChildWithMargins(view, js8.f(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                        int measuredHeight = view.getMeasuredHeight();
                                                        int i12 = this.L;
                                                        int M2 = bm.M((i12 == 16 || i12 == 17 || i12 == 18 || i12 == 84 || i12 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                        this.r = M2;
                                                        int i13 = this.L;
                                                        if (i13 == 18) {
                                                            this.r = Math.max(M2, bm.M(52.0f));
                                                        } else if (i13 == 25) {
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
                                                L02 = kh6.L0(2131746108);
                                                L0 = kh6.L0(2131746107);
                                                i4 = R.raw.wallet_science;
                                            }
                                            i10 = 44;
                                            V2 = L02;
                                            i3 = i4;
                                        }
                                        eg1Var.setText(V2);
                                        if (i3 == 0) {
                                            la9Var.e(i3, i10, i10);
                                            ia9 animatedDrawable = la9Var.getAnimatedDrawable();
                                            animatedDrawable.h = false;
                                            animatedDrawable.L(animatedDrawable.o());
                                            la9Var.setVisibility(0);
                                            la9Var.setProgress(0.0f);
                                            la9Var.d();
                                        } else {
                                            la9Var.setVisibility(8);
                                        }
                                        if (L0 == null) {
                                            layoutParams.leftMargin = bm.M(58.0f);
                                            layoutParams.topMargin = bm.M(6.0f);
                                            layoutParams.rightMargin = bm.M(8.0f);
                                            ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = bm.M(8.0f);
                                            textView3.setText(L0);
                                            textView3.setVisibility(0);
                                            eg1Var.setTextSize(1, 14.0f);
                                            eg1Var.setTypeface(bm.o());
                                            i6 = 8;
                                        } else {
                                            layoutParams.leftMargin = bm.M(58.0f);
                                            layoutParams.topMargin = bm.M(13.0f);
                                            layoutParams.rightMargin = bm.M(8.0f);
                                            i6 = 8;
                                            textView3.setVisibility(8);
                                            eg1Var.setTextSize(1, 15.0f);
                                            eg1Var.setTypeface(Typeface.DEFAULT);
                                        }
                                        linearLayout.setVisibility(i6);
                                    }
                                    i3 = R.raw.contact_check;
                                }
                            }
                            i3 = R.raw.voip_unmuted;
                        }
                        i3 = R.raw.voip_muted;
                    }
                    L0 = null;
                    eg1Var.setText(V2);
                    if (i3 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i6);
                }
                eg1Var = eg1Var2;
                i3 = 0;
                L0 = null;
                eg1Var.setText(V2);
                if (i3 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i6);
            }
            eg1Var = eg1Var2;
            eg1Var.setText(V2);
            if (i3 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i6);
        } else {
            eg1Var = eg1Var2;
            int i14 = this.L;
            iwb iwbVar = this.W;
            if (i14 == 45 || i14 == 46 || i14 == 47 || i14 == 52 || i14 == 53 || i14 == 54 || i14 == 55 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 71 || i14 == 70 || i14 == 75 || i14 == 76 || i14 == 41 || i14 == 78 || i14 == 79 || i14 == 61 || i14 == 80) {
                imageView.setVisibility(8);
                la9Var.setVisibility(0);
                eg1Var.setTypeface(Typeface.DEFAULT);
                int i15 = this.L;
                long j4 = -1;
                if (i15 == 76) {
                    eg1Var.setText(kh6.L0(2131752855));
                    la9Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = bm.M(9.0f);
                    z = true;
                    eg1Var.setTextSize(1, 14.0f);
                } else if (i15 == 75) {
                    eg1Var.setText(kh6.L0(2131749314));
                    la9Var.e(R.raw.chats_infotip, 36, 36);
                    layoutParams.topMargin = bm.M(9.0f);
                    eg1Var.setTextSize(1, 14.0f);
                    z = true;
                } else {
                    if (i == 70) {
                        int intValue2 = ((Integer) obj2).intValue();
                        textView3.setSingleLine(false);
                        eg1Var.setText(kh6.Y(2131753839, "AutoDeleteHintOnText", kh6.c0(intValue2)));
                        la9Var.e(R.raw.fire_on, 36, 36);
                        layoutParams.topMargin = bm.M(9.0f);
                        this.H = 4000L;
                        la9Var.setPadding(0, 0, 0, bm.M(3.0f));
                    } else {
                        if (i15 == 71) {
                            eg1Var.setText(kh6.L0(2131753840));
                            la9Var.e(R.raw.fire_off, 36, 36);
                            eg1Var.setTextSize(1, 14.0f);
                            this.H = 3000L;
                            la9Var.setPadding(0, 0, 0, bm.M(4.0f));
                        } else if (i15 == 45) {
                            eg1Var.setText(kh6.L0(2131748982));
                            la9Var.e(R.raw.error, 36, 36);
                            layoutParams.topMargin = bm.M(9.0f);
                            eg1Var.setTextSize(1, 14.0f);
                            z = true;
                        } else if (i15 == 46) {
                            eg1Var.setText(kh6.L0(2131748981));
                            la9Var.e(R.raw.error, 36, 36);
                            layoutParams.topMargin = bm.M(9.0f);
                            eg1Var.setTextSize(1, 14.0f);
                        } else if (i15 == 47) {
                            eg1Var.setText(kh6.L0(2131748959));
                            la9Var.e(R.raw.imported, 36, 36);
                            la9Var.setPadding(0, 0, 0, bm.M(5.0f));
                            layoutParams.topMargin = bm.M(9.0f);
                            eg1Var.setTextSize(1, 14.0f);
                        } else {
                            if (i15 == 52 || i15 == 56 || i15 == 57 || i15 == 58 || i15 == 59 || i15 == 60 || i15 == 80) {
                                textView = textView2;
                                if (!bm.F3()) {
                                    return;
                                }
                                int i16 = this.L;
                                if (i16 == 80) {
                                    eg1Var.setText(kh6.L0(2131751161));
                                } else if (i16 == 60) {
                                    eg1Var.setText(kh6.L0(2131746961));
                                } else if (i16 == 56) {
                                    eg1Var.setText(kh6.L0(2131743253));
                                } else if (i16 == 57) {
                                    eg1Var.setText(kh6.L0(2131749100));
                                } else if (i16 == 52) {
                                    eg1Var.setText(kh6.L0(2131748324));
                                } else if (i16 == 59) {
                                    eg1Var.setText(kh6.L0(2131748656));
                                    la9Var.e(i8, 30, 30);
                                    this.H = 3000L;
                                    eg1Var.setTextSize(1, 15.0f);
                                } else {
                                    eg1Var.setText(kh6.L0(2131743780));
                                }
                                i8 = R.raw.copy;
                                la9Var.e(i8, 30, 30);
                                this.H = 3000L;
                                eg1Var.setTextSize(1, 15.0f);
                            } else if (i15 == 54) {
                                eg1Var.setText(kh6.L0(2131752301));
                                la9Var.e(R.raw.silent_unmute, 30, 30);
                                this.H = 3000L;
                                eg1Var.setTextSize(1, 15.0f);
                            } else {
                                textView = textView2;
                                if (i15 == 55) {
                                    eg1Var.setText(kh6.L0(2131752302));
                                    la9Var.e(R.raw.silent_mute, 30, 30);
                                    this.H = 3000L;
                                    eg1Var.setTextSize(1, 15.0f);
                                } else if (i15 == 41) {
                                    if (obj2 != null) {
                                        eg1Var.setText(bm.V2(kh6.Y(2131748925, "InvLinkToChats", kh6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                    } else if (longValue == njc.h(i9).n) {
                                        eg1Var.setText(bm.V2(kh6.L0(2131748923)));
                                    } else if (gi3.y(longValue)) {
                                        eg1Var.setText(bm.V2(kh6.Y(2131748924, "InvLinkToGroup", xi7.s1(i9).M0(Long.valueOf(-longValue)).title)));
                                    } else {
                                        eg1Var.setText(bm.V2(kh6.Y(2131748922, "InvLinkToUser", bkc.j(xi7.s1(i9).X1(l)))));
                                    }
                                    la9Var.e(R.raw.contact_check, 36, 36);
                                    this.H = 3000L;
                                } else if (i15 == 53) {
                                    Integer num = (Integer) obj;
                                    if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                        int intValue3 = ((Integer) obj2).intValue();
                                        if (num.intValue() == 1) {
                                            eg1Var.setText(bm.V2(kh6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                        } else {
                                            eg1Var.setText(bm.V2(kh6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                        }
                                        la9Var.e(R.raw.forward, 30, 30);
                                    } else if (longValue == njc.h(i9).n) {
                                        if (num.intValue() == 1) {
                                            eg1Var.setText(bm.S2(kh6.L0(2131750452), new vc((byte) 15)));
                                        } else {
                                            eg1Var.setText(bm.S2(kh6.L0(2131750445), new vc((byte) 15)));
                                        }
                                        la9Var.e(R.raw.saved_messages, 30, 30);
                                        this.H = 3000L;
                                    } else {
                                        if (gi3.y(longValue)) {
                                            TLRPC.Chat M03 = xi7.s1(i9).M0(Long.valueOf(-longValue));
                                            TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                            String j5 = we2.p0(M03) ? bs4.j(i9, M03, false) : null;
                                            if (num.intValue() == 1) {
                                                if (j5 == null) {
                                                    j5 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                }
                                                eg1Var.setText(bm.V2(kh6.Y(2131750456, "FwdMessageToGroup", j5)));
                                            } else {
                                                if (j5 == null) {
                                                    j5 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                }
                                                eg1Var.setText(bm.V2(kh6.Y(2131750449, "FwdMessagesToGroup", j5)));
                                            }
                                        } else {
                                            TLRPC.User X12 = xi7.s1(i9).X1(l);
                                            if (num.intValue() == 1) {
                                                eg1Var.setText(bm.V2(kh6.Y(2131750451, "FwdMessageToUser", bkc.j(X12))));
                                            } else {
                                                eg1Var.setText(bm.V2(kh6.Y(2131750444, "FwdMessagesToUser", bkc.j(X12))));
                                            }
                                        }
                                        la9Var.e(R.raw.forward, 30, 30);
                                    }
                                    j4 = 300;
                                    this.H = 3000L;
                                } else if (i15 == 61) {
                                    if (obj2 != null) {
                                        eg1Var.setText(bm.V2(kh6.Y(2131753722, "BackgroundToChats", kh6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        la9Var.e(R.raw.forward, 30, 30);
                                    } else if (longValue == njc.h(i9).n) {
                                        eg1Var = eg1Var;
                                        eg1Var.setText(bm.V2(kh6.L0(2131753720)));
                                        la9Var.e(R.raw.saved_messages, 30, 30);
                                    } else {
                                        eg1Var = eg1Var;
                                        if (gi3.y(longValue)) {
                                            eg1Var.setText(bm.V2(kh6.Y(2131753721, "BackgroundToGroup", xi7.s1(i9).M0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            eg1Var.setText(bm.V2(kh6.Y(2131753719, "BackgroundToUser", bkc.j(xi7.s1(i9).X1(l)))));
                                        }
                                        la9Var.e(R.raw.forward, 30, 30);
                                    }
                                    this.H = 3000L;
                                }
                            }
                            j = j4;
                            i2 = 8;
                            z = false;
                            textView3.setVisibility(i2);
                            lxb.X(textView, nwb.vj, iwbVar);
                            linearLayout.setVisibility(i2);
                            layoutParams.leftMargin = bm.M(58.0f);
                            layoutParams.rightMargin = bm.M(8.0f);
                            la9Var.setProgress(0.0f);
                            la9Var.d();
                            if (j > 0) {
                                la9Var.postDelayed(new psb(this, (byte) 25), j);
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((Object) eg1Var.getText());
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
                        i2 = 8;
                        z = false;
                        textView3.setVisibility(i2);
                        lxb.X(textView, nwb.vj, iwbVar);
                        linearLayout.setVisibility(i2);
                        layoutParams.leftMargin = bm.M(58.0f);
                        layoutParams.rightMargin = bm.M(8.0f);
                        la9Var.setProgress(0.0f);
                        la9Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append((Object) eg1Var.getText());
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
                    i2 = 8;
                    z = true;
                    textView3.setVisibility(i2);
                    lxb.X(textView, nwb.vj, iwbVar);
                    linearLayout.setVisibility(i2);
                    layoutParams.leftMargin = bm.M(58.0f);
                    layoutParams.rightMargin = bm.M(8.0f);
                    la9Var.setProgress(0.0f);
                    la9Var.d();
                    if (j > 0) {
                    }
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append((Object) eg1Var.getText());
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
                j = -1;
                i2 = 8;
                textView3.setVisibility(i2);
                lxb.X(textView, nwb.vj, iwbVar);
                linearLayout.setVisibility(i2);
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(8.0f);
                la9Var.setProgress(0.0f);
                la9Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) eg1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                bm.j2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i14 == 24 || i14 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                TLRPC.User user5 = (TLRPC.User) obj2;
                imageView.setVisibility(8);
                la9Var.setVisibility(0);
                if (intValue4 != 0) {
                    eg1Var.setTypeface(bm.o());
                    eg1Var.setTextSize(1, 14.0f);
                    la9Var.a.clear();
                    int i17 = nwb.wj;
                    i(i17, "BODY", false);
                    i(i17, "Wibe Big", false);
                    i(i17, "Wibe Big 3", false);
                    i(i17, "Wibe Small", false);
                    eg1Var.setText(kh6.L0(2131746282));
                    la9Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (user5 != null) {
                        textView3.setText(kh6.Y(2131746280, "ProximityAlertSetInfoUser", bkc.j(user5), kh6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(kh6.Y(2131746281, "ProximityAlertSetInfoGroup2", kh6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = bm.M(6.0f);
                } else {
                    eg1Var.setTypeface(Typeface.DEFAULT);
                    eg1Var.setTextSize(1, 15.0f);
                    la9Var.a.clear();
                    int i18 = nwb.wj;
                    i(i18, "Body Main", false);
                    i(i18, "Body Top", false);
                    i(i18, "Line", false);
                    i(i18, "Curve Big", false);
                    i(i18, "Curve Small", false);
                    layoutParams.topMargin = bm.M(14.0f);
                    eg1Var.setText(kh6.L0(2131746283));
                    la9Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    lxb.X(textView2, nwb.vj, iwbVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = bm.M(58.0f);
                la9Var.setProgress(0.0f);
                la9Var.d();
            } else if (i14 == 11) {
                eg1Var.setText(kh6.L0(2131753871));
                la9Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.topMargin = bm.M(6.0f);
                textView3.setText(((TLRPC.TL_authorization) obj).app_name);
                textView3.setVisibility(0);
                eg1Var.setTextSize(1, 14.0f);
                eg1Var.setTypeface(bm.o());
                lxb.X(textView2, nwb.p7, iwbVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                la9Var.setVisibility(0);
                la9Var.setProgress(0.0f);
                la9Var.d();
            } else if (i14 == 15) {
                this.H = 10000L;
                textView2.setText(kh6.L0(2131747483));
                eg1Var.setText(kh6.L0(2131750760));
                la9Var.e(R.raw.filter_new, 36, 36);
                int M3 = bm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = bm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L05 = kh6.L0(2131750761);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L05);
                int indexOf2 = L05.indexOf(42);
                int lastIndexOf2 = L05.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new wgc("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                la9Var.setVisibility(0);
                la9Var.setProgress(0.0f);
                la9Var.d();
            } else if (i14 == 16 || i14 == 17) {
                this.H = 4000L;
                eg1Var.setTextSize(1, 14.0f);
                eg1Var.setGravity(16);
                eg1Var.setMinHeight(bm.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    eg1Var.setText(bm.V2(kh6.L0(2131751408)));
                    la9Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        eg1Var.setText(bm.V2(kh6.L0(2131751636)));
                    } else {
                        String K0 = kh6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            eg1Var.setText(dy3.l(kh6.Y(2131751409, "DiceEmojiInfo", str3), eg1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            eg1Var.setText(dy3.l(K0, eg1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    la9Var.setImageDrawable(dy3.g(str3));
                    la9Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = bm.M(14.0f);
                    layoutParams.bottomMargin = bm.M(14.0f);
                    layoutParams2.leftMargin = bm.M(14.0f);
                    layoutParams2.width = bm.M(26.0f);
                    layoutParams2.height = bm.M(26.0f);
                }
                textView2.setText(kh6.L0(2131745291));
                if (this.L == 16) {
                    M = bm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                    textView2.setVisibility(0);
                    lxb.X(textView2, nwb.vj, iwbVar);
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
                la9Var.setVisibility(0);
            } else if (i14 == 18) {
                this.H = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                eg1Var.setTextSize(1, 14.0f);
                eg1Var.setGravity(16);
                eg1Var.setText((CharSequence) obj);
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
                la9Var.setVisibility(0);
                la9Var.e(R.raw.chats_infotip, 36, 36);
                la9Var.setProgress(0.0f);
                la9Var.d();
                eg1Var.setMovementMethod(new xl((byte) 0));
            } else if (i14 == 12) {
                eg1Var.setText(kh6.L0(2131751968));
                la9Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(48.0f);
                layoutParams.topMargin = bm.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = bm.M(48.0f);
                String L06 = kh6.L0(2131751967);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L06);
                int indexOf3 = L06.indexOf(42);
                int lastIndexOf3 = L06.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new wgc("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                la9Var.setVisibility(0);
            } else if (i14 == 84) {
                eg1Var.setVisibility(0);
                eg1Var.setTextSize(1, 15.0f);
                eg1Var.setTypeface(Typeface.DEFAULT);
                eg1Var.setText(bm.V2(kh6.L0(2131743443)));
                la9Var.setVisibility(0);
                la9Var.e(R.raw.voice_to_text, 36, 36);
                la9Var.setProgress(0.0f);
                la9Var.d();
                textView2.setText(kh6.L0(2131746701));
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                int M5 = bm.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                lf0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i14 == 85) {
                eg1Var.setVisibility(0);
                eg1Var.setTextSize(1, 15.0f);
                eg1Var.setTypeface(bm.o());
                eg1Var.setText(kh6.L0(2131743892));
                la9Var.setVisibility(0);
                la9Var.e(R.raw.hint_swipe_reply, 64, 64);
                la9Var.setProgress(0.0f);
                la9Var.d();
                textView3.setVisibility(0);
                textView3.setText(kh6.L0(2131743891));
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.topMargin = bm.M(6.0f);
                layoutParams.height = -2;
                lf0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i14 == 90 || i14 == 91 || i14 == 92 || i14 == 93 || i14 == 94) {
                switch (i14) {
                    case dv7.a1 /* 90 */:
                        eg1Var.setText(kh6.G((int) wo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case dv7.b1 /* 91 */:
                        eg1Var.setText(kh6.L0(2131753258));
                        break;
                    case dv7.c1 /* 92 */:
                        eg1Var.setText(kh6.G((int) wo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case dv7.d1 /* 93 */:
                        eg1Var.setText(bm.V2(kh6.G(wo0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case dv7.e1 /* 94 */:
                        eg1Var.setText(kh6.L0(2131753319));
                        break;
                }
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.rightMargin = bm.M(8.0f);
                eg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                eg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                la9Var.setVisibility(0);
                la9Var.e(R.raw.chats_infotip, 36, 36);
                la9Var.setProgress(0.0f);
                la9Var.d();
            } else {
                int i19 = 2;
                if (i14 != 2) {
                    if (i14 == 4) {
                        i19 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = bm.M(58.0f);
                        hu6 hu6Var = (hu6) obj;
                        eg1Var.setText(kh6.L0(hu6Var.b ? 2131753939 : 2131753944));
                        linearLayout.setVisibility(0);
                        eg1Var.setTextSize(1, 15.0f);
                        eg1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        lf0Var.setVisibility(0);
                        lf0Var.setRoundRadius(bm.M(2.0f));
                        String str4 = hu6Var.c;
                        if (str4 != null) {
                            lf0Var.p(str4, null, nwb.R4);
                        } else if (hu6Var.I != null) {
                            lf0Var.s(hu6Var.J, hu6Var.K, true);
                            boolean z3 = hu6Var.b;
                            int i20 = hu6Var.C;
                            if (z3) {
                                StringBuilder m = op9.m(i20, "vthumb://", ":");
                                m.append(hu6Var.I);
                                lf0Var.p(m.toString(), null, nwb.R4);
                            } else {
                                StringBuilder m2 = op9.m(i20, "thumb://", ":");
                                m2.append(hu6Var.I);
                                lf0Var.p(m2.toString(), null, nwb.R4);
                            }
                        } else {
                            lf0Var.setImageDrawable(nwb.R4);
                        }
                    } else {
                        layoutParams.leftMargin = bm.M(45.0f);
                        layoutParams.topMargin = bm.M(13.0f);
                        layoutParams.rightMargin = 0;
                        eg1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        eg1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        la9Var.setVisibility(8);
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
                                eg1Var.setText(kh6.Y(2131750616, "FolderLinkDeletedTitle", str5));
                                eg1Var.setTypeface(bm.o());
                                textView3.setVisibility(0);
                                textView3.setText(kh6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                eg1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                eg1Var.setText(bm.V2(kh6.Y(2131750620, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i21 == 81 || i21 == 0 || i21 == 26) {
                            eg1Var.setText(kh6.L0(2131749031));
                        } else if (i21 == 27) {
                            eg1Var.setText(kh6.L0(2131752138));
                        } else if (i21 == 95) {
                            if (gi3.y(longValue)) {
                                TLRPC.Chat M04 = xi7.s1(i9).M0(Long.valueOf(-longValue));
                                if (we2.p0(M04)) {
                                    eg1Var.setText(kh6.L0(2131748084));
                                } else if (!we2.T(M04) || M04.megagroup) {
                                    eg1Var.setText(kh6.L0(2131749168));
                                } else {
                                    eg1Var.setText(kh6.L0(2131752353));
                                }
                            } else {
                                eg1Var.setText(kh6.L0(2131752200));
                            }
                        } else if (gi3.y(longValue)) {
                            TLRPC.Chat M05 = xi7.s1(i9).M0(Long.valueOf(-longValue));
                            if (we2.p0(M05)) {
                                eg1Var.setText(kh6.L0(2131748084));
                            } else if (!we2.T(M05) || M05.megagroup) {
                                eg1Var.setText(kh6.L0(2131749187));
                            } else {
                                eg1Var.setText(kh6.L0(2131752384));
                            }
                        } else {
                            eg1Var.setText(kh6.L0(2131752200));
                        }
                        if (this.L != 81) {
                            for (int i22 = 0; i22 < arrayList.size(); i22++) {
                                xi7 s1 = xi7.s1(i9);
                                long longValue2 = ((Long) arrayList.get(i22)).longValue();
                                int i23 = this.L;
                                s1.a(longValue2, i23 == 0 || i23 == 26);
                            }
                        }
                    }
                }
                if (i == i19) {
                    eg1Var.setText(kh6.L0(2131752204));
                } else {
                    eg1Var.setText(kh6.L0(2131752139));
                }
                layoutParams.leftMargin = bm.M(58.0f);
                layoutParams.topMargin = bm.M(13.0f);
                layoutParams.rightMargin = 0;
                eg1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                eg1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                la9Var.setVisibility(0);
                la9Var.e(R.raw.chats_archived, 36, 36);
                la9Var.setProgress(0.0f);
                la9Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) eg1Var.getText());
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
                canvas.translate(rectF.centerX() - (this.K / 2), j07.B(1.0f, this.h0, bm.M(10.0f), bm.M(17.2f)));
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

    @Override // fwb
    public final void updateColors() {
        iwb iwbVar;
        ArrayList arrayList = this.b0;
        try {
            if (this.a0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                iwbVar = this.W;
                if (i >= size) {
                    break;
                }
                int w0 = nwb.w0(((Integer) this.c0.get(i)).intValue(), iwbVar);
                la9 la9Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.d0.get(i)).booleanValue()) {
                    w0 |= -16777216;
                }
                la9Var.h(w0, str);
                i++;
            }
            Paint paint = this.F;
            int i2 = nwb.wj;
            paint.setColor(nwb.w0(i2, iwbVar));
            this.E.setColor(nwb.w0(i2, iwbVar));
            nwb.C1(nwb.w0(nwb.uj, iwbVar), this.V);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                nwb.H1(linearLayout.getBackground(), nwb.w0(nwb.vj, iwbVar) & 587202559, true);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(dzb dzbVar, Context context) {
        this(context, dzbVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
