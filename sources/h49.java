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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h49 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public sla K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public f49 b;
    public y96 c;
    public LinearLayout d;
    public mja[] e;
    public tsb[] f;
    public bub h;
    public bub n;
    public qsa r;
    public b99[] s;
    public int w;
    public b49 x;
    public String y;

    public h49() {
        super(null);
        this.e = new mja[3];
        this.f = new tsb[2];
        this.s = new b99[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new c49(this, (byte) 0);
        this.K = new sla(b49.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(w6d.l(editTextBoldCursor.getText().toString())) || w6d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new e49(this, (byte) 0));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                jwb.X(this.h.getTextView(), z2 ? lvb.q6 : lvb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void a0(int i, boolean z, yi7 yi7Var) {
        b99[] b99VarArr = this.s;
        tsb[] tsbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) j63.f).setDuration(250L);
                if (yi7Var != null) {
                    duration.addListener((Transition.TransitionListener) new j7(yi7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                tsbVarArr[0].setVisibility(0);
                tsbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                tsbVarArr[0].setVisibility(8);
                tsbVarArr[1].setVisibility(0);
                tsbVarArr[1].setText(ag6.M0(2131743373, null) + "\n\n" + ag6.M0(2131743372, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                tsbVarArr[0].setVisibility(8);
                tsbVarArr[1].setVisibility(0);
                tsbVarArr[1].setText(ag6.M0(2131743368, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            b99VarArr[0].a(this.w == 1, z);
            b99VarArr[1].a(this.w == 2, z);
            b99VarArr[2].a(this.w == 3, z);
            Z(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.J6));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.h7));
        hashSet.add(Integer.valueOf(lvb.g7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    public final void b0(Context context, String str) {
        d59 d59Var = new d59(context, ag6.M0(2131745120, null), str, ag6.M0(2131746178, null), true);
        d59Var.m1.setImageBitmap(qnb.e(pl.M(60.0f), pl.M(60.0f), pl.x2(null, R.raw.qr_dog)));
        showDialog(d59Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        String str;
        mja[] mjaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        b49 b49Var = null;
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
                        b49Var = b49.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (b49Var != null && b49Var.g()) {
                        this.x = b49Var;
                    }
                }
                b49 b49Var2 = this.x;
                bub bubVar = this.n;
                if (b49Var2 != null) {
                    if (bubVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        mjaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (bubVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    mjaVarArr[2].setVisibility(8);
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
        tsb[] tsbVarArr = this.f;
        sla slaVar = this.K;
        mja[] mjaVarArr = this.e;
        b99[] b99VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ag6.M0(2131746278, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        zo5 zo5Var = this.parentLayout;
        final byte b2 = 0;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ag6.M0(2131745618, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new y96(context);
        f49 f49Var = new f49(context, this.c, this.resourceProvider, true);
        this.b = f49Var;
        f49Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        pl.w3(this.b, lvb.w0(null, lvb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, j0f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: d49
            public final /* synthetic */ h49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                h49 h49Var = this.b;
                switch (b3) {
                    case 0:
                        h49Var.a0(b49.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        b49 b49Var = h49Var.x;
                        if (b49Var != null) {
                            int i2 = b49Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = h49Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    h49Var.a0(i2, true, new yi7(h49Var, i2, (byte) 13));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = h49Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = h49Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = h49Var.x.d;
                                        } else if (i3 == 3) {
                                            str = h49Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = h49Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            h49Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                h49Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                h49Var.a[i3].setText(str);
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
            int f = b49.f(i2);
            b99 b99Var = new b99(context, null);
            b99VarArr[i2] = b99Var;
            jwb.R(b99Var, lvb.L0(true), jwb.M(lvb.d6), jwb.M(lvb.i6), null);
            b99VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                b99VarArr[i2].c(ag6.M0(2131743378, null), f == this.w, true);
            } else if (i2 == 1) {
                b99VarArr[i2].c(ag6.M0(2131743375, null), f == this.w, true);
            } else {
                b99VarArr[i2].c(ag6.M0(2131743369, null), f == this.w, false);
            }
            this.c.addView(b99VarArr[i2], j0f.o(-1, 50));
            b99VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        mja mjaVar = new mja(context, (io9) null);
        mjaVarArr[0] = mjaVar;
        this.c.addView(mjaVar, j0f.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(pl.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, j0f.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, j0f.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            jwb.A(this.a[i5], lvb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = lvb.G6;
            jwb.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            jwb.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(pl.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((ag6.a0 ? 5 : 3) | 16);
            jwb.z(this.a[i5], lvb.L6, null);
            this.a[i5].setTransformHintToHeader(true);
            jwb.F(this.a[i5], lvb.k6, lvb.l6, lvb.p7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new g49(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new g49(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(rt7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new g49(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(ag6.M0(2131743387, null));
                this.a[i5].setText(slaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(ag6.M0(2131743382, null));
                this.a[i5].setText(Integer.toString(slaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(ag6.M0(2131743370, null));
                this.a[i5].setText(slaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(ag6.M0(2131743383, null));
                this.a[i5].setText(slaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(ag6.M0(2131743380, null));
                this.a[i5].setText(slaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], j0f.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new s6(this, (byte) 18));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            tsb tsbVar = new tsb(context);
            tsbVarArr[i7] = tsbVar;
            if (i7 == 0) {
                tsbVar.setText(ag6.M0(2131743384, null));
            } else {
                tsbVar.setText(ag6.M0(2131743373, null) + "\n\n" + ag6.M0(2131743372, null));
                tsbVarArr[i7].setVisibility(8);
            }
            this.c.addView(tsbVarArr[i7], j0f.o(-1, -2));
        }
        bub bubVar = new bub(this.fragmentView.getContext());
        this.n = bubVar;
        fg0 L0 = lvb.L0(true);
        int i8 = lvb.d6;
        fwb M = jwb.M(i8);
        int i9 = lvb.i6;
        fwb M2 = jwb.M(i9);
        bubVar.setBackground(L0);
        jwb.j(bubVar, L0, M, M2, null);
        this.n.b(ag6.M0(2131747108, null), false);
        TextView textView = this.n.getTextView();
        int i10 = lvb.q6;
        jwb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: d49
            public final /* synthetic */ h49 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                h49 h49Var = this.b;
                switch (b3) {
                    case 0:
                        h49Var.a0(b49.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        b49 b49Var = h49Var.x;
                        if (b49Var != null) {
                            int i22 = b49Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = h49Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    h49Var.a0(i22, true, new yi7(h49Var, i22, (byte) 13));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = h49Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = h49Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = h49Var.x.d;
                                        } else if (i32 == 3) {
                                            str = h49Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = h49Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            h49Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                h49Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                h49Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, j0f.o(-1, -2));
        this.n.setVisibility(8);
        mja mjaVar2 = new mja(this.fragmentView.getContext(), (io9) null);
        mjaVarArr[2] = mjaVar2;
        this.c.addView(mjaVar2, 1, j0f.o(-1, -2));
        mjaVarArr[2].setVisibility(8);
        bub bubVar2 = new bub(context);
        this.h = bubVar2;
        fg0 L02 = lvb.L0(true);
        fwb M3 = jwb.M(i8);
        fwb M4 = jwb.M(i9);
        bubVar2.setBackground(L02);
        jwb.j(bubVar2, L02, M3, M4, null);
        this.h.b(ag6.M0(2131745131, null), false);
        jwb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, j0f.o(-1, -2));
        this.h.setOnClickListener(new o39(this, context, b));
        mja mjaVar3 = new mja(context, (io9) null);
        mjaVarArr[1] = mjaVar3;
        this.c.addView(mjaVar3, j0f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(slaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = lvb.w0(null, lvb.s8, false)) != this.N) {
                this.N = w0;
                pl.w3(this.b, w0);
            }
            if (this.a == null) {
                return;
            }
            lvb.u0(lvb.H6);
            lvb.u0(lvb.G6);
            lvb.u0(lvb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    jwb.l(editTextBoldCursor, 34, lvb.H6, null);
                    jwb.v(this.a[i], lvb.G6, null);
                    jwb.z(this.a[i], lvb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final g5a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.s8));
        arrayList.add(new lwb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new lwb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.H6));
                arrayList.add(new lwb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.L6));
                i2++;
            }
        } else {
            arrayList.add(new lwb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G6));
            arrayList.add(new lwb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.H6));
        }
        arrayList.add(new lwb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        int i3 = 0;
        while (true) {
            mja[] mjaVarArr = this.e;
            if (i3 >= mjaVarArr.length) {
                break;
            }
            mja mjaVar = mjaVarArr[i3];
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
        pl.X2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                jwb.X(this.h.getTextView(), this.G ? lvb.q6 : lvb.z6, null);
            }
            d0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            pl.G3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
