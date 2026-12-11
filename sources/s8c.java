// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_forum;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s8c extends FrameLayout implements nu7 {
    public static final /* synthetic */ int r0 = 0;
    public final FrameLayout E;
    public final View F;
    public final View G;
    public int H;
    public int I;
    public int J;
    public ValueAnimator K;
    public long L;
    public String M;
    public final ArrayList N;
    public int O;
    public h8c P;
    public y6c Q;
    public boolean R;
    public final zwb S;
    public final wy0 T;
    public final ArrayList U;
    public long V;
    public Boolean W;
    public final int a;
    public float a0;
    public final long b;
    public ValueAnimator b0;
    public final boolean c;
    public boolean c0;
    public final boolean d;
    public float d0;
    public final ewb e;
    public float e0;
    public final kt1 f;
    public boolean f0;
    public boolean g0;
    public final dz8 h;
    public float h0;
    public VelocityTracker i0;
    public boolean j0;
    public ValueAnimator k0;
    public final TextPaint l0;
    public final HashMap m0;
    public final ImageView n;
    public final TextPaint n0;
    public final TextPaint o0;
    public final TextPaint p0;
    public final TextPaint q0;
    public final ye9 r;
    public final n8c s;
    public final EditText w;
    public final Paint x;
    public float y;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0545  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s8c(Activity activity, int i, long j, ewb ewbVar, final kt1 kt1Var) {
        super(activity);
        int i2;
        boolean z;
        boolean z2;
        String M0;
        String str;
        String H;
        boolean z3;
        PorterDuff.Mode mode;
        int w0;
        this.x = new Paint();
        this.H = -1;
        this.J = am.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(am.M(13.0f));
        textPaint.setTypeface(am.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(am.M(16.0f));
        textPaint2.setTypeface(am.o());
        textPaint3.setTextSize(am.M(13.0f));
        textPaint4.setTextSize(am.M(15.0f));
        gp9.p(textPaint5, am.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = ewbVar;
        this.f = kt1Var;
        TLRPC.Chat M02 = li7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = ve2.p0(M02);
        this.c = p0;
        boolean z4 = j == djc.h(i).e();
        this.d = z4;
        setWillNotDraw(false);
        byte b = 19;
        dz8 dz8Var = new dz8(activity, b);
        this.h = dz8Var;
        dz8Var.setElevation(am.M(9.0f));
        dz8Var.setOutlineProvider(new rj(b));
        dz8Var.setClipToOutline(true);
        dz8Var.setOnTouchListener(new y52((byte) 28));
        addView(dz8Var, b1f.e(ru7.K4, -1, 53));
        int i3 = am.m;
        li7 s1 = li7.s1(i);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(am.M(20.0f));
        String str2 = "";
        zc0 zc0Var = new zc0((ewb) null);
        if (z4) {
            zc0Var.f(1);
            zc0Var.p = 0.75f;
            lf0Var.setImageDrawable(zc0Var);
            str2 = jh6.M0(2131745557, null);
            i2 = i3;
            H = jh6.G(s1.F1().j.size(), "Chats", new Object[0]);
            z = p0;
            z2 = z4;
        } else {
            i2 = i3;
            z = p0;
            z2 = z4;
            if (p0) {
                TLRPC.Chat M03 = M02 != null ? s1.M0(Long.valueOf(M02.linked_monoforum_id)) : null;
                M03 = M03 == null ? M02 : M03;
                if (M03 != null) {
                    zc0Var.p(M03);
                    lf0Var.g(M03, zc0Var);
                    str2 = M03.title;
                }
                M0 = jh6.M0(2131743557, null);
            } else {
                if (M02 != null) {
                    zc0Var.p(M02);
                    lf0Var.g(M02, zc0Var);
                    str = M02.title;
                    TLRPC.ChatFull N0 = s1.N0(M02.id);
                    int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                    H = i4 > 0 ? jh6.H(',', "Members", i4) : jh6.M0(2131743570, null);
                    pgb pgbVar = new pgb(activity);
                    int i5 = jwb.G6;
                    z3 = z;
                    boolean z5 = z2;
                    pgbVar.setBackground(jwb.Y(jwb.r1(0.06f, jwb.w0(i5, ewbVar)), 24, 24));
                    final byte b2 = 0;
                    pgbVar.setOnClickListener(new View.OnClickListener() { // from class: j8c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b2;
                            kt1 kt1Var2 = kt1Var;
                            switch (b3) {
                                case 0:
                                    hw1 hw1Var = kt1Var2.a;
                                    hw1Var.n0.d();
                                    if (hw1Var.d8()) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("dialog_id", hw1Var.getUserConfig().e());
                                        hw1Var.presentFragment(new zr6(bundle, null));
                                        break;
                                    } else {
                                        boolean p02 = ve2.p0(hw1Var.e);
                                        TLRPC.Chat chat = hw1Var.e;
                                        if (p02) {
                                            hw1Var.presentFragment(ProfileActivity.b3(-chat.linked_monoforum_id));
                                            break;
                                        } else if (chat != null) {
                                            hw1Var.presentFragment(ProfileActivity.b3(-chat.id));
                                            break;
                                        } else {
                                            TLRPC.User user = hw1Var.f;
                                            if (user != null) {
                                                hw1Var.presentFragment(ProfileActivity.b3(user.id));
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                default:
                                    hw1 hw1Var2 = kt1Var2.a;
                                    t7 t7Var = hw1Var2.j0;
                                    if (t7Var != null && hw1Var2.n0 != null) {
                                        t7Var.z();
                                        q7 q7Var = t7Var.R;
                                        if (q7Var != null) {
                                            q7Var.V();
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = hw1Var2.j0.getPopupLayout();
                                        uz5 L = uz5.L(hw1Var2, view);
                                        byte b4 = 1;
                                        boolean z6 = true;
                                        for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                            View childAt = popupLayout.M.getChildAt(i6);
                                            if (childAt != null && childAt.getVisibility() == 0) {
                                                if (childAt instanceof l8) {
                                                    if (!z6) {
                                                        L.k();
                                                        z6 = true;
                                                    }
                                                } else if (childAt instanceof c8) {
                                                    c8 c8Var = (c8) childAt;
                                                    CharSequence text = c8Var.getTextView().getText();
                                                    Drawable drawable = c8Var.getIconResId() == 0 ? c8Var.getImageView().getDrawable() : null;
                                                    Drawable z99Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new z99(R.raw.boosts, am.M(24.0f), am.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                                    r7 r7Var = hw1Var2.t1;
                                                    if (r7Var == null || c8Var != r7Var.j) {
                                                        if (c8Var.getTag() instanceof Integer) {
                                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                                            Drawable drawable2 = z99Var;
                                                            L.a(c8Var.getIconResId(), drawable2, text, null, jwb.F8, jwb.E8, new en1(hw1Var2, intValue, (byte) 8));
                                                            if (drawable2 instanceof z99) {
                                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                                if (childAt2 instanceof c8) {
                                                                    c8 c8Var2 = (c8) childAt2;
                                                                    if (c8Var2.getImageView() instanceof ca9) {
                                                                        ca9 ca9Var = (ca9) c8Var2.getImageView();
                                                                        ca9Var.setAnimation((z99) drawable2);
                                                                        ca9Var.d();
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            L.a(c8Var.getIconResId(), z99Var, text, null, jwb.F8, jwb.E8, new jp1(c8Var, b4));
                                                        }
                                                    } else if (hw1Var2.getMessagesController().p2(hw1Var2.l6, hw1Var2.c(), null)) {
                                                        L.b(c8Var.getIconResId(), text, new po1(hw1Var2, (byte) 9), false);
                                                    } else {
                                                        L.b(c8Var.getIconResId(), text, new ek1(hw1Var2, L, (byte) 10), false);
                                                    }
                                                    z6 = false;
                                                }
                                            }
                                        }
                                        L.Y(5);
                                        L.d0(0.0f, -view.getHeight());
                                        L.c0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    dz8Var.addView(pgbVar, b1f.f(48.0f, -1, 51, am.M(6.0f), i2 - am.M(1.0f), am.M(52.0f), 0));
                    pgbVar.addView(lf0Var, b1f.f(40.0f, 40, 51, am.M(6.0f), am.M(4.0f), 0, 0));
                    ImageView imageView = new ImageView(activity);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    imageView.setImageResource(R.drawable.ic_ab_other);
                    int w02 = jwb.w0(i5, ewbVar);
                    mode = PorterDuff.Mode.SRC_IN;
                    imageView.setColorFilter(new PorterDuffColorFilter(w02, mode));
                    final byte b3 = 1;
                    imageView.setBackground(jwb.f0(jwb.r1(0.06f, jwb.w0(i5, ewbVar)), 1, -1));
                    imageView.setContentDescription(jh6.M0(2131754834, null));
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: j8c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b32 = b3;
                            kt1 kt1Var2 = kt1Var;
                            switch (b32) {
                                case 0:
                                    hw1 hw1Var = kt1Var2.a;
                                    hw1Var.n0.d();
                                    if (hw1Var.d8()) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("dialog_id", hw1Var.getUserConfig().e());
                                        hw1Var.presentFragment(new zr6(bundle, null));
                                        break;
                                    } else {
                                        boolean p02 = ve2.p0(hw1Var.e);
                                        TLRPC.Chat chat = hw1Var.e;
                                        if (p02) {
                                            hw1Var.presentFragment(ProfileActivity.b3(-chat.linked_monoforum_id));
                                            break;
                                        } else if (chat != null) {
                                            hw1Var.presentFragment(ProfileActivity.b3(-chat.id));
                                            break;
                                        } else {
                                            TLRPC.User user = hw1Var.f;
                                            if (user != null) {
                                                hw1Var.presentFragment(ProfileActivity.b3(user.id));
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                default:
                                    hw1 hw1Var2 = kt1Var2.a;
                                    t7 t7Var = hw1Var2.j0;
                                    if (t7Var != null && hw1Var2.n0 != null) {
                                        t7Var.z();
                                        q7 q7Var = t7Var.R;
                                        if (q7Var != null) {
                                            q7Var.V();
                                        }
                                        ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = hw1Var2.j0.getPopupLayout();
                                        uz5 L = uz5.L(hw1Var2, view);
                                        byte b4 = 1;
                                        boolean z6 = true;
                                        for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                            View childAt = popupLayout.M.getChildAt(i6);
                                            if (childAt != null && childAt.getVisibility() == 0) {
                                                if (childAt instanceof l8) {
                                                    if (!z6) {
                                                        L.k();
                                                        z6 = true;
                                                    }
                                                } else if (childAt instanceof c8) {
                                                    c8 c8Var = (c8) childAt;
                                                    CharSequence text = c8Var.getTextView().getText();
                                                    Drawable drawable = c8Var.getIconResId() == 0 ? c8Var.getImageView().getDrawable() : null;
                                                    Drawable z99Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new z99(R.raw.boosts, am.M(24.0f), am.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                                    r7 r7Var = hw1Var2.t1;
                                                    if (r7Var == null || c8Var != r7Var.j) {
                                                        if (c8Var.getTag() instanceof Integer) {
                                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                                            Drawable drawable2 = z99Var;
                                                            L.a(c8Var.getIconResId(), drawable2, text, null, jwb.F8, jwb.E8, new en1(hw1Var2, intValue, (byte) 8));
                                                            if (drawable2 instanceof z99) {
                                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                                if (childAt2 instanceof c8) {
                                                                    c8 c8Var2 = (c8) childAt2;
                                                                    if (c8Var2.getImageView() instanceof ca9) {
                                                                        ca9 ca9Var = (ca9) c8Var2.getImageView();
                                                                        ca9Var.setAnimation((z99) drawable2);
                                                                        ca9Var.d();
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            L.a(c8Var.getIconResId(), z99Var, text, null, jwb.F8, jwb.E8, new jp1(c8Var, b4));
                                                        }
                                                    } else if (hw1Var2.getMessagesController().p2(hw1Var2.l6, hw1Var2.c(), null)) {
                                                        L.b(c8Var.getIconResId(), text, new po1(hw1Var2, (byte) 9), false);
                                                    } else {
                                                        L.b(c8Var.getIconResId(), text, new ek1(hw1Var2, L, (byte) 10), false);
                                                    }
                                                    z6 = false;
                                                }
                                            }
                                        }
                                        L.Y(5);
                                        L.d0(0.0f, -view.getHeight());
                                        L.c0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    dz8Var.addView(imageView, b1f.f(40.0f, 40, 53, 0, am.M(3.0f) + i2, am.M(8.0f), 0));
                    this.n = imageView;
                    TextView textView = new TextView(activity);
                    textView.setTextSize(1, 16.0f);
                    textView.setTypeface(am.o());
                    textView.setSingleLine();
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setTextColor(jwb.w0(i5, ewbVar));
                    textView.setText(str);
                    textView.setIncludeFontPadding(false);
                    pgbVar.addView(textView, b1f.f(-2.0f, -1, 51, am.M(58.0f), am.M(7.0f), am.M(6.0f), 0));
                    TextView textView2 = new TextView(activity);
                    textView2.setTextSize(1, 13.0f);
                    textView2.setSingleLine();
                    textView2.setEllipsize(truncateAt);
                    int i6 = jwb.y6;
                    textView2.setTextColor(jwb.w0(i6, ewbVar));
                    textView2.setText(H);
                    textView2.setIncludeFontPadding(false);
                    pgbVar.addView(textView2, b1f.f(-2.0f, -1, 51, am.M(58.0f), am.M(26.0f), am.M(6.0f), 0));
                    FrameLayout frameLayout = new FrameLayout(activity);
                    int M = am.M(4.0f);
                    frameLayout.setPadding(M, M, M, M);
                    frameLayout.setBackground(new l8c(this, M));
                    ImageView imageView2 = new ImageView(activity);
                    imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    imageView2.setImageResource(R.drawable.outline_header_search);
                    imageView2.setColorFilter(new PorterDuffColorFilter(jwb.w0(i6, ewbVar), mode));
                    frameLayout.addView(imageView2, b1f.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
                    EditText editText = new EditText(activity);
                    this.w = editText;
                    editText.setBackground(null);
                    editText.setPadding(0, 0, 0, 0);
                    editText.setTextSize(1, 15.0f);
                    editText.setSingleLine();
                    editText.setImeOptions(268435459);
                    editText.setHint(jh6.M0(2131745492, null));
                    editText.setHintTextColor(jwb.w0(i6, ewbVar));
                    editText.setTextColor(jwb.w0(i5, ewbVar));
                    byte b4 = 22;
                    editText.addTextChangedListener(new rl6(this, b4));
                    frameLayout.addView(editText, b1f.d(-1, -1.0f, ru7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
                    dz8Var.addView(frameLayout, b1f.f(48.0f, -1, 51, am.M(12.0f) - M, (am.M(56.0f) + i2) - M, am.M(8.0f) - M, 0));
                    ye9 ye9Var = new ye9(activity, ewbVar);
                    this.r = ye9Var;
                    ye9Var.setLayoutManager(new pa6());
                    ye9Var.setPadding(0, am.M(4.0f), 0, am.M(8.0f));
                    ye9Var.setClipToPadding(false);
                    ye9Var.setVerticalScrollBarEnabled(false);
                    he3 he3Var = new he3();
                    he3Var.m = false;
                    he3Var.C = false;
                    r63 r63Var = r63.h;
                    he3Var.i = r63Var;
                    he3Var.n(350L);
                    he3Var.d = (short) 160;
                    ye9Var.setItemAnimator(he3Var);
                    ye9Var.setSelectorRadius(am.M(16.0f));
                    ye9Var.setSelectorDrawableColor(jwb.r1(0.06f, jwb.w0(i5, ewbVar)));
                    n8c n8cVar = new n8c(this);
                    this.s = n8cVar;
                    ye9Var.setAdapter(n8cVar);
                    ye9Var.setOnItemClickListener(new l0(this, kt1Var, b4));
                    ye9Var.setOnItemLongClickListener((oe9) new n4a(this, kt1Var, (byte) 17));
                    ye9Var.j(new m8c(this, i, j));
                    dz8Var.addView(ye9Var, b1f.f(-1.0f, -1, ru7.D1, am.M(8.0f), am.M(100.0f) + i2, am.M(8.0f), 0));
                    zwb zwbVar = new zwb(activity, ewbVar, (byte) 13);
                    this.S = zwbVar;
                    zwbVar.setLayoutManager(new pa6(0, false));
                    zwbVar.setPadding(am.M(9.0f), 0, am.M(9.0f), 0);
                    zwbVar.setClipToPadding(false);
                    zwbVar.setHorizontalScrollBarEnabled(false);
                    zwbVar.setOverScrollMode(2);
                    he3 he3Var2 = new he3();
                    he3Var2.m = false;
                    he3Var2.C = false;
                    he3Var2.o(r63Var);
                    he3Var2.n(320L);
                    zwbVar.setItemAnimator(he3Var2);
                    wy0 wy0Var = new wy0(this, (byte) 11);
                    this.T = wy0Var;
                    zwbVar.setAdapter(wy0Var);
                    zwbVar.setOnItemClickListener(new cb9(this, (byte) 27));
                    zwbVar.setVisibility(8);
                    dz8Var.addView(zwbVar, b1f.f(36.0f, -1, 51, 0, am.M(100.0f) + i2, 0, 0));
                    int i7 = jwb.d6;
                    w0 = jwb.w0(i7, ewbVar);
                    View view = new View(activity);
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{w0, vo2.o(w0, 0)}));
                    dz8Var.addView(view, b1f.f(am.M(16.0f), -1, 51, 0, am.M(100.0f) + i2, 0, 0));
                    View view2 = new View(activity);
                    this.G = view2;
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{w0, vo2.o(w0, 0)}));
                    dz8Var.addView(view2, b1f.e(-1, 24, 87));
                    this.F = view;
                    o();
                    TLRPC.User X1 = j <= 0 ? li7.s1(i).X1(Long.valueOf(j)) : null;
                    if (!z3 && !z5 && ((M02 != null && ve2.w(15, M02)) || rjc.x(X1))) {
                        FrameLayout frameLayout2 = new FrameLayout(activity);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(am.M(25.0f));
                        gradientDrawable.setColor(vo2.o(w0, ru7.A3));
                        frameLayout2.setBackground(gradientDrawable);
                        frameLayout2.setElevation(am.M(2.0f));
                        frameLayout2.setPadding(am.M(3.0f), am.M(3.0f), am.M(3.0f), am.M(3.0f));
                        TextView textView3 = new TextView(activity);
                        textView3.setTextSize(1, 14.0f);
                        textView3.setTypeface(am.o());
                        int i8 = jwb.Hi;
                        textView3.setTextColor(jwb.w0(i8, ewbVar));
                        textView3.setText(jh6.M0(2131747978, null));
                        textView3.setGravity(17);
                        textView3.setPadding(am.M(20.0f), 0, am.M(22.0f), 0);
                        textView3.setCompoundDrawablePadding(am.M(8.0f));
                        Drawable mutate = activity.getDrawable(R.drawable.filled_topic_new_24).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(jwb.w0(i8, ewbVar), mode));
                        textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
                        textView3.setBackground(jwb.b0(am.M(22.0f), jwb.w0(jwb.Di, ewbVar)));
                        n7f.a(textView3);
                        textView3.setOnClickListener(new tib(this, kt1Var, (byte) 6));
                        frameLayout2.addView(textView3, b1f.c(44.0f, -2));
                        dz8Var.addView(frameLayout2, b1f.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
                        this.E = frameLayout2;
                    }
                    dz8Var.setBackgroundColor(jwb.w0(i7, ewbVar));
                    setProgress(0.0f);
                }
                TLRPC.User X12 = s1.X1(Long.valueOf(j));
                if (X12 != null) {
                    zc0Var.q(X12);
                    lf0Var.g(X12, zc0Var);
                    str2 = rjc.r(X12);
                }
                M0 = jh6.M0(2131743570, null);
            }
            H = M0;
        }
        str = str2;
        pgb pgbVar2 = new pgb(activity);
        int i52 = jwb.G6;
        z3 = z;
        boolean z52 = z2;
        pgbVar2.setBackground(jwb.Y(jwb.r1(0.06f, jwb.w0(i52, ewbVar)), 24, 24));
        final byte b22 = 0;
        pgbVar2.setOnClickListener(new View.OnClickListener() { // from class: j8c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b32 = b22;
                kt1 kt1Var2 = kt1Var;
                switch (b32) {
                    case 0:
                        hw1 hw1Var = kt1Var2.a;
                        hw1Var.n0.d();
                        if (hw1Var.d8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", hw1Var.getUserConfig().e());
                            hw1Var.presentFragment(new zr6(bundle, null));
                            break;
                        } else {
                            boolean p02 = ve2.p0(hw1Var.e);
                            TLRPC.Chat chat = hw1Var.e;
                            if (p02) {
                                hw1Var.presentFragment(ProfileActivity.b3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                hw1Var.presentFragment(ProfileActivity.b3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = hw1Var.f;
                                if (user != null) {
                                    hw1Var.presentFragment(ProfileActivity.b3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        hw1 hw1Var2 = kt1Var2.a;
                        t7 t7Var = hw1Var2.j0;
                        if (t7Var != null && hw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.V();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = hw1Var2.j0.getPopupLayout();
                            uz5 L = uz5.L(hw1Var2, view3);
                            byte b42 = 1;
                            boolean z6 = true;
                            for (int i62 = 0; i62 < popupLayout.getItemsCount(); i62++) {
                                View childAt = popupLayout.M.getChildAt(i62);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        Drawable drawable = c8Var.getIconResId() == 0 ? c8Var.getImageView().getDrawable() : null;
                                        Drawable z99Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new z99(R.raw.boosts, am.M(24.0f), am.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = hw1Var2.t1;
                                        if (r7Var == null || c8Var != r7Var.j) {
                                            if (c8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) c8Var.getTag()).intValue();
                                                Drawable drawable2 = z99Var;
                                                L.a(c8Var.getIconResId(), drawable2, text, null, jwb.F8, jwb.E8, new en1(hw1Var2, intValue, (byte) 8));
                                                if (drawable2 instanceof z99) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof c8) {
                                                        c8 c8Var2 = (c8) childAt2;
                                                        if (c8Var2.getImageView() instanceof ca9) {
                                                            ca9 ca9Var = (ca9) c8Var2.getImageView();
                                                            ca9Var.setAnimation((z99) drawable2);
                                                            ca9Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(c8Var.getIconResId(), z99Var, text, null, jwb.F8, jwb.E8, new jp1(c8Var, b42));
                                            }
                                        } else if (hw1Var2.getMessagesController().p2(hw1Var2.l6, hw1Var2.c(), null)) {
                                            L.b(c8Var.getIconResId(), text, new po1(hw1Var2, (byte) 9), false);
                                        } else {
                                            L.b(c8Var.getIconResId(), text, new ek1(hw1Var2, L, (byte) 10), false);
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view3.getHeight());
                            L.c0();
                            break;
                        }
                        break;
                }
            }
        });
        dz8Var.addView(pgbVar2, b1f.f(48.0f, -1, 51, am.M(6.0f), i2 - am.M(1.0f), am.M(52.0f), 0));
        pgbVar2.addView(lf0Var, b1f.f(40.0f, 40, 51, am.M(6.0f), am.M(4.0f), 0, 0));
        ImageView imageView3 = new ImageView(activity);
        imageView3.setScaleType(ImageView.ScaleType.CENTER);
        imageView3.setImageResource(R.drawable.ic_ab_other);
        int w022 = jwb.w0(i52, ewbVar);
        mode = PorterDuff.Mode.SRC_IN;
        imageView3.setColorFilter(new PorterDuffColorFilter(w022, mode));
        final byte b32 = 1;
        imageView3.setBackground(jwb.f0(jwb.r1(0.06f, jwb.w0(i52, ewbVar)), 1, -1));
        imageView3.setContentDescription(jh6.M0(2131754834, null));
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: j8c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b322 = b32;
                kt1 kt1Var2 = kt1Var;
                switch (b322) {
                    case 0:
                        hw1 hw1Var = kt1Var2.a;
                        hw1Var.n0.d();
                        if (hw1Var.d8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", hw1Var.getUserConfig().e());
                            hw1Var.presentFragment(new zr6(bundle, null));
                            break;
                        } else {
                            boolean p02 = ve2.p0(hw1Var.e);
                            TLRPC.Chat chat = hw1Var.e;
                            if (p02) {
                                hw1Var.presentFragment(ProfileActivity.b3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                hw1Var.presentFragment(ProfileActivity.b3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = hw1Var.f;
                                if (user != null) {
                                    hw1Var.presentFragment(ProfileActivity.b3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        hw1 hw1Var2 = kt1Var2.a;
                        t7 t7Var = hw1Var2.j0;
                        if (t7Var != null && hw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.V();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = hw1Var2.j0.getPopupLayout();
                            uz5 L = uz5.L(hw1Var2, view3);
                            byte b42 = 1;
                            boolean z6 = true;
                            for (int i62 = 0; i62 < popupLayout.getItemsCount(); i62++) {
                                View childAt = popupLayout.M.getChildAt(i62);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        Drawable drawable = c8Var.getIconResId() == 0 ? c8Var.getImageView().getDrawable() : null;
                                        Drawable z99Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new z99(R.raw.boosts, am.M(24.0f), am.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = hw1Var2.t1;
                                        if (r7Var == null || c8Var != r7Var.j) {
                                            if (c8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) c8Var.getTag()).intValue();
                                                Drawable drawable2 = z99Var;
                                                L.a(c8Var.getIconResId(), drawable2, text, null, jwb.F8, jwb.E8, new en1(hw1Var2, intValue, (byte) 8));
                                                if (drawable2 instanceof z99) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof c8) {
                                                        c8 c8Var2 = (c8) childAt2;
                                                        if (c8Var2.getImageView() instanceof ca9) {
                                                            ca9 ca9Var = (ca9) c8Var2.getImageView();
                                                            ca9Var.setAnimation((z99) drawable2);
                                                            ca9Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(c8Var.getIconResId(), z99Var, text, null, jwb.F8, jwb.E8, new jp1(c8Var, b42));
                                            }
                                        } else if (hw1Var2.getMessagesController().p2(hw1Var2.l6, hw1Var2.c(), null)) {
                                            L.b(c8Var.getIconResId(), text, new po1(hw1Var2, (byte) 9), false);
                                        } else {
                                            L.b(c8Var.getIconResId(), text, new ek1(hw1Var2, L, (byte) 10), false);
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view3.getHeight());
                            L.c0();
                            break;
                        }
                        break;
                }
            }
        });
        dz8Var.addView(imageView3, b1f.f(40.0f, 40, 53, 0, am.M(3.0f) + i2, am.M(8.0f), 0));
        this.n = imageView3;
        TextView textView4 = new TextView(activity);
        textView4.setTextSize(1, 16.0f);
        textView4.setTypeface(am.o());
        textView4.setSingleLine();
        TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt2);
        textView4.setTextColor(jwb.w0(i52, ewbVar));
        textView4.setText(str);
        textView4.setIncludeFontPadding(false);
        pgbVar2.addView(textView4, b1f.f(-2.0f, -1, 51, am.M(58.0f), am.M(7.0f), am.M(6.0f), 0));
        TextView textView22 = new TextView(activity);
        textView22.setTextSize(1, 13.0f);
        textView22.setSingleLine();
        textView22.setEllipsize(truncateAt2);
        int i62 = jwb.y6;
        textView22.setTextColor(jwb.w0(i62, ewbVar));
        textView22.setText(H);
        textView22.setIncludeFontPadding(false);
        pgbVar2.addView(textView22, b1f.f(-2.0f, -1, 51, am.M(58.0f), am.M(26.0f), am.M(6.0f), 0));
        FrameLayout frameLayout3 = new FrameLayout(activity);
        int M2 = am.M(4.0f);
        frameLayout3.setPadding(M2, M2, M2, M2);
        frameLayout3.setBackground(new l8c(this, M2));
        ImageView imageView22 = new ImageView(activity);
        imageView22.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView22.setImageResource(R.drawable.outline_header_search);
        imageView22.setColorFilter(new PorterDuffColorFilter(jwb.w0(i62, ewbVar), mode));
        frameLayout3.addView(imageView22, b1f.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText2 = new EditText(activity);
        this.w = editText2;
        editText2.setBackground(null);
        editText2.setPadding(0, 0, 0, 0);
        editText2.setTextSize(1, 15.0f);
        editText2.setSingleLine();
        editText2.setImeOptions(268435459);
        editText2.setHint(jh6.M0(2131745492, null));
        editText2.setHintTextColor(jwb.w0(i62, ewbVar));
        editText2.setTextColor(jwb.w0(i52, ewbVar));
        byte b42 = 22;
        editText2.addTextChangedListener(new rl6(this, b42));
        frameLayout3.addView(editText2, b1f.d(-1, -1.0f, ru7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        dz8Var.addView(frameLayout3, b1f.f(48.0f, -1, 51, am.M(12.0f) - M2, (am.M(56.0f) + i2) - M2, am.M(8.0f) - M2, 0));
        ye9 ye9Var2 = new ye9(activity, ewbVar);
        this.r = ye9Var2;
        ye9Var2.setLayoutManager(new pa6());
        ye9Var2.setPadding(0, am.M(4.0f), 0, am.M(8.0f));
        ye9Var2.setClipToPadding(false);
        ye9Var2.setVerticalScrollBarEnabled(false);
        he3 he3Var3 = new he3();
        he3Var3.m = false;
        he3Var3.C = false;
        r63 r63Var2 = r63.h;
        he3Var3.i = r63Var2;
        he3Var3.n(350L);
        he3Var3.d = (short) 160;
        ye9Var2.setItemAnimator(he3Var3);
        ye9Var2.setSelectorRadius(am.M(16.0f));
        ye9Var2.setSelectorDrawableColor(jwb.r1(0.06f, jwb.w0(i52, ewbVar)));
        n8c n8cVar2 = new n8c(this);
        this.s = n8cVar2;
        ye9Var2.setAdapter(n8cVar2);
        ye9Var2.setOnItemClickListener(new l0(this, kt1Var, b42));
        ye9Var2.setOnItemLongClickListener((oe9) new n4a(this, kt1Var, (byte) 17));
        ye9Var2.j(new m8c(this, i, j));
        dz8Var.addView(ye9Var2, b1f.f(-1.0f, -1, ru7.D1, am.M(8.0f), am.M(100.0f) + i2, am.M(8.0f), 0));
        zwb zwbVar2 = new zwb(activity, ewbVar, (byte) 13);
        this.S = zwbVar2;
        zwbVar2.setLayoutManager(new pa6(0, false));
        zwbVar2.setPadding(am.M(9.0f), 0, am.M(9.0f), 0);
        zwbVar2.setClipToPadding(false);
        zwbVar2.setHorizontalScrollBarEnabled(false);
        zwbVar2.setOverScrollMode(2);
        he3 he3Var22 = new he3();
        he3Var22.m = false;
        he3Var22.C = false;
        he3Var22.o(r63Var2);
        he3Var22.n(320L);
        zwbVar2.setItemAnimator(he3Var22);
        wy0 wy0Var2 = new wy0(this, (byte) 11);
        this.T = wy0Var2;
        zwbVar2.setAdapter(wy0Var2);
        zwbVar2.setOnItemClickListener(new cb9(this, (byte) 27));
        zwbVar2.setVisibility(8);
        dz8Var.addView(zwbVar2, b1f.f(36.0f, -1, 51, 0, am.M(100.0f) + i2, 0, 0));
        int i72 = jwb.d6;
        w0 = jwb.w0(i72, ewbVar);
        View view3 = new View(activity);
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{w0, vo2.o(w0, 0)}));
        dz8Var.addView(view3, b1f.f(am.M(16.0f), -1, 51, 0, am.M(100.0f) + i2, 0, 0));
        View view22 = new View(activity);
        this.G = view22;
        view22.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{w0, vo2.o(w0, 0)}));
        dz8Var.addView(view22, b1f.e(-1, 24, 87));
        this.F = view3;
        o();
        if (j <= 0) {
        }
        if (!z3) {
            FrameLayout frameLayout22 = new FrameLayout(activity);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(am.M(25.0f));
            gradientDrawable2.setColor(vo2.o(w0, ru7.A3));
            frameLayout22.setBackground(gradientDrawable2);
            frameLayout22.setElevation(am.M(2.0f));
            frameLayout22.setPadding(am.M(3.0f), am.M(3.0f), am.M(3.0f), am.M(3.0f));
            TextView textView32 = new TextView(activity);
            textView32.setTextSize(1, 14.0f);
            textView32.setTypeface(am.o());
            int i82 = jwb.Hi;
            textView32.setTextColor(jwb.w0(i82, ewbVar));
            textView32.setText(jh6.M0(2131747978, null));
            textView32.setGravity(17);
            textView32.setPadding(am.M(20.0f), 0, am.M(22.0f), 0);
            textView32.setCompoundDrawablePadding(am.M(8.0f));
            Drawable mutate2 = activity.getDrawable(R.drawable.filled_topic_new_24).mutate();
            mutate2.setColorFilter(new PorterDuffColorFilter(jwb.w0(i82, ewbVar), mode));
            textView32.setCompoundDrawablesWithIntrinsicBounds(mutate2, (Drawable) null, (Drawable) null, (Drawable) null);
            textView32.setBackground(jwb.b0(am.M(22.0f), jwb.w0(jwb.Di, ewbVar)));
            n7f.a(textView32);
            textView32.setOnClickListener(new tib(this, kt1Var, (byte) 6));
            frameLayout22.addView(textView32, b1f.c(44.0f, -2));
            dz8Var.addView(frameLayout22, b1f.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout22;
        }
        dz8Var.setBackgroundColor(jwb.w0(i72, ewbVar));
        setProgress(0.0f);
    }

    private int getPanelWidth() {
        return this.J + this.I;
    }

    private void setTagsShown(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a0, z ? 1.0f : 0.0f);
        this.b0 = ofFloat;
        ofFloat.addUpdateListener(new g8c(this, (byte) 1));
        this.b0.addListener(new k8c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(r63.h);
        this.b0.start();
    }

    public final void a(float f, float f2) {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        float f3 = this.y;
        if (f3 == f) {
            setProgress(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.K = ofFloat;
        ofFloat.addUpdateListener(new g8c(this, (byte) 2));
        this.K.addListener(new k8c(this, (byte) 2));
        this.K.setDuration(Math.abs(f2) > ((float) am.M(300.0f)) ? (long) Math.max(150.0f, Math.min(320.0f, ((Math.abs(f - this.y) * getPanelWidth()) / Math.abs(f2)) * 1000.0f * 2.0f)) : 320L);
        this.K.setInterpolator(r63.h);
        this.K.start();
    }

    public final void b(float f) {
        zwb zwbVar = this.S;
        int childCount = zwbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zwbVar.getChildAt(i);
            float U1 = am.U1(0.6f, 1.0f, f);
            childAt.setScaleX(U1);
            childAt.setScaleY(U1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        h8c h8cVar = this.P;
        if (h8cVar != null) {
            am.r(h8cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        am.w1(this.w);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.v5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else {
            if (i == 2) {
                n();
                return;
            }
            if (i == ru7.j3) {
                if (this.d) {
                    n();
                }
            } else if (i == ru7.n4) {
                am.e0(this.r, new jn0((byte) 12));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int r1 = jwb.r1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(r1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        kt1 kt1Var = this.f;
        if (kt1Var != null && this.y > 0.0f) {
            kt1Var.a.B6(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked != 1 && actionMasked != 3) {
            return dispatchTouchEvent;
        }
        this.c0 = false;
        setVisibility(this.y <= 0.0f ? 8 : 0);
        return dispatchTouchEvent;
    }

    public final TLObject e(o8c o8cVar) {
        long n;
        li7 s1 = li7.s1(this.a);
        a1a a1aVar = o8cVar.b;
        if (a1aVar != null) {
            n = a1aVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = o8cVar.a;
            if (tL_forumTopic == null || !this.c) {
                return null;
            }
            n = fi3.n(tL_forumTopic.from_id);
        }
        return n >= 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        li7 s1 = li7.s1(i);
        if (j == djc.h(i).e()) {
            return jh6.M0(2131748030, null);
        }
        if (j == 2666000) {
            return jh6.M0(2131754237, null);
        }
        if (j >= 0) {
            return rjc.r(s1.X1(Long.valueOf(j)));
        }
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        return M0 != null ? M0.title : "";
    }

    public final boolean g() {
        return (this.d || this.c || this.b >= 0) ? false : true;
    }

    public int getContentWidth() {
        return this.J;
    }

    public float getProgress() {
        return this.y;
    }

    public final boolean h() {
        return (this.V == 0 && this.W == null) ? false : true;
    }

    public final boolean i() {
        if (this.d || this.c) {
            return false;
        }
        return !TextUtils.isEmpty(this.M) || h();
    }

    public final void j() {
        if (this.P == null && this.O == 0 && !this.R && i()) {
            String str = this.M;
            long j = this.V;
            Boolean bool = this.W;
            z6c z6cVar = li7.s1(this.a).j4;
            long j2 = -this.b;
            y6c y6cVar = this.Q;
            i8c i8cVar = new i8c(this, str, j, bool);
            z6cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = z6cVar.getMessagesController().j1(-j2);
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tL_messages_getForumTopics.q = str;
            tL_messages_getForumTopics.icon_emoji_id = j != 0 ? Long.valueOf(j) : null;
            tL_messages_getForumTopics.closed = bool;
            if (y6cVar != null) {
                tL_messages_getForumTopics.offset_date = y6cVar.a;
                tL_messages_getForumTopics.offset_id = y6cVar.b;
                tL_messages_getForumTopics.offset_topic = y6cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = z6cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new de7((Object) z6cVar, j2, (Object) i8cVar, (byte) 19));
        }
    }

    public final boolean k(o8c o8cVar) {
        if (!h()) {
            return true;
        }
        TLRPC.TL_forumTopic tL_forumTopic = o8cVar.a;
        if (tL_forumTopic == null) {
            return false;
        }
        long j = this.V;
        if (j != 0 && tL_forumTopic.icon_emoji_id != j) {
            return false;
        }
        Boolean bool = this.W;
        return bool == null || tL_forumTopic.closed == bool.booleanValue();
    }

    public final void l(boolean z) {
        c();
        this.N.clear();
        this.Q = null;
        this.R = false;
        if (i()) {
            h8c h8cVar = new h8c(this, (byte) 0);
            this.P = h8cVar;
            am.g3(h8cVar, z ? 350L : 0L);
        }
    }

    public final boolean m(o8c o8cVar) {
        String str;
        a1a a1aVar = o8cVar.b;
        String str2 = "";
        if (a1aVar != null) {
            String f = f(a1aVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(o8cVar);
            if (e instanceof TLRPC.User) {
                str2 = rjc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = o8cVar.a;
                if (tL_forumTopic != null && (str = tL_forumTopic.title) != null) {
                    str2 = str;
                }
            }
        }
        return str2.toLowerCase().contains(this.M);
    }

    public final void n() {
        float f;
        boolean z;
        ArrayList l;
        boolean z2;
        String str;
        float f2;
        ArrayList arrayList;
        boolean z3;
        int visibility = getVisibility();
        n8c n8cVar = this.s;
        if (visibility == 0 || this.y > 0.0f || n8cVar.c.size() <= 0) {
            ArrayList arrayList2 = n8cVar.c;
            String str2 = n8cVar.d;
            s8c s8cVar = n8cVar.e;
            long j = s8cVar.b;
            int i = s8cVar.a;
            String str3 = s8cVar.M;
            boolean z4 = s8cVar.d;
            boolean z5 = TextUtils.equals(str2, str3) && s8cVar.y > 0.0f && !arrayList2.isEmpty();
            n8cVar.d = s8cVar.M;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            if (z4) {
                f = 0.0f;
                z = z5;
                l = null;
            } else {
                f = 0.0f;
                z = z5;
                l = li7.s1(i).j4.l(-j);
            }
            if (z4) {
                z2 = z4;
                str = null;
            } else {
                wy0 wy0Var = s8cVar.T;
                ArrayList arrayList4 = s8cVar.U;
                if (s8cVar.g()) {
                    f2 = f;
                    arrayList = (ArrayList) li7.s1(i).j4.f.f(-j);
                } else {
                    f2 = f;
                    arrayList = null;
                }
                ArrayList arrayList5 = new ArrayList();
                z2 = z4;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        long longValue = ((Long) obj).longValue();
                        if (longValue != 0) {
                            ArrayList arrayList6 = arrayList;
                            p8c p8cVar = new p8c();
                            p8cVar.a = longValue;
                            arrayList5.add(p8cVar);
                            arrayList = arrayList6;
                        }
                    }
                }
                if (s8cVar.g()) {
                    boolean[] zArr = {false, true};
                    for (int i3 = 0; i3 < 2; i3++) {
                        boolean z6 = zArr[i3];
                        p8c p8cVar2 = new p8c();
                        p8cVar2.b = Boolean.valueOf(z6);
                        arrayList5.add(p8cVar2);
                    }
                }
                if (arrayList5.isEmpty() && s8cVar.h()) {
                    s8cVar.V = 0L;
                    str = null;
                    s8cVar.W = null;
                    s8cVar.l(false);
                } else {
                    str = null;
                }
                ArrayList arrayList7 = new ArrayList(arrayList4);
                arrayList4.clear();
                arrayList4.addAll(arrayList5);
                if (arrayList7.isEmpty() || arrayList5.isEmpty() || s8cVar.a0 <= f2) {
                    z3 = true;
                    wy0Var.f();
                } else {
                    la laVar = new la(arrayList7, arrayList5);
                    z3 = true;
                    m58.a(laVar, true).c(wy0Var);
                }
                s8cVar.setTagsShown(arrayList4.isEmpty() ^ z3);
            }
            if (TextUtils.isEmpty(s8cVar.M) && !s8cVar.h()) {
                arrayList2.add(new o8c(s8cVar));
            }
            if (z2) {
                ArrayList arrayList8 = li7.s1(i).F1().j;
                int size2 = arrayList8.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    o8c o8cVar = new o8c(s8cVar);
                    o8cVar.b = (a1a) obj2;
                    if (!TextUtils.isEmpty(s8cVar.M) && !s8cVar.m(o8cVar)) {
                        TLObject e = s8cVar.e(o8cVar);
                        String p = e instanceof TLRPC.User ? rjc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? ve2.K((TLRPC.Chat) e, false) : str;
                        if (p != null && p.toLowerCase().contains(s8cVar.M)) {
                        }
                    }
                    arrayList2.add(o8cVar);
                }
                n8cVar.E(arrayList3, z);
            } else {
                boolean z7 = z;
                HashSet hashSet = new HashSet();
                if (l != null) {
                    int size3 = l.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = l.get(i5);
                        i5++;
                        o8c o8cVar2 = new o8c(s8cVar);
                        o8cVar2.a = (TLRPC.TL_forumTopic) obj3;
                        if (!TextUtils.isEmpty(s8cVar.M) && !s8cVar.m(o8cVar2)) {
                            TLObject e2 = s8cVar.e(o8cVar2);
                            String p2 = e2 instanceof TLRPC.User ? rjc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? ve2.K((TLRPC.Chat) e2, false) : str;
                            if (p2 != null && p2.toLowerCase().contains(s8cVar.M)) {
                            }
                        }
                        if (s8cVar.k(o8cVar2)) {
                            arrayList2.add(o8cVar2);
                            hashSet.add(Long.valueOf(o8cVar2.a()));
                        }
                    }
                }
                if (s8cVar.i()) {
                    ArrayList arrayList9 = s8cVar.N;
                    int size4 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList9.get(i6);
                        i6++;
                        o8c o8cVar3 = new o8c(s8cVar);
                        o8cVar3.a = (TLRPC.TL_forumTopic) obj4;
                        if (s8cVar.k(o8cVar3) && hashSet.add(Long.valueOf(o8cVar3.a()))) {
                            arrayList2.add(o8cVar3);
                        }
                    }
                }
                n8cVar.E(arrayList3, z7);
            }
            this.r.post(new h8c(this, (byte) 1));
        }
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 == null || (view = this.G) == null) {
            return;
        }
        ye9 ye9Var = this.r;
        view2.setAlpha(Utilities.i(ye9Var.computeVerticalScrollOffset() / am.M(16.0f), 1.0f, 0.0f));
        if (this.E != null) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(Utilities.i(((ye9Var.computeVerticalScrollRange() - ye9Var.computeVerticalScrollOffset()) - ye9Var.computeVerticalScrollExtent()) / am.M(16.0f), 1.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ru7.f(i).a(this, ru7.v5);
        ru7.f(i).a(this, 2);
        ru7.f(i).a(this, ru7.j3);
        ru7.e().a(this, ru7.n4);
        if (g()) {
            z6c z6cVar = li7.s1(i).j4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = z6cVar.n;
            long j2 = -j;
            if (!z6cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - z6cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = z6cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                z6cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new dx2(z6cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ru7.f(i).n(this, ru7.v5);
        ru7.f(i).n(this, 2);
        ru7.f(i).n(this, ru7.j3);
        ru7.e().n(this, ru7.n4);
        c();
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
            this.f0 = false;
            this.g0 = true;
            this.h0 = this.y;
            VelocityTracker velocityTracker = this.i0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            this.i0 = obtain;
            obtain.addMovement(motionEvent);
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && this.g0) {
            VelocityTracker velocityTracker2 = this.i0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.d0;
            float y = motionEvent.getY() - this.e0;
            if (x > ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(x) > Math.abs(y) * 1.5f) {
                this.f0 = true;
                this.d0 = motionEvent.getX();
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WeakHashMap weakHashMap = qpc.a;
        kbd a = jpc.a(this);
        int i5 = a != null ? a.a.f(2).d : 0;
        if (i5 != this.H) {
            this.H = i5;
            ye9 ye9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = am.M(8.0f) + i5;
                view.getLayoutParams().height = am.M(64.0f) + i5;
                ye9Var.setPadding(0, am.M(4.0f), 0, am.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = am.M(24.0f) + i5;
                ye9Var.setPadding(0, am.M(4.0f), 0, am.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        hw1 hw1Var;
        t7 p7;
        a aVar;
        WeakHashMap weakHashMap = qpc.a;
        kbd a = jpc.a(this);
        int i3 = 0;
        int i4 = a != null ? am.I0(a, false).c : 0;
        int i5 = this.I;
        dz8 dz8Var = this.h;
        if (i4 != i5) {
            this.I = i4;
            dz8Var.getLayoutParams().width = getPanelWidth();
            dz8Var.setPadding(0, 0, i4, 0);
            dz8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        kt1 kt1Var = this.f;
        if (kt1Var != null && (p7 = (hw1Var = kt1Var.a).p7()) != null) {
            View view = (View) p7.getParent();
            aVar = ((e) hw1Var).actionBar;
            i3 = (int) ((aVar.getWidth() - ((p7.getWidth() / 2.0f) + (p7.getX() + view.getX()))) + am.M(31.0f));
        }
        int max = Math.max(am.M(200.0f), Math.min(am.M(288.0f), (size - this.I) - i3));
        if (max != this.J) {
            this.J = max;
            dz8Var.getLayoutParams().width = getPanelWidth();
            dz8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.y <= 0.0f) {
            return false;
        }
        VelocityTracker velocityTracker = this.i0;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.i0 = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.d0 = motionEvent.getX();
            this.e0 = motionEvent.getY();
            this.f0 = false;
            this.h0 = this.y;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float x = motionEvent.getX() - this.d0;
                if (!this.f0 && Math.abs(x) > ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    this.f0 = true;
                    this.d0 = motionEvent.getX();
                    this.h0 = this.y;
                }
                if (this.f0) {
                    ValueAnimator valueAnimator = this.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.K = null;
                    }
                    setProgress(this.h0 - ((motionEvent.getX() - this.d0) / this.J));
                }
            }
            return true;
        }
        if (this.f0) {
            this.i0.computeCurrentVelocity(1000);
            settle(this.i0.getXVelocity());
        } else if (motionEvent.getActionMasked() == 1 && motionEvent.getX() < getWidth() - (getPanelWidth() * this.y)) {
            d();
        }
        this.f0 = false;
        this.g0 = false;
        this.i0.recycle();
        this.i0 = null;
        return true;
    }

    public void setCurrentTopic(long j) {
        this.L = j;
        this.s.f();
    }

    public void setMenuAvailable(boolean z) {
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public void setProgress(float f) {
        byte b = 0;
        boolean z = this.y <= 0.0f && f > 0.0f;
        this.y = Utilities.l(f);
        if (z && this.S != null) {
            ValueAnimator valueAnimator = this.k0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.j0 && this.b0 == null) {
                b(0.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.k0 = ofFloat;
                ofFloat.addUpdateListener(new g8c(this, b));
                this.k0.addListener(new k8c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(r63.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            b = 8;
        }
        setVisibility(b);
        invalidate();
        kt1 kt1Var = this.f;
        if (kt1Var != null) {
            kt1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= am.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (z) {
            return;
        }
        am.w1(this.w);
    }
}
