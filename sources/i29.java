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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class i29 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public vja K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public g29 b;
    public s86 c;
    public LinearLayout d;
    public pha[] e;
    public nqb[] f;
    public vrb h;
    public vrb n;
    public oqa r;
    public a79[] s;
    public int w;
    public c29 x;
    public String y;

    public i29() {
        super(null);
        this.e = new pha[3];
        this.f = new nqb[2];
        this.s = new a79[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new d29(this, (byte) 0);
        this.K = new vja(c29.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(j4d.l(editTextBoldCursor.getText().toString())) || j4d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new ws7(this, (byte) 26));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                cub.X(this.h.getTextView(), z2 ? etb.q6 : etb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void a0(int i, boolean z, xh7 xh7Var) {
        a79[] a79VarArr = this.s;
        nqb[] nqbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) q53.f).setDuration(250L);
                if (xh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(xh7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                nqbVarArr[0].setVisibility(0);
                nqbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                nqbVarArr[0].setVisibility(8);
                nqbVarArr[1].setVisibility(0);
                nqbVarArr[1].setText(ue6.M0(2131743419, null) + "\n\n" + ue6.M0(2131743418, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                nqbVarArr[0].setVisibility(8);
                nqbVarArr[1].setVisibility(0);
                nqbVarArr[1].setText(ue6.M0(2131743414, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            a79VarArr[0].a(this.w == 1, z);
            a79VarArr[1].a(this.w == 2, z);
            a79VarArr[2].a(this.w == 3, z);
            Z(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.J6));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.h7));
        hashSet.add(Integer.valueOf(etb.g7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    public final void b0(Context context, String str) {
        d39 d39Var = new d39(context, ue6.M0(2131745163, null), str, ue6.M0(2131746218, null), true);
        d39Var.m1.setImageBitmap(klb.e(gl.M(60.0f), gl.M(60.0f), gl.w2(null, R.raw.qr_dog)));
        showDialog(d39Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        String str;
        pha[] phaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        c29 c29Var = null;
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
                        c29Var = c29.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (c29Var != null && c29Var.g()) {
                        this.x = c29Var;
                    }
                }
                c29 c29Var2 = this.x;
                vrb vrbVar = this.n;
                if (c29Var2 != null) {
                    if (vrbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        phaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (vrbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    phaVarArr[2].setVisibility(8);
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

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        nqb[] nqbVarArr = this.f;
        vja vjaVar = this.K;
        pha[] phaVarArr = this.e;
        a79[] a79VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ue6.M0(2131746318, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        wn5 wn5Var = this.parentLayout;
        final byte b2 = 0;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ue6.M0(2131745661, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new s86(context);
        g29 g29Var = new g29(context, this.c, this.resourceProvider, true);
        this.b = g29Var;
        g29Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        gl.v3(this.b, etb.w0(null, etb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: e29
            public final /* synthetic */ i29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                i29 i29Var = this.b;
                switch (b3) {
                    case 0:
                        i29Var.a0(c29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        c29 c29Var = i29Var.x;
                        if (c29Var != null) {
                            int i2 = c29Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = i29Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    i29Var.a0(i2, true, new xh7(i29Var, i2, (byte) 10));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = i29Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = i29Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = i29Var.x.d;
                                        } else if (i3 == 3) {
                                            str = i29Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = i29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            i29Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                i29Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                i29Var.a[i3].setText(str);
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
            int f = c29.f(i2);
            a79 a79Var = new a79(context, null);
            a79VarArr[i2] = a79Var;
            cub.R(a79Var, etb.L0(true), cub.M(etb.d6), cub.M(etb.i6), null);
            a79VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                a79VarArr[i2].c(ue6.M0(2131743424, null), f == this.w, true);
            } else if (i2 == 1) {
                a79VarArr[i2].c(ue6.M0(2131743421, null), f == this.w, true);
            } else {
                a79VarArr[i2].c(ue6.M0(2131743415, null), f == this.w, false);
            }
            this.c.addView(a79VarArr[i2], vxe.o(-1, 50));
            a79VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        pha phaVar = new pha(context, (nm9) null);
        phaVarArr[0] = phaVar;
        this.c.addView(phaVar, vxe.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(gl.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, vxe.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, vxe.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            cub.A(this.a[i5], etb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = etb.G6;
            cub.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            cub.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(gl.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((ue6.a0 ? 5 : 3) | 16);
            cub.z(this.a[i5], etb.L6, null);
            this.a[i5].setTransformHintToHeader(true);
            cub.F(this.a[i5], etb.k6, etb.l6, etb.p7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new h29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new h29(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(or7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new h29(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(ue6.M0(2131743433, null));
                this.a[i5].setText(vjaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(ue6.M0(2131743428, null));
                this.a[i5].setText(Integer.toString(vjaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(ue6.M0(2131743416, null));
                this.a[i5].setText(vjaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(ue6.M0(2131743429, null));
                this.a[i5].setText(vjaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(ue6.M0(2131743426, null));
                this.a[i5].setText(vjaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], vxe.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new j(this, (byte) 19));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            nqb nqbVar = new nqb(context);
            nqbVarArr[i7] = nqbVar;
            if (i7 == 0) {
                nqbVar.setText(ue6.M0(2131743430, null));
            } else {
                nqbVar.setText(ue6.M0(2131743419, null) + "\n\n" + ue6.M0(2131743418, null));
                nqbVarArr[i7].setVisibility(8);
            }
            this.c.addView(nqbVarArr[i7], vxe.o(-1, -2));
        }
        vrb vrbVar = new vrb(this.fragmentView.getContext());
        this.n = vrbVar;
        rf0 L0 = etb.L0(true);
        int i8 = etb.d6;
        ytb M = cub.M(i8);
        int i9 = etb.i6;
        ytb M2 = cub.M(i9);
        vrbVar.setBackground(L0);
        cub.j(vrbVar, L0, M, M2, null);
        this.n.b(ue6.M0(2131747148, null), false);
        TextView textView = this.n.getTextView();
        int i10 = etb.q6;
        cub.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: e29
            public final /* synthetic */ i29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                i29 i29Var = this.b;
                switch (b3) {
                    case 0:
                        i29Var.a0(c29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        c29 c29Var = i29Var.x;
                        if (c29Var != null) {
                            int i22 = c29Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = i29Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    i29Var.a0(i22, true, new xh7(i29Var, i22, (byte) 10));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = i29Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = i29Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = i29Var.x.d;
                                        } else if (i32 == 3) {
                                            str = i29Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = i29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            i29Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                i29Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                i29Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, vxe.o(-1, -2));
        this.n.setVisibility(8);
        pha phaVar2 = new pha(this.fragmentView.getContext(), (nm9) null);
        phaVarArr[2] = phaVar2;
        this.c.addView(phaVar2, 1, vxe.o(-1, -2));
        phaVarArr[2].setVisibility(8);
        vrb vrbVar2 = new vrb(context);
        this.h = vrbVar2;
        rf0 L02 = etb.L0(true);
        ytb M3 = cub.M(i8);
        ytb M4 = cub.M(i9);
        vrbVar2.setBackground(L02);
        cub.j(vrbVar2, L02, M3, M4, null);
        this.h.b(ue6.M0(2131745174, null), false);
        cub.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, vxe.o(-1, -2));
        this.h.setOnClickListener(new f29(this, context, b2));
        pha phaVar3 = new pha(context, (nm9) null);
        phaVarArr[1] = phaVar3;
        this.c.addView(phaVar3, vxe.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(vjaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = etb.w0(null, etb.s8, false)) != this.N) {
                this.N = w0;
                gl.v3(this.b, w0);
            }
            if (this.a == null) {
                return;
            }
            etb.u0(etb.H6);
            etb.u0(etb.G6);
            etb.u0(etb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    cub.l(editTextBoldCursor, 34, etb.H6, null);
                    cub.v(this.a[i], etb.G6, null);
                    cub.z(this.a[i], etb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final i3a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s8));
        arrayList.add(new eub(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new eub(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.H6));
                arrayList.add(new eub(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.L6));
                i2++;
            }
        } else {
            arrayList.add(new eub((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G6));
            arrayList.add(new eub((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.H6));
        }
        arrayList.add(new eub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        int i3 = 0;
        while (true) {
            pha[] phaVarArr = this.e;
            if (i3 >= phaVarArr.length) {
                break;
            }
            pha phaVar = phaVarArr[i3];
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
        gl.W2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                cub.X(this.h.getTextView(), this.G ? etb.q6 : etb.z6, null);
            }
            d0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            gl.F3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
