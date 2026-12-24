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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gf9 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public xxa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public ef9 b;
    public wi6 c;
    public LinearLayout d;
    public qva[] e;
    public s5c[] f;
    public b7c h;
    public b7c n;
    public y4b r;
    public ck9[] s;
    public int w;
    public bf9 x;
    public String y;

    public gf9() {
        super(null);
        this.e = new qva[3];
        this.f = new s5c[2];
        this.s = new ck9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new cf9(this, (byte) 0);
        this.N = new xxa(bf9.i);
        this.M = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.b7));
        hashSet.add(Integer.valueOf(l8c.a7));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        s5c[] s5cVarArr = this.f;
        xxa xxaVar = this.N;
        qva[] qvaVarArr = this.e;
        ck9[] ck9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(xo6.M0(2131746165, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        hx5 hx5Var = this.parentLayout;
        final byte b2 = 0;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 6));
        this.r = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new wi6(context);
        ef9 ef9Var = new ef9(context, this.c, this.resourceProvider, true);
        this.b = ef9Var;
        ef9Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        cn.y3(this.b, l8c.v0(null, l8c.m8, false));
        int i = -1;
        frameLayout.addView(this.b, mgf.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: df9
            public final /* synthetic */ gf9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                gf9 gf9Var = this.b;
                switch (b3) {
                    case 0:
                        gf9Var.h0(bf9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        bf9 bf9Var = gf9Var.x;
                        if (bf9Var != null) {
                            int i2 = bf9Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = gf9Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    gf9Var.h0(i2, true, new ds7(gf9Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = gf9Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = gf9Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = gf9Var.x.d;
                                        } else if (i3 == 3) {
                                            str = gf9Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = gf9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            gf9Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                gf9Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                gf9Var.a[i3].setText(str);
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
            int f = bf9.f(i2);
            ck9 ck9Var = new ck9(context, null);
            ck9VarArr[i2] = ck9Var;
            n9c.R(ck9Var, l8c.L0(true), n9c.M(l8c.X5), n9c.M(l8c.c6), null);
            ck9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                ck9VarArr[i2].c(xo6.M0(2131743228, null), f == this.w, true);
            } else if (i2 == 1) {
                ck9VarArr[i2].c(xo6.M0(2131743225, null), f == this.w, true);
            } else {
                ck9VarArr[i2].c(xo6.M0(2131743219, null), f == this.w, false);
            }
            this.c.addView(ck9VarArr[i2], mgf.o(-1, 50));
            ck9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        qva qvaVar = new qva(context, (dg9) null);
        qvaVarArr[0] = qvaVar;
        this.c.addView(qvaVar, mgf.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(cn.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, mgf.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, mgf.o(-1, 64));
            this.a[i3] = new EditTextBoldCursor(context);
            this.a[i3].setTag(Integer.valueOf(i3));
            this.a[i3].setTextSize(1, 16.0f);
            n9c.A(this.a[i3], l8c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i3];
            int i5 = l8c.A6;
            n9c.X(editTextBoldCursor, i5, null);
            this.a[i3].setBackground(null);
            n9c.v(this.a[i3], i5, null);
            this.a[i3].setCursorSize(cn.M(20.0f));
            this.a[i3].setCursorWidth(1.5f);
            this.a[i3].setSingleLine(true);
            this.a[i3].setGravity((xo6.a0 ? 5 : 3) | 16);
            n9c.z(this.a[i3], l8c.F6, null);
            this.a[i3].setTransformHintToHeader(true);
            n9c.F(this.a[i3], l8c.e6, l8c.f6, l8c.j7, null);
            if (i3 == 0) {
                this.a[i3].setInputType(524305);
                this.a[i3].addTextChangedListener(new ff9(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i3 == 1) {
                    editTextBoldCursorArr[i3].setInputType(2);
                    this.a[i3].addTextChangedListener(new ff9(this, (byte) 1));
                } else if (i3 == 3) {
                    editTextBoldCursorArr[i3].setInputType(j38.M1);
                    this.a[i3].setTypeface(Typeface.DEFAULT);
                    this.a[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i3].setInputType(524289);
                }
            }
            if (i3 == 4) {
                this.a[i3].addTextChangedListener(new ff9(this, (byte) 2));
            }
            this.a[i3].setImeOptions(268435461);
            if (i3 == 0) {
                this.a[i3].setHintText(xo6.M0(2131743237, null));
                this.a[i3].setText(xxaVar.a.b);
            } else if (i3 == 1) {
                this.a[i3].setHintText(xo6.M0(2131743232, null));
                this.a[i3].setText(Integer.toString(xxaVar.a.c));
            } else if (i3 == 2) {
                this.a[i3].setHintText(xo6.M0(2131743220, null));
                this.a[i3].setText(xxaVar.a.d);
            } else if (i3 == 3) {
                this.a[i3].setHintText(xo6.M0(2131743233, null));
                this.a[i3].setText(xxaVar.a.e);
            } else if (i3 == 4) {
                this.a[i3].setHintText(xo6.M0(2131743230, null));
                this.a[i3].setText(xxaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i3];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i3].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i3], mgf.d(-1, -1.0f, 51, 17.0f, i3 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i3].setOnEditorActionListener(new t6(this, (byte) 21));
            i3++;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            s5c s5cVar = new s5c(context);
            s5cVarArr[i6] = s5cVar;
            if (i6 == 0) {
                s5cVar.setText(xo6.M0(2131743234, null));
            } else {
                s5cVar.setText(xo6.M0(2131743223, null) + "\n\n" + xo6.M0(2131743222, null));
                s5cVarArr[i6].setVisibility(8);
            }
            this.c.addView(s5cVarArr[i6], mgf.o(-1, -2));
        }
        b7c b7cVar = new b7c(this.fragmentView.getContext());
        this.n = b7cVar;
        l4a L0 = l8c.L0(true);
        int i7 = l8c.X5;
        j9c M = n9c.M(i7);
        int i8 = l8c.c6;
        j9c M2 = n9c.M(i8);
        b7cVar.setBackground(L0);
        n9c.j(b7cVar, L0, M, M2, null);
        this.n.b(xo6.M0(2131746996, null), false);
        TextView textView = this.n.getTextView();
        int i9 = l8c.k6;
        n9c.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: df9
            public final /* synthetic */ gf9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                gf9 gf9Var = this.b;
                switch (b3) {
                    case 0:
                        gf9Var.h0(bf9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        bf9 bf9Var = gf9Var.x;
                        if (bf9Var != null) {
                            int i22 = bf9Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = gf9Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    gf9Var.h0(i22, true, new ds7(gf9Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = gf9Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = gf9Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = gf9Var.x.d;
                                        } else if (i32 == 3) {
                                            str = gf9Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = gf9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            gf9Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                gf9Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                gf9Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, mgf.o(-1, -2));
        this.n.setVisibility(8);
        qva qvaVar2 = new qva(this.fragmentView.getContext(), (dg9) null);
        qvaVarArr[2] = qvaVar2;
        this.c.addView(qvaVar2, 1, mgf.o(-1, -2));
        qvaVarArr[2].setVisibility(8);
        b7c b7cVar2 = new b7c(context);
        this.h = b7cVar2;
        l4a L02 = l8c.L0(true);
        j9c M3 = n9c.M(i7);
        j9c M4 = n9c.M(i8);
        b7cVar2.setBackground(L02);
        n9c.j(b7cVar2, L02, M3, M4, null);
        this.h.b(xo6.M0(2131745012, null), false);
        n9c.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, mgf.o(-1, -2));
        this.h.setOnClickListener(new s69(this, context, (byte) 3));
        qva qvaVar3 = new qva(context, (dg9) null);
        qvaVarArr[1] = qvaVar3;
        this.c.addView(qvaVar3, mgf.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        g0(false);
        this.w = 0;
        h0(xxaVar.a.a, false, null);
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
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(smd.l(editTextBoldCursor.getText().toString())) || smd.f(this.a[4].getText().toString()) == null);
        if (this.J != z2) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.setDuration(200L);
                this.K.addUpdateListener(new f99(this, (byte) 5));
            }
            if (z) {
                float[] fArr = this.I;
                fArr[0] = this.H;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.K.start();
            } else {
                this.H = z2 ? 1.0f : 0.0f;
                n9c.X(this.h.getTextView(), z2 ? l8c.k6 : l8c.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.J = z2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final sga getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
        arrayList.add(new p9c(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new p9c(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.B6));
                arrayList.add(new p9c(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.F6));
                i2++;
            }
        } else {
            arrayList.add(new p9c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
            arrayList.add(new p9c((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.B6));
        }
        arrayList.add(new p9c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        int i3 = 0;
        while (true) {
            qva[] qvaVarArr = this.e;
            if (i3 >= qvaVarArr.length) {
                break;
            }
            qva qvaVar = qvaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(int i, boolean z, ds7 ds7Var) {
        ck9[] ck9VarArr = this.s;
        s5c[] s5cVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) m93.f).setDuration(250L);
                if (ds7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(ds7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                s5cVarArr[0].setVisibility(0);
                s5cVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                s5cVarArr[0].setVisibility(8);
                s5cVarArr[1].setVisibility(0);
                s5cVarArr[1].setText(xo6.M0(2131743223, null) + "\n\n" + xo6.M0(2131743222, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                s5cVarArr[0].setVisibility(8);
                s5cVarArr[1].setVisibility(0);
                s5cVarArr[1].setText(xo6.M0(2131743218, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            ck9VarArr[0].a(this.w == 1, z);
            ck9VarArr[1].a(this.w == 2, z);
            ck9VarArr[2].a(this.w == 3, z);
            g0(z);
        }
    }

    public final void i0(Context context, String str) {
        cg9 cg9Var = new cg9(context, xo6.M0(2131745001, null), str, xo6.M0(2131746065, null), true);
        cg9Var.p1.setImageBitmap(r0c.e(cn.M(60.0f), cn.M(60.0f), cn.z2(null, R.raw.qr_dog)));
        showDialog(cg9Var);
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
        qva[] qvaVarArr = this.e;
        ClipData primaryClip = this.L.getPrimaryClip();
        bf9 bf9Var = null;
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
                        bf9Var = bf9.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (bf9Var != null && bf9Var.g()) {
                        this.x = bf9Var;
                    }
                }
                bf9 bf9Var2 = this.x;
                b7c b7cVar = this.n;
                if (bf9Var2 != null) {
                    if (b7cVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        qvaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (b7cVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    qvaVarArr[2].setVisibility(8);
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
            if (this.b != null && (v0 = l8c.v0(null, l8c.m8, false)) != this.Q) {
                this.Q = v0;
                cn.y3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            l8c.t0(l8c.B6);
            l8c.t0(l8c.A6);
            l8c.t0(l8c.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    n9c.l(editTextBoldCursor, 34, l8c.B6, null);
                    n9c.v(this.a[i], l8c.A6, null);
                    n9c.z(this.a[i], l8c.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
                n9c.X(this.h.getTextView(), this.J ? l8c.k6 : l8c.t6, null);
            }
            k0();
        } catch (Exception e) {
            tk4.g(e, true);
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
