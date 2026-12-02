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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements kr7 {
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
    public final u28 T;
    public v28 U;
    public z86 V;
    public nh4 W;
    public w69 a;
    private int autoLockRow;
    public c30 b;
    public ub9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public bsb e;
    public sy7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public ii6 n;
    public TextView r;
    public ImageView s;
    public q63 w;
    public xr4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new u28(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e n0() {
        return !wja.r.isEmpty() ? new PasscodeActivity(2) : new u8(6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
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
        dv5 dv5Var = new dv5(this, (byte) 16);
        lqa lqaVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        if (lqaVar != null) {
            lqaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(dv5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(dv5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        int i2 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, vxe.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        x28 x28Var = new x28(this, context, frameLayout, b2);
        byte b4 = 2;
        x28Var.setDelegate(new jw0(this, b4));
        this.fragmentView = x28Var;
        x28Var.addView(frameLayout, vxe.l(1.0f, -1, 0));
        q63 q63Var = new q63(context);
        this.w = q63Var;
        q63Var.setVisibility(o0() ? 0 : 8);
        x28Var.addView(this.w, vxe.o(-1, or7.F3));
        if (b3 != 0) {
            byte b5 = 3;
            if (b3 == 1 || b3 == 2 || b3 == 3) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    cub.h(etb.d6, null, aVar);
                    this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                    cub.l(this.actionBar, 1, etb.G6, null);
                    cub.l(this.actionBar, 3, etb.u8, null);
                    this.actionBar.setCastShadows(false);
                    r6 x = this.actionBar.x();
                    if (b3 == 1) {
                        r7 a = x.a(0, R.drawable.ic_ab_other);
                        this.R = a;
                        a8Var = a.e(1, R.drawable.msg_permissions, ue6.M0(2131747367, null));
                    } else {
                        a8Var = null;
                    }
                    this.actionBar.setActionBarMenuOnItemClick(new y28(this, a8Var, z2 ? 1 : 0));
                }
                FrameLayout frameLayout3 = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, vxe.c(-1.0f, -1));
                w69 w69Var = new w69(context);
                this.a = w69Var;
                w69Var.setFocusable(false);
                this.a.f(R.raw.tsv_setup_intro, or7.E1, or7.E1, null);
                this.a.setAutoRepeat(false);
                this.a.d();
                w69 w69Var2 = this.a;
                if (gl.N1()) {
                    b = 16;
                } else {
                    Point point = gl.q;
                    b = 16;
                    if (point.x < point.y) {
                        i = 0;
                        w69Var2.setVisibility(i);
                        linearLayout.addView(this.a, vxe.r(or7.E1, or7.E1, 1));
                        TextView textView = new TextView(context);
                        this.d = textView;
                        int i3 = etb.G6;
                        cub.X(textView, i3, null);
                        this.d.setTypeface(gl.o());
                        if (b3 != 1) {
                            boolean isEmpty = wja.r.isEmpty();
                            TextView textView2 = this.d;
                            if (isEmpty) {
                                textView2.setText(ue6.M0(2131751665, null));
                            } else {
                                textView2.setText(ue6.M0(2131751076, null));
                            }
                        } else {
                            this.d.setText(ue6.M0(2131751069, null));
                        }
                        this.d.setTextSize(1, 18.0f);
                        this.d.setGravity(1);
                        linearLayout.addView(this.d, vxe.t(-2, -2, 1, 0, 16, 0, 0));
                        bsb bsbVar = new bsb(context);
                        this.e = bsbVar;
                        bsbVar.setFactory(new tl3(context, b4));
                        this.e.setInAnimation(context, R.anim.alpha_in);
                        this.e.setOutAnimation(context, R.anim.alpha_out);
                        linearLayout.addView(this.e, vxe.t(-2, -2, 1, 20, 8, 20, 0));
                        TextView textView3 = new TextView(context);
                        textView3.setTextSize(1, 14.0f);
                        cub.X(textView3, etb.Fi, null);
                        textView3.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                        textView3.setGravity((!p0() ? 3 : 1) | 16);
                        textView3.setOnClickListener(new yu7(context, b5));
                        textView3.setVisibility(b3 != 2 ? 0 : 8);
                        textView3.setText(ue6.M0(2131750545, null));
                        frameLayout2.addView(textView3, vxe.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                        is9.b(textView3);
                        TextView textView4 = new TextView(context);
                        this.r = textView4;
                        textView4.setTextSize(1, 14.0f);
                        cub.X(this.r, etb.D6, null);
                        this.r.setText(ue6.M0(2131747366, null));
                        this.r.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                        gl.U3(this.r, false, 1.0f, true, false);
                        frameLayout2.addView(this.r, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                        sy7 sy7Var = new sy7(context, null);
                        this.f = sy7Var;
                        sy7Var.setText(ue6.M0(2131751073, null));
                        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                        this.h = editTextBoldCursor;
                        editTextBoldCursor.setInputType(524417);
                        this.h.setTextSize(1, 18.0f);
                        cub.X(this.h, i3, null);
                        this.h.setBackground(null);
                        this.h.setMaxLines(1);
                        this.h.setLines(1);
                        this.h.setGravity(!ue6.a0 ? 5 : 3);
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
                        cub.v(this.h, etb.l6, null);
                        this.h.setCursorSize(gl.M(20.0f));
                        this.h.setCursorWidth(1.5f);
                        int M = gl.M(16.0f);
                        this.h.setPadding(M, M, M, M);
                        byte b7 = b;
                        this.h.setOnFocusChangeListener(new ft0(this, b7));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(b7);
                        linearLayout2.addView(this.h, vxe.l(1.0f, 0, -2));
                        ImageView imageView = new ImageView(context);
                        this.s = imageView;
                        imageView.setImageResource(R.drawable.msg_message);
                        cub.s(this.s, etb.H6, null, PorterDuff.Mode.SRC_ATOP);
                        ImageView imageView2 = this.s;
                        int i4 = etb.i6;
                        cub.R(imageView2, etb.f0(getThemedColor(i4), 1, -1), null, cub.M(i4), getResourceProvider());
                        gl.U3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        this.h.addTextChangedListener(new cz(this, atomicBoolean, b6));
                        this.s.setOnClickListener(new wy5(this, atomicBoolean, (byte) 15));
                        linearLayout2.addView(this.s, vxe.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                        this.f.addView(linearLayout2, vxe.c(-2.0f, -1));
                        frameLayout3.addView(this.f, vxe.t(-1, -2, 1, 32, 0, 32, 0));
                        this.h.setOnEditorActionListener(new j(this, (byte) 16));
                        this.h.addTextChangedListener(new z28(this, (byte) 0));
                        this.h.setCustomSelectionActionModeCallback(new a38((byte) 0));
                        ii6 ii6Var = new ii6((byte) 2, context, this);
                        this.n = ii6Var;
                        byte b8 = 4;
                        ii6Var.b(4, 10);
                        for (rl2 rl2Var : this.n.f) {
                            rl2Var.setShowSoftInputOnFocusCompat(!o0());
                            rl2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            rl2Var.setTextSize(1, 24.0f);
                            rl2Var.addTextChangedListener(new z28(this, (byte) 1));
                            rl2Var.setOnFocusChangeListener(new du0(this, rl2Var, (byte) 3));
                        }
                        frameLayout3.addView(this.n, vxe.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                        linearLayout.addView(frameLayout3, vxe.t(-1, -2, 1, 0, 32, 0, 72));
                        if (b3 == 1) {
                            frameLayout2.setTag(Integer.valueOf(etb.d6));
                        }
                        xr4 xr4Var = new xr4(this.resourceProvider, context, false);
                        this.x = xr4Var;
                        is9.b(xr4Var);
                        frameLayout2.addView(this.x, vxe.d(56, 56.0f, (ue6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                        this.x.setOnClickListener(new yu7(this, b8));
                        b8c b8cVar = new b8c(context);
                        b8cVar.setTransformType(1);
                        b8cVar.setProgress(0.0f);
                        b8cVar.setColor(etb.w0(null, etb.O9, false));
                        b8cVar.setDrawBackground(false);
                        this.x.setContentDescription(ue6.M0(2131747968, null));
                        this.x.addView(b8cVar, vxe.e(56, 56, 17));
                        xr4 xr4Var2 = this.x;
                        xr4Var2.a(xr4Var2);
                        y0();
                    }
                }
                i = 8;
                w69Var2.setVisibility(i);
                linearLayout.addView(this.a, vxe.r(or7.E1, or7.E1, 1));
                TextView textView5 = new TextView(context);
                this.d = textView5;
                int i32 = etb.G6;
                cub.X(textView5, i32, null);
                this.d.setTypeface(gl.o());
                if (b3 != 1) {
                }
                this.d.setTextSize(1, 18.0f);
                this.d.setGravity(1);
                linearLayout.addView(this.d, vxe.t(-2, -2, 1, 0, 16, 0, 0));
                bsb bsbVar2 = new bsb(context);
                this.e = bsbVar2;
                bsbVar2.setFactory(new tl3(context, b4));
                this.e.setInAnimation(context, R.anim.alpha_in);
                this.e.setOutAnimation(context, R.anim.alpha_out);
                linearLayout.addView(this.e, vxe.t(-2, -2, 1, 20, 8, 20, 0));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 14.0f);
                cub.X(textView32, etb.Fi, null);
                textView32.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                textView32.setGravity((!p0() ? 3 : 1) | 16);
                textView32.setOnClickListener(new yu7(context, b5));
                textView32.setVisibility(b3 != 2 ? 0 : 8);
                textView32.setText(ue6.M0(2131750545, null));
                frameLayout2.addView(textView32, vxe.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                is9.b(textView32);
                TextView textView42 = new TextView(context);
                this.r = textView42;
                textView42.setTextSize(1, 14.0f);
                cub.X(this.r, etb.D6, null);
                this.r.setText(ue6.M0(2131747366, null));
                this.r.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                gl.U3(this.r, false, 1.0f, true, false);
                frameLayout2.addView(this.r, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                sy7 sy7Var2 = new sy7(context, null);
                this.f = sy7Var2;
                sy7Var2.setText(ue6.M0(2131751073, null));
                EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
                this.h = editTextBoldCursor2;
                editTextBoldCursor2.setInputType(524417);
                this.h.setTextSize(1, 18.0f);
                cub.X(this.h, i32, null);
                this.h.setBackground(null);
                this.h.setMaxLines(1);
                this.h.setLines(1);
                this.h.setGravity(!ue6.a0 ? 5 : 3);
                this.h.setSingleLine(true);
                byte b62 = 6;
                if (b3 != 1) {
                }
                this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.h.setTypeface(Typeface.DEFAULT);
                cub.v(this.h, etb.l6, null);
                this.h.setCursorSize(gl.M(20.0f));
                this.h.setCursorWidth(1.5f);
                int M2 = gl.M(16.0f);
                this.h.setPadding(M2, M2, M2, M2);
                byte b72 = b;
                this.h.setOnFocusChangeListener(new ft0(this, b72));
                LinearLayout linearLayout22 = new LinearLayout(context);
                linearLayout22.setOrientation(0);
                linearLayout22.setGravity(b72);
                linearLayout22.addView(this.h, vxe.l(1.0f, 0, -2));
                ImageView imageView3 = new ImageView(context);
                this.s = imageView3;
                imageView3.setImageResource(R.drawable.msg_message);
                cub.s(this.s, etb.H6, null, PorterDuff.Mode.SRC_ATOP);
                ImageView imageView22 = this.s;
                int i42 = etb.i6;
                cub.R(imageView22, etb.f0(getThemedColor(i42), 1, -1), null, cub.M(i42), getResourceProvider());
                gl.U3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                this.h.addTextChangedListener(new cz(this, atomicBoolean2, b62));
                this.s.setOnClickListener(new wy5(this, atomicBoolean2, (byte) 15));
                linearLayout22.addView(this.s, vxe.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                this.f.addView(linearLayout22, vxe.c(-2.0f, -1));
                frameLayout3.addView(this.f, vxe.t(-1, -2, 1, 32, 0, 32, 0));
                this.h.setOnEditorActionListener(new j(this, (byte) 16));
                this.h.addTextChangedListener(new z28(this, (byte) 0));
                this.h.setCustomSelectionActionModeCallback(new a38((byte) 0));
                ii6 ii6Var2 = new ii6((byte) 2, context, this);
                this.n = ii6Var2;
                byte b82 = 4;
                ii6Var2.b(4, 10);
                while (r11 < r10) {
                }
                frameLayout3.addView(this.n, vxe.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                linearLayout.addView(frameLayout3, vxe.t(-1, -2, 1, 0, 32, 0, 72));
                if (b3 == 1) {
                }
                xr4 xr4Var3 = new xr4(this.resourceProvider, context, false);
                this.x = xr4Var3;
                is9.b(xr4Var3);
                frameLayout2.addView(this.x, vxe.d(56, 56.0f, (ue6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.x.setOnClickListener(new yu7(this, b82));
                b8c b8cVar2 = new b8c(context);
                b8cVar2.setTransformType(1);
                b8cVar2.setProgress(0.0f);
                b8cVar2.setColor(etb.w0(null, etb.O9, false));
                b8cVar2.setDrawBackground(false);
                this.x.setContentDescription(ue6.M0(2131747968, null));
                this.x.addView(b8cVar2, vxe.e(56, 56, 17));
                xr4 xr4Var22 = this.x;
                xr4Var22.a(xr4Var22);
                y0();
            }
        } else {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(ue6.M0(2131747371, null));
            frameLayout2.setTag(Integer.valueOf(etb.a7));
            ub9 ub9Var = new ub9(context, null);
            this.c = ub9Var;
            ub9Var.x1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new yr((byte) 10, i2, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, vxe.c(-1.0f, -1));
            ub9 ub9Var2 = this.c;
            c30 c30Var = new c30(this, context, (byte) 9);
            this.b = c30Var;
            ub9Var2.setAdapter(c30Var);
            this.c.setOnItemClickListener(new aj4(this, (byte) 16));
        }
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                c30 c30Var = this.b;
                if (c30Var != null) {
                    c30Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.a7));
        if (this.y != 0) {
            arrayList.add(new eub(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s8));
        }
        arrayList.add(new eub(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G8));
        arrayList.add(new eub(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.E8));
        arrayList.add(new eub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.F8));
        arrayList.add(new eub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.D6));
        arrayList.add(new eub(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k6));
        arrayList.add(new eub(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l6));
        arrayList.add(new eub(this.c, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.M6));
        arrayList.add(new eub(this.c, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, etb.N6));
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
            ii6 ii6Var = this.n;
            rl2[] rl2VarArr = ii6Var.f;
            if (i >= rl2VarArr.length) {
                ii6Var.postDelayed(new cp7(this, runnable, (byte) 21), (rl2VarArr.length * 75) + 350);
                return;
            } else {
                rl2 rl2Var = rl2VarArr[i];
                rl2Var.postDelayed(new w28(rl2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    public final boolean o0() {
        if (!q0() || this.y == 0 || gl.P1()) {
            return false;
        }
        Point point = gl.q;
        return point.x < point.y && !gl.B1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        rl2[] rl2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        w69 w69Var = this.a;
        if (w69Var != null) {
            if (!gl.N1()) {
                Point point = gl.q;
                if (point.x < point.y) {
                    i = 0;
                    w69Var.setVisibility(i);
                }
            }
            i = 8;
            w69Var.setVisibility(i);
        }
        ii6 ii6Var = this.n;
        if (ii6Var == null || (rl2VarArr = ii6Var.f) == null) {
            return;
        }
        for (rl2 rl2Var : rl2VarArr) {
            rl2Var.setShowSoftInputOnFocusCompat(!o0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y != 0) {
            return true;
        }
        or7.e().b(this, or7.n0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            or7.e().n(this, or7.n0);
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
        c30 c30Var = this.b;
        if (c30Var != null) {
            c30Var.f();
        }
        if (this.y != 0 && !o0()) {
            gl.e3(new u28(this, (byte) 6), 200L);
        }
        gl.W2(getParentActivity(), this.classGuid);
        if (o0()) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                cub.l(editTextBoldCursor, 30, etb.l6, null);
            }
        } catch (Exception e) {
            zd4.g(e, true);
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
        return (b == 1 && this.E) || ((b == 2 || b == 3) && wja.q == 1);
    }

    public final boolean q0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && wja.q == 0);
    }

    public final /* synthetic */ void r0(pu7 pu7Var, int i) {
        int value = pu7Var.getValue();
        if (value == 0) {
            wja.x = 0;
        } else if (value == 1) {
            wja.x = 60;
        } else if (value == 2) {
            wja.x = or7.W4;
        } else if (value == 3) {
            wja.x = 3600;
        } else if (value == 4) {
            wja.x = 18000;
        }
        this.b.g(i);
        dgc.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ue6.M0(2131751390, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131751389, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131751388, null), new gp6(this, (byte) 28));
                hdVar.show();
                cub.X((TextView) hdVar.c(-1), etb.q7, null);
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
                    String M02 = ue6.M0(2131753785, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    pu7 pu7Var = new pu7(getParentActivity(), null);
                    pu7Var.setMinValue(0);
                    pu7Var.setMaxValue(4);
                    int i2 = wja.x;
                    if (i2 == 0) {
                        pu7Var.setValue(0);
                    } else if (i2 == 60) {
                        pu7Var.setValue(1);
                    } else if (i2 == 300) {
                        pu7Var.setValue(2);
                    } else if (i2 == 3600) {
                        pu7Var.setValue(3);
                    } else if (i2 == 18000) {
                        pu7Var.setValue(4);
                    }
                    pu7Var.setFormatter(new bt7((byte) 19));
                    alertDialog$Builder2.n(pu7Var);
                    alertDialog$Builder2.g(ue6.M0(2131751311, null), new af((Object) this, (Object) pu7Var, i, (byte) 12));
                    showDialog(hdVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                wja.C = !wja.C;
                dgc.h(this.currentAccount).u(false);
                ((bqb) view).setChecked(wja.C);
                return;
            }
            if (i == this.O) {
                wja.z = !wja.z;
                dgc.h(this.currentAccount).u(false);
                ((bqb) view).setChecked(wja.z);
                or7.e().k(or7.n0, Boolean.FALSE);
                if (wja.z) {
                    return;
                }
                ij.r0(this, null, ue6.M0(2131745559, null), null);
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
                dgc.h(this.currentAccount).u(false);
                ((bqb) view).setChecked(D.V());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                ra raVar = new ra(b, view, U);
                i65 i65Var = D2.c;
                if (i65Var == null) {
                    raVar.a(Boolean.FALSE);
                } else {
                    i65.i.execute(new v61((Object) i65Var, i65Var.l(), z2, (Object) new dl3(raVar, (byte) 13), (byte) 1));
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
            for (rl2 rl2Var : this.n.f) {
                rl2Var.A(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        gl.B3(q0() ? 10.0f : 4.0f, q0() ? this.n : this.f, new u28(this, (byte) 3));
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
                gl.S3(this.r, true);
                for (rl2 rl2Var : this.n.f) {
                    rl2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new u28(this, (byte) 0));
                return;
            }
            boolean isEmpty = wja.r.isEmpty();
            try {
                wja.v = new byte[16];
                Utilities.b.nextBytes(wja.v);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(wja.v, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(wja.v, 0, bArr, bytes.length + 16, 16);
                wja.r = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                zd4.g(e, true);
            }
            wja.z = true;
            wja.q = this.E ? 1 : 0;
            wja.x();
            this.h.clearFocus();
            gl.u1(this.h);
            for (rl2 rl2Var2 : this.n.f) {
                rl2Var2.clearFocus();
                gl.u1(rl2Var2);
            }
            this.w.setEditText(null);
            m0(new v28(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = wja.s;
            if (j > 0) {
                Toast.makeText(getParentActivity(), ue6.a0("TooManyTries", null, 2131743677, ue6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (rl2 rl2Var3 : this.n.f) {
                    rl2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            if (!wja.g(code)) {
                wja.r();
                this.h.setText("");
                for (rl2 rl2Var4 : this.n.f) {
                    rl2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            wja.u = 0;
            wja.x();
            this.h.clearFocus();
            gl.u1(this.h);
            for (rl2 rl2Var5 : this.n.f) {
                rl2Var5.clearFocus();
                gl.u1(rl2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                m0(new u28(this, (byte) 1));
            } else {
                m0(new u28(this, (byte) 2));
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
        this.d.setText(ue6.M0(2131751772, null));
        this.e.setText(gl.T2(ue6.M0(2131747370, null)));
        this.G = q0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (rl2 rl2Var : this.n.f) {
            rl2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        if (z) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
        } else {
            gl.A2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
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
        duration.setInterpolator(z ? q53.f : lu3.e);
        duration.addUpdateListener(new ws7(this, (byte) 3));
        duration.addListener(new eh4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (o0()) {
                return;
            }
            gl.F3(this.n.f[0]);
            return;
        }
        if (p0()) {
            this.h.requestFocus();
            gl.F3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = ue6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = ue6.M0(2131742831, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = ue6.M0(!this.E ? 2131751664 : 2131751663, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(ue6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(ue6.M0(2131742831, null));
        } else if (!this.F) {
            this.e.a(ue6.M0(this.E ? 2131751663 : 2131751664, null), z, false);
        }
        if (q0()) {
            gl.U3(this.n, true, 1.0f, true, z);
            gl.U3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            gl.U3(this.n, false, 1.0f, true, z);
            gl.U3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            v28 v28Var = new v28(this, z, b2);
            this.U = v28Var;
            gl.e3(v28Var, 3000L);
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
            if (new qj0(new pj0(org.telegram.messenger.a.b)).a(15) == 0) {
                Typeface typeface = gl.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            zd4.g(th, true);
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
            if (i65.i(org.telegram.messenger.a.b)) {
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
