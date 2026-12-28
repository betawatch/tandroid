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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d69 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public ena N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public b69 b;
    public mc6 c;
    public LinearLayout d;
    public yka[] e;
    public jge[] f;
    public rhe h;
    public rhe n;
    public pta r;
    public wa9[] s;
    public int w;
    public y59 x;
    public String y;

    public d69() {
        super(null);
        this.e = new yka[3];
        this.f = new jge[2];
        this.s = new wa9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new z59(this, (byte) 0);
        this.N = new ena(y59.i);
        this.M = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        jge[] jgeVarArr = this.f;
        ena enaVar = this.N;
        yka[] ykaVarArr = this.e;
        wa9[] wa9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ki6.M0(2131746168, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        jr5 jr5Var = this.parentLayout;
        final byte b2 = 0;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 7));
        this.r = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new mc6(context);
        b69 b69Var = new b69(context, this.c, this.resourceProvider, true);
        this.b = b69Var;
        b69Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        nm.z3(this.b, aje.v0(null, aje.m8, false));
        int i = -1;
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: a69
            public final /* synthetic */ d69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                d69 d69Var = this.b;
                switch (b3) {
                    case 0:
                        d69Var.i0(y59.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        y59 y59Var = d69Var.x;
                        if (y59Var != null) {
                            int i2 = y59Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = d69Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    d69Var.i0(i2, true, new sk7(d69Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = d69Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = d69Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = d69Var.x.d;
                                        } else if (i3 == 3) {
                                            str = d69Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = d69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            d69Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                d69Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                d69Var.a[i3].setText(str);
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
            int f = y59.f(i2);
            wa9 wa9Var = new wa9(context, null);
            wa9VarArr[i2] = wa9Var;
            cke.R(wa9Var, aje.L0(true), cke.M(aje.X5), cke.M(aje.c6), null);
            wa9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                wa9VarArr[i2].c(ki6.M0(2131743231, null), f == this.w, true);
            } else if (i2 == 1) {
                wa9VarArr[i2].c(ki6.M0(2131743228, null), f == this.w, true);
            } else {
                wa9VarArr[i2].c(ki6.M0(2131743222, null), f == this.w, false);
            }
            this.c.addView(wa9VarArr[i2], nqh.o(-1, 50));
            wa9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        yka ykaVar = new yka(context, (g59) null);
        ykaVarArr[0] = ykaVar;
        this.c.addView(ykaVar, nqh.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(nm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, nqh.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, nqh.o(-1, 64));
            this.a[i3] = new EditTextBoldCursor(context);
            this.a[i3].setTag(Integer.valueOf(i3));
            this.a[i3].setTextSize(1, 16.0f);
            cke.A(this.a[i3], aje.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i3];
            int i5 = aje.A6;
            cke.X(editTextBoldCursor, i5, null);
            this.a[i3].setBackground(null);
            cke.v(this.a[i3], i5, null);
            this.a[i3].setCursorSize(nm.M(20.0f));
            this.a[i3].setCursorWidth(1.5f);
            this.a[i3].setSingleLine(true);
            this.a[i3].setGravity((ki6.a0 ? 5 : 3) | 16);
            cke.z(this.a[i3], aje.F6, null);
            this.a[i3].setTransformHintToHeader(true);
            cke.F(this.a[i3], aje.e6, aje.f6, aje.j7, null);
            if (i3 == 0) {
                this.a[i3].setInputType(524305);
                this.a[i3].addTextChangedListener(new c69(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i3 == 1) {
                    editTextBoldCursorArr[i3].setInputType(2);
                    this.a[i3].addTextChangedListener(new c69(this, (byte) 1));
                } else if (i3 == 3) {
                    editTextBoldCursorArr[i3].setInputType(yv7.M1);
                    this.a[i3].setTypeface(Typeface.DEFAULT);
                    this.a[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i3].setInputType(524289);
                }
            }
            if (i3 == 4) {
                this.a[i3].addTextChangedListener(new c69(this, (byte) 2));
            }
            this.a[i3].setImeOptions(268435461);
            if (i3 == 0) {
                this.a[i3].setHintText(ki6.M0(2131743240, null));
                this.a[i3].setText(enaVar.a.b);
            } else if (i3 == 1) {
                this.a[i3].setHintText(ki6.M0(2131743235, null));
                this.a[i3].setText(Integer.toString(enaVar.a.c));
            } else if (i3 == 2) {
                this.a[i3].setHintText(ki6.M0(2131743223, null));
                this.a[i3].setText(enaVar.a.d);
            } else if (i3 == 3) {
                this.a[i3].setHintText(ki6.M0(2131743236, null));
                this.a[i3].setText(enaVar.a.e);
            } else if (i3 == 4) {
                this.a[i3].setHintText(ki6.M0(2131743233, null));
                this.a[i3].setText(enaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i3];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i3].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i3], nqh.d(-1, -1.0f, 51, 17.0f, i3 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i3].setOnEditorActionListener(new s6(this, (byte) 21));
            i3++;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            jge jgeVar = new jge(context);
            jgeVarArr[i6] = jgeVar;
            if (i6 == 0) {
                jgeVar.setText(ki6.M0(2131743237, null));
            } else {
                jgeVar.setText(ki6.M0(2131743226, null) + "\n\n" + ki6.M0(2131743225, null));
                jgeVarArr[i6].setVisibility(8);
            }
            this.c.addView(jgeVarArr[i6], nqh.o(-1, -2));
        }
        rhe rheVar = new rhe(this.fragmentView.getContext());
        this.n = rheVar;
        wu9 L0 = aje.L0(true);
        int i7 = aje.X5;
        yje M = cke.M(i7);
        int i8 = aje.c6;
        yje M2 = cke.M(i8);
        rheVar.setBackground(L0);
        cke.j(rheVar, L0, M, M2, null);
        this.n.b(ki6.M0(2131746999, null), false);
        TextView textView = this.n.getTextView();
        int i9 = aje.k6;
        cke.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: a69
            public final /* synthetic */ d69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                d69 d69Var = this.b;
                switch (b3) {
                    case 0:
                        d69Var.i0(y59.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        y59 y59Var = d69Var.x;
                        if (y59Var != null) {
                            int i22 = y59Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = d69Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    d69Var.i0(i22, true, new sk7(d69Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = d69Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = d69Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = d69Var.x.d;
                                        } else if (i32 == 3) {
                                            str = d69Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = d69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            d69Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                d69Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                d69Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, nqh.o(-1, -2));
        this.n.setVisibility(8);
        yka ykaVar2 = new yka(this.fragmentView.getContext(), (g59) null);
        ykaVarArr[2] = ykaVar2;
        this.c.addView(ykaVar2, 1, nqh.o(-1, -2));
        ykaVarArr[2].setVisibility(8);
        rhe rheVar2 = new rhe(context);
        this.h = rheVar2;
        wu9 L02 = aje.L0(true);
        yje M3 = cke.M(i7);
        yje M4 = cke.M(i8);
        rheVar2.setBackground(L02);
        cke.j(rheVar2, L02, M3, M4, null);
        this.h.b(ki6.M0(2131745015, null), false);
        cke.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, nqh.o(-1, -2));
        this.h.setOnClickListener(new zx8(this, context, (byte) 3));
        yka ykaVar3 = new yka(context, (g59) null);
        ykaVarArr[1] = ykaVar3;
        this.c.addView(ykaVar3, nqh.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        h0(false);
        this.w = 0;
        i0(enaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final q6a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new eke(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
                arrayList.add(new eke(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
                i2++;
            }
        } else {
            arrayList.add(new eke((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
            arrayList.add(new eke((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
        }
        arrayList.add(new eke((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        int i3 = 0;
        while (true) {
            yka[] ykaVarArr = this.e;
            if (i3 >= ykaVarArr.length) {
                break;
            }
            yka ykaVar = ykaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.A(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(iwf.l(editTextBoldCursor.getText().toString())) || iwf.f(this.a[4].getText().toString()) == null);
        if (this.J != z2) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.setDuration(200L);
                this.K.addUpdateListener(new py8(this, (byte) 6));
            }
            if (z) {
                float[] fArr = this.I;
                fArr[0] = this.H;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.K.start();
            } else {
                this.H = z2 ? 1.0f : 0.0f;
                cke.X(this.h.getTextView(), z2 ? aje.k6 : aje.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.J = z2;
        }
    }

    public final void i0(int i, boolean z, sk7 sk7Var) {
        wa9[] wa9VarArr = this.s;
        jge[] jgeVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) h63.f).setDuration(250L);
                if (sk7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(sk7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                jgeVarArr[0].setVisibility(0);
                jgeVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                jgeVarArr[0].setVisibility(8);
                jgeVarArr[1].setVisibility(0);
                jgeVarArr[1].setText(ki6.M0(2131743226, null) + "\n\n" + ki6.M0(2131743225, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                jgeVarArr[0].setVisibility(8);
                jgeVarArr[1].setVisibility(0);
                jgeVarArr[1].setText(ki6.M0(2131743221, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            wa9VarArr[0].a(this.w == 1, z);
            wa9VarArr[1].a(this.w == 2, z);
            wa9VarArr[2].a(this.w == 3, z);
            h0(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(Context context, String str) {
        z69 z69Var = new z69(context, ki6.M0(2131745004, null), str, ki6.M0(2131746068, null), true);
        z69Var.p1.setImageBitmap(mob.e(nm.M(60.0f), nm.M(60.0f), nm.z2(null, R.raw.qr_dog)));
        showDialog(z69Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        String str;
        yka[] ykaVarArr = this.e;
        ClipData primaryClip = this.L.getPrimaryClip();
        y59 y59Var = null;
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
                        y59Var = y59.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (y59Var != null && y59Var.g()) {
                        this.x = y59Var;
                    }
                }
                y59 y59Var2 = this.x;
                rhe rheVar = this.n;
                if (y59Var2 != null) {
                    if (rheVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        ykaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (rheVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    ykaVarArr[2].setVisibility(8);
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

    public final void l0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = aje.v0(null, aje.m8, false)) != this.Q) {
                this.Q = v0;
                nm.z3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            aje.t0(aje.B6);
            aje.t0(aje.A6);
            aje.t0(aje.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    cke.l(editTextBoldCursor, 34, aje.B6, null);
                    cke.v(this.a[i], aje.A6, null);
                    cke.z(this.a[i], aje.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.L.removePrimaryClipChangedListener(this.P);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        this.L.addPrimaryClipChangedListener(this.P);
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.K) == null || !valueAnimator.isRunning())) {
                cke.X(this.h.getTextView(), this.J ? aje.k6 : aje.t6, null);
            }
            l0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            nm.J3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
