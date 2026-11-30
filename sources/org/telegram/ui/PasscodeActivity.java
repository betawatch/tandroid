package org.telegram.ui;

import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements hq7 {
    public boolean E;
    public boolean F;
    public String G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public r7 R;
    public boolean S;
    public final q18 T;
    public r18 U;
    public d86 V;
    public vf4 W;
    public s59 a;
    private int autoLockRow;
    public s20 b;
    public ra9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public uqb e;
    public nx7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public lh6 n;
    public TextView r;
    public ImageView s;
    public v53 w;
    public br4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new q18(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e m0() {
        return !qia.r.isEmpty() ? new PasscodeActivity(2) : new u8(6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.I6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03e0 A[LOOP:0: B:54:0x03de->B:55:0x03e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0169  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        byte b;
        int i;
        a8 a8Var;
        co5 co5Var = new co5(this, (byte) 17);
        cpa cpaVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        if (cpaVar != null) {
            cpaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(co5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(co5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        int i2 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, rwe.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        t18 t18Var = new t18(this, context, frameLayout, b2);
        byte b4 = 2;
        t18Var.setDelegate(new yv0(this, b4));
        this.fragmentView = t18Var;
        t18Var.addView(frameLayout, rwe.l(1.0f, -1, 0));
        v53 v53Var = new v53(context);
        this.w = v53Var;
        v53Var.setVisibility(n0() ? 0 : 8);
        t18Var.addView(this.w, rwe.o(-1, lq7.F3));
        if (b3 != 0) {
            byte b5 = 3;
            if (b3 == 1 || b3 == 2 || b3 == 3) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    vsb.h(xrb.d6, null, aVar);
                    this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                    vsb.l(this.actionBar, 1, xrb.G6, null);
                    vsb.l(this.actionBar, 3, xrb.u8, null);
                    this.actionBar.setCastShadows(false);
                    r6 t = this.actionBar.t();
                    if (b3 == 1) {
                        r7 a = t.a(0, R.drawable.ic_ab_other);
                        this.R = a;
                        a8Var = a.e(1, R.drawable.msg_permissions, xd6.M0(2131747372, null));
                    } else {
                        a8Var = null;
                    }
                    this.actionBar.setActionBarMenuOnItemClick(new u18(this, a8Var, z2 ? 1 : 0));
                }
                FrameLayout frameLayout3 = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, rwe.c(-1.0f, -1));
                s59 s59Var = new s59(context);
                this.a = s59Var;
                s59Var.setFocusable(false);
                this.a.f(R.raw.tsv_setup_intro, lq7.E1, lq7.E1, null);
                this.a.setAutoRepeat(false);
                this.a.d();
                s59 s59Var2 = this.a;
                if (hl.N1()) {
                    b = 16;
                } else {
                    Point point = hl.q;
                    b = 16;
                    if (point.x < point.y) {
                        i = 0;
                        s59Var2.setVisibility(i);
                        linearLayout.addView(this.a, rwe.r(lq7.E1, lq7.E1, 1));
                        TextView textView = new TextView(context);
                        this.d = textView;
                        int i3 = xrb.G6;
                        vsb.X(textView, i3, null);
                        this.d.setTypeface(hl.o());
                        if (b3 != 1) {
                            boolean isEmpty = qia.r.isEmpty();
                            TextView textView2 = this.d;
                            if (isEmpty) {
                                textView2.setText(xd6.M0(2131751665, null));
                            } else {
                                textView2.setText(xd6.M0(2131751076, null));
                            }
                        } else {
                            this.d.setText(xd6.M0(2131751069, null));
                        }
                        this.d.setTextSize(1, 18.0f);
                        this.d.setGravity(1);
                        linearLayout.addView(this.d, rwe.t(-2, -2, 1, 0, 16, 0, 0));
                        uqb uqbVar = new uqb(context);
                        this.e = uqbVar;
                        uqbVar.setFactory(new bl3(context, b4));
                        this.e.setInAnimation(context, R.anim.alpha_in);
                        this.e.setOutAnimation(context, R.anim.alpha_out);
                        linearLayout.addView(this.e, rwe.t(-2, -2, 1, 20, 8, 20, 0));
                        TextView textView3 = new TextView(context);
                        textView3.setTextSize(1, 14.0f);
                        vsb.X(textView3, xrb.Fi, null);
                        textView3.setPadding(hl.M(32.0f), 0, hl.M(32.0f), 0);
                        textView3.setGravity((!o0() ? 3 : 1) | 16);
                        textView3.setOnClickListener(new tt7(context, b5));
                        textView3.setVisibility(b3 != 2 ? 0 : 8);
                        textView3.setText(xd6.M0(2131750545, null));
                        frameLayout2.addView(textView3, rwe.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                        er9.c(textView3);
                        TextView textView4 = new TextView(context);
                        this.r = textView4;
                        textView4.setTextSize(1, 14.0f);
                        vsb.X(this.r, xrb.D6, null);
                        this.r.setText(xd6.M0(2131747371, null));
                        this.r.setPadding(0, hl.M(12.0f), 0, hl.M(12.0f));
                        hl.U3(this.r, false, 1.0f, true, false);
                        frameLayout2.addView(this.r, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                        nx7 nx7Var = new nx7(context, null);
                        this.f = nx7Var;
                        nx7Var.setText(xd6.M0(2131751073, null));
                        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                        this.h = editTextBoldCursor;
                        editTextBoldCursor.setInputType(524417);
                        this.h.setTextSize(1, 18.0f);
                        vsb.X(this.h, i3, null);
                        this.h.setBackground(null);
                        this.h.setMaxLines(1);
                        this.h.setLines(1);
                        this.h.setGravity(!xd6.a0 ? 5 : 3);
                        this.h.setSingleLine(true);
                        byte b6 = 6;
                        if (b3 != 1) {
                            this.F = false;
                            this.h.setImeOptions(5);
                        } else {
                            this.F = true;
                            this.h.setImeOptions(6);
                        }
                        this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        this.h.setTypeface(Typeface.DEFAULT);
                        vsb.v(this.h, xrb.l6, null);
                        this.h.setCursorSize(hl.M(20.0f));
                        this.h.setCursorWidth(1.5f);
                        int M = hl.M(16.0f);
                        this.h.setPadding(M, M, M, M);
                        byte b7 = b;
                        this.h.setOnFocusChangeListener(new ts0(this, b7));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(b7);
                        linearLayout2.addView(this.h, rwe.l(1.0f, 0, -2));
                        ImageView imageView = new ImageView(context);
                        this.s = imageView;
                        imageView.setImageResource(R.drawable.msg_message);
                        vsb.s(this.s, xrb.H6, null, PorterDuff.Mode.SRC_ATOP);
                        ImageView imageView2 = this.s;
                        int i4 = xrb.i6;
                        vsb.R(imageView2, xrb.f0(getThemedColor(i4), 1, -1), null, vsb.M(i4), getResourceProvider());
                        hl.U3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        this.h.addTextChangedListener(new qy(this, atomicBoolean, b6));
                        this.s.setOnClickListener(new yx5(this, atomicBoolean, (byte) 15));
                        linearLayout2.addView(this.s, rwe.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                        this.f.addView(linearLayout2, rwe.c(-2.0f, -1));
                        frameLayout3.addView(this.f, rwe.t(-1, -2, 1, 32, 0, 32, 0));
                        this.h.setOnEditorActionListener(new j(this, (byte) 16));
                        this.h.addTextChangedListener(new v18(this, (byte) 0));
                        this.h.setCustomSelectionActionModeCallback(new w18((byte) 0));
                        lh6 lh6Var = new lh6((byte) 2, context, this);
                        this.n = lh6Var;
                        byte b8 = 4;
                        lh6Var.b(4, 10);
                        for (yk2 yk2Var : this.n.f) {
                            yk2Var.setShowSoftInputOnFocusCompat(!n0());
                            yk2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            yk2Var.setTextSize(1, 24.0f);
                            yk2Var.addTextChangedListener(new v18(this, (byte) 1));
                            yk2Var.setOnFocusChangeListener(new rt0(this, yk2Var, (byte) 3));
                        }
                        frameLayout3.addView(this.n, rwe.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                        linearLayout.addView(frameLayout3, rwe.t(-1, -2, 1, 0, 32, 0, 72));
                        if (b3 == 1) {
                            frameLayout2.setTag(Integer.valueOf(xrb.d6));
                        }
                        br4 br4Var = new br4(this.resourceProvider, context, false);
                        this.x = br4Var;
                        er9.c(br4Var);
                        frameLayout2.addView(this.x, rwe.d(56, 56.0f, (xd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                        this.x.setOnClickListener(new tt7(this, b8));
                        u6c u6cVar = new u6c(context);
                        u6cVar.setTransformType(1);
                        u6cVar.setProgress(0.0f);
                        u6cVar.setColor(xrb.w0(null, xrb.O9, false));
                        u6cVar.setDrawBackground(false);
                        this.x.setContentDescription(xd6.M0(2131747973, null));
                        this.x.addView(u6cVar, rwe.e(56, 56, 17));
                        br4 br4Var2 = this.x;
                        br4Var2.a(br4Var2);
                        x0();
                    }
                }
                i = 8;
                s59Var2.setVisibility(i);
                linearLayout.addView(this.a, rwe.r(lq7.E1, lq7.E1, 1));
                TextView textView5 = new TextView(context);
                this.d = textView5;
                int i32 = xrb.G6;
                vsb.X(textView5, i32, null);
                this.d.setTypeface(hl.o());
                if (b3 != 1) {
                }
                this.d.setTextSize(1, 18.0f);
                this.d.setGravity(1);
                linearLayout.addView(this.d, rwe.t(-2, -2, 1, 0, 16, 0, 0));
                uqb uqbVar2 = new uqb(context);
                this.e = uqbVar2;
                uqbVar2.setFactory(new bl3(context, b4));
                this.e.setInAnimation(context, R.anim.alpha_in);
                this.e.setOutAnimation(context, R.anim.alpha_out);
                linearLayout.addView(this.e, rwe.t(-2, -2, 1, 20, 8, 20, 0));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 14.0f);
                vsb.X(textView32, xrb.Fi, null);
                textView32.setPadding(hl.M(32.0f), 0, hl.M(32.0f), 0);
                textView32.setGravity((!o0() ? 3 : 1) | 16);
                textView32.setOnClickListener(new tt7(context, b5));
                textView32.setVisibility(b3 != 2 ? 0 : 8);
                textView32.setText(xd6.M0(2131750545, null));
                frameLayout2.addView(textView32, rwe.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                er9.c(textView32);
                TextView textView42 = new TextView(context);
                this.r = textView42;
                textView42.setTextSize(1, 14.0f);
                vsb.X(this.r, xrb.D6, null);
                this.r.setText(xd6.M0(2131747371, null));
                this.r.setPadding(0, hl.M(12.0f), 0, hl.M(12.0f));
                hl.U3(this.r, false, 1.0f, true, false);
                frameLayout2.addView(this.r, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                nx7 nx7Var2 = new nx7(context, null);
                this.f = nx7Var2;
                nx7Var2.setText(xd6.M0(2131751073, null));
                EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
                this.h = editTextBoldCursor2;
                editTextBoldCursor2.setInputType(524417);
                this.h.setTextSize(1, 18.0f);
                vsb.X(this.h, i32, null);
                this.h.setBackground(null);
                this.h.setMaxLines(1);
                this.h.setLines(1);
                this.h.setGravity(!xd6.a0 ? 5 : 3);
                this.h.setSingleLine(true);
                byte b62 = 6;
                if (b3 != 1) {
                }
                this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.h.setTypeface(Typeface.DEFAULT);
                vsb.v(this.h, xrb.l6, null);
                this.h.setCursorSize(hl.M(20.0f));
                this.h.setCursorWidth(1.5f);
                int M2 = hl.M(16.0f);
                this.h.setPadding(M2, M2, M2, M2);
                byte b72 = b;
                this.h.setOnFocusChangeListener(new ts0(this, b72));
                LinearLayout linearLayout22 = new LinearLayout(context);
                linearLayout22.setOrientation(0);
                linearLayout22.setGravity(b72);
                linearLayout22.addView(this.h, rwe.l(1.0f, 0, -2));
                ImageView imageView3 = new ImageView(context);
                this.s = imageView3;
                imageView3.setImageResource(R.drawable.msg_message);
                vsb.s(this.s, xrb.H6, null, PorterDuff.Mode.SRC_ATOP);
                ImageView imageView22 = this.s;
                int i42 = xrb.i6;
                vsb.R(imageView22, xrb.f0(getThemedColor(i42), 1, -1), null, vsb.M(i42), getResourceProvider());
                hl.U3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                this.h.addTextChangedListener(new qy(this, atomicBoolean2, b62));
                this.s.setOnClickListener(new yx5(this, atomicBoolean2, (byte) 15));
                linearLayout22.addView(this.s, rwe.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                this.f.addView(linearLayout22, rwe.c(-2.0f, -1));
                frameLayout3.addView(this.f, rwe.t(-1, -2, 1, 32, 0, 32, 0));
                this.h.setOnEditorActionListener(new j(this, (byte) 16));
                this.h.addTextChangedListener(new v18(this, (byte) 0));
                this.h.setCustomSelectionActionModeCallback(new w18((byte) 0));
                lh6 lh6Var2 = new lh6((byte) 2, context, this);
                this.n = lh6Var2;
                byte b82 = 4;
                lh6Var2.b(4, 10);
                while (r11 < r10) {
                }
                frameLayout3.addView(this.n, rwe.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                linearLayout.addView(frameLayout3, rwe.t(-1, -2, 1, 0, 32, 0, 72));
                if (b3 == 1) {
                }
                br4 br4Var3 = new br4(this.resourceProvider, context, false);
                this.x = br4Var3;
                er9.c(br4Var3);
                frameLayout2.addView(this.x, rwe.d(56, 56.0f, (xd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.x.setOnClickListener(new tt7(this, b82));
                u6c u6cVar2 = new u6c(context);
                u6cVar2.setTransformType(1);
                u6cVar2.setProgress(0.0f);
                u6cVar2.setColor(xrb.w0(null, xrb.O9, false));
                u6cVar2.setDrawBackground(false);
                this.x.setContentDescription(xd6.M0(2131747973, null));
                this.x.addView(u6cVar2, rwe.e(56, 56, 17));
                br4 br4Var22 = this.x;
                br4Var22.a(br4Var22);
                x0();
            }
        } else {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(xd6.M0(2131747376, null));
            frameLayout2.setTag(Integer.valueOf(xrb.a7));
            ra9 ra9Var = new ra9(context, null);
            this.c = ra9Var;
            ra9Var.u1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new zr((byte) 10, i2, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, rwe.c(-1.0f, -1));
            ra9 ra9Var2 = this.c;
            s20 s20Var = new s20(this, context, (byte) 9);
            this.b = s20Var;
            ra9Var2.setAdapter(s20Var);
            this.c.setOnItemClickListener(new di4(this, (byte) 16));
        }
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                y0();
                s20 s20Var = this.b;
                if (s20Var != null) {
                    s20Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.a7));
        if (this.y != 0) {
            arrayList.add(new xsb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
        }
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G8));
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.E8));
        arrayList.add(new xsb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.F8));
        arrayList.add(new xsb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.D6));
        arrayList.add(new xsb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
        arrayList.add(new xsb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l6));
        arrayList.add(new xsb(this.c, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.c, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return this.y != 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return this.y == 0;
    }

    public final void l0(Runnable runnable) {
        if (!p0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            lh6 lh6Var = this.n;
            yk2[] yk2VarArr = lh6Var.f;
            if (i >= yk2VarArr.length) {
                lh6Var.postDelayed(new co7(this, runnable, (byte) 21), (yk2VarArr.length * 75) + 350);
                return;
            } else {
                yk2 yk2Var = yk2VarArr[i];
                yk2Var.postDelayed(new s18(yk2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    public final boolean n0() {
        if (!p0() || this.y == 0 || hl.P1()) {
            return false;
        }
        Point point = hl.q;
        return point.x < point.y && !hl.B1();
    }

    public final boolean o0() {
        byte b = this.y;
        return (b == 1 && this.E) || ((b == 2 || b == 3) && qia.q == 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        yk2[] yk2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        v0(n0(), false);
        s59 s59Var = this.a;
        if (s59Var != null) {
            if (!hl.N1()) {
                Point point = hl.q;
                if (point.x < point.y) {
                    i = 0;
                    s59Var.setVisibility(i);
                }
            }
            i = 8;
            s59Var.setVisibility(i);
        }
        lh6 lh6Var = this.n;
        if (lh6Var == null || (yk2VarArr = lh6Var.f) == null) {
            return;
        }
        for (yk2 yk2Var : yk2VarArr) {
            yk2Var.setShowSoftInputOnFocusCompat(!n0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0();
        if (this.y != 0) {
            return true;
        }
        lq7.e().b(this, lq7.n0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            lq7.e().n(this, lq7.n0);
        }
        hl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hl.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.b;
        if (s20Var != null) {
            s20Var.f();
        }
        if (this.y != 0 && !n0()) {
            hl.e3(new q18(this, (byte) 6), 200L);
        }
        hl.W2(getParentActivity(), this.classGuid);
        if (n0()) {
            hl.u1(this.fragmentView);
            hl.X2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                vsb.l(editTextBoldCursor, 30, xrb.l6, null);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.y == 0) {
            return;
        }
        w0();
    }

    public final boolean p0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && qia.q == 0);
    }

    public final /* synthetic */ void q0(kt7 kt7Var, int i) {
        int value = kt7Var.getValue();
        if (value == 0) {
            qia.x = 0;
        } else if (value == 1) {
            qia.x = 60;
        } else if (value == 2) {
            qia.x = lq7.W4;
        } else if (value == 3) {
            qia.x = 3600;
        } else if (value == 4) {
            qia.x = 18000;
        }
        this.b.g(i);
        wec.h(this.currentAccount).u(false);
    }

    public final void r0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xd6.M0(2131751390, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131751389, null);
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.j(xd6.M0(2131751388, null), new fp6(this, (byte) 28));
                idVar.show();
                vsb.X((TextView) idVar.c(-1), xrb.q7, null);
                return;
            }
            if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
                return;
            }
            byte b = 3;
            if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = xd6.M0(2131753785, null);
                    id idVar2 = alertDialog$Builder2.a;
                    idVar2.S = M02;
                    kt7 kt7Var = new kt7(getParentActivity(), null);
                    kt7Var.setMinValue(0);
                    kt7Var.setMaxValue(4);
                    int i2 = qia.x;
                    if (i2 == 0) {
                        kt7Var.setValue(0);
                    } else if (i2 == 60) {
                        kt7Var.setValue(1);
                    } else if (i2 == 300) {
                        kt7Var.setValue(2);
                    } else if (i2 == 3600) {
                        kt7Var.setValue(3);
                    } else if (i2 == 18000) {
                        kt7Var.setValue(4);
                    }
                    kt7Var.setFormatter(new xr7((byte) 19));
                    alertDialog$Builder2.n(kt7Var);
                    alertDialog$Builder2.g(xd6.M0(2131751311, null), new bf((Object) this, (Object) kt7Var, i, (byte) 12));
                    showDialog(idVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                qia.C = !qia.C;
                wec.h(this.currentAccount).u(false);
                ((tob) view).setChecked(qia.C);
                return;
            }
            if (i == this.O) {
                qia.z = !qia.z;
                wec.h(this.currentAccount).u(false);
                ((tob) view).setChecked(qia.z);
                lq7.e().k(lq7.n0, Boolean.FALSE);
                if (qia.z) {
                    return;
                }
                jj.r0(this, null, xd6.M0(2131745564, null), null);
                return;
            }
            if (i == this.K) {
                org.telegram.ui.Wallet.c D = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean z = !D.V();
                if (D.m != z) {
                    D.m = z;
                    try {
                        org.telegram.ui.Wallet.c.C().getSharedPreferences("gram_wallet", 0).edit().putBoolean("passcode", D.m).apply();
                    } catch (Exception e) {
                        org.telegram.ui.Wallet.c.n("failed to save prefs", e);
                    }
                }
                wec.h(this.currentAccount).u(false);
                ((tob) view).setChecked(D.V());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                sa saVar = new sa(b, view, U);
                l55 l55Var = D2.c;
                if (l55Var == null) {
                    saVar.a(Boolean.FALSE);
                } else {
                    l55.i.execute(new k61((Object) l55Var, l55Var.l(), z2, (Object) new lk3(saVar, (byte) 13), (byte) 1));
                }
            }
        }
    }

    public final void s0() {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (p0()) {
            for (yk2 yk2Var : this.n.f) {
                yk2Var.A(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        hl.B3(p0() ? 10.0f : 4.0f, p0() ? this.n : this.f, new q18(this, (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        if (o0() && this.h.getText().length() == 0) {
            s0();
            return;
        }
        String code = p0() ? this.n.getCode() : this.h.getText().toString();
        byte b = this.y;
        Object[] objArr = 0;
        if (b == 1) {
            if (!this.G.equals(code)) {
                hl.S3(this.r, true);
                for (yk2 yk2Var : this.n.f) {
                    yk2Var.setText("");
                }
                if (p0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                s0();
                this.n.removeCallbacks(this.T);
                this.n.post(new q18(this, (byte) 0));
                return;
            }
            boolean isEmpty = qia.r.isEmpty();
            try {
                qia.v = new byte[16];
                Utilities.b.nextBytes(qia.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(qia.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(qia.v, 0, bArr, bytes.length + 16, 16);
                qia.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                ed4.g(e, true);
            }
            qia.z = true;
            qia.q = this.E ? 1 : 0;
            qia.x();
            this.h.clearFocus();
            hl.u1(this.h);
            for (yk2 yk2Var2 : this.n.f) {
                yk2Var2.clearFocus();
                hl.u1(yk2Var2);
            }
            this.w.setEditText(null);
            l0(new r18(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = qia.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), xd6.a0("TooManyTries", null, 2131743682, xd6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (yk2 yk2Var3 : this.n.f) {
                    yk2Var3.setText("");
                }
                this.h.setText("");
                if (p0()) {
                    this.n.f[0].requestFocus();
                }
                s0();
                return;
            }
            if (!qia.g(code)) {
                qia.r();
                this.h.setText("");
                for (yk2 yk2Var4 : this.n.f) {
                    yk2Var4.setText("");
                }
                if (p0()) {
                    this.n.f[0].requestFocus();
                }
                s0();
                return;
            }
            qia.u = 0;
            qia.x();
            this.h.clearFocus();
            hl.u1(this.h);
            for (yk2 yk2Var5 : this.n.f) {
                yk2Var5.clearFocus();
                hl.u1(yk2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                l0(new q18(this, (byte) 1));
            } else {
                l0(new q18(this, (byte) 2));
            }
        }
    }

    public final void u0() {
        if ((this.E && this.h.getText().length() == 0) || (!this.E && this.n.getCode().length() != 4)) {
            s0();
            return;
        }
        r7 r7Var = this.R;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        this.d.setText(xd6.M0(2131751772, null));
        this.e.setText(hl.T2(xd6.M0(2131747375, null)));
        this.G = p0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (yk2 yk2Var : this.n.f) {
            yk2Var.setText("");
        }
        w0();
        this.F = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    public final void v0(boolean z, boolean z2) {
        if (z) {
            hl.u1(this.fragmentView);
            hl.X2(getParentActivity(), this.classGuid);
        } else {
            hl.A2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? (byte) 0 : (byte) 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : hl.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? v43.f : rt3.e);
        duration.addUpdateListener(new p18(this, r0));
        duration.addListener(new jg4((byte) 18, this, z));
        duration.start();
    }

    public final void w0() {
        if (p0()) {
            this.n.f[0].requestFocus();
            if (n0()) {
                return;
            }
            hl.F3(this.n.f[0]);
            return;
        }
        if (o0()) {
            this.h.requestFocus();
            hl.F3(this.h);
        }
    }

    public final void x0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = xd6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = xd6.M0(2131742836, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = xd6.M0(!this.E ? 2131751664 : 2131751663, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(xd6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(xd6.M0(2131742836, null));
        } else if (!this.F) {
            this.e.a(xd6.M0(this.E ? 2131751663 : 2131751664, null), z, false);
        }
        if (p0()) {
            hl.U3(this.n, true, 1.0f, true, z);
            hl.U3(this.f, false, 1.0f, true, z);
        } else if (o0()) {
            hl.U3(this.n, false, 1.0f, true, z);
            hl.U3(this.f, true, 1.0f, true, z);
        }
        if (o0()) {
            r18 r18Var = new r18(this, z, b2);
            this.U = r18Var;
            hl.e3(r18Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        v0(n0(), z);
        w0();
    }

    public final void y0() {
        this.J = -1;
        this.K = -1;
        this.fingerprintRow = -1;
        this.L = -1;
        this.M = -1;
        this.H = true;
        this.Q = 3;
        this.changePasscodeRow = 2;
        try {
            if (new fj0(new ej0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = hl.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            ed4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().l4.v0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (l55.i(org.telegram.messenger.a.b)) {
                int i4 = this.Q;
                this.Q = i4 + 1;
                this.L = i4;
            }
            int i5 = this.Q;
            this.Q = i5 + 1;
            this.M = i5;
        }
        int i6 = this.Q;
        this.N = i6;
        this.O = i6 + 1;
        this.P = i6 + 2;
        this.Q = i6 + 4;
        this.disablePasscodeRow = i6 + 3;
    }
}
