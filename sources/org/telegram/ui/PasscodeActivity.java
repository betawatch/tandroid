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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements zu7 {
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
    public final g68 T;
    public h68 U;
    public qb6 V;
    public di4 W;
    public la9 a;
    private int autoLockRow;
    public a40 b;
    public hf9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public kvb e;
    public c28 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public yk6 n;
    public TextView r;
    public ImageView s;
    public t73 w;
    public it4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new g68(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e n0() {
        return !bna.r.isEmpty() ? new PasscodeActivity(2) : new w8(6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03da A[LOOP:0: B:54:0x03d8->B:55:0x03da, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b5  */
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
        rx5 rx5Var = new rx5(this, b);
        xta xtaVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        if (xtaVar != null) {
            xtaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(rx5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(rx5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        byte b4 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, k1f.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        j68 j68Var = new j68(this, context, frameLayout, b2);
        byte b5 = 2;
        j68Var.setDelegate(new gx0(this, b5));
        this.fragmentView = j68Var;
        j68Var.addView(frameLayout, k1f.l(1.0f, -1, 0));
        t73 t73Var = new t73(context);
        this.w = t73Var;
        t73Var.setVisibility(o0() ? 0 : 8);
        j68Var.addView(this.w, k1f.o(-1, dv7.G3));
        if (b3 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(kh6.M0(2131747323, null));
            frameLayout2.setTag(Integer.valueOf(nwb.a7));
            hf9 hf9Var = new hf9(context, null);
            this.c = hf9Var;
            hf9Var.y1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new xs((byte) 10, b4, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, k1f.c(-1.0f, -1));
            hf9 hf9Var2 = this.c;
            a40 a40Var = new a40(this, context, (byte) 9);
            this.b = a40Var;
            hf9Var2.setAdapter(a40Var);
            this.c.setOnItemClickListener(new lk4(this, (byte) 17));
        } else if (b3 == 1 || b3 == 2 || b3 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                lxb.h(nwb.d6, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                lxb.l(this.actionBar, 1, nwb.G6, null);
                lxb.l(this.actionBar, 3, nwb.u8, null);
                this.actionBar.setCastShadows(false);
                s6 x = this.actionBar.x();
                if (b3 == 1) {
                    t7 a = x.a(0, R.drawable.ic_ab_other);
                    this.R = a;
                    c8Var = a.e(1, R.drawable.msg_permissions, kh6.M0(2131747319, null));
                } else {
                    c8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new k68(this, c8Var, z2 ? 1 : 0));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, k1f.c(-1.0f, -1));
            la9 la9Var = new la9(context);
            this.a = la9Var;
            la9Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, dv7.E1, dv7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            la9 la9Var2 = this.a;
            if (!bm.P1()) {
                Point point = bm.q;
                if (point.x < point.y) {
                    i = 0;
                    la9Var2.setVisibility(i);
                    linearLayout.addView(this.a, k1f.r(dv7.E1, dv7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i2 = nwb.G6;
                    lxb.X(textView, i2, null);
                    this.d.setTypeface(bm.o());
                    if (b3 != 1) {
                        boolean isEmpty = bna.r.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(kh6.M0(2131751666, null));
                        } else {
                            textView2.setText(kh6.M0(2131751077, null));
                        }
                    } else {
                        this.d.setText(kh6.M0(2131751070, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, k1f.t(-2, -2, 1, 0, 16, 0, 0));
                    kvb kvbVar = new kvb(context);
                    this.e = kvbVar;
                    kvbVar.setFactory(new wm3(context, b5));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, k1f.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    lxb.X(textView3, nwb.Di, null);
                    textView3.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
                    textView3.setGravity((!p0() ? 3 : 1) | 16);
                    byte b6 = 6;
                    textView3.setOnClickListener(new sc7(context, b6));
                    textView3.setVisibility(b3 != 2 ? 0 : 8);
                    textView3.setText(kh6.M0(2131750546, null));
                    frameLayout2.addView(textView3, k1f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    kv9.d(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    lxb.X(this.r, nwb.D6, null);
                    this.r.setText(kh6.M0(2131747318, null));
                    this.r.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                    bm.W3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    c28 c28Var = new c28(context, null);
                    this.f = c28Var;
                    c28Var.setText(kh6.M0(2131751074, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    lxb.X(this.h, i2, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!kh6.a0 ? 5 : 3);
                    this.h.setSingleLine(true);
                    if (b3 != 1) {
                        this.F = false;
                        this.h.setImeOptions(5);
                    } else {
                        this.F = true;
                        this.h.setImeOptions(6);
                    }
                    this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    this.h.setTypeface(Typeface.DEFAULT);
                    lxb.v(this.h, nwb.l6, null);
                    this.h.setCursorSize(bm.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = bm.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new cu0(this, b));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, k1f.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    lxb.s(this.s, nwb.H6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i3 = nwb.i6;
                    lxb.R(imageView2, nwb.f0(getThemedColor(i3), 1, -1), null, lxb.M(i3), getResourceProvider());
                    bm.W3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new b00(this, atomicBoolean, b6));
                    this.s.setOnClickListener(new ix5(this, atomicBoolean, (byte) 18));
                    linearLayout2.addView(this.s, k1f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, k1f.c(-2.0f, -1));
                    frameLayout3.addView(this.f, k1f.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new t6(this, (byte) 16));
                    this.h.addTextChangedListener(new l68(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new m68((byte) 0));
                    yk6 yk6Var = new yk6((byte) 2, context, this);
                    this.n = yk6Var;
                    yk6Var.b(4, 10);
                    for (nm2 nm2Var : this.n.f) {
                        nm2Var.setShowSoftInputOnFocusCompat(!o0());
                        nm2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        nm2Var.setTextSize(1, 24.0f);
                        nm2Var.addTextChangedListener(new l68(this, (byte) 1));
                        nm2Var.setOnFocusChangeListener(new l05(this, nm2Var, b4));
                    }
                    frameLayout3.addView(this.n, k1f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, k1f.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b3 == 1) {
                        frameLayout2.setTag(Integer.valueOf(nwb.d6));
                    }
                    it4 it4Var = new it4(this.resourceProvider, context, false);
                    this.x = it4Var;
                    kv9.d(it4Var);
                    frameLayout2.addView(this.x, k1f.d(56, 56.0f, (!kh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new sc7(this, (byte) 7));
                    ibc ibcVar = new ibc(context);
                    ibcVar.setTransformType(1);
                    ibcVar.setProgress(0.0f);
                    ibcVar.setColor(nwb.x0(null, nwb.O9, false));
                    ibcVar.setDrawBackground(false);
                    this.x.setContentDescription(kh6.M0(2131747920, null));
                    this.x.addView(ibcVar, k1f.e(56, 56, 17));
                    it4 it4Var2 = this.x;
                    it4Var2.a(it4Var2);
                    y0();
                }
            }
            i = 8;
            la9Var2.setVisibility(i);
            linearLayout.addView(this.a, k1f.r(dv7.E1, dv7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i22 = nwb.G6;
            lxb.X(textView5, i22, null);
            this.d.setTypeface(bm.o());
            if (b3 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, k1f.t(-2, -2, 1, 0, 16, 0, 0));
            kvb kvbVar2 = new kvb(context);
            this.e = kvbVar2;
            kvbVar2.setFactory(new wm3(context, b5));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, k1f.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            lxb.X(textView32, nwb.Di, null);
            textView32.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
            textView32.setGravity((!p0() ? 3 : 1) | 16);
            byte b62 = 6;
            textView32.setOnClickListener(new sc7(context, b62));
            textView32.setVisibility(b3 != 2 ? 0 : 8);
            textView32.setText(kh6.M0(2131750546, null));
            frameLayout2.addView(textView32, k1f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            kv9.d(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            lxb.X(this.r, nwb.D6, null);
            this.r.setText(kh6.M0(2131747318, null));
            this.r.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
            bm.W3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            c28 c28Var2 = new c28(context, null);
            this.f = c28Var2;
            c28Var2.setText(kh6.M0(2131751074, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            lxb.X(this.h, i22, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!kh6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            if (b3 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            lxb.v(this.h, nwb.l6, null);
            this.h.setCursorSize(bm.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = bm.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new cu0(this, b));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, k1f.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            lxb.s(this.s, nwb.H6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i32 = nwb.i6;
            lxb.R(imageView22, nwb.f0(getThemedColor(i32), 1, -1), null, lxb.M(i32), getResourceProvider());
            bm.W3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new b00(this, atomicBoolean2, b62));
            this.s.setOnClickListener(new ix5(this, atomicBoolean2, (byte) 18));
            linearLayout22.addView(this.s, k1f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, k1f.c(-2.0f, -1));
            frameLayout3.addView(this.f, k1f.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new t6(this, (byte) 16));
            this.h.addTextChangedListener(new l68(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new m68((byte) 0));
            yk6 yk6Var2 = new yk6((byte) 2, context, this);
            this.n = yk6Var2;
            yk6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, k1f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, k1f.t(-1, -2, 1, 0, 32, 0, 72));
            if (b3 == 1) {
            }
            it4 it4Var3 = new it4(this.resourceProvider, context, false);
            this.x = it4Var3;
            kv9.d(it4Var3);
            frameLayout2.addView(this.x, k1f.d(56, 56.0f, (!kh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new sc7(this, (byte) 7));
            ibc ibcVar2 = new ibc(context);
            ibcVar2.setTransformType(1);
            ibcVar2.setProgress(0.0f);
            ibcVar2.setColor(nwb.x0(null, nwb.O9, false));
            ibcVar2.setDrawBackground(false);
            this.x.setContentDescription(kh6.M0(2131747920, null));
            this.x.addView(ibcVar2, k1f.e(56, 56, 17));
            it4 it4Var22 = this.x;
            it4Var22.a(it4Var22);
            y0();
        }
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.p0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                a40 a40Var = this.b;
                if (a40Var != null) {
                    a40Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        if (this.y != 0) {
            arrayList.add(new nxb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
        }
        arrayList.add(new nxb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G8));
        arrayList.add(new nxb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.E8));
        arrayList.add(new nxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.F8));
        arrayList.add(new nxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D6));
        arrayList.add(new nxb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
        arrayList.add(new nxb(this.c, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.c, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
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
            yk6 yk6Var = this.n;
            nm2[] nm2VarArr = yk6Var.f;
            if (i >= nm2VarArr.length) {
                yk6Var.postDelayed(new y38(this, runnable, (byte) 3), (nm2VarArr.length * 75) + 350);
                return;
            } else {
                nm2 nm2Var = nm2VarArr[i];
                nm2Var.postDelayed(new i68(nm2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    public final boolean o0() {
        if (!q0() || this.y == 0 || bm.R1()) {
            return false;
        }
        Point point = bm.q;
        return point.x < point.y && !bm.D1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        nm2[] nm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        la9 la9Var = this.a;
        if (la9Var != null) {
            if (!bm.P1()) {
                Point point = bm.q;
                if (point.x < point.y) {
                    i = 0;
                    la9Var.setVisibility(i);
                }
            }
            i = 8;
            la9Var.setVisibility(i);
        }
        yk6 yk6Var = this.n;
        if (yk6Var == null || (nm2VarArr = yk6Var.f) == null) {
            return;
        }
        for (nm2 nm2Var : nm2VarArr) {
            nm2Var.setShowSoftInputOnFocusCompat(!o0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y != 0) {
            return true;
        }
        dv7.e().b(this, dv7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            dv7.e().n(this, dv7.p0);
        }
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        a40 a40Var = this.b;
        if (a40Var != null) {
            a40Var.f();
        }
        if (this.y != 0 && !o0()) {
            bm.g3(new g68(this, (byte) 6), 200L);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        if (o0()) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                lxb.l(editTextBoldCursor, 30, nwb.l6, null);
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
        return (b == 1 && this.E) || ((b == 2 || b == 3) && bna.q == 1);
    }

    public final boolean q0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && bna.q == 0);
    }

    public final /* synthetic */ void r0(by7 by7Var, int i) {
        int value = by7Var.getValue();
        if (value == 0) {
            bna.x = 0;
        } else if (value == 1) {
            bna.x = 60;
        } else if (value == 2) {
            bna.x = dv7.W4;
        } else if (value == 3) {
            bna.x = 3600;
        } else if (value == 4) {
            bna.x = 18000;
        }
        this.b.g(i);
        njc.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = kh6.M0(2131751391, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131751390, null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.j(kh6.M0(2131751389, null), new dp6(this, (byte) 29));
                deVar.show();
                lxb.X((TextView) deVar.d(-1), nwb.q7, null);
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
                    String M02 = kh6.M0(2131753785, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    by7 by7Var = new by7(getParentActivity(), null);
                    by7Var.setMinValue(0);
                    by7Var.setMaxValue(4);
                    int i2 = bna.x;
                    if (i2 == 0) {
                        by7Var.setValue(0);
                    } else if (i2 == 60) {
                        by7Var.setValue(1);
                    } else if (i2 == 300) {
                        by7Var.setValue(2);
                    } else if (i2 == 3600) {
                        by7Var.setValue(3);
                    } else if (i2 == 18000) {
                        by7Var.setValue(4);
                    }
                    by7Var.setFormatter(new yt7((byte) 23));
                    alertDialog$Builder2.n(by7Var);
                    alertDialog$Builder2.g(kh6.M0(2131751312, null), new wf((Object) this, (Object) by7Var, i, (byte) 12));
                    showDialog(deVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                bna.C = !bna.C;
                njc.h(this.currentAccount).u(false);
                ((ktb) view).setChecked(bna.C);
                return;
            }
            if (i == this.O) {
                bna.z = !bna.z;
                njc.h(this.currentAccount).u(false);
                ((ktb) view).setChecked(bna.z);
                dv7.e().k(dv7.p0, Boolean.FALSE);
                if (bna.z) {
                    return;
                }
                dk.r0(this, null, kh6.M0(2131745508, null), null);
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
                njc.h(this.currentAccount).u(false);
                ((ktb) view).setChecked(D.V());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                va vaVar = new va(b, view, U);
                x85 x85Var = D2.c;
                if (x85Var == null) {
                    vaVar.a(Boolean.FALSE);
                } else {
                    x85.i.execute(new s71((Object) x85Var, x85Var.l(), z2, (Object) new gm3(vaVar, (byte) 13), (byte) 1));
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
            for (nm2 nm2Var : this.n.f) {
                nm2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        bm.D3(q0() ? 10.0f : 4.0f, q0() ? this.n : this.f, new g68(this, (byte) 3));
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
                bm.U3(this.r, true);
                for (nm2 nm2Var : this.n.f) {
                    nm2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new g68(this, (byte) 0));
                return;
            }
            boolean isEmpty = bna.r.isEmpty();
            try {
                bna.v = new byte[16];
                Utilities.b.nextBytes(bna.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(bna.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(bna.v, 0, bArr, bytes.length + 16, 16);
                bna.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                mf4.g(e, true);
            }
            bna.z = true;
            bna.q = this.E ? 1 : 0;
            bna.x();
            this.h.clearFocus();
            bm.w1(this.h);
            for (nm2 nm2Var2 : this.n.f) {
                nm2Var2.clearFocus();
                bm.w1(nm2Var2);
            }
            this.w.setEditText(null);
            m0(new h68(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = bna.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), kh6.a0("TooManyTries", null, 2131743623, kh6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (nm2 nm2Var3 : this.n.f) {
                    nm2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            if (!bna.g(code)) {
                bna.r();
                this.h.setText("");
                for (nm2 nm2Var4 : this.n.f) {
                    nm2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            bna.u = 0;
            bna.x();
            this.h.clearFocus();
            bm.w1(this.h);
            for (nm2 nm2Var5 : this.n.f) {
                nm2Var5.clearFocus();
                bm.w1(nm2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                m0(new g68(this, (byte) 1));
            } else {
                m0(new g68(this, (byte) 2));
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
        this.d.setText(kh6.M0(2131751773, null));
        this.e.setText(bm.V2(kh6.M0(2131747322, null)));
        this.G = q0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (nm2 nm2Var : this.n.f) {
            nm2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        if (z) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        } else {
            bm.C2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : bm.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? t63.f : pv3.e);
        duration.addUpdateListener(new oe6(this, (byte) 11));
        duration.addListener(new si4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (o0()) {
                return;
            }
            bm.H3(this.n.f[0]);
            return;
        }
        if (p0()) {
            this.h.requestFocus();
            bm.H3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = kh6.M0(2131751069, null);
        } else if (b == 3) {
            charSequence = kh6.M0(2131742777, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = kh6.M0(!this.E ? 2131751665 : 2131751664, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(kh6.M0(2131751069, null), z, false);
        } else if (b == 3) {
            this.e.setText(kh6.M0(2131742777, null));
        } else if (!this.F) {
            this.e.a(kh6.M0(this.E ? 2131751664 : 2131751665, null), z, false);
        }
        if (q0()) {
            bm.W3(this.n, true, 1.0f, true, z);
            bm.W3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            bm.W3(this.n, false, 1.0f, true, z);
            bm.W3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            h68 h68Var = new h68(this, z, b2);
            this.U = h68Var;
            bm.g3(h68Var, 3000L);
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
            if (new ok0(new nk0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = bm.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            mf4.g(th, true);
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
            if (x85.i(org.telegram.messenger.a.b)) {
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
