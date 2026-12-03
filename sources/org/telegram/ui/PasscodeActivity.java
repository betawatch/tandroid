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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements as7 {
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
    public final k38 T;
    public l38 U;
    public v96 V;
    public ji4 W;
    public o79 a;
    private int autoLockRow;
    public q30 b;
    public mc9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public usb e;
    public iz7 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public ej6 n;
    public TextView r;
    public ImageView s;
    public k73 w;
    public ss4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new k38(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e n0() {
        return !mka.q.isEmpty() ? new PasscodeActivity(2) : new u8(6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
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
        zv5 zv5Var = new zv5(this, (byte) 16);
        bra braVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        if (braVar != null) {
            braVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(zv5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(zv5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        int i2 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, sye.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        n38 n38Var = new n38(this, context, frameLayout, b2);
        byte b4 = 2;
        n38Var.setDelegate(new ww0(this, b4));
        this.fragmentView = n38Var;
        n38Var.addView(frameLayout, sye.l(1.0f, -1, 0));
        k73 k73Var = new k73(context);
        this.w = k73Var;
        k73Var.setVisibility(o0() ? 0 : 8);
        n38Var.addView(this.w, sye.o(-1, es7.F3));
        if (b3 != 0) {
            byte b5 = 3;
            if (b3 == 1 || b3 == 2 || b3 == 3) {
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (aVar != null) {
                    uub.h(wtb.d6, null, aVar);
                    this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                    uub.l(this.actionBar, 1, wtb.G6, null);
                    uub.l(this.actionBar, 3, wtb.u8, null);
                    this.actionBar.setCastShadows(false);
                    r6 w = this.actionBar.w();
                    if (b3 == 1) {
                        r7 a = w.a(0, R.drawable.ic_ab_other);
                        this.R = a;
                        a8Var = a.e(1, R.drawable.msg_permissions, qf6.M0(2131747367, null));
                    } else {
                        a8Var = null;
                    }
                    this.actionBar.setActionBarMenuOnItemClick(new o38(this, a8Var, z2 ? 1 : 0));
                }
                FrameLayout frameLayout3 = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, sye.c(-1.0f, -1));
                o79 o79Var = new o79(context);
                this.a = o79Var;
                o79Var.setFocusable(false);
                this.a.f(R.raw.tsv_setup_intro, es7.E1, es7.E1, null);
                this.a.setAutoRepeat(false);
                this.a.d();
                o79 o79Var2 = this.a;
                if (pl.O1()) {
                    b = 16;
                } else {
                    Point point = pl.q;
                    b = 16;
                    if (point.x < point.y) {
                        i = 0;
                        o79Var2.setVisibility(i);
                        linearLayout.addView(this.a, sye.r(es7.E1, es7.E1, 1));
                        TextView textView = new TextView(context);
                        this.d = textView;
                        int i3 = wtb.G6;
                        uub.X(textView, i3, null);
                        this.d.setTypeface(pl.o());
                        if (b3 != 1) {
                            boolean isEmpty = mka.q.isEmpty();
                            TextView textView2 = this.d;
                            if (isEmpty) {
                                textView2.setText(qf6.M0(2131751665, null));
                            } else {
                                textView2.setText(qf6.M0(2131751076, null));
                            }
                        } else {
                            this.d.setText(qf6.M0(2131751069, null));
                        }
                        this.d.setTextSize(1, 18.0f);
                        this.d.setGravity(1);
                        linearLayout.addView(this.d, sye.t(-2, -2, 1, 0, 16, 0, 0));
                        usb usbVar = new usb(context);
                        this.e = usbVar;
                        usbVar.setFactory(new nm3(context, b4));
                        this.e.setInAnimation(context, R.anim.alpha_in);
                        this.e.setOutAnimation(context, R.anim.alpha_out);
                        linearLayout.addView(this.e, sye.t(-2, -2, 1, 20, 8, 20, 0));
                        TextView textView3 = new TextView(context);
                        textView3.setTextSize(1, 14.0f);
                        uub.X(textView3, wtb.Fi, null);
                        textView3.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
                        textView3.setGravity((!p0() ? 3 : 1) | 16);
                        textView3.setOnClickListener(new ov7(context, b5));
                        textView3.setVisibility(b3 != 2 ? 0 : 8);
                        textView3.setText(qf6.M0(2131750545, null));
                        frameLayout2.addView(textView3, sye.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                        ys9.b(textView3);
                        TextView textView4 = new TextView(context);
                        this.r = textView4;
                        textView4.setTextSize(1, 14.0f);
                        uub.X(this.r, wtb.D6, null);
                        this.r.setText(qf6.M0(2131747366, null));
                        this.r.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
                        pl.V3(this.r, false, 1.0f, true, false);
                        frameLayout2.addView(this.r, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                        iz7 iz7Var = new iz7(context, null);
                        this.f = iz7Var;
                        iz7Var.setText(qf6.M0(2131751073, null));
                        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                        this.h = editTextBoldCursor;
                        editTextBoldCursor.setInputType(524417);
                        this.h.setTextSize(1, 18.0f);
                        uub.X(this.h, i3, null);
                        this.h.setBackground(null);
                        this.h.setMaxLines(1);
                        this.h.setLines(1);
                        this.h.setGravity(!qf6.a0 ? 5 : 3);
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
                        uub.v(this.h, wtb.l6, null);
                        this.h.setCursorSize(pl.M(20.0f));
                        this.h.setCursorWidth(1.5f);
                        int M = pl.M(16.0f);
                        this.h.setPadding(M, M, M, M);
                        byte b7 = b;
                        this.h.setOnFocusChangeListener(new st0(this, b7));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(b7);
                        linearLayout2.addView(this.h, sye.l(1.0f, 0, -2));
                        ImageView imageView = new ImageView(context);
                        this.s = imageView;
                        imageView.setImageResource(R.drawable.msg_message);
                        uub.s(this.s, wtb.H6, null, PorterDuff.Mode.SRC_ATOP);
                        ImageView imageView2 = this.s;
                        int i4 = wtb.i6;
                        uub.R(imageView2, wtb.f0(getThemedColor(i4), 1, -1), null, uub.M(i4), getResourceProvider());
                        pl.V3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        this.h.addTextChangedListener(new qz(this, atomicBoolean, b6));
                        this.s.setOnClickListener(new sz5(this, atomicBoolean, (byte) 15));
                        linearLayout2.addView(this.s, sye.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                        this.f.addView(linearLayout2, sye.c(-2.0f, -1));
                        frameLayout3.addView(this.f, sye.t(-1, -2, 1, 32, 0, 32, 0));
                        this.h.setOnEditorActionListener(new j(this, (byte) 16));
                        this.h.addTextChangedListener(new p38(this, (byte) 0));
                        this.h.setCustomSelectionActionModeCallback(new q38((byte) 0));
                        ej6 ej6Var = new ej6((byte) 2, context, this);
                        this.n = ej6Var;
                        byte b8 = 4;
                        ej6Var.b(4, 10);
                        for (fm2 fm2Var : this.n.f) {
                            fm2Var.setShowSoftInputOnFocusCompat(!o0());
                            fm2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            fm2Var.setTextSize(1, 24.0f);
                            fm2Var.addTextChangedListener(new p38(this, (byte) 1));
                            fm2Var.setOnFocusChangeListener(new qu0(this, fm2Var, (byte) 3));
                        }
                        frameLayout3.addView(this.n, sye.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                        linearLayout.addView(frameLayout3, sye.t(-1, -2, 1, 0, 32, 0, 72));
                        if (b3 == 1) {
                            frameLayout2.setTag(Integer.valueOf(wtb.d6));
                        }
                        ss4 ss4Var = new ss4(this.resourceProvider, context, false);
                        this.x = ss4Var;
                        ys9.b(ss4Var);
                        frameLayout2.addView(this.x, sye.d(56, 56.0f, (qf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                        this.x.setOnClickListener(new ov7(this, b8));
                        u8c u8cVar = new u8c(context);
                        u8cVar.setTransformType(1);
                        u8cVar.setProgress(0.0f);
                        u8cVar.setColor(wtb.w0(null, wtb.O9, false));
                        u8cVar.setDrawBackground(false);
                        this.x.setContentDescription(qf6.M0(2131747968, null));
                        this.x.addView(u8cVar, sye.e(56, 56, 17));
                        ss4 ss4Var2 = this.x;
                        ss4Var2.a(ss4Var2);
                        y0();
                    }
                }
                i = 8;
                o79Var2.setVisibility(i);
                linearLayout.addView(this.a, sye.r(es7.E1, es7.E1, 1));
                TextView textView5 = new TextView(context);
                this.d = textView5;
                int i32 = wtb.G6;
                uub.X(textView5, i32, null);
                this.d.setTypeface(pl.o());
                if (b3 != 1) {
                }
                this.d.setTextSize(1, 18.0f);
                this.d.setGravity(1);
                linearLayout.addView(this.d, sye.t(-2, -2, 1, 0, 16, 0, 0));
                usb usbVar2 = new usb(context);
                this.e = usbVar2;
                usbVar2.setFactory(new nm3(context, b4));
                this.e.setInAnimation(context, R.anim.alpha_in);
                this.e.setOutAnimation(context, R.anim.alpha_out);
                linearLayout.addView(this.e, sye.t(-2, -2, 1, 20, 8, 20, 0));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 14.0f);
                uub.X(textView32, wtb.Fi, null);
                textView32.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
                textView32.setGravity((!p0() ? 3 : 1) | 16);
                textView32.setOnClickListener(new ov7(context, b5));
                textView32.setVisibility(b3 != 2 ? 0 : 8);
                textView32.setText(qf6.M0(2131750545, null));
                frameLayout2.addView(textView32, sye.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                ys9.b(textView32);
                TextView textView42 = new TextView(context);
                this.r = textView42;
                textView42.setTextSize(1, 14.0f);
                uub.X(this.r, wtb.D6, null);
                this.r.setText(qf6.M0(2131747366, null));
                this.r.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
                pl.V3(this.r, false, 1.0f, true, false);
                frameLayout2.addView(this.r, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                iz7 iz7Var2 = new iz7(context, null);
                this.f = iz7Var2;
                iz7Var2.setText(qf6.M0(2131751073, null));
                EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
                this.h = editTextBoldCursor2;
                editTextBoldCursor2.setInputType(524417);
                this.h.setTextSize(1, 18.0f);
                uub.X(this.h, i32, null);
                this.h.setBackground(null);
                this.h.setMaxLines(1);
                this.h.setLines(1);
                this.h.setGravity(!qf6.a0 ? 5 : 3);
                this.h.setSingleLine(true);
                byte b62 = 6;
                if (b3 != 1) {
                }
                this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.h.setTypeface(Typeface.DEFAULT);
                uub.v(this.h, wtb.l6, null);
                this.h.setCursorSize(pl.M(20.0f));
                this.h.setCursorWidth(1.5f);
                int M2 = pl.M(16.0f);
                this.h.setPadding(M2, M2, M2, M2);
                byte b72 = b;
                this.h.setOnFocusChangeListener(new st0(this, b72));
                LinearLayout linearLayout22 = new LinearLayout(context);
                linearLayout22.setOrientation(0);
                linearLayout22.setGravity(b72);
                linearLayout22.addView(this.h, sye.l(1.0f, 0, -2));
                ImageView imageView3 = new ImageView(context);
                this.s = imageView3;
                imageView3.setImageResource(R.drawable.msg_message);
                uub.s(this.s, wtb.H6, null, PorterDuff.Mode.SRC_ATOP);
                ImageView imageView22 = this.s;
                int i42 = wtb.i6;
                uub.R(imageView22, wtb.f0(getThemedColor(i42), 1, -1), null, uub.M(i42), getResourceProvider());
                pl.V3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                this.h.addTextChangedListener(new qz(this, atomicBoolean2, b62));
                this.s.setOnClickListener(new sz5(this, atomicBoolean2, (byte) 15));
                linearLayout22.addView(this.s, sye.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                this.f.addView(linearLayout22, sye.c(-2.0f, -1));
                frameLayout3.addView(this.f, sye.t(-1, -2, 1, 32, 0, 32, 0));
                this.h.setOnEditorActionListener(new j(this, (byte) 16));
                this.h.addTextChangedListener(new p38(this, (byte) 0));
                this.h.setCustomSelectionActionModeCallback(new q38((byte) 0));
                ej6 ej6Var2 = new ej6((byte) 2, context, this);
                this.n = ej6Var2;
                byte b82 = 4;
                ej6Var2.b(4, 10);
                while (r11 < r10) {
                }
                frameLayout3.addView(this.n, sye.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                linearLayout.addView(frameLayout3, sye.t(-1, -2, 1, 0, 32, 0, 72));
                if (b3 == 1) {
                }
                ss4 ss4Var3 = new ss4(this.resourceProvider, context, false);
                this.x = ss4Var3;
                ys9.b(ss4Var3);
                frameLayout2.addView(this.x, sye.d(56, 56.0f, (qf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.x.setOnClickListener(new ov7(this, b82));
                u8c u8cVar2 = new u8c(context);
                u8cVar2.setTransformType(1);
                u8cVar2.setProgress(0.0f);
                u8cVar2.setColor(wtb.w0(null, wtb.O9, false));
                u8cVar2.setDrawBackground(false);
                this.x.setContentDescription(qf6.M0(2131747968, null));
                this.x.addView(u8cVar2, sye.e(56, 56, 17));
                ss4 ss4Var22 = this.x;
                ss4Var22.a(ss4Var22);
                y0();
            }
        } else {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(qf6.M0(2131747371, null));
            frameLayout2.setTag(Integer.valueOf(wtb.a7));
            mc9 mc9Var = new mc9(context, null);
            this.c = mc9Var;
            mc9Var.y1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new ms((byte) 10, i2, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, sye.c(-1.0f, -1));
            mc9 mc9Var2 = this.c;
            q30 q30Var = new q30(this, context, (byte) 9);
            this.b = q30Var;
            mc9Var2.setAdapter(q30Var);
            this.c.setOnItemClickListener(new vj4(this, (byte) 16));
        }
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.n0) {
            if ((objArr.length == 0 || ((Boolean) objArr[0]).booleanValue()) && this.y == 0) {
                z0();
                q30 q30Var = this.b;
                if (q30Var != null) {
                    q30Var.f();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.a7));
        if (this.y != 0) {
            arrayList.add(new wub(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
        }
        arrayList.add(new wub(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G8));
        arrayList.add(new wub(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.E8));
        arrayList.add(new wub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.F8));
        arrayList.add(new wub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D6));
        arrayList.add(new wub(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.k6));
        arrayList.add(new wub(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l6));
        arrayList.add(new wub(this.c, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.c, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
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
            ej6 ej6Var = this.n;
            fm2[] fm2VarArr = ej6Var.f;
            if (i >= fm2VarArr.length) {
                ej6Var.postDelayed(new sp7(this, runnable, (byte) 21), (fm2VarArr.length * 75) + 350);
                return;
            } else {
                fm2 fm2Var = fm2VarArr[i];
                fm2Var.postDelayed(new m38(fm2Var, (byte) 0), i * 75);
                i++;
            }
        }
    }

    public final boolean o0() {
        if (!q0() || this.y == 0 || pl.Q1()) {
            return false;
        }
        Point point = pl.q;
        return point.x < point.y && !pl.C1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        fm2[] fm2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        o79 o79Var = this.a;
        if (o79Var != null) {
            if (!pl.O1()) {
                Point point = pl.q;
                if (point.x < point.y) {
                    i = 0;
                    o79Var.setVisibility(i);
                }
            }
            i = 8;
            o79Var.setVisibility(i);
        }
        ej6 ej6Var = this.n;
        if (ej6Var == null || (fm2VarArr = ej6Var.f) == null) {
            return;
        }
        for (fm2 fm2Var : fm2VarArr) {
            fm2Var.setShowSoftInputOnFocusCompat(!o0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y != 0) {
            return true;
        }
        es7.e().b(this, es7.n0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            es7.e().n(this, es7.n0);
        }
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        pl.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.b;
        if (q30Var != null) {
            q30Var.f();
        }
        if (this.y != 0 && !o0()) {
            pl.f3(new k38(this, (byte) 6), 200L);
        }
        pl.X2(getParentActivity(), this.classGuid);
        if (o0()) {
            pl.v1(this.fragmentView);
            pl.Y2(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            EditTextBoldCursor editTextBoldCursor = this.h;
            if (editTextBoldCursor != null) {
                uub.l(editTextBoldCursor, 30, wtb.l6, null);
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        return (b == 1 && this.E) || ((b == 2 || b == 3) && mka.p == 1);
    }

    public final boolean q0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && mka.p == 0);
    }

    public final /* synthetic */ void r0(fv7 fv7Var, int i) {
        int value = fv7Var.getValue();
        if (value == 0) {
            mka.w = 0;
        } else if (value == 1) {
            mka.w = 60;
        } else if (value == 2) {
            mka.w = es7.W4;
        } else if (value == 3) {
            mka.w = 3600;
        } else if (value == 4) {
            mka.w = 18000;
        }
        this.b.g(i);
        ygc.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qf6.M0(2131751390, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131751389, null);
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.j(qf6.M0(2131751388, null), new bq6(this, (byte) 28));
                qdVar.show();
                uub.X((TextView) qdVar.c(-1), wtb.q7, null);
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
                    String M02 = qf6.M0(2131753785, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M02;
                    fv7 fv7Var = new fv7(getParentActivity(), null);
                    fv7Var.setMinValue(0);
                    fv7Var.setMaxValue(4);
                    int i2 = mka.w;
                    if (i2 == 0) {
                        fv7Var.setValue(0);
                    } else if (i2 == 60) {
                        fv7Var.setValue(1);
                    } else if (i2 == 300) {
                        fv7Var.setValue(2);
                    } else if (i2 == 3600) {
                        fv7Var.setValue(3);
                    } else if (i2 == 18000) {
                        fv7Var.setValue(4);
                    }
                    fv7Var.setFormatter(new rt7((byte) 18));
                    alertDialog$Builder2.n(fv7Var);
                    alertDialog$Builder2.g(qf6.M0(2131751311, null), new kf((Object) this, (Object) fv7Var, i, (byte) 12));
                    showDialog(qdVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                mka.B = !mka.B;
                ygc.h(this.currentAccount).u(false);
                ((uqb) view).setChecked(mka.B);
                return;
            }
            if (i == this.O) {
                mka.y = !mka.y;
                ygc.h(this.currentAccount).u(false);
                ((uqb) view).setChecked(mka.y);
                es7.e().k(es7.n0, Boolean.FALSE);
                if (mka.y) {
                    return;
                }
                rj.r0(this, null, qf6.M0(2131745557, null), null);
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
                ygc.h(this.currentAccount).u(false);
                ((uqb) view).setChecked(D.V());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                sa saVar = new sa(b, view, U);
                e75 e75Var = D2.c;
                if (e75Var == null) {
                    saVar.a(Boolean.FALSE);
                } else {
                    e75.i.execute(new i71((Object) e75Var, e75Var.l(), z2, (Object) new xl3(saVar, (byte) 13), (byte) 1));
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
            for (fm2 fm2Var : this.n.f) {
                fm2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        pl.C3(q0() ? 10.0f : 4.0f, q0() ? this.n : this.f, new k38(this, (byte) 3));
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
                pl.T3(this.r, true);
                for (fm2 fm2Var : this.n.f) {
                    fm2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new k38(this, (byte) 0));
                return;
            }
            boolean isEmpty = mka.q.isEmpty();
            try {
                mka.u = new byte[16];
                Utilities.b.nextBytes(mka.u);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(mka.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(mka.u, 0, bArr, bytes.length + 16, 16);
                mka.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                ve4.g(e, true);
            }
            mka.y = true;
            mka.p = this.E ? 1 : 0;
            mka.x();
            this.h.clearFocus();
            pl.v1(this.h);
            for (fm2 fm2Var2 : this.n.f) {
                fm2Var2.clearFocus();
                pl.v1(fm2Var2);
            }
            this.w.setEditText(null);
            m0(new l38(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = mka.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), qf6.a0("TooManyTries", null, 2131743674, qf6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (fm2 fm2Var3 : this.n.f) {
                    fm2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            if (!mka.g(code)) {
                mka.r();
                this.h.setText("");
                for (fm2 fm2Var4 : this.n.f) {
                    fm2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            mka.t = 0;
            mka.x();
            this.h.clearFocus();
            pl.v1(this.h);
            for (fm2 fm2Var5 : this.n.f) {
                fm2Var5.clearFocus();
                pl.v1(fm2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                m0(new k38(this, (byte) 1));
            } else {
                m0(new k38(this, (byte) 2));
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
        this.d.setText(qf6.M0(2131751772, null));
        this.e.setText(pl.U2(qf6.M0(2131747370, null)));
        this.G = q0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (fm2 fm2Var : this.n.f) {
            fm2Var.setText("");
        }
        x0();
        this.F = true;
    }

    public final void w0(boolean z, boolean z2) {
        if (z) {
            pl.v1(this.fragmentView);
            pl.Y2(getParentActivity(), this.classGuid);
        } else {
            pl.B2(getParentActivity(), this.classGuid);
        }
        if (!z2) {
            this.w.setVisibility(z ? 0 : 8);
            this.w.setAlpha(z ? 1.0f : 0.0f);
            this.w.setTranslationY(z ? 0.0f : pl.M(230.0f));
            this.fragmentView.requestLayout();
            return;
        }
        if (!z) {
            r2 = 1.0f;
            r1 = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(r2, r1).setDuration(150L);
        duration.setInterpolator(z ? k63.f : gv3.e);
        duration.addUpdateListener(new mt7(this, (byte) 3));
        duration.addListener(new ai4((byte) 18, this, z));
        duration.start();
    }

    public final void x0() {
        if (q0()) {
            this.n.f[0].requestFocus();
            if (o0()) {
                return;
            }
            pl.G3(this.n.f[0]);
            return;
        }
        if (p0()) {
            this.h.requestFocus();
            pl.G3(this.h);
        }
    }

    public final void y0() {
        String charSequence;
        byte b = this.y;
        if (b == 2) {
            charSequence = qf6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = qf6.M0(2131742828, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = qf6.M0(!this.E ? 2131751664 : 2131751663, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(qf6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(qf6.M0(2131742828, null));
        } else if (!this.F) {
            this.e.a(qf6.M0(this.E ? 2131751663 : 2131751664, null), z, false);
        }
        if (q0()) {
            pl.V3(this.n, true, 1.0f, true, z);
            pl.V3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            pl.V3(this.n, false, 1.0f, true, z);
            pl.V3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            l38 l38Var = new l38(this, z, b2);
            this.U = l38Var;
            pl.f3(l38Var, 3000L);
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
            if (new ek0(new dk0(org.telegram.messenger.a.b, (byte) 0)).a(15) == 0) {
                Typeface typeface = pl.a;
                if (((KeyguardManager) org.telegram.messenger.a.b.getSystemService("keyguard")).isKeyguardSecure()) {
                    int i = this.Q;
                    this.Q = i + 1;
                    this.fingerprintRow = i;
                }
            }
        } catch (Throwable th) {
            ve4.g(th, true);
        }
        int i2 = this.Q;
        this.autoLockRow = i2;
        this.Q = i2 + 2;
        this.I = i2 + 1;
        if (getMessagesController().n4.w0.f) {
            int i3 = this.Q;
            this.J = i3;
            this.Q = i3 + 2;
            this.K = i3 + 1;
            if (e75.i(org.telegram.messenger.a.b)) {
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
