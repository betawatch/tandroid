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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d7f extends FrameLayout implements fq7 {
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
    public u6f S;
    public s5f T;
    public boolean U;
    public final tve V;
    public final xc W;
    public final int a;
    public final ArrayList a0;
    public final long b;
    public long b0;
    public final boolean c;
    public Boolean c0;
    public final boolean d;
    public float d0;
    public final ave e;
    public ValueAnimator e0;
    public final wp1 f;
    public boolean f0;
    public float g0;
    public final eg8 h;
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
    public final a89 r;
    public final TextPaint r0;
    public final oq0 s;
    public final TextPaint s0;
    public final TextPaint t0;
    public final EditText w;
    public final Paint x;
    public float y;

    public d7f(Activity activity, int i, long j, ave aveVar, final wp1 wp1Var) {
        super(activity);
        int i2;
        boolean z;
        boolean z2;
        String str;
        String M0;
        this.x = new Paint();
        this.K = -1;
        this.M = pm.M(288.0f);
        this.P = "";
        this.Q = new ArrayList();
        this.a0 = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.o0 = textPaint;
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setTypeface(pm.o());
        this.p0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.q0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.r0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.s0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.t0 = textPaint5;
        textPaint2.setTextSize(pm.M(16.0f));
        textPaint2.setTypeface(pm.o());
        textPaint3.setTextSize(pm.M(13.0f));
        textPaint4.setTextSize(pm.M(15.0f));
        s98.n(textPaint5, pm.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = aveVar;
        this.f = wp1Var;
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
        boolean p0 = lc2.p0(O0);
        this.c = p0;
        boolean z3 = j == yhf.h(i).e();
        this.d = z3;
        setWillNotDraw(false);
        eg8 eg8Var = new eg8(activity, (byte) 24);
        this.h = eg8Var;
        eg8Var.setElevation(pm.M(9.0f));
        eg8Var.setOutlineProvider(new jk((byte) 22));
        eg8Var.setClipToOutline(true);
        eg8Var.setOnTouchListener(new a42((byte) 28));
        addView(eg8Var, f2i.e(jq7.K4, -1, 53));
        int i3 = pm.m;
        rd7 w1 = rd7.w1(i);
        vf0 vf0Var = new vf0(activity);
        vf0Var.setRoundRadius(pm.M(20.0f));
        md0 md0Var = new md0((ave) null);
        if (z3) {
            md0Var.f(1);
            md0Var.p = 0.75f;
            vf0Var.setImageDrawable(md0Var);
            String M02 = md6.M0(2131745430, null);
            i2 = i3;
            M0 = md6.G(w1.J1().j.size(), "Chats", new Object[0]);
            z = p0;
            z2 = z3;
            str = M02;
        } else {
            i2 = i3;
            z = p0;
            z2 = z3;
            if (p0) {
                jlb O02 = O0 != null ? w1.O0(Long.valueOf(O0.linked_monoforum_id)) : null;
                O02 = O02 == null ? O0 : O02;
                if (O02 != null) {
                    md0Var.o(O02);
                    vf0Var.h(O02, md0Var);
                    str = O02.title;
                } else {
                    str = "";
                }
                M0 = md6.M0(2131743334, null);
            } else if (O0 != null) {
                md0Var.o(O0);
                vf0Var.h(O0, md0Var);
                str = O0.title;
                nlb P0 = w1.P0(O0.id);
                int i4 = (P0 == null || (i4 = P0.participants_count) <= 0) ? O0.participants_count : i4;
                M0 = i4 > 0 ? md6.H(',', "Members", i4) : md6.M0(2131743347, null);
            } else {
                w8d b2 = w1.b2(Long.valueOf(j));
                if (b2 != null) {
                    md0Var.p(b2);
                    vf0Var.h(b2, md0Var);
                    str = hif.r(b2);
                } else {
                    str = "";
                }
                M0 = md6.M0(2131743347, null);
            }
        }
        nia niaVar = new nia(activity);
        int i5 = eve.A6;
        boolean z4 = z;
        boolean z5 = z2;
        niaVar.setBackground(eve.W(eve.q1(0.06f, eve.u0(i5, aveVar)), 24, 24));
        final byte b = 0;
        niaVar.setOnClickListener(new View.OnClickListener() { // from class: v6f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                wp1 wp1Var2 = wp1Var;
                switch (b3) {
                    case 0:
                        ku1 ku1Var = wp1Var2.b;
                        ku1Var.r0.d();
                        if (ku1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", ku1Var.getUserConfig().e());
                            ku1Var.presentFragment(new do6(bundle, null));
                            break;
                        } else {
                            boolean p02 = lc2.p0(ku1Var.e);
                            jlb jlbVar = ku1Var.e;
                            if (p02) {
                                ku1Var.presentFragment(ProfileActivity.m3(-jlbVar.linked_monoforum_id));
                                break;
                            } else if (jlbVar != null) {
                                ku1Var.presentFragment(ProfileActivity.m3(-jlbVar.id));
                                break;
                            } else {
                                w8d w8dVar = ku1Var.f;
                                if (w8dVar != null) {
                                    ku1Var.presentFragment(ProfileActivity.m3(w8dVar.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        ku1 ku1Var2 = wp1Var2.b;
                        t7 t7Var = ku1Var2.n0;
                        if (t7Var != null && ku1Var2.r0 != null) {
                            t7Var.A();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.n();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = ku1Var2.n0.getPopupLayout();
                            uv5 L = uv5.L(ku1Var2, view);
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
                                        Drawable n39Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new n39(R.raw.boosts, pm.M(24.0f), pm.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = ku1Var2.x1;
                                        if (r7Var == null || c8Var != r7Var.j) {
                                            if (c8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) c8Var.getTag()).intValue();
                                                Drawable drawable2 = n39Var;
                                                L.a(c8Var.getIconResId(), drawable2, text, null, eve.z8, eve.y8, new gm1(ku1Var2, intValue, (byte) 8));
                                                if (drawable2 instanceof n39) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof c8) {
                                                        c8 c8Var2 = (c8) childAt2;
                                                        if (c8Var2.getImageView() instanceof p39) {
                                                            p39 p39Var = (p39) c8Var2.getImageView();
                                                            p39Var.setAnimation((n39) drawable2);
                                                            p39Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(c8Var.getIconResId(), n39Var, text, null, eve.z8, eve.y8, new ko1(c8Var, (byte) 2));
                                            }
                                        } else if (ku1Var2.getMessagesController().t2(ku1Var2.q6, ku1Var2.b(), null)) {
                                            L.b(c8Var.getIconResId(), text, new sn1(ku1Var2, (byte) 10), false);
                                        } else {
                                            L.b(c8Var.getIconResId(), text, new qi1(ku1Var2, L, (byte) 13), false);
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
        eg8Var.addView(niaVar, f2i.f(48.0f, -1, 51, pm.M(6.0f), i2 - pm.M(1.0f), pm.M(52.0f), 0));
        niaVar.addView(vf0Var, f2i.f(40.0f, 40, 51, pm.M(6.0f), pm.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int u02 = eve.u0(i5, aveVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u02, mode));
        final byte b3 = 1;
        imageView.setBackground(eve.d0(eve.q1(0.06f, eve.u0(i5, aveVar)), 1, -1));
        imageView.setContentDescription(md6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: v6f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                wp1 wp1Var2 = wp1Var;
                switch (b32) {
                    case 0:
                        ku1 ku1Var = wp1Var2.b;
                        ku1Var.r0.d();
                        if (ku1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", ku1Var.getUserConfig().e());
                            ku1Var.presentFragment(new do6(bundle, null));
                            break;
                        } else {
                            boolean p02 = lc2.p0(ku1Var.e);
                            jlb jlbVar = ku1Var.e;
                            if (p02) {
                                ku1Var.presentFragment(ProfileActivity.m3(-jlbVar.linked_monoforum_id));
                                break;
                            } else if (jlbVar != null) {
                                ku1Var.presentFragment(ProfileActivity.m3(-jlbVar.id));
                                break;
                            } else {
                                w8d w8dVar = ku1Var.f;
                                if (w8dVar != null) {
                                    ku1Var.presentFragment(ProfileActivity.m3(w8dVar.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        ku1 ku1Var2 = wp1Var2.b;
                        t7 t7Var = ku1Var2.n0;
                        if (t7Var != null && ku1Var2.r0 != null) {
                            t7Var.A();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.n();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = ku1Var2.n0.getPopupLayout();
                            uv5 L = uv5.L(ku1Var2, view);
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
                                        Drawable n39Var = ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) ? new n39(R.raw.boosts, pm.M(24.0f), pm.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        r7 r7Var = ku1Var2.x1;
                                        if (r7Var == null || c8Var != r7Var.j) {
                                            if (c8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) c8Var.getTag()).intValue();
                                                Drawable drawable2 = n39Var;
                                                L.a(c8Var.getIconResId(), drawable2, text, null, eve.z8, eve.y8, new gm1(ku1Var2, intValue, (byte) 8));
                                                if (drawable2 instanceof n39) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof c8) {
                                                        c8 c8Var2 = (c8) childAt2;
                                                        if (c8Var2.getImageView() instanceof p39) {
                                                            p39 p39Var = (p39) c8Var2.getImageView();
                                                            p39Var.setAnimation((n39) drawable2);
                                                            p39Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(c8Var.getIconResId(), n39Var, text, null, eve.z8, eve.y8, new ko1(c8Var, (byte) 2));
                                            }
                                        } else if (ku1Var2.getMessagesController().t2(ku1Var2.q6, ku1Var2.b(), null)) {
                                            L.b(c8Var.getIconResId(), text, new sn1(ku1Var2, (byte) 10), false);
                                        } else {
                                            L.b(c8Var.getIconResId(), text, new qi1(ku1Var2, L, (byte) 13), false);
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
        eg8Var.addView(imageView, f2i.f(40.0f, 40, 53, 0, pm.M(3.0f) + i2, pm.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(eve.u0(i5, aveVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        niaVar.addView(textView, f2i.f(-2.0f, -1, 51, pm.M(58.0f), pm.M(7.0f), pm.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = eve.s6;
        textView2.setTextColor(eve.u0(i6, aveVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        niaVar.addView(textView2, f2i.f(-2.0f, -1, 51, pm.M(58.0f), pm.M(26.0f), pm.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pm.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new x6f(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(R.drawable.outline_header_search);
        imageView2.setColorFilter(new PorterDuffColorFilter(eve.u0(i6, aveVar), mode));
        frameLayout.addView(imageView2, f2i.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(md6.M0(2131745365, null));
        editText.setHintTextColor(eve.u0(i6, aveVar));
        editText.setTextColor(eve.u0(i5, aveVar));
        editText.addTextChangedListener(new qcb(this, (byte) 4));
        frameLayout.addView(editText, f2i.d(-1, -1.0f, jq7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        eg8Var.addView(frameLayout, f2i.f(48.0f, -1, 51, pm.M(12.0f) - M, (pm.M(56.0f) + i2) - M, pm.M(8.0f) - M, 0));
        a89 a89Var = new a89(activity, aveVar);
        this.r = a89Var;
        a89Var.setLayoutManager(new h66());
        a89Var.setPadding(0, pm.M(4.0f), 0, pm.M(8.0f));
        a89Var.setClipToPadding(false);
        a89Var.setVerticalScrollBarEnabled(false);
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        q33 q33Var = q33.h;
        wb3Var.i = q33Var;
        wb3Var.n(350L);
        wb3Var.d = (short) 160;
        a89Var.setItemAnimator(wb3Var);
        a89Var.setSelectorRadius(pm.M(16.0f));
        a89Var.setSelectorDrawableColor(eve.q1(0.06f, eve.u0(i5, aveVar)));
        oq0 oq0Var = new oq0(this);
        this.s = oq0Var;
        a89Var.setAdapter(oq0Var);
        a89Var.setOnItemClickListener(new k0(this, wp1Var, (byte) 22));
        a89Var.setOnItemLongClickListener((q79) new qo9((Object) this, (Object) wp1Var, (byte) 21));
        a89Var.l(new y6f(this, i, j));
        eg8Var.addView(a89Var, f2i.f(-1.0f, -1, jq7.D1, pm.M(8.0f), pm.M(100.0f) + i2, pm.M(8.0f), 0));
        tve tveVar = new tve(activity, aveVar, (byte) 13);
        this.V = tveVar;
        tveVar.setLayoutManager(new h66(0, false));
        tveVar.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
        tveVar.setClipToPadding(false);
        tveVar.setHorizontalScrollBarEnabled(false);
        tveVar.setOverScrollMode(2);
        wb3 wb3Var2 = new wb3();
        wb3Var2.m = false;
        wb3Var2.C = false;
        wb3Var2.o(q33Var);
        wb3Var2.n(320L);
        tveVar.setItemAnimator(wb3Var2);
        xc xcVar = new xc(this, (byte) 27);
        this.W = xcVar;
        tveVar.setAdapter(xcVar);
        tveVar.setOnItemClickListener(new k09(this, (byte) 28));
        tveVar.setVisibility(8);
        eg8Var.addView(tveVar, f2i.f(36.0f, -1, 51, 0, pm.M(100.0f) + i2, 0, 0));
        int i7 = eve.X5;
        int u03 = eve.u0(i7, aveVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u03, im2.p(u03, 0)}));
        eg8Var.addView(view, f2i.f(pm.M(16.0f), -1, 51, 0, pm.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.J = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u03, im2.p(u03, 0)}));
        eg8Var.addView(view2, f2i.e(-1, 24, 87));
        this.I = view;
        o();
        w8d b22 = j > 0 ? rd7.w1(i).b2(Long.valueOf(j)) : null;
        if (!z4 && !z5 && ((O0 != null && lc2.w(15, O0)) || hif.x(b22))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(pm.M(25.0f));
            gradientDrawable.setColor(im2.p(u03, jq7.A3));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(pm.M(2.0f));
            frameLayout2.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(pm.o());
            int i8 = eve.Bi;
            textView3.setTextColor(eve.u0(i8, aveVar));
            textView3.setText(md6.M0(2131747852, null));
            textView3.setGravity(17);
            textView3.setPadding(pm.M(20.0f), 0, pm.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(pm.M(8.0f));
            Drawable mutate = activity.getDrawable(R.drawable.filled_topic_new_24).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(eve.u0(i8, aveVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(eve.Z(pm.M(22.0f), eve.u0(eve.xi, aveVar)));
            bai.a(textView3);
            textView3.setOnClickListener(new ppe(this, wp1Var, (byte) 4));
            frameLayout2.addView(textView3, f2i.c(44.0f, -2));
            eg8Var.addView(frameLayout2, f2i.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.H = frameLayout2;
        }
        eg8Var.setBackgroundColor(eve.u0(i7, aveVar));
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
        ofFloat.addUpdateListener(new r6f(this, (byte) 1));
        this.e0.addListener(new w6f(this, (byte) 0));
        this.e0.setDuration(320L);
        this.e0.setInterpolator(q33.h);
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
        ofFloat.addUpdateListener(new r6f(this, (byte) 2));
        this.N.addListener(new w6f(this, (byte) 2));
        this.N.setDuration(Math.abs(f2) > ((float) pm.M(300.0f)) ? (long) Math.max(150.0f, Math.min(320.0f, ((Math.abs(f - this.y) * getPanelWidth()) / Math.abs(f2)) * 1000.0f * 2.0f)) : 320L);
        this.N.setInterpolator(q33.h);
        this.N.start();
    }

    public final void b(float f) {
        tve tveVar = this.V;
        int childCount = tveVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = tveVar.getChildAt(i);
            float V1 = pm.V1(0.6f, 1.0f, f);
            childAt.setScaleX(V1);
            childAt.setScaleY(V1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        u6f u6fVar = this.S;
        if (u6fVar != null) {
            pm.r(u6fVar);
            this.S = null;
        }
        if (this.R != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R, true);
            this.R = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        pm.x1(this.w);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.z5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else {
            if (i == 2) {
                n();
                return;
            }
            if (i == jq7.m3) {
                if (this.d) {
                    n();
                }
            } else if (i == jq7.r4) {
                pm.e0(this.r, new rn0((byte) 12));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = eve.q1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(q1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        wp1 wp1Var = this.f;
        if (wp1Var != null && this.y > 0.0f) {
            wp1Var.b.I6(canvas);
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

    public final TLObject e(z6f z6fVar) {
        long n;
        rd7 w1 = rd7.w1(this.a);
        gt9 gt9Var = z6fVar.b;
        if (gt9Var != null) {
            n = gt9Var.a;
        } else {
            xvb xvbVar = z6fVar.a;
            if (xvbVar == null || !this.c) {
                return null;
            }
            n = pth.n(xvbVar.from_id);
        }
        return n >= 0 ? w1.b2(Long.valueOf(n)) : w1.O0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        rd7 w1 = rd7.w1(i);
        if (j == yhf.h(i).e()) {
            return md6.M0(2131747904, null);
        }
        if (j == 2666000) {
            return md6.M0(2131754205, null);
        }
        if (j >= 0) {
            return hif.r(w1.b2(Long.valueOf(j)));
        }
        jlb O0 = w1.O0(Long.valueOf(-j));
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
            t5f t5fVar = rd7.w1(this.a).m4;
            long j2 = -this.b;
            s5f s5fVar = this.T;
            t6f t6fVar = new t6f(this, str, j, bool);
            t5fVar.getClass();
            sae saeVar = new sae();
            saeVar.peer = t5fVar.getMessagesController().n1(-j2);
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            saeVar.q = str;
            saeVar.icon_emoji_id = j != 0 ? Long.valueOf(j) : null;
            saeVar.closed = bool;
            if (s5fVar != null) {
                saeVar.offset_date = s5fVar.a;
                saeVar.offset_id = s5fVar.b;
                saeVar.offset_topic = s5fVar.c;
            }
            saeVar.limit = 50;
            this.R = t5fVar.getConnectionsManager().sendRequest(saeVar, new r97((Object) t5fVar, j2, (Object) t6fVar, (byte) 19));
        }
    }

    public final boolean k(z6f z6fVar) {
        if (!h()) {
            return true;
        }
        xvb xvbVar = z6fVar.a;
        if (xvbVar == null) {
            return false;
        }
        long j = this.b0;
        if (j != 0 && xvbVar.icon_emoji_id != j) {
            return false;
        }
        Boolean bool = this.c0;
        return bool == null || xvbVar.closed == bool.booleanValue();
    }

    public final void l(boolean z) {
        c();
        this.Q.clear();
        this.T = null;
        this.U = false;
        if (i()) {
            u6f u6fVar = new u6f(this, (byte) 0);
            this.S = u6fVar;
            pm.i3(u6fVar, z ? 350L : 0L);
        }
    }

    public final boolean m(z6f z6fVar) {
        String str;
        gt9 gt9Var = z6fVar.b;
        String str2 = "";
        if (gt9Var != null) {
            String f = f(gt9Var.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(z6fVar);
            if (e instanceof w8d) {
                str2 = hif.r((w8d) e);
            } else if (e instanceof jlb) {
                str2 = ((jlb) e).title;
            } else {
                xvb xvbVar = z6fVar.a;
                if (xvbVar != null && (str = xvbVar.title) != null) {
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
        oq0 oq0Var = this.s;
        if (visibility == 0 || this.y > 0.0f || ((ArrayList) oq0Var.d).size() <= 0) {
            ArrayList arrayList2 = (ArrayList) oq0Var.d;
            String str2 = (String) oq0Var.e;
            d7f d7fVar = (d7f) oq0Var.f;
            long j = d7fVar.b;
            int i = d7fVar.a;
            String str3 = d7fVar.P;
            boolean z4 = d7fVar.d;
            boolean z5 = TextUtils.equals(str2, str3) && d7fVar.y > 0.0f && !arrayList2.isEmpty();
            oq0Var.e = d7fVar.P;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            if (z4) {
                f = 0.0f;
                z = z5;
                m = null;
            } else {
                f = 0.0f;
                z = z5;
                m = rd7.w1(i).m4.m(-j);
            }
            if (z4) {
                z2 = z4;
                str = null;
            } else {
                xc xcVar = d7fVar.W;
                ArrayList arrayList4 = d7fVar.a0;
                if (d7fVar.g()) {
                    f2 = f;
                    arrayList = (ArrayList) rd7.w1(i).m4.f.f(-j);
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
                            a7f a7fVar = new a7f();
                            a7fVar.a = longValue;
                            arrayList5.add(a7fVar);
                            arrayList = arrayList6;
                        }
                    }
                }
                if (d7fVar.g()) {
                    boolean[] zArr = {false, true};
                    for (int i3 = 0; i3 < 2; i3++) {
                        boolean z6 = zArr[i3];
                        a7f a7fVar2 = new a7f();
                        a7fVar2.b = Boolean.valueOf(z6);
                        arrayList5.add(a7fVar2);
                    }
                }
                if (arrayList5.isEmpty() && d7fVar.h()) {
                    d7fVar.b0 = 0L;
                    str = null;
                    d7fVar.c0 = null;
                    d7fVar.l(false);
                } else {
                    str = null;
                }
                ArrayList arrayList7 = new ArrayList(arrayList4);
                arrayList4.clear();
                arrayList4.addAll(arrayList5);
                if (arrayList7.isEmpty() || arrayList5.isEmpty() || d7fVar.d0 <= f2) {
                    z3 = true;
                    xcVar.f();
                } else {
                    ma maVar = new ma(arrayList7, arrayList5);
                    z3 = true;
                    vp7.a(maVar, true).c(xcVar);
                }
                d7fVar.setTagsShown(arrayList4.isEmpty() ^ z3);
            }
            if (TextUtils.isEmpty(d7fVar.P) && !d7fVar.h()) {
                arrayList2.add(new z6f(d7fVar));
            }
            if (z2) {
                ArrayList arrayList8 = rd7.w1(i).J1().j;
                int size2 = arrayList8.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    z6f z6fVar = new z6f(d7fVar);
                    z6fVar.b = (gt9) obj2;
                    if (!TextUtils.isEmpty(d7fVar.P) && !d7fVar.m(z6fVar)) {
                        TLObject e = d7fVar.e(z6fVar);
                        String p = e instanceof w8d ? hif.p((w8d) e) : e instanceof jlb ? lc2.K(false, (jlb) e) : str;
                        if (p != null && p.toLowerCase().contains(d7fVar.P)) {
                        }
                    }
                    arrayList2.add(z6fVar);
                }
                oq0Var.E(arrayList3, z);
            } else {
                boolean z7 = z;
                HashSet hashSet = new HashSet();
                if (m != null) {
                    int size3 = m.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = m.get(i5);
                        i5++;
                        z6f z6fVar2 = new z6f(d7fVar);
                        z6fVar2.a = (xvb) obj3;
                        if (!TextUtils.isEmpty(d7fVar.P) && !d7fVar.m(z6fVar2)) {
                            TLObject e2 = d7fVar.e(z6fVar2);
                            String p2 = e2 instanceof w8d ? hif.p((w8d) e2) : e2 instanceof jlb ? lc2.K(false, (jlb) e2) : str;
                            if (p2 != null && p2.toLowerCase().contains(d7fVar.P)) {
                            }
                        }
                        if (d7fVar.k(z6fVar2)) {
                            arrayList2.add(z6fVar2);
                            hashSet.add(Long.valueOf(z6fVar2.a()));
                        }
                    }
                }
                if (d7fVar.i()) {
                    ArrayList arrayList9 = d7fVar.Q;
                    int size4 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList9.get(i6);
                        i6++;
                        z6f z6fVar3 = new z6f(d7fVar);
                        z6fVar3.a = (xvb) obj4;
                        if (d7fVar.k(z6fVar3) && hashSet.add(Long.valueOf(z6fVar3.a()))) {
                            arrayList2.add(z6fVar3);
                        }
                    }
                }
                oq0Var.E(arrayList3, z7);
            }
            this.r.post(new u6f(this, (byte) 1));
        }
    }

    public final void o() {
        View view;
        View view2 = this.I;
        if (view2 == null || (view = this.J) == null) {
            return;
        }
        a89 a89Var = this.r;
        view2.setAlpha(Utilities.i(a89Var.computeVerticalScrollOffset() / pm.M(16.0f), 1.0f, 0.0f));
        if (this.H != null) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(Utilities.i(((a89Var.computeVerticalScrollRange() - a89Var.computeVerticalScrollOffset()) - a89Var.computeVerticalScrollExtent()) / pm.M(16.0f), 1.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        jq7.f(i).a(this, jq7.z5);
        jq7.f(i).a(this, 2);
        jq7.f(i).a(this, jq7.m3);
        jq7.e().a(this, jq7.r4);
        if (g()) {
            t5f t5fVar = rd7.w1(i).m4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = t5fVar.n;
            long j2 = -j;
            if (!t5fVar.getMessagesController().F2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - t5fVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                sae saeVar = new sae();
                saeVar.peer = t5fVar.getMessagesController().n1(j2);
                saeVar.limit = 1;
                t5fVar.getConnectionsManager().sendRequest(saeVar, new ju2(t5fVar, j, (byte) 9));
            }
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        jq7.f(i).n(this, jq7.z5);
        jq7.f(i).n(this, 2);
        jq7.f(i).n(this, jq7.m3);
        jq7.e().n(this, jq7.r4);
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
        WeakHashMap weakHashMap = eqf.a;
        mbg a = xpf.a(this);
        int i5 = a != null ? a.a.f(2).d : 0;
        if (i5 != this.K) {
            this.K = i5;
            a89 a89Var = this.r;
            View view = this.J;
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = pm.M(8.0f) + i5;
                view.getLayoutParams().height = pm.M(64.0f) + i5;
                a89Var.setPadding(0, pm.M(4.0f), 0, pm.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = pm.M(24.0f) + i5;
                a89Var.setPadding(0, pm.M(4.0f), 0, pm.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ku1 ku1Var;
        t7 y7;
        a aVar;
        WeakHashMap weakHashMap = eqf.a;
        mbg a = xpf.a(this);
        int i3 = 0;
        int i4 = a != null ? pm.J0(a, false).c : 0;
        int i5 = this.L;
        eg8 eg8Var = this.h;
        if (i4 != i5) {
            this.L = i4;
            eg8Var.getLayoutParams().width = getPanelWidth();
            eg8Var.setPadding(0, 0, i4, 0);
            eg8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        wp1 wp1Var = this.f;
        if (wp1Var != null && (y7 = (ku1Var = wp1Var.b).y7()) != null) {
            View view = (View) y7.getParent();
            aVar = ((e) ku1Var).actionBar;
            i3 = (int) ((aVar.getWidth() - ((y7.getWidth() / 2.0f) + (y7.getX() + view.getX()))) + pm.M(31.0f));
        }
        int max = Math.max(pm.M(200.0f), Math.min(pm.M(288.0f), (size - this.L) - i3));
        if (max != this.M) {
            this.M = max;
            eg8Var.getLayoutParams().width = getPanelWidth();
            eg8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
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
                ofFloat.addUpdateListener(new r6f(this, b));
                this.n0.addListener(new w6f(this, (byte) 1));
                this.n0.setDuration(320L);
                this.n0.setInterpolator(q33.h);
                this.n0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.f0) {
            b = 8;
        }
        setVisibility(b);
        invalidate();
        wp1 wp1Var = this.f;
        if (wp1Var != null) {
            wp1Var.b.q1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= pm.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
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
        pm.x1(this.w);
    }
}
