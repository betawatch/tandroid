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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class he9 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public wwa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public fe9 b;
    public ui6 c;
    public LinearLayout d;
    public qua[] e;
    public m4c[] f;
    public u5c h;
    public u5c n;
    public y3b r;
    public cj9[] s;
    public int w;
    public ce9 x;
    public String y;

    public he9() {
        super(null);
        this.e = new qua[3];
        this.f = new m4c[2];
        this.s = new cj9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new de9(this, (byte) 0);
        this.N = new wwa(ce9.i);
        this.M = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.b7));
        hashSet.add(Integer.valueOf(d7c.a7));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        m4c[] m4cVarArr = this.f;
        wwa wwaVar = this.N;
        qua[] quaVarArr = this.e;
        cj9[] cj9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(uo6.M0(2131746168, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        dx5 dx5Var = this.parentLayout;
        final byte b2 = 0;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 5));
        this.r = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new ui6(context);
        fe9 fe9Var = new fe9(context, this.c, this.resourceProvider, true);
        this.b = fe9Var;
        fe9Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        cn.y3(this.b, d7c.v0(null, d7c.m8, false));
        int i = -1;
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: ee9
            public final /* synthetic */ he9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                he9 he9Var = this.b;
                switch (b3) {
                    case 0:
                        he9Var.h0(ce9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        ce9 ce9Var = he9Var.x;
                        if (ce9Var != null) {
                            int i2 = ce9Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = he9Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    he9Var.h0(i2, true, new pr7(he9Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = he9Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = he9Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = he9Var.x.d;
                                        } else if (i3 == 3) {
                                            str = he9Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = he9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            he9Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                he9Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                he9Var.a[i3].setText(str);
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
            int f = ce9.f(i2);
            cj9 cj9Var = new cj9(context, null);
            cj9VarArr[i2] = cj9Var;
            f8c.R(cj9Var, d7c.L0(true), f8c.M(d7c.X5), f8c.M(d7c.c6), null);
            cj9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                cj9VarArr[i2].c(uo6.M0(2131743231, null), f == this.w, true);
            } else if (i2 == 1) {
                cj9VarArr[i2].c(uo6.M0(2131743228, null), f == this.w, true);
            } else {
                cj9VarArr[i2].c(uo6.M0(2131743222, null), f == this.w, false);
            }
            this.c.addView(cj9VarArr[i2], eff.o(-1, 50));
            cj9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        qua quaVar = new qua(context, (hd9) null);
        quaVarArr[0] = quaVar;
        this.c.addView(quaVar, eff.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(cn.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, eff.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, eff.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            f8c.A(this.a[i5], d7c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = d7c.A6;
            f8c.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            f8c.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(cn.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((uo6.a0 ? 5 : 3) | 16);
            f8c.z(this.a[i5], d7c.F6, null);
            this.a[i5].setTransformHintToHeader(true);
            f8c.F(this.a[i5], d7c.e6, d7c.f6, d7c.j7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new ge9(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new ge9(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(v28.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new ge9(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(uo6.M0(2131743240, null));
                this.a[i5].setText(wwaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(uo6.M0(2131743235, null));
                this.a[i5].setText(Integer.toString(wwaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(uo6.M0(2131743223, null));
                this.a[i5].setText(wwaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(uo6.M0(2131743236, null));
                this.a[i5].setText(wwaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(uo6.M0(2131743233, null));
                this.a[i5].setText(wwaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], eff.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new t6(this, (byte) 21));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            m4c m4cVar = new m4c(context);
            m4cVarArr[i7] = m4cVar;
            if (i7 == 0) {
                m4cVar.setText(uo6.M0(2131743237, null));
            } else {
                m4cVar.setText(uo6.M0(2131743226, null) + "\n\n" + uo6.M0(2131743225, null));
                m4cVarArr[i7].setVisibility(8);
            }
            this.c.addView(m4cVarArr[i7], eff.o(-1, -2));
        }
        u5c u5cVar = new u5c(this.fragmentView.getContext());
        this.n = u5cVar;
        k3a L0 = d7c.L0(true);
        int i8 = d7c.X5;
        b8c M = f8c.M(i8);
        int i9 = d7c.c6;
        b8c M2 = f8c.M(i9);
        u5cVar.setBackground(L0);
        f8c.j(u5cVar, L0, M, M2, null);
        this.n.b(uo6.M0(2131746999, null), false);
        TextView textView = this.n.getTextView();
        int i10 = d7c.k6;
        f8c.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: ee9
            public final /* synthetic */ he9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                he9 he9Var = this.b;
                switch (b3) {
                    case 0:
                        he9Var.h0(ce9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        ce9 ce9Var = he9Var.x;
                        if (ce9Var != null) {
                            int i22 = ce9Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = he9Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    he9Var.h0(i22, true, new pr7(he9Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = he9Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = he9Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = he9Var.x.d;
                                        } else if (i32 == 3) {
                                            str = he9Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = he9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            he9Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                he9Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                he9Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, eff.o(-1, -2));
        this.n.setVisibility(8);
        qua quaVar2 = new qua(this.fragmentView.getContext(), (hd9) null);
        quaVarArr[2] = quaVar2;
        this.c.addView(quaVar2, 1, eff.o(-1, -2));
        quaVarArr[2].setVisibility(8);
        u5c u5cVar2 = new u5c(context);
        this.h = u5cVar2;
        k3a L02 = d7c.L0(true);
        b8c M3 = f8c.M(i8);
        b8c M4 = f8c.M(i9);
        u5cVar2.setBackground(L02);
        f8c.j(u5cVar2, L02, M3, M4, null);
        this.h.b(uo6.M0(2131745015, null), false);
        f8c.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, eff.o(-1, -2));
        this.h.setOnClickListener(new t59(this, context, (byte) 3));
        qua quaVar3 = new qua(context, (hd9) null);
        quaVarArr[1] = quaVar3;
        this.c.addView(quaVar3, eff.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        g0(false);
        this.w = 0;
        h0(wwaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        j0();
        return this.fragmentView;
    }

    public final void g0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(kld.l(editTextBoldCursor.getText().toString())) || kld.f(this.a[4].getText().toString()) == null);
        if (this.J != z2) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.setDuration(200L);
                this.K.addUpdateListener(new j69(this, (byte) 6));
            }
            if (z) {
                float[] fArr = this.I;
                fArr[0] = this.H;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.K.start();
            } else {
                this.H = z2 ? 1.0f : 0.0f;
                f8c.X(this.h.getTextView(), z2 ? d7c.k6 : d7c.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.J = z2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        arrayList.add(new h8c(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new h8c(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.B6));
                arrayList.add(new h8c(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.F6));
                i2++;
            }
        } else {
            arrayList.add(new h8c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
            arrayList.add(new h8c((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.B6));
        }
        arrayList.add(new h8c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        int i3 = 0;
        while (true) {
            qua[] quaVarArr = this.e;
            if (i3 >= quaVarArr.length) {
                break;
            }
            qua quaVar = quaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(int i, boolean z, pr7 pr7Var) {
        cj9[] cj9VarArr = this.s;
        m4c[] m4cVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) k93.f).setDuration(250L);
                if (pr7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(pr7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                m4cVarArr[0].setVisibility(0);
                m4cVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                m4cVarArr[0].setVisibility(8);
                m4cVarArr[1].setVisibility(0);
                m4cVarArr[1].setText(uo6.M0(2131743226, null) + "\n\n" + uo6.M0(2131743225, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                m4cVarArr[0].setVisibility(8);
                m4cVarArr[1].setVisibility(0);
                m4cVarArr[1].setText(uo6.M0(2131743221, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            cj9VarArr[0].a(this.w == 1, z);
            cj9VarArr[1].a(this.w == 2, z);
            cj9VarArr[2].a(this.w == 3, z);
            g0(z);
        }
    }

    public final void i0(Context context, String str) {
        df9 df9Var = new df9(context, uo6.M0(2131745004, null), str, uo6.M0(2131746068, null), true);
        df9Var.p1.setImageBitmap(kzb.e(cn.M(60.0f), cn.M(60.0f), cn.z2(null, R.raw.qr_dog)));
        showDialog(df9Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j0() {
        String str;
        qua[] quaVarArr = this.e;
        ClipData primaryClip = this.L.getPrimaryClip();
        ce9 ce9Var = null;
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
                        ce9Var = ce9.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (ce9Var != null && ce9Var.g()) {
                        this.x = ce9Var;
                    }
                }
                ce9 ce9Var2 = this.x;
                u5c u5cVar = this.n;
                if (ce9Var2 != null) {
                    if (u5cVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        quaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (u5cVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    quaVarArr[2].setVisibility(8);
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

    public final void k0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = d7c.v0(null, d7c.m8, false)) != this.Q) {
                this.Q = v0;
                cn.y3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            d7c.t0(d7c.B6);
            d7c.t0(d7c.A6);
            d7c.t0(d7c.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    f8c.l(editTextBoldCursor, 34, d7c.B6, null);
                    f8c.v(this.a[i], d7c.A6, null);
                    f8c.z(this.a[i], d7c.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            rk4.g(e, true);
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
        cn.Z2(getParentActivity(), this.classGuid);
        this.L.addPrimaryClipChangedListener(this.P);
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.K) == null || !valueAnimator.isRunning())) {
                f8c.X(this.h.getTextView(), this.J ? d7c.k6 : d7c.t6, null);
            }
            k0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            cn.I3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
