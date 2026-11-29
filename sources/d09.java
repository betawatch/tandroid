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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d09 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public qha K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public b09 b;
    public n76 c;
    public LinearLayout d;
    public kfa[] e;
    public job[] f;
    public rpb h;
    public rpb n;
    public hoa r;
    public x49[] s;
    public int w;
    public yz8 x;
    public String y;

    public d09() {
        super(null);
        this.e = new kfa[3];
        this.f = new job[2];
        this.s = new x49[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new zz8(this, (byte) 0);
        this.K = new qha(yz8.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(x1d.l(editTextBoldCursor.getText().toString())) || x1d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new fx7(this, (byte) 24));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                asb.X(this.h.getTextView(), z2 ? brb.q6 : brb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void a0(int i, boolean z, rg7 rg7Var) {
        x49[] x49VarArr = this.s;
        job[] jobVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) r53.f).setDuration(250L);
                if (rg7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(rg7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                jobVarArr[0].setVisibility(0);
                jobVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                jobVarArr[0].setVisibility(8);
                jobVarArr[1].setVisibility(0);
                jobVarArr[1].setText(nd6.M0(2131743400, null) + "\n\n" + nd6.M0(2131743399, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                jobVarArr[0].setVisibility(8);
                jobVarArr[1].setVisibility(0);
                jobVarArr[1].setText(nd6.M0(2131743395, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            x49VarArr[0].a(this.w == 1, z);
            x49VarArr[1].a(this.w == 2, z);
            x49VarArr[2].a(this.w == 3, z);
            Z(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.h7));
        hashSet.add(Integer.valueOf(brb.g7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final void b0(Context context, String str) {
        z09 z09Var = new z09(context, nd6.M0(2131745144, null), str, nd6.M0(2131746199, null), true);
        z09Var.q1.setImageBitmap(hjb.e(hm.L(60.0f), hm.L(60.0f), hm.v2(null, R.raw.qr_dog)));
        showDialog(z09Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        String str;
        kfa[] kfaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        yz8 yz8Var = null;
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
                        yz8Var = yz8.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (yz8Var != null && yz8Var.g()) {
                        this.x = yz8Var;
                    }
                }
                yz8 yz8Var2 = this.x;
                rpb rpbVar = this.n;
                if (yz8Var2 != null) {
                    if (rpbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        kfaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (rpbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    kfaVarArr[2].setVisibility(8);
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
        job[] jobVarArr = this.f;
        qha qhaVar = this.K;
        kfa[] kfaVarArr = this.e;
        x49[] x49VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(nd6.M0(2131746299, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        qm5 qm5Var = this.parentLayout;
        final byte b2 = 0;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 6));
        this.r = this.simpleActionBar.u(nd6.M0(2131745642, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new n76(context);
        b09 b09Var = new b09(context, this.c, this.resourceProvider, true);
        this.b = b09Var;
        b09Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        hm.u3(this.b, brb.w0(null, brb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: a09
            public final /* synthetic */ d09 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                d09 d09Var = this.b;
                switch (b3) {
                    case 0:
                        d09Var.a0(yz8.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        yz8 yz8Var = d09Var.x;
                        if (yz8Var != null) {
                            int i2 = yz8Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = d09Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    d09Var.a0(i2, true, new rg7(d09Var, i2, (byte) 10));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = d09Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = d09Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = d09Var.x.d;
                                        } else if (i3 == 3) {
                                            str = d09Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = d09Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            d09Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                d09Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                d09Var.a[i3].setText(str);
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
            int f = yz8.f(i2);
            x49 x49Var = new x49(context, null);
            x49VarArr[i2] = x49Var;
            asb.R(x49Var, brb.L0(true), asb.M(brb.d6), asb.M(brb.i6), null);
            x49VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                x49VarArr[i2].c(nd6.M0(2131743405, null), f == this.w, true);
            } else if (i2 == 1) {
                x49VarArr[i2].c(nd6.M0(2131743402, null), f == this.w, true);
            } else {
                x49VarArr[i2].c(nd6.M0(2131743396, null), f == this.w, false);
            }
            this.c.addView(x49VarArr[i2], dve.o(-1, 50));
            x49VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        kfa kfaVar = new kfa(context, (mk9) null);
        kfaVarArr[0] = kfaVar;
        this.c.addView(kfaVar, dve.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(hm.L(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, dve.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, dve.o(-1, 64));
            this.a[i3] = new EditTextBoldCursor(context);
            this.a[i3].setTag(Integer.valueOf(i3));
            this.a[i3].setTextSize(1, 16.0f);
            asb.A(this.a[i3], brb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i3];
            int i5 = brb.G6;
            asb.X(editTextBoldCursor, i5, null);
            this.a[i3].setBackground(null);
            asb.v(this.a[i3], i5, null);
            this.a[i3].setCursorSize(hm.L(20.0f));
            this.a[i3].setCursorWidth(1.5f);
            this.a[i3].setSingleLine(true);
            this.a[i3].setGravity((nd6.a0 ? 5 : 3) | 16);
            asb.z(this.a[i3], brb.L6, null);
            this.a[i3].setTransformHintToHeader(true);
            asb.F(this.a[i3], brb.k6, brb.l6, brb.p7, null);
            if (i3 == 0) {
                this.a[i3].setInputType(524305);
                this.a[i3].addTextChangedListener(new c09(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i3 == 1) {
                    editTextBoldCursorArr[i3].setInputType(2);
                    this.a[i3].addTextChangedListener(new c09(this, (byte) 1));
                } else if (i3 == 3) {
                    editTextBoldCursorArr[i3].setInputType(op7.M1);
                    this.a[i3].setTypeface(Typeface.DEFAULT);
                    this.a[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i3].setInputType(524289);
                }
            }
            if (i3 == 4) {
                this.a[i3].addTextChangedListener(new c09(this, (byte) 2));
            }
            this.a[i3].setImeOptions(268435461);
            if (i3 == 0) {
                this.a[i3].setHintText(nd6.M0(2131743414, null));
                this.a[i3].setText(qhaVar.a.b);
            } else if (i3 == 1) {
                this.a[i3].setHintText(nd6.M0(2131743409, null));
                this.a[i3].setText(Integer.toString(qhaVar.a.c));
            } else if (i3 == 2) {
                this.a[i3].setHintText(nd6.M0(2131743397, null));
                this.a[i3].setText(qhaVar.a.d);
            } else if (i3 == 3) {
                this.a[i3].setHintText(nd6.M0(2131743410, null));
                this.a[i3].setText(qhaVar.a.e);
            } else if (i3 == 4) {
                this.a[i3].setHintText(nd6.M0(2131743407, null));
                this.a[i3].setText(qhaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i3];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i3].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i3], dve.d(-1, -1.0f, 51, 17.0f, i3 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i3].setOnEditorActionListener(new j(this, (byte) 20));
            i3++;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            job jobVar = new job(context);
            jobVarArr[i6] = jobVar;
            if (i6 == 0) {
                jobVar.setText(nd6.M0(2131743411, null));
            } else {
                jobVar.setText(nd6.M0(2131743400, null) + "\n\n" + nd6.M0(2131743399, null));
                jobVarArr[i6].setVisibility(8);
            }
            this.c.addView(jobVarArr[i6], dve.o(-1, -2));
        }
        rpb rpbVar = new rpb(this.fragmentView.getContext());
        this.n = rpbVar;
        hg0 L0 = brb.L0(true);
        int i7 = brb.d6;
        wrb M = asb.M(i7);
        int i8 = brb.i6;
        wrb M2 = asb.M(i8);
        rpbVar.setBackground(L0);
        asb.j(rpbVar, L0, M, M2, null);
        this.n.b(nd6.M0(2131747129, null), false);
        TextView textView = this.n.getTextView();
        int i9 = brb.q6;
        asb.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: a09
            public final /* synthetic */ d09 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                d09 d09Var = this.b;
                switch (b3) {
                    case 0:
                        d09Var.a0(yz8.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        yz8 yz8Var = d09Var.x;
                        if (yz8Var != null) {
                            int i22 = yz8Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = d09Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    d09Var.a0(i22, true, new rg7(d09Var, i22, (byte) 10));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = d09Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = d09Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = d09Var.x.d;
                                        } else if (i32 == 3) {
                                            str = d09Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = d09Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            d09Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                d09Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                d09Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, dve.o(-1, -2));
        this.n.setVisibility(8);
        kfa kfaVar2 = new kfa(this.fragmentView.getContext(), (mk9) null);
        kfaVarArr[2] = kfaVar2;
        this.c.addView(kfaVar2, 1, dve.o(-1, -2));
        kfaVarArr[2].setVisibility(8);
        rpb rpbVar2 = new rpb(context);
        this.h = rpbVar2;
        hg0 L02 = brb.L0(true);
        wrb M3 = asb.M(i7);
        wrb M4 = asb.M(i8);
        rpbVar2.setBackground(L02);
        asb.j(rpbVar2, L02, M3, M4, null);
        this.h.b(nd6.M0(2131745155, null), false);
        asb.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, dve.o(-1, -2));
        this.h.setOnClickListener(new qx5(this, context, (byte) 29));
        kfa kfaVar3 = new kfa(context, (mk9) null);
        kfaVarArr[1] = kfaVar3;
        this.c.addView(kfaVar3, dve.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(qhaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = brb.w0(null, brb.s8, false)) != this.N) {
                this.N = w0;
                hm.u3(this.b, w0);
            }
            if (this.a == null) {
                return;
            }
            brb.u0(brb.H6);
            brb.u0(brb.G6);
            brb.u0(brb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    asb.l(editTextBoldCursor, 34, brb.H6, null);
                    asb.v(this.a[i], brb.G6, null);
                    asb.z(this.a[i], brb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final g1a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
        arrayList.add(new csb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new csb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.H6));
                arrayList.add(new csb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.L6));
                i2++;
            }
        } else {
            arrayList.add(new csb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G6));
            arrayList.add(new csb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.H6));
        }
        arrayList.add(new csb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        int i3 = 0;
        while (true) {
            kfa[] kfaVarArr = this.e;
            if (i3 >= kfaVarArr.length) {
                break;
            }
            kfa kfaVar = kfaVarArr[i3];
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
        hm.V2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                asb.X(this.h.getTextView(), this.G ? brb.q6 : brb.z6, null);
            }
            d0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            hm.E3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
