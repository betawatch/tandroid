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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class k28 extends FrameLayout implements hq7 {
    public static final int[] j0 = {R.id.passcode_btn_0, R.id.passcode_btn_1, R.id.passcode_btn_2, R.id.passcode_btn_3, R.id.passcode_btn_4, R.id.passcode_btn_5, R.id.passcode_btn_6, R.id.passcode_btn_7, R.id.passcode_btn_8, R.id.passcode_btn_9, R.id.passcode_btn_backspace, R.id.passcode_btn_fingerprint};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final f15 I;
    public final ll0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final s59 N;
    public final Rect O;
    public i28 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public pta U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final wk7 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public vz5 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final h28 n;
    public final EditTextBoldCursor r;
    public final f28 s;
    public final st w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k28(Context context) {
        super(context);
        int i;
        String M0 = xd6.M0(2131743497, null);
        int i2 = 0;
        this.H = 0;
        f15 f15Var = new f15();
        this.I = f15Var;
        ll0 ll0Var = new ll0(f15Var, f15Var, f15Var);
        this.J = ll0Var;
        gc9 gc9Var = new gc9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        byte b = 5;
        this.d0 = new wk7(this, b);
        final byte b2 = 1;
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        st stVar = new st(this, context);
        this.w = stVar;
        stVar.setWillNotDraw(false);
        addView(stVar, rwe.c(-1.0f, -1));
        ll0Var.h = new xmc(stVar);
        ll0Var.i = stVar;
        ll0Var.g = gc9Var;
        s59 s59Var = new s59(context);
        this.N = s59Var;
        s59Var.f(R.raw.passcode_lock, 58, 58, null);
        s59Var.setAutoRepeat(false);
        addView(s59Var, rwe.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        stVar.addView(frameLayout, rwe.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(hl.o());
        textView.setAlpha(0.0f);
        TextView l = tn8.l(frameLayout, textView, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        stVar.addView(l, rwe.e(-2, -2, 17));
        f28 f28Var = new f28(this, context);
        this.s = f28Var;
        frameLayout.addView(f28Var, rwe.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(hl.M(32.0f));
        frameLayout.addView(editTextBoldCursor, rwe.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 17));
        editTextBoldCursor.addTextChangedListener(new xj6(this, b));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new w18((byte) 1));
        ImageView imageView = new ImageView(context);
        this.E = imageView;
        imageView.setImageResource(R.drawable.passcode_check);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView, rwe.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView.setContentDescription(xd6.M0(2131751311, null));
        final Object[] objArr = 0 == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: a28
            public final /* synthetic */ k28 b;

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
                k28 k28Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b3 = objArr;
                k28 k28Var2 = this.b;
                switch (b3) {
                    case 0:
                        k28Var2.n(false);
                        break;
                    case 1:
                        k28Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = k28Var2.W;
                        LinkedList linkedList5 = k28Var2.V;
                        f28 f28Var2 = k28Var2.s;
                        if (k28Var2.g0 && !k28Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    k28Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) f28Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) f28Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) f28Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            f28Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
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
                                            k28 k28Var3 = k28Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, f28Var2.c(i4)));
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
                                                fArr5[0] = f28Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            k28Var2 = k28Var3;
                                        }
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, f28Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, f28Var2.c(i5)));
                                        }
                                        gf0 gf0Var = (gf0) f28Var2.f;
                                        if (gf0Var != null) {
                                            hl.r(gf0Var);
                                            f28Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) f28Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        f28Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) f28Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) f28Var2.e).addListener(new e28(f28Var2, (byte) 1));
                                        ((AnimatorSet) f28Var2.e).start();
                                        ((k28) f28Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            k28 k28Var4 = k28Var;
                            if (intValue != 11) {
                                Drawable drawable = k28Var4.a;
                                if (drawable instanceof sj7) {
                                    sj7 sj7Var = (sj7) drawable;
                                    sj7Var.C = null;
                                    sj7Var.x();
                                    float f = sj7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            sj7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        sj7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            k28Var4.a(sj7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new bu6((Object) k28Var4, z3, (Object) sj7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new xo7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) f28Var2.d).length() == 4) {
                                k28Var4.n(z);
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
        frameLayout.addView(imageView2, rwe.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView2.setContentDescription(xd6.M0(2131754877, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: a28
            public final /* synthetic */ k28 b;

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
                k28 k28Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b3 = b2;
                k28 k28Var2 = this.b;
                switch (b3) {
                    case 0:
                        k28Var2.n(false);
                        break;
                    case 1:
                        k28Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = k28Var2.W;
                        LinkedList linkedList5 = k28Var2.V;
                        f28 f28Var2 = k28Var2.s;
                        if (k28Var2.g0 && !k28Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    f28Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    k28Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) f28Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) f28Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) f28Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            f28Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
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
                                            k28 k28Var3 = k28Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, f28Var2.c(i4)));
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
                                                fArr5[0] = f28Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            k28Var2 = k28Var3;
                                        }
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, f28Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, f28Var2.c(i5)));
                                        }
                                        gf0 gf0Var = (gf0) f28Var2.f;
                                        if (gf0Var != null) {
                                            hl.r(gf0Var);
                                            f28Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) f28Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        f28Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) f28Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) f28Var2.e).addListener(new e28(f28Var2, (byte) 1));
                                        ((AnimatorSet) f28Var2.e).start();
                                        ((k28) f28Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    k28Var = k28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            k28 k28Var4 = k28Var;
                            if (intValue != 11) {
                                Drawable drawable = k28Var4.a;
                                if (drawable instanceof sj7) {
                                    sj7 sj7Var = (sj7) drawable;
                                    sj7Var.C = null;
                                    sj7Var.x();
                                    float f = sj7Var.h;
                                    if (intValue == 10) {
                                        if (z2) {
                                            sj7Var.w();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        sj7Var.v(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            k28Var4.a(sj7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new bu6((Object) k28Var4, z3, (Object) sj7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new xo7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) f28Var2.d).length() == 4) {
                                k28Var4.n(z);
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
        frameLayout.addView(view, rwe.a(-1.0f, 1.0f / hl.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        stVar.addView(frameLayout2, rwe.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, rwe.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, rwe.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hl.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = tn8.l(frameLayout3, textView2, rwe.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, rwe.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            h28 h28Var = new h28(context);
            c3f.b(h28Var, 0.15f, 1.5f);
            h28Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                h28Var.setBackground(f(h28Var));
                int M = hl.M(30.0f);
                h28Var.setForeground(xrb.i0(M, M, M, M, 0, 654311423, 654311423));
                h28Var.setImage(R.drawable.filled_clear);
                h28Var.setOnLongClickListener(new ys(this, (byte) 7));
                h28Var.setContentDescription(xd6.M0(2131754916, null));
                h28Var.setNextFocusForwardId(R.id.passcode_btn_0);
                h28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
            } else if (i2 == 10) {
                this.n = h28Var;
                h28Var.setBackground(f(h28Var));
                int M2 = hl.M(30.0f);
                h28Var.setForeground(xrb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                h28Var.setContentDescription(xd6.M0(2131754877, null));
                h28Var.setImage(R.drawable.fingerprint);
                h28Var.setNextFocusForwardId(R.id.passcode_btn_1);
                h28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_1);
            } else {
                h28Var.setBackground(f(h28Var));
                int M3 = hl.M(30.0f);
                h28Var.setForeground(xrb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                h28Var.setContentDescription(i2 + "");
                h28Var.setNum(i2);
                if (i2 == 0) {
                    h28Var.setNextFocusForwardId(R.id.passcode_btn_backspace);
                    h28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_backspace);
                } else if (i2 != 9) {
                    int i3 = iArr[i2 + 1];
                    h28Var.setNextFocusForwardId(i3);
                    h28Var.setAccessibilityTraversalBefore(i3);
                } else if (g()) {
                    h28Var.setNextFocusForwardId(R.id.passcode_btn_fingerprint);
                    h28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_fingerprint);
                } else {
                    h28Var.setNextFocusForwardId(R.id.passcode_btn_0);
                    h28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
                }
            }
            h28Var.setId(iArr[i2]);
            final byte b3 = 2;
            h28Var.setOnClickListener(new View.OnClickListener(this) { // from class: a28
                public final /* synthetic */ k28 b;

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
                    k28 k28Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b32 = b3;
                    k28 k28Var2 = this.b;
                    switch (b32) {
                        case 0:
                            k28Var2.n(false);
                            break;
                        case 1:
                            k28Var2.b();
                            break;
                        default:
                            LinkedList linkedList4 = k28Var2.W;
                            LinkedList linkedList5 = k28Var2.V;
                            f28 f28Var2 = k28Var2.s;
                            if (k28Var2.g0 && !k28Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        f28Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        k28Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) f28Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) f28Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) f28Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            k28Var = k28Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                f28Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                ed4.g(e, true);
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
                                                k28 k28Var3 = k28Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property5, f28Var2.c(i4)));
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
                                                    fArr5[0] = f28Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                k28Var2 = k28Var3;
                                            }
                                            k28Var = k28Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, f28Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, f28Var2.c(i5)));
                                            }
                                            gf0 gf0Var = (gf0) f28Var2.f;
                                            if (gf0Var != null) {
                                                hl.r(gf0Var);
                                                f28Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) f28Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            f28Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) f28Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) f28Var2.e).addListener(new e28(f28Var2, (byte) 1));
                                            ((AnimatorSet) f28Var2.e).start();
                                            ((k28) f28Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        k28Var = k28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                k28 k28Var4 = k28Var;
                                if (intValue != 11) {
                                    Drawable drawable = k28Var4.a;
                                    if (drawable instanceof sj7) {
                                        sj7 sj7Var = (sj7) drawable;
                                        sj7Var.C = null;
                                        sj7Var.x();
                                        float f = sj7Var.h;
                                        if (intValue == 10) {
                                            if (z2) {
                                                sj7Var.w();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            sj7Var.v(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                k28Var4.a(sj7Var);
                                            } else {
                                                ?? r3 = linkedList2;
                                                r3.offer(new bu6((Object) k28Var4, z3, (Object) sj7Var, (byte) 6));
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
                                                Collections.sort(arrayList5, new xo7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (?? r32 = z; r32 < size2; r32++) {
                                                    r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) f28Var2.d).length() == 4) {
                                    k28Var4.n(z);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.f.add(h28Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), rwe.e(60, 60, 51));
        }
        c();
    }

    public final void a(sj7 sj7Var) {
        pta ptaVar = this.U;
        if (ptaVar != null && ptaVar.f) {
            ptaVar.d();
        }
        yl4 yl4Var = new yl4(0.0f);
        sj7Var.C = new fp6(yl4Var, (byte) 29);
        sj7Var.x();
        pta ptaVar2 = new pta(yl4Var);
        ptaVar2.m = dp1.j(100.0f, 300.0f, 1.0f);
        this.U = ptaVar2;
        ptaVar2.a(new y11(this, sj7Var, (byte) 5));
        this.U.b(new h10(sj7Var, (byte) 10));
        this.U.h();
    }

    public final void b() {
        Activity X;
        m28 m28Var;
        if (this.Q || (X = hl.X(getContext())) == null || this.n.getVisibility() != 0 || a.x) {
            return;
        }
        byte b = 1;
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            ArrayList arrayList = launchActivity.A0;
            if (!arrayList.isEmpty() || (m28Var = launchActivity.z0) == null) {
                if (b00.g(1, arrayList) != this) {
                    return;
                }
            } else if (this != m28Var.b) {
                return;
            }
        }
        try {
            if (new fj0(new ej0(getContext(), (byte) 0)).a(15) == 0 && aqe.d() && !aqe.a()) {
                pdd pddVar = new pdd(LaunchActivity.H1, rr.g(getContext()), new so0(this, b));
                ij0 ij0Var = new ij0();
                ij0Var.a = xd6.M0(2131743497, null);
                ij0Var.c = xd6.M0(2131743439, null);
                ij0Var.d = (byte) 15;
                pddVar.o(ij0Var.a(), null);
                o(false);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void c() {
        boolean g = g();
        int i = g ? 0 : 8;
        h28 h28Var = this.n;
        h28Var.setVisibility(i);
        if (qia.q == 1) {
            this.F.setVisibility(h28Var.getVisibility());
        }
        this.c.setText(xd6.M0(qia.q == 1 ? 2131751073 : g ? 2131751074 : 2131751075, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > qia.t) {
            long j = qia.s - (elapsedRealtime - qia.t);
            qia.s = j;
            if (j < 0) {
                qia.s = 0L;
            }
        }
        qia.t = elapsedRealtime;
        qia.x();
        long j2 = qia.s;
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        wk7 wk7Var = this.d0;
        TextView textView = this.y;
        if (j2 <= 0) {
            hl.r(wk7Var);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                frameLayout.setVisibility(0);
                o(true);
                if (qia.q == 1) {
                    hl.F3(editTextBoldCursor);
                    return;
                }
                return;
            }
            return;
        }
        int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
        if (max != this.e0) {
            textView.setText(xd6.a0(null, null, 2131743682, xd6.G(max, "Seconds", new Object[0])));
            this.e0 = max;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            frameLayout.setVisibility(4);
            o(false);
            hl.u1(editTextBoldCursor);
        }
        hl.r(wk7Var);
        hl.e3(wk7Var, 100L);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.Q1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && qia.w) {
                b();
                return;
            }
            return;
        }
        if (i != lq7.o0 || objArr[0] == this) {
            return;
        }
        setVisibility(8);
        j();
    }

    public final void e() {
        f28 f28Var = this.s;
        boolean z = f28Var == null || ((StringBuilder) f28Var.d).length() > 0;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            tn8.t(frameLayout.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f), v43.h, 320L);
        }
    }

    public final j28 f(h28 h28Var) {
        ol0 ol0Var = new ol0(null);
        ol0Var.e = new xr7((byte) 20);
        if (Build.VERSION.SDK_INT < 29) {
            ol0Var.f(1308622847, 1308622847);
            ol0Var.e(452984831, 452984831);
            float O = hl.O(1.0f);
            float O2 = hl.O(0.6666667f);
            ol0Var.f = O;
            ol0Var.h = O2;
        }
        jl0 c = this.J.c(h28Var, ol0Var, true);
        c.s(hl.M(30.0f));
        return new j28(c);
    }

    public final boolean g() {
        if (hl.X(getContext()) != null && qia.C) {
            try {
                Context context = a.b;
                if (hj4.b(context) && hj4.a(context) && aqe.d()) {
                    if (!aqe.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                ed4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        vz5 vz5Var = this.f0;
        if (vz5Var == null || !vz5Var.c()) {
            return true;
        }
        hl.u1(this.r);
        return false;
    }

    public final void k() {
        hl.r(this.d0);
    }

    public final void l() {
        if (this.Q) {
            return;
        }
        d();
        if (this.y.getVisibility() != 0) {
            if (qia.q == 1) {
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    hl.F3(editTextBoldCursor);
                }
                hl.e3(new y18(this, (byte) 0), 200L);
            }
            b();
        }
    }

    public final void m(boolean z, int i, int i2, qi5 qi5Var) {
        View currentFocus;
        boolean z2;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = hl.X(getContext());
        int i5 = qia.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            hl.u1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = xrb.r0() instanceof sj7;
        st stVar = this.w;
        if (z3) {
            z2 = !xrb.I.o();
            this.a = xrb.r0();
            stVar.setBackgroundColor(-1090519040);
        } else {
            if (!xrb.V || "CJz3BZ6YGEYBAAAABboWp6SAv04".equals(xrb.I0()) || "qeZWES8rGVIEAAAARfWlK1lnfiI".equals(xrb.I0())) {
                if (!"d".equals(xrb.I0())) {
                    String I0 = xrb.I0();
                    if (!xrb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable r0 = xrb.r0();
                        this.a = r0;
                        if (r0 instanceof yd0) {
                            stVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            stVar.setBackgroundColor(-1090519040);
                        } else {
                            stVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                stVar.setBackgroundColor(-11436898);
            } else {
                srb srbVar = xrb.I.j0;
                yd0 yd0Var = (srbVar == null || (i3 = srbVar.d) == 0 || (i4 = srbVar.e) == 0) ? null : new yd0(yd0.c(srbVar.h), new int[]{i3, i4});
                this.a = yd0Var;
                if (yd0Var == null) {
                    this.a = xrb.r0();
                }
                if (this.a instanceof yd0) {
                    stVar.setBackgroundColor(570425344);
                } else {
                    stVar.setBackgroundColor(-1090519040);
                }
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof sj7) {
            sj7 sj7Var = (sj7) drawable;
            int[] iArr = sj7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = xrb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new sj7(iArr[0], iArr[1], iArr[2], iArr[3], false, false);
            if (sj7Var.u == null || sj7Var.q >= 0) {
                stVar.setBackgroundColor(570425344);
            } else {
                stVar.setBackgroundColor(2130706432);
            }
            ((sj7) this.a).p(stVar);
        }
        this.x.setText(xd6.M0(2131754217, null));
        int i7 = qia.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        f28 f28Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            f28Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(lq7.M1);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            f28Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        f28Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new d28(this, i, i2, qi5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            s59 s59Var = this.N;
            s59Var.setScaleX(1.0f);
            s59Var.setScaleY(1.0f);
            s59Var.i();
            s59Var.getAnimatedDrawable().I(38, false, false);
            if (qi5Var != null) {
                qi5Var.run();
            }
        }
        setOnTouchListener(new e02((byte) 15));
    }

    public final void n(boolean z) {
        if (this.Q || getVisibility() != 0) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.r;
        byte b = 1;
        if (!z) {
            if (qia.s > 0) {
                return;
            }
            int i = qia.q;
            f28 f28Var = this.s;
            String sb = i == 0 ? ((StringBuilder) f28Var.d).toString() : i == 1 ? editTextBoldCursor.getText().toString() : "";
            int length = sb.length();
            FrameLayout frameLayout = this.b;
            yw0 yw0Var = yw0.s;
            if (length == 0) {
                yw0Var.a();
                int i2 = -this.c0;
                this.c0 = i2;
                hl.B3(i2, frameLayout, null);
                return;
            }
            if (!qia.g(sb)) {
                qia.r();
                if (qia.s > 0) {
                    d();
                }
                editTextBoldCursor.setText("");
                f28Var.b(true);
                yw0Var.a();
                int i3 = -this.c0;
                this.c0 = i3;
                hl.B3(i3, frameLayout, null);
                Drawable drawable = this.a;
                if (drawable instanceof sj7) {
                    sj7 sj7Var = (sj7) drawable;
                    LinkedList linkedList = this.V;
                    linkedList.clear();
                    LinkedList linkedList2 = this.W;
                    linkedList2.clear();
                    pta ptaVar = this.U;
                    if (ptaVar == null || !ptaVar.f) {
                        sj7Var.m(true);
                        return;
                    } else {
                        linkedList.offer(new rj7(sj7Var, (byte) 1));
                        linkedList2.offer(Boolean.FALSE);
                        return;
                    }
                }
                return;
            }
        }
        this.Q = true;
        k();
        qia.u = 0;
        editTextBoldCursor.clearFocus();
        hl.u1(editTextBoldCursor);
        if (aqe.d() && aqe.a()) {
            try {
                aqe.c().deleteEntry("tmessages_passcode");
            } catch (KeyStoreException e) {
                ed4.g(e, true);
            }
            aqe.c = null;
            aqe.b(false);
        }
        qia.w = false;
        qia.x();
        lq7.e().k(lq7.n0, new Object[0]);
        setOnTouchListener(null);
        i28 i28Var = this.P;
        if (i28Var != null) {
            i28Var.j(this);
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
        s59 s59Var = this.N;
        s59Var.getAnimatedDrawable().K(71);
        s59Var.getAnimatedDrawable().I(37, false, false);
        s59Var.d();
        hl.d3(new y18(this, b));
    }

    public final void o(boolean z) {
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g0 = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new z18(this, (byte) 1));
        this.h0.addListener(new jg4((byte) 19, this, z));
        this.h0.setInterpolator(v43.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.Q1);
        lq7.e().b(this, lq7.o0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new vz5((View) getParent(), false, new uk7(this, (byte) 9));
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
        lq7.e().n(this, lq7.Q1);
        lq7.e().n(this, lq7.o0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View rootView = getRootView();
        int height = (rootView.getHeight() - hl.m) - hl.p1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (qia.q == 1 && (hl.P1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            int intValue = frameLayout.getTag() != null ? ((Integer) frameLayout.getTag()).intValue() : 0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((intValue + layoutParams.height) - (this.H / 2)) - hl.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean P1 = hl.P1();
        s59 s59Var = this.N;
        if (P1 || getContext().getResources().getConfiguration().orientation != 2) {
            int M = iArr[1] - hl.M(100.0f);
            this.M = M;
            s59Var.setTranslationY(M);
        } else {
            int M2 = iArr[1] - hl.M(100.0f);
            this.M = M2;
            s59Var.setTranslationY(M2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        int i4 = hl.q.y;
        int M = hl.M(28.0f);
        int M2 = hl.M(16.0f);
        int M3 = hl.M(60.0f);
        boolean z = !hl.P1() && getContext().getResources().getConfiguration().orientation == 2;
        View view = this.G;
        if (view != null) {
            view.setVisibility(qia.q == 1 ? 0 : 8);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        s59 s59Var = this.N;
        if (z) {
            if (qia.q == 0) {
                f2 = 29.0f;
                f3 = size / 2.0f;
            } else {
                f2 = 29.0f;
                f3 = size;
            }
            s59Var.setTranslationX((f3 / 2.0f) - hl.M(f2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.width = qia.q == 0 ? size / 2 : size;
            layoutParams.height = hl.M(180.0f);
            layoutParams.topMargin = tn8.D(140.0f, i4, 2) + (qia.q == 0 ? hl.M(40.0f) : 0);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i4;
            int i5 = size / 2;
            layoutParams2.leftMargin = i5;
            layoutParams2.topMargin = hl.m;
            layoutParams2.width = i5;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + hl.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            s59Var.setTranslationX((size / 2.0f) - hl.M(29.0f));
            int i6 = hl.m;
            if (hl.P1()) {
                if (size > hl.M(498.0f)) {
                    i3 = tn8.D(498.0f, size, 2);
                    size = hl.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i4 > hl.M(528.0f)) {
                    i6 = tn8.D(528.0f, i4, 2);
                    i4 = hl.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams4.height = (i4 / 3) + (qia.q == 0 ? hl.M(40.0f) : 0);
            layoutParams4.width = size;
            layoutParams4.topMargin = i6;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i6));
            frameLayout2.setLayoutParams(layoutParams4);
            int i7 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + hl.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (hl.P1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i8 = i4 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (hl.P1()) {
                layoutParams6.topMargin = (i4 - i8) / 2;
            } else {
                layoutParams6.topMargin = i7;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        int M4 = hl.M(z ? 52.0f : f);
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

    public void setDelegate(i28 i28Var) {
        this.P = i28Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
