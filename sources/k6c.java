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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k6c extends FrameLayout implements zr7 {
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
    public z5c P;
    public o4c Q;
    public boolean R;
    public final mub S;
    public final ly0 T;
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
    public final rtb e;
    public float e0;
    public final ct1 f;
    public boolean f0;
    public boolean g0;
    public final rw8 h;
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
    public final lc9 r;
    public final f6c s;
    public final EditText w;
    public final Paint x;
    public float y;

    public k6c(Activity activity, int i, long j, rtb rtbVar, final ct1 ct1Var) {
        super(activity);
        int i2;
        boolean z;
        boolean z2;
        String str;
        String M0;
        this.x = new Paint();
        this.H = -1;
        this.J = ol.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(ol.M(13.0f));
        textPaint.setTypeface(ol.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(ol.M(16.0f));
        textPaint2.setTypeface(ol.o());
        textPaint3.setTextSize(ol.M(13.0f));
        textPaint4.setTextSize(ol.M(15.0f));
        cn9.p(textPaint5, ol.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = rtbVar;
        this.f = ct1Var;
        TLRPC.Chat M02 = yg7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = ne2.p0(M02);
        this.c = p0;
        boolean z3 = j == xgc.h(i).e();
        this.d = z3;
        setWillNotDraw(false);
        byte b = 19;
        rw8 rw8Var = new rw8(activity, b);
        this.h = rw8Var;
        rw8Var.setElevation(ol.M(9.0f));
        rw8Var.setOutlineProvider(new fj(b));
        rw8Var.setClipToOutline(true);
        rw8Var.setOnTouchListener(new swb((byte) 2));
        addView(rw8Var, sye.e(ds7.K4, -1, 53));
        int i3 = ol.m;
        yg7 s1 = yg7.s1(i);
        af0 af0Var = new af0(activity);
        af0Var.setRoundRadius(ol.M(20.0f));
        oc0 oc0Var = new oc0((rtb) null);
        if (z3) {
            oc0Var.f(1);
            oc0Var.p = 0.75f;
            af0Var.setImageDrawable(oc0Var);
            String M03 = of6.M0(2131745616, null);
            i2 = i3;
            M0 = of6.G(s1.F1().j.size(), "Chats", new Object[0]);
            z = p0;
            z2 = z3;
            str = M03;
        } else {
            i2 = i3;
            z = p0;
            z2 = z3;
            if (p0) {
                TLRPC.Chat M04 = M02 != null ? s1.M0(Long.valueOf(M02.linked_monoforum_id)) : null;
                M04 = M04 == null ? M02 : M04;
                if (M04 != null) {
                    oc0Var.p(M04);
                    af0Var.g(M04, oc0Var);
                    str = M04.title;
                } else {
                    str = "";
                }
                M0 = of6.M0(2131743624, null);
            } else if (M02 != null) {
                oc0Var.p(M02);
                af0Var.g(M02, oc0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                M0 = i4 > 0 ? of6.H(',', "Members", i4) : of6.M0(2131743637, null);
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 != null) {
                    oc0Var.q(X1);
                    af0Var.g(X1, oc0Var);
                    str = lhc.r(X1);
                } else {
                    str = "";
                }
                M0 = of6.M0(2131743637, null);
            }
        }
        aeb aebVar = new aeb(activity);
        int i5 = wtb.G6;
        boolean z4 = z;
        boolean z5 = z2;
        aebVar.setBackground(wtb.Y(wtb.p1(0.06f, wtb.v0(i5, rtbVar)), 24, 24));
        final byte b2 = 0;
        aebVar.setOnClickListener(new View.OnClickListener() { // from class: b6c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ct1 ct1Var2 = ct1Var;
                switch (b3) {
                    case 0:
                        bw1 bw1Var = ct1Var2.a;
                        bw1Var.n0.d();
                        if (bw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", bw1Var.getUserConfig().e());
                            bw1Var.presentFragment(new cq6(bundle, null));
                            break;
                        } else {
                            boolean p02 = ne2.p0(bw1Var.e);
                            TLRPC.Chat chat = bw1Var.e;
                            if (p02) {
                                bw1Var.presentFragment(ProfileActivity.Q2(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                bw1Var.presentFragment(ProfileActivity.Q2(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = bw1Var.f;
                                if (user != null) {
                                    bw1Var.presentFragment(ProfileActivity.Q2(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        bw1 bw1Var2 = ct1Var2.a;
                        r7 r7Var = bw1Var2.j0;
                        if (r7Var != null && bw1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.Z();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = bw1Var2.j0.getPopupLayout();
                            by5 L = by5.L(bw1Var2, view);
                            byte b4 = 1;
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof j8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof a8) {
                                        a8 a8Var = (a8) childAt;
                                        CharSequence text = a8Var.getTextView().getText();
                                        Drawable drawable = a8Var.getIconResId() == 0 ? a8Var.getImageView().getDrawable() : null;
                                        Drawable k79Var = ((a8Var.getTag() instanceof Integer) && ((Integer) a8Var.getTag()).intValue() == 29) ? new k79(R.raw.boosts, ol.M(24.0f), ol.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        p7 p7Var = bw1Var2.t1;
                                        byte b5 = 8;
                                        if (p7Var == null || a8Var != p7Var.j) {
                                            if (a8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) a8Var.getTag()).intValue();
                                                Drawable drawable2 = k79Var;
                                                L.a(a8Var.getIconResId(), drawable2, text, null, wtb.F8, wtb.E8, new vm1(bw1Var2, intValue, b5));
                                                if (drawable2 instanceof k79) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof a8) {
                                                        a8 a8Var2 = (a8) childAt2;
                                                        if (a8Var2.getImageView() instanceof n79) {
                                                            n79 n79Var = (n79) a8Var2.getImageView();
                                                            n79Var.setAnimation((k79) drawable2);
                                                            n79Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(a8Var.getIconResId(), k79Var, text, null, wtb.F8, wtb.E8, new ap1(a8Var, b4));
                                            }
                                        } else if (bw1Var2.getMessagesController().p2(bw1Var2.l6, bw1Var2.c(), null)) {
                                            L.b(a8Var.getIconResId(), text, new ho1(bw1Var2, b5), false);
                                        } else {
                                            L.b(a8Var.getIconResId(), text, new kk1(bw1Var2, L, (byte) 10), false);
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
        rw8Var.addView(aebVar, sye.f(48.0f, -1, 51, ol.M(6.0f), i2 - ol.M(1.0f), ol.M(52.0f), 0));
        aebVar.addView(af0Var, sye.f(40.0f, 40, 51, ol.M(6.0f), ol.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int v0 = wtb.v0(i5, rtbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(v0, mode));
        final byte b3 = 1;
        imageView.setBackground(wtb.f0(wtb.p1(0.06f, wtb.v0(i5, rtbVar)), 1, -1));
        imageView.setContentDescription(of6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: b6c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ct1 ct1Var2 = ct1Var;
                switch (b32) {
                    case 0:
                        bw1 bw1Var = ct1Var2.a;
                        bw1Var.n0.d();
                        if (bw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", bw1Var.getUserConfig().e());
                            bw1Var.presentFragment(new cq6(bundle, null));
                            break;
                        } else {
                            boolean p02 = ne2.p0(bw1Var.e);
                            TLRPC.Chat chat = bw1Var.e;
                            if (p02) {
                                bw1Var.presentFragment(ProfileActivity.Q2(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                bw1Var.presentFragment(ProfileActivity.Q2(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = bw1Var.f;
                                if (user != null) {
                                    bw1Var.presentFragment(ProfileActivity.Q2(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        bw1 bw1Var2 = ct1Var2.a;
                        r7 r7Var = bw1Var2.j0;
                        if (r7Var != null && bw1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.Z();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = bw1Var2.j0.getPopupLayout();
                            by5 L = by5.L(bw1Var2, view);
                            byte b4 = 1;
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.M.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof j8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof a8) {
                                        a8 a8Var = (a8) childAt;
                                        CharSequence text = a8Var.getTextView().getText();
                                        Drawable drawable = a8Var.getIconResId() == 0 ? a8Var.getImageView().getDrawable() : null;
                                        Drawable k79Var = ((a8Var.getTag() instanceof Integer) && ((Integer) a8Var.getTag()).intValue() == 29) ? new k79(R.raw.boosts, ol.M(24.0f), ol.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        p7 p7Var = bw1Var2.t1;
                                        byte b5 = 8;
                                        if (p7Var == null || a8Var != p7Var.j) {
                                            if (a8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) a8Var.getTag()).intValue();
                                                Drawable drawable2 = k79Var;
                                                L.a(a8Var.getIconResId(), drawable2, text, null, wtb.F8, wtb.E8, new vm1(bw1Var2, intValue, b5));
                                                if (drawable2 instanceof k79) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof a8) {
                                                        a8 a8Var2 = (a8) childAt2;
                                                        if (a8Var2.getImageView() instanceof n79) {
                                                            n79 n79Var = (n79) a8Var2.getImageView();
                                                            n79Var.setAnimation((k79) drawable2);
                                                            n79Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(a8Var.getIconResId(), k79Var, text, null, wtb.F8, wtb.E8, new ap1(a8Var, b4));
                                            }
                                        } else if (bw1Var2.getMessagesController().p2(bw1Var2.l6, bw1Var2.c(), null)) {
                                            L.b(a8Var.getIconResId(), text, new ho1(bw1Var2, b5), false);
                                        } else {
                                            L.b(a8Var.getIconResId(), text, new kk1(bw1Var2, L, (byte) 10), false);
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
        rw8Var.addView(imageView, sye.f(40.0f, 40, 53, 0, ol.M(3.0f) + i2, ol.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(ol.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(wtb.v0(i5, rtbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        aebVar.addView(textView, sye.f(-2.0f, -1, 51, ol.M(58.0f), ol.M(7.0f), ol.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = wtb.y6;
        textView2.setTextColor(wtb.v0(i6, rtbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        aebVar.addView(textView2, sye.f(-2.0f, -1, 51, ol.M(58.0f), ol.M(26.0f), ol.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = ol.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new d6c(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(R.drawable.outline_header_search);
        imageView2.setColorFilter(new PorterDuffColorFilter(wtb.v0(i6, rtbVar), mode));
        frameLayout.addView(imageView2, sye.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(of6.M0(2131745551, null));
        editText.setHintTextColor(wtb.v0(i6, rtbVar));
        editText.setTextColor(wtb.v0(i5, rtbVar));
        editText.addTextChangedListener(new ol6(this, (byte) 20));
        frameLayout.addView(editText, sye.d(-1, -1.0f, ds7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        rw8Var.addView(frameLayout, sye.f(48.0f, -1, 51, ol.M(12.0f) - M, (ol.M(56.0f) + i2) - M, ol.M(8.0f) - M, 0));
        lc9 lc9Var = new lc9(activity, rtbVar);
        this.r = lc9Var;
        lc9Var.setLayoutManager(new u86());
        lc9Var.setPadding(0, ol.M(4.0f), 0, ol.M(8.0f));
        lc9Var.setClipToPadding(false);
        lc9Var.setVerticalScrollBarEnabled(false);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        j63 j63Var = j63.h;
        yd3Var.i = j63Var;
        yd3Var.n(350L);
        yd3Var.d = (short) 160;
        lc9Var.setItemAnimator(yd3Var);
        lc9Var.setSelectorRadius(ol.M(16.0f));
        lc9Var.setSelectorDrawableColor(wtb.p1(0.06f, wtb.v0(i5, rtbVar)));
        f6c f6cVar = new f6c(this);
        this.s = f6cVar;
        lc9Var.setAdapter(f6cVar);
        lc9Var.setOnItemClickListener(new l0(this, ct1Var, (byte) 22));
        lc9Var.setOnItemLongClickListener((bc9) new j2a(this, ct1Var, (byte) 16));
        lc9Var.j(new e6c(this, i, j));
        rw8Var.addView(lc9Var, sye.f(-1.0f, -1, ds7.D1, ol.M(8.0f), ol.M(100.0f) + i2, ol.M(8.0f), 0));
        mub mubVar = new mub(activity, rtbVar, (byte) 13);
        this.S = mubVar;
        mubVar.setLayoutManager(new u86(0, false));
        mubVar.setPadding(ol.M(9.0f), 0, ol.M(9.0f), 0);
        mubVar.setClipToPadding(false);
        mubVar.setHorizontalScrollBarEnabled(false);
        mubVar.setOverScrollMode(2);
        yd3 yd3Var2 = new yd3();
        yd3Var2.m = false;
        yd3Var2.C = false;
        yd3Var2.o(j63Var);
        yd3Var2.n(320L);
        mubVar.setItemAnimator(yd3Var2);
        ly0 ly0Var = new ly0(this, (byte) 11);
        this.T = ly0Var;
        mubVar.setAdapter(ly0Var);
        mubVar.setOnItemClickListener(new c99(this, (byte) 26));
        mubVar.setVisibility(8);
        rw8Var.addView(mubVar, sye.f(36.0f, -1, 51, 0, ol.M(100.0f) + i2, 0, 0));
        int i7 = wtb.d6;
        int v02 = wtb.v0(i7, rtbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v02, lo2.o(v02, 0)}));
        rw8Var.addView(view, sye.f(ol.M(16.0f), -1, 51, 0, ol.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{v02, lo2.o(v02, 0)}));
        rw8Var.addView(view2, sye.e(-1, 24, 87));
        this.F = view;
        o();
        TLRPC.User X12 = j > 0 ? yg7.s1(i).X1(Long.valueOf(j)) : null;
        if (!z4 && !z5 && ((M02 != null && ne2.w(15, M02)) || lhc.x(X12))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(ol.M(25.0f));
            gradientDrawable.setColor(lo2.o(v02, ds7.A3));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(ol.M(2.0f));
            frameLayout2.setPadding(ol.M(3.0f), ol.M(3.0f), ol.M(3.0f), ol.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(ol.o());
            int i8 = wtb.Ji;
            textView3.setTextColor(wtb.v0(i8, rtbVar));
            textView3.setText(of6.M0(2131747994, null));
            textView3.setGravity(17);
            textView3.setPadding(ol.M(20.0f), 0, ol.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(ol.M(8.0f));
            Drawable mutate = activity.getDrawable(R.drawable.filled_topic_new_24).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(wtb.v0(i8, rtbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(wtb.b0(ol.M(22.0f), wtb.v0(wtb.Fi, rtbVar)));
            d5f.a(textView3);
            textView3.setOnClickListener(new znb(this, ct1Var, (byte) 4));
            frameLayout2.addView(textView3, sye.c(44.0f, -2));
            rw8Var.addView(frameLayout2, sye.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        rw8Var.setBackgroundColor(wtb.v0(i7, rtbVar));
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
        ofFloat.addUpdateListener(new x5c(this, (byte) 1));
        this.b0.addListener(new c6c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(j63.h);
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
        ofFloat.addUpdateListener(new x5c(this, (byte) 2));
        this.K.addListener(new c6c(this, (byte) 2));
        this.K.setDuration(Math.abs(f2) > ((float) ol.M(300.0f)) ? (long) Math.max(150.0f, Math.min(320.0f, ((Math.abs(f - this.y) * getPanelWidth()) / Math.abs(f2)) * 1000.0f * 2.0f)) : 320L);
        this.K.setInterpolator(j63.h);
        this.K.start();
    }

    public final void b(float f) {
        mub mubVar = this.S;
        int childCount = mubVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mubVar.getChildAt(i);
            float S1 = ol.S1(0.6f, 1.0f, f);
            childAt.setScaleX(S1);
            childAt.setScaleY(S1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        z5c z5cVar = this.P;
        if (z5cVar != null) {
            ol.r(z5cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        ol.u1(this.w);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.t5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else {
            if (i == 2) {
                n();
                return;
            }
            if (i == ds7.h3) {
                if (this.d) {
                    n();
                }
            } else if (i == ds7.l4) {
                ol.e0(this.r, new ym0((byte) 12));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = wtb.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        ct1 ct1Var = this.f;
        if (ct1Var != null && this.y > 0.0f) {
            ct1Var.a.A6(canvas);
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

    public final TLObject e(g6c g6cVar) {
        long n;
        yg7 s1 = yg7.s1(this.a);
        vy9 vy9Var = g6cVar.b;
        if (vy9Var != null) {
            n = vy9Var.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = g6cVar.a;
            if (tL_forumTopic == null || !this.c) {
                return null;
            }
            n = uh3.n(tL_forumTopic.from_id);
        }
        return n >= 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        yg7 s1 = yg7.s1(i);
        if (j == xgc.h(i).e()) {
            return of6.M0(2131748046, null);
        }
        if (j == 2666000) {
            return of6.M0(2131754237, null);
        }
        if (j >= 0) {
            return lhc.r(s1.X1(Long.valueOf(j)));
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
            p4c p4cVar = yg7.s1(this.a).h4;
            long j2 = -this.b;
            o4c o4cVar = this.Q;
            a6c a6cVar = new a6c(this, str, j, bool);
            p4cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = p4cVar.getMessagesController().j1(-j2);
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tL_messages_getForumTopics.q = str;
            tL_messages_getForumTopics.icon_emoji_id = j != 0 ? Long.valueOf(j) : null;
            tL_messages_getForumTopics.closed = bool;
            if (o4cVar != null) {
                tL_messages_getForumTopics.offset_date = o4cVar.a;
                tL_messages_getForumTopics.offset_id = o4cVar.b;
                tL_messages_getForumTopics.offset_topic = o4cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = p4cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new rc7((Object) p4cVar, j2, (Object) a6cVar, (byte) 19));
        }
    }

    public final boolean k(g6c g6cVar) {
        if (!h()) {
            return true;
        }
        TLRPC.TL_forumTopic tL_forumTopic = g6cVar.a;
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
            z5c z5cVar = new z5c(this, (byte) 0);
            this.P = z5cVar;
            ol.e3(z5cVar, z ? 350L : 0L);
        }
    }

    public final boolean m(g6c g6cVar) {
        String str;
        vy9 vy9Var = g6cVar.b;
        String str2 = "";
        if (vy9Var != null) {
            String f = f(vy9Var.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(g6cVar);
            if (e instanceof TLRPC.User) {
                str2 = lhc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = g6cVar.a;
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
        f6c f6cVar = this.s;
        if (visibility == 0 || this.y > 0.0f || f6cVar.c.size() <= 0) {
            ArrayList arrayList2 = f6cVar.c;
            String str2 = f6cVar.d;
            k6c k6cVar = f6cVar.e;
            long j = k6cVar.b;
            int i = k6cVar.a;
            String str3 = k6cVar.M;
            boolean z4 = k6cVar.d;
            boolean z5 = TextUtils.equals(str2, str3) && k6cVar.y > 0.0f && !arrayList2.isEmpty();
            f6cVar.d = k6cVar.M;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            if (z4) {
                f = 0.0f;
                z = z5;
                l = null;
            } else {
                f = 0.0f;
                z = z5;
                l = yg7.s1(i).h4.l(-j);
            }
            if (z4) {
                z2 = z4;
                str = null;
            } else {
                ly0 ly0Var = k6cVar.T;
                ArrayList arrayList4 = k6cVar.U;
                if (k6cVar.g()) {
                    f2 = f;
                    arrayList = (ArrayList) yg7.s1(i).h4.f.f(-j);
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
                            h6c h6cVar = new h6c();
                            h6cVar.a = longValue;
                            arrayList5.add(h6cVar);
                            arrayList = arrayList6;
                        }
                    }
                }
                if (k6cVar.g()) {
                    boolean[] zArr = {false, true};
                    for (int i3 = 0; i3 < 2; i3++) {
                        boolean z6 = zArr[i3];
                        h6c h6cVar2 = new h6c();
                        h6cVar2.b = Boolean.valueOf(z6);
                        arrayList5.add(h6cVar2);
                    }
                }
                if (arrayList5.isEmpty() && k6cVar.h()) {
                    k6cVar.V = 0L;
                    str = null;
                    k6cVar.W = null;
                    k6cVar.l(false);
                } else {
                    str = null;
                }
                ArrayList arrayList7 = new ArrayList(arrayList4);
                arrayList4.clear();
                arrayList4.addAll(arrayList5);
                if (arrayList7.isEmpty() || arrayList5.isEmpty() || k6cVar.a0 <= f2) {
                    z3 = true;
                    ly0Var.f();
                } else {
                    ja jaVar = new ja(arrayList7, arrayList5);
                    z3 = true;
                    a38.a(jaVar, true).c(ly0Var);
                }
                k6cVar.setTagsShown(arrayList4.isEmpty() ^ z3);
            }
            if (TextUtils.isEmpty(k6cVar.M) && !k6cVar.h()) {
                arrayList2.add(new g6c(k6cVar));
            }
            if (z2) {
                ArrayList arrayList8 = yg7.s1(i).F1().j;
                int size2 = arrayList8.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    g6c g6cVar = new g6c(k6cVar);
                    g6cVar.b = (vy9) obj2;
                    if (!TextUtils.isEmpty(k6cVar.M) && !k6cVar.m(g6cVar)) {
                        TLObject e = k6cVar.e(g6cVar);
                        String p = e instanceof TLRPC.User ? lhc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) e, false) : str;
                        if (p != null && p.toLowerCase().contains(k6cVar.M)) {
                        }
                    }
                    arrayList2.add(g6cVar);
                }
                f6cVar.E(arrayList3, z);
            } else {
                boolean z7 = z;
                HashSet hashSet = new HashSet();
                if (l != null) {
                    int size3 = l.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = l.get(i5);
                        i5++;
                        g6c g6cVar2 = new g6c(k6cVar);
                        g6cVar2.a = (TLRPC.TL_forumTopic) obj3;
                        if (!TextUtils.isEmpty(k6cVar.M) && !k6cVar.m(g6cVar2)) {
                            TLObject e2 = k6cVar.e(g6cVar2);
                            String p2 = e2 instanceof TLRPC.User ? lhc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) e2, false) : str;
                            if (p2 != null && p2.toLowerCase().contains(k6cVar.M)) {
                            }
                        }
                        if (k6cVar.k(g6cVar2)) {
                            arrayList2.add(g6cVar2);
                            hashSet.add(Long.valueOf(g6cVar2.a()));
                        }
                    }
                }
                if (k6cVar.i()) {
                    ArrayList arrayList9 = k6cVar.N;
                    int size4 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList9.get(i6);
                        i6++;
                        g6c g6cVar3 = new g6c(k6cVar);
                        g6cVar3.a = (TLRPC.TL_forumTopic) obj4;
                        if (k6cVar.k(g6cVar3) && hashSet.add(Long.valueOf(g6cVar3.a()))) {
                            arrayList2.add(g6cVar3);
                        }
                    }
                }
                f6cVar.E(arrayList3, z7);
            }
            this.r.post(new z5c(this, (byte) 1));
        }
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 == null || (view = this.G) == null) {
            return;
        }
        lc9 lc9Var = this.r;
        view2.setAlpha(Utilities.i(lc9Var.computeVerticalScrollOffset() / ol.M(16.0f), 1.0f, 0.0f));
        if (this.E != null) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(Utilities.i(((lc9Var.computeVerticalScrollRange() - lc9Var.computeVerticalScrollOffset()) - lc9Var.computeVerticalScrollExtent()) / ol.M(16.0f), 1.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ds7.f(i).a(this, ds7.t5);
        ds7.f(i).a(this, 2);
        ds7.f(i).a(this, ds7.h3);
        ds7.e().a(this, ds7.l4);
        if (g()) {
            p4c p4cVar = yg7.s1(i).h4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = p4cVar.n;
            long j2 = -j;
            if (!p4cVar.getMessagesController().A2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - p4cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = p4cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                p4cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new vw2(p4cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ds7.f(i).n(this, ds7.t5);
        ds7.f(i).n(this, 2);
        ds7.f(i).n(this, ds7.h3);
        ds7.e().n(this, ds7.l4);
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
        WeakHashMap weakHashMap = jnc.a;
        d9d a = cnc.a(this);
        int i5 = a != null ? a.a.f(2).d : 0;
        if (i5 != this.H) {
            this.H = i5;
            lc9 lc9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = ol.M(8.0f) + i5;
                view.getLayoutParams().height = ol.M(64.0f) + i5;
                lc9Var.setPadding(0, ol.M(4.0f), 0, ol.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = ol.M(24.0f) + i5;
                lc9Var.setPadding(0, ol.M(4.0f), 0, ol.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        bw1 bw1Var;
        r7 o7;
        a aVar;
        WeakHashMap weakHashMap = jnc.a;
        d9d a = cnc.a(this);
        int i3 = 0;
        int i4 = a != null ? ol.I0(a, false).c : 0;
        int i5 = this.I;
        rw8 rw8Var = this.h;
        if (i4 != i5) {
            this.I = i4;
            rw8Var.getLayoutParams().width = getPanelWidth();
            rw8Var.setPadding(0, 0, i4, 0);
            rw8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        ct1 ct1Var = this.f;
        if (ct1Var != null && (o7 = (bw1Var = ct1Var.a).o7()) != null) {
            View view = (View) o7.getParent();
            aVar = ((e) bw1Var).actionBar;
            i3 = (int) ((aVar.getWidth() - ((o7.getWidth() / 2.0f) + (o7.getX() + view.getX()))) + ol.M(31.0f));
        }
        int max = Math.max(ol.M(200.0f), Math.min(ol.M(288.0f), (size - this.I) - i3));
        if (max != this.J) {
            this.J = max;
            rw8Var.getLayoutParams().width = getPanelWidth();
            rw8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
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
                ofFloat.addUpdateListener(new x5c(this, b));
                this.k0.addListener(new c6c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(j63.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            b = 8;
        }
        setVisibility(b);
        invalidate();
        ct1 ct1Var = this.f;
        if (ct1Var != null) {
            ct1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= ol.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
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
        ol.u1(this.w);
    }
}
