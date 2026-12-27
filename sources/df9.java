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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class df9 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public oxa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public bf9 b;
    public qi6 c;
    public LinearLayout d;
    public iva[] e;
    public xod[] f;
    public fqd h;
    public fqd n;
    public q4b r;
    public xj9[] s;
    public int w;
    public ye9 x;
    public String y;

    public df9() {
        super(null);
        this.e = new iva[3];
        this.f = new xod[2];
        this.s = new xj9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new ze9(this, (byte) 0);
        this.N = new oxa(ye9.i);
        this.M = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.b7));
        hashSet.add(Integer.valueOf(ord.a7));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        xod[] xodVarArr = this.f;
        oxa oxaVar = this.N;
        iva[] ivaVarArr = this.e;
        xj9[] xj9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(qo6.M0(2131746168, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        yw5 yw5Var = this.parentLayout;
        final byte b2 = 0;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 6));
        this.r = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new qi6(context);
        bf9 bf9Var = new bf9(context, this.c, this.resourceProvider, true);
        this.b = bf9Var;
        bf9Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        an.z3(this.b, ord.v0(null, ord.m8, false));
        int i = -1;
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: af9
            public final /* synthetic */ df9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                df9 df9Var = this.b;
                switch (b3) {
                    case 0:
                        df9Var.i0(ye9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        ye9 ye9Var = df9Var.x;
                        if (ye9Var != null) {
                            int i2 = ye9Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = df9Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    df9Var.i0(i2, true, new xr7(df9Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = df9Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = df9Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = df9Var.x.d;
                                        } else if (i3 == 3) {
                                            str = df9Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = df9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            df9Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                df9Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                df9Var.a[i3].setText(str);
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
            int f = ye9.f(i2);
            xj9 xj9Var = new xj9(context, null);
            xj9VarArr[i2] = xj9Var;
            qsd.R(xj9Var, ord.L0(true), qsd.M(ord.X5), qsd.M(ord.c6), null);
            xj9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                xj9VarArr[i2].c(qo6.M0(2131743231, null), f == this.w, true);
            } else if (i2 == 1) {
                xj9VarArr[i2].c(qo6.M0(2131743228, null), f == this.w, true);
            } else {
                xj9VarArr[i2].c(qo6.M0(2131743222, null), f == this.w, false);
            }
            this.c.addView(xj9VarArr[i2], tzg.o(-1, 50));
            xj9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        iva ivaVar = new iva(context, (de9) null);
        ivaVarArr[0] = ivaVar;
        this.c.addView(ivaVar, tzg.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(an.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, tzg.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, tzg.o(-1, 64));
            this.a[i3] = new EditTextBoldCursor(context);
            this.a[i3].setTag(Integer.valueOf(i3));
            this.a[i3].setTextSize(1, 16.0f);
            qsd.A(this.a[i3], ord.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i3];
            int i5 = ord.A6;
            qsd.X(editTextBoldCursor, i5, null);
            this.a[i3].setBackground(null);
            qsd.v(this.a[i3], i5, null);
            this.a[i3].setCursorSize(an.M(20.0f));
            this.a[i3].setCursorWidth(1.5f);
            this.a[i3].setSingleLine(true);
            this.a[i3].setGravity((qo6.a0 ? 5 : 3) | 16);
            qsd.z(this.a[i3], ord.F6, null);
            this.a[i3].setTransformHintToHeader(true);
            qsd.F(this.a[i3], ord.e6, ord.f6, ord.j7, null);
            if (i3 == 0) {
                this.a[i3].setInputType(524305);
                this.a[i3].addTextChangedListener(new cf9(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i3 == 1) {
                    editTextBoldCursorArr[i3].setInputType(2);
                    this.a[i3].addTextChangedListener(new cf9(this, (byte) 1));
                } else if (i3 == 3) {
                    editTextBoldCursorArr[i3].setInputType(e38.M1);
                    this.a[i3].setTypeface(Typeface.DEFAULT);
                    this.a[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i3].setInputType(524289);
                }
            }
            if (i3 == 4) {
                this.a[i3].addTextChangedListener(new cf9(this, (byte) 2));
            }
            this.a[i3].setImeOptions(268435461);
            if (i3 == 0) {
                this.a[i3].setHintText(qo6.M0(2131743240, null));
                this.a[i3].setText(oxaVar.a.b);
            } else if (i3 == 1) {
                this.a[i3].setHintText(qo6.M0(2131743235, null));
                this.a[i3].setText(Integer.toString(oxaVar.a.c));
            } else if (i3 == 2) {
                this.a[i3].setHintText(qo6.M0(2131743223, null));
                this.a[i3].setText(oxaVar.a.d);
            } else if (i3 == 3) {
                this.a[i3].setHintText(qo6.M0(2131743236, null));
                this.a[i3].setText(oxaVar.a.e);
            } else if (i3 == 4) {
                this.a[i3].setHintText(qo6.M0(2131743233, null));
                this.a[i3].setText(oxaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i3];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i3].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i3], tzg.d(-1, -1.0f, 51, 17.0f, i3 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i3].setOnEditorActionListener(new t6(this, (byte) 21));
            i3++;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            xod xodVar = new xod(context);
            xodVarArr[i6] = xodVar;
            if (i6 == 0) {
                xodVar.setText(qo6.M0(2131743237, null));
            } else {
                xodVar.setText(qo6.M0(2131743226, null) + "\n\n" + qo6.M0(2131743225, null));
                xodVarArr[i6].setVisibility(8);
            }
            this.c.addView(xodVarArr[i6], tzg.o(-1, -2));
        }
        fqd fqdVar = new fqd(this.fragmentView.getContext());
        this.n = fqdVar;
        e4a L0 = ord.L0(true);
        int i7 = ord.X5;
        msd M = qsd.M(i7);
        int i8 = ord.c6;
        msd M2 = qsd.M(i8);
        fqdVar.setBackground(L0);
        qsd.j(fqdVar, L0, M, M2, null);
        this.n.b(qo6.M0(2131746999, null), false);
        TextView textView = this.n.getTextView();
        int i9 = ord.k6;
        qsd.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: af9
            public final /* synthetic */ df9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                df9 df9Var = this.b;
                switch (b3) {
                    case 0:
                        df9Var.i0(ye9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        ye9 ye9Var = df9Var.x;
                        if (ye9Var != null) {
                            int i22 = ye9Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = df9Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    df9Var.i0(i22, true, new xr7(df9Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = df9Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = df9Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = df9Var.x.d;
                                        } else if (i32 == 3) {
                                            str = df9Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = df9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            df9Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                df9Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                df9Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, tzg.o(-1, -2));
        this.n.setVisibility(8);
        iva ivaVar2 = new iva(this.fragmentView.getContext(), (de9) null);
        ivaVarArr[2] = ivaVar2;
        this.c.addView(ivaVar2, 1, tzg.o(-1, -2));
        ivaVarArr[2].setVisibility(8);
        fqd fqdVar2 = new fqd(context);
        this.h = fqdVar2;
        e4a L02 = ord.L0(true);
        msd M3 = qsd.M(i7);
        msd M4 = qsd.M(i8);
        fqdVar2.setBackground(L02);
        qsd.j(fqdVar2, L02, M3, M4, null);
        this.h.b(qo6.M0(2131745015, null), false);
        qsd.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, tzg.o(-1, -2));
        this.h.setOnClickListener(new n69(this, context, (byte) 3));
        iva ivaVar3 = new iva(context, (de9) null);
        ivaVarArr[1] = ivaVar3;
        this.c.addView(ivaVar3, tzg.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        h0(false);
        this.w = 0;
        i0(oxaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lga getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        arrayList.add(new ssd(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new ssd(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.B6));
                arrayList.add(new ssd(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.F6));
                i2++;
            }
        } else {
            arrayList.add(new ssd((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
            arrayList.add(new ssd((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.B6));
        }
        arrayList.add(new ssd((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        int i3 = 0;
        while (true) {
            iva[] ivaVarArr = this.e;
            if (i3 >= ivaVarArr.length) {
                break;
            }
            iva ivaVar = ivaVarArr[i3];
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
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(x5f.l(editTextBoldCursor.getText().toString())) || x5f.f(this.a[4].getText().toString()) == null);
        if (this.J != z2) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.setDuration(200L);
                this.K.addUpdateListener(new d79(this, (byte) 6));
            }
            if (z) {
                float[] fArr = this.I;
                fArr[0] = this.H;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.K.start();
            } else {
                this.H = z2 ? 1.0f : 0.0f;
                qsd.X(this.h.getTextView(), z2 ? ord.k6 : ord.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.J = z2;
        }
    }

    public final void i0(int i, boolean z, xr7 xr7Var) {
        xj9[] xj9VarArr = this.s;
        xod[] xodVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) d93.f).setDuration(250L);
                if (xr7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(xr7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                xodVarArr[0].setVisibility(0);
                xodVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                xodVarArr[0].setVisibility(8);
                xodVarArr[1].setVisibility(0);
                xodVarArr[1].setText(qo6.M0(2131743226, null) + "\n\n" + qo6.M0(2131743225, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                xodVarArr[0].setVisibility(8);
                xodVarArr[1].setVisibility(0);
                xodVarArr[1].setText(qo6.M0(2131743221, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            xj9VarArr[0].a(this.w == 1, z);
            xj9VarArr[1].a(this.w == 2, z);
            xj9VarArr[2].a(this.w == 3, z);
            h0(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(Context context, String str) {
        zf9 zf9Var = new zf9(context, qo6.M0(2131745004, null), str, qo6.M0(2131746068, null), true);
        zf9Var.p1.setImageBitmap(k0c.e(an.M(60.0f), an.M(60.0f), an.z2(null, R.raw.qr_dog)));
        showDialog(zf9Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        String str;
        iva[] ivaVarArr = this.e;
        ClipData primaryClip = this.L.getPrimaryClip();
        ye9 ye9Var = null;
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
                        ye9Var = ye9.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (ye9Var != null && ye9Var.g()) {
                        this.x = ye9Var;
                    }
                }
                ye9 ye9Var2 = this.x;
                fqd fqdVar = this.n;
                if (ye9Var2 != null) {
                    if (fqdVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        ivaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (fqdVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    ivaVarArr[2].setVisibility(8);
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
            if (this.b != null && (v0 = ord.v0(null, ord.m8, false)) != this.Q) {
                this.Q = v0;
                an.z3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            ord.t0(ord.B6);
            ord.t0(ord.A6);
            ord.t0(ord.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    qsd.l(editTextBoldCursor, 34, ord.B6, null);
                    qsd.v(this.a[i], ord.A6, null);
                    qsd.z(this.a[i], ord.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
                qsd.X(this.h.getTextView(), this.J ? ord.k6 : ord.t6, null);
            }
            l0();
        } catch (Exception e) {
            mk4.g(e, true);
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
