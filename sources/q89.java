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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class q89 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public gqa K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public o89 b;
    public vc6 c;
    public LinearLayout d;
    public aoa[] e;
    public wxb[] f;
    public fzb h;
    public fzb n;
    public gxa r;
    public jd9[] s;
    public int w;
    public l89 x;
    public String y;

    public q89() {
        super(null);
        this.e = new aoa[3];
        this.f = new wxb[2];
        this.s = new jd9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new m89(this, (byte) 0);
        this.K = new gqa(l89.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(bdd.l(editTextBoldCursor.getText().toString())) || bdd.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new s39(this, (byte) 3));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                r1c.X(this.h.getTextView(), z2 ? p0c.k6 : p0c.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void a0(int i, boolean z, cm7 cm7Var) {
        jd9[] jd9VarArr = this.s;
        wxb[] wxbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) a73.f).setDuration(250L);
                if (cm7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(cm7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                wxbVarArr[0].setVisibility(0);
                wxbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                wxbVarArr[0].setVisibility(8);
                wxbVarArr[1].setVisibility(0);
                wxbVarArr[1].setText(wi6.M0(2131743254, null) + "\n\n" + wi6.M0(2131743253, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                wxbVarArr[0].setVisibility(8);
                wxbVarArr[1].setVisibility(0);
                wxbVarArr[1].setText(wi6.M0(2131743249, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            jd9VarArr[0].a(this.w == 1, z);
            jd9VarArr[1].a(this.w == 2, z);
            jd9VarArr[2].a(this.w == 3, z);
            Z(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.b7));
        hashSet.add(Integer.valueOf(p0c.a7));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final void b0(Context context, String str) {
        m99 m99Var = new m99(context, wi6.M0(2131745032, null), str, wi6.M0(2131746096, null), true);
        m99Var.m1.setImageBitmap(usb.e(bm.M(60.0f), bm.M(60.0f), bm.z2(null, R.raw.qr_dog)));
        showDialog(m99Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        String str;
        aoa[] aoaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        l89 l89Var = null;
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
                        l89Var = l89.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (l89Var != null && l89Var.g()) {
                        this.x = l89Var;
                    }
                }
                l89 l89Var2 = this.x;
                fzb fzbVar = this.n;
                if (l89Var2 != null) {
                    if (fzbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        aoaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (fzbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    aoaVarArr[2].setVisibility(8);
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
        wxb[] wxbVarArr = this.f;
        gqa gqaVar = this.K;
        aoa[] aoaVarArr = this.e;
        jd9[] jd9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(wi6.M0(2131746196, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        tr5 tr5Var = this.parentLayout;
        final byte b2 = 0;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 6));
        this.r = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new vc6(context);
        o89 o89Var = new o89(context, this.c, this.resourceProvider, true);
        this.b = o89Var;
        o89Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.y3(this.b, p0c.v0(null, p0c.m8, false));
        int i = -1;
        frameLayout.addView(this.b, n6f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: n89
            public final /* synthetic */ q89 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                q89 q89Var = this.b;
                switch (b3) {
                    case 0:
                        q89Var.a0(l89.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        l89 l89Var = q89Var.x;
                        if (l89Var != null) {
                            int i2 = l89Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = q89Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    q89Var.a0(i2, true, new cm7(q89Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = q89Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = q89Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = q89Var.x.d;
                                        } else if (i3 == 3) {
                                            str = q89Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = q89Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            q89Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                q89Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q89Var.a[i3].setText(str);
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
            int f = l89.f(i2);
            jd9 jd9Var = new jd9(context, null);
            jd9VarArr[i2] = jd9Var;
            r1c.R(jd9Var, p0c.L0(true), r1c.M(p0c.X5), r1c.M(p0c.c6), null);
            jd9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                jd9VarArr[i2].c(wi6.M0(2131743259, null), f == this.w, true);
            } else if (i2 == 1) {
                jd9VarArr[i2].c(wi6.M0(2131743256, null), f == this.w, true);
            } else {
                jd9VarArr[i2].c(wi6.M0(2131743250, null), f == this.w, false);
            }
            this.c.addView(jd9VarArr[i2], n6f.o(-1, 50));
            jd9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        aoa aoaVar = new aoa(context, (nu9) null);
        aoaVarArr[0] = aoaVar;
        this.c.addView(aoaVar, n6f.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, n6f.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, n6f.o(-1, 64));
            this.a[i3] = new EditTextBoldCursor(context);
            this.a[i3].setTag(Integer.valueOf(i3));
            this.a[i3].setTextSize(1, 16.0f);
            r1c.A(this.a[i3], p0c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i3];
            int i5 = p0c.A6;
            r1c.X(editTextBoldCursor, i5, null);
            this.a[i3].setBackground(null);
            r1c.v(this.a[i3], i5, null);
            this.a[i3].setCursorSize(bm.M(20.0f));
            this.a[i3].setCursorWidth(1.5f);
            this.a[i3].setSingleLine(true);
            this.a[i3].setGravity((wi6.a0 ? 5 : 3) | 16);
            r1c.z(this.a[i3], p0c.F6, null);
            this.a[i3].setTransformHintToHeader(true);
            r1c.F(this.a[i3], p0c.e6, p0c.f6, p0c.j7, null);
            if (i3 == 0) {
                this.a[i3].setInputType(524305);
                this.a[i3].addTextChangedListener(new p89(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i3 == 1) {
                    editTextBoldCursorArr[i3].setInputType(2);
                    this.a[i3].addTextChangedListener(new p89(this, (byte) 1));
                } else if (i3 == 3) {
                    editTextBoldCursorArr[i3].setInputType(xw7.M1);
                    this.a[i3].setTypeface(Typeface.DEFAULT);
                    this.a[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i3].setInputType(524289);
                }
            }
            if (i3 == 4) {
                this.a[i3].addTextChangedListener(new p89(this, (byte) 2));
            }
            this.a[i3].setImeOptions(268435461);
            if (i3 == 0) {
                this.a[i3].setHintText(wi6.M0(2131743268, null));
                this.a[i3].setText(gqaVar.a.b);
            } else if (i3 == 1) {
                this.a[i3].setHintText(wi6.M0(2131743263, null));
                this.a[i3].setText(Integer.toString(gqaVar.a.c));
            } else if (i3 == 2) {
                this.a[i3].setHintText(wi6.M0(2131743251, null));
                this.a[i3].setText(gqaVar.a.d);
            } else if (i3 == 3) {
                this.a[i3].setHintText(wi6.M0(2131743264, null));
                this.a[i3].setText(gqaVar.a.e);
            } else if (i3 == 4) {
                this.a[i3].setHintText(wi6.M0(2131743261, null));
                this.a[i3].setText(gqaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i3];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i3].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i3], n6f.d(-1, -1.0f, 51, 17.0f, i3 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i3].setOnEditorActionListener(new t6(this, (byte) 20));
            i3++;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            wxb wxbVar = new wxb(context);
            wxbVarArr[i6] = wxbVar;
            if (i6 == 0) {
                wxbVar.setText(wi6.M0(2131743265, null));
            } else {
                wxbVar.setText(wi6.M0(2131743254, null) + "\n\n" + wi6.M0(2131743253, null));
                wxbVarArr[i6].setVisibility(8);
            }
            this.c.addView(wxbVarArr[i6], n6f.o(-1, -2));
        }
        fzb fzbVar = new fzb(this.fragmentView.getContext());
        this.n = fzbVar;
        tx9 L0 = p0c.L0(true);
        int i7 = p0c.X5;
        n1c M = r1c.M(i7);
        int i8 = p0c.c6;
        n1c M2 = r1c.M(i8);
        fzbVar.setBackground(L0);
        r1c.j(fzbVar, L0, M, M2, null);
        this.n.b(wi6.M0(2131747027, null), false);
        TextView textView = this.n.getTextView();
        int i9 = p0c.k6;
        r1c.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: n89
            public final /* synthetic */ q89 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                q89 q89Var = this.b;
                switch (b3) {
                    case 0:
                        q89Var.a0(l89.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        l89 l89Var = q89Var.x;
                        if (l89Var != null) {
                            int i22 = l89Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = q89Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    q89Var.a0(i22, true, new cm7(q89Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = q89Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = q89Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = q89Var.x.d;
                                        } else if (i32 == 3) {
                                            str = q89Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = q89Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            q89Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                q89Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q89Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, n6f.o(-1, -2));
        this.n.setVisibility(8);
        aoa aoaVar2 = new aoa(this.fragmentView.getContext(), (nu9) null);
        aoaVarArr[2] = aoaVar2;
        this.c.addView(aoaVar2, 1, n6f.o(-1, -2));
        aoaVarArr[2].setVisibility(8);
        fzb fzbVar2 = new fzb(context);
        this.h = fzbVar2;
        tx9 L02 = p0c.L0(true);
        n1c M3 = r1c.M(i7);
        n1c M4 = r1c.M(i8);
        fzbVar2.setBackground(L02);
        r1c.j(fzbVar2, L02, M3, M4, null);
        this.h.b(wi6.M0(2131745043, null), false);
        r1c.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, n6f.o(-1, -2));
        this.h.setOnClickListener(new b09(this, context, (byte) 3));
        aoa aoaVar3 = new aoa(context, (nu9) null);
        aoaVarArr[1] = aoaVar3;
        this.c.addView(aoaVar3, n6f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(gqaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = p0c.v0(null, p0c.m8, false)) != this.N) {
                this.N = v0;
                bm.y3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            p0c.t0(p0c.B6);
            p0c.t0(p0c.A6);
            p0c.t0(p0c.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    r1c.l(editTextBoldCursor, 34, p0c.B6, null);
                    r1c.v(this.a[i], p0c.A6, null);
                    r1c.z(this.a[i], p0c.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h9a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
        arrayList.add(new t1c(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new t1c(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.B6));
                arrayList.add(new t1c(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.F6));
                i2++;
            }
        } else {
            arrayList.add(new t1c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
            arrayList.add(new t1c((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.B6));
        }
        arrayList.add(new t1c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        int i3 = 0;
        while (true) {
            aoa[] aoaVarArr = this.e;
            if (i3 >= aoaVarArr.length) {
                break;
            }
            aoa aoaVar = aoaVarArr[i3];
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
        bm.Z2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                r1c.X(this.h.getTextView(), this.G ? p0c.k6 : p0c.t6, null);
            }
            d0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            bm.I3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
