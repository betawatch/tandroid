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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e3c extends FrameLayout implements ap7 {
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
    public t2c P;
    public g1c Q;
    public boolean R;
    public final frb S;
    public final ox0 T;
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
    public final kqb e;
    public float e0;
    public final es1 f;
    public boolean f0;
    public boolean g0;
    public final ot8 h;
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
    public final l99 r;
    public final z2c s;
    public final EditText w;
    public final Paint x;
    public float y;

    public e3c(Activity activity, int i, long j, kqb kqbVar, final es1 es1Var) {
        super(activity);
        int i2;
        boolean z;
        boolean z2;
        String str;
        String M0;
        this.x = new Paint();
        this.H = -1;
        this.J = gl.M(288.0f);
        this.M = "";
        this.N = new ArrayList();
        this.U = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.l0 = textPaint;
        textPaint.setTextSize(gl.M(13.0f));
        textPaint.setTypeface(gl.o());
        this.m0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.n0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.o0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.p0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.q0 = textPaint5;
        textPaint2.setTextSize(gl.M(16.0f));
        textPaint2.setTypeface(gl.o());
        textPaint3.setTextSize(gl.M(13.0f));
        textPaint4.setTextSize(gl.M(15.0f));
        ck9.p(textPaint5, gl.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = kqbVar;
        this.f = es1Var;
        TLRPC.Chat M02 = ce7.s1(i).M0(Long.valueOf(-j));
        boolean p0 = fd2.p0(M02);
        this.c = p0;
        boolean z3 = j == pdc.h(i).e();
        this.d = z3;
        setWillNotDraw(false);
        byte b = 19;
        ot8 ot8Var = new ot8(activity, b);
        this.h = ot8Var;
        ot8Var.setElevation(gl.M(9.0f));
        ot8Var.setOutlineProvider(new xi(b));
        ot8Var.setClipToOutline(true);
        ot8Var.setOnTouchListener(new ltb((byte) 2));
        addView(ot8Var, que.e(ep7.K4, -1, 53));
        int i3 = gl.m;
        ce7 s1 = ce7.s1(i);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(gl.M(20.0f));
        rb0 rb0Var = new rb0((kqb) null);
        if (z3) {
            rb0Var.f(1);
            rb0Var.p = 0.75f;
            de0Var.setImageDrawable(rb0Var);
            String M03 = sc6.M0(2131745621, null);
            i2 = i3;
            M0 = sc6.G(s1.F1().j.size(), "Chats", new Object[0]);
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
                    rb0Var.p(M04);
                    de0Var.g(M04, rb0Var);
                    str = M04.title;
                } else {
                    str = "";
                }
                M0 = sc6.M0(2131743630, null);
            } else if (M02 != null) {
                rb0Var.p(M02);
                de0Var.g(M02, rb0Var);
                str = M02.title;
                TLRPC.ChatFull N0 = s1.N0(M02.id);
                int i4 = (N0 == null || (i4 = N0.participants_count) <= 0) ? M02.participants_count : i4;
                M0 = i4 > 0 ? sc6.H(',', "Members", i4) : sc6.M0(2131743643, null);
            } else {
                TLRPC.User X1 = s1.X1(Long.valueOf(j));
                if (X1 != null) {
                    rb0Var.q(X1);
                    de0Var.g(X1, rb0Var);
                    str = cec.r(X1);
                } else {
                    str = "";
                }
                M0 = sc6.M0(2131743643, null);
            }
        }
        wab wabVar = new wab(activity);
        int i5 = pqb.G6;
        boolean z4 = z;
        boolean z5 = z2;
        wabVar.setBackground(pqb.Y(pqb.p1(0.06f, pqb.v0(i5, kqbVar)), 24, 24));
        final byte b2 = 0;
        wabVar.setOnClickListener(new View.OnClickListener() { // from class: v2c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                es1 es1Var2 = es1Var;
                switch (b3) {
                    case 0:
                        cv1 cv1Var = es1Var2.a;
                        cv1Var.n0.d();
                        if (cv1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", cv1Var.getUserConfig().e());
                            cv1Var.presentFragment(new jn6(bundle, null));
                            break;
                        } else {
                            boolean p02 = fd2.p0(cv1Var.e);
                            TLRPC.Chat chat = cv1Var.e;
                            if (p02) {
                                cv1Var.presentFragment(ProfileActivity.P2(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                cv1Var.presentFragment(ProfileActivity.P2(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = cv1Var.f;
                                if (user != null) {
                                    cv1Var.presentFragment(ProfileActivity.P2(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        cv1 cv1Var2 = es1Var2.a;
                        r7 r7Var = cv1Var2.j0;
                        if (r7Var != null && cv1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.W();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = cv1Var2.j0.getPopupLayout();
                            gv5 L = gv5.L(cv1Var2, view);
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
                                        byte b4 = 29;
                                        Drawable j49Var = ((a8Var.getTag() instanceof Integer) && ((Integer) a8Var.getTag()).intValue() == 29) ? new j49(R.raw.boosts, gl.M(24.0f), gl.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        p7 p7Var = cv1Var2.t1;
                                        byte b5 = 8;
                                        if (p7Var == null || a8Var != p7Var.j) {
                                            if (a8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) a8Var.getTag()).intValue();
                                                Drawable drawable2 = j49Var;
                                                L.a(a8Var.getIconResId(), drawable2, text, null, pqb.F8, pqb.E8, new wl1(cv1Var2, intValue, b5));
                                                if (drawable2 instanceof j49) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof a8) {
                                                        a8 a8Var2 = (a8) childAt2;
                                                        if (a8Var2.getImageView() instanceof m49) {
                                                            m49 m49Var = (m49) a8Var2.getImageView();
                                                            m49Var.setAnimation((j49) drawable2);
                                                            m49Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(a8Var.getIconResId(), j49Var, text, null, pqb.F8, pqb.E8, new fv0(a8Var, b4));
                                            }
                                        } else if (cv1Var2.getMessagesController().p2(cv1Var2.l6, cv1Var2.c(), null)) {
                                            L.b(a8Var.getIconResId(), text, new in1(cv1Var2, b5), false);
                                        } else {
                                            L.b(a8Var.getIconResId(), text, new lj1(cv1Var2, L, (byte) 10), false);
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
        ot8Var.addView(wabVar, que.f(48.0f, -1, 51, gl.M(6.0f), i2 - gl.M(1.0f), gl.M(52.0f), 0));
        wabVar.addView(de0Var, que.f(40.0f, 40, 51, gl.M(6.0f), gl.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        int v0 = pqb.v0(i5, kqbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(v0, mode));
        final byte b3 = 1;
        imageView.setBackground(pqb.f0(pqb.p1(0.06f, pqb.v0(i5, kqbVar)), 1, -1));
        imageView.setContentDescription(sc6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: v2c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                es1 es1Var2 = es1Var;
                switch (b32) {
                    case 0:
                        cv1 cv1Var = es1Var2.a;
                        cv1Var.n0.d();
                        if (cv1Var.c8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", cv1Var.getUserConfig().e());
                            cv1Var.presentFragment(new jn6(bundle, null));
                            break;
                        } else {
                            boolean p02 = fd2.p0(cv1Var.e);
                            TLRPC.Chat chat = cv1Var.e;
                            if (p02) {
                                cv1Var.presentFragment(ProfileActivity.P2(-chat.linked_monoforum_id));
                                break;
                            } else if (chat != null) {
                                cv1Var.presentFragment(ProfileActivity.P2(-chat.id));
                                break;
                            } else {
                                TLRPC.User user = cv1Var.f;
                                if (user != null) {
                                    cv1Var.presentFragment(ProfileActivity.P2(user.id));
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        cv1 cv1Var2 = es1Var2.a;
                        r7 r7Var = cv1Var2.j0;
                        if (r7Var != null && cv1Var2.n0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.R;
                            if (o7Var != null) {
                                o7Var.W();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = cv1Var2.j0.getPopupLayout();
                            gv5 L = gv5.L(cv1Var2, view);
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
                                        byte b4 = 29;
                                        Drawable j49Var = ((a8Var.getTag() instanceof Integer) && ((Integer) a8Var.getTag()).intValue() == 29) ? new j49(R.raw.boosts, gl.M(24.0f), gl.M(24.0f)) : (drawable == null || drawable.getConstantState() == null) ? null : drawable.getConstantState().newDrawable().mutate();
                                        p7 p7Var = cv1Var2.t1;
                                        byte b5 = 8;
                                        if (p7Var == null || a8Var != p7Var.j) {
                                            if (a8Var.getTag() instanceof Integer) {
                                                int intValue = ((Integer) a8Var.getTag()).intValue();
                                                Drawable drawable2 = j49Var;
                                                L.a(a8Var.getIconResId(), drawable2, text, null, pqb.F8, pqb.E8, new wl1(cv1Var2, intValue, b5));
                                                if (drawable2 instanceof j49) {
                                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.F;
                                                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                    if (childAt2 instanceof a8) {
                                                        a8 a8Var2 = (a8) childAt2;
                                                        if (a8Var2.getImageView() instanceof m49) {
                                                            m49 m49Var = (m49) a8Var2.getImageView();
                                                            m49Var.setAnimation((j49) drawable2);
                                                            m49Var.d();
                                                        }
                                                    }
                                                }
                                            } else {
                                                L.a(a8Var.getIconResId(), j49Var, text, null, pqb.F8, pqb.E8, new fv0(a8Var, b4));
                                            }
                                        } else if (cv1Var2.getMessagesController().p2(cv1Var2.l6, cv1Var2.c(), null)) {
                                            L.b(a8Var.getIconResId(), text, new in1(cv1Var2, b5), false);
                                        } else {
                                            L.b(a8Var.getIconResId(), text, new lj1(cv1Var2, L, (byte) 10), false);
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
        ot8Var.addView(imageView, que.f(40.0f, 40, 53, 0, gl.M(3.0f) + i2, gl.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(gl.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(pqb.v0(i5, kqbVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        wabVar.addView(textView, que.f(-2.0f, -1, 51, gl.M(58.0f), gl.M(7.0f), gl.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = pqb.y6;
        textView2.setTextColor(pqb.v0(i6, kqbVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        wabVar.addView(textView2, que.f(-2.0f, -1, 51, gl.M(58.0f), gl.M(26.0f), gl.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = gl.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new x2c(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(R.drawable.outline_header_search);
        imageView2.setColorFilter(new PorterDuffColorFilter(pqb.v0(i6, kqbVar), mode));
        frameLayout.addView(imageView2, que.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(sc6.M0(2131745556, null));
        editText.setHintTextColor(pqb.v0(i6, kqbVar));
        editText.setTextColor(pqb.v0(i5, kqbVar));
        editText.addTextChangedListener(new si6(this, (byte) 20));
        frameLayout.addView(editText, que.d(-1, -1.0f, ep7.D1, 48.0f, 0.0f, 12.0f, 0.0f));
        ot8Var.addView(frameLayout, que.f(48.0f, -1, 51, gl.M(12.0f) - M, (gl.M(56.0f) + i2) - M, gl.M(8.0f) - M, 0));
        l99 l99Var = new l99(activity, kqbVar);
        this.r = l99Var;
        l99Var.setLayoutManager(new a66());
        l99Var.setPadding(0, gl.M(4.0f), 0, gl.M(8.0f));
        l99Var.setClipToPadding(false);
        l99Var.setVerticalScrollBarEnabled(false);
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        t43 t43Var = t43.h;
        ic3Var.i = t43Var;
        ic3Var.n(350L);
        ic3Var.d = (short) 160;
        l99Var.setItemAnimator(ic3Var);
        l99Var.setSelectorRadius(gl.M(16.0f));
        l99Var.setSelectorDrawableColor(pqb.p1(0.06f, pqb.v0(i5, kqbVar)));
        z2c z2cVar = new z2c(this);
        this.s = z2cVar;
        l99Var.setAdapter(z2cVar);
        l99Var.setOnItemClickListener(new l0(this, es1Var, (byte) 22));
        l99Var.setOnItemLongClickListener((b99) new kz9(this, es1Var, (byte) 16));
        l99Var.j(new y2c(this, i, j));
        ot8Var.addView(l99Var, que.f(-1.0f, -1, ep7.D1, gl.M(8.0f), gl.M(100.0f) + i2, gl.M(8.0f), 0));
        frb frbVar = new frb(activity, kqbVar, (byte) 13);
        this.S = frbVar;
        frbVar.setLayoutManager(new a66(0, false));
        frbVar.setPadding(gl.M(9.0f), 0, gl.M(9.0f), 0);
        frbVar.setClipToPadding(false);
        frbVar.setHorizontalScrollBarEnabled(false);
        frbVar.setOverScrollMode(2);
        ic3 ic3Var2 = new ic3();
        ic3Var2.m = false;
        ic3Var2.C = false;
        ic3Var2.o(t43Var);
        ic3Var2.n(320L);
        frbVar.setItemAnimator(ic3Var2);
        ox0 ox0Var = new ox0(this, (byte) 11);
        this.T = ox0Var;
        frbVar.setAdapter(ox0Var);
        frbVar.setOnItemClickListener(new b69(this, (byte) 26));
        frbVar.setVisibility(8);
        ot8Var.addView(frbVar, que.f(36.0f, -1, 51, 0, gl.M(100.0f) + i2, 0, 0));
        int i7 = pqb.d6;
        int v02 = pqb.v0(i7, kqbVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{v02, en2.o(v02, 0)}));
        ot8Var.addView(view, que.f(gl.M(16.0f), -1, 51, 0, gl.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.G = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{v02, en2.o(v02, 0)}));
        ot8Var.addView(view2, que.e(-1, 24, 87));
        this.F = view;
        o();
        TLRPC.User X12 = j > 0 ? ce7.s1(i).X1(Long.valueOf(j)) : null;
        if (!z4 && !z5 && ((M02 != null && fd2.w(15, M02)) || cec.x(X12))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(gl.M(25.0f));
            gradientDrawable.setColor(en2.o(v02, ep7.A3));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(gl.M(2.0f));
            frameLayout2.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(gl.o());
            int i8 = pqb.Ji;
            textView3.setTextColor(pqb.v0(i8, kqbVar));
            textView3.setText(sc6.M0(2131747997, null));
            textView3.setGravity(17);
            textView3.setPadding(gl.M(20.0f), 0, gl.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(gl.M(8.0f));
            Drawable mutate = activity.getDrawable(R.drawable.filled_topic_new_24).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(pqb.v0(i8, kqbVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(pqb.b0(gl.M(22.0f), pqb.v0(pqb.Fi, kqbVar)));
            g1f.a(textView3);
            textView3.setOnClickListener(new slb(this, es1Var, (byte) 3));
            frameLayout2.addView(textView3, que.c(44.0f, -2));
            ot8Var.addView(frameLayout2, que.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.E = frameLayout2;
        }
        ot8Var.setBackgroundColor(pqb.v0(i7, kqbVar));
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
        ofFloat.addUpdateListener(new r2c(this, (byte) 1));
        this.b0.addListener(new w2c(this, (byte) 0));
        this.b0.setDuration(320L);
        this.b0.setInterpolator(t43.h);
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
        ofFloat.addUpdateListener(new r2c(this, (byte) 2));
        this.K.addListener(new w2c(this, (byte) 2));
        this.K.setDuration(Math.abs(f2) > ((float) gl.M(300.0f)) ? (long) Math.max(150.0f, Math.min(320.0f, ((Math.abs(f - this.y) * getPanelWidth()) / Math.abs(f2)) * 1000.0f * 2.0f)) : 320L);
        this.K.setInterpolator(t43.h);
        this.K.start();
    }

    public final void b(float f) {
        frb frbVar = this.S;
        int childCount = frbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = frbVar.getChildAt(i);
            float S1 = gl.S1(0.6f, 1.0f, f);
            childAt.setScaleX(S1);
            childAt.setScaleY(S1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        t2c t2cVar = this.P;
        if (t2cVar != null) {
            gl.r(t2cVar);
            this.P = null;
        }
        if (this.O != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.O, true);
            this.O = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        gl.u1(this.w);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.t5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else {
            if (i == 2) {
                n();
                return;
            }
            if (i == ep7.i3) {
                if (this.d) {
                    n();
                }
            } else if (i == ep7.l4) {
                gl.e0(this.r, new bm0((byte) 12));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = pqb.p1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(p1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        es1 es1Var = this.f;
        if (es1Var != null && this.y > 0.0f) {
            es1Var.a.z6(canvas);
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

    public final TLObject e(a3c a3cVar) {
        long n;
        ce7 s1 = ce7.s1(this.a);
        vv9 vv9Var = a3cVar.b;
        if (vv9Var != null) {
            n = vv9Var.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = a3cVar.a;
            if (tL_forumTopic == null || !this.c) {
                return null;
            }
            n = fg3.n(tL_forumTopic.from_id);
        }
        return n >= 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        ce7 s1 = ce7.s1(i);
        if (j == pdc.h(i).e()) {
            return sc6.M0(2131748049, null);
        }
        if (j == 2666000) {
            return sc6.M0(2131754237, null);
        }
        if (j >= 0) {
            return cec.r(s1.X1(Long.valueOf(j)));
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
            h1c h1cVar = ce7.s1(this.a).h4;
            long j2 = -this.b;
            g1c g1cVar = this.Q;
            u2c u2cVar = new u2c(this, str, j, bool);
            h1cVar.getClass();
            TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
            tL_messages_getForumTopics.peer = h1cVar.getMessagesController().j1(-j2);
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tL_messages_getForumTopics.q = str;
            tL_messages_getForumTopics.icon_emoji_id = j != 0 ? Long.valueOf(j) : null;
            tL_messages_getForumTopics.closed = bool;
            if (g1cVar != null) {
                tL_messages_getForumTopics.offset_date = g1cVar.a;
                tL_messages_getForumTopics.offset_id = g1cVar.b;
                tL_messages_getForumTopics.offset_topic = g1cVar.c;
            }
            tL_messages_getForumTopics.limit = 50;
            this.O = h1cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new w97((Object) h1cVar, j2, (Object) u2cVar, (byte) 19));
        }
    }

    public final boolean k(a3c a3cVar) {
        if (!h()) {
            return true;
        }
        TLRPC.TL_forumTopic tL_forumTopic = a3cVar.a;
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
            t2c t2cVar = new t2c(this, (byte) 0);
            this.P = t2cVar;
            gl.e3(t2cVar, z ? 350L : 0L);
        }
    }

    public final boolean m(a3c a3cVar) {
        String str;
        vv9 vv9Var = a3cVar.b;
        String str2 = "";
        if (vv9Var != null) {
            String f = f(vv9Var.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(a3cVar);
            if (e instanceof TLRPC.User) {
                str2 = cec.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = a3cVar.a;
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
        z2c z2cVar = this.s;
        if (visibility == 0 || this.y > 0.0f || z2cVar.c.size() <= 0) {
            ArrayList arrayList2 = z2cVar.c;
            String str2 = z2cVar.d;
            e3c e3cVar = z2cVar.e;
            long j = e3cVar.b;
            int i = e3cVar.a;
            String str3 = e3cVar.M;
            boolean z4 = e3cVar.d;
            boolean z5 = TextUtils.equals(str2, str3) && e3cVar.y > 0.0f && !arrayList2.isEmpty();
            z2cVar.d = e3cVar.M;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList2.clear();
            if (z4) {
                f = 0.0f;
                z = z5;
                l = null;
            } else {
                f = 0.0f;
                z = z5;
                l = ce7.s1(i).h4.l(-j);
            }
            if (z4) {
                z2 = z4;
                str = null;
            } else {
                ox0 ox0Var = e3cVar.T;
                ArrayList arrayList4 = e3cVar.U;
                if (e3cVar.g()) {
                    f2 = f;
                    arrayList = (ArrayList) ce7.s1(i).h4.f.f(-j);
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
                            b3c b3cVar = new b3c();
                            b3cVar.a = longValue;
                            arrayList5.add(b3cVar);
                            arrayList = arrayList6;
                        }
                    }
                }
                if (e3cVar.g()) {
                    boolean[] zArr = {false, true};
                    for (int i3 = 0; i3 < 2; i3++) {
                        boolean z6 = zArr[i3];
                        b3c b3cVar2 = new b3c();
                        b3cVar2.b = Boolean.valueOf(z6);
                        arrayList5.add(b3cVar2);
                    }
                }
                if (arrayList5.isEmpty() && e3cVar.h()) {
                    e3cVar.V = 0L;
                    str = null;
                    e3cVar.W = null;
                    e3cVar.l(false);
                } else {
                    str = null;
                }
                ArrayList arrayList7 = new ArrayList(arrayList4);
                arrayList4.clear();
                arrayList4.addAll(arrayList5);
                if (arrayList7.isEmpty() || arrayList5.isEmpty() || e3cVar.a0 <= f2) {
                    z3 = true;
                    ox0Var.f();
                } else {
                    ia iaVar = new ia(arrayList7, arrayList5);
                    z3 = true;
                    zz7.a(iaVar, true).c(ox0Var);
                }
                e3cVar.setTagsShown(arrayList4.isEmpty() ^ z3);
            }
            if (TextUtils.isEmpty(e3cVar.M) && !e3cVar.h()) {
                arrayList2.add(new a3c(e3cVar));
            }
            if (z2) {
                ArrayList arrayList8 = ce7.s1(i).F1().j;
                int size2 = arrayList8.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList8.get(i4);
                    i4++;
                    a3c a3cVar = new a3c(e3cVar);
                    a3cVar.b = (vv9) obj2;
                    if (!TextUtils.isEmpty(e3cVar.M) && !e3cVar.m(a3cVar)) {
                        TLObject e = e3cVar.e(a3cVar);
                        String p = e instanceof TLRPC.User ? cec.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? fd2.K((TLRPC.Chat) e, false) : str;
                        if (p != null && p.toLowerCase().contains(e3cVar.M)) {
                        }
                    }
                    arrayList2.add(a3cVar);
                }
                z2cVar.E(arrayList3, z);
            } else {
                boolean z7 = z;
                HashSet hashSet = new HashSet();
                if (l != null) {
                    int size3 = l.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = l.get(i5);
                        i5++;
                        a3c a3cVar2 = new a3c(e3cVar);
                        a3cVar2.a = (TLRPC.TL_forumTopic) obj3;
                        if (!TextUtils.isEmpty(e3cVar.M) && !e3cVar.m(a3cVar2)) {
                            TLObject e2 = e3cVar.e(a3cVar2);
                            String p2 = e2 instanceof TLRPC.User ? cec.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? fd2.K((TLRPC.Chat) e2, false) : str;
                            if (p2 != null && p2.toLowerCase().contains(e3cVar.M)) {
                            }
                        }
                        if (e3cVar.k(a3cVar2)) {
                            arrayList2.add(a3cVar2);
                            hashSet.add(Long.valueOf(a3cVar2.a()));
                        }
                    }
                }
                if (e3cVar.i()) {
                    ArrayList arrayList9 = e3cVar.N;
                    int size4 = arrayList9.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList9.get(i6);
                        i6++;
                        a3c a3cVar3 = new a3c(e3cVar);
                        a3cVar3.a = (TLRPC.TL_forumTopic) obj4;
                        if (e3cVar.k(a3cVar3) && hashSet.add(Long.valueOf(a3cVar3.a()))) {
                            arrayList2.add(a3cVar3);
                        }
                    }
                }
                z2cVar.E(arrayList3, z7);
            }
            this.r.post(new t2c(this, (byte) 1));
        }
    }

    public final void o() {
        View view;
        View view2 = this.F;
        if (view2 == null || (view = this.G) == null) {
            return;
        }
        l99 l99Var = this.r;
        view2.setAlpha(Utilities.i(l99Var.computeVerticalScrollOffset() / gl.M(16.0f), 1.0f, 0.0f));
        if (this.E != null) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(Utilities.i(((l99Var.computeVerticalScrollRange() - l99Var.computeVerticalScrollOffset()) - l99Var.computeVerticalScrollExtent()) / gl.M(16.0f), 1.0f, 0.0f));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ep7.f(i).a(this, ep7.t5);
        ep7.f(i).a(this, 2);
        ep7.f(i).a(this, ep7.i3);
        ep7.e().a(this, ep7.l4);
        if (g()) {
            h1c h1cVar = ce7.s1(i).h4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = h1cVar.n;
            long j2 = -j;
            if (!h1cVar.getMessagesController().B2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - h1cVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                TL_forum.TL_messages_getForumTopics tL_messages_getForumTopics = new TL_forum.TL_messages_getForumTopics();
                tL_messages_getForumTopics.peer = h1cVar.getMessagesController().j1(j2);
                tL_messages_getForumTopics.limit = 1;
                h1cVar.getConnectionsManager().sendRequest(tL_messages_getForumTopics, new hv2(h1cVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ep7.f(i).n(this, ep7.t5);
        ep7.f(i).n(this, 2);
        ep7.f(i).n(this, ep7.i3);
        ep7.e().n(this, ep7.l4);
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
        WeakHashMap weakHashMap = zjc.a;
        i5d a = sjc.a(this);
        int i5 = a != null ? a.a.f(2).d : 0;
        if (i5 != this.H) {
            this.H = i5;
            l99 l99Var = this.r;
            View view = this.G;
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = gl.M(8.0f) + i5;
                view.getLayoutParams().height = gl.M(64.0f) + i5;
                l99Var.setPadding(0, gl.M(4.0f), 0, gl.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = gl.M(24.0f) + i5;
                l99Var.setPadding(0, gl.M(4.0f), 0, gl.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cv1 cv1Var;
        r7 o7;
        a aVar;
        WeakHashMap weakHashMap = zjc.a;
        i5d a = sjc.a(this);
        int i3 = 0;
        int i4 = a != null ? gl.I0(a, false).c : 0;
        int i5 = this.I;
        ot8 ot8Var = this.h;
        if (i4 != i5) {
            this.I = i4;
            ot8Var.getLayoutParams().width = getPanelWidth();
            ot8Var.setPadding(0, 0, i4, 0);
            ot8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        es1 es1Var = this.f;
        if (es1Var != null && (o7 = (cv1Var = es1Var.a).o7()) != null) {
            View view = (View) o7.getParent();
            aVar = ((e) cv1Var).actionBar;
            i3 = (int) ((aVar.getWidth() - ((o7.getWidth() / 2.0f) + (o7.getX() + view.getX()))) + gl.M(31.0f));
        }
        int max = Math.max(gl.M(200.0f), Math.min(gl.M(288.0f), (size - this.I) - i3));
        if (max != this.J) {
            this.J = max;
            ot8Var.getLayoutParams().width = getPanelWidth();
            ot8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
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
                ofFloat.addUpdateListener(new r2c(this, b));
                this.k0.addListener(new w2c(this, (byte) 1));
                this.k0.setDuration(320L);
                this.k0.setInterpolator(t43.h);
                this.k0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.c0) {
            b = 8;
        }
        setVisibility(b);
        invalidate();
        es1 es1Var = this.f;
        if (es1Var != null) {
            es1Var.a.m1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= gl.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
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
        gl.u1(this.w);
    }
}
