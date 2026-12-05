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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class PasscodeActivity extends org.telegram.ui.ActionBar.e implements nt7 {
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
    public s7 R;
    public boolean S;
    public final s48 T;
    public t48 U;
    public fa6 V;
    public vh4 W;
    public x89 a;
    private int autoLockRow;
    public q30 b;
    public td9 c;
    private int changePasscodeRow;
    public TextView d;
    private int disablePasscodeRow;
    public hub e;
    public q08 f;
    private int fingerprintRow;
    public EditTextBoldCursor h;
    public oj6 n;
    public TextView r;
    public ImageView s;
    public j73 w;
    public at4 x;
    public final byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public PasscodeActivity(int i) {
        super(null);
        this.E = false;
        this.F = false;
        this.T = new s48(this, (byte) 5);
        this.y = i;
    }

    public static org.telegram.ui.ActionBar.e n0() {
        return !tla.q.isEmpty() ? new PasscodeActivity(2) : new v8(6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.I6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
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
        b8 b8Var;
        byte b = 16;
        hw5 hw5Var = new hw5(this, b);
        nsa nsaVar = this.simpleActionBar;
        byte b2 = 0;
        boolean z = false;
        boolean z2 = false;
        if (nsaVar != null) {
            nsaVar.setBackButtonImage(R.drawable.ic_ab_back);
            this.simpleActionBar.setActionBarMenuOnItemClick(hw5Var);
        } else {
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            this.actionBar.setAllowOverlayTitle(false);
            this.actionBar.setActionBarMenuOnItemClick(hw5Var);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        byte b3 = this.y;
        int i2 = 1;
        if (b3 == 0) {
            frameLayout = frameLayout2;
        } else {
            ScrollView scrollView = new ScrollView(context);
            scrollView.addView(frameLayout2, j0f.c(-2.0f, -1));
            scrollView.setFillViewport(true);
            frameLayout = scrollView;
        }
        v48 v48Var = new v48(this, context, frameLayout, b2);
        byte b4 = 2;
        v48Var.setDelegate(new ww0(this, b4));
        this.fragmentView = v48Var;
        v48Var.addView(frameLayout, j0f.l(1.0f, -1, 0));
        j73 j73Var = new j73(context);
        this.w = j73Var;
        j73Var.setVisibility(o0() ? 0 : 8);
        v48Var.addView(this.w, j0f.o(-1, rt7.G3));
        if (b3 == 0) {
            setHasOwnBackground(true);
            this.simpleActionBar.setTitle(ag6.M0(2131747331, null));
            frameLayout2.setTag(Integer.valueOf(lvb.a7));
            td9 td9Var = new td9(context, null);
            this.c = td9Var;
            td9Var.x1();
            this.c.setSectionsDrawBackground(true);
            this.c.setLayoutManager(new ms((byte) 10, i2, z ? 1 : 0));
            this.c.setVerticalScrollBarEnabled(false);
            this.c.setItemAnimator(null);
            this.c.setLayoutAnimation(null);
            frameLayout2.addView(this.c, j0f.c(-1.0f, -1));
            td9 td9Var2 = this.c;
            q30 q30Var = new q30(this, context, (byte) 9);
            this.b = q30Var;
            td9Var2.setAdapter(q30Var);
            this.c.setOnItemClickListener(new fk4(this, (byte) 16));
        } else if (b3 == 1 || b3 == 2 || b3 == 3) {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            if (aVar != null) {
                jwb.h(lvb.d6, null, aVar);
                this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
                jwb.l(this.actionBar, 1, lvb.G6, null);
                jwb.l(this.actionBar, 3, lvb.u8, null);
                this.actionBar.setCastShadows(false);
                r6 w = this.actionBar.w();
                if (b3 == 1) {
                    s7 a = w.a(0, R.drawable.ic_ab_other);
                    this.R = a;
                    b8Var = a.e(1, R.drawable.msg_permissions, ag6.M0(2131747327, null));
                } else {
                    b8Var = null;
                }
                this.actionBar.setActionBarMenuOnItemClick(new w48(this, b8Var, z2 ? 1 : 0));
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            frameLayout2.addView(linearLayout, j0f.c(-1.0f, -1));
            x89 x89Var = new x89(context);
            this.a = x89Var;
            x89Var.setFocusable(false);
            this.a.f(R.raw.tsv_setup_intro, rt7.E1, rt7.E1, null);
            this.a.setAutoRepeat(false);
            this.a.d();
            x89 x89Var2 = this.a;
            if (!pl.O1()) {
                Point point = pl.q;
                if (point.x < point.y) {
                    i = 0;
                    x89Var2.setVisibility(i);
                    linearLayout.addView(this.a, j0f.r(rt7.E1, rt7.E1, 1));
                    TextView textView = new TextView(context);
                    this.d = textView;
                    int i3 = lvb.G6;
                    jwb.X(textView, i3, null);
                    this.d.setTypeface(pl.o());
                    if (b3 != 1) {
                        boolean isEmpty = tla.q.isEmpty();
                        TextView textView2 = this.d;
                        if (isEmpty) {
                            textView2.setText(ag6.M0(2131751665, null));
                        } else {
                            textView2.setText(ag6.M0(2131751076, null));
                        }
                    } else {
                        this.d.setText(ag6.M0(2131751069, null));
                    }
                    this.d.setTextSize(1, 18.0f);
                    this.d.setGravity(1);
                    linearLayout.addView(this.d, j0f.t(-2, -2, 1, 0, 16, 0, 0));
                    hub hubVar = new hub(context);
                    this.e = hubVar;
                    hubVar.setFactory(new mm3(context, b4));
                    this.e.setInAnimation(context, R.anim.alpha_in);
                    this.e.setOutAnimation(context, R.anim.alpha_out);
                    linearLayout.addView(this.e, j0f.t(-2, -2, 1, 20, 8, 20, 0));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 14.0f);
                    jwb.X(textView3, lvb.Fi, null);
                    textView3.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
                    textView3.setGravity((!p0() ? 3 : 1) | 16);
                    textView3.setOnClickListener(new is7(context, (byte) 4));
                    textView3.setVisibility(b3 != 2 ? 0 : 8);
                    textView3.setText(ag6.M0(2131750545, null));
                    frameLayout2.addView(textView3, j0f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    du9.d(textView3);
                    TextView textView4 = new TextView(context);
                    this.r = textView4;
                    textView4.setTextSize(1, 14.0f);
                    jwb.X(this.r, lvb.D6, null);
                    this.r.setText(ag6.M0(2131747326, null));
                    this.r.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
                    pl.V3(this.r, false, 1.0f, true, false);
                    frameLayout2.addView(this.r, j0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
                    q08 q08Var = new q08(context, null);
                    this.f = q08Var;
                    q08Var.setText(ag6.M0(2131751073, null));
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.h = editTextBoldCursor;
                    editTextBoldCursor.setInputType(524417);
                    this.h.setTextSize(1, 18.0f);
                    jwb.X(this.h, i3, null);
                    this.h.setBackground(null);
                    this.h.setMaxLines(1);
                    this.h.setLines(1);
                    this.h.setGravity(!ag6.a0 ? 5 : 3);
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
                    jwb.v(this.h, lvb.l6, null);
                    this.h.setCursorSize(pl.M(20.0f));
                    this.h.setCursorWidth(1.5f);
                    int M = pl.M(16.0f);
                    this.h.setPadding(M, M, M, M);
                    this.h.setOnFocusChangeListener(new st0(this, b));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(16);
                    linearLayout2.addView(this.h, j0f.l(1.0f, 0, -2));
                    ImageView imageView = new ImageView(context);
                    this.s = imageView;
                    imageView.setImageResource(R.drawable.msg_message);
                    jwb.s(this.s, lvb.H6, null, PorterDuff.Mode.SRC_ATOP);
                    ImageView imageView2 = this.s;
                    int i4 = lvb.i6;
                    jwb.R(imageView2, lvb.f0(getThemedColor(i4), 1, -1), null, jwb.M(i4), getResourceProvider());
                    pl.V3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    this.h.addTextChangedListener(new qz(this, atomicBoolean, b5));
                    this.s.setOnClickListener(new cy5(this, atomicBoolean, (byte) 16));
                    linearLayout2.addView(this.s, j0f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
                    this.f.addView(linearLayout2, j0f.c(-2.0f, -1));
                    frameLayout3.addView(this.f, j0f.t(-1, -2, 1, 32, 0, 32, 0));
                    this.h.setOnEditorActionListener(new s6(this, (byte) 15));
                    this.h.addTextChangedListener(new x48(this, (byte) 0));
                    this.h.setCustomSelectionActionModeCallback(new y48((byte) 0));
                    oj6 oj6Var = new oj6((byte) 2, context, this);
                    this.n = oj6Var;
                    oj6Var.b(4, 10);
                    for (em2 em2Var : this.n.f) {
                        em2Var.setShowSoftInputOnFocusCompat(!o0());
                        em2Var.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        em2Var.setTextSize(1, 24.0f);
                        em2Var.addTextChangedListener(new x48(this, (byte) 1));
                        em2Var.setOnFocusChangeListener(new qu0(this, em2Var, (byte) 3));
                    }
                    frameLayout3.addView(this.n, j0f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
                    linearLayout.addView(frameLayout3, j0f.t(-1, -2, 1, 0, 32, 0, 72));
                    if (b3 == 1) {
                        frameLayout2.setTag(Integer.valueOf(lvb.d6));
                    }
                    at4 at4Var = new at4(this.resourceProvider, context, false);
                    this.x = at4Var;
                    du9.d(at4Var);
                    frameLayout2.addView(this.x, j0f.d(56, 56.0f, (!ag6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.x.setOnClickListener(new is7(this, (byte) 5));
                    iac iacVar = new iac(context);
                    iacVar.setTransformType(1);
                    iacVar.setProgress(0.0f);
                    iacVar.setColor(lvb.w0(null, lvb.O9, false));
                    iacVar.setDrawBackground(false);
                    this.x.setContentDescription(ag6.M0(2131747928, null));
                    this.x.addView(iacVar, j0f.e(56, 56, 17));
                    at4 at4Var2 = this.x;
                    at4Var2.a(at4Var2);
                    y0();
                }
            }
            i = 8;
            x89Var2.setVisibility(i);
            linearLayout.addView(this.a, j0f.r(rt7.E1, rt7.E1, 1));
            TextView textView5 = new TextView(context);
            this.d = textView5;
            int i32 = lvb.G6;
            jwb.X(textView5, i32, null);
            this.d.setTypeface(pl.o());
            if (b3 != 1) {
            }
            this.d.setTextSize(1, 18.0f);
            this.d.setGravity(1);
            linearLayout.addView(this.d, j0f.t(-2, -2, 1, 0, 16, 0, 0));
            hub hubVar2 = new hub(context);
            this.e = hubVar2;
            hubVar2.setFactory(new mm3(context, b4));
            this.e.setInAnimation(context, R.anim.alpha_in);
            this.e.setOutAnimation(context, R.anim.alpha_out);
            linearLayout.addView(this.e, j0f.t(-2, -2, 1, 20, 8, 20, 0));
            TextView textView32 = new TextView(context);
            textView32.setTextSize(1, 14.0f);
            jwb.X(textView32, lvb.Fi, null);
            textView32.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
            textView32.setGravity((!p0() ? 3 : 1) | 16);
            textView32.setOnClickListener(new is7(context, (byte) 4));
            textView32.setVisibility(b3 != 2 ? 0 : 8);
            textView32.setText(ag6.M0(2131750545, null));
            frameLayout2.addView(textView32, j0f.d(-1, 56.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            du9.d(textView32);
            TextView textView42 = new TextView(context);
            this.r = textView42;
            textView42.setTextSize(1, 14.0f);
            jwb.X(this.r, lvb.D6, null);
            this.r.setText(ag6.M0(2131747326, null));
            this.r.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
            pl.V3(this.r, false, 1.0f, true, false);
            frameLayout2.addView(this.r, j0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
            q08 q08Var2 = new q08(context, null);
            this.f = q08Var2;
            q08Var2.setText(ag6.M0(2131751073, null));
            EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
            this.h = editTextBoldCursor2;
            editTextBoldCursor2.setInputType(524417);
            this.h.setTextSize(1, 18.0f);
            jwb.X(this.h, i32, null);
            this.h.setBackground(null);
            this.h.setMaxLines(1);
            this.h.setLines(1);
            this.h.setGravity(!ag6.a0 ? 5 : 3);
            this.h.setSingleLine(true);
            byte b52 = 6;
            if (b3 != 1) {
            }
            this.h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.h.setTypeface(Typeface.DEFAULT);
            jwb.v(this.h, lvb.l6, null);
            this.h.setCursorSize(pl.M(20.0f));
            this.h.setCursorWidth(1.5f);
            int M2 = pl.M(16.0f);
            this.h.setPadding(M2, M2, M2, M2);
            this.h.setOnFocusChangeListener(new st0(this, b));
            LinearLayout linearLayout22 = new LinearLayout(context);
            linearLayout22.setOrientation(0);
            linearLayout22.setGravity(16);
            linearLayout22.addView(this.h, j0f.l(1.0f, 0, -2));
            ImageView imageView3 = new ImageView(context);
            this.s = imageView3;
            imageView3.setImageResource(R.drawable.msg_message);
            jwb.s(this.s, lvb.H6, null, PorterDuff.Mode.SRC_ATOP);
            ImageView imageView22 = this.s;
            int i42 = lvb.i6;
            jwb.R(imageView22, lvb.f0(getThemedColor(i42), 1, -1), null, jwb.M(i42), getResourceProvider());
            pl.V3(this.s, (b3 == 1 || this.F) ? false : true, 0.1f, true, false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.h.addTextChangedListener(new qz(this, atomicBoolean2, b52));
            this.s.setOnClickListener(new cy5(this, atomicBoolean2, (byte) 16));
            linearLayout22.addView(this.s, j0f.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
            this.f.addView(linearLayout22, j0f.c(-2.0f, -1));
            frameLayout3.addView(this.f, j0f.t(-1, -2, 1, 32, 0, 32, 0));
            this.h.setOnEditorActionListener(new s6(this, (byte) 15));
            this.h.addTextChangedListener(new x48(this, (byte) 0));
            this.h.setCustomSelectionActionModeCallback(new y48((byte) 0));
            oj6 oj6Var2 = new oj6((byte) 2, context, this);
            this.n = oj6Var2;
            oj6Var2.b(4, 10);
            while (r10 < r7) {
            }
            frameLayout3.addView(this.n, j0f.d(-2, -2.0f, 1, 40.0f, 10.0f, 40.0f, 0.0f));
            linearLayout.addView(frameLayout3, j0f.t(-1, -2, 1, 0, 32, 0, 72));
            if (b3 == 1) {
            }
            at4 at4Var3 = new at4(this.resourceProvider, context, false);
            this.x = at4Var3;
            du9.d(at4Var3);
            frameLayout2.addView(this.x, j0f.d(56, 56.0f, (!ag6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
            this.x.setOnClickListener(new is7(this, (byte) 5));
            iac iacVar2 = new iac(context);
            iacVar2.setTransformType(1);
            iacVar2.setProgress(0.0f);
            iacVar2.setColor(lvb.w0(null, lvb.O9, false));
            iacVar2.setDrawBackground(false);
            this.x.setContentDescription(ag6.M0(2131747928, null));
            this.x.addView(iacVar2, j0f.e(56, 56, 17));
            at4 at4Var22 = this.x;
            at4Var22.a(at4Var22);
            y0();
        }
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.p0) {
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
    public final td9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.a7));
        if (this.y != 0) {
            arrayList.add(new lwb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.s8));
        }
        arrayList.add(new lwb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G8));
        arrayList.add(new lwb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.E8));
        arrayList.add(new lwb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.F8));
        arrayList.add(new lwb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.D6));
        arrayList.add(new lwb(this.h, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.k6));
        arrayList.add(new lwb(this.h, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l6));
        arrayList.add(new lwb(this.c, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.M6));
        arrayList.add(new lwb(this.c, 0, new Class[]{hsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, lvb.N6));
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
            oj6 oj6Var = this.n;
            em2[] em2VarArr = oj6Var.f;
            if (i >= em2VarArr.length) {
                oj6Var.postDelayed(new s38(this, runnable, (byte) 1), (em2VarArr.length * 75) + 350);
                return;
            } else {
                em2 em2Var = em2VarArr[i];
                em2Var.postDelayed(new u48(em2Var, (byte) 0), i * 75);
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
        em2[] em2VarArr;
        int i;
        super.onConfigurationChanged(configuration);
        w0(o0(), false);
        x89 x89Var = this.a;
        if (x89Var != null) {
            if (!pl.O1()) {
                Point point = pl.q;
                if (point.x < point.y) {
                    i = 0;
                    x89Var.setVisibility(i);
                }
            }
            i = 8;
            x89Var.setVisibility(i);
        }
        oj6 oj6Var = this.n;
        if (oj6Var == null || (em2VarArr = oj6Var.f) == null) {
            return;
        }
        for (em2 em2Var : em2VarArr) {
            em2Var.setShowSoftInputOnFocusCompat(!o0());
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        z0();
        if (this.y != 0) {
            return true;
        }
        rt7.e().b(this, rt7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.y == 0) {
            rt7.e().n(this, rt7.p0);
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
            pl.f3(new s48(this, (byte) 6), 200L);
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
                jwb.l(editTextBoldCursor, 30, lvb.l6, null);
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
        return (b == 1 && this.E) || ((b == 2 || b == 3) && tla.p == 1);
    }

    public final boolean q0() {
        byte b = this.y;
        return (b == 1 && !this.E) || ((b == 2 || b == 3) && tla.p == 0);
    }

    public final /* synthetic */ void r0(pw7 pw7Var, int i) {
        int value = pw7Var.getValue();
        if (value == 0) {
            tla.w = 0;
        } else if (value == 1) {
            tla.w = 60;
        } else if (value == 2) {
            tla.w = rt7.W4;
        } else if (value == 3) {
            tla.w = 3600;
        } else if (value == 4) {
            tla.w = 18000;
        }
        this.b.g(i);
        nic.h(this.currentAccount).u(false);
    }

    public final void s0(int i, View view) {
        if (view.isEnabled()) {
            if (i == this.disablePasscodeRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ag6.M0(2131751390, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131751389, null);
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.j(ag6.M0(2131751388, null), new mq6(this, (byte) 28));
                qdVar.show();
                jwb.X((TextView) qdVar.c(-1), lvb.q7, null);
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
                    String M02 = ag6.M0(2131753785, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M02;
                    pw7 pw7Var = new pw7(getParentActivity(), null);
                    pw7Var.setMinValue(0);
                    pw7Var.setMaxValue(4);
                    int i2 = tla.w;
                    if (i2 == 0) {
                        pw7Var.setValue(0);
                    } else if (i2 == 60) {
                        pw7Var.setValue(1);
                    } else if (i2 == 300) {
                        pw7Var.setValue(2);
                    } else if (i2 == 3600) {
                        pw7Var.setValue(3);
                    } else if (i2 == 18000) {
                        pw7Var.setValue(4);
                    }
                    pw7Var.setFormatter(new ms7((byte) 23));
                    alertDialog$Builder2.n(pw7Var);
                    alertDialog$Builder2.g(ag6.M0(2131751311, null), new kf((Object) this, (Object) pw7Var, i, (byte) 12));
                    showDialog(qdVar2);
                    return;
                }
                return;
            }
            if (i == this.fingerprintRow) {
                tla.B = !tla.B;
                nic.h(this.currentAccount).u(false);
                ((hsb) view).setChecked(tla.B);
                return;
            }
            if (i == this.O) {
                tla.y = !tla.y;
                nic.h(this.currentAccount).u(false);
                ((hsb) view).setChecked(tla.y);
                rt7.e().k(rt7.p0, Boolean.FALSE);
                if (tla.y) {
                    return;
                }
                rj.r0(this, null, ag6.M0(2131745516, null), null);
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
                nic.h(this.currentAccount).u(false);
                ((hsb) view).setChecked(D.V());
                return;
            }
            if (i == this.L) {
                org.telegram.ui.Wallet.c D2 = org.telegram.ui.Wallet.c.D(this.currentAccount);
                boolean U = D2.U();
                boolean z2 = !U;
                sa saVar = new sa(b, view, U);
                m75 m75Var = D2.c;
                if (m75Var == null) {
                    saVar.a(Boolean.FALSE);
                } else {
                    m75.i.execute(new i71((Object) m75Var, m75Var.l(), z2, (Object) new wl3(saVar, (byte) 13), (byte) 1));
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
            for (em2 em2Var : this.n.f) {
                em2Var.B(1.0f);
            }
        } else {
            this.f.a(1.0f);
        }
        pl.C3(q0() ? 10.0f : 4.0f, q0() ? this.n : this.f, new s48(this, (byte) 3));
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
                for (em2 em2Var : this.n.f) {
                    em2Var.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                this.h.setText("");
                t0();
                this.n.removeCallbacks(this.T);
                this.n.post(new s48(this, (byte) 0));
                return;
            }
            boolean isEmpty = tla.q.isEmpty();
            try {
                tla.u = new byte[16];
                Utilities.b.nextBytes(tla.u);
                byte[] bytes = this.G.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length + 32;
                byte[] bArr = new byte[length];
                System.arraycopy(tla.u, 0, bArr, 0, 16);
                System.arraycopy(bytes, 0, bArr, 16, bytes.length);
                System.arraycopy(tla.u, 0, bArr, bytes.length + 16, 16);
                tla.q = Utilities.f(Utilities.o(length, bArr));
            } catch (Exception e) {
                ef4.g(e, true);
            }
            tla.y = true;
            tla.p = this.E ? 1 : 0;
            tla.x();
            this.h.clearFocus();
            pl.v1(this.h);
            for (em2 em2Var2 : this.n.f) {
                em2Var2.clearFocus();
                pl.v1(em2Var2);
            }
            this.w.setEditText(null);
            m0(new t48(this, isEmpty, objArr == true ? 1 : 0));
            return;
        }
        if (b == 2 || b == 3) {
            long j = tla.r;
            if (j > 0) {
                Toast.makeText(getParentActivity(), ag6.a0("TooManyTries", null, 2131743631, ag6.G(Math.max(1, (int) Math.ceil(j / 1000.0d)), "Seconds", new Object[0])), 0).show();
                for (em2 em2Var3 : this.n.f) {
                    em2Var3.setText("");
                }
                this.h.setText("");
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            if (!tla.g(code)) {
                tla.r();
                this.h.setText("");
                for (em2 em2Var4 : this.n.f) {
                    em2Var4.setText("");
                }
                if (q0()) {
                    this.n.f[0].requestFocus();
                }
                t0();
                return;
            }
            tla.t = 0;
            tla.x();
            this.h.clearFocus();
            pl.v1(this.h);
            for (em2 em2Var5 : this.n.f) {
                em2Var5.clearFocus();
                pl.v1(em2Var5);
            }
            this.w.setEditText(null);
            if (b == 3) {
                m0(new s48(this, (byte) 1));
            } else {
                m0(new s48(this, (byte) 2));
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
        s7 s7Var = this.R;
        if (s7Var != null) {
            s7Var.setVisibility(8);
        }
        this.d.setText(ag6.M0(2131751772, null));
        this.e.setText(pl.U2(ag6.M0(2131747330, null)));
        this.G = q0() ? this.n.getCode() : this.h.getText().toString();
        this.h.setText("");
        this.h.setInputType(524417);
        for (em2 em2Var : this.n.f) {
            em2Var.setText("");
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
        duration.setInterpolator(z ? j63.f : hv3.e);
        duration.addUpdateListener(new pd6(this, (byte) 7));
        duration.addListener(new ki4((byte) 18, this, z));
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
            charSequence = ag6.M0(2131751068, null);
        } else if (b == 3) {
            charSequence = ag6.M0(2131742785, null);
        } else if (this.F) {
            charSequence = this.e.getCurrentView().getText().toString();
        } else {
            charSequence = ag6.M0(!this.E ? 2131751664 : 2131751663, null);
        }
        byte b2 = 1;
        boolean z = (this.e.getCurrentView().getText().equals(charSequence) || TextUtils.isEmpty(this.e.getCurrentView().getText())) ? false : true;
        if (b == 2) {
            this.e.a(ag6.M0(2131751068, null), z, false);
        } else if (b == 3) {
            this.e.setText(ag6.M0(2131742785, null));
        } else if (!this.F) {
            this.e.a(ag6.M0(this.E ? 2131751663 : 2131751664, null), z, false);
        }
        if (q0()) {
            pl.V3(this.n, true, 1.0f, true, z);
            pl.V3(this.f, false, 1.0f, true, z);
        } else if (p0()) {
            pl.V3(this.n, false, 1.0f, true, z);
            pl.V3(this.f, true, 1.0f, true, z);
        }
        if (p0()) {
            t48 t48Var = new t48(this, z, b2);
            this.U = t48Var;
            pl.f3(t48Var, 3000L);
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
            ef4.g(th, true);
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
            if (m75.i(org.telegram.messenger.a.b)) {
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
