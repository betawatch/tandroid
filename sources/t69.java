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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t69 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public foa K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public r69 b;
    public gc6 c;
    public LinearLayout d;
    public zla[] e;
    public mvb[] f;
    public uwb h;
    public uwb n;
    public eva r;
    public kb9[] s;
    public int w;
    public o69 x;
    public String y;

    public t69() {
        super(null);
        this.e = new zla[3];
        this.f = new mvb[2];
        this.s = new kb9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new p69(this, (byte) 0);
        this.K = new foa(o69.i);
        this.J = true;
    }

    public final void a0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(s9d.l(editTextBoldCursor.getText().toString())) || s9d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new e29(this, (byte) 3));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                ezb.X(this.h.getTextView(), z2 ? cyb.k6 : cyb.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.D6));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.b7));
        hashSet.add(Integer.valueOf(cyb.a7));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    public final void b0(int i, boolean z, ji7 ji7Var) {
        kb9[] kb9VarArr = this.s;
        mvb[] mvbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) f73.f).setDuration(250L);
                if (ji7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(ji7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                mvbVarArr[0].setVisibility(0);
                mvbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                mvbVarArr[0].setVisibility(8);
                mvbVarArr[1].setVisibility(0);
                mvbVarArr[1].setText(hi6.M0(2131743335, null) + "\n\n" + hi6.M0(2131743334, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                mvbVarArr[0].setVisibility(8);
                mvbVarArr[1].setVisibility(0);
                mvbVarArr[1].setText(hi6.M0(2131743330, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            kb9VarArr[0].a(this.w == 1, z);
            kb9VarArr[1].a(this.w == 2, z);
            kb9VarArr[2].a(this.w == 3, z);
            a0(z);
        }
    }

    public final void c0(Context context, String str) {
        o79 o79Var = new o79(context, hi6.M0(2131745082, null), str, hi6.M0(2131746146, null), true);
        o79Var.m1.setImageBitmap(iqb.e(bm.M(60.0f), bm.M(60.0f), bm.y2(null, R.raw.qr_dog)));
        showDialog(o79Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        mvb[] mvbVarArr = this.f;
        foa foaVar = this.K;
        zla[] zlaVarArr = this.e;
        kb9[] kb9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(hi6.M0(2131746246, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        fr5 fr5Var = this.parentLayout;
        final byte b2 = 0;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, hi6.M0(2131745586, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new gc6(context);
        r69 r69Var = new r69(context, this.c, this.resourceProvider, true);
        this.b = r69Var;
        r69Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.x3(this.b, cyb.v0(null, cyb.m8, false));
        int i = -1;
        frameLayout.addView(this.b, h3f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: q69
            public final /* synthetic */ t69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                t69 t69Var = this.b;
                switch (b3) {
                    case 0:
                        t69Var.b0(o69.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        o69 o69Var = t69Var.x;
                        if (o69Var != null) {
                            int i2 = o69Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = t69Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    t69Var.b0(i2, true, new ji7(t69Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = t69Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = t69Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = t69Var.x.d;
                                        } else if (i3 == 3) {
                                            str = t69Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = t69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            t69Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                t69Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                t69Var.a[i3].setText(str);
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
            int f = o69.f(i2);
            kb9 kb9Var = new kb9(context, null);
            kb9VarArr[i2] = kb9Var;
            ezb.R(kb9Var, cyb.K0(true), ezb.M(cyb.X5), ezb.M(cyb.c6), null);
            kb9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                kb9VarArr[i2].c(hi6.M0(2131743340, null), f == this.w, true);
            } else if (i2 == 1) {
                kb9VarArr[i2].c(hi6.M0(2131743337, null), f == this.w, true);
            } else {
                kb9VarArr[i2].c(hi6.M0(2131743331, null), f == this.w, false);
            }
            this.c.addView(kb9VarArr[i2], h3f.o(-1, 50));
            kb9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        zla zlaVar = new zla(context, (ps9) null);
        zlaVarArr[0] = zlaVar;
        this.c.addView(zlaVar, h3f.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, h3f.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, h3f.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            ezb.A(this.a[i5], cyb.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = cyb.A6;
            ezb.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            ezb.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(bm.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((hi6.a0 ? 5 : 3) | 16);
            ezb.z(this.a[i5], cyb.F6, null);
            this.a[i5].setTransformHintToHeader(true);
            ezb.F(this.a[i5], cyb.e6, cyb.f6, cyb.j7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new s69(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new s69(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(rv7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new s69(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(hi6.M0(2131743349, null));
                this.a[i5].setText(foaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(hi6.M0(2131743344, null));
                this.a[i5].setText(Integer.toString(foaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(hi6.M0(2131743332, null));
                this.a[i5].setText(foaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(hi6.M0(2131743345, null));
                this.a[i5].setText(foaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(hi6.M0(2131743342, null));
                this.a[i5].setText(foaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], h3f.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new t6(this, (byte) 20));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            mvb mvbVar = new mvb(context);
            mvbVarArr[i7] = mvbVar;
            if (i7 == 0) {
                mvbVar.setText(hi6.M0(2131743346, null));
            } else {
                mvbVar.setText(hi6.M0(2131743335, null) + "\n\n" + hi6.M0(2131743334, null));
                mvbVarArr[i7].setVisibility(8);
            }
            this.c.addView(mvbVarArr[i7], h3f.o(-1, -2));
        }
        uwb uwbVar = new uwb(this.fragmentView.getContext());
        this.n = uwbVar;
        wv9 K0 = cyb.K0(true);
        int i8 = cyb.X5;
        azb M = ezb.M(i8);
        int i9 = cyb.c6;
        azb M2 = ezb.M(i9);
        uwbVar.setBackground(K0);
        ezb.j(uwbVar, K0, M, M2, null);
        this.n.b(hi6.M0(2131747076, null), false);
        TextView textView = this.n.getTextView();
        int i10 = cyb.k6;
        ezb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: q69
            public final /* synthetic */ t69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                t69 t69Var = this.b;
                switch (b3) {
                    case 0:
                        t69Var.b0(o69.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        o69 o69Var = t69Var.x;
                        if (o69Var != null) {
                            int i22 = o69Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = t69Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    t69Var.b0(i22, true, new ji7(t69Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = t69Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = t69Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = t69Var.x.d;
                                        } else if (i32 == 3) {
                                            str = t69Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = t69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            t69Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                t69Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                t69Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, h3f.o(-1, -2));
        this.n.setVisibility(8);
        zla zlaVar2 = new zla(this.fragmentView.getContext(), (ps9) null);
        zlaVarArr[2] = zlaVar2;
        this.c.addView(zlaVar2, 1, h3f.o(-1, -2));
        zlaVarArr[2].setVisibility(8);
        uwb uwbVar2 = new uwb(context);
        this.h = uwbVar2;
        wv9 K02 = cyb.K0(true);
        azb M3 = ezb.M(i8);
        azb M4 = ezb.M(i9);
        uwbVar2.setBackground(K02);
        ezb.j(uwbVar2, K02, M3, M4, null);
        this.h.b(hi6.M0(2131745093, null), false);
        ezb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, h3f.o(-1, -2));
        this.h.setOnClickListener(new ky8(this, context, (byte) 3));
        zla zlaVar3 = new zla(context, (ps9) null);
        zlaVarArr[1] = zlaVar3;
        this.c.addView(zlaVar3, h3f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        a0(false);
        this.w = 0;
        b0(foaVar.a.a, false, null);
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
        zla[] zlaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        o69 o69Var = null;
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
                        o69Var = o69.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (o69Var != null && o69Var.g()) {
                        this.x = o69Var;
                    }
                }
                o69 o69Var2 = this.x;
                uwb uwbVar = this.n;
                if (o69Var2 != null) {
                    if (uwbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        zlaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (uwbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    zlaVarArr[2].setVisibility(8);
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
            if (this.b != null && (v0 = cyb.v0(null, cyb.m8, false)) != this.N) {
                this.N = v0;
                bm.x3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            cyb.t0(cyb.B6);
            cyb.t0(cyb.A6);
            cyb.t0(cyb.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    ezb.l(editTextBoldCursor, 34, cyb.B6, null);
                    ezb.v(this.a[i], cyb.A6, null);
                    ezb.z(this.a[i], cyb.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final j7a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.m8));
        arrayList.add(new gzb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new gzb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.B6));
                arrayList.add(new gzb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.F6));
                i2++;
            }
        } else {
            arrayList.add(new gzb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.A6));
            arrayList.add(new gzb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.B6));
        }
        arrayList.add(new gzb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        int i3 = 0;
        while (true) {
            zla[] zlaVarArr = this.e;
            if (i3 >= zlaVarArr.length) {
                break;
            }
            zla zlaVar = zlaVarArr[i3];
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
                ezb.X(this.h.getTextView(), this.G ? cyb.k6 : cyb.t6, null);
            }
            e0();
        } catch (Exception e) {
            bg4.g(e, true);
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
