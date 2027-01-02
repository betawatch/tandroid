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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ez8 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public xda N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public cz8 b;
    public z66 c;
    public LinearLayout d;
    public uba[] e;
    public mse[] f;
    public tte h;
    public tte n;
    public vja r;
    public t39[] s;
    public int w;
    public zy8 x;
    public String y;

    public ez8() {
        super(null);
        this.e = new uba[3];
        this.f = new mse[2];
        this.s = new t39[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new az8(this, (byte) 0);
        this.N = new xda(zy8.i);
        this.M = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.D6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.b7));
        hashSet.add(Integer.valueOf(eve.a7));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b;
        mse[] mseVarArr = this.f;
        xda xdaVar = this.N;
        uba[] ubaVarArr = this.e;
        t39[] t39VarArr = this.s;
        final byte b2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(md6.M0(2131746135, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        hm5 hm5Var = this.parentLayout;
        final byte b3 = 0;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 12));
        this.r = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new z66(context);
        cz8 cz8Var = new cz8(context, this.c, this.resourceProvider, true);
        this.b = cz8Var;
        cz8Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        pm.z3(this.b, eve.v0(null, eve.m8, false));
        int i = -1;
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: bz8
            public final /* synthetic */ ez8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b4 = b3;
                ez8 ez8Var = this.b;
                switch (b4) {
                    case 0:
                        ez8Var.g0(zy8.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        zy8 zy8Var = ez8Var.x;
                        if (zy8Var != null) {
                            int i2 = zy8Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = ez8Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    ez8Var.g0(i2, true, new ff7(ez8Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = ez8Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = ez8Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = ez8Var.x.d;
                                        } else if (i3 == 3) {
                                            str = ez8Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = ez8Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            ez8Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                ez8Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                ez8Var.a[i3].setText(str);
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
            int f = zy8.f(i2);
            t39 t39Var = new t39(context, null);
            t39VarArr[i2] = t39Var;
            fwe.R(t39Var, eve.L0(true), fwe.M(eve.X5), fwe.M(eve.c6), null);
            t39VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                t39VarArr[i2].c(md6.M0(2131743133, null), f == this.w, true);
            } else if (i2 == 1) {
                t39VarArr[i2].c(md6.M0(2131743130, null), f == this.w, true);
            } else {
                t39VarArr[i2].c(md6.M0(2131743124, null), f == this.w, false);
            }
            this.c.addView(t39VarArr[i2], f2i.o(-1, 50));
            t39VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        uba ubaVar = new uba(context, (s98) null);
        ubaVarArr[0] = ubaVar;
        this.c.addView(ubaVar, f2i.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(pm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, f2i.o(-1, -2));
        int i3 = 5;
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        while (true) {
            b = 2;
            if (i4 >= i3) {
                break;
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, f2i.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            fwe.A(this.a[i4], eve.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i5 = eve.A6;
            fwe.X(editTextBoldCursor, i5, null);
            this.a[i4].setBackground(null);
            fwe.v(this.a[i4], i5, null);
            this.a[i4].setCursorSize(pm.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            this.a[i4].setGravity((md6.a0 ? 5 : 3) | 16);
            fwe.z(this.a[i4], eve.F6, null);
            this.a[i4].setTransformHintToHeader(true);
            fwe.F(this.a[i4], eve.e6, eve.f6, eve.j7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new dz8(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new dz8(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(jq7.M1);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new dz8(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 == 0) {
                this.a[i4].setHintText(md6.M0(2131743142, null));
                this.a[i4].setText(xdaVar.a.b);
            } else if (i4 == 1) {
                this.a[i4].setHintText(md6.M0(2131743137, null));
                this.a[i4].setText(Integer.toString(xdaVar.a.c));
            } else if (i4 == 2) {
                this.a[i4].setHintText(md6.M0(2131743125, null));
                this.a[i4].setText(xdaVar.a.d);
            } else if (i4 == 3) {
                this.a[i4].setHintText(md6.M0(2131743138, null));
                this.a[i4].setText(xdaVar.a.e);
            } else if (i4 == 4) {
                this.a[i4].setHintText(md6.M0(2131743135, null));
                this.a[i4].setText(xdaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i4].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i4], f2i.d(-1, -1.0f, 51, 17.0f, i4 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new u6(this, (byte) 21));
            i4++;
            i3 = 5;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            mse mseVar = new mse(context);
            mseVarArr[i6] = mseVar;
            if (i6 == 0) {
                mseVar.setText(md6.M0(2131743139, null));
            } else {
                mseVar.setText(md6.M0(2131743128, null) + "\n\n" + md6.M0(2131743127, null));
                mseVarArr[i6].setVisibility(8);
            }
            this.c.addView(mseVarArr[i6], f2i.o(-1, -2));
        }
        tte tteVar = new tte(this.fragmentView.getContext());
        this.n = tteVar;
        km9 L0 = eve.L0(true);
        int i7 = eve.X5;
        bwe M = fwe.M(i7);
        int i8 = eve.c6;
        bwe M2 = fwe.M(i8);
        tteVar.setBackground(L0);
        fwe.j(tteVar, L0, M, M2, null);
        this.n.b(md6.M0(2131746966, null), false);
        TextView textView = this.n.getTextView();
        int i9 = eve.k6;
        fwe.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: bz8
            public final /* synthetic */ ez8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b4 = b2;
                ez8 ez8Var = this.b;
                switch (b4) {
                    case 0:
                        ez8Var.g0(zy8.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        zy8 zy8Var = ez8Var.x;
                        if (zy8Var != null) {
                            int i22 = zy8Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = ez8Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    ez8Var.g0(i22, true, new ff7(ez8Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = ez8Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = ez8Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = ez8Var.x.d;
                                        } else if (i32 == 3) {
                                            str = ez8Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = ez8Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            ez8Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                ez8Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                ez8Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, f2i.o(-1, -2));
        this.n.setVisibility(8);
        uba ubaVar2 = new uba(this.fragmentView.getContext(), (s98) null);
        ubaVarArr[2] = ubaVar2;
        this.c.addView(ubaVar2, 1, f2i.o(-1, -2));
        ubaVarArr[2].setVisibility(8);
        tte tteVar2 = new tte(context);
        this.h = tteVar2;
        km9 L02 = eve.L0(true);
        bwe M3 = fwe.M(i7);
        bwe M4 = fwe.M(i8);
        tteVar2.setBackground(L02);
        fwe.j(tteVar2, L02, M3, M4, null);
        this.h.b(md6.M0(2131744982, null), false);
        fwe.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, f2i.o(-1, -2));
        this.h.setOnClickListener(new pr8(this, context, b));
        uba ubaVar3 = new uba(context, (s98) null);
        ubaVarArr[1] = ubaVar3;
        this.c.addView(ubaVar3, f2i.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        e0(false);
        this.w = 0;
        g0(xdaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        i0();
        return this.fragmentView;
    }

    public final void e0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.A(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(q7g.l(editTextBoldCursor.getText().toString())) || q7g.f(this.a[4].getText().toString()) == null);
        if (this.J != z2) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.setDuration(200L);
                this.K.addUpdateListener(new ds8(this, (byte) 6));
            }
            if (z) {
                float[] fArr = this.I;
                fArr[0] = this.H;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.K.start();
            } else {
                this.H = z2 ? 1.0f : 0.0f;
                fwe.X(this.h.getTextView(), z2 ? eve.k6 : eve.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.J = z2;
        }
    }

    public final void g0(int i, boolean z, ff7 ff7Var) {
        t39[] t39VarArr = this.s;
        mse[] mseVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) q33.f).setDuration(250L);
                if (ff7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(ff7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                mseVarArr[0].setVisibility(0);
                mseVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                mseVarArr[0].setVisibility(8);
                mseVarArr[1].setVisibility(0);
                mseVarArr[1].setText(md6.M0(2131743128, null) + "\n\n" + md6.M0(2131743127, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                mseVarArr[0].setVisibility(8);
                mseVarArr[1].setVisibility(0);
                mseVarArr[1].setText(md6.M0(2131743123, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            t39VarArr[0].a(this.w == 1, z);
            t39VarArr[1].a(this.w == 2, z);
            t39VarArr[2].a(this.w == 3, z);
            e0(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final by9 getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m8));
        arrayList.add(new hwe(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new hwe(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.B6));
                arrayList.add(new hwe(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.F6));
                i2++;
            }
        } else {
            arrayList.add(new hwe((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A6));
            arrayList.add(new hwe((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.B6));
        }
        arrayList.add(new hwe((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        int i3 = 0;
        while (true) {
            uba[] ubaVarArr = this.e;
            if (i3 >= ubaVarArr.length) {
                break;
            }
            uba ubaVar = ubaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(Context context, String str) {
        a09 a09Var = new a09(context, md6.M0(2131744971, null), str, md6.M0(2131746035, null), true);
        a09Var.p1.setImageBitmap(beb.e(pm.M(60.0f), pm.M(60.0f), pm.z2(null, R.raw.qr_dog)));
        showDialog(a09Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0() {
        String str;
        uba[] ubaVarArr = this.e;
        ClipData primaryClip = this.L.getPrimaryClip();
        zy8 zy8Var = null;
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
                        zy8Var = zy8.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (zy8Var != null && zy8Var.g()) {
                        this.x = zy8Var;
                    }
                }
                zy8 zy8Var2 = this.x;
                tte tteVar = this.n;
                if (zy8Var2 != null) {
                    if (tteVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        ubaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (tteVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    ubaVarArr[2].setVisibility(8);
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = eve.v0(null, eve.m8, false)) != this.Q) {
                this.Q = v0;
                pm.z3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            eve.t0(eve.B6);
            eve.t0(eve.A6);
            eve.t0(eve.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    fwe.l(editTextBoldCursor, 34, eve.B6, null);
                    fwe.v(this.a[i], eve.A6, null);
                    fwe.z(this.a[i], eve.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            xc4.g(e, true);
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
        pm.a3(getParentActivity(), this.classGuid);
        this.L.addPrimaryClipChangedListener(this.P);
        i0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.K) == null || !valueAnimator.isRunning())) {
                fwe.X(this.h.getTextView(), this.J ? eve.k6 : eve.t6, null);
            }
            j0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            pm.J3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
