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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h29 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public uja K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public f29 b;
    public t86 c;
    public LinearLayout d;
    public oha[] e;
    public lqb[] f;
    public trb h;
    public trb n;
    public nqa r;
    public y69[] s;
    public int w;
    public b29 x;
    public String y;

    public h29() {
        super(null);
        this.e = new oha[3];
        this.f = new lqb[2];
        this.s = new y69[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new c29(this, (byte) 0);
        this.K = new uja(b29.i);
        this.J = true;
    }

    public final void Y(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(h4d.l(editTextBoldCursor.getText().toString())) || h4d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new vs7(this, (byte) 26));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                aub.X(this.h.getTextView(), z2 ? ctb.q6 : ctb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void Z(int i, boolean z, zh7 zh7Var) {
        y69[] y69VarArr = this.s;
        lqb[] lqbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) q53.f).setDuration(250L);
                if (zh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(zh7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                lqbVarArr[0].setVisibility(0);
                lqbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                lqbVarArr[0].setVisibility(8);
                lqbVarArr[1].setVisibility(0);
                lqbVarArr[1].setText(ve6.M0(2131743424, null) + "\n\n" + ve6.M0(2131743423, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                lqbVarArr[0].setVisibility(8);
                lqbVarArr[1].setVisibility(0);
                lqbVarArr[1].setText(ve6.M0(2131743419, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            y69VarArr[0].a(this.w == 1, z);
            y69VarArr[1].a(this.w == 2, z);
            y69VarArr[2].a(this.w == 3, z);
            Y(z);
        }
    }

    public final void a0(Context context, String str) {
        c39 c39Var = new c39(context, ve6.M0(2131745168, null), str, ve6.M0(2131746223, null), true);
        c39Var.m1.setImageBitmap(jlb.e(gl.M(60.0f), gl.M(60.0f), gl.w2(null, R.raw.qr_dog)));
        showDialog(c39Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.J6));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.h7));
        hashSet.add(Integer.valueOf(ctb.g7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0() {
        String str;
        oha[] ohaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        b29 b29Var = null;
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
                        b29Var = b29.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (b29Var != null && b29Var.g()) {
                        this.x = b29Var;
                    }
                }
                b29 b29Var2 = this.x;
                trb trbVar = this.n;
                if (b29Var2 != null) {
                    if (trbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        ohaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (trbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    ohaVarArr[2].setVisibility(8);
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
            if (this.b != null && (w0 = ctb.w0(null, ctb.s8, false)) != this.N) {
                this.N = w0;
                gl.v3(this.b, w0);
            }
            if (this.a == null) {
                return;
            }
            ctb.u0(ctb.H6);
            ctb.u0(ctb.G6);
            ctb.u0(ctb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    aub.l(editTextBoldCursor, 34, ctb.H6, null);
                    aub.v(this.a[i], ctb.G6, null);
                    aub.z(this.a[i], ctb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        lqb[] lqbVarArr = this.f;
        uja ujaVar = this.K;
        oha[] ohaVarArr = this.e;
        y69[] y69VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ve6.M0(2131746323, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        xn5 xn5Var = this.parentLayout;
        final byte b2 = 0;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new t86(context);
        f29 f29Var = new f29(context, this.c, this.resourceProvider, true);
        this.b = f29Var;
        f29Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        gl.v3(this.b, ctb.w0(null, ctb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, uxe.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: d29
            public final /* synthetic */ h29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                h29 h29Var = this.b;
                switch (b3) {
                    case 0:
                        h29Var.Z(b29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        b29 b29Var = h29Var.x;
                        if (b29Var != null) {
                            int i2 = b29Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = h29Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    h29Var.Z(i2, true, new zh7(h29Var, i2, (byte) 10));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = h29Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = h29Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = h29Var.x.d;
                                        } else if (i3 == 3) {
                                            str = h29Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = h29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            h29Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                h29Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                h29Var.a[i3].setText(str);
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
            int f = b29.f(i2);
            y69 y69Var = new y69(context, null);
            y69VarArr[i2] = y69Var;
            aub.R(y69Var, ctb.L0(true), aub.M(ctb.d6), aub.M(ctb.i6), null);
            y69VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                y69VarArr[i2].c(ve6.M0(2131743429, null), f == this.w, true);
            } else if (i2 == 1) {
                y69VarArr[i2].c(ve6.M0(2131743426, null), f == this.w, true);
            } else {
                y69VarArr[i2].c(ve6.M0(2131743420, null), f == this.w, false);
            }
            this.c.addView(y69VarArr[i2], uxe.o(-1, 50));
            y69VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        oha ohaVar = new oha(context, (mm9) null);
        ohaVarArr[0] = ohaVar;
        this.c.addView(ohaVar, uxe.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(gl.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, uxe.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, uxe.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            aub.A(this.a[i5], ctb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = ctb.G6;
            aub.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            aub.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(gl.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((ve6.a0 ? 5 : 3) | 16);
            aub.z(this.a[i5], ctb.L6, null);
            this.a[i5].setTransformHintToHeader(true);
            aub.F(this.a[i5], ctb.k6, ctb.l6, ctb.p7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new g29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new g29(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(nr7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new g29(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(ve6.M0(2131743438, null));
                this.a[i5].setText(ujaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(ve6.M0(2131743433, null));
                this.a[i5].setText(Integer.toString(ujaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(ve6.M0(2131743421, null));
                this.a[i5].setText(ujaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(ve6.M0(2131743434, null));
                this.a[i5].setText(ujaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(ve6.M0(2131743431, null));
                this.a[i5].setText(ujaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], uxe.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new j(this, (byte) 19));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            lqb lqbVar = new lqb(context);
            lqbVarArr[i7] = lqbVar;
            if (i7 == 0) {
                lqbVar.setText(ve6.M0(2131743435, null));
            } else {
                lqbVar.setText(ve6.M0(2131743424, null) + "\n\n" + ve6.M0(2131743423, null));
                lqbVarArr[i7].setVisibility(8);
            }
            this.c.addView(lqbVarArr[i7], uxe.o(-1, -2));
        }
        trb trbVar = new trb(this.fragmentView.getContext());
        this.n = trbVar;
        rf0 L0 = ctb.L0(true);
        int i8 = ctb.d6;
        wtb M = aub.M(i8);
        int i9 = ctb.i6;
        wtb M2 = aub.M(i9);
        trbVar.setBackground(L0);
        aub.j(trbVar, L0, M, M2, null);
        this.n.b(ve6.M0(2131747153, null), false);
        TextView textView = this.n.getTextView();
        int i10 = ctb.q6;
        aub.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: d29
            public final /* synthetic */ h29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                h29 h29Var = this.b;
                switch (b3) {
                    case 0:
                        h29Var.Z(b29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        b29 b29Var = h29Var.x;
                        if (b29Var != null) {
                            int i22 = b29Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = h29Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    h29Var.Z(i22, true, new zh7(h29Var, i22, (byte) 10));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = h29Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = h29Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = h29Var.x.d;
                                        } else if (i32 == 3) {
                                            str = h29Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = h29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            h29Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                h29Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                h29Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, uxe.o(-1, -2));
        this.n.setVisibility(8);
        oha ohaVar2 = new oha(this.fragmentView.getContext(), (mm9) null);
        ohaVarArr[2] = ohaVar2;
        this.c.addView(ohaVar2, 1, uxe.o(-1, -2));
        ohaVarArr[2].setVisibility(8);
        trb trbVar2 = new trb(context);
        this.h = trbVar2;
        rf0 L02 = ctb.L0(true);
        wtb M3 = aub.M(i8);
        wtb M4 = aub.M(i9);
        trbVar2.setBackground(L02);
        aub.j(trbVar2, L02, M3, M4, null);
        this.h.b(ve6.M0(2131745179, null), false);
        aub.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, uxe.o(-1, -2));
        this.h.setOnClickListener(new e29(this, context, b2));
        oha ohaVar3 = new oha(context, (mm9) null);
        ohaVarArr[1] = ohaVar3;
        this.c.addView(ohaVar3, uxe.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Y(false);
        this.w = 0;
        Z(ujaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        b0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h3a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.s8));
        arrayList.add(new cub(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new cub(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.H6));
                arrayList.add(new cub(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.L6));
                i2++;
            }
        } else {
            arrayList.add(new cub((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G6));
            arrayList.add(new cub((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.H6));
        }
        arrayList.add(new cub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        int i3 = 0;
        while (true) {
            oha[] ohaVarArr = this.e;
            if (i3 >= ohaVarArr.length) {
                break;
            }
            oha ohaVar = ohaVarArr[i3];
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
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                aub.X(this.h.getTextView(), this.G ? ctb.q6 : ctb.z6, null);
            }
            c0();
        } catch (Exception e) {
            ae4.g(e, true);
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
