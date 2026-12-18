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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class od9 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public gwa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public md9 b;
    public nh6 c;
    public LinearLayout d;
    public aua[] e;
    public r3c[] f;
    public z4c h;
    public z4c n;
    public c3b r;
    public ii9[] s;
    public int w;
    public jd9 x;
    public String y;

    public od9() {
        super(null);
        this.e = new aua[3];
        this.f = new r3c[2];
        this.s = new ii9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new kd9(this, (byte) 0);
        this.N = new gwa(jd9.i);
        this.M = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.b7));
        hashSet.add(Integer.valueOf(j6c.a7));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        r3c[] r3cVarArr = this.f;
        gwa gwaVar = this.N;
        aua[] auaVarArr = this.e;
        ii9[] ii9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(on6.M0(2131746210, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        aw5 aw5Var = this.parentLayout;
        final byte b2 = 0;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 6));
        this.r = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new nh6(context);
        md9 md9Var = new md9(context, this.c, this.resourceProvider, true);
        this.b = md9Var;
        md9Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        cm.x3(this.b, j6c.v0(null, j6c.m8, false));
        int i = -1;
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: ld9
            public final /* synthetic */ od9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                od9 od9Var = this.b;
                switch (b3) {
                    case 0:
                        od9Var.h0(jd9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        jd9 jd9Var = od9Var.x;
                        if (jd9Var != null) {
                            int i2 = jd9Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = od9Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    od9Var.h0(i2, true, new do7(od9Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = od9Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = od9Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = od9Var.x.d;
                                        } else if (i3 == 3) {
                                            str = od9Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = od9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            od9Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                od9Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                od9Var.a[i3].setText(str);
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
            int f = jd9.f(i2);
            ii9 ii9Var = new ii9(context, null);
            ii9VarArr[i2] = ii9Var;
            m7c.R(ii9Var, j6c.K0(true), m7c.M(j6c.X5), m7c.M(j6c.c6), null);
            ii9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                ii9VarArr[i2].c(on6.M0(2131743304, null), f == this.w, true);
            } else if (i2 == 1) {
                ii9VarArr[i2].c(on6.M0(2131743301, null), f == this.w, true);
            } else {
                ii9VarArr[i2].c(on6.M0(2131743295, null), f == this.w, false);
            }
            this.c.addView(ii9VarArr[i2], zdf.o(-1, 50));
            ii9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        aua auaVar = new aua(context, (le9) null);
        auaVarArr[0] = auaVar;
        this.c.addView(auaVar, zdf.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(cm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, zdf.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, zdf.o(-1, 64));
            this.a[i3] = new EditTextBoldCursor(context);
            this.a[i3].setTag(Integer.valueOf(i3));
            this.a[i3].setTextSize(1, 16.0f);
            m7c.A(this.a[i3], j6c.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i3];
            int i5 = j6c.A6;
            m7c.X(editTextBoldCursor, i5, null);
            this.a[i3].setBackground(null);
            m7c.v(this.a[i3], i5, null);
            this.a[i3].setCursorSize(cm.M(20.0f));
            this.a[i3].setCursorWidth(1.5f);
            this.a[i3].setSingleLine(true);
            this.a[i3].setGravity((on6.a0 ? 5 : 3) | 16);
            m7c.z(this.a[i3], j6c.F6, null);
            this.a[i3].setTransformHintToHeader(true);
            m7c.F(this.a[i3], j6c.e6, j6c.f6, j6c.j7, null);
            if (i3 == 0) {
                this.a[i3].setInputType(524305);
                this.a[i3].addTextChangedListener(new nd9(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i3 == 1) {
                    editTextBoldCursorArr[i3].setInputType(2);
                    this.a[i3].addTextChangedListener(new nd9(this, (byte) 1));
                } else if (i3 == 3) {
                    editTextBoldCursorArr[i3].setInputType(v18.M1);
                    this.a[i3].setTypeface(Typeface.DEFAULT);
                    this.a[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i3].setInputType(524289);
                }
            }
            if (i3 == 4) {
                this.a[i3].addTextChangedListener(new nd9(this, (byte) 2));
            }
            this.a[i3].setImeOptions(268435461);
            if (i3 == 0) {
                this.a[i3].setHintText(on6.M0(2131743313, null));
                this.a[i3].setText(gwaVar.a.b);
            } else if (i3 == 1) {
                this.a[i3].setHintText(on6.M0(2131743308, null));
                this.a[i3].setText(Integer.toString(gwaVar.a.c));
            } else if (i3 == 2) {
                this.a[i3].setHintText(on6.M0(2131743296, null));
                this.a[i3].setText(gwaVar.a.d);
            } else if (i3 == 3) {
                this.a[i3].setHintText(on6.M0(2131743309, null));
                this.a[i3].setText(gwaVar.a.e);
            } else if (i3 == 4) {
                this.a[i3].setHintText(on6.M0(2131743306, null));
                this.a[i3].setText(gwaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i3];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i3].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i3], zdf.d(-1, -1.0f, 51, 17.0f, i3 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i3].setOnEditorActionListener(new t6(this, (byte) 20));
            i3++;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            r3c r3cVar = new r3c(context);
            r3cVarArr[i6] = r3cVar;
            if (i6 == 0) {
                r3cVar.setText(on6.M0(2131743310, null));
            } else {
                r3cVar.setText(on6.M0(2131743299, null) + "\n\n" + on6.M0(2131743298, null));
                r3cVarArr[i6].setVisibility(8);
            }
            this.c.addView(r3cVarArr[i6], zdf.o(-1, -2));
        }
        z4c z4cVar = new z4c(this.fragmentView.getContext());
        this.n = z4cVar;
        w2a K0 = j6c.K0(true);
        int i7 = j6c.X5;
        i7c M = m7c.M(i7);
        int i8 = j6c.c6;
        i7c M2 = m7c.M(i8);
        z4cVar.setBackground(K0);
        m7c.j(z4cVar, K0, M, M2, null);
        this.n.b(on6.M0(2131747040, null), false);
        TextView textView = this.n.getTextView();
        int i9 = j6c.k6;
        m7c.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: ld9
            public final /* synthetic */ od9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                od9 od9Var = this.b;
                switch (b3) {
                    case 0:
                        od9Var.h0(jd9.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        jd9 jd9Var = od9Var.x;
                        if (jd9Var != null) {
                            int i22 = jd9Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = od9Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    od9Var.h0(i22, true, new do7(od9Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = od9Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = od9Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = od9Var.x.d;
                                        } else if (i32 == 3) {
                                            str = od9Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = od9Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            od9Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                od9Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                od9Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, zdf.o(-1, -2));
        this.n.setVisibility(8);
        aua auaVar2 = new aua(this.fragmentView.getContext(), (le9) null);
        auaVarArr[2] = auaVar2;
        this.c.addView(auaVar2, 1, zdf.o(-1, -2));
        auaVarArr[2].setVisibility(8);
        z4c z4cVar2 = new z4c(context);
        this.h = z4cVar2;
        w2a K02 = j6c.K0(true);
        i7c M3 = m7c.M(i7);
        i7c M4 = m7c.M(i8);
        z4cVar2.setBackground(K02);
        m7c.j(z4cVar2, K02, M3, M4, null);
        this.h.b(on6.M0(2131745057, null), false);
        m7c.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, zdf.o(-1, -2));
        this.h.setOnClickListener(new g59(this, context, (byte) 3));
        aua auaVar3 = new aua(context, (le9) null);
        auaVarArr[1] = auaVar3;
        this.c.addView(auaVar3, zdf.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        g0(false);
        this.w = 0;
        h0(gwaVar.a.a, false, null);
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
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(dkd.l(editTextBoldCursor.getText().toString())) || dkd.f(this.a[4].getText().toString()) == null);
        if (this.J != z2) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.setDuration(200L);
                this.K.addUpdateListener(new v79(this, (byte) 4));
            }
            if (z) {
                float[] fArr = this.I;
                fArr[0] = this.H;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.K.start();
            } else {
                this.H = z2 ? 1.0f : 0.0f;
                m7c.X(this.h.getTextView(), z2 ? j6c.k6 : j6c.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.J = z2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        arrayList.add(new o7c(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new o7c(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B6));
                arrayList.add(new o7c(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.F6));
                i2++;
            }
        } else {
            arrayList.add(new o7c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
            arrayList.add(new o7c((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B6));
        }
        arrayList.add(new o7c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        int i3 = 0;
        while (true) {
            aua[] auaVarArr = this.e;
            if (i3 >= auaVarArr.length) {
                break;
            }
            aua auaVar = auaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(int i, boolean z, do7 do7Var) {
        ii9[] ii9VarArr = this.s;
        r3c[] r3cVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) i83.f).setDuration(250L);
                if (do7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(do7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                r3cVarArr[0].setVisibility(0);
                r3cVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                r3cVarArr[0].setVisibility(8);
                r3cVarArr[1].setVisibility(0);
                r3cVarArr[1].setText(on6.M0(2131743299, null) + "\n\n" + on6.M0(2131743298, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                r3cVarArr[0].setVisibility(8);
                r3cVarArr[1].setVisibility(0);
                r3cVarArr[1].setText(on6.M0(2131743294, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            ii9VarArr[0].a(this.w == 1, z);
            ii9VarArr[1].a(this.w == 2, z);
            ii9VarArr[2].a(this.w == 3, z);
            g0(z);
        }
    }

    public final void i0(Context context, String str) {
        ke9 ke9Var = new ke9(context, on6.M0(2131745046, null), str, on6.M0(2131746110, null), true);
        ke9Var.p1.setImageBitmap(pyb.e(cm.M(60.0f), cm.M(60.0f), cm.y2(null, R.raw.qr_dog)));
        showDialog(ke9Var);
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
        aua[] auaVarArr = this.e;
        ClipData primaryClip = this.L.getPrimaryClip();
        jd9 jd9Var = null;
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
                        jd9Var = jd9.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (jd9Var != null && jd9Var.g()) {
                        this.x = jd9Var;
                    }
                }
                jd9 jd9Var2 = this.x;
                z4c z4cVar = this.n;
                if (jd9Var2 != null) {
                    if (z4cVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        auaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (z4cVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    auaVarArr[2].setVisibility(8);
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
            if (this.b != null && (v0 = j6c.v0(null, j6c.m8, false)) != this.Q) {
                this.Q = v0;
                cm.x3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            j6c.t0(j6c.B6);
            j6c.t0(j6c.A6);
            j6c.t0(j6c.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    m7c.l(editTextBoldCursor, 34, j6c.B6, null);
                    m7c.v(this.a[i], j6c.A6, null);
                    m7c.z(this.a[i], j6c.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
        cm.Y2(getParentActivity(), this.classGuid);
        this.L.addPrimaryClipChangedListener(this.P);
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.K) == null || !valueAnimator.isRunning())) {
                m7c.X(this.h.getTextView(), this.J ? j6c.k6 : j6c.t6, null);
            }
            k0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            cm.H3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
