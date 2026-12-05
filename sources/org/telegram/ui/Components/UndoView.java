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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
@Deprecated
/* loaded from: classes2.dex */
public class UndoView extends FrameLayout implements evb {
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
    public final hvb W;
    public byte a;
    public boolean a0;
    public final uf1 b;
    public final ArrayList b0;
    public final TextView c;
    public final ArrayList c0;
    public final TextView d;
    public final ArrayList d0;
    public final ImageView e;
    public int e0;
    public final x89 f;
    public StaticLayout f0;
    public StaticLayout g0;
    public final bf0 h;
    public float h0;
    public float i0;
    public final LinearLayout n;
    public int r;
    public final org.telegram.ui.ActionBar.e s;
    public Object w;
    public Object x;
    public final int y;

    public UndoView(Context context, org.telegram.ui.ActionBar.e eVar, boolean z, hvb hvbVar) {
        super(context);
        this.a = (byte) 0;
        this.y = nic.t0;
        this.L = -1;
        this.U = 1;
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = pl.M(8.0f);
        this.h0 = 1.0f;
        this.W = hvbVar;
        this.s = eVar;
        this.S = z;
        uf1 uf1Var = new uf1(this, context, hvbVar);
        this.b = uf1Var;
        uf1Var.setTextSize(1, 15.0f);
        int i = lvb.yj;
        jwb.X(uf1Var, i, hvbVar);
        int i2 = lvb.xj;
        jwb.G(uf1Var, i2, hvbVar);
        uf1Var.setMovementMethod(new sgc(this));
        addView(uf1Var, j0f.d(-2, -2.0f, 51, 45.0f, 13.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        jwb.X(textView, i, hvbVar);
        jwb.G(textView, i2, hvbVar);
        textView.setHighlightColor(0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMovementMethod(new ll((byte) 0));
        addView(textView, j0f.d(-2, -2.0f, 51, 58.0f, 27.0f, 8.0f, 0.0f));
        x89 x89Var = new x89(context);
        this.f = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        int i3 = lvb.wj;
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
        addView(x89Var, j0f.d(54, -2.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        this.h = bf0Var;
        bf0Var.setRoundRadius(pl.M(15.0f));
        addView(bf0Var, j0f.d(30, 30.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(lvb.Y(lvb.v0(i2, hvbVar) & 587202559, pl.M(2.0f), pl.M(2.0f)));
        addView(linearLayout, j0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        linearLayout.setOnClickListener(new rgc(this, (byte) 0));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.chats_undo);
        jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView, j0f.t(-2, -2, 19, 4, 4, 0, 4));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        zt2.s(textView2, 1, 14.0f);
        xq8.x(textView2, i2, hvbVar, null, 2131743481);
        linearLayout.addView(textView2, j0f.t(-2, -2, 19, 6, 4, 8, 4));
        this.G = new RectF(pl.M(15.0f), pl.M(15.0f), pl.M(33.0f), pl.M(33.0f));
        Paint paint = new Paint(1);
        this.F = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(lvb.v0(i, hvbVar));
        TextPaint textPaint = new TextPaint(1);
        this.E = textPaint;
        textPaint.setTextSize(pl.M(12.0f));
        textPaint.setTypeface(pl.o());
        textPaint.setColor(lvb.v0(i, hvbVar));
        setWillNotDraw(false);
        this.V = lvb.b0(pl.M(10.0f), lvb.v0(i3, hvbVar));
        setOnTouchListener(new jyb((byte) 4));
        setVisibility(4);
    }

    public boolean a() {
        return true;
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.wj));
    }

    public final boolean c() {
        int i;
        Object obj;
        int i2 = this.L;
        if (i2 == 11 || i2 == 24 || i2 == 6 || i2 == 3 || i2 == 5 || i2 == 13 || i2 == 14 || i2 == 74) {
            return true;
        }
        if ((i2 == 7 && kh7.s1(this.y).I0.isEmpty()) || (i = this.L) == 83 || i == 85) {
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
                    kh7 s1 = kh7.s1(this.y);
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
                            s1.getNotificationCenter().k(rt7.r, Boolean.TRUE);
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
            animatorSet.addListener(new kcb(this, (byte) 17));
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
        float measuredHeight = (getMeasuredHeight() - this.i0) + pl.M(9.0f);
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
        lvb.A1(-115203550, this.V);
        uf1 uf1Var = this.b;
        jwb.q(uf1Var);
        int i3 = lvb.xj;
        hvb hvbVar = this.W;
        jwb.G(uf1Var, i3, hvbVar);
        TextView textView = this.c;
        jwb.q(textView);
        jwb.G(textView, i3, hvbVar);
        uf1Var.setTextColor(-1);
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
        x89 x89Var = this.f;
        x89Var.h(-14540254, "info1");
        x89Var.h(-14540254, "info2");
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
        int v0 = lvb.v0(i, this.W);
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
    /* JADX WARN: Removed duplicated region for block: B:45:0x1735  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x1757  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x1839  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x1719  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x1792  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x089a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(ArrayList arrayList, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        MovementMethod movementMethod;
        uf1 uf1Var;
        boolean z;
        TextView textView;
        int i2;
        long j;
        int i3;
        int M;
        CharSequence U2;
        int i4;
        SpannableStringBuilder T2;
        SpannableStringBuilder T22;
        CharSequence L0;
        String str;
        int i5;
        int i6;
        int i7;
        if (!pl.E3() && ((i7 = this.L) == 52 || i7 == 56 || i7 == 57 || i7 == 58 || i7 == 59 || i7 == 60 || i7 == 80 || i7 == 33)) {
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
        String L02 = ag6.L0(2131743481);
        TextView textView2 = this.d;
        textView2.setText(L02);
        ImageView imageView = this.e;
        imageView.setVisibility(0);
        x89 x89Var = this.f;
        x89Var.setPadding(0, 0, 0, 0);
        x89Var.setScaleX(1.0f);
        x89Var.setScaleY(1.0f);
        uf1 uf1Var2 = this.b;
        uf1Var2.setTextSize(1, 15.0f);
        bf0 bf0Var = this.h;
        bf0Var.setVisibility(8);
        uf1Var2.setGravity(51);
        TextView textView3 = this.c;
        ((FrameLayout.LayoutParams) textView3.getLayoutParams()).leftMargin = pl.M(58.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uf1Var2.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = pl.M(13.0f);
        layoutParams.bottomMargin = 0;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) x89Var.getLayoutParams();
        layoutParams2.gravity = 19;
        layoutParams2.bottomMargin = 0;
        layoutParams2.topMargin = 0;
        layoutParams2.leftMargin = pl.M(3.0f);
        layoutParams2.width = pl.M(54.0f);
        layoutParams2.height = -2;
        uf1Var2.setMinHeight(0);
        if ((runnable == null && runnable2 == null) || i == 83) {
            setOnClickListener(new rgc(this, (byte) 1));
            movementMethod = null;
            setOnTouchListener(null);
        } else {
            setOnClickListener(null);
            setOnTouchListener(new jyb((byte) 5));
            movementMethod = null;
        }
        uf1Var2.setMovementMethod(movementMethod);
        boolean f = f();
        LinearLayout linearLayout = this.n;
        int i8 = this.y;
        int i9 = 36;
        if (f) {
            if (i == 83) {
                textView3.setSingleLine(false);
                U2 = ag6.L0(2131744954);
                CharSequence R2 = pl.R2(ag6.L0(2131744953), runnable);
                this.N = null;
                this.H = 4000L;
                L0 = R2;
                i4 = R.raw.sound_download;
            } else if (i == 74) {
                textView3.setSingleLine(false);
                U2 = ag6.L0(2131745894);
                L0 = ag6.Y(2131745879, "ReportSentInfo", new Object[0]);
                this.H = 4000L;
                i4 = R.raw.ic_admin;
            } else {
                if (i == 34) {
                    TLRPC.User user = (TLRPC.User) obj;
                    SpannableStringBuilder U22 = ne2.W((TLRPC.Chat) obj2) ? pl.U2(ag6.Y(2131743072, "VoipChannelInvitedUser", bjc.j(user))) : pl.U2(ag6.Y(2131742964, "VoipGroupInvitedUser", bjc.j(user)));
                    pc0 pc0Var = new pc0();
                    pc0Var.s(pl.M(12.0f));
                    pc0Var.q(user);
                    bf0Var.g(user, pc0Var);
                    bf0Var.setVisibility(0);
                    this.H = 3000L;
                    U2 = U22;
                } else if (i == 44) {
                    TLRPC.Chat chat = (TLRPC.Chat) obj2;
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) obj;
                        U2 = ne2.W(chat) ? pl.U2(ag6.Z(2131743043, bjc.j(user2))) : pl.U2(ag6.Z(2131743020, bjc.j(user2)));
                    } else if (obj instanceof TLRPC.Chat) {
                        boolean W = ne2.W(chat);
                        String str2 = ((TLRPC.Chat) obj).title;
                        U2 = W ? pl.U2(ag6.Z(2131743080, str2)) : pl.U2(ag6.Z(2131743037, str2));
                    } else {
                        U2 = "";
                    }
                    pc0 pc0Var2 = new pc0();
                    pc0Var2.s(pl.M(12.0f));
                    TLObject tLObject = (TLObject) obj;
                    pc0Var2.o(tLObject);
                    bf0Var.g(tLObject, pc0Var2);
                    bf0Var.setVisibility(0);
                    this.H = 3000L;
                } else if (i == 37) {
                    pc0 pc0Var3 = new pc0();
                    pc0Var3.s(pl.M(12.0f));
                    if (obj instanceof TLRPC.User) {
                        TLRPC.User user3 = (TLRPC.User) obj;
                        pc0Var3.q(user3);
                        bf0Var.g(user3, pc0Var3);
                        str = ix2.n(user3.first_name, user3.last_name);
                    } else {
                        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                        pc0Var3.p(chat2);
                        bf0Var.g(chat2, pc0Var3);
                        str = chat2.title;
                    }
                    if (ne2.W((TLRPC.Chat) obj2)) {
                        i5 = 0;
                        U2 = pl.U2(ag6.Y(2131743044, "VoipChannelUserChanged", str));
                    } else {
                        i5 = 0;
                        U2 = pl.U2(ag6.Y(2131742905, "VoipGroupUserChanged", str));
                    }
                    bf0Var.setVisibility(i5);
                    this.H = 3000L;
                } else {
                    if (i == 33) {
                        U2 = ag6.L0(2131742982);
                        this.H = 3000L;
                        uf1Var = uf1Var2;
                        i4 = R.raw.voip_invite;
                    } else {
                        byte b = 10;
                        if (i == 77) {
                            U2 = (CharSequence) obj;
                            this.H = 5000L;
                            if (this.s == null || !(obj2 instanceof TLRPC.Message)) {
                                uf1Var = uf1Var2;
                            } else {
                                setOnTouchListener(null);
                                uf1Var = uf1Var2;
                                uf1Var.setMovementMethod(null);
                                setOnClickListener(new npb(this, (TLRPC.Message) obj2, b));
                            }
                            i4 = R.raw.payment_success;
                        } else {
                            uf1Var = uf1Var2;
                            if (i == 30) {
                                U2 = pl.U2(ag6.Y(2131742907, "VoipGroupUserCantNowSpeak", obj instanceof TLRPC.User ? bjc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                this.H = 3000L;
                            } else if (i == 35) {
                                U2 = pl.U2(ag6.Y(2131742906, "VoipGroupUserCantNowSpeakForYou", obj instanceof TLRPC.User ? bjc.j((TLRPC.User) obj) : obj instanceof TLRPC.Chat ? ((TLRPC.Chat) obj).title : ""));
                                this.H = 3000L;
                            } else {
                                if (i == 31) {
                                    U2 = pl.U2(ag6.Y(2131742909, "VoipGroupUserCanNowSpeak", obj instanceof TLRPC.User ? bjc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                    this.H = 3000L;
                                } else if (i == 38) {
                                    U2 = obj instanceof TLRPC.Chat ? pl.U2(ag6.Y(2131742897, "VoipGroupYouCanNowSpeakIn", ((TLRPC.Chat) obj).title)) : pl.U2(ag6.L0(2131742898));
                                    this.H = 3000L;
                                    i4 = R.raw.voip_allow_talk;
                                } else if (i == 42) {
                                    U2 = ne2.W((TLRPC.Chat) obj) ? pl.U2(ag6.L0(2131743053)) : pl.U2(ag6.L0(2131742928));
                                    this.H = 3000L;
                                    i4 = R.raw.ic_mute;
                                } else if (i == 43) {
                                    U2 = ne2.W((TLRPC.Chat) obj) ? pl.U2(ag6.L0(2131743052)) : pl.U2(ag6.L0(2131742927));
                                    this.H = 3000L;
                                    i4 = R.raw.ic_unmute;
                                } else {
                                    int i10 = this.L;
                                    if (i10 == 39 || i10 == 100) {
                                        U2 = pl.U2(ag6.L0(i10 == 39 ? 2131742990 : 2131742901));
                                        this.H = 3000L;
                                        i4 = R.raw.voip_record_start;
                                    } else if (i10 == 40 || i10 == 101) {
                                        String L03 = ag6.L0(i10 == 40 ? 2131742991 : 2131742902);
                                        this.H = 4000L;
                                        uf1Var.setMovementMethod(new ll((byte) 0));
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L03);
                                        int indexOf = L03.indexOf("**");
                                        int lastIndexOf = L03.lastIndexOf("**");
                                        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                                            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                                            try {
                                                spannableStringBuilder.setSpan(new vfc("tg://openmessage?user_id=" + nic.h(i8).e()), indexOf, lastIndexOf - 2, 33);
                                            } catch (Exception e) {
                                                ef4.f(e);
                                            }
                                        }
                                        i4 = R.raw.voip_record_saved;
                                        U2 = spannableStringBuilder;
                                    } else if (i == 36) {
                                        U2 = pl.U2(ag6.Y(2131742908, "VoipGroupUserCanNowSpeakForYou", obj instanceof TLRPC.User ? bjc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title));
                                        this.H = 3000L;
                                    } else if (i == 32 || i == 102) {
                                        String j2 = obj instanceof TLRPC.User ? bjc.j((TLRPC.User) obj) : ((TLRPC.Chat) obj).title;
                                        U2 = i == 102 ? pl.U2(ag6.Z(2131743017, j2)) : pl.U2(ag6.Z(2131742937, j2));
                                        this.H = 3000L;
                                        i4 = R.raw.ic_ban;
                                    } else {
                                        if (i == 9 || i == 10) {
                                            TLRPC.User user4 = (TLRPC.User) obj;
                                            U2 = i == 9 ? pl.U2(ag6.Y(2131751252, "EditAdminTransferChannelToast", bjc.j(user4))) : pl.U2(ag6.Y(2131751251, "EditAdminTransferGroupToast", bjc.j(user4)));
                                        } else if (i == 8) {
                                            U2 = ag6.Y(2131747508, "NowInContacts", bjc.j((TLRPC.User) obj));
                                        } else if (i == 87) {
                                            U2 = ag6.Z(2131746284, new Object[0]);
                                        } else if (i == 22) {
                                            if (uh3.D(longValue)) {
                                                U2 = obj == null ? ag6.L0(2131748453) : ag6.L0(2131748452);
                                            } else {
                                                TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(-longValue));
                                                U2 = (!ne2.T(M0) || M0.megagroup) ? obj == null ? ag6.L0(2131748455) : ag6.L0(2131748454) : obj == null ? ag6.L0(2131748457) : ag6.L0(2131748456);
                                            }
                                        } else if (i == 23) {
                                            U2 = ag6.L0(2131752152);
                                        } else {
                                            if (i == 6) {
                                                U2 = ag6.L0(2131754154);
                                                L0 = ag6.L0(2131754153);
                                                i4 = R.raw.chats_swipearchive;
                                                i9 = 48;
                                            } else {
                                                if (i10 == 13) {
                                                    U2 = ag6.L0(2131746118);
                                                    L0 = ag6.L0(2131746117);
                                                    i4 = R.raw.wallet_congrats;
                                                } else {
                                                    if (i10 != 14) {
                                                        if (i == 7) {
                                                            U2 = ag6.L0(2131754137);
                                                            if (kh7.s1(i8).I0.isEmpty()) {
                                                                L0 = ag6.L0(2131754136);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        } else if (i == 20 || i == 21) {
                                                            qg7 qg7Var = (qg7) obj2;
                                                            Spannable A5 = e97.A5(uf1Var.getPaint().getFontMetricsInt(), ux3.l(qg7Var.b, uf1Var.getPaint().getFontMetricsInt(), false), qg7Var.c);
                                                            this.a = qg7Var.n ? (byte) 26 : (byte) 0;
                                                            if (longValue != 0) {
                                                                if (uh3.B(longValue)) {
                                                                    longValue = kh7.s1(i8).a1(Integer.valueOf(uh3.h(longValue))).user_id;
                                                                }
                                                                if (uh3.D(longValue)) {
                                                                    TLRPC.User X1 = kh7.s1(i8).X1(Long.valueOf(longValue));
                                                                    String j3 = bjc.j(X1);
                                                                    if (bjc.D(X1)) {
                                                                        j3 = ag6.L0(2131745573);
                                                                    } else if (bjc.B(X1)) {
                                                                        j3 = ag6.L0(2131745938);
                                                                    }
                                                                    T22 = i == 20 ? pl.T2(ag6.U(2131750650, j3, A5)) : pl.T2(ag6.U(2131750649, j3, A5));
                                                                } else {
                                                                    TLRPC.Chat M02 = kh7.s1(i8).M0(Long.valueOf(-longValue));
                                                                    T22 = i == 20 ? pl.T2(ag6.U(2131750756, M02.title, A5)) : pl.T2(ag6.U(2131750755, M02.title, A5));
                                                                }
                                                                T2 = T22;
                                                            } else {
                                                                T2 = i == 20 ? pl.T2(ag6.U(2131750752, ag6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), A5)) : pl.T2(ag6.U(2131750751, ag6.G(((Integer) obj).intValue(), "ChatsSelected", new Object[0]), A5));
                                                            }
                                                            i4 = i == 20 ? R.raw.folder_in : R.raw.folder_out;
                                                            U2 = T2;
                                                        } else if (i == 19) {
                                                            U2 = this.T;
                                                            i4 = R.raw.ic_delete;
                                                        } else if (i == 82) {
                                                            U2 = ag6.L0(((ws6) obj).b ? 2131753939 : 2131753944);
                                                            i4 = 0;
                                                        } else if (i == 78 || i == 79) {
                                                            int intValue = ((Integer) obj).intValue();
                                                            U2 = i == 78 ? ag6.G(intValue, "PinnedDialogsCount", new Object[0]) : ag6.G(intValue, "UnpinnedDialogsCount", new Object[0]);
                                                            i4 = this.L == 78 ? R.raw.ic_pin : R.raw.ic_unpin;
                                                            if (obj2 instanceof Integer) {
                                                                this.H = ((Integer) obj2).intValue();
                                                            }
                                                        } else {
                                                            U2 = i == 3 ? ag6.L0(2131752203) : ag6.L0(2131752138);
                                                            if (kh7.s1(i8).I0.isEmpty()) {
                                                                L0 = ag6.L0(2131752202);
                                                                i4 = R.raw.chats_infotip;
                                                            }
                                                            L0 = null;
                                                            i4 = R.raw.chats_infotip;
                                                        }
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append((Object) uf1Var.getText());
                                                        sb.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                                        pl.i2(sb.toString());
                                                        if (!e()) {
                                                            int measuredWidth = ((ViewGroup) getParent()).getMeasuredWidth();
                                                            if (measuredWidth == 0) {
                                                                measuredWidth = pl.q.x;
                                                            }
                                                            measureChildWithMargins(textView3, xq8.f(16.0f, measuredWidth, TLObject.FLAG_30), 0, 0, 0);
                                                            this.r = pl.M(37.0f) + textView3.getMeasuredHeight();
                                                        } else if (c()) {
                                                            this.r = pl.M(52.0f);
                                                        } else if (getParent() instanceof ViewGroup) {
                                                            ViewGroup viewGroup = (ViewGroup) getParent();
                                                            int measuredWidth2 = (viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
                                                            if (measuredWidth2 <= 0) {
                                                                measuredWidth2 = pl.q.x;
                                                            }
                                                            View view = uf1Var;
                                                            measureChildWithMargins(view, xq8.f(16.0f, measuredWidth2, TLObject.FLAG_30), 0, 0, 0);
                                                            int measuredHeight = view.getMeasuredHeight();
                                                            int i11 = this.L;
                                                            int M2 = pl.M((i11 == 16 || i11 == 17 || i11 == 18 || i11 == 84 || i11 == 86) ? 14.0f : 28.0f) + measuredHeight;
                                                            this.r = M2;
                                                            int i12 = this.L;
                                                            if (i12 == 18) {
                                                                this.r = Math.max(M2, pl.M(52.0f));
                                                            } else if (i12 == 25) {
                                                                this.r = Math.max(M2, pl.M(50.0f));
                                                            } else if (z) {
                                                                this.r = M2 - pl.M(8.0f);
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
                                                    U2 = ag6.L0(2131746116);
                                                    L0 = ag6.L0(2131746115);
                                                    i4 = R.raw.wallet_science;
                                                }
                                                i9 = 44;
                                            }
                                            uf1Var.setText(U2);
                                            if (i4 == 0) {
                                                x89Var.e(i4, i9, i9);
                                                u89 animatedDrawable = x89Var.getAnimatedDrawable();
                                                animatedDrawable.h = false;
                                                animatedDrawable.L(animatedDrawable.o());
                                                x89Var.setVisibility(0);
                                                x89Var.setProgress(0.0f);
                                                x89Var.d();
                                            } else {
                                                x89Var.setVisibility(8);
                                            }
                                            if (L0 == null) {
                                                layoutParams.leftMargin = pl.M(58.0f);
                                                layoutParams.topMargin = pl.M(6.0f);
                                                layoutParams.rightMargin = pl.M(8.0f);
                                                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = pl.M(8.0f);
                                                textView3.setText(L0);
                                                textView3.setVisibility(0);
                                                uf1Var.setTextSize(1, 14.0f);
                                                uf1Var.setTypeface(pl.o());
                                                i6 = 8;
                                            } else {
                                                layoutParams.leftMargin = pl.M(58.0f);
                                                layoutParams.topMargin = pl.M(13.0f);
                                                layoutParams.rightMargin = pl.M(8.0f);
                                                i6 = 8;
                                                textView3.setVisibility(8);
                                                uf1Var.setTextSize(1, 15.0f);
                                                uf1Var.setTypeface(Typeface.DEFAULT);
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
                    uf1Var.setText(U2);
                    if (i4 == 0) {
                    }
                    if (L0 == null) {
                    }
                    linearLayout.setVisibility(i6);
                }
                uf1Var = uf1Var2;
                i4 = 0;
                L0 = null;
                uf1Var.setText(U2);
                if (i4 == 0) {
                }
                if (L0 == null) {
                }
                linearLayout.setVisibility(i6);
            }
            uf1Var = uf1Var2;
            uf1Var.setText(U2);
            if (i4 == 0) {
            }
            if (L0 == null) {
            }
            linearLayout.setVisibility(i6);
        } else {
            uf1Var = uf1Var2;
            int i13 = this.L;
            hvb hvbVar = this.W;
            if (i13 == 45 || i13 == 46 || i13 == 47 || i13 == 52 || i13 == 53 || i13 == 54 || i13 == 55 || i13 == 56 || i13 == 57 || i13 == 58 || i13 == 59 || i13 == 60 || i13 == 71 || i13 == 70 || i13 == 75 || i13 == 76 || i13 == 41 || i13 == 78 || i13 == 79 || i13 == 61 || i13 == 80) {
                imageView.setVisibility(8);
                x89Var.setVisibility(0);
                uf1Var.setTypeface(Typeface.DEFAULT);
                int i14 = this.L;
                long j4 = -1;
                if (i14 == 76) {
                    uf1Var.setText(ag6.L0(2131752854));
                    x89Var.e(R.raw.gigagroup_convert, 36, 36);
                    layoutParams.topMargin = pl.M(9.0f);
                    uf1Var.setTextSize(1, 14.0f);
                    textView = textView2;
                    z = true;
                } else {
                    z = true;
                    if (i14 == 75) {
                        uf1Var.setText(ag6.L0(2131749322));
                        x89Var.e(R.raw.chats_infotip, 36, 36);
                        layoutParams.topMargin = pl.M(9.0f);
                        uf1Var.setTextSize(1, 14.0f);
                    } else {
                        if (i == 70) {
                            int intValue2 = ((Integer) obj2).intValue();
                            textView3.setSingleLine(false);
                            uf1Var.setText(ag6.Y(2131753839, "AutoDeleteHintOnText", ag6.c0(intValue2)));
                            x89Var.e(R.raw.fire_on, 36, 36);
                            layoutParams.topMargin = pl.M(9.0f);
                            this.H = 4000L;
                            x89Var.setPadding(0, 0, 0, pl.M(3.0f));
                        } else {
                            if (i14 == 71) {
                                uf1Var.setText(ag6.L0(2131753840));
                                x89Var.e(R.raw.fire_off, 36, 36);
                                uf1Var.setTextSize(1, 14.0f);
                                this.H = 3000L;
                                x89Var.setPadding(0, 0, 0, pl.M(4.0f));
                            } else if (i14 == 45) {
                                uf1Var.setText(ag6.L0(2131748990));
                                x89Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = pl.M(9.0f);
                                z = true;
                                uf1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 46) {
                                uf1Var.setText(ag6.L0(2131748989));
                                x89Var.e(R.raw.error, 36, 36);
                                layoutParams.topMargin = pl.M(9.0f);
                                uf1Var.setTextSize(1, 14.0f);
                            } else if (i14 == 47) {
                                uf1Var.setText(ag6.L0(2131748967));
                                x89Var.e(R.raw.imported, 36, 36);
                                x89Var.setPadding(0, 0, 0, pl.M(5.0f));
                                layoutParams.topMargin = pl.M(9.0f);
                                uf1Var.setTextSize(1, 14.0f);
                            } else {
                                if (i14 == 52 || i14 == 56 || i14 == 57 || i14 == 58 || i14 == 59 || i14 == 60 || i14 == 80) {
                                    textView = textView2;
                                    if (!pl.E3()) {
                                        return;
                                    }
                                    int i15 = this.L;
                                    if (i15 == 80) {
                                        uf1Var.setText(ag6.L0(2131751160));
                                    } else if (i15 == 60) {
                                        uf1Var.setText(ag6.L0(2131746969));
                                    } else if (i15 == 56) {
                                        uf1Var.setText(ag6.L0(2131743261));
                                    } else if (i15 == 57) {
                                        uf1Var.setText(ag6.L0(2131749108));
                                    } else if (i15 == 52) {
                                        uf1Var.setText(ag6.L0(2131748332));
                                    } else if (i15 == 59) {
                                        uf1Var.setText(ag6.L0(2131748664));
                                        i2 = R.raw.voip_invite;
                                        x89Var.e(i2, 30, 30);
                                        this.H = 3000L;
                                        uf1Var.setTextSize(1, 15.0f);
                                    } else {
                                        uf1Var.setText(ag6.L0(2131743788));
                                    }
                                    i2 = R.raw.copy;
                                    x89Var.e(i2, 30, 30);
                                    this.H = 3000L;
                                    uf1Var.setTextSize(1, 15.0f);
                                } else if (i14 == 54) {
                                    uf1Var.setText(ag6.L0(2131752300));
                                    x89Var.e(R.raw.silent_unmute, 30, 30);
                                    this.H = 3000L;
                                    uf1Var.setTextSize(1, 15.0f);
                                } else {
                                    textView = textView2;
                                    if (i14 == 55) {
                                        uf1Var.setText(ag6.L0(2131752301));
                                        x89Var.e(R.raw.silent_mute, 30, 30);
                                        this.H = 3000L;
                                        uf1Var.setTextSize(1, 15.0f);
                                    } else if (i14 == 41) {
                                        if (obj2 != null) {
                                            uf1Var.setText(pl.U2(ag6.Y(2131748933, "InvLinkToChats", ag6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                        } else if (longValue == nic.h(i8).n) {
                                            uf1Var.setText(pl.U2(ag6.L0(2131748931)));
                                        } else if (uh3.y(longValue)) {
                                            uf1Var.setText(pl.U2(ag6.Y(2131748932, "InvLinkToGroup", kh7.s1(i8).M0(Long.valueOf(-longValue)).title)));
                                        } else {
                                            uf1Var.setText(pl.U2(ag6.Y(2131748930, "InvLinkToUser", bjc.j(kh7.s1(i8).X1(l)))));
                                        }
                                        x89Var.e(R.raw.contact_check, 36, 36);
                                        this.H = 3000L;
                                    } else if (i14 == 53) {
                                        Integer num = (Integer) obj;
                                        if (obj2 != null && !(obj2 instanceof TLRPC.TL_forumTopic)) {
                                            int intValue3 = ((Integer) obj2).intValue();
                                            if (num.intValue() == 1) {
                                                uf1Var.setText(pl.U2(ag6.G(intValue3, "FwdMessageToManyChats", new Object[0])));
                                            } else {
                                                uf1Var.setText(pl.U2(ag6.G(intValue3, "FwdMessagesToManyChats", new Object[0])));
                                            }
                                            x89Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == nic.h(i8).n) {
                                            if (num.intValue() == 1) {
                                                uf1Var = uf1Var;
                                                uf1Var.setText(pl.R2(ag6.L0(2131750451), new sc((byte) 15)));
                                            } else {
                                                uf1Var = uf1Var;
                                                uf1Var.setText(pl.R2(ag6.L0(2131750444), new sc((byte) 15)));
                                            }
                                            x89Var.e(R.raw.saved_messages, 30, 30);
                                            this.H = 3000L;
                                        } else {
                                            uf1Var = uf1Var;
                                            if (uh3.y(longValue)) {
                                                TLRPC.Chat M03 = kh7.s1(i8).M0(Long.valueOf(-longValue));
                                                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj2;
                                                String j5 = ne2.p0(M03) ? tr4.j(i8, M03, false) : null;
                                                if (num.intValue() == 1) {
                                                    if (j5 == null) {
                                                        j5 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                    }
                                                    uf1Var.setText(pl.U2(ag6.Y(2131750455, "FwdMessageToGroup", j5)));
                                                } else {
                                                    if (j5 == null) {
                                                        j5 = tL_forumTopic != null ? tL_forumTopic.title : M03.title;
                                                    }
                                                    uf1Var.setText(pl.U2(ag6.Y(2131750448, "FwdMessagesToGroup", j5)));
                                                }
                                            } else {
                                                TLRPC.User X12 = kh7.s1(i8).X1(l);
                                                if (num.intValue() == 1) {
                                                    uf1Var.setText(pl.U2(ag6.Y(2131750450, "FwdMessageToUser", bjc.j(X12))));
                                                } else {
                                                    uf1Var.setText(pl.U2(ag6.Y(2131750443, "FwdMessagesToUser", bjc.j(X12))));
                                                }
                                            }
                                            x89Var.e(R.raw.forward, 30, 30);
                                        }
                                        j4 = 300;
                                        this.H = 3000L;
                                    } else if (i14 == 61) {
                                        if (obj2 != null) {
                                            uf1Var.setText(pl.U2(ag6.Y(2131753722, "BackgroundToChats", ag6.G(((Integer) obj2).intValue(), "Chats", new Object[0]))));
                                            x89Var.e(R.raw.forward, 30, 30);
                                        } else if (longValue == nic.h(i8).n) {
                                            uf1Var.setText(pl.U2(ag6.L0(2131753720)));
                                            x89Var.e(R.raw.saved_messages, 30, 30);
                                        } else {
                                            if (uh3.y(longValue)) {
                                                uf1Var.setText(pl.U2(ag6.Y(2131753721, "BackgroundToGroup", kh7.s1(i8).M0(Long.valueOf(-longValue)).title)));
                                            } else {
                                                uf1Var.setText(pl.U2(ag6.Y(2131753719, "BackgroundToUser", bjc.j(kh7.s1(i8).X1(l)))));
                                            }
                                            x89Var.e(R.raw.forward, 30, 30);
                                        }
                                        this.H = 3000L;
                                    }
                                }
                                j = j4;
                                i3 = 8;
                                z = false;
                                textView3.setVisibility(i3);
                                jwb.X(textView, lvb.xj, hvbVar);
                                linearLayout.setVisibility(i3);
                                layoutParams.leftMargin = pl.M(58.0f);
                                layoutParams.rightMargin = pl.M(8.0f);
                                x89Var.setProgress(0.0f);
                                x89Var.d();
                                if (j > 0) {
                                    x89Var.postDelayed(new pub(this, (byte) 19), j);
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append((Object) uf1Var.getText());
                                if (textView3.getVisibility() == 0) {
                                }
                                sb2.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                                pl.i2(sb2.toString());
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
                            jwb.X(textView, lvb.xj, hvbVar);
                            linearLayout.setVisibility(i3);
                            layoutParams.leftMargin = pl.M(58.0f);
                            layoutParams.rightMargin = pl.M(8.0f);
                            x89Var.setProgress(0.0f);
                            x89Var.d();
                            if (j > 0) {
                            }
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append((Object) uf1Var.getText());
                            if (textView3.getVisibility() == 0) {
                            }
                            sb22.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                            pl.i2(sb22.toString());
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
                        jwb.X(textView, lvb.xj, hvbVar);
                        linearLayout.setVisibility(i3);
                        layoutParams.leftMargin = pl.M(58.0f);
                        layoutParams.rightMargin = pl.M(8.0f);
                        x89Var.setProgress(0.0f);
                        x89Var.d();
                        if (j > 0) {
                        }
                        StringBuilder sb222 = new StringBuilder();
                        sb222.append((Object) uf1Var.getText());
                        if (textView3.getVisibility() == 0) {
                        }
                        sb222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                        pl.i2(sb222.toString());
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
                jwb.X(textView, lvb.xj, hvbVar);
                linearLayout.setVisibility(i3);
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.rightMargin = pl.M(8.0f);
                x89Var.setProgress(0.0f);
                x89Var.d();
                if (j > 0) {
                }
                StringBuilder sb2222 = new StringBuilder();
                sb2222.append((Object) uf1Var.getText());
                if (textView3.getVisibility() == 0) {
                }
                sb2222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
                pl.i2(sb2222.toString());
                if (!e()) {
                }
                if (getVisibility() == 0) {
                }
            } else if (i13 == 24 || i13 == 25) {
                int intValue4 = ((Integer) obj).intValue();
                TLRPC.User user5 = (TLRPC.User) obj2;
                imageView.setVisibility(8);
                x89Var.setVisibility(0);
                if (intValue4 != 0) {
                    uf1Var.setTypeface(pl.o());
                    uf1Var.setTextSize(1, 14.0f);
                    x89Var.a.clear();
                    int i16 = lvb.yj;
                    i(i16, "BODY", false);
                    i(i16, "Wibe Big", false);
                    i(i16, "Wibe Big 3", false);
                    i(i16, "Wibe Small", false);
                    uf1Var.setText(ag6.L0(2131746290));
                    x89Var.e(R.raw.ic_unmute, 28, 28);
                    textView3.setVisibility(0);
                    textView3.setSingleLine(false);
                    textView3.setMaxLines(3);
                    if (user5 != null) {
                        textView3.setText(ag6.Y(2131746288, "ProximityAlertSetInfoUser", bjc.j(user5), ag6.y(intValue4, 2, null)));
                    } else {
                        textView3.setText(ag6.Y(2131746289, "ProximityAlertSetInfoGroup2", ag6.y(intValue4, 2, null)));
                    }
                    linearLayout.setVisibility(8);
                    layoutParams.topMargin = pl.M(6.0f);
                } else {
                    uf1Var.setTypeface(Typeface.DEFAULT);
                    uf1Var.setTextSize(1, 15.0f);
                    x89Var.a.clear();
                    int i17 = lvb.yj;
                    i(i17, "Body Main", false);
                    i(i17, "Body Top", false);
                    i(i17, "Line", false);
                    i(i17, "Curve Big", false);
                    i(i17, "Curve Small", false);
                    layoutParams.topMargin = pl.M(14.0f);
                    uf1Var.setText(ag6.L0(2131746291));
                    x89Var.e(R.raw.ic_mute, 28, 28);
                    textView3.setVisibility(8);
                    jwb.X(textView2, lvb.xj, hvbVar);
                    linearLayout.setVisibility(0);
                }
                layoutParams.leftMargin = pl.M(58.0f);
                x89Var.setProgress(0.0f);
                x89Var.d();
            } else if (i13 == 11) {
                uf1Var.setText(ag6.L0(2131753871));
                x89Var.e(R.raw.contact_check, 36, 36);
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.topMargin = pl.M(6.0f);
                textView3.setText(((TLRPC.TL_authorization) obj).app_name);
                textView3.setVisibility(0);
                uf1Var.setTextSize(1, 14.0f);
                uf1Var.setTypeface(pl.o());
                jwb.X(textView2, lvb.p7, hvbVar);
                imageView.setVisibility(8);
                linearLayout.setVisibility(0);
                x89Var.setVisibility(0);
                x89Var.setProgress(0.0f);
                x89Var.d();
            } else if (i13 == 15) {
                this.H = 10000L;
                textView2.setText(ag6.L0(2131747491));
                uf1Var.setText(ag6.L0(2131750759));
                x89Var.e(R.raw.filter_new, 36, 36);
                int M3 = pl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.rightMargin = M3;
                layoutParams.topMargin = pl.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = M3;
                String L04 = ag6.L0(2131750760);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L04);
                int indexOf2 = L04.indexOf(42);
                int lastIndexOf2 = L04.lastIndexOf(42);
                if (indexOf2 >= 0 && lastIndexOf2 >= 0 && indexOf2 != lastIndexOf2) {
                    spannableStringBuilder2.replace(lastIndexOf2, lastIndexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
                    spannableStringBuilder2.setSpan(new vfc("tg://settings/folders"), indexOf2, lastIndexOf2 - 1, 33);
                }
                textView3.setText(spannableStringBuilder2);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
                x89Var.setVisibility(0);
                x89Var.setProgress(0.0f);
                x89Var.d();
            } else if (i13 == 16 || i13 == 17) {
                this.H = 4000L;
                uf1Var.setTextSize(1, 14.0f);
                uf1Var.setGravity(16);
                uf1Var.setMinHeight(pl.M(30.0f));
                String str3 = (String) obj;
                if ("🎲".equals(str3)) {
                    uf1Var.setText(pl.U2(ag6.L0(2131751407)));
                    x89Var.setImageResource(R.drawable.dice);
                } else {
                    if ("🎯".equals(str3)) {
                        uf1Var.setText(pl.U2(ag6.L0(2131751635)));
                    } else {
                        String K0 = ag6.K0("DiceEmojiInfo_" + str3);
                        if (TextUtils.isEmpty(K0)) {
                            uf1Var.setText(ux3.l(ag6.Y(2131751408, "DiceEmojiInfo", str3), uf1Var.getPaint().getFontMetricsInt(), false));
                        } else {
                            uf1Var.setText(ux3.l(K0, uf1Var.getPaint().getFontMetricsInt(), false));
                        }
                    }
                    x89Var.setImageDrawable(ux3.g(str3));
                    x89Var.setScaleType(ImageView.ScaleType.FIT_XY);
                    layoutParams.topMargin = pl.M(14.0f);
                    layoutParams.bottomMargin = pl.M(14.0f);
                    layoutParams2.leftMargin = pl.M(14.0f);
                    layoutParams2.width = pl.M(26.0f);
                    layoutParams2.height = pl.M(26.0f);
                }
                textView2.setText(ag6.L0(2131745299));
                if (this.L == 16) {
                    M = pl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                    textView2.setVisibility(0);
                    jwb.X(textView2, lvb.xj, hvbVar);
                    imageView.setVisibility(8);
                    linearLayout.setVisibility(0);
                } else {
                    M = pl.M(8.0f);
                    textView2.setVisibility(8);
                    linearLayout.setVisibility(8);
                }
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.rightMargin = M;
                layoutParams.topMargin = pl.M(6.0f);
                layoutParams.bottomMargin = pl.M(7.0f);
                layoutParams.height = -1;
                textView3.setVisibility(8);
                x89Var.setVisibility(0);
            } else if (i13 == 18) {
                this.H = Math.max(4000, Math.min((r0.length() / 50) * 1600, 10000));
                uf1Var.setTextSize(1, 14.0f);
                uf1Var.setGravity(16);
                uf1Var.setText((CharSequence) obj);
                textView2.setVisibility(8);
                linearLayout.setVisibility(8);
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.rightMargin = pl.M(8.0f);
                layoutParams.topMargin = pl.M(6.0f);
                layoutParams.bottomMargin = pl.M(7.0f);
                layoutParams.height = -1;
                layoutParams2.gravity = 51;
                int M4 = pl.M(8.0f);
                layoutParams2.bottomMargin = M4;
                layoutParams2.topMargin = M4;
                x89Var.setVisibility(0);
                x89Var.e(R.raw.chats_infotip, 36, 36);
                x89Var.setProgress(0.0f);
                x89Var.d();
                uf1Var.setMovementMethod(new ll((byte) 0));
            } else if (i13 == 12) {
                uf1Var.setText(ag6.L0(2131751967));
                x89Var.setImageResource(R.drawable.toast_pallete);
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.rightMargin = pl.M(48.0f);
                layoutParams.topMargin = pl.M(6.0f);
                ((FrameLayout.LayoutParams) textView3.getLayoutParams()).rightMargin = pl.M(48.0f);
                String L05 = ag6.L0(2131751966);
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L05);
                int indexOf3 = L05.indexOf(42);
                int lastIndexOf3 = L05.lastIndexOf(42);
                if (indexOf3 >= 0 && lastIndexOf3 >= 0 && indexOf3 != lastIndexOf3) {
                    spannableStringBuilder3.replace(lastIndexOf3, lastIndexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 1, (CharSequence) "");
                    spannableStringBuilder3.setSpan(new vfc("tg://settings/themes"), indexOf3, lastIndexOf3 - 1, 33);
                }
                textView3.setText(spannableStringBuilder3);
                textView3.setVisibility(0);
                textView3.setSingleLine(false);
                textView3.setMaxLines(2);
                textView2.setVisibility(8);
                linearLayout.setVisibility(0);
                x89Var.setVisibility(0);
            } else if (i13 == 84) {
                uf1Var.setVisibility(0);
                uf1Var.setTextSize(1, 15.0f);
                uf1Var.setTypeface(Typeface.DEFAULT);
                uf1Var.setText(pl.U2(ag6.L0(2131743451)));
                x89Var.setVisibility(0);
                x89Var.e(R.raw.voice_to_text, 36, 36);
                x89Var.setProgress(0.0f);
                x89Var.d();
                textView2.setText(ag6.L0(2131746709));
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.rightMargin = pl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                int M5 = pl.M(6.0f);
                layoutParams.bottomMargin = M5;
                layoutParams.topMargin = M5;
                layoutParams.height = -2;
                bf0Var.setVisibility(8);
                textView3.setVisibility(8);
                textView2.setVisibility(0);
                linearLayout.setVisibility(0);
                imageView.setVisibility(8);
            } else if (i13 == 85) {
                uf1Var.setVisibility(0);
                uf1Var.setTextSize(1, 15.0f);
                uf1Var.setTypeface(pl.o());
                uf1Var.setText(ag6.L0(2131743900));
                x89Var.setVisibility(0);
                x89Var.e(R.raw.hint_swipe_reply, 64, 64);
                x89Var.setProgress(0.0f);
                x89Var.d();
                textView3.setVisibility(0);
                textView3.setText(ag6.L0(2131743899));
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.rightMargin = pl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                layoutParams.topMargin = pl.M(6.0f);
                layoutParams.height = -2;
                bf0Var.setVisibility(8);
                linearLayout.setVisibility(8);
            } else if (i13 == 90 || i13 == 91 || i13 == 92 || i13 == 93 || i13 == 94) {
                switch (i13) {
                    case rt7.a1 /* 90 */:
                        uf1Var.setText(ag6.G((int) mo0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]));
                        break;
                    case rt7.b1 /* 91 */:
                        uf1Var.setText(ag6.L0(2131753257));
                        break;
                    case rt7.c1 /* 92 */:
                        uf1Var.setText(ag6.G((int) mo0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]));
                        break;
                    case rt7.d1 /* 93 */:
                        uf1Var.setText(pl.U2(ag6.G(mo0.b(), "BoostingWaitWarningPlural", new Object[0])));
                        break;
                    case rt7.e1 /* 94 */:
                        uf1Var.setText(ag6.L0(2131753318));
                        break;
                }
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.rightMargin = pl.M(8.0f);
                uf1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(8);
                uf1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                x89Var.setVisibility(0);
                x89Var.e(R.raw.chats_infotip, 36, 36);
                x89Var.setProgress(0.0f);
                x89Var.d();
            } else {
                int i18 = 2;
                if (i13 != 2) {
                    if (i13 == 4) {
                        i18 = 2;
                    } else if (i == 82) {
                        layoutParams.leftMargin = pl.M(58.0f);
                        ws6 ws6Var = (ws6) obj;
                        uf1Var.setText(ag6.L0(ws6Var.b ? 2131753939 : 2131753944));
                        linearLayout.setVisibility(0);
                        uf1Var.setTextSize(1, 15.0f);
                        uf1Var.setTypeface(Typeface.DEFAULT);
                        textView3.setVisibility(8);
                        bf0Var.setVisibility(0);
                        bf0Var.setRoundRadius(pl.M(2.0f));
                        String str4 = ws6Var.c;
                        if (str4 != null) {
                            bf0Var.p(str4, null, lvb.R4);
                        } else if (ws6Var.I != null) {
                            bf0Var.s(ws6Var.J, ws6Var.K, true);
                            boolean z3 = ws6Var.b;
                            int i19 = ws6Var.C;
                            if (z3) {
                                StringBuilder l2 = io9.l(i19, "vthumb://", ":");
                                l2.append(ws6Var.I);
                                bf0Var.p(l2.toString(), null, lvb.R4);
                            } else {
                                StringBuilder l3 = io9.l(i19, "thumb://", ":");
                                l3.append(ws6Var.I);
                                bf0Var.p(l3.toString(), null, lvb.R4);
                            }
                        } else {
                            bf0Var.setImageDrawable(lvb.R4);
                        }
                    } else {
                        layoutParams.leftMargin = pl.M(45.0f);
                        layoutParams.topMargin = pl.M(13.0f);
                        layoutParams.rightMargin = 0;
                        uf1Var.setTextSize(1, 15.0f);
                        linearLayout.setVisibility(0);
                        Typeface typeface = Typeface.DEFAULT;
                        uf1Var.setTypeface(typeface);
                        textView3.setVisibility(8);
                        x89Var.setVisibility(8);
                        int i20 = this.L;
                        if (i20 == 88) {
                            String str5 = (String) obj;
                            int intValue5 = ((Integer) obj2).intValue();
                            if (intValue5 > 0) {
                                int M6 = pl.M(26.0f) + ((int) Math.ceil(textView2.getPaint().measureText(textView2.getText().toString())));
                                layoutParams.leftMargin = pl.M(48.0f);
                                layoutParams.rightMargin = M6;
                                layoutParams.topMargin = pl.M(6.0f);
                                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) textView3.getLayoutParams();
                                layoutParams3.leftMargin = pl.M(48.0f);
                                layoutParams3.rightMargin = M6;
                                uf1Var.setText(ag6.Y(2131750615, "FolderLinkDeletedTitle", str5));
                                uf1Var.setTypeface(pl.o());
                                textView3.setVisibility(0);
                                textView3.setText(ag6.G(intValue5, "FolderLinkDeletedSubtitle", new Object[0]));
                            } else {
                                uf1Var.setTypeface(typeface);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                uf1Var.setText(pl.U2(ag6.Y(2131750619, "FolderLinkDeleted", str5.replace('*', (char) 10033))));
                            }
                        } else if (i20 == 81 || i20 == 0 || i20 == 26) {
                            uf1Var.setText(ag6.L0(2131749039));
                        } else if (i20 == 27) {
                            uf1Var.setText(ag6.L0(2131752137));
                        } else if (i20 == 95) {
                            if (uh3.y(longValue)) {
                                TLRPC.Chat M04 = kh7.s1(i8).M0(Long.valueOf(-longValue));
                                if (ne2.p0(M04)) {
                                    uf1Var.setText(ag6.L0(2131748092));
                                } else if (!ne2.T(M04) || M04.megagroup) {
                                    uf1Var.setText(ag6.L0(2131749176));
                                } else {
                                    uf1Var.setText(ag6.L0(2131752352));
                                }
                            } else {
                                uf1Var.setText(ag6.L0(2131752199));
                            }
                        } else if (uh3.y(longValue)) {
                            TLRPC.Chat M05 = kh7.s1(i8).M0(Long.valueOf(-longValue));
                            if (ne2.p0(M05)) {
                                uf1Var.setText(ag6.L0(2131748092));
                            } else if (!ne2.T(M05) || M05.megagroup) {
                                uf1Var.setText(ag6.L0(2131749195));
                            } else {
                                uf1Var.setText(ag6.L0(2131752383));
                            }
                        } else {
                            uf1Var.setText(ag6.L0(2131752199));
                        }
                        if (this.L != 81) {
                            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                                kh7 s1 = kh7.s1(i8);
                                long longValue2 = ((Long) arrayList.get(i21)).longValue();
                                int i22 = this.L;
                                s1.a(longValue2, i22 == 0 || i22 == 26);
                            }
                        }
                    }
                }
                if (i == i18) {
                    uf1Var.setText(ag6.L0(2131752203));
                } else {
                    uf1Var.setText(ag6.L0(2131752138));
                }
                layoutParams.leftMargin = pl.M(58.0f);
                layoutParams.topMargin = pl.M(13.0f);
                layoutParams.rightMargin = 0;
                uf1Var.setTextSize(1, 15.0f);
                linearLayout.setVisibility(0);
                uf1Var.setTypeface(Typeface.DEFAULT);
                textView3.setVisibility(8);
                x89Var.setVisibility(0);
                x89Var.e(R.raw.chats_archived, 36, 36);
                x89Var.setProgress(0.0f);
                x89Var.d();
            }
        }
        z = false;
        StringBuilder sb22222 = new StringBuilder();
        sb22222.append((Object) uf1Var.getText());
        if (textView3.getVisibility() == 0) {
        }
        sb22222.append(textView3.getVisibility() == 0 ? ". " + ((Object) textView3.getText()) : "");
        pl.i2(sb22222.toString());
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
            float measuredHeight = (getMeasuredHeight() - this.i0) + this.e0 + pl.M(1.0f);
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
                    canvas.translate(rectF.centerX() - (this.K / 2), (pl.M(10.0f) * this.h0) + pl.M(17.2f));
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
                canvas.translate(rectF.centerX() - (this.K / 2), wx6.B(1.0f, this.h0, pl.M(10.0f), pl.M(17.2f)));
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
            setTranslationY(((this.i0 - this.e0) + pl.M(8.0f)) - this.Q);
            invalidate();
        }
    }

    public void setEnterOffset(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            setTranslationY(((f - this.e0) + pl.M(8.0f)) - this.Q);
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

    @Override // evb
    public final void updateColors() {
        hvb hvbVar;
        ArrayList arrayList = this.b0;
        try {
            if (this.a0) {
                return;
            }
            int i = 0;
            while (true) {
                int size = arrayList.size();
                hvbVar = this.W;
                if (i >= size) {
                    break;
                }
                int v0 = lvb.v0(((Integer) this.c0.get(i)).intValue(), hvbVar);
                x89 x89Var = this.f;
                String str = (String) arrayList.get(i);
                if (((Boolean) this.d0.get(i)).booleanValue()) {
                    v0 |= -16777216;
                }
                x89Var.h(v0, str);
                i++;
            }
            Paint paint = this.F;
            int i2 = lvb.yj;
            paint.setColor(lvb.v0(i2, hvbVar));
            this.E.setColor(lvb.v0(i2, hvbVar));
            lvb.A1(lvb.v0(lvb.wj, hvbVar), this.V);
            invalidate();
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                lvb.F1(linearLayout.getBackground(), lvb.v0(lvb.xj, hvbVar) & 587202559, true);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public void b(CharacterStyle characterStyle) {
    }

    public void g(int i, long j) {
    }

    public UndoView(cyb cybVar, Context context) {
        this(context, cybVar, false, null);
    }

    public UndoView(Context context) {
        this(context, null, false, null);
    }
}
