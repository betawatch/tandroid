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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements ap7 {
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
    public final j08 T;
    public k08 U;
    public z66 V;
    public pf4 W;
    public m49 a;
    private int autoLockRow;
    public s20 b;
    public l99 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public mpb e;
    public hw7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public gg6 n;
    public TextView r;
    public ImageView s;
    public t53 w;
    public wq4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new j08(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e l0() {
        return !kha.r.isEmpty() ? new PasscodeActivity(2) : new u8(6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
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
        ym5 ym5Var = new ym5(this, (byte) 17);
        vna vnaVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        if (vnaVar != null) {
            vnaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(ym5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(ym5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        int i2 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, que.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        m08 m08Var = new m08(this, context, frameLayout, b2);
        byte b4 = 2;
        m08Var.setDelegate(new yv0(this, b4));
        this.fragmentView = m08Var;
        m08Var.addView(frameLayout, que.l(1.0f, -1, 0));
        t53 t53Var = new t53(context);
        this.w = t53Var;
        t53Var.setVisibility(m0() ? 0 : 8);
        m08Var.addView(this.w, que.o(-1, 230));
        if (b3 != 0) {
            byte b5 = 3;
            if (b3 == 1 || b3 == 2 || b3 == 3) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    nrb.h(pqb.d6, null, aVar);
                    this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                    nrb.l(this.actionBar, 1, pqb.G6, null);
                    nrb.l(this.actionBar, 3, pqb.u8, null);
                    this.actionBar.setCastShadows(false);
                    r6 u = this.actionBar.u();
                    if (b3 == 1) {
                        r7 a = u.a(0, R.drawable.ic_ab_other);
                        this.R = a;
                        a8Var = a.e(1, R.drawable.msg_permissions, sc6.M0(2131747372, null));
                    } else {
                        a8Var = null;
                    }
                    this.actionBar.setActionBarMenuOnItemClick(new n08(this, a8Var, z2 ? 1 : 0));
                }
                FrameLayout frameLayout3 = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, que.c(-1.0f, -1));
                m49 m49Var = new m49(context);
                this.a = m49Var;
                m49Var.setFocusable(false);
                this.a.f(R.raw.tsv_setup_intro, ep7.E1, ep7.E1, null);
                this.a.setAutoRepeat(false);
                this.a.d();
                m49 m49Var2 = this.a;
                if (gl.N1()) {
                    b = 16;
                } else {
                    Point point = gl.q;
                    b = 16;
                    if (point.x < point.y) {
                        i = 0;
                        m49Var2.setVisibility(i);
                        linearLayout.addView(this.a, que.r(ep7.E1, ep7.E1, 1));
                        TextView textView = new TextView(context);
                        this.d = textView;
                        int i3 = pqb.G6;
                        nrb.X(textView, i3, null);
                        this.d.setTypeface(gl.o());
                        if (b3 != 1) {
                            boolean isEmpty = kha.r.isEmpty();
                            TextView textView2 = this.d;
                            if (isEmpty) {
                                textView2.setText(sc6.M0(2131751665, null));
                            } else {
                                textView2.setText(sc6.M0(2131751076, null));
                            }
                        } else {
                            this.d.setText(sc6.M0(2131751069, null));
                        }
                        this.d.setTextSize(1, 18.0f);
                        this.d.setGravity(1);
                        linearLayout.addView(this.d, que.t(-2, -2, 1, 0, 16, 0, 0));
                        mpb mpbVar = new mpb(context);
                        this.e = mpbVar;
                        mpbVar.setFactory(new zk3(context, b4));
                        this.e.setInAnimation(context, R.anim.alpha_in);
                        this.e.setOutAnimation(context, R.anim.alpha_out);
                        linearLayout.addView(this.e, que.t(-2, -2, 1, 20, 8, 20, 0));
                        TextView textView3 = new TextView(context);
                        textView3.setTextSize(1, 14.0f);
                        nrb.X(textView3, pqb.Fi, null);
                        textView3.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                        textView3.setGravity((!n0() ? 3 : 1) | 16);
                        textView3.setOnClickListener(new ls7(context, b5));
                        textView3.setVisibility(b3 != 2 ? 0 : 8);
                        textView3.setText(sc6.M0(2131750545, null));
                        frameLayout2.addView(textView3, que.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                        uq9.c(textView3);
                        TextView textView4 = new TextView(context);
                        this.r = textView4;
                        textView4.setTextSize(1, 14.0f);
                        nrb.X(this.r, pqb.D6, null);
                        this.r.setText(sc6.M0(2131747371, null));
                        this.r.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                        gl.U3(this.r, false, 1.0f, true, false);
                        frameLayout2.addView(this.r, que.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                        hw7 hw7Var = new hw7(context, null);
                        this.f = hw7Var;
                        hw7Var.setText(sc6.M0(2131751073, null));
                        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                        this.h = editTextBoldCursor;
                        editTextBoldCursor.setInputType(524417);
                        this.h.setTextSize(1, 18.0f);
                        nrb.X(this.h, i3, null);
                        this.h.setBackground(null);
                        this.h.setMaxLines(1);
                        this.h.setLines(1);
                        this.h.setGravity(!sc6.a0 ? 5 : 3);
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
                        nrb.v(this.h, pqb.l6, null);
                        this.h.setCursorSize(gl.M(20.0f));
                        this.h.setCursorWidth(1.5f);
                        int M = gl.M(16.0f);
                        this.h.setPadding(M, M, M, M);
                        byte b7 = b;
                        this.h.setOnFocusChangeListener(new ts0(this, b7));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(b7);
                        linearLayout2.addView(this.h, que.l(1.0f, 0, -2));
                        ImageView imageView = new ImageView(context);
                        this.s = imageView;
                        imageView.setImageResource(R.drawable.msg_message);
                        nrb.s(this.s, pqb.H6, null, PorterDuff.Mode.SRC_ATOP);
                        ImageView imageView2 = this.s;
                        int i4 = pqb.i6;
                        nrb.R(imageView2, pqb.f0(getThemedColor(i4), 1, -1), null, nrb.M(i4), getResourceProvider());
                        gl.U3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        this.h.addTextChangedListener(new qy(this, atomicBoolean, b6));
                        this.s.setOnClickListener(new vw5(this, atomicBoolean, (byte) 15));
                        linearLayout2.addView(this.s, que.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                        this.f.addView(linearLayout2, que.c(-2.0f, -1));
                        frameLayout3.addView(this.f, que.t(-1, -2, 1, 32, 0, 32, 0));
                        this.h.setOnEditorActionListener(new j(this, (byte) 16));
                        this.h.addTextChangedListener(new o08(this, (byte) 0));
                        this.h.setCustomSelectionActionModeCallback(new p08((byte) 0));
                        gg6 gg6Var = new gg6((byte) 2, context, this);
                        this.n = gg6Var;
                        byte b8 = 4;
                        gg6Var.b(4, 10);
                        for (xk2 xk2Var : this.n.f) {
                            xk2Var.setShowSoftInputOnFocusCompat(!m0());
                            xk2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            xk2Var.setTextSize(1, 24.0f);
                            xk2Var.addTextChangedListener(new o08(this, (byte) 1));
                            xk2Var.setOnFocusChangeListener(new rt0(this, xk2Var, (byte) 3));
                        }
                        frameLayout3.addView(this.n, que.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                        linearLayout.addView(frameLayout3, que.t(-1, -2, 1, 0, 32, 0, 72));
                        if (b3 == 1) {
                            frameLayout2.setTag(Integer.valueOf(pqb.d6));
                        }
                        wq4 wq4Var = new wq4(this.resourceProvider, context, false);
                        this.x = wq4Var;
                        uq9.c(wq4Var);
                        frameLayout2.addView(this.x, que.d(56, 56.0f, (sc6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                        this.x.setOnClickListener(new ls7(this, b8));
                        n5c n5cVar = new n5c(context);
                        n5cVar.setTransformType(1);
                        n5cVar.setProgress(0.0f);
                        n5cVar.setColor(pqb.w0(null, pqb.O9, false));
                        n5cVar.setDrawBackground(false);
                        this.x.setContentDescription(sc6.M0(2131747973, null));
                        this.x.addView(n5cVar, que.e(56, 56, 17));
                        wq4 wq4Var2 = this.x;
                        wq4Var2.a(wq4Var2);
                        x0();
                    }
                }
                i = 8;
                m49Var2.setVisibility(i);
                linearLayout.addView(this.a, que.r(ep7.E1, ep7.E1, 1));
                TextView textView5 = new TextView(context);
                this.d = textView5;
                int i32 = pqb.G6;
                nrb.X(textView5, i32, null);
                this.d.setTypeface(gl.o());
                if (b3 != 1) {
                }
                this.d.setTextSize(1, 18.0f);
                this.d.setGravity(1);
                linearLayout.addView(this.d, que.t(-2, -2, 1, 0, 16, 0, 0));
                mpb mpbVar2 = new mpb(context);
                this.e = mpbVar2;
                mpbVar2.setFactory(new zk3(context, b4));
                this.e.setInAnimation(context, R.anim.alpha_in);
                this.e.setOutAnimation(context, R.anim.alpha_out);
                linearLayout.addView(this.e, que.t(-2, -2, 1, 20, 8, 20, 0));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 14.0f);
                nrb.X(textView32, pqb.Fi, null);
                textView32.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                textView32.setGravity((!n0() ? 3 : 1) | 16);
                textView32.setOnClickListener(new ls7(context, b5));
                textView32.setVisibility(b3 != 2 ? 0 : 8);
                textView32.setText(sc6.M0(2131750545, null));
                frameLayout2.addView(textView32, que.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                uq9.c(textView32);
                TextView textView42 = new TextView(context);
                this.r = textView42;
                textView42.setTextSize(1, 14.0f);
                nrb.X(this.r, pqb.D6, null);
                this.r.setText(sc6.M0(2131747371, null));
                this.r.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                gl.U3(this.r, false, 1.0f, true, false);
                frameLayout2.addView(this.r, que.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                hw7 hw7Var2 = new hw7(context, null);
                this.f = hw7Var2;
                hw7Var2.setText(sc6.M0(2131751073, null));
                EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
                this.h = editTextBoldCursor2;
                editTextBoldCursor2.setInputType(524417);
                this.h.setTextSize(1, 18.0f);
                nrb.X(this.h, i32, null);
                this.h.setBackground(null);
                this.h.setMaxLines(1);
                this.h.setLines(1);
                this.h.setGravity(!sc6.a0 ? 5 : 3);
                this.h.setSingleLine(true);
                byte b62 = 6;
                if (b3 != 1) {
                }
                this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.h.setTypeface(Typeface.DEFAULT);
                nrb.v(this.h, pqb.l6, null);
                this.h.setCursorSize(gl.M(20.0f));
                this.h.setCursorWidth(1.5f);
                int M2 = gl.M(16.0f);
                this.h.setPadding(M2, M2, M2, M2);
                byte b72 = b;
                this.h.setOnFocusChangeListener(new ts0(this, b72));
                LinearLayout linearLayout22 = new LinearLayout(context);
                linearLayout22.setOrientation(0);
                linearLayout22.setGravity(b72);
                linearLayout22.addView(this.h, que.l(1.0f, 0, -2));
                ImageView imageView3 = new ImageView(context);
                this.s = imageView3;
                imageView3.setImageResource(R.drawable.msg_message);
                nrb.s(this.s, pqb.H6, null, PorterDuff.Mode.SRC_ATOP);
                ImageView imageView22 = this.s;
                int i42 = pqb.i6;
                nrb.R(imageView22, pqb.f0(getThemedColor(i42), 1, -1), null, nrb.M(i42), getResourceProvider());
                gl.U3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                this.h.addTextChangedListener(new qy(this, atomicBoolean2, b62));
                this.s.setOnClickListener(new vw5(this, atomicBoolean2, (byte) 15));
                linearLayout22.addView(this.s, que.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                this.f.addView(linearLayout22, que.c(-2.0f, -1));
                frameLayout3.addView(this.f, que.t(-1, -2, 1, 32, 0, 32, 0));
                this.h.setOnEditorActionListener(new j(this, (byte) 16));
                this.h.addTextChangedListener(new o08(this, (byte) 0));
                this.h.setCustomSelectionActionModeCallback(new p08((byte) 0));
                gg6 gg6Var2 = new gg6((byte) 2, context, this);
                this.n = gg6Var2;
                byte b82 = 4;
                gg6Var2.b(4, 10);
                while (r11 < r10) {
                }
                frameLayout3.addView(this.n, que.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                linearLayout.addView(frameLayout3, que.t(-1, -2, 1, 0, 32, 0, 72));
                if (b3 == 1) {
                }
                wq4 wq4Var3 = new wq4(this.resourceProvider, context, false);
                this.x = wq4Var3;
                uq9.c(wq4Var3);
                frameLayout2.addView(this.x, que.d(56, 56.0f, (sc6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.x.setOnClickListener(new ls7(this, b82));
                n5c n5cVar2 = new n5c(context);
                n5cVar2.setTransformType(1);
                n5cVar2.setProgress(0.0f);
                n5cVar2.setColor(pqb.w0(null, pqb.O9, false));
                n5cVar2.setDrawBackground(false);
                this.x.setContentDescription(sc6.M0(2131747973, null));
                this.x.addView(n5cVar2, que.e(56, 56, 17));
                wq4 wq4Var22 = this.x;
                wq4Var22.a(wq4Var22);
                x0();
            }
        } else {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(sc6.M0(2131747376, null));
            frameLayout2.setTag(Integer.valueOf(pqb.a7));
            l99 l99Var = new l99(context, null);
            this.c = l99Var;
            l99Var.u1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new zr((byte) 10, i2, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, que.c(-1.0f, -1));
            l99 l99Var2 = this.c;
            s20 s20Var = new s20(this, context, (byte) 9);
            this.b = s20Var;
            l99Var2.setAdapter(s20Var);
            this.c.setOnItemClickListener(new wh4(this, (byte) 16));
        }
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.n0) {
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
    public final l99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        if (this.y != 0) {
            arrayList.add(new prb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s8));
        }
        arrayList.add(new prb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G8));
        arrayList.add(new prb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.E8));
        arrayList.add(new prb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.F8));
        arrayList.add(new prb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D6));
        arrayList.add(new prb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
        arrayList.add(new prb(this.c, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.M6));
        arrayList.add(new prb(this.c, 0, new Class[]{lnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.N6));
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

    public final void k0(Runnable runnable) {
        if (!o0()) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            gg6 gg6Var = this.n;
            xk2[] xk2VarArr = gg6Var.f;
            if (i >= xk2VarArr.length) {
                gg6Var.postDelayed(new an7(this, runnable, (byte) 20), (xk2VarArr.length * 75) + 350);
                return;
            } else {
                xk2 xk2Var = xk2VarArr[i];
                xk2Var.postDelayed(new l08(xk2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    public final boolean m0() {
        if (!o0() || this.y == 0 || gl.P1()) {
            return false;
        }
        Point point = gl.q;
        return point.x < point.y && !gl.B1();
    }

    public final boolean n0() {
        byte b = this.y;
        return (b == 1 && this.E) || ((b == 2 || b == 3) && kha.q == 1);
    }

    public final boolean o0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && kha.q == 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        xk2[] xk2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        u0(m0(), false);
        m49 m49Var = this.a;
        if (m49Var != null) {
            if (!gl.N1()) {
                Point point = gl.q;
                if (point.x < point.y) {
                    i = 0;
                    m49Var.setVisibility(i);
                }
            }
            i = 8;
            m49Var.setVisibility(i);
        }
        gg6 gg6Var = this.n;
        if (gg6Var == null || (xk2VarArr = gg6Var.f) == null) {
            return;
        }
        for (xk2 xk2Var : xk2VarArr) {
            xk2Var.setShowSoftInputOnFocusCompat(!m0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0();
        if (this.y != 0) {
            return true;
        }
        ep7.e().b(this, ep7.n0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            ep7.e().n(this, ep7.n0);
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gl.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.b;
        if (s20Var != null) {
            s20Var.f();
        }
        if (this.y != 0 && !m0()) {
            gl.e3(new j08(this, (byte) 6), 200L);
        }
        gl.W2(getParentActivity(), this.classGuid);
        if (m0()) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                nrb.l(editTextBoldCursor, 30, pqb.l6, null);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.y == 0) {
            return;
        }
        w0();
    }

    public final /* synthetic */ void p0(cs7 cs7Var, int i) {
        int value = cs7Var.getValue();
        if (value == 0) {
            kha.x = 0;
        } else if (value == 1) {
            kha.x = 60;
        } else if (value == 2) {
            kha.x = ep7.W4;
        } else if (value == 3) {
            kha.x = 3600;
        } else if (value == 4) {
            kha.x = 18000;
        }
        this.b.g(i);
        pdc.h(this.currentAccount).u(false);
    }

    public final void q0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = sc6.M0(2131751390, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131751389, null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.j(sc6.M0(2131751388, null), new gn6(this, (byte) 29));
                hdVar.show();
                nrb.X((TextView) hdVar.c(-1), pqb.q7, null);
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
                    String M02 = sc6.M0(2131753785, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    cs7 cs7Var = new cs7(getParentActivity(), null);
                    cs7Var.setMinValue(0);
                    cs7Var.setMaxValue(4);
                    int i2 = kha.x;
                    if (i2 == 0) {
                        cs7Var.setValue(0);
                    } else if (i2 == 60) {
                        cs7Var.setValue(1);
                    } else if (i2 == 300) {
                        cs7Var.setValue(2);
                    } else if (i2 == 3600) {
                        cs7Var.setValue(3);
                    } else if (i2 == 18000) {
                        cs7Var.setValue(4);
                    }
                    cs7Var.setFormatter(new gw7((byte) 9));
                    alertDialog$Builder2.n(cs7Var);
                    alertDialog$Builder2.g(sc6.M0(2131751311, null), new af((Object) this, (Object) cs7Var, i, (byte) 12));
                    showDialog(hdVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                kha.C = !kha.C;
                pdc.h(this.currentAccount).u(false);
                ((lnb) view).setChecked(kha.C);
                return;
            }
            if (i == this.O) {
                kha.z = !kha.z;
                pdc.h(this.currentAccount).u(false);
                ((lnb) view).setChecked(kha.z);
                ep7.e().k(ep7.n0, Boolean.FALSE);
                if (kha.z) {
                    return;
                }
                ij.r0(this, null, sc6.M0(2131745564, null), null);
                return;
            }
            if (i == this.K) {
                org.telegram.ui.Wallet.c C = org.telegram.ui.Wallet.c.C(this.currentAccount);
                boolean z = !C.S();
                if (C.m != z) {
                    C.m = z;
                    try {
                        org.telegram.ui.Wallet.c.B().getSharedPreferences("gram_wallet", 0).edit().putBoolean("passcode", C.m).apply();
                    } catch (Exception e) {
                        org.telegram.ui.Wallet.c.n("failed to save prefs", e);
                    }
                }
                pdc.h(this.currentAccount).u(false);
                ((lnb) view).setChecked(C.S());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c C2 = org.telegram.ui.Wallet.c.C(this.currentAccount);
                boolean R = C2.R();
                boolean z2 = !R;
                ra raVar = new ra(b, view, R);
                h45 h45Var = C2.c;
                if (h45Var == null) {
                    raVar.a(Boolean.FALSE);
                } else {
                    h45.i.execute(new k61((Object) h45Var, h45Var.l(), z2, (Object) new ik3(raVar, (byte) 13), (byte) 1));
                }
            }
        }
    }

    public final void r0() {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (o0()) {
            for (xk2 xk2Var : this.n.f) {
                xk2Var.A(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        gl.B3(o0() ? 10.0f : 4.0f, o0() ? this.n : this.f, new j08(this, (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        if (n0() && this.h.getText().length() == 0) {
            r0();
            return;
        }
        String code = o0() ? this.n.getCode() : this.h.getText().toString();
        byte b = this.y;
        Object[] objArr = 0;
        if (b == 1) {
            if (!this.G.equals(code)) {
                gl.S3(this.r, true);
                for (xk2 xk2Var : this.n.f) {
                    xk2Var.setText("");
                }
                if (o0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                r0();
                this.n.removeCallbacks(this.T);
                this.n.post(new j08(this, (byte) 0));
                return;
            }
            boolean isEmpty = kha.r.isEmpty();
            try {
                kha.v = new byte[16];
                Utilities.b.nextBytes(kha.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(kha.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(kha.v, 0, bArr, bytes.length + 16, 16);
                kha.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                yc4.g(e, true);
            }
            kha.z = true;
            kha.q = this.E ? 1 : 0;
            kha.x();
            this.h.clearFocus();
            gl.u1(this.h);
            for (xk2 xk2Var2 : this.n.f) {
                xk2Var2.clearFocus();
                gl.u1(xk2Var2);
            }
            this.w.setEditText(null);
            k0(new k08(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = kha.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), sc6.a0("TooManyTries", null, 2131743682, sc6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (xk2 xk2Var3 : this.n.f) {
                    xk2Var3.setText("");
                }
                this.h.setText("");
                if (o0()) {
                    this.n.f[0].requestFocus();
                }
                r0();
                return;
            }
            if (!kha.g(code)) {
                kha.r();
                this.h.setText("");
                for (xk2 xk2Var4 : this.n.f) {
                    xk2Var4.setText("");
                }
                if (o0()) {
                    this.n.f[0].requestFocus();
                }
                r0();
                return;
            }
            kha.u = 0;
            kha.x();
            this.h.clearFocus();
            gl.u1(this.h);
            for (xk2 xk2Var5 : this.n.f) {
                xk2Var5.clearFocus();
                gl.u1(xk2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                k0(new j08(this, (byte) 1));
            } else {
                k0(new j08(this, (byte) 2));
            }
        }
    }

    public final void t0() {
        if ((this.E && this.h.getText().length() == 0) || (!this.E && this.n.getCode().length() != 4)) {
            r0();
            return;
        }
        r7 r7Var = this.R;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        this.d.setText(sc6.M0(2131751772, null));
        this.e.setText(gl.T2(sc6.M0(2131747375, null)));
        this.G = o0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (xk2 xk2Var : this.n.f) {
            xk2Var.setText("");
        }
        w0();
        this.F = true;
    }

    public final void u0(boolean z, boolean z2) {
        if (z) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
        } else {
            gl.A2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? (byte) 0 : (byte) 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : gl.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? t43.f : nt3.e);
        duration.addUpdateListener(new i08(this, r0));
        duration.addListener(new dg4((byte) 18, this, z));
        duration.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    public final void w0() {
        if (o0()) {
            this.n.f[0].requestFocus();
            if (m0()) {
                return;
            }
            gl.F3(this.n.f[0]);
            return;
        }
        if (n0()) {
            this.h.requestFocus();
            gl.F3(this.h);
        }
    }

    public final void x0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = sc6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = sc6.M0(2131742836, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = sc6.M0(!this.E ? 2131751664 : 2131751663, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(sc6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(sc6.M0(2131742836, null));
        } else if (!this.F) {
            this.e.a(sc6.M0(this.E ? 2131751663 : 2131751664, null), z, false);
        }
        if (o0()) {
            gl.U3(this.n, true, 1.0f, true, z);
            gl.U3(this.f, false, 1.0f, true, z);
        } else if (n0()) {
            gl.U3(this.n, false, 1.0f, true, z);
            gl.U3(this.f, true, 1.0f, true, z);
        }
        if (n0()) {
            k08 k08Var = new k08(this, z, b2);
            this.U = k08Var;
            gl.e3(k08Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        u0(m0(), z);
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
                Typeface typeface = gl.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            yc4.g(th, true);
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
            if (h45.i(org.telegram.messenger.a.b)) {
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
