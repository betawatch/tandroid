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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jlc extends FrameLayout implements f38 {
    public static final /* synthetic */ int u0 = 0;
    public final FrameLayout H;
    public final View I;
    public final View J;
    public int K;
    public int L;
    public int M;
    public ValueAnimator N;
    public long O;
    public String P;
    public final ArrayList Q;
    public int R;
    public zkc S;
    public pjc T;
    public boolean U;
    public final b9c V;
    public final j01 W;
    public final int a;
    public final ArrayList a0;
    public final long b;
    public long b0;
    public final boolean c;
    public Boolean c0;
    public final boolean d;
    public float d0;
    public final h8c e;
    public ValueAnimator e0;
    public final av1 f;
    public boolean f0;
    public float g0;
    public final p89 h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public VelocityTracker l0;
    public boolean m0;
    public final ImageView n;
    public ValueAnimator n0;
    public final TextPaint o0;
    public final HashMap p0;
    public final TextPaint q0;
    public final uo9 r;
    public final TextPaint r0;
    public final elc s;
    public final TextPaint s0;
    public final TextPaint t0;
    public final EditText w;
    public final Paint x;
    public float y;

    public jlc(Activity activity, int i, long j, h8c h8cVar, final av1 av1Var) {
        super(activity);
        int i2;
        boolean z;
        boolean z2;
        String str;
        String M0;
        this.x = new Paint();
        this.K = -1;
        this.M = cn.M(288.0f);
        this.P = "";
        this.Q = new ArrayList();
        this.a0 = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.o0 = textPaint;
        textPaint.setTextSize(cn.M(13.0f));
        textPaint.setTypeface(cn.o());
        this.p0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.q0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.r0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.s0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.t0 = textPaint5;
        textPaint2.setTextSize(cn.M(16.0f));
        textPaint2.setTypeface(cn.o());
        textPaint3.setTextSize(cn.M(13.0f));
        textPaint4.setTextSize(cn.M(15.0f));
        dg9.p(textPaint5, cn.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = h8cVar;
        this.f = av1Var;
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
        boolean p0 = hh2.p0(N0);
        this.c = p0;
        boolean z3 = j == hwc.h(i).e();
        this.d = z3;
        setWillNotDraw(false);
        p89 p89Var = new p89(activity, (byte) 18);
        this.h = p89Var;
        p89Var.setElevation(cn.M(9.0f));
        p89Var.setOutlineProvider(new tk((byte) 17));
        p89Var.setClipToOutline(true);
        p89Var.setOnTouchListener(new x72((byte) 28));
        addView(p89Var, mgf.e(j38.K4, -1, 53));
        int i3 = cn.m;
        pq7 v1 = pq7.v1(i);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(20.0f));
        le0 le0Var = new le0((h8c) null);
        if (z3) {
            le0Var.f(1);
            le0Var.p = 0.75f;
            yg0Var.setImageDrawable(le0Var);
            String M02 = xo6.M0(2131745460, null);
            i2 = i3;
            M0 = xo6.G(v1.I1().j.size(), "Chats", new Object[0]);
            z = p0;
            z2 = z3;
            str = M02;
        } else {
            i2 = i3;
            z = p0;
            z2 = z3;
            if (p0) {
                TLRPC.Chat N02 = N0 != null ? v1.N0(Long.valueOf(N0.linked_monoforum_id)) : null;
                N02 = N02 == null ? N0 : N02;
                if (N02 != null) {
                    le0Var.p(N02);
                    yg0Var.g(N02, le0Var);
                    str = N02.title;
                } else {
                    str = "";
                }
                M0 = xo6.M0(2131743429, null);
            } else if (N0 != null) {
                le0Var.p(N0);
                yg0Var.g(N0, le0Var);
                str = N0.title;
                TLRPC.ChatFull O0 = v1.O0(N0.id);
                int i4 = (O0 == null || (i4 = O0.participants_count) <= 0) ? N0.participants_count : i4;
                M0 = i4 > 0 ? xo6.H(',', "Members", i4) : xo6.M0(2131743442, null);
            } else {
                TLRPC.User a2 = v1.a2(Long.valueOf(j));
                if (a2 != null) {
                    le0Var.q(a2);
                    yg0Var.g(a2, le0Var);
                    str = uwc.r(a2);
                } else {
                    str = "";
                }
                M0 = xo6.M0(2131743442, null);
            }
        }
        gsb gsbVar = new gsb(activity);
        int i5 = l8c.A6;
        boolean z4 = z;
        boolean z5 = z2;
        gsbVar.setBackground(l8c.W(l8c.q1(0.06f, l8c.u0(i5, h8cVar)), 24, 24));
        final byte b = 0;
        gsbVar.setOnClickListener(new View.OnClickListener() { // from class: alc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                av1 av1Var2 = av1Var;
                switch (b2) {
                    case 0:
                        yx1 yx1Var = av1Var2.a;
                        yx1Var.r0.d();
                        if (yx1Var.j8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", yx1Var.getUserConfig().e());
                            yx1Var.presentFragment(new f07(bundle, null));
                            break;
                        } else {
                            boolean p02 = hh2.p0(yx1Var.e);
                            TLRPC.Chat chat = yx1Var.e;
                            if (p02) {
                                yx1Var.presentFragment(ProfileActivity.m3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                yx1Var.presentFragment(ProfileActivity.m3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = yx1Var.f;
                                if (user != null) {
                                    yx1Var.presentFragment(ProfileActivity.m3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        yx1 yx1Var2 = av1Var2.a;
                        t7 t7Var = yx1Var2.n0;
                        if (t7Var != null && yx1Var2.r0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.t();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = yx1Var2.n0.getPopupLayout();
                            g76 L = g76.L(yx1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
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
                                        Drawable vj9Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new vj9(R.raw.boosts, cn.M(24.0f), cn.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = yx1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            byte b3 = 10;
                                            if (yx1Var2.getMessagesController().s2(yx1Var2.p6, yx1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new hq1(yx1Var2, b3), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new dl1(yx1Var2, L, b3), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable2 = vj9Var;
                                            L.a(c8Var.getIconResId(), drawable2, text, null, l8c.z8, l8c.y8, new wo1(yx1Var2, intValue, (byte) 8));
                                            if (drawable2 instanceof vj9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof yj9) {
                                                        yj9 yj9Var = (yj9) c8Var2.getImageView();
                                                        yj9Var.setAnimation((vj9) drawable2);
                                                        yj9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), vj9Var, text, null, l8c.z8, l8c.y8, new zq1(c8Var, (byte) 2));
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
        p89Var.addView(gsbVar, mgf.f(48.0f, -1, 51, cn.M(6.0f), i2 - cn.M(1.0f), cn.M(52.0f), 0));
        gsbVar.addView(yg0Var, mgf.f(40.0f, 40, 51, cn.M(6.0f), cn.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int u02 = l8c.u0(i5, h8cVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u02, mode));
        final byte b2 = 1;
        imageView.setBackground(l8c.d0(l8c.q1(0.06f, l8c.u0(i5, h8cVar)), 1, -1));
        imageView.setContentDescription(xo6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: alc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                av1 av1Var2 = av1Var;
                switch (b22) {
                    case 0:
                        yx1 yx1Var = av1Var2.a;
                        yx1Var.r0.d();
                        if (yx1Var.j8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", yx1Var.getUserConfig().e());
                            yx1Var.presentFragment(new f07(bundle, null));
                            break;
                        } else {
                            boolean p02 = hh2.p0(yx1Var.e);
                            TLRPC.Chat chat = yx1Var.e;
                            if (p02) {
                                yx1Var.presentFragment(ProfileActivity.m3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                yx1Var.presentFragment(ProfileActivity.m3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = yx1Var.f;
                                if (user != null) {
                                    yx1Var.presentFragment(ProfileActivity.m3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        yx1 yx1Var2 = av1Var2.a;
                        t7 t7Var = yx1Var2.n0;
                        if (t7Var != null && yx1Var2.r0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.t();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = yx1Var2.n0.getPopupLayout();
                            g76 L = g76.L(yx1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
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
                                        Drawable vj9Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new vj9(R.raw.boosts, cn.M(24.0f), cn.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = yx1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            byte b3 = 10;
                                            if (yx1Var2.getMessagesController().s2(yx1Var2.p6, yx1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new hq1(yx1Var2, b3), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new dl1(yx1Var2, L, b3), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable2 = vj9Var;
                                            L.a(c8Var.getIconResId(), drawable2, text, null, l8c.z8, l8c.y8, new wo1(yx1Var2, intValue, (byte) 8));
                                            if (drawable2 instanceof vj9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof yj9) {
                                                        yj9 yj9Var = (yj9) c8Var2.getImageView();
                                                        yj9Var.setAnimation((vj9) drawable2);
                                                        yj9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), vj9Var, text, null, l8c.z8, l8c.y8, new zq1(c8Var, (byte) 2));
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
        p89Var.addView(imageView, mgf.f(40.0f, 40, 53, 0, cn.M(3.0f) + i2, cn.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(cn.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(l8c.u0(i5, h8cVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        gsbVar.addView(textView, mgf.f(-2.0f, -1, 51, cn.M(58.0f), cn.M(7.0f), cn.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = l8c.s6;
        textView2.setTextColor(l8c.u0(i6, h8cVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        gsbVar.addView(textView2, mgf.f(-2.0f, -1, 51, cn.M(58.0f), cn.M(26.0f), cn.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cn.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new clc(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(R.drawable.outline_header_search);
        imageView2.setColorFilter(new PorterDuffColorFilter(l8c.u0(i6, h8cVar), mode));
        frameLayout.addView(imageView2, mgf.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(xo6.M0(2131745395, null));
        editText.setHintTextColor(l8c.u0(i6, h8cVar));
        editText.setTextColor(l8c.u0(i5, h8cVar));
        editText.addTextChangedListener(new os6(this, (byte) 23));
        frameLayout.addView(editText, mgf.d(-1, -1.0f, j38.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        p89Var.addView(frameLayout, mgf.f(48.0f, -1, 51, cn.M(12.0f) - M, (cn.M(56.0f) + i2) - M, cn.M(8.0f) - M, 0));
        uo9 uo9Var = new uo9(activity, h8cVar);
        this.r = uo9Var;
        uo9Var.setLayoutManager(new di6());
        uo9Var.setPadding(0, cn.M(4.0f), 0, cn.M(8.0f));
        uo9Var.setClipToPadding(false);
        uo9Var.setVerticalScrollBarEnabled(false);
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        m93 m93Var = m93.h;
        th3Var.i = m93Var;
        th3Var.n(350L);
        th3Var.d = (short) 160;
        uo9Var.setItemAnimator(th3Var);
        uo9Var.setSelectorRadius(cn.M(16.0f));
        uo9Var.setSelectorDrawableColor(l8c.q1(0.06f, l8c.u0(i5, h8cVar)));
        elc elcVar = new elc(this);
        this.s = elcVar;
        uo9Var.setAdapter(elcVar);
        uo9Var.setOnItemClickListener(new k0(this, av1Var, (byte) 22));
        uo9Var.setOnItemLongClickListener((ko9) new l9a((Object) this, (Object) av1Var, (byte) 20));
        uo9Var.l(new dlc(this, i, j));
        p89Var.addView(uo9Var, mgf.f(-1.0f, -1, j38.D1, cn.M(8.0f), cn.M(100.0f) + i2, cn.M(8.0f), 0));
        b9c b9cVar = new b9c(activity, h8cVar, (byte) 13);
        this.V = b9cVar;
        b9cVar.setLayoutManager(new di6(0, false));
        b9cVar.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
        b9cVar.setClipToPadding(false);
        b9cVar.setHorizontalScrollBarEnabled(false);
        b9cVar.setOverScrollMode(2);
        th3 th3Var2 = new th3();
        th3Var2.m = false;
        th3Var2.C = false;
        th3Var2.o(m93Var);
        th3Var2.n(320L);
        b9cVar.setItemAnimator(th3Var2);
        j01 j01Var = new j01(this, (byte) 11);
        this.W = j01Var;
        b9cVar.setAdapter(j01Var);
        b9cVar.setOnItemClickListener(new ng9(this, (byte) 28));
        b9cVar.setVisibility(8);
        p89Var.addView(b9cVar, mgf.f(36.0f, -1, 51, 0, cn.M(100.0f) + i2, 0, 0));
        int i7 = l8c.X5;
        int u03 = l8c.u0(i7, h8cVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u03, or2.p(u03, 0)}));
        p89Var.addView(view, mgf.f(cn.M(16.0f), -1, 51, 0, cn.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.J = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u03, or2.p(u03, 0)}));
        p89Var.addView(view2, mgf.e(-1, 24, 87));
        this.I = view;
        o();
        TLRPC.User a22 = j > 0 ? pq7.v1(i).a2(Long.valueOf(j)) : null;
        if (!z4 && !z5 && ((N0 != null && hh2.w(15, N0)) || uwc.x(a22))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(cn.M(25.0f));
            gradientDrawable.setColor(or2.p(u03, j38.A3));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(cn.M(2.0f));
            frameLayout2.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(cn.o());
            int i8 = l8c.Bi;
            textView3.setTextColor(l8c.u0(i8, h8cVar));
            textView3.setText(xo6.M0(2131747882, null));
            textView3.setGravity(17);
            textView3.setPadding(cn.M(20.0f), 0, cn.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(cn.M(8.0f));
            Drawable mutate = activity.getDrawable(R.drawable.filled_topic_new_24).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(l8c.u0(i8, h8cVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(l8c.Z(cn.M(22.0f), l8c.u0(l8c.xi, h8cVar)));
            anf.a(textView3);
            textView3.setOnClickListener(new o2c(this, av1Var, (byte) 5));
            frameLayout2.addView(textView3, mgf.c(44.0f, -2));
            p89Var.addView(frameLayout2, mgf.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.H = frameLayout2;
        }
        p89Var.setBackgroundColor(l8c.u0(i7, h8cVar));
        setProgress(0.0f);
    }

    private int getPanelWidth() {
        return this.M + this.L;
    }

    private void setTagsShown(boolean z) {
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, z ? 1.0f : 0.0f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new xkc(this, (byte) 1));
        this.e0.addListener(new blc(this, (byte) 0));
        this.e0.setDuration(320L);
        this.e0.setInterpolator(m93.h);
        this.e0.start();
    }

    public final void a(float f, float f2) {
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.N = null;
        }
        float f3 = this.y;
        if (f3 == f) {
            setProgress(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new xkc(this, (byte) 2));
        this.N.addListener(new blc(this, (byte) 2));
        this.N.setDuration(Math.abs(f2) > ((float) cn.M(300.0f)) ? (long) Math.max(150.0f, Math.min(320.0f, ((Math.abs(f - this.y) * getPanelWidth()) / Math.abs(f2)) * 1000.0f * 2.0f)) : 320L);
        this.N.setInterpolator(m93.h);
        this.N.start();
    }

    public final void b(float f) {
        b9c b9cVar = this.V;
        int childCount = b9cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = b9cVar.getChildAt(i);
            float V1 = cn.V1(0.6f, 1.0f, f);
            childAt.setScaleX(V1);
            childAt.setScaleY(V1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        zkc zkcVar = this.S;
        if (zkcVar != null) {
            cn.r(zkcVar);
            this.S = null;
        }
        if (this.R != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R, true);
            this.R = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        cn.x1(this.w);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.z5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else {
            if (i == 2) {
                n();
                return;
            }
            if (i == j38.m3) {
                if (this.d) {
                    n();
                }
            } else if (i == j38.r4) {
                cn.e0(this.r, new ap0((byte) 12));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = l8c.q1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(q1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        av1 av1Var = this.f;
        if (av1Var != null && this.y > 0.0f) {
            av1Var.a.H6(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f0 = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked != 1 && actionMasked != 3) {
            return dispatchTouchEvent;
        }
        this.f0 = false;
        setVisibility(this.y <= 0.0f ? 8 : 0);
        return dispatchTouchEvent;
    }

    public final TLObject e(flc flcVar) {
        long n;
        pq7 v1 = pq7.v1(this.a);
        pba pbaVar = flcVar.b;
        if (pbaVar != null) {
            n = pbaVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = flcVar.a;
            if (tL_forumTopic == null || !this.c) {
                return null;
            }
            n = km3.n(tL_forumTopic.from_id);
        }
        return n >= 0 ? v1.a2(Long.valueOf(n)) : v1.N0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        pq7 v1 = pq7.v1(i);
        if (j == hwc.h(i).e()) {
            return xo6.M0(2131747934, null);
        }
        if (j == 2666000) {
            return xo6.M0(2131754205, null);
        }
        if (j >= 0) {
            return uwc.r(v1.a2(Long.valueOf(j)));
        }
        TLRPC.Chat N0 = v1.N0(Long.valueOf(-j));
        return N0 != null ? N0.title : "";
    }

    public final boolean g() {
        return (this.d || this.c || this.b >= 0) ? false : true;
    }

    public int getContentWidth() {
        return this.M;
    }

    public float getProgress() {
        return this.y;
    }

    public final boolean h() {
        return (this.b0 == 0 && this.c0 == null) ? false : true;
    }

    public final boolean i() {
        if (this.d || this.c) {
            return false;
        }
        return !TextUtils.isEmpty(this.P) || h();
    }

    public final void j() {
        if (this.S == null && this.R == 0 && !this.U && i()) {
            String str = this.P;
            long j = this.b0;
            Boolean bool = this.c0;
            qjc qjcVar = pq7.v1(this.a).m4;
            long j2 = -this.b;
            pjc pjcVar = this.T;
            ykc ykcVar = new ykc(this, str, j, bool);
            qjcVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = qjcVar.getMessagesController().m1(-j2);
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tL_messages_getForumTopics.q = str;
            tL_messages_getForumTopics.icon_emoji_id = j != 0 ? Long.valueOf(j) : null;
            tL_messages_getForumTopics.closed = bool;
            if (pjcVar != null) {
                tL_messages_getForumTopics.offset_date = pjcVar.a;
                tL_messages_getForumTopics.offset_id = pjcVar.b;
                tL_messages_getForumTopics.offset_topic = pjcVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.R = qjcVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new im7((Object) qjcVar, j2, (Object) ykcVar, (byte) 19));
        }
    }

    public final boolean k(flc flcVar) {
        if (!h()) {
            return true;
        }
        TLRPC.TL_forumTopic tL_forumTopic = flcVar.a;
        if (tL_forumTopic == null) {
            return false;
        }
        long j = this.b0;
        if (j != 0 && tL_forumTopic.icon_emoji_id != j) {
            return false;
        }
        Boolean bool = this.c0;
        return bool == null || tL_forumTopic.closed == bool.booleanValue();
    }

    public final void l(boolean z) {
        c();
        this.Q.clear();
        this.T = null;
        this.U = false;
        if (i()) {
            zkc zkcVar = new zkc(this, (byte) 0);
            this.S = zkcVar;
            cn.h3(zkcVar, z ? 350L : 0L);
        }
    }

    public final boolean m(flc flcVar) {
        String str;
        pba pbaVar = flcVar.b;
        String str2 = "";
        if (pbaVar != null) {
            String f = f(pbaVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(flcVar);
            if (e instanceof TLRPC.User) {
                str2 = uwc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = flcVar.a;
                if (tL_forumTopic != null && (str = tL_forumTopic.title) != null) {
                    str2 = str;
                }
            }
        }
        return str2.toLowerCase().contains(this.P);
    }

    public final void n() {
        float f;
        boolean z;
        ArrayList m;
        boolean z2;
        String str;
        float f2;
        ArrayList arrayList;
        boolean z3;
        int visibility = getVisibility();
        elc elcVar = this.s;
        if (visibility == 0 || this.y > 0.0f || elcVar.c.size() <= 0) {
            ArrayList arrayList2 = elcVar.c;
            String str2 = elcVar.d;
            jlc jlcVar = elcVar.e;
            long j = jlcVar.b;
            int i = jlcVar.a;
            String str3 = jlcVar.P;
            boolean z4 = jlcVar.d;
            boolean z5 = TextUtils.equals(str2, str3) && jlcVar.y > 0.0f && !arrayList2.isEmpty();
            elcVar.d = jlcVar.P;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            if (z4) {
                f = 0.0f;
                z = z5;
                m = null;
            } else {
                f = 0.0f;
                z = z5;
                m = pq7.v1(i).m4.m(-j);
            }
            if (z4) {
                z2 = z4;
                str = null;
            } else {
                j01 j01Var = jlcVar.W;
                ArrayList arrayList4 = jlcVar.a0;
                if (jlcVar.g()) {
                    f2 = f;
                    arrayList = (ArrayList) pq7.v1(i).m4.f.f(-j);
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
                            glc glcVar = new glc();
                            glcVar.a = longValue;
                            arrayList5.add(glcVar);
                            arrayList = arrayList6;
                        }
                    }
                }
                if (jlcVar.g()) {
                    boolean[] zArr = {false, true};
                    for (int i3 = 0; i3 < 2; i3++) {
                        boolean z6 = zArr[i3];
                        glc glcVar2 = new glc();
                        glcVar2.b = Boolean.valueOf(z6);
                        arrayList5.add(glcVar2);
                    }
                }
                if (arrayList5.isEmpty() && jlcVar.h()) {
                    jlcVar.b0 = 0L;
                    str = null;
                    jlcVar.c0 = null;
                    jlcVar.l(false);
                } else {
                    str = null;
                }
                ArrayList arrayList7 = new ArrayList(arrayList4);
                arrayList4.clear();
                arrayList4.addAll(arrayList5);
                if (arrayList7.isEmpty() || arrayList5.isEmpty() || jlcVar.d0 <= f2) {
                    z3 = true;
                    j01Var.f();
                } else {
                    ma maVar = new ma(arrayList7, arrayList5);
                    z3 = true;
                    v28.a(maVar, true).c(j01Var);
                }
                jlcVar.setTagsShown(arrayList4.isEmpty() ^ z3);
            }
            if (TextUtils.isEmpty(jlcVar.P) && !jlcVar.h()) {
                arrayList2.add(new flc(jlcVar));
            }
            if (z2) {
                ArrayList arrayList8 = pq7.v1(i).I1().j;
                int size2 = arrayList8.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    flc flcVar = new flc(jlcVar);
                    flcVar.b = (pba) obj2;
                    if (!TextUtils.isEmpty(jlcVar.P) && !jlcVar.m(flcVar)) {
                        TLObject e = jlcVar.e(flcVar);
                        String p = e instanceof TLRPC.User ? uwc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? hh2.K((TLRPC.Chat) e, false) : str;
                        if (p != null && p.toLowerCase().contains(jlcVar.P)) {
                        }
                    }
                    arrayList2.add(flcVar);
                }
                elcVar.E(arrayList3, z);
            } else {
                boolean z7 = z;
                HashSet hashSet = new HashSet();
                if (m != null) {
                    int size3 = m.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = m.get(i5);
                        i5++;
                        flc flcVar2 = new flc(jlcVar);
                        flcVar2.a = (TLRPC.TL_forumTopic) obj3;
                        if (!TextUtils.isEmpty(jlcVar.P) && !jlcVar.m(flcVar2)) {
                            TLObject e2 = jlcVar.e(flcVar2);
                            String p2 = e2 instanceof TLRPC.User ? uwc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? hh2.K((TLRPC.Chat) e2, false) : str;
                            if (p2 != null && p2.toLowerCase().contains(jlcVar.P)) {
                            }
                        }
                        if (jlcVar.k(flcVar2)) {
                            arrayList2.add(flcVar2);
                            hashSet.add(Long.valueOf(flcVar2.a()));
                        }
                    }
                }
                if (jlcVar.i()) {
                    ArrayList arrayList9 = jlcVar.Q;
                    int size4 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList9.get(i6);
                        i6++;
                        flc flcVar3 = new flc(jlcVar);
                        flcVar3.a = (TLRPC.TL_forumTopic) obj4;
                        if (jlcVar.k(flcVar3) && hashSet.add(Long.valueOf(flcVar3.a()))) {
                            arrayList2.add(flcVar3);
                        }
                    }
                }
                elcVar.E(arrayList3, z7);
            }
            this.r.post(new zkc(this, (byte) 1));
        }
    }

    public final void o() {
        View view;
        View view2 = this.I;
        if (view2 == null || (view = this.J) == null) {
            return;
        }
        uo9 uo9Var = this.r;
        view2.setAlpha(Utilities.i(uo9Var.computeVerticalScrollOffset() / cn.M(16.0f), 1.0f, 0.0f));
        if (this.H != null) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(Utilities.i(((uo9Var.computeVerticalScrollRange() - uo9Var.computeVerticalScrollOffset()) - uo9Var.computeVerticalScrollExtent()) / cn.M(16.0f), 1.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        j38.f(i).a(this, j38.z5);
        j38.f(i).a(this, 2);
        j38.f(i).a(this, j38.m3);
        j38.e().a(this, j38.r4);
        if (g()) {
            qjc qjcVar = pq7.v1(i).m4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = qjcVar.n;
            long j2 = -j;
            if (!qjcVar.getMessagesController().E2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - qjcVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = qjcVar.getMessagesController().m1(j2);
                tL_messages_getForumTopics.limit = 1;
                qjcVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new xz2(qjcVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        j38.f(i).n(this, j38.z5);
        j38.f(i).n(this, 2);
        j38.f(i).n(this, j38.m3);
        j38.e().n(this, j38.r4);
        c();
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.g0 = motionEvent.getX();
            this.h0 = motionEvent.getY();
            this.i0 = false;
            this.j0 = true;
            this.k0 = this.y;
            VelocityTracker velocityTracker = this.l0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            this.l0 = obtain;
            obtain.addMovement(motionEvent);
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && this.j0) {
            VelocityTracker velocityTracker2 = this.l0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.g0;
            float y = motionEvent.getY() - this.h0;
            if (x > ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(x) > Math.abs(y) * 1.5f) {
                this.i0 = true;
                this.g0 = motionEvent.getX();
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WeakHashMap weakHashMap = m4d.a;
        rqd a = f4d.a(this);
        int i5 = a != null ? a.a.f(2).d : 0;
        if (i5 != this.K) {
            this.K = i5;
            uo9 uo9Var = this.r;
            View view = this.J;
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = cn.M(8.0f) + i5;
                view.getLayoutParams().height = cn.M(64.0f) + i5;
                uo9Var.setPadding(0, cn.M(4.0f), 0, cn.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = cn.M(24.0f) + i5;
                uo9Var.setPadding(0, cn.M(4.0f), 0, cn.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        yx1 yx1Var;
        t7 v7;
        a aVar;
        WeakHashMap weakHashMap = m4d.a;
        rqd a = f4d.a(this);
        int i3 = 0;
        int i4 = a != null ? cn.J0(a, false).c : 0;
        int i5 = this.L;
        p89 p89Var = this.h;
        if (i4 != i5) {
            this.L = i4;
            p89Var.getLayoutParams().width = getPanelWidth();
            p89Var.setPadding(0, 0, i4, 0);
            p89Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        av1 av1Var = this.f;
        if (av1Var != null && (v7 = (yx1Var = av1Var.a).v7()) != null) {
            View view = (View) v7.getParent();
            aVar = ((e) yx1Var).actionBar;
            i3 = (int) ((aVar.getWidth() - ((v7.getWidth() / 2.0f) + (v7.getX() + view.getX()))) + cn.M(31.0f));
        }
        int max = Math.max(cn.M(200.0f), Math.min(cn.M(288.0f), (size - this.L) - i3));
        if (max != this.M) {
            this.M = max;
            p89Var.getLayoutParams().width = getPanelWidth();
            p89Var.setTranslationX((1.0f - this.y) * getPanelWidth());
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
        VelocityTracker velocityTracker = this.l0;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            this.l0 = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.g0 = motionEvent.getX();
            this.h0 = motionEvent.getY();
            this.i0 = false;
            this.k0 = this.y;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float x = motionEvent.getX() - this.g0;
                if (!this.i0 && Math.abs(x) > ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    this.i0 = true;
                    this.g0 = motionEvent.getX();
                    this.k0 = this.y;
                }
                if (this.i0) {
                    ValueAnimator valueAnimator = this.N;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.N = null;
                    }
                    setProgress(this.k0 - ((motionEvent.getX() - this.g0) / this.M));
                }
            }
            return true;
        }
        if (this.i0) {
            this.l0.computeCurrentVelocity(1000);
            settle(this.l0.getXVelocity());
        } else if (motionEvent.getActionMasked() == 1 && motionEvent.getX() < getWidth() - (getPanelWidth() * this.y)) {
            d();
        }
        this.i0 = false;
        this.j0 = false;
        this.l0.recycle();
        this.l0 = null;
        return true;
    }

    public void setCurrentTopic(long j) {
        this.O = j;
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
        if (z && this.V != null) {
            ValueAnimator valueAnimator = this.n0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.m0 && this.e0 == null) {
                b(0.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.n0 = ofFloat;
                ofFloat.addUpdateListener(new xkc(this, b));
                this.n0.addListener(new blc(this, (byte) 1));
                this.n0.setDuration(320L);
                this.n0.setInterpolator(m93.h);
                this.n0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.f0) {
            b = 8;
        }
        setVisibility(b);
        invalidate();
        av1 av1Var = this.f;
        if (av1Var != null) {
            av1Var.a.q1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= cn.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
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
        cn.x1(this.w);
    }
}
