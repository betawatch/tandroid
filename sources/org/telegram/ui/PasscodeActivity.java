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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements ut7 {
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
    public t7 R;
    public boolean S;
    public final y48 T;
    public z48 U;
    public ka6 V;
    public zh4 W;
    public g99 a;
    private int autoLockRow;
    public v30 b;
    public ce9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public oub e;
    public x08 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public tj6 n;
    public TextView r;
    public ImageView s;
    public n73 w;
    public ct4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new y48(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e n0() {
        return !fma.r.isEmpty() ? new PasscodeActivity(2) : new w8(6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03db A[LOOP:0: B:54:0x03d9->B:55:0x03db, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0165  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        c8 c8Var;
        byte b = 16;
        mw5 mw5Var = new mw5(this, b);
        ata ataVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        if (ataVar != null) {
            ataVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(mw5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(mw5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        int i2 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, n0f.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        c58 c58Var = new c58(this, context, frameLayout, b2);
        byte b4 = 2;
        c58Var.setDelegate(new bx0(this, b4));
        this.fragmentView = c58Var;
        c58Var.addView(frameLayout, n0f.l(1.0f, -1, 0));
        n73 n73Var = new n73(context);
        this.w = n73Var;
        n73Var.setVisibility(o0() ? 0 : 8);
        c58Var.addView(this.w, n0f.o(-1, yt7.G3));
        if (b3 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(fg6.M0(2131747332, null));
            frameLayout2.setTag(Integer.valueOf(svb.a7));
            ce9 ce9Var = new ce9(context, null);
            this.c = ce9Var;
            ce9Var.y1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new rs((byte) 10, i2, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, n0f.c(-1.0f, -1));
            ce9 ce9Var2 = this.c;
            v30 v30Var = new v30(this, context, (byte) 9);
            this.b = v30Var;
            ce9Var2.setAdapter(v30Var);
            this.c.setOnItemClickListener(new hk4(this, (byte) 16));
        } else if (b3 == 1 || b3 == 2 || b3 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                qwb.h(svb.d6, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                qwb.l(this.actionBar, 1, svb.G6, null);
                qwb.l(this.actionBar, 3, svb.u8, null);
                this.actionBar.setCastShadows(false);
                s6 x = this.actionBar.x();
                if (b3 == 1) {
                    t7 a = x.a(0, R.drawable.ic_ab_other);
                    this.R = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, fg6.M0(2131747328, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new d58(this, c8Var, z2 ? 1 : 0));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, n0f.c(-1.0f, -1));
            g99 g99Var = new g99(context);
            this.a = g99Var;
            g99Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, yt7.E1, yt7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            g99 g99Var2 = this.a;
            if (!ul.O1()) {
                Point point = ul.q;
                if (point.x < point.y) {
                    i = 0;
                    g99Var2.setVisibility(i);
                    linearLayout.addView(this.a, n0f.r(yt7.E1, yt7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i3 = svb.G6;
                    qwb.X(textView, i3, null);
                    this.d.setTypeface(ul.o());
                    if (b3 != 1) {
                        boolean isEmpty = fma.r.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(fg6.M0(2131751666, null));
                        } else {
                            textView2.setText(fg6.M0(2131751077, null));
                        }
                    } else {
                        this.d.setText(fg6.M0(2131751070, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, n0f.t(-2, -2, 1, 0, 16, 0, 0));
                    oub oubVar = new oub(context);
                    this.e = oubVar;
                    oubVar.setFactory(new sm3(context, b4));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, n0f.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    qwb.X(textView3, svb.Di, null);
                    textView3.setPadding(ul.M(32.0f), 0, ul.M(32.0f), 0);
                    textView3.setGravity((!p0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new os7(context, (byte) 4));
                    textView3.setVisibility(b3 != 2 ? 0 : 8);
                    textView3.setText(fg6.M0(2131750546, null));
                    frameLayout2.addView(textView3, n0f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    ou9.e(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    qwb.X(this.r, svb.D6, null);
                    this.r.setText(fg6.M0(2131747327, null));
                    this.r.setPadding(0, ul.M(12.0f), 0, ul.M(12.0f));
                    ul.V3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    x08 x08Var = new x08(context, null);
                    this.f = x08Var;
                    x08Var.setText(fg6.M0(2131751074, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    qwb.X(this.h, i3, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!fg6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    byte b5 = 6;
                    if (b3 != 1) {
                        this.F = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.F = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    qwb.v(this.h, svb.l6, null);
                    this.h.setCursorSize(ul.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = ul.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new xt0(this, b));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, n0f.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    qwb.s(this.s, svb.H6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i4 = svb.i6;
                    qwb.R(imageView2, svb.f0(getThemedColor(i4), 1, -1), null, qwb.M(i4), getResourceProvider());
                    ul.V3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new vz(this, atomicBoolean, b5));
                    this.s.setOnClickListener(new hy5(this, atomicBoolean, (byte) 16));
                    linearLayout2.addView(this.s, n0f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, n0f.c(-2.0f, -1));
                    frameLayout3.addView(this.f, n0f.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 15));
                    this.h.addTextChangedListener(new e58(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new f58((byte) 0));
                    tj6 tj6Var = new tj6((byte) 2, context, this);
                    this.n = tj6Var;
                    tj6Var.b(4, 10);
                    for (jm2 jm2Var : this.n.f) {
                        jm2Var.setShowSoftInputOnFocusCompat(!o0());
                        jm2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        jm2Var.setTextSize(1, 24.0f);
                        jm2Var.addTextChangedListener(new e58(this, (byte) 1));
                        jm2Var.setOnFocusChangeListener(new vu0(this, jm2Var, (byte) 3));
                    }
                    frameLayout3.addView(this.n, n0f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, n0f.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b3 == 1) {
                        frameLayout2.setTag(Integer.valueOf(svb.d6));
                    }
                    ct4 ct4Var = new ct4(this.resourceProvider, context, false);
                    this.x = ct4Var;
                    ou9.e(ct4Var);
                    frameLayout2.addView(this.x, n0f.d(56, 56.0f, (!fg6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new os7(this, (byte) 5));
                    oac oacVar = new oac(context);
                    oacVar.setTransformType(1);
                    oacVar.setProgress(0.0f);
                    oacVar.setColor(svb.x0(null, svb.O9, false));
                    oacVar.setDrawBackground(false);
                    this.x.setContentDescription(fg6.M0(2131747929, null));
                    this.x.addView(oacVar, n0f.e(56, 56, 17));
                    ct4 ct4Var2 = this.x;
                    ct4Var2.a(ct4Var2);
                    y0();
                }
            }
            i = 8;
            g99Var2.setVisibility(i);
            linearLayout.addView(this.a, n0f.r(yt7.E1, yt7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i32 = svb.G6;
            qwb.X(textView5, i32, null);
            this.d.setTypeface(ul.o());
            if (b3 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, n0f.t(-2, -2, 1, 0, 16, 0, 0));
            oub oubVar2 = new oub(context);
            this.e = oubVar2;
            oubVar2.setFactory(new sm3(context, b4));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, n0f.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            qwb.X(textView32, svb.Di, null);
            textView32.setPadding(ul.M(32.0f), 0, ul.M(32.0f), 0);
            textView32.setGravity((!p0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new os7(context, (byte) 4));
            textView32.setVisibility(b3 != 2 ? 0 : 8);
            textView32.setText(fg6.M0(2131750546, null));
            frameLayout2.addView(textView32, n0f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            ou9.e(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            qwb.X(this.r, svb.D6, null);
            this.r.setText(fg6.M0(2131747327, null));
            this.r.setPadding(0, ul.M(12.0f), 0, ul.M(12.0f));
            ul.V3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            x08 x08Var2 = new x08(context, null);
            this.f = x08Var2;
            x08Var2.setText(fg6.M0(2131751074, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            qwb.X(this.h, i32, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!fg6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b52 = 6;
            if (b3 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            qwb.v(this.h, svb.l6, null);
            this.h.setCursorSize(ul.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = ul.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new xt0(this, b));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, n0f.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            qwb.s(this.s, svb.H6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i42 = svb.i6;
            qwb.R(imageView22, svb.f0(getThemedColor(i42), 1, -1), null, qwb.M(i42), getResourceProvider());
            ul.V3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new vz(this, atomicBoolean2, b52));
            this.s.setOnClickListener(new hy5(this, atomicBoolean2, (byte) 16));
            linearLayout22.addView(this.s, n0f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, n0f.c(-2.0f, -1));
            frameLayout3.addView(this.f, n0f.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 15));
            this.h.addTextChangedListener(new e58(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new f58((byte) 0));
            tj6 tj6Var2 = new tj6((byte) 2, context, this);
            this.n = tj6Var2;
            tj6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, n0f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, n0f.t(-1, -2, 1, 0, 32, 0, 72));
            if (b3 == 1) {
            }
            ct4 ct4Var3 = new ct4(this.resourceProvider, context, false);
            this.x = ct4Var3;
            ou9.e(ct4Var3);
            frameLayout2.addView(this.x, n0f.d(56, 56.0f, (!fg6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new os7(this, (byte) 5));
            oac oacVar2 = new oac(context);
            oacVar2.setTransformType(1);
            oacVar2.setProgress(0.0f);
            oacVar2.setColor(svb.x0(null, svb.O9, false));
            oacVar2.setDrawBackground(false);
            this.x.setContentDescription(fg6.M0(2131747929, null));
            this.x.addView(oacVar2, n0f.e(56, 56, 17));
            ct4 ct4Var22 = this.x;
            ct4Var22.a(ct4Var22);
            y0();
        }
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                v30 v30Var = this.b;
                if (v30Var != null) {
                    v30Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.a7));
        if (this.y != 0) {
            arrayList.add(new swb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
        }
        arrayList.add(new swb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G8));
        arrayList.add(new swb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.E8));
        arrayList.add(new swb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.F8));
        arrayList.add(new swb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.D6));
        arrayList.add(new swb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
        arrayList.add(new swb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
        arrayList.add(new swb(this.c, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.M6));
        arrayList.add(new swb(this.c, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.N6));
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

    public final void m0(Runnable runnable) {
        if (!q0()) {
            runnable.run();
            return;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            tj6 tj6Var = this.n;
            jm2[] jm2VarArr = tj6Var.f;
            if (i >= jm2VarArr.length) {
                tj6Var.postDelayed(new b58(this, runnable, b), (jm2VarArr.length * 75) + 350);
                return;
            } else {
                jm2 jm2Var = jm2VarArr[i];
                jm2Var.postDelayed(new a58(jm2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    public final boolean o0() {
        if (!q0() || this.y == 0 || ul.Q1()) {
            return false;
        }
        Point point = ul.q;
        return point.x < point.y && !ul.C1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        jm2[] jm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        g99 g99Var = this.a;
        if (g99Var != null) {
            if (!ul.O1()) {
                Point point = ul.q;
                if (point.x < point.y) {
                    i = 0;
                    g99Var.setVisibility(i);
                }
            }
            i = 8;
            g99Var.setVisibility(i);
        }
        tj6 tj6Var = this.n;
        if (tj6Var == null || (jm2VarArr = tj6Var.f) == null) {
            return;
        }
        for (jm2 jm2Var : jm2VarArr) {
            jm2Var.setShowSoftInputOnFocusCompat(!o0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y != 0) {
            return true;
        }
        yt7.e().b(this, yt7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            yt7.e().n(this, yt7.p0);
        }
        ul.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ul.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        v30 v30Var = this.b;
        if (v30Var != null) {
            v30Var.f();
        }
        if (this.y != 0 && !o0()) {
            ul.f3(new y48(this, (byte) 6), 200L);
        }
        ul.X2(getParentActivity(), this.classGuid);
        if (o0()) {
            ul.v1(this.fragmentView);
            ul.Y2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                qwb.l(editTextBoldCursor, 30, svb.l6, null);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.y == 0) {
            return;
        }
        x0();
    }

    public final boolean p0() {
        byte b = this.y;
        return (b == 1 && this.E) || ((b == 2 || b == 3) && fma.q == 1);
    }

    public final boolean q0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && fma.q == 0);
    }

    public final /* synthetic */ void r0(ww7 ww7Var, int i) {
        int value = ww7Var.getValue();
        if (value == 0) {
            fma.x = 0;
        } else if (value == 1) {
            fma.x = 60;
        } else if (value == 2) {
            fma.x = yt7.W4;
        } else if (value == 3) {
            fma.x = 3600;
        } else if (value == 4) {
            fma.x = 18000;
        }
        this.b.g(i);
        uic.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fg6.M0(2131751391, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131751390, null);
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.j(fg6.M0(2131751389, null), new sq6(this, (byte) 28));
                wdVar.show();
                qwb.X((TextView) wdVar.f(-1), svb.q7, null);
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
                    String M02 = fg6.M0(2131753785, null);
                    wd wdVar2 = alertDialog$Builder2.a;
                    wdVar2.S = M02;
                    ww7 ww7Var = new ww7(getParentActivity(), null);
                    ww7Var.setMinValue(0);
                    ww7Var.setMaxValue(4);
                    int i2 = fma.x;
                    if (i2 == 0) {
                        ww7Var.setValue(0);
                    } else if (i2 == 60) {
                        ww7Var.setValue(1);
                    } else if (i2 == 300) {
                        ww7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ww7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ww7Var.setValue(4);
                    }
                    ww7Var.setFormatter(new ts7((byte) 23));
                    alertDialog$Builder2.n(ww7Var);
                    alertDialog$Builder2.g(fg6.M0(2131751312, null), new qf((Object) this, (Object) ww7Var, i, (byte) 12));
                    showDialog(wdVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                fma.C = !fma.C;
                uic.h(this.currentAccount).u(false);
                ((osb) view).setChecked(fma.C);
                return;
            }
            if (i == this.O) {
                fma.z = !fma.z;
                uic.h(this.currentAccount).u(false);
                ((osb) view).setChecked(fma.z);
                yt7.e().k(yt7.p0, Boolean.FALSE);
                if (fma.z) {
                    return;
                }
                xj.r0(this, null, fg6.M0(2131745517, null), null);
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
                uic.h(this.currentAccount).u(false);
                ((osb) view).setChecked(D.V());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                ua uaVar = new ua(b, view, U);
                s75 s75Var = D2.c;
                if (s75Var == null) {
                    uaVar.a(Boolean.FALSE);
                } else {
                    s75.i.execute(new n71((Object) s75Var, s75Var.l(), z2, (Object) new cm3(uaVar, (byte) 13), (byte) 1));
                }
            }
        }
    }

    public final void t0() {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.fragmentView.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (q0()) {
            for (jm2 jm2Var : this.n.f) {
                jm2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        ul.C3(q0() ? 10.0f : 4.0f, q0() ? this.n : this.f, new y48(this, (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0() {
        if (p0() && this.h.getText().length() == 0) {
            t0();
            return;
        }
        String code = q0() ? this.n.getCode() : this.h.getText().toString();
        byte b = this.y;
        Object[] objArr = 0;
        if (b == 1) {
            if (!this.G.equals(code)) {
                ul.T3(this.r, true);
                for (jm2 jm2Var : this.n.f) {
                    jm2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new y48(this, (byte) 0));
                return;
            }
            boolean isEmpty = fma.r.isEmpty();
            try {
                fma.v = new byte[16];
                Utilities.b.nextBytes(fma.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(fma.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(fma.v, 0, bArr, bytes.length + 16, 16);
                fma.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                if4.g(e, true);
            }
            fma.z = true;
            fma.q = this.E ? 1 : 0;
            fma.x();
            this.h.clearFocus();
            ul.v1(this.h);
            for (jm2 jm2Var2 : this.n.f) {
                jm2Var2.clearFocus();
                ul.v1(jm2Var2);
            }
            this.w.setEditText(null);
            m0(new z48(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = fma.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), fg6.a0("TooManyTries", null, 2131743632, fg6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (jm2 jm2Var3 : this.n.f) {
                    jm2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            if (!fma.g(code)) {
                fma.r();
                this.h.setText("");
                for (jm2 jm2Var4 : this.n.f) {
                    jm2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            fma.u = 0;
            fma.x();
            this.h.clearFocus();
            ul.v1(this.h);
            for (jm2 jm2Var5 : this.n.f) {
                jm2Var5.clearFocus();
                ul.v1(jm2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                m0(new y48(this, (byte) 1));
            } else {
                m0(new y48(this, (byte) 2));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return this.y == 0;
    }

    public final void v0() {
        if ((this.E && this.h.getText().length() == 0) || (!this.E && this.n.getCode().length() != 4)) {
            t0();
            return;
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        this.d.setText(fg6.M0(2131751773, null));
        this.e.setText(ul.U2(fg6.M0(2131747331, null)));
        this.G = q0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (jm2 jm2Var : this.n.f) {
            jm2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        if (z) {
            ul.v1(this.fragmentView);
            ul.Y2(getParentActivity(), this.classGuid);
        } else {
            ul.B2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : ul.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? n63.f : lv3.e);
        duration.addUpdateListener(new ud6(this, (byte) 7));
        duration.addListener(new oi4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (o0()) {
                return;
            }
            ul.G3(this.n.f[0]);
            return;
        }
        if (p0()) {
            this.h.requestFocus();
            ul.G3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = fg6.M0(2131751069, null);
        } else if (b == 3) {
            charSequence = fg6.M0(2131742786, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = fg6.M0(!this.E ? 2131751665 : 2131751664, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(fg6.M0(2131751069, null), z, false);
        } else if (b == 3) {
            this.e.setText(fg6.M0(2131742786, null));
        } else if (!this.F) {
            this.e.a(fg6.M0(this.E ? 2131751664 : 2131751665, null), z, false);
        }
        if (q0()) {
            ul.V3(this.n, true, 1.0f, true, z);
            ul.V3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            ul.V3(this.n, false, 1.0f, true, z);
            ul.V3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            z48 z48Var = new z48(this, z, b2);
            this.U = z48Var;
            ul.f3(z48Var, 3000L);
        } else {
            this.x.e(false, z);
        }
        w0(o0(), z);
        x0();
    }

    public final void z0() {
        this.J = -1;
        this.K = -1;
        this.fingerprintRow = -1;
        this.L = -1;
        this.M = -1;
        this.H = true;
        this.Q = 3;
        this.changePasscodeRow = 2;
        try {
            if (new jk0(new ik0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = ul.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            if4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().n4.x0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (s75.i(org.telegram.messenger.a.b)) {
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
