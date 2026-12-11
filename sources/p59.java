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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p59 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public tma K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public n59 b;
    public ib6 c;
    public LinearLayout d;
    public mka[] e;
    public rtb[] f;
    public avb h;
    public avb n;
    public tta r;
    public ga9[] s;
    public int w;
    public k59 x;
    public String y;

    public p59() {
        super(null);
        this.e = new mka[3];
        this.f = new rtb[2];
        this.s = new ga9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new l59(this, (byte) 0);
        this.K = new tma(k59.i);
        this.J = true;
    }

    public final void a0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(o7d.l(editTextBoldCursor.getText().toString())) || o7d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new e39(this, (byte) 2));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                hxb.X(this.h.getTextView(), z2 ? jwb.q6 : jwb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.J6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.h7));
        hashSet.add(Integer.valueOf(jwb.g7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b0(int i, boolean z, jh7 jh7Var) {
        ga9[] ga9VarArr = this.s;
        rtb[] rtbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) r63.f).setDuration(250L);
                if (jh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(jh7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                rtbVarArr[0].setVisibility(0);
                rtbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                rtbVarArr[0].setVisibility(8);
                rtbVarArr[1].setVisibility(0);
                rtbVarArr[1].setText(jh6.M0(2131743351, null) + "\n\n" + jh6.M0(2131743350, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                rtbVarArr[0].setVisibility(8);
                rtbVarArr[1].setVisibility(0);
                rtbVarArr[1].setText(jh6.M0(2131743346, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            ga9VarArr[0].a(this.w == 1, z);
            ga9VarArr[1].a(this.w == 2, z);
            ga9VarArr[2].a(this.w == 3, z);
            a0(z);
        }
    }

    public final void c0(Context context, String str) {
        k69 k69Var = new k69(context, jh6.M0(2131745098, null), str, jh6.M0(2131746162, null), true);
        k69Var.m1.setImageBitmap(qob.e(am.M(60.0f), am.M(60.0f), am.y2(null, R.raw.qr_dog)));
        showDialog(k69Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        rtb[] rtbVarArr = this.f;
        tma tmaVar = this.K;
        mka[] mkaVarArr = this.e;
        ga9[] ga9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(jh6.M0(2131746262, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        iq5 iq5Var = this.parentLayout;
        final byte b2 = 0;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new ib6(context);
        n59 n59Var = new n59(context, this.c, this.resourceProvider, true);
        this.b = n59Var;
        n59Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        am.x3(this.b, jwb.x0(null, jwb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: m59
            public final /* synthetic */ p59 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                p59 p59Var = this.b;
                switch (b3) {
                    case 0:
                        p59Var.b0(k59.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        k59 k59Var = p59Var.x;
                        if (k59Var != null) {
                            int i2 = k59Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = p59Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    p59Var.b0(i2, true, new jh7(p59Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = p59Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = p59Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = p59Var.x.d;
                                        } else if (i3 == 3) {
                                            str = p59Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = p59Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            p59Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                p59Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                p59Var.a[i3].setText(str);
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
            int f = k59.f(i2);
            ga9 ga9Var = new ga9(context, null);
            ga9VarArr[i2] = ga9Var;
            hxb.R(ga9Var, jwb.M0(true), hxb.M(jwb.d6), hxb.M(jwb.i6), null);
            ga9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                ga9VarArr[i2].c(jh6.M0(2131743356, null), f == this.w, true);
            } else if (i2 == 1) {
                ga9VarArr[i2].c(jh6.M0(2131743353, null), f == this.w, true);
            } else {
                ga9VarArr[i2].c(jh6.M0(2131743347, null), f == this.w, false);
            }
            this.c.addView(ga9VarArr[i2], b1f.o(-1, 50));
            ga9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        mka mkaVar = new mka(context, (gp9) null);
        mkaVarArr[0] = mkaVar;
        this.c.addView(mkaVar, b1f.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(am.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, b1f.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, b1f.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            hxb.A(this.a[i5], jwb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = jwb.G6;
            hxb.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            hxb.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(am.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((jh6.a0 ? 5 : 3) | 16);
            hxb.z(this.a[i5], jwb.L6, null);
            this.a[i5].setTransformHintToHeader(true);
            hxb.F(this.a[i5], jwb.k6, jwb.l6, jwb.p7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new o59(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new o59(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(ru7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new o59(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(jh6.M0(2131743365, null));
                this.a[i5].setText(tmaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(jh6.M0(2131743360, null));
                this.a[i5].setText(Integer.toString(tmaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(jh6.M0(2131743348, null));
                this.a[i5].setText(tmaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(jh6.M0(2131743361, null));
                this.a[i5].setText(tmaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(jh6.M0(2131743358, null));
                this.a[i5].setText(tmaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], b1f.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new t6(this, (byte) 20));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            rtb rtbVar = new rtb(context);
            rtbVarArr[i7] = rtbVar;
            if (i7 == 0) {
                rtbVar.setText(jh6.M0(2131743362, null));
            } else {
                rtbVar.setText(jh6.M0(2131743351, null) + "\n\n" + jh6.M0(2131743350, null));
                rtbVarArr[i7].setVisibility(8);
            }
            this.c.addView(rtbVarArr[i7], b1f.o(-1, -2));
        }
        avb avbVar = new avb(this.fragmentView.getContext());
        this.n = avbVar;
        pg0 M0 = jwb.M0(true);
        int i8 = jwb.d6;
        dxb M = hxb.M(i8);
        int i9 = jwb.i6;
        dxb M2 = hxb.M(i9);
        avbVar.setBackground(M0);
        hxb.j(avbVar, M0, M, M2, null);
        this.n.b(jh6.M0(2131747092, null), false);
        TextView textView = this.n.getTextView();
        int i10 = jwb.q6;
        hxb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: m59
            public final /* synthetic */ p59 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                p59 p59Var = this.b;
                switch (b3) {
                    case 0:
                        p59Var.b0(k59.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        k59 k59Var = p59Var.x;
                        if (k59Var != null) {
                            int i22 = k59Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = p59Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    p59Var.b0(i22, true, new jh7(p59Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = p59Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = p59Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = p59Var.x.d;
                                        } else if (i32 == 3) {
                                            str = p59Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = p59Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            p59Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                p59Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                p59Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, b1f.o(-1, -2));
        this.n.setVisibility(8);
        mka mkaVar2 = new mka(this.fragmentView.getContext(), (gp9) null);
        mkaVarArr[2] = mkaVar2;
        this.c.addView(mkaVar2, 1, b1f.o(-1, -2));
        mkaVarArr[2].setVisibility(8);
        avb avbVar2 = new avb(context);
        this.h = avbVar2;
        pg0 M02 = jwb.M0(true);
        dxb M3 = hxb.M(i8);
        dxb M4 = hxb.M(i9);
        avbVar2.setBackground(M02);
        hxb.j(avbVar2, M02, M3, M4, null);
        this.h.b(jh6.M0(2131745109, null), false);
        hxb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, b1f.o(-1, -2));
        this.h.setOnClickListener(new gx8(this, context, (byte) 3));
        mka mkaVar3 = new mka(context, (gp9) null);
        mkaVarArr[1] = mkaVar3;
        this.c.addView(mkaVar3, b1f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        a0(false);
        this.w = 0;
        b0(tmaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        d0();
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        String str;
        mka[] mkaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        k59 k59Var = null;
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
                        k59Var = k59.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (k59Var != null && k59Var.g()) {
                        this.x = k59Var;
                    }
                }
                k59 k59Var2 = this.x;
                avb avbVar = this.n;
                if (k59Var2 != null) {
                    if (avbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        mkaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (avbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    mkaVarArr[2].setVisibility(8);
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

    public final void e0() {
        int x0;
        try {
            int i = 0;
            if (this.b != null && (x0 = jwb.x0(null, jwb.s8, false)) != this.N) {
                this.N = x0;
                am.x3(this.b, x0);
            }
            if (this.a == null) {
                return;
            }
            jwb.v0(jwb.H6);
            jwb.v0(jwb.G6);
            jwb.v0(jwb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    hxb.l(editTextBoldCursor, 34, jwb.H6, null);
                    hxb.v(this.a[i], jwb.G6, null);
                    hxb.z(this.a[i], jwb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final c6a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s8));
        arrayList.add(new jxb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new jxb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.H6));
                arrayList.add(new jxb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.L6));
                i2++;
            }
        } else {
            arrayList.add(new jxb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G6));
            arrayList.add(new jxb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.H6));
        }
        arrayList.add(new jxb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        int i3 = 0;
        while (true) {
            mka[] mkaVarArr = this.e;
            if (i3 >= mkaVarArr.length) {
                break;
            }
            mka mkaVar = mkaVarArr[i3];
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
        am.Y2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                hxb.X(this.h.getTextView(), this.G ? jwb.q6 : jwb.z6, null);
            }
            e0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            am.H3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
