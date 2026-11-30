// default package

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e19 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public pia K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public c19 b;
    public w76 c;
    public LinearLayout d;
    public kga[] e;
    public fpb[] f;
    public oqb h;
    public oqb n;
    public fpa r;
    public w59[] s;
    public int w;
    public y09 x;
    public String y;

    public e19() {
        super(null);
        this.e = new kga[3];
        this.f = new fpb[2];
        this.s = new w59[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new z09(this, (byte) 0);
        this.K = new pia(y09.i);
        this.J = true;
    }

    public final void Y(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(e3d.l(editTextBoldCursor.getText().toString())) || e3d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new p18(this, (byte) 22));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                vsb.X(this.h.getTextView(), z2 ? xrb.q6 : xrb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void Z(int i, boolean z, yg7 yg7Var) {
        w59[] w59VarArr = this.s;
        fpb[] fpbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) v43.f).setDuration(250L);
                if (yg7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(yg7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                fpbVarArr[0].setVisibility(0);
                fpbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                fpbVarArr[0].setVisibility(8);
                fpbVarArr[1].setVisibility(0);
                fpbVarArr[1].setText(xd6.M0(2131743424, null) + "\n\n" + xd6.M0(2131743423, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                fpbVarArr[0].setVisibility(8);
                fpbVarArr[1].setVisibility(0);
                fpbVarArr[1].setText(xd6.M0(2131743419, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            w59VarArr[0].a(this.w == 1, z);
            w59VarArr[1].a(this.w == 2, z);
            w59VarArr[2].a(this.w == 3, z);
            Y(z);
        }
    }

    public final void a0(Context context, String str) {
        z19 z19Var = new z19(context, xd6.M0(2131745168, null), str, xd6.M0(2131746223, null), true);
        z19Var.q1.setImageBitmap(ekb.e(hl.M(60.0f), hl.M(60.0f), hl.w2(null, R.raw.qr_dog)));
        showDialog(z19Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.h7));
        hashSet.add(Integer.valueOf(xrb.g7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0() {
        String str;
        kga[] kgaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        y09 y09Var = null;
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            try {
                str = primaryClip.getItemAt(0).coerceToText(this.fragmentView.getContext()).toString();
            } catch (Exception unused) {
            }
            if (TextUtils.equals(str, this.y)) {
                this.x = null;
                this.y = str;
                if (str != null) {
                    try {
                        y09Var = y09.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (y09Var != null && y09Var.g()) {
                        this.x = y09Var;
                    }
                }
                y09 y09Var2 = this.x;
                oqb oqbVar = this.n;
                if (y09Var2 != null) {
                    if (oqbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        kgaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (oqbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    kgaVarArr[2].setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        str = null;
        if (TextUtils.equals(str, this.y)) {
        }
    }

    public final void c0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = xrb.w0(null, xrb.s8, false)) != this.N) {
                this.N = w0;
                hl.v3(this.b, w0);
            }
            if (this.a == null) {
                return;
            }
            xrb.u0(xrb.H6);
            xrb.u0(xrb.G6);
            xrb.u0(xrb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    vsb.l(editTextBoldCursor, 34, xrb.H6, null);
                    vsb.v(this.a[i], xrb.G6, null);
                    vsb.z(this.a[i], xrb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        fpb[] fpbVarArr = this.f;
        pia piaVar = this.K;
        kga[] kgaVarArr = this.e;
        w59[] w59VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(xd6.M0(2131746323, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        zm5 zm5Var = this.parentLayout;
        final byte b2 = 0;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 6));
        this.r = this.simpleActionBar.t(xd6.M0(2131745666, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new w76(context);
        c19 c19Var = new c19(context, this.c, this.resourceProvider, true);
        this.b = c19Var;
        c19Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        hl.v3(this.b, xrb.w0(null, xrb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: a19
            public final /* synthetic */ e19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                e19 e19Var = this.b;
                switch (b3) {
                    case 0:
                        e19Var.Z(y09.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        y09 y09Var = e19Var.x;
                        if (y09Var != null) {
                            int i2 = y09Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = e19Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    e19Var.Z(i2, true, new yg7(e19Var, i2, (byte) 10));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = e19Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = e19Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = e19Var.x.d;
                                        } else if (i3 == 3) {
                                            str = e19Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = e19Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            e19Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                e19Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                e19Var.a[i3].setText(str);
                                            }
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                        break;
                }
            }
        };
        int i2 = 0;
        while (i2 < 3) {
            int f = y09.f(i2);
            w59 w59Var = new w59(context, null);
            w59VarArr[i2] = w59Var;
            vsb.R(w59Var, xrb.L0(true), vsb.M(xrb.d6), vsb.M(xrb.i6), null);
            w59VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                w59VarArr[i2].c(xd6.M0(2131743429, null), f == this.w, true);
            } else if (i2 == 1) {
                w59VarArr[i2].c(xd6.M0(2131743426, null), f == this.w, true);
            } else {
                w59VarArr[i2].c(xd6.M0(2131743420, null), f == this.w, false);
            }
            this.c.addView(w59VarArr[i2], rwe.o(-1, 50));
            w59VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        kga kgaVar = new kga(context, (jl9) null);
        kgaVarArr[0] = kgaVar;
        this.c.addView(kgaVar, rwe.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(hl.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, rwe.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, rwe.o(-1, 64));
            this.a[i3] = new EditTextBoldCursor(context);
            this.a[i3].setTag(Integer.valueOf(i3));
            this.a[i3].setTextSize(1, 16.0f);
            vsb.A(this.a[i3], xrb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i3];
            int i5 = xrb.G6;
            vsb.X(editTextBoldCursor, i5, null);
            this.a[i3].setBackground(null);
            vsb.v(this.a[i3], i5, null);
            this.a[i3].setCursorSize(hl.M(20.0f));
            this.a[i3].setCursorWidth(1.5f);
            this.a[i3].setSingleLine(true);
            this.a[i3].setGravity((xd6.a0 ? 5 : 3) | 16);
            vsb.z(this.a[i3], xrb.L6, null);
            this.a[i3].setTransformHintToHeader(true);
            vsb.F(this.a[i3], xrb.k6, xrb.l6, xrb.p7, null);
            if (i3 == 0) {
                this.a[i3].setInputType(524305);
                this.a[i3].addTextChangedListener(new d19(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i3 == 1) {
                    editTextBoldCursorArr[i3].setInputType(2);
                    this.a[i3].addTextChangedListener(new d19(this, (byte) 1));
                } else if (i3 == 3) {
                    editTextBoldCursorArr[i3].setInputType(lq7.M1);
                    this.a[i3].setTypeface(Typeface.DEFAULT);
                    this.a[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i3].setInputType(524289);
                }
            }
            if (i3 == 4) {
                this.a[i3].addTextChangedListener(new d19(this, (byte) 2));
            }
            this.a[i3].setImeOptions(268435461);
            if (i3 == 0) {
                this.a[i3].setHintText(xd6.M0(2131743438, null));
                this.a[i3].setText(piaVar.a.b);
            } else if (i3 == 1) {
                this.a[i3].setHintText(xd6.M0(2131743433, null));
                this.a[i3].setText(Integer.toString(piaVar.a.c));
            } else if (i3 == 2) {
                this.a[i3].setHintText(xd6.M0(2131743421, null));
                this.a[i3].setText(piaVar.a.d);
            } else if (i3 == 3) {
                this.a[i3].setHintText(xd6.M0(2131743434, null));
                this.a[i3].setText(piaVar.a.e);
            } else if (i3 == 4) {
                this.a[i3].setHintText(xd6.M0(2131743431, null));
                this.a[i3].setText(piaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i3];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i3].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i3], rwe.d(-1, -1.0f, 51, 17.0f, i3 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i3].setOnEditorActionListener(new j(this, (byte) 19));
            i3++;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            fpb fpbVar = new fpb(context);
            fpbVarArr[i6] = fpbVar;
            if (i6 == 0) {
                fpbVar.setText(xd6.M0(2131743435, null));
            } else {
                fpbVar.setText(xd6.M0(2131743424, null) + "\n\n" + xd6.M0(2131743423, null));
                fpbVarArr[i6].setVisibility(8);
            }
            this.c.addView(fpbVarArr[i6], rwe.o(-1, -2));
        }
        oqb oqbVar = new oqb(this.fragmentView.getContext());
        this.n = oqbVar;
        hf0 L0 = xrb.L0(true);
        int i7 = xrb.d6;
        rsb M = vsb.M(i7);
        int i8 = xrb.i6;
        rsb M2 = vsb.M(i8);
        oqbVar.setBackground(L0);
        vsb.j(oqbVar, L0, M, M2, null);
        this.n.b(xd6.M0(2131747153, null), false);
        TextView textView = this.n.getTextView();
        int i9 = xrb.q6;
        vsb.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: a19
            public final /* synthetic */ e19 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                e19 e19Var = this.b;
                switch (b3) {
                    case 0:
                        e19Var.Z(y09.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        y09 y09Var = e19Var.x;
                        if (y09Var != null) {
                            int i22 = y09Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = e19Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    e19Var.Z(i22, true, new yg7(e19Var, i22, (byte) 10));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = e19Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = e19Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = e19Var.x.d;
                                        } else if (i32 == 3) {
                                            str = e19Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = e19Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            e19Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                e19Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                e19Var.a[i32].setText(str);
                                            }
                                        }
                                    }
                                    i32++;
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.c.addView(this.n, 0, rwe.o(-1, -2));
        this.n.setVisibility(8);
        kga kgaVar2 = new kga(this.fragmentView.getContext(), (jl9) null);
        kgaVarArr[2] = kgaVar2;
        this.c.addView(kgaVar2, 1, rwe.o(-1, -2));
        kgaVarArr[2].setVisibility(8);
        oqb oqbVar2 = new oqb(context);
        this.h = oqbVar2;
        hf0 L02 = xrb.L0(true);
        rsb M3 = vsb.M(i7);
        rsb M4 = vsb.M(i8);
        oqbVar2.setBackground(L02);
        vsb.j(oqbVar2, L02, M3, M4, null);
        this.h.b(xd6.M0(2131745179, null), false);
        vsb.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, rwe.o(-1, -2));
        this.h.setOnClickListener(new b19(this, context, b2));
        kga kgaVar3 = new kga(context, (jl9) null);
        kgaVarArr[1] = kgaVar3;
        this.c.addView(kgaVar3, rwe.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Y(false);
        this.w = 0;
        Z(piaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        b0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f2a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
        arrayList.add(new xsb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new xsb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.H6));
                arrayList.add(new xsb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.L6));
                i2++;
            }
        } else {
            arrayList.add(new xsb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G6));
            arrayList.add(new xsb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.H6));
        }
        arrayList.add(new xsb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        int i3 = 0;
        while (true) {
            kga[] kgaVarArr = this.e;
            if (i3 >= kgaVarArr.length) {
                break;
            }
            kga kgaVar = kgaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.I.removePrimaryClipChangedListener(this.M);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hl.W2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                vsb.X(this.h.getTextView(), this.G ? xrb.q6 : xrb.z6, null);
            }
            c0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            hl.F3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
