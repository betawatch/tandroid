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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n29 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public nia N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public l29 b;
    public d96 c;
    public LinearLayout d;
    public iga[] e;
    public hse[] f;
    public pte h;
    public pte n;
    public soa r;
    public h79[] s;
    public int w;
    public i29 x;
    public String y;

    public n29() {
        super(null);
        this.e = new iga[3];
        this.f = new hse[2];
        this.s = new h79[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new j29(this, (byte) 0);
        this.N = new nia(i29.i);
        this.M = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b;
        hse[] hseVarArr = this.f;
        nia niaVar = this.N;
        iga[] igaVarArr = this.e;
        h79[] h79VarArr = this.s;
        final byte b2 = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(rf6.M0(2131746135, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        fo5 fo5Var = this.parentLayout;
        final byte b3 = 0;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 10));
        this.r = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new d96(context);
        l29 l29Var = new l29(context, this.c, this.resourceProvider, true);
        this.b = l29Var;
        l29Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        pm.z3(this.b, ave.v0(null, ave.m8, false));
        int i = -1;
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: k29
            public final /* synthetic */ n29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b4 = b3;
                n29 n29Var = this.b;
                switch (b4) {
                    case 0:
                        n29Var.f0(i29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        i29 i29Var = n29Var.x;
                        if (i29Var != null) {
                            int i2 = i29Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = n29Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    n29Var.f0(i2, true, new uh7(n29Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = n29Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = n29Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = n29Var.x.d;
                                        } else if (i3 == 3) {
                                            str = n29Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = n29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            n29Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                n29Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                n29Var.a[i3].setText(str);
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
            int f = i29.f(i2);
            h79 h79Var = new h79(context, null);
            h79VarArr[i2] = h79Var;
            bwe.R(h79Var, ave.L0(true), bwe.M(ave.X5), bwe.M(ave.c6), null);
            h79VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                h79VarArr[i2].c(rf6.M0(2131743195, null), f == this.w, true);
            } else if (i2 == 1) {
                h79VarArr[i2].c(rf6.M0(2131743192, null), f == this.w, true);
            } else {
                h79VarArr[i2].c(rf6.M0(2131743186, null), f == this.w, false);
            }
            this.c.addView(h79VarArr[i2], g2i.o(-1, 50));
            h79VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        iga igaVar = new iga(context, (dd8) null);
        igaVarArr[0] = igaVar;
        this.c.addView(igaVar, g2i.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(pm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, g2i.o(-1, -2));
        int i3 = 5;
        this.a = new EditTextBoldCursor[5];
        int i4 = 0;
        while (true) {
            b = 2;
            if (i4 >= i3) {
                break;
            }
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, g2i.o(-1, 64));
            this.a[i4] = new EditTextBoldCursor(context);
            this.a[i4].setTag(Integer.valueOf(i4));
            this.a[i4].setTextSize(1, 16.0f);
            bwe.A(this.a[i4], ave.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i4];
            int i5 = ave.A6;
            bwe.X(editTextBoldCursor, i5, null);
            this.a[i4].setBackground(null);
            bwe.v(this.a[i4], i5, null);
            this.a[i4].setCursorSize(pm.M(20.0f));
            this.a[i4].setCursorWidth(1.5f);
            this.a[i4].setSingleLine(true);
            this.a[i4].setGravity((rf6.a0 ? 5 : 3) | 16);
            bwe.z(this.a[i4], ave.F6, null);
            this.a[i4].setTransformHintToHeader(true);
            bwe.F(this.a[i4], ave.e6, ave.f6, ave.j7, null);
            if (i4 == 0) {
                this.a[i4].setInputType(524305);
                this.a[i4].addTextChangedListener(new m29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i4 == 1) {
                    editTextBoldCursorArr[i4].setInputType(2);
                    this.a[i4].addTextChangedListener(new m29(this, (byte) 1));
                } else if (i4 == 3) {
                    editTextBoldCursorArr[i4].setInputType(ws7.M1);
                    this.a[i4].setTypeface(Typeface.DEFAULT);
                    this.a[i4].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i4].setInputType(524289);
                }
            }
            if (i4 == 4) {
                this.a[i4].addTextChangedListener(new m29(this, (byte) 2));
            }
            this.a[i4].setImeOptions(268435461);
            if (i4 == 0) {
                this.a[i4].setHintText(rf6.M0(2131743204, null));
                this.a[i4].setText(niaVar.a.b);
            } else if (i4 == 1) {
                this.a[i4].setHintText(rf6.M0(2131743199, null));
                this.a[i4].setText(Integer.toString(niaVar.a.c));
            } else if (i4 == 2) {
                this.a[i4].setHintText(rf6.M0(2131743187, null));
                this.a[i4].setText(niaVar.a.d);
            } else if (i4 == 3) {
                this.a[i4].setHintText(rf6.M0(2131743200, null));
                this.a[i4].setText(niaVar.a.e);
            } else if (i4 == 4) {
                this.a[i4].setHintText(rf6.M0(2131743197, null));
                this.a[i4].setText(niaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i4];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i4].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i4], g2i.d(-1, -1.0f, 51, 17.0f, i4 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i4].setOnEditorActionListener(new u6(this, (byte) 21));
            i4++;
            i3 = 5;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            hse hseVar = new hse(context);
            hseVarArr[i6] = hseVar;
            if (i6 == 0) {
                hseVar.setText(rf6.M0(2131743201, null));
            } else {
                hseVar.setText(rf6.M0(2131743190, null) + "\n\n" + rf6.M0(2131743189, null));
                hseVarArr[i6].setVisibility(8);
            }
            this.c.addView(hseVarArr[i6], g2i.o(-1, -2));
        }
        pte pteVar = new pte(this.fragmentView.getContext());
        this.n = pteVar;
        rq9 L0 = ave.L0(true);
        int i7 = ave.X5;
        xve M = bwe.M(i7);
        int i8 = ave.c6;
        xve M2 = bwe.M(i8);
        pteVar.setBackground(L0);
        bwe.j(pteVar, L0, M, M2, null);
        this.n.b(rf6.M0(2131746966, null), false);
        TextView textView = this.n.getTextView();
        int i9 = ave.k6;
        bwe.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: k29
            public final /* synthetic */ n29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b4 = b2;
                n29 n29Var = this.b;
                switch (b4) {
                    case 0:
                        n29Var.f0(i29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        i29 i29Var = n29Var.x;
                        if (i29Var != null) {
                            int i22 = i29Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = n29Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    n29Var.f0(i22, true, new uh7(n29Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = n29Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = n29Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = n29Var.x.d;
                                        } else if (i32 == 3) {
                                            str = n29Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = n29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            n29Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                n29Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                n29Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, g2i.o(-1, -2));
        this.n.setVisibility(8);
        iga igaVar2 = new iga(this.fragmentView.getContext(), (dd8) null);
        igaVarArr[2] = igaVar2;
        this.c.addView(igaVar2, 1, g2i.o(-1, -2));
        igaVarArr[2].setVisibility(8);
        pte pteVar2 = new pte(context);
        this.h = pteVar2;
        rq9 L02 = ave.L0(true);
        xve M3 = bwe.M(i7);
        xve M4 = bwe.M(i8);
        pteVar2.setBackground(L02);
        bwe.j(pteVar2, L02, M3, M4, null);
        this.h.b(rf6.M0(2131744982, null), false);
        bwe.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, g2i.o(-1, -2));
        this.h.setOnClickListener(new su8(this, context, b));
        iga igaVar3 = new iga(context, (dd8) null);
        igaVarArr[1] = igaVar3;
        this.c.addView(igaVar3, g2i.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        e0(false);
        this.w = 0;
        f0(niaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        j0();
        return this.fragmentView;
    }

    public final void e0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.A(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(v7g.l(editTextBoldCursor.getText().toString())) || v7g.f(this.a[4].getText().toString()) == null);
        if (this.J != z2) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.setDuration(200L);
                this.K.addUpdateListener(new gv8(this, (byte) 6));
            }
            if (z) {
                float[] fArr = this.I;
                fArr[0] = this.H;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.K.start();
            } else {
                this.H = z2 ? 1.0f : 0.0f;
                bwe.X(this.h.getTextView(), z2 ? ave.k6 : ave.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.J = z2;
        }
    }

    public final void f0(int i, boolean z, uh7 uh7Var) {
        h79[] h79VarArr = this.s;
        hse[] hseVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) t43.f).setDuration(250L);
                if (uh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(uh7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                hseVarArr[0].setVisibility(0);
                hseVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                hseVarArr[0].setVisibility(8);
                hseVarArr[1].setVisibility(0);
                hseVarArr[1].setText(rf6.M0(2131743190, null) + "\n\n" + rf6.M0(2131743189, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                hseVarArr[0].setVisibility(8);
                hseVarArr[1].setVisibility(0);
                hseVarArr[1].setText(rf6.M0(2131743185, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            h79VarArr[0].a(this.w == 1, z);
            h79VarArr[1].a(this.w == 2, z);
            h79VarArr[2].a(this.w == 3, z);
            e0(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l2a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        arrayList.add(new dwe(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new dwe(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B6));
                arrayList.add(new dwe(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
                i2++;
            }
        } else {
            arrayList.add(new dwe((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
            arrayList.add(new dwe((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B6));
        }
        arrayList.add(new dwe((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        int i3 = 0;
        while (true) {
            iga[] igaVarArr = this.e;
            if (i3 >= igaVarArr.length) {
                break;
            }
            iga igaVar = igaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void i0(Context context, String str) {
        j39 j39Var = new j39(context, rf6.M0(2131744971, null), str, rf6.M0(2131746035, null), true);
        j39Var.p1.setImageBitmap(jjb.e(pm.M(60.0f), pm.M(60.0f), pm.z2(null, R.raw.qr_dog)));
        showDialog(j39Var);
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
        iga[] igaVarArr = this.e;
        ClipData primaryClip = this.L.getPrimaryClip();
        i29 i29Var = null;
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
                        i29Var = i29.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (i29Var != null && i29Var.g()) {
                        this.x = i29Var;
                    }
                }
                i29 i29Var2 = this.x;
                pte pteVar = this.n;
                if (i29Var2 != null) {
                    if (pteVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        igaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (pteVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    igaVarArr[2].setVisibility(8);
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
            if (this.b != null && (v0 = ave.v0(null, ave.m8, false)) != this.Q) {
                this.Q = v0;
                pm.z3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            ave.t0(ave.B6);
            ave.t0(ave.A6);
            ave.t0(ave.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    bwe.l(editTextBoldCursor, 34, ave.B6, null);
                    bwe.v(this.a[i], ave.A6, null);
                    bwe.z(this.a[i], ave.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.K) == null || !valueAnimator.isRunning())) {
                bwe.X(this.h.getTextView(), this.J ? ave.k6 : ave.t6, null);
            }
            k0();
        } catch (Exception e) {
            qe4.g(e, true);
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
