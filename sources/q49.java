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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q49 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public ema K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public o49 b;
    public da6 c;
    public LinearLayout d;
    public xja[] e;
    public atb[] f;
    public iub h;
    public iub n;
    public dta r;
    public k99[] s;
    public int w;
    public k49 x;
    public String y;

    public q49() {
        super(null);
        this.e = new xja[3];
        this.f = new atb[2];
        this.s = new k99[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new l49(this, (byte) 0);
        this.K = new ema(k49.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(d7d.l(editTextBoldCursor.getText().toString())) || d7d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new n49(this, (byte) 0));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                qwb.X(this.h.getTextView(), z2 ? svb.q6 : svb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void a0(int i, boolean z, ej7 ej7Var) {
        k99[] k99VarArr = this.s;
        atb[] atbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) n63.f).setDuration(250L);
                if (ej7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(ej7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                atbVarArr[0].setVisibility(0);
                atbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                atbVarArr[0].setVisibility(8);
                atbVarArr[1].setVisibility(0);
                atbVarArr[1].setText(fg6.M0(2131743374, null) + "\n\n" + fg6.M0(2131743373, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                atbVarArr[0].setVisibility(8);
                atbVarArr[1].setVisibility(0);
                atbVarArr[1].setText(fg6.M0(2131743369, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            k99VarArr[0].a(this.w == 1, z);
            k99VarArr[1].a(this.w == 2, z);
            k99VarArr[2].a(this.w == 3, z);
            Z(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.h7));
        hashSet.add(Integer.valueOf(svb.g7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final void b0(Context context, String str) {
        m59 m59Var = new m59(context, fg6.M0(2131745121, null), str, fg6.M0(2131746179, null), true);
        m59Var.m1.setImageBitmap(ynb.e(ul.M(60.0f), ul.M(60.0f), ul.x2(null, R.raw.qr_dog)));
        showDialog(m59Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        String str;
        xja[] xjaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        k49 k49Var = null;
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
                        k49Var = k49.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (k49Var != null && k49Var.g()) {
                        this.x = k49Var;
                    }
                }
                k49 k49Var2 = this.x;
                iub iubVar = this.n;
                if (k49Var2 != null) {
                    if (iubVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        xjaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (iubVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    xjaVarArr[2].setVisibility(8);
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
        atb[] atbVarArr = this.f;
        ema emaVar = this.K;
        xja[] xjaVarArr = this.e;
        k99[] k99VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fg6.M0(2131746279, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        fp5 fp5Var = this.parentLayout;
        final byte b2 = 0;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new da6(context);
        o49 o49Var = new o49(context, this.c, this.resourceProvider, true);
        this.b = o49Var;
        o49Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        ul.w3(this.b, svb.x0(null, svb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: m49
            public final /* synthetic */ q49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                q49 q49Var = this.b;
                switch (b3) {
                    case 0:
                        q49Var.a0(k49.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        k49 k49Var = q49Var.x;
                        if (k49Var != null) {
                            int i2 = k49Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = q49Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    q49Var.a0(i2, true, new ej7(q49Var, i2, (byte) 13));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = q49Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = q49Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = q49Var.x.d;
                                        } else if (i3 == 3) {
                                            str = q49Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = q49Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            q49Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                q49Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q49Var.a[i3].setText(str);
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
            int f = k49.f(i2);
            k99 k99Var = new k99(context, null);
            k99VarArr[i2] = k99Var;
            qwb.R(k99Var, svb.M0(true), qwb.M(svb.d6), qwb.M(svb.i6), null);
            k99VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                k99VarArr[i2].c(fg6.M0(2131743379, null), f == this.w, true);
            } else if (i2 == 1) {
                k99VarArr[i2].c(fg6.M0(2131743376, null), f == this.w, true);
            } else {
                k99VarArr[i2].c(fg6.M0(2131743370, null), f == this.w, false);
            }
            this.c.addView(k99VarArr[i2], n0f.o(-1, 50));
            k99VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        xja xjaVar = new xja(context, (to9) null);
        xjaVarArr[0] = xjaVar;
        this.c.addView(xjaVar, n0f.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(ul.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, n0f.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, n0f.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            qwb.A(this.a[i5], svb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = svb.G6;
            qwb.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            qwb.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(ul.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((fg6.a0 ? 5 : 3) | 16);
            qwb.z(this.a[i5], svb.L6, null);
            this.a[i5].setTransformHintToHeader(true);
            qwb.F(this.a[i5], svb.k6, svb.l6, svb.p7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new p49(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new p49(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(yt7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new p49(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(fg6.M0(2131743388, null));
                this.a[i5].setText(emaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(fg6.M0(2131743383, null));
                this.a[i5].setText(Integer.toString(emaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(fg6.M0(2131743371, null));
                this.a[i5].setText(emaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(fg6.M0(2131743384, null));
                this.a[i5].setText(emaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(fg6.M0(2131743381, null));
                this.a[i5].setText(emaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], n0f.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new t6(this, (byte) 18));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            atb atbVar = new atb(context);
            atbVarArr[i7] = atbVar;
            if (i7 == 0) {
                atbVar.setText(fg6.M0(2131743385, null));
            } else {
                atbVar.setText(fg6.M0(2131743374, null) + "\n\n" + fg6.M0(2131743373, null));
                atbVarArr[i7].setVisibility(8);
            }
            this.c.addView(atbVarArr[i7], n0f.o(-1, -2));
        }
        iub iubVar = new iub(this.fragmentView.getContext());
        this.n = iubVar;
        kg0 M0 = svb.M0(true);
        int i8 = svb.d6;
        mwb M = qwb.M(i8);
        int i9 = svb.i6;
        mwb M2 = qwb.M(i9);
        iubVar.setBackground(M0);
        qwb.j(iubVar, M0, M, M2, null);
        this.n.b(fg6.M0(2131747109, null), false);
        TextView textView = this.n.getTextView();
        int i10 = svb.q6;
        qwb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: m49
            public final /* synthetic */ q49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                q49 q49Var = this.b;
                switch (b3) {
                    case 0:
                        q49Var.a0(k49.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        k49 k49Var = q49Var.x;
                        if (k49Var != null) {
                            int i22 = k49Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = q49Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    q49Var.a0(i22, true, new ej7(q49Var, i22, (byte) 13));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = q49Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = q49Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = q49Var.x.d;
                                        } else if (i32 == 3) {
                                            str = q49Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = q49Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            q49Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                q49Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q49Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, n0f.o(-1, -2));
        this.n.setVisibility(8);
        xja xjaVar2 = new xja(this.fragmentView.getContext(), (to9) null);
        xjaVarArr[2] = xjaVar2;
        this.c.addView(xjaVar2, 1, n0f.o(-1, -2));
        xjaVarArr[2].setVisibility(8);
        iub iubVar2 = new iub(context);
        this.h = iubVar2;
        kg0 M02 = svb.M0(true);
        mwb M3 = qwb.M(i8);
        mwb M4 = qwb.M(i9);
        iubVar2.setBackground(M02);
        qwb.j(iubVar2, M02, M3, M4, null);
        this.h.b(fg6.M0(2131745132, null), false);
        qwb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, n0f.o(-1, -2));
        this.h.setOnClickListener(new x39(this, context, b));
        xja xjaVar3 = new xja(context, (to9) null);
        xjaVarArr[1] = xjaVar3;
        this.c.addView(xjaVar3, n0f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(emaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int x0;
        try {
            int i = 0;
            if (this.b != null && (x0 = svb.x0(null, svb.s8, false)) != this.N) {
                this.N = x0;
                ul.w3(this.b, x0);
            }
            if (this.a == null) {
                return;
            }
            svb.v0(svb.H6);
            svb.v0(svb.G6);
            svb.v0(svb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    qwb.l(editTextBoldCursor, 34, svb.H6, null);
                    qwb.v(this.a[i], svb.G6, null);
                    qwb.z(this.a[i], svb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final q5a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
        arrayList.add(new swb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new swb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.H6));
                arrayList.add(new swb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.L6));
                i2++;
            }
        } else {
            arrayList.add(new swb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
            arrayList.add(new swb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.H6));
        }
        arrayList.add(new swb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        int i3 = 0;
        while (true) {
            xja[] xjaVarArr = this.e;
            if (i3 >= xjaVarArr.length) {
                break;
            }
            xja xjaVar = xjaVarArr[i3];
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
        ul.X2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                qwb.X(this.h.getTextView(), this.G ? svb.q6 : svb.z6, null);
            }
            d0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            ul.G3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
