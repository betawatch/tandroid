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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q69 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public coa K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public o69 b;
    public ec6 c;
    public LinearLayout d;
    public wla[] e;
    public fvb[] f;
    public nwb h;
    public nwb n;
    public bva r;
    public hb9[] s;
    public int w;
    public l69 x;
    public String y;

    public q69() {
        super(null);
        this.e = new wla[3];
        this.f = new fvb[2];
        this.s = new hb9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new m69(this, (byte) 0);
        this.K = new coa(l69.i);
        this.J = true;
    }

    public final void a0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(j9d.l(editTextBoldCursor.getText().toString())) || j9d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new b29(this, (byte) 3));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                xyb.X(this.h.getTextView(), z2 ? vxb.k6 : vxb.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.D6));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.b7));
        hashSet.add(Integer.valueOf(vxb.a7));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    public final void b0(int i, boolean z, gi7 gi7Var) {
        hb9[] hb9VarArr = this.s;
        fvb[] fvbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) f73.f).setDuration(250L);
                if (gi7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(gi7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                fvbVarArr[0].setVisibility(0);
                fvbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                fvbVarArr[0].setVisibility(8);
                fvbVarArr[1].setVisibility(0);
                fvbVarArr[1].setText(fi6.M0(2131743335, null) + "\n\n" + fi6.M0(2131743334, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                fvbVarArr[0].setVisibility(8);
                fvbVarArr[1].setVisibility(0);
                fvbVarArr[1].setText(fi6.M0(2131743330, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            hb9VarArr[0].a(this.w == 1, z);
            hb9VarArr[1].a(this.w == 2, z);
            hb9VarArr[2].a(this.w == 3, z);
            a0(z);
        }
    }

    public final void c0(Context context, String str) {
        l79 l79Var = new l79(context, fi6.M0(2131745082, null), str, fi6.M0(2131746146, null), true);
        l79Var.m1.setImageBitmap(bqb.e(bm.M(60.0f), bm.M(60.0f), bm.y2(null, R.raw.qr_dog)));
        showDialog(l79Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        fvb[] fvbVarArr = this.f;
        coa coaVar = this.K;
        wla[] wlaVarArr = this.e;
        hb9[] hb9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fi6.M0(2131746246, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        dr5 dr5Var = this.parentLayout;
        final byte b2 = 0;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, fi6.M0(2131745586, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new ec6(context);
        o69 o69Var = new o69(context, this.c, this.resourceProvider, true);
        this.b = o69Var;
        o69Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.x3(this.b, vxb.v0(null, vxb.m8, false));
        int i = -1;
        frameLayout.addView(this.b, x2f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: n69
            public final /* synthetic */ q69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                q69 q69Var = this.b;
                switch (b3) {
                    case 0:
                        q69Var.b0(l69.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        l69 l69Var = q69Var.x;
                        if (l69Var != null) {
                            int i2 = l69Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = q69Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    q69Var.b0(i2, true, new gi7(q69Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = q69Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = q69Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = q69Var.x.d;
                                        } else if (i3 == 3) {
                                            str = q69Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = q69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            q69Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                q69Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q69Var.a[i3].setText(str);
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
            int f = l69.f(i2);
            hb9 hb9Var = new hb9(context, null);
            hb9VarArr[i2] = hb9Var;
            xyb.R(hb9Var, vxb.K0(true), xyb.M(vxb.X5), xyb.M(vxb.c6), null);
            hb9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                hb9VarArr[i2].c(fi6.M0(2131743340, null), f == this.w, true);
            } else if (i2 == 1) {
                hb9VarArr[i2].c(fi6.M0(2131743337, null), f == this.w, true);
            } else {
                hb9VarArr[i2].c(fi6.M0(2131743331, null), f == this.w, false);
            }
            this.c.addView(hb9VarArr[i2], x2f.o(-1, 50));
            hb9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        wla wlaVar = new wla(context, (ms9) null);
        wlaVarArr[0] = wlaVar;
        this.c.addView(wlaVar, x2f.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, x2f.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, x2f.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            xyb.A(this.a[i5], vxb.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = vxb.A6;
            xyb.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            xyb.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(bm.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((fi6.a0 ? 5 : 3) | 16);
            xyb.z(this.a[i5], vxb.F6, null);
            this.a[i5].setTransformHintToHeader(true);
            xyb.F(this.a[i5], vxb.e6, vxb.f6, vxb.j7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new p69(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new p69(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(ov7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new p69(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(fi6.M0(2131743349, null));
                this.a[i5].setText(coaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(fi6.M0(2131743344, null));
                this.a[i5].setText(Integer.toString(coaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(fi6.M0(2131743332, null));
                this.a[i5].setText(coaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(fi6.M0(2131743345, null));
                this.a[i5].setText(coaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(fi6.M0(2131743342, null));
                this.a[i5].setText(coaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], x2f.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new t6(this, (byte) 20));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            fvb fvbVar = new fvb(context);
            fvbVarArr[i7] = fvbVar;
            if (i7 == 0) {
                fvbVar.setText(fi6.M0(2131743346, null));
            } else {
                fvbVar.setText(fi6.M0(2131743335, null) + "\n\n" + fi6.M0(2131743334, null));
                fvbVarArr[i7].setVisibility(8);
            }
            this.c.addView(fvbVarArr[i7], x2f.o(-1, -2));
        }
        nwb nwbVar = new nwb(this.fragmentView.getContext());
        this.n = nwbVar;
        tv9 K0 = vxb.K0(true);
        int i8 = vxb.X5;
        tyb M = xyb.M(i8);
        int i9 = vxb.c6;
        tyb M2 = xyb.M(i9);
        nwbVar.setBackground(K0);
        xyb.j(nwbVar, K0, M, M2, null);
        this.n.b(fi6.M0(2131747076, null), false);
        TextView textView = this.n.getTextView();
        int i10 = vxb.k6;
        xyb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: n69
            public final /* synthetic */ q69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                q69 q69Var = this.b;
                switch (b3) {
                    case 0:
                        q69Var.b0(l69.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        l69 l69Var = q69Var.x;
                        if (l69Var != null) {
                            int i22 = l69Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = q69Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    q69Var.b0(i22, true, new gi7(q69Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = q69Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = q69Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = q69Var.x.d;
                                        } else if (i32 == 3) {
                                            str = q69Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = q69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            q69Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                q69Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                q69Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, x2f.o(-1, -2));
        this.n.setVisibility(8);
        wla wlaVar2 = new wla(this.fragmentView.getContext(), (ms9) null);
        wlaVarArr[2] = wlaVar2;
        this.c.addView(wlaVar2, 1, x2f.o(-1, -2));
        wlaVarArr[2].setVisibility(8);
        nwb nwbVar2 = new nwb(context);
        this.h = nwbVar2;
        tv9 K02 = vxb.K0(true);
        tyb M3 = xyb.M(i8);
        tyb M4 = xyb.M(i9);
        nwbVar2.setBackground(K02);
        xyb.j(nwbVar2, K02, M3, M4, null);
        this.h.b(fi6.M0(2131745093, null), false);
        xyb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, x2f.o(-1, -2));
        this.h.setOnClickListener(new gy8(this, context, (byte) 3));
        wla wlaVar3 = new wla(context, (ms9) null);
        wlaVarArr[1] = wlaVar3;
        this.c.addView(wlaVar3, x2f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        a0(false);
        this.w = 0;
        b0(coaVar.a.a, false, null);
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
        wla[] wlaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        l69 l69Var = null;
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
                        l69Var = l69.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (l69Var != null && l69Var.g()) {
                        this.x = l69Var;
                    }
                }
                l69 l69Var2 = this.x;
                nwb nwbVar = this.n;
                if (l69Var2 != null) {
                    if (nwbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        wlaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (nwbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    wlaVarArr[2].setVisibility(8);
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
            if (this.b != null && (v0 = vxb.v0(null, vxb.m8, false)) != this.N) {
                this.N = v0;
                bm.x3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            vxb.t0(vxb.B6);
            vxb.t0(vxb.A6);
            vxb.t0(vxb.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    xyb.l(editTextBoldCursor, 34, vxb.B6, null);
                    xyb.v(this.a[i], vxb.A6, null);
                    xyb.z(this.a[i], vxb.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final g7a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.m8));
        arrayList.add(new zyb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new zyb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.B6));
                arrayList.add(new zyb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.F6));
                i2++;
            }
        } else {
            arrayList.add(new zyb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A6));
            arrayList.add(new zyb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.B6));
        }
        arrayList.add(new zyb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.X5));
        int i3 = 0;
        while (true) {
            wla[] wlaVarArr = this.e;
            if (i3 >= wlaVarArr.length) {
                break;
            }
            wla wlaVar = wlaVarArr[i3];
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
                xyb.X(this.h.getTextView(), this.G ? vxb.k6 : vxb.t6, null);
            }
            e0();
        } catch (Exception e) {
            zf4.g(e, true);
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
