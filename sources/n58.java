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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class n58 extends FrameLayout implements nt7 {
    public static final int[] j0 = {R.id.passcode_btn_0, R.id.passcode_btn_1, R.id.passcode_btn_2, R.id.passcode_btn_3, R.id.passcode_btn_4, R.id.passcode_btn_5, R.id.passcode_btn_6, R.id.passcode_btn_7, R.id.passcode_btn_8, R.id.passcode_btn_9, R.id.passcode_btn_backspace, R.id.passcode_btn_fingerprint};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final g35 I;
    public final jm0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final x89 N;
    public final Rect O;
    public l58 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public axa U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final k97 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public x16 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final k58 n;
    public final EditTextBoldCursor r;
    public final i58 s;
    public final fu w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public n58(Context context) {
        super(context);
        int i;
        String M0 = ag6.M0(2131743446, null);
        int i2 = 0;
        this.H = 0;
        g35 g35Var = new g35();
        this.I = g35Var;
        jm0 jm0Var = new jm0(g35Var, g35Var, g35Var);
        this.J = jm0Var;
        gf9 gf9Var = new gf9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new k97(this, (byte) 7);
        final byte b = 1;
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        fu fuVar = new fu(this, context);
        this.w = fuVar;
        fuVar.setWillNotDraw(false);
        addView(fuVar, j0f.c(-1.0f, -1));
        jm0Var.h = new pqc(fuVar);
        jm0Var.i = fuVar;
        jm0Var.g = gf9Var;
        x89 x89Var = new x89(context);
        this.N = x89Var;
        x89Var.f(R.raw.passcode_lock, 58, 58, null);
        x89Var.setAutoRepeat(false);
        addView(x89Var, j0f.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        fuVar.addView(frameLayout, j0f.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(pl.o());
        textView.setAlpha(0.0f);
        TextView l = xq8.l(frameLayout, textView, j0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        fuVar.addView(l, j0f.e(-2, -2, 17));
        i58 i58Var = new i58(this, context);
        this.s = i58Var;
        frameLayout.addView(i58Var, j0f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(pl.M(32.0f));
        frameLayout.addView(editTextBoldCursor, j0f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 16));
        editTextBoldCursor.addTextChangedListener(new am6(this, (byte) 5));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new y48((byte) 1));
        ImageView imageView = new ImageView(context);
        this.E = imageView;
        imageView.setImageResource(R.drawable.passcode_check);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView, j0f.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView.setContentDescription(ag6.M0(2131751311, null));
        final Object[] objArr = 0 == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: c58
            public final /* synthetic */ n58 b;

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
                n58 n58Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b2 = objArr;
                n58 n58Var2 = this.b;
                switch (b2) {
                    case 0:
                        n58Var2.n(false);
                        break;
                    case 1:
                        n58Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = n58Var2.W;
                        LinkedList linkedList5 = n58Var2.V;
                        i58 i58Var2 = n58Var2.s;
                        if (n58Var2.g0 && !n58Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    n58Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) i58Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) i58Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) i58Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            i58Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ef4.g(e, true);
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
                                            n58 n58Var3 = n58Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, i58Var2.c(i4)));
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
                                                fArr5[0] = i58Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            n58Var2 = n58Var3;
                                        }
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, i58Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, i58Var2.c(i5)));
                                        }
                                        eg0 eg0Var = (eg0) i58Var2.f;
                                        if (eg0Var != null) {
                                            pl.r(eg0Var);
                                            i58Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) i58Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        i58Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) i58Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) i58Var2.e).addListener(new h58(i58Var2, (byte) 1));
                                        ((AnimatorSet) i58Var2.e).start();
                                        ((n58) i58Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            n58 n58Var4 = n58Var;
                            if (intValue != 11) {
                                Drawable drawable = n58Var4.a;
                                if (drawable instanceof yl7) {
                                    yl7 yl7Var = (yl7) drawable;
                                    yl7Var.A = null;
                                    yl7Var.z();
                                    float f = yl7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            yl7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        yl7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            n58Var4.a(yl7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new dw6((Object) n58Var4, z3, (Object) yl7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new cr7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) i58Var2.d).length() == 4) {
                                n58Var4.n(z);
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
        frameLayout.addView(imageView2, j0f.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView2.setContentDescription(ag6.M0(2131754877, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: c58
            public final /* synthetic */ n58 b;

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
                n58 n58Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b2 = b;
                n58 n58Var2 = this.b;
                switch (b2) {
                    case 0:
                        n58Var2.n(false);
                        break;
                    case 1:
                        n58Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = n58Var2.W;
                        LinkedList linkedList5 = n58Var2.V;
                        i58 i58Var2 = n58Var2.s;
                        if (n58Var2.g0 && !n58Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    i58Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    n58Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) i58Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) i58Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) i58Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            i58Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            ef4.g(e, true);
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
                                            n58 n58Var3 = n58Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, i58Var2.c(i4)));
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
                                                fArr5[0] = i58Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            n58Var2 = n58Var3;
                                        }
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, i58Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, i58Var2.c(i5)));
                                        }
                                        eg0 eg0Var = (eg0) i58Var2.f;
                                        if (eg0Var != null) {
                                            pl.r(eg0Var);
                                            i58Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) i58Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        i58Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) i58Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) i58Var2.e).addListener(new h58(i58Var2, (byte) 1));
                                        ((AnimatorSet) i58Var2.e).start();
                                        ((n58) i58Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    n58Var = n58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            n58 n58Var4 = n58Var;
                            if (intValue != 11) {
                                Drawable drawable = n58Var4.a;
                                if (drawable instanceof yl7) {
                                    yl7 yl7Var = (yl7) drawable;
                                    yl7Var.A = null;
                                    yl7Var.z();
                                    float f = yl7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            yl7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        yl7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            n58Var4.a(yl7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new dw6((Object) n58Var4, z3, (Object) yl7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new cr7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) i58Var2.d).length() == 4) {
                                n58Var4.n(z);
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
        frameLayout.addView(view, j0f.a(-1.0f, 1.0f / pl.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        fuVar.addView(frameLayout2, j0f.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, j0f.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, j0f.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pl.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = xq8.l(frameLayout3, textView2, j0f.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, j0f.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            k58 k58Var = new k58(context);
            x6f.b(k58Var, 0.15f, 1.5f);
            k58Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                k58Var.setBackground(f(k58Var));
                int M = pl.M(30.0f);
                k58Var.setForeground(lvb.i0(M, M, M, M, 0, 654311423, 654311423));
                k58Var.setImage(R.drawable.filled_clear);
                k58Var.setOnLongClickListener(new mt(this, (byte) 7));
                k58Var.setContentDescription(ag6.M0(2131754916, null));
                k58Var.setNextFocusForwardId(R.id.passcode_btn_0);
                k58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
            } else if (i2 == 10) {
                this.n = k58Var;
                k58Var.setBackground(f(k58Var));
                int M2 = pl.M(30.0f);
                k58Var.setForeground(lvb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                k58Var.setContentDescription(ag6.M0(2131754877, null));
                k58Var.setImage(R.drawable.fingerprint);
                k58Var.setNextFocusForwardId(R.id.passcode_btn_1);
                k58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_1);
            } else {
                k58Var.setBackground(f(k58Var));
                int M3 = pl.M(30.0f);
                k58Var.setForeground(lvb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                k58Var.setContentDescription(i2 + "");
                k58Var.setNum(i2);
                if (i2 == 0) {
                    k58Var.setNextFocusForwardId(R.id.passcode_btn_backspace);
                    k58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_backspace);
                } else if (i2 != 9) {
                    int i3 = iArr[i2 + 1];
                    k58Var.setNextFocusForwardId(i3);
                    k58Var.setAccessibilityTraversalBefore(i3);
                } else if (g()) {
                    k58Var.setNextFocusForwardId(R.id.passcode_btn_fingerprint);
                    k58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_fingerprint);
                } else {
                    k58Var.setNextFocusForwardId(R.id.passcode_btn_0);
                    k58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
                }
            }
            k58Var.setId(iArr[i2]);
            final byte b2 = 2;
            k58Var.setOnClickListener(new View.OnClickListener(this) { // from class: c58
                public final /* synthetic */ n58 b;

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
                    n58 n58Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b22 = b2;
                    n58 n58Var2 = this.b;
                    switch (b22) {
                        case 0:
                            n58Var2.n(false);
                            break;
                        case 1:
                            n58Var2.b();
                            break;
                        default:
                            LinkedList linkedList4 = n58Var2.W;
                            LinkedList linkedList5 = n58Var2.V;
                            i58 i58Var2 = n58Var2.s;
                            if (n58Var2.g0 && !n58Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        i58Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        n58Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) i58Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) i58Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) i58Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            n58Var = n58Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                i58Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                ef4.g(e, true);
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
                                                n58 n58Var3 = n58Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property5, i58Var2.c(i4)));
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
                                                    fArr5[0] = i58Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                n58Var2 = n58Var3;
                                            }
                                            n58Var = n58Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, i58Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, i58Var2.c(i5)));
                                            }
                                            eg0 eg0Var = (eg0) i58Var2.f;
                                            if (eg0Var != null) {
                                                pl.r(eg0Var);
                                                i58Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) i58Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            i58Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) i58Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) i58Var2.e).addListener(new h58(i58Var2, (byte) 1));
                                            ((AnimatorSet) i58Var2.e).start();
                                            ((n58) i58Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        n58Var = n58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                n58 n58Var4 = n58Var;
                                if (intValue != 11) {
                                    Drawable drawable = n58Var4.a;
                                    if (drawable instanceof yl7) {
                                        yl7 yl7Var = (yl7) drawable;
                                        yl7Var.A = null;
                                        yl7Var.z();
                                        float f = yl7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                yl7Var.y();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            yl7Var.x(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                n58Var4.a(yl7Var);
                                            } else {
                                                ?? r3 = linkedList2;
                                                r3.offer(new dw6((Object) n58Var4, z3, (Object) yl7Var, (byte) 6));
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
                                                Collections.sort(arrayList5, new cr7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (?? r32 = z; r32 < size2; r32++) {
                                                    r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) i58Var2.d).length() == 4) {
                                    n58Var4.n(z);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.f.add(k58Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), j0f.e(60, 60, 51));
        }
        c();
    }

    public final void a(yl7 yl7Var) {
        axa axaVar = this.U;
        if (axaVar != null && axaVar.f) {
            axaVar.d();
        }
        zn4 zn4Var = new zn4(0.0f);
        yl7Var.A = new mq6(zn4Var, (byte) 29);
        yl7Var.z();
        axa axaVar2 = new axa(zn4Var);
        axaVar2.m = cq1.k(100.0f, 300.0f, 1.0f);
        this.U = axaVar2;
        axaVar2.a(new w21(this, yl7Var, (byte) 4));
        this.U.b(new g20(yl7Var, (byte) 9));
        this.U.h();
    }

    public final void b() {
        Activity X;
        p58 p58Var;
        if (this.Q || (X = pl.X(getContext())) == null || this.n.getVisibility() != 0 || a.x) {
            return;
        }
        byte b = 1;
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            ArrayList arrayList = launchActivity.A0;
            if (!arrayList.isEmpty() || (p58Var = launchActivity.z0) == null) {
                if (a10.g(1, arrayList) != this) {
                    return;
                }
            } else if (this != p58Var.b) {
                return;
            }
        }
        try {
            if (new ek0(new dk0(getContext(), (byte) 0)).a(15) == 0 && tte.d() && !tte.a()) {
                ghd ghdVar = new ghd(LaunchActivity.H1, es.g(getContext()), new qp0(this, b));
                hk0 hk0Var = new hk0();
                hk0Var.a = ag6.M0(2131743446, null);
                hk0Var.c = ag6.M0(2131743388, null);
                hk0Var.d = (byte) 15;
                ghdVar.F0(hk0Var.a(), null);
                o(false);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void c() {
        boolean g = g();
        int i = g ? 0 : 8;
        k58 k58Var = this.n;
        k58Var.setVisibility(i);
        if (tla.p == 1) {
            this.F.setVisibility(k58Var.getVisibility());
        }
        this.c.setText(ag6.M0(tla.p == 1 ? 2131751073 : g ? 2131751074 : 2131751075, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > tla.s) {
            long j = tla.r - (elapsedRealtime - tla.s);
            tla.r = j;
            if (j < 0) {
                tla.r = 0L;
            }
        }
        tla.s = elapsedRealtime;
        tla.x();
        long j2 = tla.r;
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        k97 k97Var = this.d0;
        TextView textView = this.y;
        if (j2 <= 0) {
            pl.r(k97Var);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                frameLayout.setVisibility(0);
                o(true);
                if (tla.p == 1) {
                    pl.G3(editTextBoldCursor);
                    return;
                }
                return;
            }
            return;
        }
        int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
        if (max != this.e0) {
            textView.setText(ag6.a0(null, null, 2131743631, ag6.G(max, "Seconds", new Object[0])));
            this.e0 = max;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            frameLayout.setVisibility(4);
            o(false);
            pl.v1(editTextBoldCursor);
        }
        pl.r(k97Var);
        pl.f3(k97Var, 100L);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && tla.v) {
                b();
                return;
            }
            return;
        }
        if (i != rt7.q0 || objArr[0] == this) {
            return;
        }
        setVisibility(8);
        j();
    }

    public final void e() {
        i58 i58Var = this.s;
        boolean z = i58Var == null || ((StringBuilder) i58Var.d).length() > 0;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            xq8.t(frameLayout.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f), j63.h, 320L);
        }
    }

    public final m58 f(k58 k58Var) {
        mm0 mm0Var = new mm0(null);
        mm0Var.e = new ms7((byte) 24);
        if (Build.VERSION.SDK_INT < 29) {
            mm0Var.f(1308622847, 1308622847);
            mm0Var.e(452984831, 452984831);
            float O = pl.O(1.0f);
            float O2 = pl.O(0.6666667f);
            mm0Var.f = O;
            mm0Var.h = O2;
        }
        hm0 c = this.J.c(k58Var, mm0Var, true);
        c.s(pl.M(30.0f));
        return new m58(c);
    }

    public final boolean g() {
        if (pl.X(getContext()) != null && tla.B) {
            try {
                Context context = a.b;
                if (hl4.b(context) && hl4.a(context) && tte.d()) {
                    if (!tte.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                ef4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        x16 x16Var = this.f0;
        if (x16Var == null || !x16Var.c()) {
            return true;
        }
        pl.v1(this.r);
        return false;
    }

    public final void k() {
        pl.r(this.d0);
    }

    public final void l() {
        if (this.Q) {
            return;
        }
        d();
        if (this.y.getVisibility() != 0) {
            if (tla.p == 1) {
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pl.G3(editTextBoldCursor);
                }
                pl.f3(new a58(this, (byte) 0), 200L);
            }
            b();
        }
    }

    public final void m(boolean z, int i, int i2, oh5 oh5Var) {
        View currentFocus;
        boolean z2;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = pl.X(getContext());
        int i5 = tla.p;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            pl.v1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = lvb.r0() instanceof yl7;
        fu fuVar = this.w;
        if (z3) {
            z2 = !lvb.I.o();
            this.a = lvb.r0();
            fuVar.setBackgroundColor(-1090519040);
        } else {
            if (!lvb.V || "CJz3BZ6YGEYBAAAABboWp6SAv04".equals(lvb.I0()) || "qeZWES8rGVIEAAAARfWlK1lnfiI".equals(lvb.I0())) {
                if (!"d".equals(lvb.I0())) {
                    String I0 = lvb.I0();
                    if (!lvb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable r0 = lvb.r0();
                        this.a = r0;
                        if (r0 instanceof we0) {
                            fuVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            fuVar.setBackgroundColor(-1090519040);
                        } else {
                            fuVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                fuVar.setBackgroundColor(-11436898);
            } else {
                gvb gvbVar = lvb.I.j0;
                we0 we0Var = (gvbVar == null || (i3 = gvbVar.d) == 0 || (i4 = gvbVar.e) == 0) ? null : new we0(we0.c(gvbVar.h), new int[]{i3, i4});
                this.a = we0Var;
                if (we0Var == null) {
                    this.a = lvb.r0();
                }
                if (this.a instanceof we0) {
                    fuVar.setBackgroundColor(570425344);
                } else {
                    fuVar.setBackgroundColor(-1090519040);
                }
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof yl7) {
            yl7 yl7Var = (yl7) drawable;
            int[] iArr = yl7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = lvb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new yl7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (yl7Var.t == null || yl7Var.s >= 0) {
                fuVar.setBackgroundColor(570425344);
            } else {
                fuVar.setBackgroundColor(2130706432);
            }
            ((yl7) this.a).s(fuVar);
        }
        this.x.setText(ag6.M0(2131754217, null));
        int i7 = tla.p;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        i58 i58Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            i58Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(rt7.M1);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            i58Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        i58Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new g58(this, i, i2, oh5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            x89 x89Var = this.N;
            x89Var.setScaleX(1.0f);
            x89Var.setScaleY(1.0f);
            x89Var.i();
            x89Var.getAnimatedDrawable().J(38, false, false);
            if (oh5Var != null) {
                oh5Var.run();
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
            if (tla.r > 0) {
                return;
            }
            int i = tla.p;
            i58 i58Var = this.s;
            String sb = i == 0 ? ((StringBuilder) i58Var.d).toString() : i == 1 ? editTextBoldCursor.getText().toString() : "";
            int length = sb.length();
            FrameLayout frameLayout = this.b;
            wx0 wx0Var = wx0.s;
            if (length == 0) {
                wx0Var.a();
                int i2 = -this.c0;
                this.c0 = i2;
                pl.C3(i2, frameLayout, null);
                return;
            }
            if (!tla.g(sb)) {
                tla.r();
                if (tla.r > 0) {
                    d();
                }
                editTextBoldCursor.setText("");
                i58Var.b(true);
                wx0Var.a();
                int i3 = -this.c0;
                this.c0 = i3;
                pl.C3(i3, frameLayout, null);
                Drawable drawable = this.a;
                if (drawable instanceof yl7) {
                    yl7 yl7Var = (yl7) drawable;
                    LinkedList linkedList = this.V;
                    linkedList.clear();
                    LinkedList linkedList2 = this.W;
                    linkedList2.clear();
                    axa axaVar = this.U;
                    if (axaVar == null || !axaVar.f) {
                        yl7Var.o(true);
                        return;
                    } else {
                        linkedList.offer(new wl7(yl7Var, (byte) 2));
                        linkedList2.offer(Boolean.FALSE);
                        return;
                    }
                }
                return;
            }
        }
        this.Q = true;
        k();
        tla.t = 0;
        editTextBoldCursor.clearFocus();
        pl.v1(editTextBoldCursor);
        if (tte.d() && tte.a()) {
            try {
                tte.c().deleteEntry("tmessages_passcode");
            } catch (KeyStoreException e) {
                ef4.g(e, true);
            }
            tte.c = null;
            tte.b(false);
        }
        tla.v = false;
        tla.x();
        rt7.e().k(rt7.p0, new Object[0]);
        setOnTouchListener(null);
        l58 l58Var = this.P;
        if (l58Var != null) {
            l58Var.i(this);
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
        x89 x89Var = this.N;
        x89Var.getAnimatedDrawable().L(71);
        x89Var.getAnimatedDrawable().J(37, false, false);
        x89Var.d();
        pl.e3(new a58(this, b));
    }

    public final void o(boolean z) {
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g0 = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new b58(this, (byte) 1));
        this.h0.addListener(new ki4((byte) 19, this, z));
        this.h0.setInterpolator(j63.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.S1);
        rt7.e().b(this, rt7.q0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new x16((View) getParent(), false, new wm7(this, (byte) 8));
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
        rt7.e().n(this, rt7.S1);
        rt7.e().n(this, rt7.q0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View rootView = getRootView();
        int height = (rootView.getHeight() - pl.m) - pl.q1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (tla.p == 1 && (pl.Q1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            int intValue = frameLayout.getTag() != null ? ((Integer) frameLayout.getTag()).intValue() : 0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((intValue + layoutParams.height) - (this.H / 2)) - pl.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean Q1 = pl.Q1();
        x89 x89Var = this.N;
        if (Q1 || getContext().getResources().getConfiguration().orientation != 2) {
            int M = iArr[1] - pl.M(100.0f);
            this.M = M;
            x89Var.setTranslationY(M);
        } else {
            int M2 = iArr[1] - pl.M(100.0f);
            this.M = M2;
            x89Var.setTranslationY(M2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        int i4 = pl.q.y;
        int M = pl.M(28.0f);
        int M2 = pl.M(16.0f);
        int M3 = pl.M(60.0f);
        boolean z = !pl.Q1() && getContext().getResources().getConfiguration().orientation == 2;
        View view = this.G;
        if (view != null) {
            view.setVisibility(tla.p == 1 ? 0 : 8);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        x89 x89Var = this.N;
        if (z) {
            if (tla.p == 0) {
                f2 = 29.0f;
                f3 = size / 2.0f;
            } else {
                f2 = 29.0f;
                f3 = size;
            }
            x89Var.setTranslationX((f3 / 2.0f) - pl.M(f2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.width = tla.p == 0 ? size / 2 : size;
            layoutParams.height = pl.M(180.0f);
            layoutParams.topMargin = xq8.D(140.0f, i4, 2) + (tla.p == 0 ? pl.M(40.0f) : 0);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i4;
            int i5 = size / 2;
            layoutParams2.leftMargin = i5;
            layoutParams2.topMargin = pl.m;
            layoutParams2.width = i5;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + pl.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            x89Var.setTranslationX((size / 2.0f) - pl.M(29.0f));
            int i6 = pl.m;
            if (pl.Q1()) {
                if (size > pl.M(498.0f)) {
                    i3 = xq8.D(498.0f, size, 2);
                    size = pl.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i4 > pl.M(528.0f)) {
                    i6 = xq8.D(528.0f, i4, 2);
                    i4 = pl.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams4.height = (i4 / 3) + (tla.p == 0 ? pl.M(40.0f) : 0);
            layoutParams4.width = size;
            layoutParams4.topMargin = i6;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i6));
            frameLayout2.setLayoutParams(layoutParams4);
            int i7 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + pl.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (pl.Q1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i8 = i4 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (pl.Q1()) {
                layoutParams6.topMargin = (i4 - i8) / 2;
            } else {
                layoutParams6.topMargin = i7;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        int M4 = pl.M(z ? 52.0f : f);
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

    public void setDelegate(l58 l58Var) {
        this.P = l58Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
