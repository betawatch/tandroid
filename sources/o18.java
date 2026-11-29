// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class o18 extends FrameLayout implements kp7 {
    public static final int[] j0 = {R.id.passcode_btn_0, R.id.passcode_btn_1, R.id.passcode_btn_2, R.id.passcode_btn_3, R.id.passcode_btn_4, R.id.passcode_btn_5, R.id.passcode_btn_6, R.id.passcode_btn_7, R.id.passcode_btn_8, R.id.passcode_btn_9, R.id.passcode_btn_backspace, R.id.passcode_btn_fingerprint};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final g15 I;
    public final lm0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final t49 N;
    public final Rect O;
    public m18 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public qsa U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final pk7 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public nz5 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final l18 n;
    public final EditTextBoldCursor r;
    public final j18 s;
    public final su w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o18(Context context) {
        super(context);
        int i;
        String M0 = nd6.M0(2131743473, null);
        int i2 = 0;
        this.H = 0;
        g15 g15Var = new g15();
        this.I = g15Var;
        lm0 lm0Var = new lm0(g15Var, g15Var, g15Var);
        this.J = lm0Var;
        jb9 jb9Var = new jb9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new pk7(this, (byte) 5);
        final byte b = 1;
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        su suVar = new su(this, context);
        this.w = suVar;
        suVar.setWillNotDraw(false);
        addView(suVar, dve.c(-1.0f, -1));
        lm0Var.h = new amc(suVar);
        lm0Var.i = suVar;
        lm0Var.g = jb9Var;
        t49 t49Var = new t49(context);
        this.N = t49Var;
        t49Var.f(R.raw.passcode_lock, 58, 58, null);
        t49Var.setAutoRepeat(false);
        addView(t49Var, dve.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        suVar.addView(frameLayout, dve.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(hm.o());
        textView.setAlpha(0.0f);
        TextView l = um8.l(frameLayout, textView, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        suVar.addView(l, dve.e(-2, -2, 17));
        j18 j18Var = new j18(this, context);
        this.s = j18Var;
        frameLayout.addView(j18Var, dve.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 36.0f);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setGravity(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setCursorColor(-1);
        editTextBoldCursor.setCursorSize(hm.L(32.0f));
        frameLayout.addView(editTextBoldCursor, dve.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 18));
        editTextBoldCursor.addTextChangedListener(new ti6(this, (byte) 6));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new a18((byte) 1));
        ImageView imageView = new ImageView(context);
        this.E = imageView;
        imageView.setImageResource(R.drawable.passcode_check);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView, dve.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView.setContentDescription(nd6.M0(2131751287, null));
        final Object[] objArr = 0 == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: e18
            public final /* synthetic */ o18 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v34, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v42, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v10 */
            /* JADX WARN: Type inference failed for: r3v5, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v8, types: [int] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v2 */
            /* JADX WARN: Type inference failed for: r7v3, types: [int] */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference failed for: r7v5, types: [int] */
            /* JADX WARN: Type inference failed for: r7v8 */
            /* JADX WARN: Type inference failed for: r7v9 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                o18 o18Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b2 = objArr;
                o18 o18Var2 = this.b;
                switch (b2) {
                    case 0:
                        o18Var2.n(false);
                        break;
                    case 1:
                        o18Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = o18Var2.W;
                        LinkedList linkedList5 = o18Var2.V;
                        j18 j18Var2 = o18Var2.s;
                        if (o18Var2.g0 && !o18Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o18Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) j18Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) j18Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) j18Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            j18Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i4 = length;
                                        while (i4 < 4) {
                                            TextView textView2 = (TextView) arrayList2.get(i4);
                                            o18 o18Var3 = o18Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, j18Var2.c(i4)));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i4);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = j18Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            o18Var2 = o18Var3;
                                        }
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, j18Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, j18Var2.c(i5)));
                                        }
                                        gg0 gg0Var = (gg0) j18Var2.f;
                                        if (gg0Var != null) {
                                            hm.r(gg0Var);
                                            j18Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) j18Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        j18Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) j18Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) j18Var2.e).addListener(new i18(j18Var2, (byte) 1));
                                        ((AnimatorSet) j18Var2.e).start();
                                        ((o18) j18Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            o18 o18Var4 = o18Var;
                            if (intValue != 11) {
                                Drawable drawable = o18Var4.a;
                                if (drawable instanceof lj7) {
                                    lj7 lj7Var = (lj7) drawable;
                                    lj7Var.C = null;
                                    lj7Var.x();
                                    float f = lj7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            lj7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        lj7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            o18Var4.a(lj7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new tt6((Object) o18Var4, z3, (Object) lj7Var, (byte) 6));
                                            ?? r2 = linkedList;
                                            r2.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (?? r7 = z; r7 < r3.size(); r7++) {
                                                Runnable runnable = (Runnable) r3.get(r7);
                                                Boolean bool = (Boolean) r2.get(r7);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) r7));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (?? r72 = z; r72 < size; r72++) {
                                                r3.remove((Runnable) arrayList4.get(r72));
                                            }
                                            Collections.sort(arrayList5, new jo7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) j18Var2.d).length() == 4) {
                                o18Var4.n(z);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.F = imageView2;
        imageView2.setImageResource(R.drawable.fingerprint);
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView2, dve.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView2.setContentDescription(nd6.M0(2131754877, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: e18
            public final /* synthetic */ o18 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v34, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v42, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v10 */
            /* JADX WARN: Type inference failed for: r3v5, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v8, types: [int] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v2 */
            /* JADX WARN: Type inference failed for: r7v3, types: [int] */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference failed for: r7v5, types: [int] */
            /* JADX WARN: Type inference failed for: r7v8 */
            /* JADX WARN: Type inference failed for: r7v9 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                o18 o18Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b2 = b;
                o18 o18Var2 = this.b;
                switch (b2) {
                    case 0:
                        o18Var2.n(false);
                        break;
                    case 1:
                        o18Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = o18Var2.W;
                        LinkedList linkedList5 = o18Var2.V;
                        j18 j18Var2 = o18Var2.s;
                        if (o18Var2.g0 && !o18Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    j18Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    o18Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) j18Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) j18Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) j18Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            j18Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i4 = length;
                                        while (i4 < 4) {
                                            TextView textView2 = (TextView) arrayList2.get(i4);
                                            o18 o18Var3 = o18Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, j18Var2.c(i4)));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i4);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = j18Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            o18Var2 = o18Var3;
                                        }
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, j18Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, j18Var2.c(i5)));
                                        }
                                        gg0 gg0Var = (gg0) j18Var2.f;
                                        if (gg0Var != null) {
                                            hm.r(gg0Var);
                                            j18Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) j18Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        j18Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) j18Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) j18Var2.e).addListener(new i18(j18Var2, (byte) 1));
                                        ((AnimatorSet) j18Var2.e).start();
                                        ((o18) j18Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    o18Var = o18Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            o18 o18Var4 = o18Var;
                            if (intValue != 11) {
                                Drawable drawable = o18Var4.a;
                                if (drawable instanceof lj7) {
                                    lj7 lj7Var = (lj7) drawable;
                                    lj7Var.C = null;
                                    lj7Var.x();
                                    float f = lj7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            lj7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        lj7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            o18Var4.a(lj7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new tt6((Object) o18Var4, z3, (Object) lj7Var, (byte) 6));
                                            ?? r2 = linkedList;
                                            r2.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (?? r7 = z; r7 < r3.size(); r7++) {
                                                Runnable runnable = (Runnable) r3.get(r7);
                                                Boolean bool = (Boolean) r2.get(r7);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) r7));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (?? r72 = z; r72 < size; r72++) {
                                                r3.remove((Runnable) arrayList4.get(r72));
                                            }
                                            Collections.sort(arrayList5, new jo7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) j18Var2.d).length() == 4) {
                                o18Var4.n(z);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        View view = new View(context);
        this.G = view;
        view.setBackgroundColor(822083583);
        frameLayout.addView(view, dve.a(-1.0f, 1.0f / hm.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        suVar.addView(frameLayout2, dve.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, dve.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, dve.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hm.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = um8.l(frameLayout3, textView2, dve.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, dve.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            l18 l18Var = new l18(context);
            s1f.b(l18Var, 0.15f, 1.5f);
            l18Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                l18Var.setBackground(f(l18Var));
                int L = hm.L(30.0f);
                l18Var.setForeground(brb.i0(L, L, L, L, 0, 654311423, 654311423));
                l18Var.setImage(R.drawable.filled_clear);
                l18Var.setOnLongClickListener(new zt(this, (byte) 7));
                l18Var.setContentDescription(nd6.M0(2131754916, null));
                l18Var.setNextFocusForwardId(R.id.passcode_btn_0);
                l18Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
            } else if (i2 == 10) {
                this.n = l18Var;
                l18Var.setBackground(f(l18Var));
                int L2 = hm.L(30.0f);
                l18Var.setForeground(brb.i0(L2, L2, L2, L2, 0, 654311423, 654311423));
                l18Var.setContentDescription(nd6.M0(2131754877, null));
                l18Var.setImage(R.drawable.fingerprint);
                l18Var.setNextFocusForwardId(R.id.passcode_btn_1);
                l18Var.setAccessibilityTraversalBefore(R.id.passcode_btn_1);
            } else {
                l18Var.setBackground(f(l18Var));
                int L3 = hm.L(30.0f);
                l18Var.setForeground(brb.i0(L3, L3, L3, L3, 0, 654311423, 654311423));
                l18Var.setContentDescription(i2 + "");
                l18Var.setNum(i2);
                if (i2 == 0) {
                    l18Var.setNextFocusForwardId(R.id.passcode_btn_backspace);
                    l18Var.setAccessibilityTraversalBefore(R.id.passcode_btn_backspace);
                } else if (i2 != 9) {
                    int i3 = iArr[i2 + 1];
                    l18Var.setNextFocusForwardId(i3);
                    l18Var.setAccessibilityTraversalBefore(i3);
                } else if (g()) {
                    l18Var.setNextFocusForwardId(R.id.passcode_btn_fingerprint);
                    l18Var.setAccessibilityTraversalBefore(R.id.passcode_btn_fingerprint);
                } else {
                    l18Var.setNextFocusForwardId(R.id.passcode_btn_0);
                    l18Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
                }
            }
            l18Var.setId(iArr[i2]);
            final byte b2 = 2;
            l18Var.setOnClickListener(new View.OnClickListener(this) { // from class: e18
                public final /* synthetic */ o18 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v34, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r2v42, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v10 */
                /* JADX WARN: Type inference failed for: r3v5, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v7 */
                /* JADX WARN: Type inference failed for: r3v8, types: [int] */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
                /* JADX WARN: Type inference failed for: r7v2 */
                /* JADX WARN: Type inference failed for: r7v3, types: [int] */
                /* JADX WARN: Type inference failed for: r7v4 */
                /* JADX WARN: Type inference failed for: r7v5, types: [int] */
                /* JADX WARN: Type inference failed for: r7v8 */
                /* JADX WARN: Type inference failed for: r7v9 */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    o18 o18Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b22 = b2;
                    o18 o18Var2 = this.b;
                    switch (b22) {
                        case 0:
                            o18Var2.n(false);
                            break;
                        case 1:
                            o18Var2.b();
                            break;
                        default:
                            LinkedList linkedList4 = o18Var2.W;
                            LinkedList linkedList5 = o18Var2.V;
                            j18 j18Var2 = o18Var2.s;
                            if (o18Var2.g0 && !o18Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        j18Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        o18Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) j18Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) j18Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) j18Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            o18Var = o18Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                j18Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int length = sb.length() - 1;
                                            if (length != 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            linkedList = linkedList4;
                                            int i4 = length;
                                            while (i4 < 4) {
                                                TextView textView22 = (TextView) arrayList2.get(i4);
                                                o18 o18Var3 = o18Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property5, j18Var2.c(i4)));
                                                } else {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                }
                                                TextView textView3 = (TextView) arrayList.get(i4);
                                                if (textView3.getAlpha() != 0.0f) {
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = j18Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                o18Var2 = o18Var3;
                                            }
                                            o18Var = o18Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, j18Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, j18Var2.c(i5)));
                                            }
                                            gg0 gg0Var = (gg0) j18Var2.f;
                                            if (gg0Var != null) {
                                                hm.r(gg0Var);
                                                j18Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) j18Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            j18Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) j18Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) j18Var2.e).addListener(new i18(j18Var2, (byte) 1));
                                            ((AnimatorSet) j18Var2.e).start();
                                            ((o18) j18Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        o18Var = o18Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                o18 o18Var4 = o18Var;
                                if (intValue != 11) {
                                    Drawable drawable = o18Var4.a;
                                    if (drawable instanceof lj7) {
                                        lj7 lj7Var = (lj7) drawable;
                                        lj7Var.C = null;
                                        lj7Var.x();
                                        float f = lj7Var.h;
                                        if (intValue == 10) {
                                            if (z2) {
                                                lj7Var.w();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            lj7Var.v(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                o18Var4.a(lj7Var);
                                            } else {
                                                ?? r3 = linkedList2;
                                                r3.offer(new tt6((Object) o18Var4, z3, (Object) lj7Var, (byte) 6));
                                                ?? r2 = linkedList;
                                                r2.offer(Boolean.valueOf(z3));
                                                ?? arrayList4 = new ArrayList();
                                                ?? arrayList5 = new ArrayList();
                                                for (?? r7 = z; r7 < r3.size(); r7++) {
                                                    Runnable runnable = (Runnable) r3.get(r7);
                                                    Boolean bool = (Boolean) r2.get(r7);
                                                    if (bool != null && bool.booleanValue() != z3) {
                                                        arrayList4.add(runnable);
                                                        arrayList5.add(Integer.valueOf((int) r7));
                                                    }
                                                }
                                                int size = arrayList4.size();
                                                for (?? r72 = z; r72 < size; r72++) {
                                                    r3.remove((Runnable) arrayList4.get(r72));
                                                }
                                                Collections.sort(arrayList5, new jo7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (?? r32 = z; r32 < size2; r32++) {
                                                    r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) j18Var2.d).length() == 4) {
                                    o18Var4.n(z);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.f.add(l18Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), dve.e(60, 60, 51));
        }
        c();
    }

    public final void a(lj7 lj7Var) {
        qsa qsaVar = this.U;
        if (qsaVar != null && qsaVar.f) {
            qsaVar.d();
        }
        bm4 bm4Var = new bm4(0.0f);
        lj7Var.C = new ez7(bm4Var, (byte) 2);
        lj7Var.x();
        qsa qsaVar2 = new qsa(bm4Var);
        qsaVar2.m = bq1.j(100.0f, 300.0f, 1.0f);
        this.U = qsaVar2;
        qsaVar2.a(new x21(this, lj7Var, (byte) 5));
        this.U.b(new h20(lj7Var, (byte) 10));
        this.U.h();
    }

    public final void b() {
        Activity W;
        q18 q18Var;
        if (this.Q || (W = hm.W(getContext())) == null || this.n.getVisibility() != 0 || a.x) {
            return;
        }
        byte b = 1;
        if (W instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) W;
            ArrayList arrayList = launchActivity.A0;
            if (!arrayList.isEmpty() || (q18Var = launchActivity.z0) == null) {
                if (b10.g(1, arrayList) != this) {
                    return;
                }
            } else if (this != q18Var.b) {
                return;
            }
        }
        try {
            if (new fk0(new ek0(getContext(), (byte) 0)).a(15) == 0 && qoe.d() && !qoe.a()) {
                jcd jcdVar = new jcd(LaunchActivity.H1, rs.g(getContext()), new sp0(this, b));
                ik0 ik0Var = new ik0();
                ik0Var.a = nd6.M0(2131743473, null);
                ik0Var.c = nd6.M0(2131743415, null);
                ik0Var.d = (byte) 15;
                jcdVar.o(ik0Var.a(), null);
                o(false);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void c() {
        boolean g = g();
        int i = g ? 0 : 8;
        l18 l18Var = this.n;
        l18Var.setVisibility(i);
        if (rha.q == 1) {
            this.F.setVisibility(l18Var.getVisibility());
        }
        this.c.setText(nd6.M0(rha.q == 1 ? 2131751049 : g ? 2131751050 : 2131751051, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > rha.t) {
            long j = rha.s - (elapsedRealtime - rha.t);
            rha.s = j;
            if (j < 0) {
                rha.s = 0L;
            }
        }
        rha.t = elapsedRealtime;
        rha.x();
        long j2 = rha.s;
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        pk7 pk7Var = this.d0;
        TextView textView = this.y;
        if (j2 <= 0) {
            hm.r(pk7Var);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                frameLayout.setVisibility(0);
                o(true);
                if (rha.q == 1) {
                    hm.E3(editTextBoldCursor);
                    return;
                }
                return;
            }
            return;
        }
        int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
        if (max != this.e0) {
            textView.setText(nd6.a0(null, null, 2131743658, nd6.G(max, "Seconds", new Object[0])));
            this.e0 = max;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            frameLayout.setVisibility(4);
            o(false);
            hm.t1(editTextBoldCursor);
        }
        hm.r(pk7Var);
        hm.d3(pk7Var, 100L);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.Q1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && rha.w) {
                b();
                return;
            }
            return;
        }
        if (i != op7.o0 || objArr[0] == this) {
            return;
        }
        setVisibility(8);
        j();
    }

    public final void e() {
        j18 j18Var = this.s;
        boolean z = j18Var == null || ((StringBuilder) j18Var.d).length() > 0;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            um8.t(frameLayout.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f), r53.h, 320L);
        }
    }

    public final n18 f(l18 l18Var) {
        om0 om0Var = new om0(null);
        om0Var.e = new pw7((byte) 15);
        if (Build.VERSION.SDK_INT < 29) {
            om0Var.f(1308622847, 1308622847);
            om0Var.e(452984831, 452984831);
            float N = hm.N(1.0f);
            float N2 = hm.N(0.6666667f);
            om0Var.f = N;
            om0Var.h = N2;
        }
        jm0 c = this.J.c(l18Var, om0Var, true);
        c.s(hm.L(30.0f));
        return new n18(c);
    }

    public final boolean g() {
        if (hm.W(getContext()) != null && rha.C) {
            try {
                Context context = a.b;
                if (jj4.b(context) && jj4.a(context) && qoe.d()) {
                    if (!qoe.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        nz5 nz5Var = this.f0;
        if (nz5Var == null || !nz5Var.c()) {
            return true;
        }
        hm.t1(this.r);
        return false;
    }

    public final void k() {
        hm.r(this.d0);
    }

    public final void l() {
        if (this.Q) {
            return;
        }
        d();
        if (this.y.getVisibility() != 0) {
            if (rha.q == 1) {
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    hm.E3(editTextBoldCursor);
                }
                hm.d3(new c18(this, (byte) 0), 200L);
            }
            b();
        }
    }

    public final void m(boolean z, int i, int i2, hi5 hi5Var) {
        View currentFocus;
        boolean z2;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity W = hm.W(getContext());
        int i5 = rha.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
            }
        } else if (W != null && (currentFocus = W.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            hm.t1(W.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = brb.r0() instanceof lj7;
        su suVar = this.w;
        if (z3) {
            z2 = !brb.I.o();
            this.a = brb.r0();
            suVar.setBackgroundColor(-1090519040);
        } else {
            if (!brb.V || "CJz3BZ6YGEYBAAAABboWp6SAv04".equals(brb.I0()) || "qeZWES8rGVIEAAAARfWlK1lnfiI".equals(brb.I0())) {
                if (!"d".equals(brb.I0())) {
                    String I0 = brb.I0();
                    if (!brb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable r0 = brb.r0();
                        this.a = r0;
                        if (r0 instanceof ye0) {
                            suVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            suVar.setBackgroundColor(-1090519040);
                        } else {
                            suVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                suVar.setBackgroundColor(-11436898);
            } else {
                vqb vqbVar = brb.I.j0;
                ye0 ye0Var = (vqbVar == null || (i3 = vqbVar.d) == 0 || (i4 = vqbVar.e) == 0) ? null : new ye0(ye0.c(vqbVar.h), new int[]{i3, i4});
                this.a = ye0Var;
                if (ye0Var == null) {
                    this.a = brb.r0();
                }
                if (this.a instanceof ye0) {
                    suVar.setBackgroundColor(570425344);
                } else {
                    suVar.setBackgroundColor(-1090519040);
                }
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof lj7) {
            lj7 lj7Var = (lj7) drawable;
            int[] iArr = lj7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = brb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new lj7(iArr[0], iArr[1], iArr[2], iArr[3], false, false);
            if (lj7Var.u == null || lj7Var.q >= 0) {
                suVar.setBackgroundColor(570425344);
            } else {
                suVar.setBackgroundColor(2130706432);
            }
            ((lj7) this.a).p(suVar);
        }
        this.x.setText(nd6.M0(2131754193, null));
        int i7 = rha.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        j18 j18Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            j18Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(op7.M1);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            j18Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        j18Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new h18(this, i, i2, hi5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            t49 t49Var = this.N;
            t49Var.setScaleX(1.0f);
            t49Var.setScaleY(1.0f);
            t49Var.i();
            t49Var.getAnimatedDrawable().I(38, false, false);
            if (hi5Var != null) {
                hi5Var.run();
            }
        }
        setOnTouchListener(new a12((byte) 15));
    }

    public final void n(boolean z) {
        if (this.Q || getVisibility() != 0) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.r;
        byte b = 1;
        if (!z) {
            if (rha.s > 0) {
                return;
            }
            int i = rha.q;
            j18 j18Var = this.s;
            String sb = i == 0 ? ((StringBuilder) j18Var.d).toString() : i == 1 ? editTextBoldCursor.getText().toString() : "";
            int length = sb.length();
            FrameLayout frameLayout = this.b;
            xx0 xx0Var = xx0.s;
            if (length == 0) {
                xx0Var.a();
                int i2 = -this.c0;
                this.c0 = i2;
                hm.A3(i2, frameLayout, null);
                return;
            }
            if (!rha.g(sb)) {
                rha.r();
                if (rha.s > 0) {
                    d();
                }
                editTextBoldCursor.setText("");
                j18Var.b(true);
                xx0Var.a();
                int i3 = -this.c0;
                this.c0 = i3;
                hm.A3(i3, frameLayout, null);
                Drawable drawable = this.a;
                if (drawable instanceof lj7) {
                    lj7 lj7Var = (lj7) drawable;
                    LinkedList linkedList = this.V;
                    linkedList.clear();
                    LinkedList linkedList2 = this.W;
                    linkedList2.clear();
                    qsa qsaVar = this.U;
                    if (qsaVar == null || !qsaVar.f) {
                        lj7Var.m(true);
                        return;
                    } else {
                        linkedList.offer(new kj7(lj7Var, (byte) 1));
                        linkedList2.offer(Boolean.FALSE);
                        return;
                    }
                }
                return;
            }
        }
        this.Q = true;
        k();
        rha.u = 0;
        editTextBoldCursor.clearFocus();
        hm.t1(editTextBoldCursor);
        if (qoe.d() && qoe.a()) {
            try {
                qoe.c().deleteEntry("tmessages_passcode");
            } catch (KeyStoreException e) {
                fd4.g(e, true);
            }
            qoe.c = null;
            qoe.b(false);
        }
        rha.w = false;
        rha.x();
        op7.e().k(op7.n0, new Object[0]);
        setOnTouchListener(null);
        m18 m18Var = this.P;
        if (m18Var != null) {
            m18Var.b(this);
        }
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.R = null;
        }
        AnimatorSet animatorSet2 = this.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.S = null;
        }
        t49 t49Var = this.N;
        t49Var.getAnimatedDrawable().K(71);
        t49Var.getAnimatedDrawable().I(37, false, false);
        t49Var.d();
        hm.c3(new c18(this, b));
    }

    public final void o(boolean z) {
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g0 = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new d18(this, (byte) 1));
        this.h0.addListener(new kg4((byte) 19, this, z));
        this.h0.setInterpolator(r53.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.Q1);
        op7.e().b(this, op7.o0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new nz5((View) getParent(), false, new nk7(this, (byte) 9));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.Q = true;
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.T.cancel();
            this.T = null;
        }
        op7.e().n(this, op7.Q1);
        op7.e().n(this, op7.o0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View rootView = getRootView();
        int height = (rootView.getHeight() - hm.m) - hm.o1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (rha.q == 1 && (hm.O1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            int intValue = frameLayout.getTag() != null ? ((Integer) frameLayout.getTag()).intValue() : 0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((intValue + layoutParams.height) - (this.H / 2)) - hm.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean O1 = hm.O1();
        t49 t49Var = this.N;
        if (O1 || getContext().getResources().getConfiguration().orientation != 2) {
            int L = iArr[1] - hm.L(100.0f);
            this.M = L;
            t49Var.setTranslationY(L);
        } else {
            int L2 = iArr[1] - hm.L(100.0f);
            this.M = L2;
            t49Var.setTranslationY(L2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        int i4 = hm.q.y;
        int L = hm.L(28.0f);
        int L2 = hm.L(16.0f);
        int L3 = hm.L(60.0f);
        boolean z = !hm.O1() && getContext().getResources().getConfiguration().orientation == 2;
        View view = this.G;
        if (view != null) {
            view.setVisibility(rha.q == 1 ? 0 : 8);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        t49 t49Var = this.N;
        if (z) {
            if (rha.q == 0) {
                f2 = 29.0f;
                f3 = size / 2.0f;
            } else {
                f2 = 29.0f;
                f3 = size;
            }
            t49Var.setTranslationX((f3 / 2.0f) - hm.L(f2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.width = rha.q == 0 ? size / 2 : size;
            layoutParams.height = hm.L(180.0f);
            layoutParams.topMargin = um8.D(140.0f, i4, 2) + (rha.q == 0 ? hm.L(40.0f) : 0);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i4;
            int i5 = size / 2;
            layoutParams2.leftMargin = i5;
            layoutParams2.topMargin = hm.m;
            layoutParams2.width = i5;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (L2 * 3) + hm.L(82.0f) + (L3 << 2);
            layoutParams3.width = (L3 * 3) + (L << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            t49Var.setTranslationX((size / 2.0f) - hm.L(29.0f));
            int i6 = hm.m;
            if (hm.O1()) {
                if (size > hm.L(498.0f)) {
                    i3 = um8.D(498.0f, size, 2);
                    size = hm.L(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i4 > hm.L(528.0f)) {
                    i6 = um8.D(528.0f, i4, 2);
                    i4 = hm.L(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams4.height = (i4 / 3) + (rha.q == 0 ? hm.L(40.0f) : 0);
            layoutParams4.width = size;
            layoutParams4.topMargin = i6;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i6));
            frameLayout2.setLayoutParams(layoutParams4);
            int i7 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (L2 * 3) + hm.L(f) + (L3 << 2);
            layoutParams5.width = (L3 * 3) + (L << 1);
            if (hm.O1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i8 = i4 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (hm.O1()) {
                layoutParams6.topMargin = (i4 - i8) / 2;
            } else {
                layoutParams6.topMargin = i7;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        int L4 = hm.L(z ? 52.0f : f);
        int i9 = 0;
        while (i9 < 12) {
            int i10 = 10;
            if (i9 != 0) {
                i10 = i9 == 10 ? 11 : i9 == 11 ? 9 : i9 - 1;
            }
            FrameLayout frameLayout3 = (FrameLayout) this.f.get(i9);
            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) frameLayout3.getLayoutParams();
            layoutParams7.topMargin = ((L3 + L2) * (i10 / 3)) + L4;
            layoutParams7.leftMargin = (L3 + L) * (i10 % 3);
            frameLayout3.setLayoutParams(layoutParams7);
            i9++;
        }
        super.onMeasure(i, i2);
    }

    public void setDelegate(m18 m18Var) {
        this.P = m18Var;
    }

    public void j() {
    }

    public void h(float f) {
    }
}
