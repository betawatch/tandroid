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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a3e extends FrameLayout implements m28 {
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
    public q2e S;
    public g1e T;
    public boolean U;
    public final vqd V;
    public final zc W;
    public final int a;
    public final ArrayList a0;
    public final long b;
    public long b0;
    public final boolean c;
    public Boolean c0;
    public final boolean d;
    public float d0;
    public final bqd e;
    public ValueAnimator e0;
    public final su1 f;
    public boolean f0;
    public float g0;
    public final l69 h;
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
    public final pn9 r;
    public final TextPaint r0;
    public final v2e s;
    public final TextPaint s0;
    public final TextPaint t0;
    public final EditText w;
    public final Paint x;
    public float y;

    public a3e(Activity activity, int i, long j, bqd bqdVar, final su1 su1Var) {
        super(activity);
        int i2;
        boolean z;
        boolean z2;
        String str;
        String M0;
        this.x = new Paint();
        this.K = -1;
        this.M = an.M(288.0f);
        this.P = "";
        this.Q = new ArrayList();
        this.a0 = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.o0 = textPaint;
        textPaint.setTextSize(an.M(13.0f));
        textPaint.setTypeface(an.o());
        this.p0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.q0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.r0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.s0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.t0 = textPaint5;
        textPaint2.setTextSize(an.M(16.0f));
        textPaint2.setTypeface(an.o());
        textPaint3.setTextSize(an.M(13.0f));
        textPaint4.setTextSize(an.M(15.0f));
        dd9.o(textPaint5, an.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = bqdVar;
        this.f = su1Var;
        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
        boolean p0 = xg2.p0(O0);
        this.c = p0;
        boolean z3 = j == aee.h(i).e();
        this.d = z3;
        setWillNotDraw(false);
        l69 l69Var = new l69(activity, (byte) 19);
        this.h = l69Var;
        l69Var.setElevation(an.M(9.0f));
        l69Var.setOutlineProvider(new sk((byte) 17));
        l69Var.setClipToOutline(true);
        l69Var.setOnTouchListener(new p72((byte) 28));
        addView(l69Var, hyg.e(q28.K4, -1, 53));
        int i3 = an.m;
        wp7 w1 = wp7.w1(i);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(20.0f));
        je0 je0Var = new je0((bqd) null);
        if (z3) {
            je0Var.f(1);
            je0Var.p = 0.75f;
            vg0Var.setImageDrawable(je0Var);
            String M02 = oo6.M0(2131745463, null);
            i2 = i3;
            M0 = oo6.G(w1.J1().j.size(), "Chats", new Object[0]);
            z = p0;
            z2 = z3;
            str = M02;
        } else {
            i2 = i3;
            z = p0;
            z2 = z3;
            if (p0) {
                TLRPC.Chat O02 = O0 != null ? w1.O0(Long.valueOf(O0.linked_monoforum_id)) : null;
                O02 = O02 == null ? O0 : O02;
                if (O02 != null) {
                    je0Var.p(O02);
                    vg0Var.g(O02, je0Var);
                    str = O02.title;
                } else {
                    str = "";
                }
                M0 = oo6.M0(2131743432, null);
            } else if (O0 != null) {
                je0Var.p(O0);
                vg0Var.g(O0, je0Var);
                str = O0.title;
                TLRPC.ChatFull P0 = w1.P0(O0.id);
                int i4 = (P0 == null || (i4 = P0.participants_count) <= 0) ? O0.participants_count : i4;
                M0 = i4 > 0 ? oo6.H(',', "Members", i4) : oo6.M0(2131743445, null);
            } else {
                TLRPC.User b2 = w1.b2(Long.valueOf(j));
                if (b2 != null) {
                    je0Var.q(b2);
                    vg0Var.g(b2, je0Var);
                    str = nee.r(b2);
                } else {
                    str = "";
                }
                M0 = oo6.M0(2131743445, null);
            }
        }
        brb brbVar = new brb(activity);
        int i5 = fqd.A6;
        boolean z4 = z;
        boolean z5 = z2;
        brbVar.setBackground(fqd.W(fqd.q1(0.06f, fqd.u0(i5, bqdVar)), 24, 24));
        final byte b = 0;
        brbVar.setOnClickListener(new View.OnClickListener() { // from class: r2e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                su1 su1Var2 = su1Var;
                switch (b3) {
                    case 0:
                        qx1 qx1Var = su1Var2.a;
                        qx1Var.r0.d();
                        if (qx1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", qx1Var.getUserConfig().e());
                            qx1Var.presentFragment(new jz6(bundle, null));
                            break;
                        } else {
                            boolean p02 = xg2.p0(qx1Var.e);
                            TLRPC.Chat chat = qx1Var.e;
                            if (p02) {
                                qx1Var.presentFragment(ProfileActivity.m3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                qx1Var.presentFragment(ProfileActivity.m3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = qx1Var.f;
                                if (user != null) {
                                    qx1Var.presentFragment(ProfileActivity.m3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        qx1 qx1Var2 = su1Var2.a;
                        t7 t7Var = qx1Var2.n0;
                        if (t7Var != null && qx1Var2.r0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.f();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = qx1Var2.n0.getPopupLayout();
                            w66 L = w66.L(qx1Var2, view);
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
                                        Drawable qi9Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new qi9(R.raw.boosts, an.M(24.0f), an.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = qx1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            byte b4 = 10;
                                            if (qx1Var2.getMessagesController().t2(qx1Var2.q6, qx1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new aq1(qx1Var2, b4), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new wk1(qx1Var2, L, b4), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable2 = qi9Var;
                                            L.a(c8Var.getIconResId(), drawable2, text, null, fqd.z8, fqd.y8, new po1(qx1Var2, intValue, (byte) 8));
                                            if (drawable2 instanceof qi9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof ti9) {
                                                        ti9 ti9Var = (ti9) c8Var2.getImageView();
                                                        ti9Var.setAnimation((qi9) drawable2);
                                                        ti9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), qi9Var, text, null, fqd.z8, fqd.y8, new sq1(c8Var, (byte) 2));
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
        l69Var.addView(brbVar, hyg.f(48.0f, -1, 51, an.M(6.0f), i2 - an.M(1.0f), an.M(52.0f), 0));
        brbVar.addView(vg0Var, hyg.f(40.0f, 40, 51, an.M(6.0f), an.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int u02 = fqd.u0(i5, bqdVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u02, mode));
        final byte b3 = 1;
        imageView.setBackground(fqd.d0(fqd.q1(0.06f, fqd.u0(i5, bqdVar)), 1, -1));
        imageView.setContentDescription(oo6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: r2e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                su1 su1Var2 = su1Var;
                switch (b32) {
                    case 0:
                        qx1 qx1Var = su1Var2.a;
                        qx1Var.r0.d();
                        if (qx1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", qx1Var.getUserConfig().e());
                            qx1Var.presentFragment(new jz6(bundle, null));
                            break;
                        } else {
                            boolean p02 = xg2.p0(qx1Var.e);
                            TLRPC.Chat chat = qx1Var.e;
                            if (p02) {
                                qx1Var.presentFragment(ProfileActivity.m3(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                qx1Var.presentFragment(ProfileActivity.m3(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = qx1Var.f;
                                if (user != null) {
                                    qx1Var.presentFragment(ProfileActivity.m3(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        qx1 qx1Var2 = su1Var2.a;
                        t7 t7Var = qx1Var2.n0;
                        if (t7Var != null && qx1Var2.r0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.f();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = qx1Var2.n0.getPopupLayout();
                            w66 L = w66.L(qx1Var2, view);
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
                                        Drawable qi9Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new qi9(R.raw.boosts, an.M(24.0f), an.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = qx1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            byte b4 = 10;
                                            if (qx1Var2.getMessagesController().t2(qx1Var2.q6, qx1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new aq1(qx1Var2, b4), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new wk1(qx1Var2, L, b4), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable2 = qi9Var;
                                            L.a(c8Var.getIconResId(), drawable2, text, null, fqd.z8, fqd.y8, new po1(qx1Var2, intValue, (byte) 8));
                                            if (drawable2 instanceof qi9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof ti9) {
                                                        ti9 ti9Var = (ti9) c8Var2.getImageView();
                                                        ti9Var.setAnimation((qi9) drawable2);
                                                        ti9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), qi9Var, text, null, fqd.z8, fqd.y8, new sq1(c8Var, (byte) 2));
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
        l69Var.addView(imageView, hyg.f(40.0f, 40, 53, 0, an.M(3.0f) + i2, an.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(an.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(fqd.u0(i5, bqdVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        brbVar.addView(textView, hyg.f(-2.0f, -1, 51, an.M(58.0f), an.M(7.0f), an.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = fqd.s6;
        textView2.setTextColor(fqd.u0(i6, bqdVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        brbVar.addView(textView2, hyg.f(-2.0f, -1, 51, an.M(58.0f), an.M(26.0f), an.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = an.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new t2e(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(R.drawable.outline_header_search);
        imageView2.setColorFilter(new PorterDuffColorFilter(fqd.u0(i6, bqdVar), mode));
        frameLayout.addView(imageView2, hyg.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(oo6.M0(2131745398, null));
        editText.setHintTextColor(fqd.u0(i6, bqdVar));
        editText.setTextColor(fqd.u0(i5, bqdVar));
        editText.addTextChangedListener(new gs6(this, (byte) 24));
        frameLayout.addView(editText, hyg.d(-1, -1.0f, q28.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        l69Var.addView(frameLayout, hyg.f(48.0f, -1, 51, an.M(12.0f) - M, (an.M(56.0f) + i2) - M, an.M(8.0f) - M, 0));
        pn9 pn9Var = new pn9(activity, bqdVar);
        this.r = pn9Var;
        pn9Var.setLayoutManager(new vh6());
        pn9Var.setPadding(0, an.M(4.0f), 0, an.M(8.0f));
        pn9Var.setClipToPadding(false);
        pn9Var.setVerticalScrollBarEnabled(false);
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        c93 c93Var = c93.h;
        kh3Var.i = c93Var;
        kh3Var.n(350L);
        kh3Var.d = (short) 160;
        pn9Var.setItemAnimator(kh3Var);
        pn9Var.setSelectorRadius(an.M(16.0f));
        pn9Var.setSelectorDrawableColor(fqd.q1(0.06f, fqd.u0(i5, bqdVar)));
        v2e v2eVar = new v2e(this);
        this.s = v2eVar;
        pn9Var.setAdapter(v2eVar);
        pn9Var.setOnItemClickListener(new k0(this, su1Var, (byte) 22));
        pn9Var.setOnItemLongClickListener((fn9) new m5a((Object) this, (Object) su1Var, (byte) 21));
        pn9Var.l(new u2e(this, i, j));
        l69Var.addView(pn9Var, hyg.f(-1.0f, -1, q28.D1, an.M(8.0f), an.M(100.0f) + i2, an.M(8.0f), 0));
        vqd vqdVar = new vqd(activity, bqdVar, (byte) 13);
        this.V = vqdVar;
        vqdVar.setLayoutManager(new vh6(0, false));
        vqdVar.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
        vqdVar.setClipToPadding(false);
        vqdVar.setHorizontalScrollBarEnabled(false);
        vqdVar.setOverScrollMode(2);
        kh3 kh3Var2 = new kh3();
        kh3Var2.m = false;
        kh3Var2.C = false;
        kh3Var2.o(c93Var);
        kh3Var2.n(320L);
        vqdVar.setItemAnimator(kh3Var2);
        zc zcVar = new zc(this, (byte) 14);
        this.W = zcVar;
        vqdVar.setAdapter(zcVar);
        vqdVar.setOnItemClickListener(new if9(this, (byte) 28));
        vqdVar.setVisibility(8);
        l69Var.addView(vqdVar, hyg.f(36.0f, -1, 51, 0, an.M(100.0f) + i2, 0, 0));
        int i7 = fqd.X5;
        int u03 = fqd.u0(i7, bqdVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u03, fr2.p(u03, 0)}));
        l69Var.addView(view, hyg.f(an.M(16.0f), -1, 51, 0, an.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.J = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u03, fr2.p(u03, 0)}));
        l69Var.addView(view2, hyg.e(-1, 24, 87));
        this.I = view;
        o();
        TLRPC.User b22 = j > 0 ? wp7.w1(i).b2(Long.valueOf(j)) : null;
        if (!z4 && !z5 && ((O0 != null && xg2.w(15, O0)) || nee.x(b22))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(an.M(25.0f));
            gradientDrawable.setColor(fr2.p(u03, q28.A3));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(an.M(2.0f));
            frameLayout2.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(an.o());
            int i8 = fqd.Bi;
            textView3.setTextColor(fqd.u0(i8, bqdVar));
            textView3.setText(oo6.M0(2131747885, null));
            textView3.setGravity(17);
            textView3.setPadding(an.M(20.0f), 0, an.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(an.M(8.0f));
            Drawable mutate = activity.getDrawable(R.drawable.filled_topic_new_24).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(fqd.u0(i8, bqdVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(fqd.Z(an.M(22.0f), fqd.u0(fqd.xi, bqdVar)));
            y4h.a(textView3);
            textView3.setOnClickListener(new kkd(this, su1Var, (byte) 5));
            frameLayout2.addView(textView3, hyg.c(44.0f, -2));
            l69Var.addView(frameLayout2, hyg.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.H = frameLayout2;
        }
        l69Var.setBackgroundColor(fqd.u0(i7, bqdVar));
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
        ofFloat.addUpdateListener(new o2e(this, (byte) 1));
        this.e0.addListener(new s2e(this, (byte) 0));
        this.e0.setDuration(320L);
        this.e0.setInterpolator(c93.h);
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
        ofFloat.addUpdateListener(new o2e(this, (byte) 2));
        this.N.addListener(new s2e(this, (byte) 2));
        this.N.setDuration(Math.abs(f2) > ((float) an.M(300.0f)) ? (long) Math.max(150.0f, Math.min(320.0f, ((Math.abs(f - this.y) * getPanelWidth()) / Math.abs(f2)) * 1000.0f * 2.0f)) : 320L);
        this.N.setInterpolator(c93.h);
        this.N.start();
    }

    public final void b(float f) {
        vqd vqdVar = this.V;
        int childCount = vqdVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = vqdVar.getChildAt(i);
            float V1 = an.V1(0.6f, 1.0f, f);
            childAt.setScaleX(V1);
            childAt.setScaleY(V1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        q2e q2eVar = this.S;
        if (q2eVar != null) {
            an.r(q2eVar);
            this.S = null;
        }
        if (this.R != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R, true);
            this.R = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        an.x1(this.w);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.z5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else {
            if (i == 2) {
                n();
                return;
            }
            if (i == q28.m3) {
                if (this.d) {
                    n();
                }
            } else if (i == q28.r4) {
                an.e0(this.r, new wo0((byte) 12));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = fqd.q1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(q1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        su1 su1Var = this.f;
        if (su1Var != null && this.y > 0.0f) {
            su1Var.a.I6(canvas);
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

    public final TLObject e(w2e w2eVar) {
        long n;
        wp7 w1 = wp7.w1(this.a);
        iaa iaaVar = w2eVar.b;
        if (iaaVar != null) {
            n = iaaVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = w2eVar.a;
            if (tL_forumTopic == null || !this.c) {
                return null;
            }
            n = cm3.n(tL_forumTopic.from_id);
        }
        return n >= 0 ? w1.b2(Long.valueOf(n)) : w1.O0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        wp7 w1 = wp7.w1(i);
        if (j == aee.h(i).e()) {
            return oo6.M0(2131747937, null);
        }
        if (j == 2666000) {
            return oo6.M0(2131754205, null);
        }
        if (j >= 0) {
            return nee.r(w1.b2(Long.valueOf(j)));
        }
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        return O0 != null ? O0.title : "";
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
            h1e h1eVar = wp7.w1(this.a).m4;
            long j2 = -this.b;
            g1e g1eVar = this.T;
            p2e p2eVar = new p2e(this, str, j, bool);
            h1eVar.getClass();
            i5d i5dVar = new i5d();
            i5dVar.peer = h1eVar.getMessagesController().n1(-j2);
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            i5dVar.q = str;
            i5dVar.icon_emoji_id = j != 0 ? Long.valueOf(j) : null;
            i5dVar.closed = bool;
            if (g1eVar != null) {
                i5dVar.offset_date = g1eVar.a;
                i5dVar.offset_id = g1eVar.b;
                i5dVar.offset_topic = g1eVar.c;
            }
            i5dVar.limit = 50;
            this.R = h1eVar.getConnectionsManager().sendRequest(i5dVar, new kl7((Object) h1eVar, j2, (Object) p2eVar, (byte) 19));
        }
    }

    public final boolean k(w2e w2eVar) {
        if (!h()) {
            return true;
        }
        TLRPC.TL_forumTopic tL_forumTopic = w2eVar.a;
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
            q2e q2eVar = new q2e(this, (byte) 0);
            this.S = q2eVar;
            an.i3(q2eVar, z ? 350L : 0L);
        }
    }

    public final boolean m(w2e w2eVar) {
        String str;
        iaa iaaVar = w2eVar.b;
        String str2 = "";
        if (iaaVar != null) {
            String f = f(iaaVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(w2eVar);
            if (e instanceof TLRPC.User) {
                str2 = nee.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = w2eVar.a;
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
        v2e v2eVar = this.s;
        if (visibility == 0 || this.y > 0.0f || v2eVar.c.size() <= 0) {
            ArrayList arrayList2 = v2eVar.c;
            String str2 = v2eVar.d;
            a3e a3eVar = v2eVar.e;
            long j = a3eVar.b;
            int i = a3eVar.a;
            String str3 = a3eVar.P;
            boolean z4 = a3eVar.d;
            boolean z5 = TextUtils.equals(str2, str3) && a3eVar.y > 0.0f && !arrayList2.isEmpty();
            v2eVar.d = a3eVar.P;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            if (z4) {
                f = 0.0f;
                z = z5;
                m = null;
            } else {
                f = 0.0f;
                z = z5;
                m = wp7.w1(i).m4.m(-j);
            }
            if (z4) {
                z2 = z4;
                str = null;
            } else {
                zc zcVar = a3eVar.W;
                ArrayList arrayList4 = a3eVar.a0;
                if (a3eVar.g()) {
                    f2 = f;
                    arrayList = (ArrayList) wp7.w1(i).m4.f.f(-j);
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
                            x2e x2eVar = new x2e();
                            x2eVar.a = longValue;
                            arrayList5.add(x2eVar);
                            arrayList = arrayList6;
                        }
                    }
                }
                if (a3eVar.g()) {
                    boolean[] zArr = {false, true};
                    for (int i3 = 0; i3 < 2; i3++) {
                        boolean z6 = zArr[i3];
                        x2e x2eVar2 = new x2e();
                        x2eVar2.b = Boolean.valueOf(z6);
                        arrayList5.add(x2eVar2);
                    }
                }
                if (arrayList5.isEmpty() && a3eVar.h()) {
                    a3eVar.b0 = 0L;
                    str = null;
                    a3eVar.c0 = null;
                    a3eVar.l(false);
                } else {
                    str = null;
                }
                ArrayList arrayList7 = new ArrayList(arrayList4);
                arrayList4.clear();
                arrayList4.addAll(arrayList5);
                if (arrayList7.isEmpty() || arrayList5.isEmpty() || a3eVar.d0 <= f2) {
                    z3 = true;
                    zcVar.f();
                } else {
                    ma maVar = new ma(arrayList7, arrayList5);
                    z3 = true;
                    oae.b(maVar, true).c(zcVar);
                }
                a3eVar.setTagsShown(arrayList4.isEmpty() ^ z3);
            }
            if (TextUtils.isEmpty(a3eVar.P) && !a3eVar.h()) {
                arrayList2.add(new w2e(a3eVar));
            }
            if (z2) {
                ArrayList arrayList8 = wp7.w1(i).J1().j;
                int size2 = arrayList8.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    w2e w2eVar = new w2e(a3eVar);
                    w2eVar.b = (iaa) obj2;
                    if (!TextUtils.isEmpty(a3eVar.P) && !a3eVar.m(w2eVar)) {
                        TLObject e = a3eVar.e(w2eVar);
                        String p = e instanceof TLRPC.User ? nee.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? xg2.K((TLRPC.Chat) e, false) : str;
                        if (p != null && p.toLowerCase().contains(a3eVar.P)) {
                        }
                    }
                    arrayList2.add(w2eVar);
                }
                v2eVar.E(arrayList3, z);
            } else {
                boolean z7 = z;
                HashSet hashSet = new HashSet();
                if (m != null) {
                    int size3 = m.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = m.get(i5);
                        i5++;
                        w2e w2eVar2 = new w2e(a3eVar);
                        w2eVar2.a = (TLRPC.TL_forumTopic) obj3;
                        if (!TextUtils.isEmpty(a3eVar.P) && !a3eVar.m(w2eVar2)) {
                            TLObject e2 = a3eVar.e(w2eVar2);
                            String p2 = e2 instanceof TLRPC.User ? nee.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? xg2.K((TLRPC.Chat) e2, false) : str;
                            if (p2 != null && p2.toLowerCase().contains(a3eVar.P)) {
                            }
                        }
                        if (a3eVar.k(w2eVar2)) {
                            arrayList2.add(w2eVar2);
                            hashSet.add(Long.valueOf(w2eVar2.a()));
                        }
                    }
                }
                if (a3eVar.i()) {
                    ArrayList arrayList9 = a3eVar.Q;
                    int size4 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList9.get(i6);
                        i6++;
                        w2e w2eVar3 = new w2e(a3eVar);
                        w2eVar3.a = (TLRPC.TL_forumTopic) obj4;
                        if (a3eVar.k(w2eVar3) && hashSet.add(Long.valueOf(w2eVar3.a()))) {
                            arrayList2.add(w2eVar3);
                        }
                    }
                }
                v2eVar.E(arrayList3, z7);
            }
            this.r.post(new q2e(this, (byte) 1));
        }
    }

    public final void o() {
        View view;
        View view2 = this.I;
        if (view2 == null || (view = this.J) == null) {
            return;
        }
        pn9 pn9Var = this.r;
        view2.setAlpha(Utilities.i(pn9Var.computeVerticalScrollOffset() / an.M(16.0f), 1.0f, 0.0f));
        if (this.H != null) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(Utilities.i(((pn9Var.computeVerticalScrollRange() - pn9Var.computeVerticalScrollOffset()) - pn9Var.computeVerticalScrollExtent()) / an.M(16.0f), 1.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        q28.f(i).a(this, q28.z5);
        q28.f(i).a(this, 2);
        q28.f(i).a(this, q28.m3);
        q28.e().a(this, q28.r4);
        if (g()) {
            h1e h1eVar = wp7.w1(i).m4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = h1eVar.n;
            long j2 = -j;
            if (!h1eVar.getMessagesController().F2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - h1eVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                i5d i5dVar = new i5d();
                i5dVar.peer = h1eVar.getMessagesController().n1(j2);
                i5dVar.limit = 1;
                h1eVar.getConnectionsManager().sendRequest(i5dVar, new oz2(h1eVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        q28.f(i).n(this, q28.z5);
        q28.f(i).n(this, 2);
        q28.f(i).n(this, q28.m3);
        q28.e().n(this, q28.r4);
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
        WeakHashMap weakHashMap = dme.a;
        h8f a = wle.a(this);
        int i5 = a != null ? a.a.f(2).d : 0;
        if (i5 != this.K) {
            this.K = i5;
            pn9 pn9Var = this.r;
            View view = this.J;
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = an.M(8.0f) + i5;
                view.getLayoutParams().height = an.M(64.0f) + i5;
                pn9Var.setPadding(0, an.M(4.0f), 0, an.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = an.M(24.0f) + i5;
                pn9Var.setPadding(0, an.M(4.0f), 0, an.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qx1 qx1Var;
        t7 y7;
        a aVar;
        WeakHashMap weakHashMap = dme.a;
        h8f a = wle.a(this);
        int i3 = 0;
        int i4 = a != null ? an.J0(a, false).c : 0;
        int i5 = this.L;
        l69 l69Var = this.h;
        if (i4 != i5) {
            this.L = i4;
            l69Var.getLayoutParams().width = getPanelWidth();
            l69Var.setPadding(0, 0, i4, 0);
            l69Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        su1 su1Var = this.f;
        if (su1Var != null && (y7 = (qx1Var = su1Var.a).y7()) != null) {
            View view = (View) y7.getParent();
            aVar = ((e) qx1Var).actionBar;
            i3 = (int) ((aVar.getWidth() - ((y7.getWidth() / 2.0f) + (y7.getX() + view.getX()))) + an.M(31.0f));
        }
        int max = Math.max(an.M(200.0f), Math.min(an.M(288.0f), (size - this.L) - i3));
        if (max != this.M) {
            this.M = max;
            l69Var.getLayoutParams().width = getPanelWidth();
            l69Var.setTranslationX((1.0f - this.y) * getPanelWidth());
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
                ofFloat.addUpdateListener(new o2e(this, b));
                this.n0.addListener(new s2e(this, (byte) 1));
                this.n0.setDuration(320L);
                this.n0.setInterpolator(c93.h);
                this.n0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.f0) {
            b = 8;
        }
        setVisibility(b);
        invalidate();
        su1 su1Var = this.f;
        if (su1Var != null) {
            su1Var.a.q1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= an.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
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
        an.x1(this.w);
    }
}
