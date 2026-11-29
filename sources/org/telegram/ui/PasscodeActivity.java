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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements kp7 {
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
    public final u08 T;
    public v08 U;
    public u76 V;
    public vf4 W;
    public t49 a;
    private int autoLockRow;
    public s30 b;
    public u99 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public xpb e;
    public qw7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public bh6 n;
    public TextView r;
    public ImageView s;
    public r63 w;
    public br4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new u08(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e n0() {
        return !rha.r.isEmpty() ? new PasscodeActivity(2) : new u8(6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03d7 A[LOOP:0: B:54:0x03d5->B:55:0x03d7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0165  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        a8 a8Var;
        tn5 tn5Var = new tn5(this, (byte) 17);
        eoa eoaVar = this.simpleActionBar;
        byte b = 0;
        boolean z = false;
        boolean z2 = false;
        if (eoaVar != null) {
            eoaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(tn5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(tn5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b2 = this.y;
        int i2 = 1;
        if (b2 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, dve.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        x08 x08Var = new x08(this, context, frameLayout, b);
        byte b3 = 2;
        x08Var.setDelegate(new xw0(this, b3));
        this.fragmentView = x08Var;
        x08Var.addView(frameLayout, dve.l(1.0f, -1, 0));
        r63 r63Var = new r63(context);
        this.w = r63Var;
        r63Var.setVisibility(o0() ? 0 : 8);
        x08Var.addView(this.w, dve.o(-1, op7.F3));
        if (b2 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(nd6.M0(2131747352, null));
            frameLayout2.setTag(Integer.valueOf(brb.a7));
            u99 u99Var = new u99(context, null);
            this.c = u99Var;
            u99Var.t1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new zs((byte) 10, i2, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, dve.c(-1.0f, -1));
            u99 u99Var2 = this.c;
            s30 s30Var = new s30(this, context, (byte) 9);
            this.b = s30Var;
            u99Var2.setAdapter(s30Var);
            this.c.setOnItemClickListener(new mh4(this, (byte) 17));
        } else if (b2 == 1 || b2 == 2 || b2 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                asb.h(brb.d6, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                asb.l(this.actionBar, 1, brb.G6, null);
                asb.l(this.actionBar, 3, brb.u8, null);
                this.actionBar.setCastShadows(false);
                r6 u = this.actionBar.u();
                if (b2 == 1) {
                    r7 a = u.a(0, R.drawable.ic_ab_other);
                    this.R = a;
                    a8Var = a.e(1, R.drawable.msg_permissions, nd6.M0(2131747348, null));
                } else {
                    a8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new y08(this, a8Var, z2 ? 1 : 0));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, dve.c(-1.0f, -1));
            t49 t49Var = new t49(context);
            this.a = t49Var;
            t49Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, op7.E1, op7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            t49 t49Var2 = this.a;
            if (!hm.M1()) {
                Point point = hm.q;
                if (point.x < point.y) {
                    i = 0;
                    t49Var2.setVisibility(i);
                    linearLayout.addView(this.a, dve.r(op7.E1, op7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i3 = brb.G6;
                    asb.X(textView, i3, null);
                    this.d.setTypeface(hm.o());
                    if (b2 != 1) {
                        boolean isEmpty = rha.r.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(nd6.M0(2131751641, null));
                        } else {
                            textView2.setText(nd6.M0(2131751052, null));
                        }
                    } else {
                        this.d.setText(nd6.M0(2131751045, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, dve.t(-2, -2, 1, 0, 16, 0, 0));
                    xpb xpbVar = new xpb(context);
                    this.e = xpbVar;
                    xpbVar.setFactory(new wl3(context, b3));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, dve.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    asb.X(textView3, brb.Fi, null);
                    textView3.setPadding(hm.L(32.0f), 0, hm.L(32.0f), 0);
                    textView3.setGravity((!p0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new b97(context, (byte) 5));
                    textView3.setVisibility(b2 != 2 ? 0 : 8);
                    textView3.setText(nd6.M0(2131750521, null));
                    frameLayout2.addView(textView3, dve.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    gq9.c(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    asb.X(this.r, brb.D6, null);
                    this.r.setText(nd6.M0(2131747347, null));
                    this.r.setPadding(0, hm.L(12.0f), 0, hm.L(12.0f));
                    hm.T3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    qw7 qw7Var = new qw7(context, null);
                    this.f = qw7Var;
                    qw7Var.setText(nd6.M0(2131751049, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    asb.X(this.h, i3, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!nd6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    byte b4 = 6;
                    if (b2 != 1) {
                        this.F = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.F = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    asb.v(this.h, brb.l6, null);
                    this.h.setCursorSize(hm.L(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int L = hm.L(16.0f);
                    this.h.setPadding(L, L, L, L);
                    this.h.setOnFocusChangeListener(new ut0(this, (byte) 16));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, dve.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    asb.s(this.s, brb.H6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i4 = brb.i6;
                    asb.R(imageView2, brb.f0(getThemedColor(i4), 1, -1), null, asb.M(i4), getResourceProvider());
                    hm.T3(this.s, (b2 == 1 || this.F) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new qz(this, atomicBoolean, b4));
                    this.s.setOnClickListener(new qx5(this, atomicBoolean, (byte) 14));
                    linearLayout2.addView(this.s, dve.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, dve.c(-2.0f, -1));
                    frameLayout3.addView(this.f, dve.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new j(this, (byte) 17));
                    this.h.addTextChangedListener(new z08(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new a18((byte) 0));
                    bh6 bh6Var = new bh6((byte) 2, context, this);
                    this.n = bh6Var;
                    bh6Var.b(4, 10);
                    for (vl2 vl2Var : this.n.f) {
                        vl2Var.setShowSoftInputOnFocusCompat(!o0());
                        vl2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        vl2Var.setTextSize(1, 24.0f);
                        vl2Var.addTextChangedListener(new z08(this, (byte) 1));
                        vl2Var.setOnFocusChangeListener(new ru0(this, vl2Var, (byte) 3));
                    }
                    frameLayout3.addView(this.n, dve.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, dve.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b2 == 1) {
                        frameLayout2.setTag(Integer.valueOf(brb.d6));
                    }
                    br4 br4Var = new br4(this.resourceProvider, context, false);
                    this.x = br4Var;
                    gq9.c(br4Var);
                    frameLayout2.addView(this.x, dve.d(56, 56.0f, (nd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new b97(this, b4));
                    x5c x5cVar = new x5c(context);
                    x5cVar.setTransformType(1);
                    x5cVar.setProgress(0.0f);
                    x5cVar.setColor(brb.w0(null, brb.O9, false));
                    x5cVar.setDrawBackground(false);
                    this.x.setContentDescription(nd6.M0(2131747949, null));
                    this.x.addView(x5cVar, dve.e(56, 56, 17));
                    br4 br4Var2 = this.x;
                    br4Var2.a(br4Var2);
                    y0();
                }
            }
            i = 8;
            t49Var2.setVisibility(i);
            linearLayout.addView(this.a, dve.r(op7.E1, op7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i32 = brb.G6;
            asb.X(textView5, i32, null);
            this.d.setTypeface(hm.o());
            if (b2 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, dve.t(-2, -2, 1, 0, 16, 0, 0));
            xpb xpbVar2 = new xpb(context);
            this.e = xpbVar2;
            xpbVar2.setFactory(new wl3(context, b3));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, dve.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            asb.X(textView32, brb.Fi, null);
            textView32.setPadding(hm.L(32.0f), 0, hm.L(32.0f), 0);
            textView32.setGravity((!p0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new b97(context, (byte) 5));
            textView32.setVisibility(b2 != 2 ? 0 : 8);
            textView32.setText(nd6.M0(2131750521, null));
            frameLayout2.addView(textView32, dve.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            gq9.c(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            asb.X(this.r, brb.D6, null);
            this.r.setText(nd6.M0(2131747347, null));
            this.r.setPadding(0, hm.L(12.0f), 0, hm.L(12.0f));
            hm.T3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            qw7 qw7Var2 = new qw7(context, null);
            this.f = qw7Var2;
            qw7Var2.setText(nd6.M0(2131751049, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            asb.X(this.h, i32, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!nd6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b42 = 6;
            if (b2 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            asb.v(this.h, brb.l6, null);
            this.h.setCursorSize(hm.L(20.0f));
            this.h.setCursorWidth(1.5f);
            int L2 = hm.L(16.0f);
            this.h.setPadding(L2, L2, L2, L2);
            this.h.setOnFocusChangeListener(new ut0(this, (byte) 16));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, dve.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            asb.s(this.s, brb.H6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i42 = brb.i6;
            asb.R(imageView22, brb.f0(getThemedColor(i42), 1, -1), null, asb.M(i42), getResourceProvider());
            hm.T3(this.s, (b2 == 1 || this.F) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new qz(this, atomicBoolean2, b42));
            this.s.setOnClickListener(new qx5(this, atomicBoolean2, (byte) 14));
            linearLayout22.addView(this.s, dve.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, dve.c(-2.0f, -1));
            frameLayout3.addView(this.f, dve.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new j(this, (byte) 17));
            this.h.addTextChangedListener(new z08(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new a18((byte) 0));
            bh6 bh6Var2 = new bh6((byte) 2, context, this);
            this.n = bh6Var2;
            bh6Var2.b(4, 10);
            while (r11 < r10) {
            }
            frameLayout3.addView(this.n, dve.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, dve.t(-1, -2, 1, 0, 32, 0, 72));
            if (b2 == 1) {
            }
            br4 br4Var3 = new br4(this.resourceProvider, context, false);
            this.x = br4Var3;
            gq9.c(br4Var3);
            frameLayout2.addView(this.x, dve.d(56, 56.0f, (nd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new b97(this, b42));
            x5c x5cVar2 = new x5c(context);
            x5cVar2.setTransformType(1);
            x5cVar2.setProgress(0.0f);
            x5cVar2.setColor(brb.w0(null, brb.O9, false));
            x5cVar2.setDrawBackground(false);
            this.x.setContentDescription(nd6.M0(2131747949, null));
            this.x.addView(x5cVar2, dve.e(56, 56, 17));
            br4 br4Var22 = this.x;
            br4Var22.a(br4Var22);
            y0();
        }
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                s30 s30Var = this.b;
                if (s30Var != null) {
                    s30Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.a7));
        if (this.y != 0) {
            arrayList.add(new csb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
        }
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G8));
        arrayList.add(new csb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.E8));
        arrayList.add(new csb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.F8));
        arrayList.add(new csb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.D6));
        arrayList.add(new csb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
        arrayList.add(new csb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l6));
        arrayList.add(new csb(this.c, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        arrayList.add(new csb(this.c, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.N6));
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
        int i = 0;
        while (true) {
            bh6 bh6Var = this.n;
            vl2[] vl2VarArr = bh6Var.f;
            if (i >= vl2VarArr.length) {
                bh6Var.postDelayed(new vn7(this, runnable, (byte) 17), (vl2VarArr.length * 75) + 350);
                return;
            } else {
                vl2 vl2Var = vl2VarArr[i];
                vl2Var.postDelayed(new w08(vl2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    public final boolean o0() {
        if (!q0() || this.y == 0 || hm.O1()) {
            return false;
        }
        Point point = hm.q;
        return point.x < point.y && !hm.A1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        vl2[] vl2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        t49 t49Var = this.a;
        if (t49Var != null) {
            if (!hm.M1()) {
                Point point = hm.q;
                if (point.x < point.y) {
                    i = 0;
                    t49Var.setVisibility(i);
                }
            }
            i = 8;
            t49Var.setVisibility(i);
        }
        bh6 bh6Var = this.n;
        if (bh6Var == null || (vl2VarArr = bh6Var.f) == null) {
            return;
        }
        for (vl2 vl2Var : vl2VarArr) {
            vl2Var.setShowSoftInputOnFocusCompat(!o0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y != 0) {
            return true;
        }
        op7.e().b(this, op7.n0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            op7.e().n(this, op7.n0);
        }
        hm.y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hm.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s30 s30Var = this.b;
        if (s30Var != null) {
            s30Var.f();
        }
        if (this.y != 0 && !o0()) {
            hm.d3(new u08(this, (byte) 6), 200L);
        }
        hm.V2(getParentActivity(), this.classGuid);
        if (o0()) {
            hm.t1(this.fragmentView);
            hm.W2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                asb.l(editTextBoldCursor, 30, brb.l6, null);
            }
        } catch (Exception e) {
            fd4.g(e, true);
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
        return (b == 1 && this.E) || ((b == 2 || b == 3) && rha.q == 1);
    }

    public final boolean q0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && rha.q == 0);
    }

    public final /* synthetic */ void r0(ns7 ns7Var, int i) {
        int value = ns7Var.getValue();
        if (value == 0) {
            rha.x = 0;
        } else if (value == 1) {
            rha.x = 60;
        } else if (value == 2) {
            rha.x = op7.W4;
        } else if (value == 3) {
            rha.x = 3600;
        } else if (value == 4) {
            rha.x = 18000;
        }
        this.b.g(i);
        aec.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            byte b = 1;
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = nd6.M0(2131751366, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131751365, null);
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.j(nd6.M0(2131751364, null), new ez7(this, b));
                ieVar.show();
                asb.X((TextView) ieVar.c(-1), brb.q7, null);
                return;
            }
            if (i == this.changePasscodeRow) {
                presentFragment(new PasscodeActivity(1));
                return;
            }
            byte b2 = 3;
            if (i == this.autoLockRow) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                    String M02 = nd6.M0(2131753761, null);
                    ie ieVar2 = alertDialog$Builder2.a;
                    ieVar2.S = M02;
                    ns7 ns7Var = new ns7(getParentActivity(), null);
                    ns7Var.setMinValue(0);
                    ns7Var.setMaxValue(4);
                    int i2 = rha.x;
                    if (i2 == 0) {
                        ns7Var.setValue(0);
                    } else if (i2 == 60) {
                        ns7Var.setValue(1);
                    } else if (i2 == 300) {
                        ns7Var.setValue(2);
                    } else if (i2 == 3600) {
                        ns7Var.setValue(3);
                    } else if (i2 == 18000) {
                        ns7Var.setValue(4);
                    }
                    ns7Var.setFormatter(new pw7((byte) 14));
                    alertDialog$Builder2.n(ns7Var);
                    alertDialog$Builder2.g(nd6.M0(2131751287, null), new cg((Object) this, (Object) ns7Var, i, (byte) 12));
                    showDialog(ieVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                rha.C = !rha.C;
                aec.h(this.currentAccount).u(false);
                ((xnb) view).setChecked(rha.C);
                return;
            }
            if (i == this.O) {
                rha.z = !rha.z;
                aec.h(this.currentAccount).u(false);
                ((xnb) view).setChecked(rha.z);
                op7.e().k(op7.n0, Boolean.FALSE);
                if (rha.z) {
                    return;
                }
                jk.r0(this, null, nd6.M0(2131745540, null), null);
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
                aec.h(this.currentAccount).u(false);
                ((xnb) view).setChecked(C.S());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c C2 = org.telegram.ui.Wallet.c.C(this.currentAccount);
                boolean R = C2.R();
                boolean z2 = !R;
                sa saVar = new sa(b2, view, R);
                d55 d55Var = C2.c;
                if (d55Var == null) {
                    saVar.a(Boolean.FALSE);
                } else {
                    d55.i.execute(new j71((Object) d55Var, d55Var.l(), z2, (Object) new gl3(saVar, (byte) 13), (byte) 1));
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
            for (vl2 vl2Var : this.n.f) {
                vl2Var.A(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        hm.A3(q0() ? 10.0f : 4.0f, q0() ? this.n : this.f, new u08(this, (byte) 3));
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
                hm.R3(this.r, true);
                for (vl2 vl2Var : this.n.f) {
                    vl2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new u08(this, (byte) 0));
                return;
            }
            boolean isEmpty = rha.r.isEmpty();
            try {
                rha.v = new byte[16];
                Utilities.b.nextBytes(rha.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(rha.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(rha.v, 0, bArr, bytes.length + 16, 16);
                rha.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                fd4.g(e, true);
            }
            rha.z = true;
            rha.q = this.E ? 1 : 0;
            rha.x();
            this.h.clearFocus();
            hm.t1(this.h);
            for (vl2 vl2Var2 : this.n.f) {
                vl2Var2.clearFocus();
                hm.t1(vl2Var2);
            }
            this.w.setEditText(null);
            m0(new v08(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = rha.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), nd6.a0("TooManyTries", null, 2131743658, nd6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (vl2 vl2Var3 : this.n.f) {
                    vl2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            if (!rha.g(code)) {
                rha.r();
                this.h.setText("");
                for (vl2 vl2Var4 : this.n.f) {
                    vl2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            rha.u = 0;
            rha.x();
            this.h.clearFocus();
            hm.t1(this.h);
            for (vl2 vl2Var5 : this.n.f) {
                vl2Var5.clearFocus();
                hm.t1(vl2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                m0(new u08(this, (byte) 1));
            } else {
                m0(new u08(this, (byte) 2));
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
        r7 r7Var = this.R;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        this.d.setText(nd6.M0(2131751748, null));
        this.e.setText(hm.S2(nd6.M0(2131747351, null)));
        this.G = q0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (vl2 vl2Var : this.n.f) {
            vl2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        if (z) {
            hm.t1(this.fragmentView);
            hm.W2(getParentActivity(), this.classGuid);
        } else {
            hm.z2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : hm.L(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        byte b = 2;
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? r53.f : mu3.e);
        duration.addUpdateListener(new fx7(this, b));
        duration.addListener(new kg4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (o0()) {
                return;
            }
            hm.E3(this.n.f[0]);
            return;
        }
        if (p0()) {
            this.h.requestFocus();
            hm.E3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = nd6.M0(2131751044, null);
        } else if (b == 3) {
            charSequence = nd6.M0(2131742812, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = nd6.M0(!this.E ? 2131751640 : 2131751639, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(nd6.M0(2131751044, null), z, false);
        } else if (b == 3) {
            this.e.setText(nd6.M0(2131742812, null));
        } else if (!this.F) {
            this.e.a(nd6.M0(this.E ? 2131751639 : 2131751640, null), z, false);
        }
        if (q0()) {
            hm.T3(this.n, true, 1.0f, true, z);
            hm.T3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            hm.T3(this.n, false, 1.0f, true, z);
            hm.T3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            v08 v08Var = new v08(this, z, b2);
            this.U = v08Var;
            hm.d3(v08Var, 3000L);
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
            if (new fk0(new ek0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = hm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            fd4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().m4.v0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (d55.i(org.telegram.messenger.a.b)) {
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
