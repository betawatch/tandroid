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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u69 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public goa K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public s69 b;
    public hc6 c;
    public LinearLayout d;
    public ama[] e;
    public ovb[] f;
    public wwb h;
    public wwb n;
    public fva r;
    public lb9[] s;
    public int w;
    public p69 x;
    public String y;

    public u69() {
        super(null);
        this.e = new ama[3];
        this.f = new ovb[2];
        this.s = new lb9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new q69(this, (byte) 0);
        this.K = new goa(p69.i);
        this.J = true;
    }

    public final void a0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(u9d.l(editTextBoldCursor.getText().toString())) || u9d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new f29(this, (byte) 3));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                gzb.X(this.h.getTextView(), z2 ? eyb.k6 : eyb.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.D6));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.b7));
        hashSet.add(Integer.valueOf(eyb.a7));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    public final void b0(int i, boolean z, ki7 ki7Var) {
        lb9[] lb9VarArr = this.s;
        ovb[] ovbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) f73.f).setDuration(250L);
                if (ki7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(ki7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                ovbVarArr[0].setVisibility(0);
                ovbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                ovbVarArr[0].setVisibility(8);
                ovbVarArr[1].setVisibility(0);
                ovbVarArr[1].setText(ii6.M0(2131743335, null) + "\n\n" + ii6.M0(2131743334, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                ovbVarArr[0].setVisibility(8);
                ovbVarArr[1].setVisibility(0);
                ovbVarArr[1].setText(ii6.M0(2131743330, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            lb9VarArr[0].a(this.w == 1, z);
            lb9VarArr[1].a(this.w == 2, z);
            lb9VarArr[2].a(this.w == 3, z);
            a0(z);
        }
    }

    public final void c0(Context context, String str) {
        p79 p79Var = new p79(context, ii6.M0(2131745082, null), str, ii6.M0(2131746146, null), true);
        p79Var.m1.setImageBitmap(mqb.e(bm.M(60.0f), bm.M(60.0f), bm.y2(null, R.raw.qr_dog)));
        showDialog(p79Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ovb[] ovbVarArr = this.f;
        goa goaVar = this.K;
        ama[] amaVarArr = this.e;
        lb9[] lb9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ii6.M0(2131746246, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        gr5 gr5Var = this.parentLayout;
        final byte b2 = 0;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ii6.M0(2131745586, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new hc6(context);
        s69 s69Var = new s69(context, this.c, this.resourceProvider, true);
        this.b = s69Var;
        s69Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.x3(this.b, eyb.v0(null, eyb.m8, false));
        int i = -1;
        frameLayout.addView(this.b, j3f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: r69
            public final /* synthetic */ u69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                u69 u69Var = this.b;
                switch (b3) {
                    case 0:
                        u69Var.b0(p69.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        p69 p69Var = u69Var.x;
                        if (p69Var != null) {
                            int i2 = p69Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = u69Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    u69Var.b0(i2, true, new ki7(u69Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = u69Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = u69Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = u69Var.x.d;
                                        } else if (i3 == 3) {
                                            str = u69Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = u69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            u69Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                u69Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                u69Var.a[i3].setText(str);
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
            int f = p69.f(i2);
            lb9 lb9Var = new lb9(context, null);
            lb9VarArr[i2] = lb9Var;
            gzb.R(lb9Var, eyb.K0(true), gzb.M(eyb.X5), gzb.M(eyb.c6), null);
            lb9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                lb9VarArr[i2].c(ii6.M0(2131743340, null), f == this.w, true);
            } else if (i2 == 1) {
                lb9VarArr[i2].c(ii6.M0(2131743337, null), f == this.w, true);
            } else {
                lb9VarArr[i2].c(ii6.M0(2131743331, null), f == this.w, false);
            }
            this.c.addView(lb9VarArr[i2], j3f.o(-1, 50));
            lb9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        ama amaVar = new ama(context, (qs9) null);
        amaVarArr[0] = amaVar;
        this.c.addView(amaVar, j3f.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, j3f.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, j3f.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            gzb.A(this.a[i5], eyb.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = eyb.A6;
            gzb.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            gzb.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(bm.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((ii6.a0 ? 5 : 3) | 16);
            gzb.z(this.a[i5], eyb.F6, null);
            this.a[i5].setTransformHintToHeader(true);
            gzb.F(this.a[i5], eyb.e6, eyb.f6, eyb.j7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new t69(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new t69(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(sv7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new t69(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(ii6.M0(2131743349, null));
                this.a[i5].setText(goaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(ii6.M0(2131743344, null));
                this.a[i5].setText(Integer.toString(goaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(ii6.M0(2131743332, null));
                this.a[i5].setText(goaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(ii6.M0(2131743345, null));
                this.a[i5].setText(goaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(ii6.M0(2131743342, null));
                this.a[i5].setText(goaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], j3f.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new t6(this, (byte) 20));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            ovb ovbVar = new ovb(context);
            ovbVarArr[i7] = ovbVar;
            if (i7 == 0) {
                ovbVar.setText(ii6.M0(2131743346, null));
            } else {
                ovbVar.setText(ii6.M0(2131743335, null) + "\n\n" + ii6.M0(2131743334, null));
                ovbVarArr[i7].setVisibility(8);
            }
            this.c.addView(ovbVarArr[i7], j3f.o(-1, -2));
        }
        wwb wwbVar = new wwb(this.fragmentView.getContext());
        this.n = wwbVar;
        xv9 K0 = eyb.K0(true);
        int i8 = eyb.X5;
        czb M = gzb.M(i8);
        int i9 = eyb.c6;
        czb M2 = gzb.M(i9);
        wwbVar.setBackground(K0);
        gzb.j(wwbVar, K0, M, M2, null);
        this.n.b(ii6.M0(2131747076, null), false);
        TextView textView = this.n.getTextView();
        int i10 = eyb.k6;
        gzb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: r69
            public final /* synthetic */ u69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                u69 u69Var = this.b;
                switch (b3) {
                    case 0:
                        u69Var.b0(p69.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        p69 p69Var = u69Var.x;
                        if (p69Var != null) {
                            int i22 = p69Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = u69Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    u69Var.b0(i22, true, new ki7(u69Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = u69Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = u69Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = u69Var.x.d;
                                        } else if (i32 == 3) {
                                            str = u69Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = u69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            u69Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                u69Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                u69Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, j3f.o(-1, -2));
        this.n.setVisibility(8);
        ama amaVar2 = new ama(this.fragmentView.getContext(), (qs9) null);
        amaVarArr[2] = amaVar2;
        this.c.addView(amaVar2, 1, j3f.o(-1, -2));
        amaVarArr[2].setVisibility(8);
        wwb wwbVar2 = new wwb(context);
        this.h = wwbVar2;
        xv9 K02 = eyb.K0(true);
        czb M3 = gzb.M(i8);
        czb M4 = gzb.M(i9);
        wwbVar2.setBackground(K02);
        gzb.j(wwbVar2, K02, M3, M4, null);
        this.h.b(ii6.M0(2131745093, null), false);
        gzb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, j3f.o(-1, -2));
        this.h.setOnClickListener(new ly8(this, context, (byte) 3));
        ama amaVar3 = new ama(context, (qs9) null);
        amaVarArr[1] = amaVar3;
        this.c.addView(amaVar3, j3f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        a0(false);
        this.w = 0;
        b0(goaVar.a.a, false, null);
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
        ama[] amaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        p69 p69Var = null;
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
                        p69Var = p69.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (p69Var != null && p69Var.g()) {
                        this.x = p69Var;
                    }
                }
                p69 p69Var2 = this.x;
                wwb wwbVar = this.n;
                if (p69Var2 != null) {
                    if (wwbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        amaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (wwbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    amaVarArr[2].setVisibility(8);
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
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = eyb.v0(null, eyb.m8, false)) != this.N) {
                this.N = v0;
                bm.x3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            eyb.t0(eyb.B6);
            eyb.t0(eyb.A6);
            eyb.t0(eyb.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    gzb.l(editTextBoldCursor, 34, eyb.B6, null);
                    gzb.v(this.a[i], eyb.A6, null);
                    gzb.z(this.a[i], eyb.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k7a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.m8));
        arrayList.add(new izb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new izb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.B6));
                arrayList.add(new izb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.F6));
                i2++;
            }
        } else {
            arrayList.add(new izb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.A6));
            arrayList.add(new izb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.B6));
        }
        arrayList.add(new izb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        int i3 = 0;
        while (true) {
            ama[] amaVarArr = this.e;
            if (i3 >= amaVarArr.length) {
                break;
            }
            ama amaVar = amaVarArr[i3];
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
        bm.Y2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                gzb.X(this.h.getTextView(), this.G ? eyb.k6 : eyb.t6, null);
            }
            e0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            bm.H3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
