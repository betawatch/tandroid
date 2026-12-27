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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements ypd {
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
    public final rh1 b;
    public final ShapeDrawable b0;
    public final TextView c;
    public final bqd c0;
    public final TextView d;
    public boolean d0;
    public final ImageView e;
    public final ArrayList e0;
    public final ti9 f;
    public final ArrayList f0;
    public final ArrayList g0;
    public final vg0 h;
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

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, bqd bqdVar) {
        super(context);
        this.a = (byte) 0;
        this.y = aee.w0;
        this.O = -1;
        this.a0 = 1;
        this.e0 = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = an.M(8.0f);
        this.k0 = 1.0f;
        this.c0 = bqdVar;
        this.s = eVar;
        this.V = z;
        rh1 rh1Var = new rh1(this, context, bqdVar);
        this.b = rh1Var;
        rh1Var.setTextSize(1, 15.0f);
        int i = fqd.qj;
        hrd.X(rh1Var, i, bqdVar);
        int i2 = fqd.pj;
        hrd.G(rh1Var, i2, bqdVar);
        rh1Var.setMovementMethod(new cce(this));
        addView(rh1Var, hyg.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        hrd.X(textView, i, bqdVar);
        hrd.G(textView, i2, bqdVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new wm((byte) 0));
        addView(textView, hyg.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        ti9 ti9Var = new ti9(context);
        this.f = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = fqd.oj;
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
        addView(ti9Var, hyg.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.h = vg0Var;
        vg0Var.setRoundRadius(an.M(15.0f));
        addView(vg0Var, hyg.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(fqd.W(fqd.u0(i2, bqdVar) & 587202559, an.M(2.0f), an.M(2.0f)));
        addView(linearLayout, hyg.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new ace(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, hyg.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        rw2.t(textView2, 1, 14.0f);
        g09.y(textView2, i2, bqdVar, null, 2131743334);
        linearLayout.addView(textView2, hyg.t(-2, -2, 19, 6, 4, 8, 4));
        this.J = new RectF(an.M(15.0f), an.M(15.0f), an.M(33.0f), an.M(33.0f));
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(fqd.u0(i, bqdVar));
        TextPaint textPaint = new TextPaint(1);
        this.H = textPaint;
        textPaint.setTextSize(an.M(12.0f));
        textPaint.setTypeface(an.o());
        textPaint.setColor(fqd.u0(i, bqdVar));
        setWillNotDraw(false);
        this.b0 = fqd.Z(an.M(10.0f), fqd.u0(i3, bqdVar));
        setOnTouchListener(new p72((byte) 29));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.oj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.O;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && wp7.w1(this.y).L0.isEmpty()) || (i = this.O) == 83 || i == 85) {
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
                    wp7 w1 = wp7.w1(this.y);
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
                                w1.o5(null);
                            }
                        }
                        if (!z) {
                            w1.getNotificationCenter().k(q28.r, Boolean.TRUE);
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
            animatorSet.addListener(new xbb(this, (byte) 23));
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
        float measuredHeight = (getMeasuredHeight() - this.l0) + an.M(9.0f);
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
        fqd.B1(-115203550, this.b0);
        rh1 rh1Var = this.b;
        hrd.q(rh1Var);
        int i3 = fqd.pj;
        bqd bqdVar = this.c0;
        hrd.G(rh1Var, i3, bqdVar);
        TextView textView = this.c;
        hrd.q(textView);
        hrd.G(textView, i3, bqdVar);
        rh1Var.setTextColor(-1);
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
        ti9 ti9Var = this.f;
        ti9Var.h(-14540254, "info1");
        ti9Var.h(-14540254, "info2");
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
        int u0 = fqd.u0(i, this.c0);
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
    /* JADX WARN: Removed duplicated region for block: B:45:0x1716  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1738  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x181c  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x16fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x1773  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        rh1 rh1Var;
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
        if (!an.H3() && ((i7 = this.O) == 52 || i7 == 56 || i7 == 57 || i7 == 58 || i7 == 59 || i7 == 60 || i7 == 80 || i7 == 33)) {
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
        String L02 = oo6.L0(2131743334);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        ti9 ti9Var = this.f;
        ti9Var.setPadding(0, 0, 0, 0);
        ti9Var.setScaleX(1.0f);
        ti9Var.setScaleY(1.0f);
        rh1 rh1Var2 = this.b;
        rh1Var2.setTextSize(1, 15.0f);
        vg0 vg0Var = this.h;
        vg0Var.setVisibility(8);
        rh1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = an.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rh1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = an.M(13.0f);
        layoutParams.bottomMargin = 0;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ti9Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = an.M(3.0f);
        layoutParams2.width = an.M(54.0f);
        layoutParams2.height = -2;
        rh1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new ace(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new bce((byte) 0));
            movementMethod = null;
        }
        rh1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i8 = this.y;
        int i9 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                X2 = oo6.L0(2131744809);
                CharSequence U2 = an.U2(oo6.L0(2131744808), runnable);
                this.Q = null;
                this.K = 4000L;
                L0 = U2;
                i4 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                X2 = oo6.L0(2131745784);
                L0 = oo6.Y(2131745769, "ReportSentInfo", new Object[0]);
                this.K = 4000L;
                i4 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    TLRPC.User user = (TLRPC.User) obj;
                    SpannableStringBuilder X22 = xg2.W((TLRPC.Chat) obj2) ? an.X2(oo6.Y(2131742924, "VoipChannelInvitedUser", nee.j(user))) : an.X2(oo6.Y(2131742816, "VoipGroupInvitedUser", nee.j(user)));
                    je0 je0Var = new je0();
                    je0Var.s(an.M(12.0f));
                    je0Var.q(user);
                    vg0Var.g(user, je0Var);
                    vg0Var.setVisibility(0);
                    this.K = 3000L;
                    X2 = X22;
                } else if (i == 44) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) obj;
                        X2 = xg2.W(chat) ? an.X2(oo6.Z(2131742895, nee.j(user2))) : an.X2(oo6.Z(2131742872, nee.j(user2)));
                    } else if (obj instanceof TLRPC.Chat) {
                        boolean W = xg2.W(chat);
                        String str2 = ((TLRPC.Chat) obj).title;
                        X2 = W ? an.X2(oo6.Z(2131742932, str2)) : an.X2(oo6.Z(2131742889, str2));
                    } else {
                        X2 = "";
                    }
                    je0 je0Var2 = new je0();
                    je0Var2.s(an.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    je0Var2.o(tLObject);
                    vg0Var.g(tLObject, je0Var2);
                    vg0Var.setVisibility(0);
                    this.K = 3000L;
                } else if (i == 37) {
                    je0 je0Var3 = new je0();
                    je0Var3.s(an.M(12.0f));
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user3 = (TLRPC.User) obj;
                        je0Var3.q(user3);
                        vg0Var.g(user3, je0Var3);
                        str = a03.n(user3.first_name, user3.last_name);
                    } else {
                        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                        je0Var3.p(chat2);
                        vg0Var.g(chat2, je0Var3);
                        str = chat2.title;
                    }
                    if (xg2.W((TLRPC.Chat) obj2)) {
                        i5 = 0;
                        X2 = an.X2(oo6.Y(2131742896, "VoipChannelUserChanged", str));
                    } else {
                        i5 = 0;
                        X2 = an.X2(oo6.Y(2131742757, "VoipGroupUserChanged", str));
                    }
                    vg0Var.setVisibility(i5);
                    this.K = 3000L;
                } else {
                    if (i == 33) {
                        X2 = oo6.L0(2131742834);
                        this.K = 3000L;
                        rh1Var = rh1Var2;
                        i4 = R.raw.voip_invite;
                    } else {
                        byte b = 10;
                        if (i == 77) {
                            X2 = (CharSequence) obj;
                            this.K = 5000L;
                            if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                                rh1Var = rh1Var2;
                            } else {
                                setOnTouchListener(null);
                                rh1Var = rh1Var2;
                                rh1Var.setMovementMethod(null);
                                setOnClickListener(new kkd(this, (TLRPC.Message) obj2, b));
                            }
                            i4 = R.raw.payment_success;
                        } else {
                            rh1Var = rh1Var2;
                            if (i == 30) {
                                X2 = an.X2(oo6.Y(2131742759, "VoipGroupUserCantNowSpeak", obj instanceof TLRPC.User ? nee.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                this.K = 3000L;
                            } else if (i == 35) {
                                X2 = an.X2(oo6.Y(2131742758, "VoipGroupUserCantNowSpeakForYou", obj instanceof TLRPC.User ? nee.j((TLRPC.User) obj) : obj instanceof TLRPC.Chat ? ((TLRPC.Chat) obj).title : ""));
                                this.K = 3000L;
                            } else {
                                if (i == 31) {
                                    X2 = an.X2(oo6.Y(2131742761, "VoipGroupUserCanNowSpeak", obj instanceof TLRPC.User ? nee.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                    this.K = 3000L;
                                } else if (i == 38) {
                                    X2 = obj instanceof TLRPC.Chat ? an.X2(oo6.Y(2131742749, "VoipGroupYouCanNowSpeakIn", ((TLRPC.Chat) obj).title)) : an.X2(oo6.L0(2131742750));
                                    this.K = 3000L;
                                    i4 = R.raw.voip_allow_talk;
                                } else if (i == 42) {
                                    X2 = xg2.W((TLRPC.Chat) obj) ? an.X2(oo6.L0(2131742905)) : an.X2(oo6.L0(2131742780));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_mute;
                                } else if (i == 43) {
                                    X2 = xg2.W((TLRPC.Chat) obj) ? an.X2(oo6.L0(2131742904)) : an.X2(oo6.L0(2131742779));
                                    this.K = 3000L;
                                    i4 = R.raw.ic_unmute;
                                } else {
                                    int i10 = this.O;
                                    if (i10 == 39 || i10 == 100) {
                                        X2 = an.X2(oo6.L0(i10 == 39 ? 2131742842 : 2131742753));
                                        this.K = 3000L;
                                        i4 = R.raw.voip_record_start;
                                    } else if (i10 == 40 || i10 == 101) {
                                        String L03 = oo6.L0(i10 == 40 ? 2131742843 : 2131742754);
                                        this.K = 4000L;
                                        rh1Var.setMovementMethod(new wm((byte) 0));
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                        int indexOf = L03.indexOf("**");
                                        int lastIndexOf = L03.lastIndexOf("**");
                                        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                            try {
                                                spannableStringBuilder.setSpan(new dbe("tg://openmessage?user_id=" + aee.h(i8).e()), indexOf, lastIndexOf - 2, 33);
                                            } catch (Exception e) {
                                                lk4.f(e);
                                            }
                                        }
                                        i4 = R.raw.voip_record_saved;
                                        X2 = spannableStringBuilder;
                                    } else if (i == 36) {
                                        X2 = an.X2(oo6.Y(2131742760, "VoipGroupUserCanNowSpeakForYou", obj instanceof TLRPC.User ? nee.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                        this.K = 3000L;
                                    } else if (i == 32 || i == 102) {
                                        String j2 = obj instanceof TLRPC.User ? nee.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title;
                                        X2 = i == 102 ? an.X2(oo6.Z(2131742869, j2)) : an.X2(oo6.Z(2131742789, j2));
                                        this.K = 3000L;
                                        i4 = R.raw.ic_ban;
                                    } else if (i == 9 || i == 10) {
                                        TLRPC.User user4 = (TLRPC.User) obj;
                                        X2 = i == 9 ? an.X2(oo6.Y(2131751218, "EditAdminTransferChannelToast", nee.j(user4))) : an.X2(oo6.Y(2131751217, "EditAdminTransferGroupToast", nee.j(user4)));
                                        i4 = R.raw.contact_check;
                                    } else {
                                        if (i == 8) {
                                            X2 = oo6.Y(2131747399, "NowInContacts", nee.j((TLRPC.User) obj));
                                        } else if (i == 87) {
                                            X2 = oo6.Z(2131746174, new Object[0]);
                                        } else if (i == 22) {
                                            if (cm3.D(longValue)) {
                                                X2 = obj == null ? oo6.L0(2131748349) : oo6.L0(2131748348);
                                            } else {
                                                TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(-longValue));
                                                X2 = (!xg2.T(O0) || O0.megagroup) ? obj == null ? oo6.L0(2131748351) : oo6.L0(2131748350) : obj == null ? oo6.L0(2131748353) : oo6.L0(2131748352);
                                            }
                                        } else if (i == 23) {
                                            X2 = oo6.L0(2131752118);
                                        } else {
                                            if (i == 6) {
                                                X2 = oo6.L0(2131754122);
                                                L0 = oo6.L0(2131754121);
                                                i4 = R.raw.chats_swipearchive;
                                                i9 = 48;
                                            } else {
                                                if (i10 == 13) {
                                                    X2 = oo6.L0(2131746008);
                                                    L0 = oo6.L0(2131746007);
                                                    i4 = R.raw.wallet_congrats;
                                                } else {
                                                    if (i10 != 14) {
                                                        if (i == 7) {
                                                            X2 = oo6.L0(2131754105);
                                                            if (wp7.w1(i8).L0.isEmpty()) {
                                                                L0 = oo6.L0(2131754104);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        } else if (i == 20 || i == 21) {
                                                            cp7 cp7Var = (cp7) obj2;
                                                            Spannable O5 = hh7.O5(o24.l(cp7Var.b, rh1Var.getPaint().getFontMetricsInt(), false), cp7Var.c, rh1Var.getPaint().getFontMetricsInt(), false);
                                                            this.a = cp7Var.n ? (byte) 26 : (byte) 0;
                                                            if (longValue != 0) {
                                                                if (cm3.B(longValue)) {
                                                                    longValue = wp7.w1(i8).c1(Integer.valueOf(cm3.h(longValue))).user_id;
                                                                }
                                                                if (cm3.D(longValue)) {
                                                                    TLRPC.User b2 = wp7.w1(i8).b2(Long.valueOf(longValue));
                                                                    String j3 = nee.j(b2);
                                                                    if (nee.D(b2)) {
                                                                        j3 = oo6.L0(2131745463);
                                                                    } else if (nee.B(b2)) {
                                                                        j3 = oo6.L0(2131745828);
                                                                    }
                                                                    W22 = i == 20 ? an.W2(oo6.U(2131750616, j3, O5)) : an.W2(oo6.U(2131750615, j3, O5));
                                                                } else {
                                                                    TLRPC.Chat O02 = wp7.w1(i8).O0(Long.valueOf(-longValue));
                                                                    W22 = i == 20 ? an.W2(oo6.U(2131750722, O02.title, O5)) : an.W2(oo6.U(2131750721, O02.title, O5));
                                                                }
                                                                W2 = W22;
                                                            } else {
                                                                W2 = i == 20 ? an.W2(oo6.U(2131750718, oo6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), O5)) : an.W2(oo6.U(2131750717, oo6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), O5));
                                                            }
                                                            i4 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                            X2 = W2;
                                                        } else if (i == 19) {
                                                            X2 = this.W;
                                                            i4 = R.raw.ic_delete;
                                                        } else if (i == 82) {
                                                            X2 = oo6.L0(((f17) obj).b ? 2131753907 : 2131753912);
                                                            i4 = 0;
                                                        } else if (i == 78 || i == 79) {
                                                            int intValue = ((Integer) obj).intValue();
                                                            X2 = i == 78 ? oo6.G(intValue, "PinnedDialogsCount", new Object[0]) : oo6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                            i4 = this.O == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                            if (obj2 instanceof Integer) {
                                                                this.K = ((Integer) obj2).intValue();
                                                            }
                                                        } else {
                                                            X2 = i == 3 ? oo6.L0(2131752170) : oo6.L0(2131752104);
                                                            if (wp7.w1(i8).L0.isEmpty()) {
                                                                L0 = oo6.L0(2131752169);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append((Object) rh1Var.getText());
                                                        sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                        an.k2(sb.toString());
                                                        if (!e()) {
                                                            int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                            if (measuredWidth == 0) {
                                                                measuredWidth = an.q.x;
                                                            }
                                                            measureChildWithMargins(textView3, g09.g(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                            this.r = an.M(37.0f) + textView3.getMeasuredHeight();
                                                        } else if (c()) {
                                                            this.r = an.M(52.0f);
                                                        } else if (getParent() instanceof ViewGroup) {
                                                            ViewGroup viewGroup = (ViewGroup) getParent();
                                                            int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                            if (measuredWidth2 <= 0) {
                                                                measuredWidth2 = an.q.x;
                                                            }
                                                            View view = rh1Var;
                                                            measureChildWithMargins(view, g09.g(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                            int measuredHeight = view.getMeasuredHeight();
                                                            int i11 = this.O;
                                                            int M2 = an.M((i11 == 16 || i11 == 17 || i11 == 18 || i11 == 84 || i11 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                            this.r = M2;
                                                            int i12 = this.O;
                                                            if (i12 == 18) {
                                                                this.r = Math.max(M2, an.M(52.0f));
                                                            } else if (i12 == 25) {
                                                                this.r = Math.max(M2, an.M(50.0f));
                                                            } else if (z) {
                                                                this.r = M2 - an.M(8.0f);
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
                                                    X2 = oo6.L0(2131746006);
                                                    L0 = oo6.L0(2131746005);
                                                    i4 = R.raw.wallet_science;
                                                }
                                                i9 = 44;
                                            }
                                            rh1Var.setText(X2);
                                            if (i4 == 0) {
                                                ti9Var.e(i4, i9, i9);
                                                qi9 animatedDrawable = ti9Var.getAnimatedDrawable();
                                                animatedDrawable.h = false;
                                                animatedDrawable.L(animatedDrawable.o());
                                                ti9Var.setVisibility(0);
                                                ti9Var.setProgress(0.0f);
                                                ti9Var.d();
                                            } else {
                                                ti9Var.setVisibility(8);
                                            }
                                            if (L0 == null) {
                                                layoutParams.leftMargin = an.M(58.0f);
                                                layoutParams.topMargin = an.M(6.0f);
                                                layoutParams.rightMargin = an.M(8.0f);
                                                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = an.M(8.0f);
                                                textView3.setText(L0);
                                                textView3.setVisibility(0);
                                                rh1Var.setTextSize(1, 14.0f);
                                                rh1Var.setTypeface(an.o());
                                                i6 = 8;
                                            } else {
                                                layoutParams.leftMargin = an.M(58.0f);
                                                layoutParams.topMargin = an.M(13.0f);
                                                layoutParams.rightMargin = an.M(8.0f);
                                                i6 = 8;
                                                textView3.setVisibility(8);
                                                rh1Var.setTextSize(1, 15.0f);
                                                rh1Var.setTypeface(Typeface.DEFAULT);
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
                    rh1Var.setText(X2);
                    if (i4 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i6);
                }
                rh1Var = rh1Var2;
                i4 = 0;
                L0 = null;
                rh1Var.setText(X2);
                if (i4 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i6);
            }
            rh1Var = rh1Var2;
            rh1Var.setText(X2);
            if (i4 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i6);
        } else {
            rh1Var = rh1Var2;
            int i13 = this.O;
            bqd bqdVar = this.c0;
            if (i13 == 45 || i13 == 46 || i13 == 47 || i13 == 52 || i13 == 53 || i13 == 54 || i13 == 55 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 71 || i13 == 70 || i13 == 75 || i13 == 76 || i13 == 41 || i13 == 78 || i13 == 79 || i13 == 61 || i13 == 80) {
                imageView.setVisibility(8);
                ti9Var.setVisibility(0);
                rh1Var.setTypeface(Typeface.DEFAULT);
                int i14 = this.O;
                long j4 = -1;
                if (i14 == 76) {
                    rh1Var.setText(oo6.L0(2131752824));
                    ti9Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = an.M(9.0f);
                    rh1Var.setTextSize(1, 14.0f);
                    textView = textView2;
                    z = true;
                } else {
                    z = true;
                    if (i14 == 75) {
                        rh1Var.setText(oo6.L0(2131749218));
                        ti9Var.e(R.raw.chats_infotip, 36, 36);
                        layoutParams.topMargin = an.M(9.0f);
                        rh1Var.setTextSize(1, 14.0f);
                    } else {
                        if (i == 70) {
                            int intValue2 = ((Integer) obj2).intValue();
                            textView3.setSingleLine(false);
                            rh1Var.setText(oo6.Y(2131753808, "AutoDeleteHintOnText", oo6.c0(intValue2)));
                            ti9Var.e(R.raw.fire_on, 36, 36);
                            layoutParams.topMargin = an.M(9.0f);
                            this.K = 4000L;
                            ti9Var.setPadding(0, 0, 0, an.M(3.0f));
                        } else {
                            if (i14 == 71) {
                                rh1Var.setText(oo6.L0(2131753809));
                                ti9Var.e(R.raw.fire_off, 36, 36);
                                rh1Var.setTextSize(1, 14.0f);
                                this.K = 3000L;
                                ti9Var.setPadding(0, 0, 0, an.M(4.0f));
                            } else if (i14 == 45) {
                                rh1Var.setText(oo6.L0(2131748886));
                                ti9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = an.M(9.0f);
                                z = true;
                                rh1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 46) {
                                rh1Var.setText(oo6.L0(2131748885));
                                ti9Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = an.M(9.0f);
                                rh1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 47) {
                                rh1Var.setText(oo6.L0(2131748863));
                                ti9Var.e(R.raw.imported, 36, 36);
                                ti9Var.setPadding(0, 0, 0, an.M(5.0f));
                                layoutParams.topMargin = an.M(9.0f);
                                rh1Var.setTextSize(1, 14.0f);
                            } else {
                                if (i14 == 52 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 80) {
                                    textView = textView2;
                                    if (!an.H3()) {
                                        return;
                                    }
                                    int i15 = this.O;
                                    if (i15 == 80) {
                                        rh1Var.setText(oo6.L0(2131751126));
                                    } else if (i15 == 60) {
                                        rh1Var.setText(oo6.L0(2131746860));
                                    } else if (i15 == 56) {
                                        rh1Var.setText(oo6.L0(2131743114));
                                    } else if (i15 == 57) {
                                        rh1Var.setText(oo6.L0(2131749004));
                                    } else if (i15 == 52) {
                                        rh1Var.setText(oo6.L0(2131748228));
                                    } else if (i15 == 59) {
                                        rh1Var.setText(oo6.L0(2131748560));
                                        i2 = R.raw.voip_invite;
                                        ti9Var.e(i2, 30, 30);
                                        this.K = 3000L;
                                        rh1Var.setTextSize(1, 15.0f);
                                    } else {
                                        rh1Var.setText(oo6.L0(2131743643));
                                    }
                                    i2 = R.raw.copy;
                                    ti9Var.e(i2, 30, 30);
                                    this.K = 3000L;
                                    rh1Var.setTextSize(1, 15.0f);
                                } else if (i14 == 54) {
                                    rh1Var.setText(oo6.L0(2131752267));
                                    ti9Var.e(R.raw.silent_unmute, 30, 30);
                                    this.K = 3000L;
                                    rh1Var.setTextSize(1, 15.0f);
                                } else {
                                    textView = textView2;
                                    if (i14 == 55) {
                                        rh1Var.setText(oo6.L0(2131752268));
                                        ti9Var.e(R.raw.silent_mute, 30, 30);
                                        this.K = 3000L;
                                        rh1Var.setTextSize(1, 15.0f);
                                    } else if (i14 == 41) {
                                        if (obj2 != null) {
                                            rh1Var.setText(an.X2(oo6.Y(2131748829, "InvLinkToChats", oo6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        } else if (longValue == aee.h(i8).n) {
                                            rh1Var.setText(an.X2(oo6.L0(2131748827)));
                                        } else if (cm3.y(longValue)) {
                                            rh1Var.setText(an.X2(oo6.Y(2131748828, "InvLinkToGroup", wp7.w1(i8).O0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            rh1Var.setText(an.X2(oo6.Y(2131748826, "InvLinkToUser", nee.j(wp7.w1(i8).b2(l)))));
                                        }
                                        ti9Var.e(R.raw.contact_check, 36, 36);
                                        this.K = 3000L;
                                    } else if (i14 == 53) {
                                        Integer num = (Integer) obj;
                                        if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                            int intValue3 = ((Integer) obj2).intValue();
                                            if (num.intValue() == 1) {
                                                rh1Var.setText(an.X2(oo6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                            } else {
                                                rh1Var.setText(an.X2(oo6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                            }
                                            ti9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == aee.h(i8).n) {
                                            if (num.intValue() == 1) {
                                                rh1Var = rh1Var;
                                                rh1Var.setText(an.U2(oo6.L0(2131750378), new wd((byte) 15)));
                                            } else {
                                                rh1Var = rh1Var;
                                                rh1Var.setText(an.U2(oo6.L0(2131750371), new wd((byte) 15)));
                                            }
                                            ti9Var.e(R.raw.saved_messages, 30, 30);
                                            this.K = 3000L;
                                        } else {
                                            rh1Var = rh1Var;
                                            if (cm3.y(longValue)) {
                                                TLRPC.Chat O03 = wp7.w1(i8).O0(Long.valueOf(-longValue));
                                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                                String i16 = xg2.p0(O03) ? ix4.i(i8, O03, false) : null;
                                                if (num.intValue() == 1) {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : O03.title;
                                                    }
                                                    rh1Var.setText(an.X2(oo6.Y(2131750382, "FwdMessageToGroup", i16)));
                                                } else {
                                                    if (i16 == null) {
                                                        i16 = tL_forumTopic != null ? tL_forumTopic.title : O03.title;
                                                    }
                                                    rh1Var.setText(an.X2(oo6.Y(2131750375, "FwdMessagesToGroup", i16)));
                                                }
                                            } else {
                                                TLRPC.User b22 = wp7.w1(i8).b2(l);
                                                if (num.intValue() == 1) {
                                                    rh1Var.setText(an.X2(oo6.Y(2131750377, "FwdMessageToUser", nee.j(b22))));
                                                } else {
                                                    rh1Var.setText(an.X2(oo6.Y(2131750370, "FwdMessagesToUser", nee.j(b22))));
                                                }
                                            }
                                            ti9Var.e(R.raw.forward, 30, 30);
                                        }
                                        j4 = 300;
                                        this.K = 3000L;
                                    } else if (i14 == 61) {
                                        if (obj2 != null) {
                                            rh1Var.setText(an.X2(oo6.Y(2131753691, "BackgroundToChats", oo6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                            ti9Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == aee.h(i8).n) {
                                            rh1Var.setText(an.X2(oo6.L0(2131753689)));
                                            ti9Var.e(R.raw.saved_messages, 30, 30);
                                        } else {
                                            if (cm3.y(longValue)) {
                                                rh1Var.setText(an.X2(oo6.Y(2131753690, "BackgroundToGroup", wp7.w1(i8).O0(Long.valueOf(-longValue)).title)));
                                            } else {
                                                rh1Var.setText(an.X2(oo6.Y(2131753688, "BackgroundToUser", nee.j(wp7.w1(i8).b2(l)))));
                                            }
                                            ti9Var.e(R.raw.forward, 30, 30);
                                        }
                                        this.K = 3000L;
                                    }
                                }
                                j = j4;
                                i3 = 8;
                                z = false;
                                textView3.setVisibility(i3);
                                hrd.X(textView, fqd.pj, bqdVar);
                                linearLayout.setVisibility(i3);
                                layoutParams.leftMargin = an.M(58.0f);
                                layoutParams.rightMargin = an.M(8.0f);
                                ti9Var.setProgress(0.0f);
                                ti9Var.d();
                                if (j > 0) {
                                    ti9Var.postDelayed(new u6e(this, (byte) 6), j);
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((Object) rh1Var.getText());
                                if (textView3.getVisibility() == 0) {
                                }
                                sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                an.k2(sb2.toString());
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
                            hrd.X(textView, fqd.pj, bqdVar);
                            linearLayout.setVisibility(i3);
                            layoutParams.leftMargin = an.M(58.0f);
                            layoutParams.rightMargin = an.M(8.0f);
                            ti9Var.setProgress(0.0f);
                            ti9Var.d();
                            if (j > 0) {
                            }
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append((Object) rh1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            an.k2(sb22.toString());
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
                        hrd.X(textView, fqd.pj, bqdVar);
                        linearLayout.setVisibility(i3);
                        layoutParams.leftMargin = an.M(58.0f);
                        layoutParams.rightMargin = an.M(8.0f);
                        ti9Var.setProgress(0.0f);
                        ti9Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb222 = new StringBuilder();
                        sb222.append((Object) rh1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        an.k2(sb222.toString());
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
                hrd.X(textView, fqd.pj, bqdVar);
                linearLayout.setVisibility(i3);
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.rightMargin = an.M(8.0f);
                ti9Var.setProgress(0.0f);
                ti9Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) rh1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                an.k2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i13 == 24 || i13 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                TLRPC.User user5 = (TLRPC.User) obj2;
                imageView.setVisibility(8);
                ti9Var.setVisibility(0);
                if (intValue4 != 0) {
                    rh1Var.setTypeface(an.o());
                    rh1Var.setTextSize(1, 14.0f);
                    ti9Var.a.clear();
                    int i17 = fqd.qj;
                    i(i17, "BODY", false);
                    i(i17, "Wibe Big", false);
                    i(i17, "Wibe Big 3", false);
                    i(i17, "Wibe Small", false);
                    rh1Var.setText(oo6.L0(2131746180));
                    ti9Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (user5 != null) {
                        textView3.setText(oo6.Y(2131746178, "ProximityAlertSetInfoUser", nee.j(user5), oo6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(oo6.Y(2131746179, "ProximityAlertSetInfoGroup2", oo6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = an.M(6.0f);
                } else {
                    rh1Var.setTypeface(Typeface.DEFAULT);
                    rh1Var.setTextSize(1, 15.0f);
                    ti9Var.a.clear();
                    int i18 = fqd.qj;
                    i(i18, "Body Main", false);
                    i(i18, "Body Top", false);
                    i(i18, "Line", false);
                    i(i18, "Curve Big", false);
                    i(i18, "Curve Small", false);
                    layoutParams.topMargin = an.M(14.0f);
                    rh1Var.setText(oo6.L0(2131746181));
                    ti9Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    hrd.X(textView2, fqd.pj, bqdVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = an.M(58.0f);
                ti9Var.setProgress(0.0f);
                ti9Var.d();
            } else if (i13 == 11) {
                rh1Var.setText(oo6.L0(2131753840));
                ti9Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.topMargin = an.M(6.0f);
                textView3.setText(((TLRPC.TL_authorization) obj).app_name);
                textView3.setVisibility(0);
                rh1Var.setTextSize(1, 14.0f);
                rh1Var.setTypeface(an.o());
                hrd.X(textView2, fqd.j7, bqdVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                ti9Var.setVisibility(0);
                ti9Var.setProgress(0.0f);
                ti9Var.d();
            } else if (i13 == 15) {
                this.K = 10000L;
                textView2.setText(oo6.L0(2131747382));
                rh1Var.setText(oo6.L0(2131750725));
                ti9Var.e(R.raw.filter_new, 36, 36);
                int M3 = an.M(26.0f) + ((int) Math.ceil(g09.e(textView2, textView2.getPaint())));
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = an.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L04 = oo6.L0(2131750726);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new dbe("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                ti9Var.setVisibility(0);
                ti9Var.setProgress(0.0f);
                ti9Var.d();
            } else if (i13 == 16 || i13 == 17) {
                this.K = 4000L;
                rh1Var.setTextSize(1, 14.0f);
                rh1Var.setGravity(16);
                rh1Var.setMinHeight(an.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    rh1Var.setText(an.X2(oo6.L0(2131751373)));
                    ti9Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        rh1Var.setText(an.X2(oo6.L0(2131751601)));
                    } else {
                        String K0 = oo6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            rh1Var.setText(o24.l(oo6.Y(2131751374, "DiceEmojiInfo", str3), rh1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            rh1Var.setText(o24.l(K0, rh1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    ti9Var.setImageDrawable(o24.g(str3));
                    ti9Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = an.M(14.0f);
                    layoutParams.bottomMargin = an.M(14.0f);
                    layoutParams2.leftMargin = an.M(14.0f);
                    layoutParams2.width = an.M(26.0f);
                    layoutParams2.height = an.M(26.0f);
                }
                textView2.setText(oo6.L0(2131745183));
                if (this.O == 16) {
                    M = an.M(26.0f) + ((int) Math.ceil(g09.e(textView2, textView2.getPaint())));
                    textView2.setVisibility(0);
                    hrd.X(textView2, fqd.pj, bqdVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    M = an.M(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.rightMargin = M;
                layoutParams.topMargin = an.M(6.0f);
                layoutParams.bottomMargin = an.M(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                ti9Var.setVisibility(0);
            } else if (i13 == 18) {
                this.K = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                rh1Var.setTextSize(1, 14.0f);
                rh1Var.setGravity(16);
                rh1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.rightMargin = an.M(8.0f);
                layoutParams.topMargin = an.M(6.0f);
                layoutParams.bottomMargin = an.M(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int M4 = an.M(8.0f);
                layoutParams2.bottomMargin = M4;
                layoutParams2.topMargin = M4;
                ti9Var.setVisibility(0);
                ti9Var.e(R.raw.chats_infotip, 36, 36);
                ti9Var.setProgress(0.0f);
                ti9Var.d();
                rh1Var.setMovementMethod(new wm((byte) 0));
            } else if (i13 == 12) {
                rh1Var.setText(oo6.L0(2131751933));
                ti9Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.rightMargin = an.M(48.0f);
                layoutParams.topMargin = an.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = an.M(48.0f);
                String L05 = oo6.L0(2131751932);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new dbe("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                ti9Var.setVisibility(0);
            } else if (i13 == 84) {
                rh1Var.setVisibility(0);
                rh1Var.setTextSize(1, 15.0f);
                rh1Var.setTypeface(Typeface.DEFAULT);
                rh1Var.setText(an.X2(oo6.L0(2131743304)));
                ti9Var.setVisibility(0);
                ti9Var.e(R.raw.voice_to_text, 36, 36);
                ti9Var.setProgress(0.0f);
                ti9Var.d();
                textView2.setText(oo6.L0(2131746599));
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.rightMargin = an.M(26.0f) + ((int) Math.ceil(g09.e(textView2, textView2.getPaint())));
                int M5 = an.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                vg0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i13 == 85) {
                rh1Var.setVisibility(0);
                rh1Var.setTextSize(1, 15.0f);
                rh1Var.setTypeface(an.o());
                rh1Var.setText(oo6.L0(2131743755));
                ti9Var.setVisibility(0);
                ti9Var.e(R.raw.hint_swipe_reply, 64, 64);
                ti9Var.setProgress(0.0f);
                ti9Var.d();
                textView3.setVisibility(0);
                textView3.setText(oo6.L0(2131743754));
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.rightMargin = an.M(26.0f) + ((int) Math.ceil(g09.e(textView2, textView2.getPaint())));
                layoutParams.topMargin = an.M(6.0f);
                layoutParams.height = -2;
                vg0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i13 == 90 || i13 == 91 || i13 == 92 || i13 == 93 || i13 == 94) {
                switch (i13) {
                    case q28.a1 /* 90 */:
                        rh1Var.setText(oo6.G((int) jq0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case q28.b1 /* 91 */:
                        rh1Var.setText(oo6.L0(2131753227));
                        break;
                    case q28.c1 /* 92 */:
                        rh1Var.setText(oo6.G((int) jq0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case q28.d1 /* 93 */:
                        rh1Var.setText(an.X2(oo6.G(jq0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case q28.e1 /* 94 */:
                        rh1Var.setText(oo6.L0(2131753288));
                        break;
                }
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.rightMargin = an.M(8.0f);
                rh1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                rh1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                ti9Var.setVisibility(0);
                ti9Var.e(R.raw.chats_infotip, 36, 36);
                ti9Var.setProgress(0.0f);
                ti9Var.d();
            } else {
                int i19 = 2;
                if (i13 != 2) {
                    if (i13 == 4) {
                        i19 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = an.M(58.0f);
                        f17 f17Var = (f17) obj;
                        rh1Var.setText(oo6.L0(f17Var.b ? 2131753907 : 2131753912));
                        linearLayout.setVisibility(0);
                        rh1Var.setTextSize(1, 15.0f);
                        rh1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        vg0Var.setVisibility(0);
                        vg0Var.setRoundRadius(an.M(2.0f));
                        String str4 = f17Var.c;
                        if (str4 != null) {
                            vg0Var.p(str4, null, fqd.L4);
                        } else if (f17Var.I != null) {
                            vg0Var.s(f17Var.J, f17Var.K, true);
                            boolean z3 = f17Var.b;
                            int i20 = f17Var.C;
                            if (z3) {
                                StringBuilder l2 = uwb.l(i20, "vthumb://", ":");
                                l2.append(f17Var.I);
                                vg0Var.p(l2.toString(), null, fqd.L4);
                            } else {
                                StringBuilder l3 = uwb.l(i20, "thumb://", ":");
                                l3.append(f17Var.I);
                                vg0Var.p(l3.toString(), null, fqd.L4);
                            }
                        } else {
                            vg0Var.setImageDrawable(fqd.L4);
                        }
                    } else {
                        layoutParams.leftMargin = an.M(45.0f);
                        layoutParams.topMargin = an.M(13.0f);
                        layoutParams.rightMargin = 0;
                        rh1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        rh1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        ti9Var.setVisibility(8);
                        int i21 = this.O;
                        if (i21 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = an.M(26.0f) + ((int) Math.ceil(g09.e(textView2, textView2.getPaint())));
                                layoutParams.leftMargin = an.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = an.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = an.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                rh1Var.setText(oo6.Y(2131750581, "FolderLinkDeletedTitle", str5));
                                rh1Var.setTypeface(an.o());
                                textView3.setVisibility(0);
                                textView3.setText(oo6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                rh1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                rh1Var.setText(an.X2(oo6.Y(2131750585, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i21 == 81 || i21 == 0 || i21 == 26) {
                            rh1Var.setText(oo6.L0(2131748935));
                        } else if (i21 == 27) {
                            rh1Var.setText(oo6.L0(2131752103));
                        } else if (i21 == 95) {
                            if (cm3.y(longValue)) {
                                TLRPC.Chat O04 = wp7.w1(i8).O0(Long.valueOf(-longValue));
                                if (xg2.p0(O04)) {
                                    rh1Var.setText(oo6.L0(2131747983));
                                } else if (!xg2.T(O04) || O04.megagroup) {
                                    rh1Var.setText(oo6.L0(2131749072));
                                } else {
                                    rh1Var.setText(oo6.L0(2131752319));
                                }
                            } else {
                                rh1Var.setText(oo6.L0(2131752166));
                            }
                        } else if (cm3.y(longValue)) {
                            TLRPC.Chat O05 = wp7.w1(i8).O0(Long.valueOf(-longValue));
                            if (xg2.p0(O05)) {
                                rh1Var.setText(oo6.L0(2131747983));
                            } else if (!xg2.T(O05) || O05.megagroup) {
                                rh1Var.setText(oo6.L0(2131749091));
                            } else {
                                rh1Var.setText(oo6.L0(2131752350));
                            }
                        } else {
                            rh1Var.setText(oo6.L0(2131752166));
                        }
                        if (this.O != 81) {
                            for (int i22 = 0; i22 < arrayList.size(); i22++) {
                                wp7 w1 = wp7.w1(i8);
                                long longValue2 = ((Long) arrayList.get(i22)).longValue();
                                int i23 = this.O;
                                w1.a(longValue2, i23 == 0 || i23 == 26);
                            }
                        }
                    }
                }
                if (i == i19) {
                    rh1Var.setText(oo6.L0(2131752170));
                } else {
                    rh1Var.setText(oo6.L0(2131752104));
                }
                layoutParams.leftMargin = an.M(58.0f);
                layoutParams.topMargin = an.M(13.0f);
                layoutParams.rightMargin = 0;
                rh1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                rh1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                ti9Var.setVisibility(0);
                ti9Var.e(R.raw.chats_archived, 36, 36);
                ti9Var.setProgress(0.0f);
                ti9Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) rh1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        an.k2(sb22222.toString());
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
            float measuredHeight = (getMeasuredHeight() - this.l0) + this.h0 + an.M(1.0f);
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
                    canvas.translate(rectF.centerX() - (this.N / 2), (an.M(10.0f) * this.k0) + an.M(17.2f));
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
                canvas.translate(rectF.centerX() - (this.N / 2), dd9.d(1.0f, this.k0, an.M(10.0f), an.M(17.2f)));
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
            setTranslationY(((this.l0 - this.h0) + an.M(8.0f)) - this.T);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.l0 != f) {
            this.l0 = f;
            setTranslationY(((f - this.h0) + an.M(8.0f)) - this.T);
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

    @Override // ypd
    public final void updateColors() {
        bqd bqdVar;
        ArrayList arrayList = this.e0;
        try {
            if (this.d0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                bqdVar = this.c0;
                if (i >= size) {
                    break;
                }
                int u0 = fqd.u0(((Integer) this.f0.get(i)).intValue(), bqdVar);
                ti9 ti9Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.g0.get(i)).booleanValue()) {
                    u0 |= -16777216;
                }
                ti9Var.h(u0, str);
                i++;
            }
            Paint paint = this.I;
            int i2 = fqd.qj;
            paint.setColor(fqd.u0(i2, bqdVar));
            this.H.setColor(fqd.u0(i2, bqdVar));
            fqd.B1(fqd.u0(fqd.oj, bqdVar), this.b0);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                fqd.G1(linearLayout.getBackground(), fqd.u0(fqd.pj, bqdVar) & 587202559, true);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(atd atdVar, Context context) {
        this(context, atdVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
