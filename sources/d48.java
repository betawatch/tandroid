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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class d48 extends FrameLayout implements zr7 {
    public static final int[] j0 = {R.id.passcode_btn_0, R.id.passcode_btn_1, R.id.passcode_btn_2, R.id.passcode_btn_3, R.id.passcode_btn_4, R.id.passcode_btn_5, R.id.passcode_btn_6, R.id.passcode_btn_7, R.id.passcode_btn_8, R.id.passcode_btn_9, R.id.passcode_btn_backspace, R.id.passcode_btn_fingerprint};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final w25 I;
    public final im0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final n79 N;
    public final Rect O;
    public b48 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public mva U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final y87 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public m16 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final a48 n;
    public final EditTextBoldCursor r;
    public final y38 s;
    public final eu w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d48(Context context) {
        super(context);
        int i;
        String M0 = of6.M0(2131743491, null);
        int i2 = 0;
        this.H = 0;
        w25 w25Var = new w25();
        this.I = w25Var;
        im0 im0Var = new im0(w25Var, w25Var, w25Var);
        this.J = im0Var;
        ae9 ae9Var = new ae9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new y87(this, (byte) 7);
        final byte b = 1;
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        eu euVar = new eu(this, context);
        this.w = euVar;
        euVar.setWillNotDraw(false);
        addView(euVar, sye.c(-1.0f, -1));
        im0Var.h = new yoc(euVar);
        im0Var.i = euVar;
        im0Var.g = ae9Var;
        n79 n79Var = new n79(context);
        this.N = n79Var;
        n79Var.f(R.raw.passcode_lock, 58, 58, null);
        n79Var.setAutoRepeat(false);
        addView(n79Var, sye.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        euVar.addView(frameLayout, sye.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(ol.o());
        textView.setAlpha(0.0f);
        TextView l = np8.l(frameLayout, textView, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        euVar.addView(l, sye.e(-2, -2, 17));
        y38 y38Var = new y38(this, context);
        this.s = y38Var;
        frameLayout.addView(y38Var, sye.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(ol.M(32.0f));
        frameLayout.addView(editTextBoldCursor, sye.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 17));
        editTextBoldCursor.addTextChangedListener(new ol6(this, (byte) 5));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new p38((byte) 1));
        ImageView imageView = new ImageView(context);
        this.E = imageView;
        imageView.setImageResource(R.drawable.passcode_check);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView, sye.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView.setContentDescription(of6.M0(2131751311, null));
        final Object[] objArr = 0 == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: t38
            public final /* synthetic */ d48 b;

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
                d48 d48Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b2 = objArr;
                d48 d48Var2 = this.b;
                switch (b2) {
                    case 0:
                        d48Var2.n(false);
                        break;
                    case 1:
                        d48Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = d48Var2.W;
                        LinkedList linkedList5 = d48Var2.V;
                        y38 y38Var2 = d48Var2.s;
                        if (d48Var2.g0 && !d48Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    d48Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) y38Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) y38Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) y38Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            y38Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ue4.g(e, true);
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
                                            d48 d48Var3 = d48Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, y38Var2.c(i4)));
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
                                                fArr5[0] = y38Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            d48Var2 = d48Var3;
                                        }
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, y38Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, y38Var2.c(i5)));
                                        }
                                        dg0 dg0Var = (dg0) y38Var2.f;
                                        if (dg0Var != null) {
                                            ol.r(dg0Var);
                                            y38Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) y38Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        y38Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) y38Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) y38Var2.e).addListener(new x38(y38Var2, (byte) 1));
                                        ((AnimatorSet) y38Var2.e).start();
                                        ((d48) y38Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            d48 d48Var4 = d48Var;
                            if (intValue != 11) {
                                Drawable drawable = d48Var4.a;
                                if (drawable instanceof ml7) {
                                    ml7 ml7Var = (ml7) drawable;
                                    ml7Var.w = null;
                                    ml7Var.z();
                                    float f = ml7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            ml7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        ml7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            d48Var4.a(ml7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new rv6((Object) d48Var4, z3, (Object) ml7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new oq7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) y38Var2.d).length() == 4) {
                                d48Var4.n(z);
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
        frameLayout.addView(imageView2, sye.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView2.setContentDescription(of6.M0(2131754877, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: t38
            public final /* synthetic */ d48 b;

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
                d48 d48Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b2 = b;
                d48 d48Var2 = this.b;
                switch (b2) {
                    case 0:
                        d48Var2.n(false);
                        break;
                    case 1:
                        d48Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = d48Var2.W;
                        LinkedList linkedList5 = d48Var2.V;
                        y38 y38Var2 = d48Var2.s;
                        if (d48Var2.g0 && !d48Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    y38Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    d48Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) y38Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) y38Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) y38Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            y38Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ue4.g(e, true);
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
                                            d48 d48Var3 = d48Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, y38Var2.c(i4)));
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
                                                fArr5[0] = y38Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            d48Var2 = d48Var3;
                                        }
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, y38Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, y38Var2.c(i5)));
                                        }
                                        dg0 dg0Var = (dg0) y38Var2.f;
                                        if (dg0Var != null) {
                                            ol.r(dg0Var);
                                            y38Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) y38Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        y38Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) y38Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) y38Var2.e).addListener(new x38(y38Var2, (byte) 1));
                                        ((AnimatorSet) y38Var2.e).start();
                                        ((d48) y38Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    d48Var = d48Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            d48 d48Var4 = d48Var;
                            if (intValue != 11) {
                                Drawable drawable = d48Var4.a;
                                if (drawable instanceof ml7) {
                                    ml7 ml7Var = (ml7) drawable;
                                    ml7Var.w = null;
                                    ml7Var.z();
                                    float f = ml7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            ml7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        ml7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            d48Var4.a(ml7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new rv6((Object) d48Var4, z3, (Object) ml7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new oq7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) y38Var2.d).length() == 4) {
                                d48Var4.n(z);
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
        frameLayout.addView(view, sye.a(-1.0f, 1.0f / ol.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        euVar.addView(frameLayout2, sye.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, sye.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, sye.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ol.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = np8.l(frameLayout3, textView2, sye.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, sye.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            a48 a48Var = new a48(context);
            d5f.b(a48Var, 0.15f, 1.5f);
            a48Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                a48Var.setBackground(f(a48Var));
                int M = ol.M(30.0f);
                a48Var.setForeground(wtb.i0(M, M, M, M, 0, 654311423, 654311423));
                a48Var.setImage(R.drawable.filled_clear);
                a48Var.setOnLongClickListener(new lt(this, (byte) 7));
                a48Var.setContentDescription(of6.M0(2131754916, null));
                a48Var.setNextFocusForwardId(R.id.passcode_btn_0);
                a48Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
            } else if (i2 == 10) {
                this.n = a48Var;
                a48Var.setBackground(f(a48Var));
                int M2 = ol.M(30.0f);
                a48Var.setForeground(wtb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                a48Var.setContentDescription(of6.M0(2131754877, null));
                a48Var.setImage(R.drawable.fingerprint);
                a48Var.setNextFocusForwardId(R.id.passcode_btn_1);
                a48Var.setAccessibilityTraversalBefore(R.id.passcode_btn_1);
            } else {
                a48Var.setBackground(f(a48Var));
                int M3 = ol.M(30.0f);
                a48Var.setForeground(wtb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                a48Var.setContentDescription(i2 + "");
                a48Var.setNum(i2);
                if (i2 == 0) {
                    a48Var.setNextFocusForwardId(R.id.passcode_btn_backspace);
                    a48Var.setAccessibilityTraversalBefore(R.id.passcode_btn_backspace);
                } else if (i2 != 9) {
                    int i3 = iArr[i2 + 1];
                    a48Var.setNextFocusForwardId(i3);
                    a48Var.setAccessibilityTraversalBefore(i3);
                } else if (g()) {
                    a48Var.setNextFocusForwardId(R.id.passcode_btn_fingerprint);
                    a48Var.setAccessibilityTraversalBefore(R.id.passcode_btn_fingerprint);
                } else {
                    a48Var.setNextFocusForwardId(R.id.passcode_btn_0);
                    a48Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
                }
            }
            a48Var.setId(iArr[i2]);
            final byte b2 = 2;
            a48Var.setOnClickListener(new View.OnClickListener(this) { // from class: t38
                public final /* synthetic */ d48 b;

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
                    d48 d48Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b22 = b2;
                    d48 d48Var2 = this.b;
                    switch (b22) {
                        case 0:
                            d48Var2.n(false);
                            break;
                        case 1:
                            d48Var2.b();
                            break;
                        default:
                            LinkedList linkedList4 = d48Var2.W;
                            LinkedList linkedList5 = d48Var2.V;
                            y38 y38Var2 = d48Var2.s;
                            if (d48Var2.g0 && !d48Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        y38Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        d48Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) y38Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) y38Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) y38Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            d48Var = d48Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                y38Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                ue4.g(e, true);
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
                                                d48 d48Var3 = d48Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property5, y38Var2.c(i4)));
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
                                                    fArr5[0] = y38Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                d48Var2 = d48Var3;
                                            }
                                            d48Var = d48Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, y38Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, y38Var2.c(i5)));
                                            }
                                            dg0 dg0Var = (dg0) y38Var2.f;
                                            if (dg0Var != null) {
                                                ol.r(dg0Var);
                                                y38Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) y38Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            y38Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) y38Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) y38Var2.e).addListener(new x38(y38Var2, (byte) 1));
                                            ((AnimatorSet) y38Var2.e).start();
                                            ((d48) y38Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        d48Var = d48Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                d48 d48Var4 = d48Var;
                                if (intValue != 11) {
                                    Drawable drawable = d48Var4.a;
                                    if (drawable instanceof ml7) {
                                        ml7 ml7Var = (ml7) drawable;
                                        ml7Var.w = null;
                                        ml7Var.z();
                                        float f = ml7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                ml7Var.y();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            ml7Var.x(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                d48Var4.a(ml7Var);
                                            } else {
                                                ?? r3 = linkedList2;
                                                r3.offer(new rv6((Object) d48Var4, z3, (Object) ml7Var, (byte) 6));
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
                                                Collections.sort(arrayList5, new oq7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (?? r32 = z; r32 < size2; r32++) {
                                                    r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) y38Var2.d).length() == 4) {
                                    d48Var4.n(z);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.f.add(a48Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), sye.e(60, 60, 51));
        }
        c();
    }

    public final void a(ml7 ml7Var) {
        mva mvaVar = this.U;
        if (mvaVar != null && mvaVar.f) {
            mvaVar.d();
        }
        on4 on4Var = new on4(0.0f);
        ml7Var.w = new zp6(on4Var, (byte) 29);
        ml7Var.z();
        mva mvaVar2 = new mva(on4Var);
        mvaVar2.m = cq1.j(100.0f, 300.0f, 1.0f);
        this.U = mvaVar2;
        mvaVar2.a(new v21(this, ml7Var, (byte) 4));
        this.U.b(new f20(ml7Var, (byte) 9));
        this.U.h();
    }

    public final void b() {
        Activity X;
        f48 f48Var;
        if (this.Q || (X = ol.X(getContext())) == null || this.n.getVisibility() != 0 || a.x) {
            return;
        }
        byte b = 1;
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            ArrayList arrayList = launchActivity.A0;
            if (!arrayList.isEmpty() || (f48Var = launchActivity.z0) == null) {
                if (z00.g(1, arrayList) != this) {
                    return;
                }
            } else if (this != f48Var.b) {
                return;
            }
        }
        try {
            if (new dk0(new ck0(getContext(), (byte) 0)).a(15) == 0 && dse.d() && !dse.a()) {
                rfd rfdVar = new rfd(LaunchActivity.H1, ds.g(getContext()), new pp0(this, b));
                gk0 gk0Var = new gk0();
                gk0Var.a = of6.M0(2131743491, null);
                gk0Var.c = of6.M0(2131743433, null);
                gk0Var.d = (byte) 15;
                rfdVar.F0(gk0Var.a(), null);
                o(false);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void c() {
        boolean g = g();
        int i = g ? 0 : 8;
        a48 a48Var = this.n;
        a48Var.setVisibility(i);
        if (lka.p == 1) {
            this.F.setVisibility(a48Var.getVisibility());
        }
        this.c.setText(of6.M0(lka.p == 1 ? 2131751073 : g ? 2131751074 : 2131751075, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > lka.s) {
            long j = lka.r - (elapsedRealtime - lka.s);
            lka.r = j;
            if (j < 0) {
                lka.r = 0L;
            }
        }
        lka.s = elapsedRealtime;
        lka.x();
        long j2 = lka.r;
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        y87 y87Var = this.d0;
        TextView textView = this.y;
        if (j2 <= 0) {
            ol.r(y87Var);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                frameLayout.setVisibility(0);
                o(true);
                if (lka.p == 1) {
                    ol.F3(editTextBoldCursor);
                    return;
                }
                return;
            }
            return;
        }
        int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
        if (max != this.e0) {
            textView.setText(of6.a0(null, null, 2131743676, of6.G(max, "Seconds", new Object[0])));
            this.e0 = max;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            frameLayout.setVisibility(4);
            o(false);
            ol.u1(editTextBoldCursor);
        }
        ol.r(y87Var);
        ol.e3(y87Var, 100L);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.Q1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && lka.v) {
                b();
                return;
            }
            return;
        }
        if (i != ds7.o0 || objArr[0] == this) {
            return;
        }
        setVisibility(8);
        j();
    }

    public final void e() {
        y38 y38Var = this.s;
        boolean z = y38Var == null || ((StringBuilder) y38Var.d).length() > 0;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            np8.t(frameLayout.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f), j63.h, 320L);
        }
    }

    public final c48 f(a48 a48Var) {
        lm0 lm0Var = new lm0(null);
        lm0Var.e = new qt7((byte) 19);
        if (Build.VERSION.SDK_INT < 29) {
            lm0Var.f(1308622847, 1308622847);
            lm0Var.e(452984831, 452984831);
            float O = ol.O(1.0f);
            float O2 = ol.O(0.6666667f);
            lm0Var.f = O;
            lm0Var.h = O2;
        }
        gm0 c = this.J.c(a48Var, lm0Var, true);
        c.s(ol.M(30.0f));
        return new c48(c);
    }

    public final boolean g() {
        if (ol.X(getContext()) != null && lka.B) {
            try {
                Context context = a.b;
                if (wk4.b(context) && wk4.a(context) && dse.d()) {
                    if (!dse.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                ue4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        m16 m16Var = this.f0;
        if (m16Var == null || !m16Var.c()) {
            return true;
        }
        ol.u1(this.r);
        return false;
    }

    public final void k() {
        ol.r(this.d0);
    }

    public final void l() {
        if (this.Q) {
            return;
        }
        d();
        if (this.y.getVisibility() != 0) {
            if (lka.p == 1) {
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ol.F3(editTextBoldCursor);
                }
                ol.e3(new r38(this, (byte) 0), 200L);
            }
            b();
        }
    }

    public final void m(boolean z, int i, int i2, nk5 nk5Var) {
        View currentFocus;
        boolean z2;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = ol.X(getContext());
        int i5 = lka.p;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            ol.u1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = wtb.r0() instanceof ml7;
        eu euVar = this.w;
        if (z3) {
            z2 = !wtb.I.o();
            this.a = wtb.r0();
            euVar.setBackgroundColor(-1090519040);
        } else {
            if (!wtb.V || "CJz3BZ6YGEYBAAAABboWp6SAv04".equals(wtb.I0()) || "qeZWES8rGVIEAAAARfWlK1lnfiI".equals(wtb.I0())) {
                if (!"d".equals(wtb.I0())) {
                    String I0 = wtb.I0();
                    if (!wtb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable r0 = wtb.r0();
                        this.a = r0;
                        if (r0 instanceof ve0) {
                            euVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            euVar.setBackgroundColor(-1090519040);
                        } else {
                            euVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                euVar.setBackgroundColor(-11436898);
            } else {
                qtb qtbVar = wtb.I.j0;
                ve0 ve0Var = (qtbVar == null || (i3 = qtbVar.d) == 0 || (i4 = qtbVar.e) == 0) ? null : new ve0(ve0.c(qtbVar.h), new int[]{i3, i4});
                this.a = ve0Var;
                if (ve0Var == null) {
                    this.a = wtb.r0();
                }
                if (this.a instanceof ve0) {
                    euVar.setBackgroundColor(570425344);
                } else {
                    euVar.setBackgroundColor(-1090519040);
                }
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof ml7) {
            ml7 ml7Var = (ml7) drawable;
            int[] iArr = ml7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = wtb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new ml7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (ml7Var.p == null || ml7Var.o >= 0) {
                euVar.setBackgroundColor(570425344);
            } else {
                euVar.setBackgroundColor(2130706432);
            }
            ((ml7) this.a).s(euVar);
        }
        this.x.setText(of6.M0(2131754217, null));
        int i7 = lka.p;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        y38 y38Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            y38Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(ds7.M1);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            y38Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        y38Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new w38(this, i, i2, nk5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            n79 n79Var = this.N;
            n79Var.setScaleX(1.0f);
            n79Var.setScaleY(1.0f);
            n79Var.i();
            n79Var.getAnimatedDrawable().J(38, false, false);
            if (nk5Var != null) {
                nk5Var.run();
            }
        }
        setOnTouchListener(new d12((byte) 15));
    }

    public final void n(boolean z) {
        if (this.Q || getVisibility() != 0) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.r;
        byte b = 1;
        if (!z) {
            if (lka.r > 0) {
                return;
            }
            int i = lka.p;
            y38 y38Var = this.s;
            String sb = i == 0 ? ((StringBuilder) y38Var.d).toString() : i == 1 ? editTextBoldCursor.getText().toString() : "";
            int length = sb.length();
            FrameLayout frameLayout = this.b;
            vx0 vx0Var = vx0.s;
            if (length == 0) {
                vx0Var.a();
                int i2 = -this.c0;
                this.c0 = i2;
                ol.B3(i2, frameLayout, null);
                return;
            }
            if (!lka.g(sb)) {
                lka.r();
                if (lka.r > 0) {
                    d();
                }
                editTextBoldCursor.setText("");
                y38Var.b(true);
                vx0Var.a();
                int i3 = -this.c0;
                this.c0 = i3;
                ol.B3(i3, frameLayout, null);
                Drawable drawable = this.a;
                if (drawable instanceof ml7) {
                    ml7 ml7Var = (ml7) drawable;
                    LinkedList linkedList = this.V;
                    linkedList.clear();
                    LinkedList linkedList2 = this.W;
                    linkedList2.clear();
                    mva mvaVar = this.U;
                    if (mvaVar == null || !mvaVar.f) {
                        ml7Var.o(true);
                        return;
                    } else {
                        linkedList.offer(new kl7(ml7Var, (byte) 2));
                        linkedList2.offer(Boolean.FALSE);
                        return;
                    }
                }
                return;
            }
        }
        this.Q = true;
        k();
        lka.t = 0;
        editTextBoldCursor.clearFocus();
        ol.u1(editTextBoldCursor);
        if (dse.d() && dse.a()) {
            try {
                dse.c().deleteEntry("tmessages_passcode");
            } catch (KeyStoreException e) {
                ue4.g(e, true);
            }
            dse.c = null;
            dse.b(false);
        }
        lka.v = false;
        lka.x();
        ds7.e().k(ds7.n0, new Object[0]);
        setOnTouchListener(null);
        b48 b48Var = this.P;
        if (b48Var != null) {
            b48Var.a(this);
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
        n79 n79Var = this.N;
        n79Var.getAnimatedDrawable().L(71);
        n79Var.getAnimatedDrawable().J(37, false, false);
        n79Var.d();
        ol.d3(new r38(this, b));
    }

    public final void o(boolean z) {
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g0 = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new s38(this, (byte) 1));
        this.h0.addListener(new zh4((byte) 19, this, z));
        this.h0.setInterpolator(j63.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.Q1);
        ds7.e().b(this, ds7.o0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new m16((View) getParent(), false, new km7(this, (byte) 9));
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
        ds7.e().n(this, ds7.Q1);
        ds7.e().n(this, ds7.o0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View rootView = getRootView();
        int height = (rootView.getHeight() - ol.m) - ol.p1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (lka.p == 1 && (ol.P1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            int intValue = frameLayout.getTag() != null ? ((Integer) frameLayout.getTag()).intValue() : 0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((intValue + layoutParams.height) - (this.H / 2)) - ol.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean P1 = ol.P1();
        n79 n79Var = this.N;
        if (P1 || getContext().getResources().getConfiguration().orientation != 2) {
            int M = iArr[1] - ol.M(100.0f);
            this.M = M;
            n79Var.setTranslationY(M);
        } else {
            int M2 = iArr[1] - ol.M(100.0f);
            this.M = M2;
            n79Var.setTranslationY(M2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        int i4 = ol.q.y;
        int M = ol.M(28.0f);
        int M2 = ol.M(16.0f);
        int M3 = ol.M(60.0f);
        boolean z = !ol.P1() && getContext().getResources().getConfiguration().orientation == 2;
        View view = this.G;
        if (view != null) {
            view.setVisibility(lka.p == 1 ? 0 : 8);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        n79 n79Var = this.N;
        if (z) {
            if (lka.p == 0) {
                f2 = 29.0f;
                f3 = size / 2.0f;
            } else {
                f2 = 29.0f;
                f3 = size;
            }
            n79Var.setTranslationX((f3 / 2.0f) - ol.M(f2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.width = lka.p == 0 ? size / 2 : size;
            layoutParams.height = ol.M(180.0f);
            layoutParams.topMargin = np8.D(140.0f, i4, 2) + (lka.p == 0 ? ol.M(40.0f) : 0);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i4;
            int i5 = size / 2;
            layoutParams2.leftMargin = i5;
            layoutParams2.topMargin = ol.m;
            layoutParams2.width = i5;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + ol.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            n79Var.setTranslationX((size / 2.0f) - ol.M(29.0f));
            int i6 = ol.m;
            if (ol.P1()) {
                if (size > ol.M(498.0f)) {
                    i3 = np8.D(498.0f, size, 2);
                    size = ol.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i4 > ol.M(528.0f)) {
                    i6 = np8.D(528.0f, i4, 2);
                    i4 = ol.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams4.height = (i4 / 3) + (lka.p == 0 ? ol.M(40.0f) : 0);
            layoutParams4.width = size;
            layoutParams4.topMargin = i6;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i6));
            frameLayout2.setLayoutParams(layoutParams4);
            int i7 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + ol.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (ol.P1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i8 = i4 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (ol.P1()) {
                layoutParams6.topMargin = (i4 - i8) / 2;
            } else {
                layoutParams6.topMargin = i7;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        int M4 = ol.M(z ? 52.0f : f);
        int i9 = 0;
        while (i9 < 12) {
            int i10 = 10;
            if (i9 != 0) {
                i10 = i9 == 10 ? 11 : i9 == 11 ? 9 : i9 - 1;
            }
            FrameLayout frameLayout3 = (FrameLayout) this.f.get(i9);
            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) frameLayout3.getLayoutParams();
            layoutParams7.topMargin = ((M3 + M2) * (i10 / 3)) + M4;
            layoutParams7.leftMargin = (M3 + M) * (i10 % 3);
            frameLayout3.setLayoutParams(layoutParams7);
            i9++;
        }
        super.onMeasure(i, i2);
    }

    public void setDelegate(b48 b48Var) {
        this.P = b48Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
