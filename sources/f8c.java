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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f8c extends FrameLayout implements ut7 {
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
    public u7c P;
    public k6c Q;
    public boolean R;
    public final iwb S;
    public final ry0 T;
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
    public final nvb e;
    public float e0;
    public final it1 f;
    public boolean f0;
    public boolean g0;
    public final gy8 h;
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
    public final ce9 r;
    public final a8c s;
    public final EditText w;
    public final Paint x;
    public float y;

    public f8c(Activity activity, int i, long j, nvb nvbVar, final it1 it1Var) {
        super(activity);
        int i2;
        boolean z;
        boolean z2;
        String str;
        String M0;
        this.x = new Paint();
        this.H = -1;
        this.J = ul.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(ul.M(13.0f));
        textPaint.setTypeface(ul.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(ul.M(16.0f));
        textPaint2.setTypeface(ul.o());
        textPaint3.setTextSize(ul.M(13.0f));
        textPaint4.setTextSize(ul.M(15.0f));
        to9.p(textPaint5, ul.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = nvbVar;
        this.f = it1Var;
        TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = se2.p0(M02);
        this.c = p0;
        boolean z3 = j == uic.h(i).e();
        this.d = z3;
        setWillNotDraw(false);
        byte b = 19;
        gy8 gy8Var = new gy8(activity, b);
        this.h = gy8Var;
        gy8Var.setElevation(ul.M(9.0f));
        gy8Var.setOutlineProvider(new mj(b));
        gy8Var.setClipToOutline(true);
        gy8Var.setOnTouchListener(new qyb((byte) 2));
        addView(gy8Var, n0f.e(yt7.K4, -1, 53));
        int i3 = ul.m;
        qh7 s1 = qh7.s1(i);
        gf0 gf0Var = new gf0(activity);
        gf0Var.setRoundRadius(ul.M(20.0f));
        uc0 uc0Var = new uc0((nvb) null);
        if (z3) {
            uc0Var.f(1);
            uc0Var.p = 0.75f;
            gf0Var.setImageDrawable(uc0Var);
            String M03 = fg6.M0(2131745574, null);
            i2 = i3;
            M0 = fg6.G(s1.F1().j.size(), "Chats", new Object[0]);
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
                    uc0Var.p(M04);
                    gf0Var.g(M04, uc0Var);
                    str = M04.title;
                } else {
                    str = "";
                }
                M0 = fg6.M0(2131743580, null);
            } else if (M02 != null) {
                uc0Var.p(M02);
                gf0Var.g(M02, uc0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                M0 = i4 > 0 ? fg6.H(',', "Members", i4) : fg6.M0(2131743593, null);
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 != null) {
                    uc0Var.q(X1);
                    gf0Var.g(X1, uc0Var);
                    str = ijc.r(X1);
                } else {
                    str = "";
                }
                M0 = fg6.M0(2131743593, null);
            }
        }
        zfb zfbVar = new zfb(activity);
        int i5 = svb.G6;
        boolean z4 = z;
        boolean z5 = z2;
        zfbVar.setBackground(svb.Y(svb.r1(0.06f, svb.w0(i5, nvbVar)), 24, 24));
        final byte b2 = 0;
        zfbVar.setOnClickListener(new View.OnClickListener() { // from class: w7c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                it1 it1Var2 = it1Var;
                switch (b3) {
                    case 0:
                        gw1 gw1Var = it1Var2.a;
                        gw1Var.n0.d();
                        if (gw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", gw1Var.getUserConfig().e());
                            gw1Var.presentFragment(new vq6(bundle, null));
                            break;
                        } else {
                            boolean p02 = se2.p0(gw1Var.e);
                            TLRPC.Chat chat = gw1Var.e;
                            if (p02) {
                                gw1Var.presentFragment(ProfileActivity.a3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                gw1Var.presentFragment(ProfileActivity.a3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = gw1Var.f;
                                if (user != null) {
                                    gw1Var.presentFragment(ProfileActivity.a3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        gw1 gw1Var2 = it1Var2.a;
                        t7 t7Var = gw1Var2.j0;
                        if (t7Var != null && gw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.Q();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = gw1Var2.j0.getPopupLayout();
                            sy5 L = sy5.L(gw1Var2, view);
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
                                        Drawable d99Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new d99(R.raw.boosts, ul.M(24.0f), ul.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = gw1Var2.t1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            byte b5 = 9;
                                            if (gw1Var2.getMessagesController().p2(gw1Var2.l6, gw1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new no1(gw1Var2, b5), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new qk1(gw1Var2, L, b5), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable2 = d99Var;
                                            L.a(c8Var.getIconResId(), drawable2, text, null, svb.F8, svb.E8, new cn1(gw1Var2, intValue, (byte) 8));
                                            if (drawable2 instanceof d99) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof g99) {
                                                        g99 g99Var = (g99) c8Var2.getImageView();
                                                        g99Var.setAnimation((d99) drawable2);
                                                        g99Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), d99Var, text, null, svb.F8, svb.E8, new hp1(c8Var, b4));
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
        gy8Var.addView(zfbVar, n0f.f(48.0f, -1, 51, ul.M(6.0f), i2 - ul.M(1.0f), ul.M(52.0f), 0));
        zfbVar.addView(gf0Var, n0f.f(40.0f, 40, 51, ul.M(6.0f), ul.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int w0 = svb.w0(i5, nvbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(w0, mode));
        final byte b3 = 1;
        imageView.setBackground(svb.f0(svb.r1(0.06f, svb.w0(i5, nvbVar)), 1, -1));
        imageView.setContentDescription(fg6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: w7c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                it1 it1Var2 = it1Var;
                switch (b32) {
                    case 0:
                        gw1 gw1Var = it1Var2.a;
                        gw1Var.n0.d();
                        if (gw1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", gw1Var.getUserConfig().e());
                            gw1Var.presentFragment(new vq6(bundle, null));
                            break;
                        } else {
                            boolean p02 = se2.p0(gw1Var.e);
                            TLRPC.Chat chat = gw1Var.e;
                            if (p02) {
                                gw1Var.presentFragment(ProfileActivity.a3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                gw1Var.presentFragment(ProfileActivity.a3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = gw1Var.f;
                                if (user != null) {
                                    gw1Var.presentFragment(ProfileActivity.a3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        gw1 gw1Var2 = it1Var2.a;
                        t7 t7Var = gw1Var2.j0;
                        if (t7Var != null && gw1Var2.n0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.R;
                            if (q7Var != null) {
                                q7Var.Q();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = gw1Var2.j0.getPopupLayout();
                            sy5 L = sy5.L(gw1Var2, view);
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
                                        Drawable d99Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new d99(R.raw.boosts, ul.M(24.0f), ul.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = gw1Var2.t1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            byte b5 = 9;
                                            if (gw1Var2.getMessagesController().p2(gw1Var2.l6, gw1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new no1(gw1Var2, b5), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new qk1(gw1Var2, L, b5), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable2 = d99Var;
                                            L.a(c8Var.getIconResId(), drawable2, text, null, svb.F8, svb.E8, new cn1(gw1Var2, intValue, (byte) 8));
                                            if (drawable2 instanceof d99) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof g99) {
                                                        g99 g99Var = (g99) c8Var2.getImageView();
                                                        g99Var.setAnimation((d99) drawable2);
                                                        g99Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), d99Var, text, null, svb.F8, svb.E8, new hp1(c8Var, b4));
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
        gy8Var.addView(imageView, n0f.f(40.0f, 40, 53, 0, ul.M(3.0f) + i2, ul.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(ul.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(svb.w0(i5, nvbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        zfbVar.addView(textView, n0f.f(-2.0f, -1, 51, ul.M(58.0f), ul.M(7.0f), ul.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = svb.y6;
        textView2.setTextColor(svb.w0(i6, nvbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        zfbVar.addView(textView2, n0f.f(-2.0f, -1, 51, ul.M(58.0f), ul.M(26.0f), ul.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = ul.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new y7c(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(R.drawable.outline_header_search);
        imageView2.setColorFilter(new PorterDuffColorFilter(svb.w0(i6, nvbVar), mode));
        frameLayout.addView(imageView2, n0f.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(fg6.M0(2131745509, null));
        editText.setHintTextColor(svb.w0(i6, nvbVar));
        editText.setTextColor(svb.w0(i5, nvbVar));
        editText.addTextChangedListener(new fm6(this, (byte) 20));
        frameLayout.addView(editText, n0f.d(-1, -1.0f, yt7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        gy8Var.addView(frameLayout, n0f.f(48.0f, -1, 51, ul.M(12.0f) - M, (ul.M(56.0f) + i2) - M, ul.M(8.0f) - M, 0));
        ce9 ce9Var = new ce9(activity, nvbVar);
        this.r = ce9Var;
        ce9Var.setLayoutManager(new l96());
        ce9Var.setPadding(0, ul.M(4.0f), 0, ul.M(8.0f));
        ce9Var.setClipToPadding(false);
        ce9Var.setVerticalScrollBarEnabled(false);
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        n63 n63Var = n63.h;
        ee3Var.i = n63Var;
        ee3Var.n(350L);
        ee3Var.d = (short) 160;
        ce9Var.setItemAnimator(ee3Var);
        ce9Var.setSelectorRadius(ul.M(16.0f));
        ce9Var.setSelectorDrawableColor(svb.r1(0.06f, svb.w0(i5, nvbVar)));
        a8c a8cVar = new a8c(this);
        this.s = a8cVar;
        ce9Var.setAdapter(a8cVar);
        ce9Var.setOnItemClickListener(new l0(this, it1Var, (byte) 22));
        ce9Var.setOnItemLongClickListener((sd9) new b7a(this, it1Var, (byte) 16));
        ce9Var.j(new z7c(this, i, j));
        gy8Var.addView(ce9Var, n0f.f(-1.0f, -1, yt7.D1, ul.M(8.0f), ul.M(100.0f) + i2, ul.M(8.0f), 0));
        iwb iwbVar = new iwb(activity, nvbVar, (byte) 13);
        this.S = iwbVar;
        iwbVar.setLayoutManager(new l96(0, false));
        iwbVar.setPadding(ul.M(9.0f), 0, ul.M(9.0f), 0);
        iwbVar.setClipToPadding(false);
        iwbVar.setHorizontalScrollBarEnabled(false);
        iwbVar.setOverScrollMode(2);
        ee3 ee3Var2 = new ee3();
        ee3Var2.m = false;
        ee3Var2.C = false;
        ee3Var2.o(n63Var);
        ee3Var2.n(320L);
        iwbVar.setItemAnimator(ee3Var2);
        ry0 ry0Var = new ry0(this, (byte) 11);
        this.T = ry0Var;
        iwbVar.setAdapter(ry0Var);
        iwbVar.setOnItemClickListener(new ua9(this, (byte) 26));
        iwbVar.setVisibility(8);
        gy8Var.addView(iwbVar, n0f.f(36.0f, -1, 51, 0, ul.M(100.0f) + i2, 0, 0));
        int i7 = svb.d6;
        int w02 = svb.w0(i7, nvbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{w02, qo2.o(w02, 0)}));
        gy8Var.addView(view, n0f.f(ul.M(16.0f), -1, 51, 0, ul.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{w02, qo2.o(w02, 0)}));
        gy8Var.addView(view2, n0f.e(-1, 24, 87));
        this.F = view;
        o();
        TLRPC.User X12 = j > 0 ? qh7.s1(i).X1(Long.valueOf(j)) : null;
        if (!z4 && !z5 && ((M02 != null && se2.w(15, M02)) || ijc.x(X12))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(ul.M(25.0f));
            gradientDrawable.setColor(qo2.o(w02, yt7.A3));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(ul.M(2.0f));
            frameLayout2.setPadding(ul.M(3.0f), ul.M(3.0f), ul.M(3.0f), ul.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(ul.o());
            int i8 = svb.Hi;
            textView3.setTextColor(svb.w0(i8, nvbVar));
            textView3.setText(fg6.M0(2131747995, null));
            textView3.setGravity(17);
            textView3.setPadding(ul.M(20.0f), 0, ul.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(ul.M(8.0f));
            Drawable mutate = activity.getDrawable(R.drawable.filled_topic_new_24).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(svb.w0(i8, nvbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(svb.b0(ul.M(22.0f), svb.w0(svb.Di, nvbVar)));
            b7f.a(textView3);
            textView3.setOnClickListener(new vpb(this, it1Var, (byte) 5));
            frameLayout2.addView(textView3, n0f.c(44.0f, -2));
            gy8Var.addView(frameLayout2, n0f.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        gy8Var.setBackgroundColor(svb.w0(i7, nvbVar));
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
        ofFloat.addUpdateListener(new s7c(this, (byte) 1));
        this.b0.addListener(new x7c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(n63.h);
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
        ofFloat.addUpdateListener(new s7c(this, (byte) 2));
        this.K.addListener(new x7c(this, (byte) 2));
        this.K.setDuration(Math.abs(f2) > ((float) ul.M(300.0f)) ? (long) Math.max(150.0f, Math.min(320.0f, ((Math.abs(f - this.y) * getPanelWidth()) / Math.abs(f2)) * 1000.0f * 2.0f)) : 320L);
        this.K.setInterpolator(n63.h);
        this.K.start();
    }

    public final void b(float f) {
        iwb iwbVar = this.S;
        int childCount = iwbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = iwbVar.getChildAt(i);
            float T1 = ul.T1(0.6f, 1.0f, f);
            childAt.setScaleX(T1);
            childAt.setScaleY(T1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        u7c u7cVar = this.P;
        if (u7cVar != null) {
            ul.r(u7cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        ul.v1(this.w);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.v5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else {
            if (i == 2) {
                n();
                return;
            }
            if (i == yt7.j3) {
                if (this.d) {
                    n();
                }
            } else if (i == yt7.n4) {
                ul.e0(this.r, new en0((byte) 12));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int r1 = svb.r1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(r1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        it1 it1Var = this.f;
        if (it1Var != null && this.y > 0.0f) {
            it1Var.a.A6(canvas);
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

    public final TLObject e(b8c b8cVar) {
        long n;
        qh7 s1 = qh7.s1(this.a);
        o0a o0aVar = b8cVar.b;
        if (o0aVar != null) {
            n = o0aVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = b8cVar.a;
            if (tL_forumTopic == null || !this.c) {
                return null;
            }
            n = ai3.n(tL_forumTopic.from_id);
        }
        return n >= 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        qh7 s1 = qh7.s1(i);
        if (j == uic.h(i).e()) {
            return fg6.M0(2131748047, null);
        }
        if (j == 2666000) {
            return fg6.M0(2131754237, null);
        }
        if (j >= 0) {
            return ijc.r(s1.X1(Long.valueOf(j)));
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
            l6c l6cVar = qh7.s1(this.a).j4;
            long j2 = -this.b;
            k6c k6cVar = this.Q;
            v7c v7cVar = new v7c(this, str, j, bool);
            l6cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = l6cVar.getMessagesController().j1(-j2);
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tL_messages_getForumTopics.q = str;
            tL_messages_getForumTopics.icon_emoji_id = j != 0 ? Long.valueOf(j) : null;
            tL_messages_getForumTopics.closed = bool;
            if (k6cVar != null) {
                tL_messages_getForumTopics.offset_date = k6cVar.a;
                tL_messages_getForumTopics.offset_id = k6cVar.b;
                tL_messages_getForumTopics.offset_topic = k6cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = l6cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new jd7((Object) l6cVar, j2, (Object) v7cVar, (byte) 19));
        }
    }

    public final boolean k(b8c b8cVar) {
        if (!h()) {
            return true;
        }
        TLRPC.TL_forumTopic tL_forumTopic = b8cVar.a;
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
            u7c u7cVar = new u7c(this, (byte) 0);
            this.P = u7cVar;
            ul.f3(u7cVar, z ? 350L : 0L);
        }
    }

    public final boolean m(b8c b8cVar) {
        String str;
        o0a o0aVar = b8cVar.b;
        String str2 = "";
        if (o0aVar != null) {
            String f = f(o0aVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(b8cVar);
            if (e instanceof TLRPC.User) {
                str2 = ijc.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = b8cVar.a;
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
        a8c a8cVar = this.s;
        if (visibility == 0 || this.y > 0.0f || a8cVar.c.size() <= 0) {
            ArrayList arrayList2 = a8cVar.c;
            String str2 = a8cVar.d;
            f8c f8cVar = a8cVar.e;
            long j = f8cVar.b;
            int i = f8cVar.a;
            String str3 = f8cVar.M;
            boolean z4 = f8cVar.d;
            boolean z5 = TextUtils.equals(str2, str3) && f8cVar.y > 0.0f && !arrayList2.isEmpty();
            a8cVar.d = f8cVar.M;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            if (z4) {
                f = 0.0f;
                z = z5;
                l = null;
            } else {
                f = 0.0f;
                z = z5;
                l = qh7.s1(i).j4.l(-j);
            }
            if (z4) {
                z2 = z4;
                str = null;
            } else {
                ry0 ry0Var = f8cVar.T;
                ArrayList arrayList4 = f8cVar.U;
                if (f8cVar.g()) {
                    f2 = f;
                    arrayList = (ArrayList) qh7.s1(i).j4.f.f(-j);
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
                            c8c c8cVar = new c8c();
                            c8cVar.a = longValue;
                            arrayList5.add(c8cVar);
                            arrayList = arrayList6;
                        }
                    }
                }
                if (f8cVar.g()) {
                    boolean[] zArr = {false, true};
                    for (int i3 = 0; i3 < 2; i3++) {
                        boolean z6 = zArr[i3];
                        c8c c8cVar2 = new c8c();
                        c8cVar2.b = Boolean.valueOf(z6);
                        arrayList5.add(c8cVar2);
                    }
                }
                if (arrayList5.isEmpty() && f8cVar.h()) {
                    f8cVar.V = 0L;
                    str = null;
                    f8cVar.W = null;
                    f8cVar.l(false);
                } else {
                    str = null;
                }
                ArrayList arrayList7 = new ArrayList(arrayList4);
                arrayList4.clear();
                arrayList4.addAll(arrayList5);
                if (arrayList7.isEmpty() || arrayList5.isEmpty() || f8cVar.a0 <= f2) {
                    z3 = true;
                    ry0Var.f();
                } else {
                    la laVar = new la(arrayList7, arrayList5);
                    z3 = true;
                    p48.a(laVar, true).c(ry0Var);
                }
                f8cVar.setTagsShown(arrayList4.isEmpty() ^ z3);
            }
            if (TextUtils.isEmpty(f8cVar.M) && !f8cVar.h()) {
                arrayList2.add(new b8c(f8cVar));
            }
            if (z2) {
                ArrayList arrayList8 = qh7.s1(i).F1().j;
                int size2 = arrayList8.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    b8c b8cVar = new b8c(f8cVar);
                    b8cVar.b = (o0a) obj2;
                    if (!TextUtils.isEmpty(f8cVar.M) && !f8cVar.m(b8cVar)) {
                        TLObject e = f8cVar.e(b8cVar);
                        String p = e instanceof TLRPC.User ? ijc.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? se2.K((TLRPC.Chat) e, false) : str;
                        if (p != null && p.toLowerCase().contains(f8cVar.M)) {
                        }
                    }
                    arrayList2.add(b8cVar);
                }
                a8cVar.E(arrayList3, z);
            } else {
                boolean z7 = z;
                HashSet hashSet = new HashSet();
                if (l != null) {
                    int size3 = l.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = l.get(i5);
                        i5++;
                        b8c b8cVar2 = new b8c(f8cVar);
                        b8cVar2.a = (TLRPC.TL_forumTopic) obj3;
                        if (!TextUtils.isEmpty(f8cVar.M) && !f8cVar.m(b8cVar2)) {
                            TLObject e2 = f8cVar.e(b8cVar2);
                            String p2 = e2 instanceof TLRPC.User ? ijc.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? se2.K((TLRPC.Chat) e2, false) : str;
                            if (p2 != null && p2.toLowerCase().contains(f8cVar.M)) {
                            }
                        }
                        if (f8cVar.k(b8cVar2)) {
                            arrayList2.add(b8cVar2);
                            hashSet.add(Long.valueOf(b8cVar2.a()));
                        }
                    }
                }
                if (f8cVar.i()) {
                    ArrayList arrayList9 = f8cVar.N;
                    int size4 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList9.get(i6);
                        i6++;
                        b8c b8cVar3 = new b8c(f8cVar);
                        b8cVar3.a = (TLRPC.TL_forumTopic) obj4;
                        if (f8cVar.k(b8cVar3) && hashSet.add(Long.valueOf(b8cVar3.a()))) {
                            arrayList2.add(b8cVar3);
                        }
                    }
                }
                a8cVar.E(arrayList3, z7);
            }
            this.r.post(new u7c(this, (byte) 1));
        }
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 == null || (view = this.G) == null) {
            return;
        }
        ce9 ce9Var = this.r;
        view2.setAlpha(Utilities.i(ce9Var.computeVerticalScrollOffset() / ul.M(16.0f), 1.0f, 0.0f));
        if (this.E != null) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(Utilities.i(((ce9Var.computeVerticalScrollRange() - ce9Var.computeVerticalScrollOffset()) - ce9Var.computeVerticalScrollExtent()) / ul.M(16.0f), 1.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        yt7.f(i).a(this, yt7.v5);
        yt7.f(i).a(this, 2);
        yt7.f(i).a(this, yt7.j3);
        yt7.e().a(this, yt7.n4);
        if (g()) {
            l6c l6cVar = qh7.s1(i).j4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = l6cVar.n;
            long j2 = -j;
            if (!l6cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - l6cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = l6cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                l6cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new ax2(l6cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yt7.f(i).n(this, yt7.v5);
        yt7.f(i).n(this, 2);
        yt7.f(i).n(this, yt7.j3);
        yt7.e().n(this, yt7.n4);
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
        WeakHashMap weakHashMap = gpc.a;
        zad a = zoc.a(this);
        int i5 = a != null ? a.a.f(2).d : 0;
        if (i5 != this.H) {
            this.H = i5;
            ce9 ce9Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = ul.M(8.0f) + i5;
                view.getLayoutParams().height = ul.M(64.0f) + i5;
                ce9Var.setPadding(0, ul.M(4.0f), 0, ul.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = ul.M(24.0f) + i5;
                ce9Var.setPadding(0, ul.M(4.0f), 0, ul.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gw1 gw1Var;
        t7 o7;
        a aVar;
        WeakHashMap weakHashMap = gpc.a;
        zad a = zoc.a(this);
        int i3 = 0;
        int i4 = a != null ? ul.I0(a, false).c : 0;
        int i5 = this.I;
        gy8 gy8Var = this.h;
        if (i4 != i5) {
            this.I = i4;
            gy8Var.getLayoutParams().width = getPanelWidth();
            gy8Var.setPadding(0, 0, i4, 0);
            gy8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        it1 it1Var = this.f;
        if (it1Var != null && (o7 = (gw1Var = it1Var.a).o7()) != null) {
            View view = (View) o7.getParent();
            aVar = ((e) gw1Var).actionBar;
            i3 = (int) ((aVar.getWidth() - ((o7.getWidth() / 2.0f) + (o7.getX() + view.getX()))) + ul.M(31.0f));
        }
        int max = Math.max(ul.M(200.0f), Math.min(ul.M(288.0f), (size - this.I) - i3));
        if (max != this.J) {
            this.J = max;
            gy8Var.getLayoutParams().width = getPanelWidth();
            gy8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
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
                ofFloat.addUpdateListener(new s7c(this, b));
                this.k0.addListener(new x7c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(n63.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            b = 8;
        }
        setVisibility(b);
        invalidate();
        it1 it1Var = this.f;
        if (it1Var != null) {
            it1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= ul.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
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
        ul.v1(this.w);
    }
}
