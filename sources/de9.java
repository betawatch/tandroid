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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class de9 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public owa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public be9 b;
    public oi6 c;
    public LinearLayout d;
    public iua[] e;
    public ond[] f;
    public wod h;
    public wod n;
    public r3b r;
    public xi9[] s;
    public int w;
    public yd9 x;
    public String y;

    public de9() {
        super(null);
        this.e = new iua[3];
        this.f = new ond[2];
        this.s = new xi9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new zd9(this, (byte) 0);
        this.N = new owa(yd9.i);
        this.M = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.D6));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.b7));
        hashSet.add(Integer.valueOf(fqd.a7));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ond[] ondVarArr = this.f;
        owa owaVar = this.N;
        iua[] iuaVarArr = this.e;
        xi9[] xi9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(oo6.M0(2131746168, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ww5 ww5Var = this.parentLayout;
        final byte b2 = 0;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 5));
        this.r = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new oi6(context);
        be9 be9Var = new be9(context, this.c, this.resourceProvider, true);
        this.b = be9Var;
        be9Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        an.z3(this.b, fqd.v0(null, fqd.m8, false));
        int i = -1;
        frameLayout.addView(this.b, hyg.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: ae9
            public final /* synthetic */ de9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                de9 de9Var = this.b;
                switch (b3) {
                    case 0:
                        de9Var.i0(yd9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        yd9 yd9Var = de9Var.x;
                        if (yd9Var != null) {
                            int i2 = yd9Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = de9Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    de9Var.i0(i2, true, new jr7(de9Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = de9Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = de9Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = de9Var.x.d;
                                        } else if (i3 == 3) {
                                            str = de9Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = de9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            de9Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                de9Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                de9Var.a[i3].setText(str);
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
            int f = yd9.f(i2);
            xi9 xi9Var = new xi9(context, null);
            xi9VarArr[i2] = xi9Var;
            hrd.R(xi9Var, fqd.L0(true), hrd.M(fqd.X5), hrd.M(fqd.c6), null);
            xi9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                xi9VarArr[i2].c(oo6.M0(2131743231, null), f == this.w, true);
            } else if (i2 == 1) {
                xi9VarArr[i2].c(oo6.M0(2131743228, null), f == this.w, true);
            } else {
                xi9VarArr[i2].c(oo6.M0(2131743222, null), f == this.w, false);
            }
            this.c.addView(xi9VarArr[i2], hyg.o(-1, 50));
            xi9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        iua iuaVar = new iua(context, (dd9) null);
        iuaVarArr[0] = iuaVar;
        this.c.addView(iuaVar, hyg.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(an.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, hyg.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, hyg.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            hrd.A(this.a[i5], fqd.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = fqd.A6;
            hrd.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            hrd.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(an.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((oo6.a0 ? 5 : 3) | 16);
            hrd.z(this.a[i5], fqd.F6, null);
            this.a[i5].setTransformHintToHeader(true);
            hrd.F(this.a[i5], fqd.e6, fqd.f6, fqd.j7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new ce9(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new ce9(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(q28.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new ce9(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(oo6.M0(2131743240, null));
                this.a[i5].setText(owaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(oo6.M0(2131743235, null));
                this.a[i5].setText(Integer.toString(owaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(oo6.M0(2131743223, null));
                this.a[i5].setText(owaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(oo6.M0(2131743236, null));
                this.a[i5].setText(owaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(oo6.M0(2131743233, null));
                this.a[i5].setText(owaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], hyg.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new t6(this, (byte) 21));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            ond ondVar = new ond(context);
            ondVarArr[i7] = ondVar;
            if (i7 == 0) {
                ondVar.setText(oo6.M0(2131743237, null));
            } else {
                ondVar.setText(oo6.M0(2131743226, null) + "\n\n" + oo6.M0(2131743225, null));
                ondVarArr[i7].setVisibility(8);
            }
            this.c.addView(ondVarArr[i7], hyg.o(-1, -2));
        }
        wod wodVar = new wod(this.fragmentView.getContext());
        this.n = wodVar;
        f3a L0 = fqd.L0(true);
        int i8 = fqd.X5;
        drd M = hrd.M(i8);
        int i9 = fqd.c6;
        drd M2 = hrd.M(i9);
        wodVar.setBackground(L0);
        hrd.j(wodVar, L0, M, M2, null);
        this.n.b(oo6.M0(2131746999, null), false);
        TextView textView = this.n.getTextView();
        int i10 = fqd.k6;
        hrd.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: ae9
            public final /* synthetic */ de9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                de9 de9Var = this.b;
                switch (b3) {
                    case 0:
                        de9Var.i0(yd9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        yd9 yd9Var = de9Var.x;
                        if (yd9Var != null) {
                            int i22 = yd9Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = de9Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    de9Var.i0(i22, true, new jr7(de9Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = de9Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = de9Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = de9Var.x.d;
                                        } else if (i32 == 3) {
                                            str = de9Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = de9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            de9Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                de9Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                de9Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, hyg.o(-1, -2));
        this.n.setVisibility(8);
        iua iuaVar2 = new iua(this.fragmentView.getContext(), (dd9) null);
        iuaVarArr[2] = iuaVar2;
        this.c.addView(iuaVar2, 1, hyg.o(-1, -2));
        iuaVarArr[2].setVisibility(8);
        wod wodVar2 = new wod(context);
        this.h = wodVar2;
        f3a L02 = fqd.L0(true);
        drd M3 = hrd.M(i8);
        drd M4 = hrd.M(i9);
        wodVar2.setBackground(L02);
        hrd.j(wodVar2, L02, M3, M4, null);
        this.h.b(oo6.M0(2131745015, null), false);
        hrd.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, hyg.o(-1, -2));
        this.h.setOnClickListener(new o59(this, context, (byte) 3));
        iua iuaVar3 = new iua(context, (dd9) null);
        iuaVarArr[1] = iuaVar3;
        this.c.addView(iuaVar3, hyg.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        h0(false);
        this.w = 0;
        i0(owaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.m8));
        arrayList.add(new jrd(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new jrd(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.B6));
                arrayList.add(new jrd(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.F6));
                i2++;
            }
        } else {
            arrayList.add(new jrd((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A6));
            arrayList.add(new jrd((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.B6));
        }
        arrayList.add(new jrd((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        int i3 = 0;
        while (true) {
            iua[] iuaVarArr = this.e;
            if (i3 >= iuaVarArr.length) {
                break;
            }
            iua iuaVar = iuaVarArr[i3];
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
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(i4f.l(editTextBoldCursor.getText().toString())) || i4f.f(this.a[4].getText().toString()) == null);
        if (this.J != z2) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.setDuration(200L);
                this.K.addUpdateListener(new e69(this, (byte) 6));
            }
            if (z) {
                float[] fArr = this.I;
                fArr[0] = this.H;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.K.start();
            } else {
                this.H = z2 ? 1.0f : 0.0f;
                hrd.X(this.h.getTextView(), z2 ? fqd.k6 : fqd.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.J = z2;
        }
    }

    public final void i0(int i, boolean z, jr7 jr7Var) {
        xi9[] xi9VarArr = this.s;
        ond[] ondVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) c93.f).setDuration(250L);
                if (jr7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(jr7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                ondVarArr[0].setVisibility(0);
                ondVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                ondVarArr[0].setVisibility(8);
                ondVarArr[1].setVisibility(0);
                ondVarArr[1].setText(oo6.M0(2131743226, null) + "\n\n" + oo6.M0(2131743225, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                ondVarArr[0].setVisibility(8);
                ondVarArr[1].setVisibility(0);
                ondVarArr[1].setText(oo6.M0(2131743221, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            xi9VarArr[0].a(this.w == 1, z);
            xi9VarArr[1].a(this.w == 2, z);
            xi9VarArr[2].a(this.w == 3, z);
            h0(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(Context context, String str) {
        ze9 ze9Var = new ze9(context, oo6.M0(2131745004, null), str, oo6.M0(2131746068, null), true);
        ze9Var.p1.setImageBitmap(dzb.e(an.M(60.0f), an.M(60.0f), an.z2(null, R.raw.qr_dog)));
        showDialog(ze9Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        String str;
        iua[] iuaVarArr = this.e;
        ClipData primaryClip = this.L.getPrimaryClip();
        yd9 yd9Var = null;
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
                        yd9Var = yd9.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (yd9Var != null && yd9Var.g()) {
                        this.x = yd9Var;
                    }
                }
                yd9 yd9Var2 = this.x;
                wod wodVar = this.n;
                if (yd9Var2 != null) {
                    if (wodVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        iuaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (wodVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    iuaVarArr[2].setVisibility(8);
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
            if (this.b != null && (v0 = fqd.v0(null, fqd.m8, false)) != this.Q) {
                this.Q = v0;
                an.z3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            fqd.t0(fqd.B6);
            fqd.t0(fqd.A6);
            fqd.t0(fqd.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    hrd.l(editTextBoldCursor, 34, fqd.B6, null);
                    hrd.v(this.a[i], fqd.A6, null);
                    hrd.z(this.a[i], fqd.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            lk4.g(e, true);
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
        an.a3(getParentActivity(), this.classGuid);
        this.L.addPrimaryClipChangedListener(this.P);
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.K) == null || !valueAnimator.isRunning())) {
                hrd.X(this.h.getTextView(), this.J ? fqd.k6 : fqd.t6, null);
            }
            l0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            an.J3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
