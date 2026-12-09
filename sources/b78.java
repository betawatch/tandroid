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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class b78 extends FrameLayout implements zu7 {
    public static final int[] j0 = {R.id.passcode_btn_0, R.id.passcode_btn_1, R.id.passcode_btn_2, R.id.passcode_btn_3, R.id.passcode_btn_4, R.id.passcode_btn_5, R.id.passcode_btn_6, R.id.passcode_btn_7, R.id.passcode_btn_8, R.id.passcode_btn_9, R.id.passcode_btn_backspace, R.id.passcode_btn_fingerprint};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final r45 I;
    public final sm0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final la9 N;
    public final Rect O;
    public z68 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public fya U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final va7 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public h36 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final y68 n;
    public final EditTextBoldCursor r;
    public final w68 s;
    public final pu w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b78(Context context) {
        super(context);
        int i;
        String M0 = kh6.M0(2131743438, null);
        int i2 = 0;
        this.H = 0;
        r45 r45Var = new r45();
        this.I = r45Var;
        sm0 sm0Var = new sm0(r45Var, r45Var, r45Var);
        this.J = sm0Var;
        ug9 ug9Var = new ug9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        byte b = 7;
        this.d0 = new va7(this, b);
        final byte b2 = 1;
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        pu puVar = new pu(this, context);
        this.w = puVar;
        puVar.setWillNotDraw(false);
        addView(puVar, k1f.c(-1.0f, -1));
        sm0Var.h = new prc(puVar);
        sm0Var.i = puVar;
        sm0Var.g = ug9Var;
        la9 la9Var = new la9(context);
        this.N = la9Var;
        la9Var.f(R.raw.passcode_lock, 58, 58, null);
        la9Var.setAutoRepeat(false);
        addView(la9Var, k1f.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        puVar.addView(frameLayout, k1f.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(bm.o());
        textView.setAlpha(0.0f);
        TextView l = js8.l(frameLayout, textView, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        puVar.addView(l, k1f.e(-2, -2, 17));
        w68 w68Var = new w68(this, context);
        this.s = w68Var;
        frameLayout.addView(w68Var, k1f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(bm.M(32.0f));
        frameLayout.addView(editTextBoldCursor, k1f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 17));
        editTextBoldCursor.addTextChangedListener(new sl6(this, b));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new m68((byte) 1));
        ImageView imageView = new ImageView(context);
        this.E = imageView;
        imageView.setImageResource(R.drawable.passcode_check);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView, k1f.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView.setContentDescription(kh6.M0(2131751312, null));
        final Object[] objArr = 0 == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: r68
            public final /* synthetic */ b78 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v31, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v10 */
            /* JADX WARN: Type inference failed for: r3v5, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v8, types: [int] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v18 */
            /* JADX WARN: Type inference failed for: r7v19, types: [int] */
            /* JADX WARN: Type inference failed for: r7v20 */
            /* JADX WARN: Type inference failed for: r7v21, types: [int] */
            /* JADX WARN: Type inference failed for: r7v24 */
            /* JADX WARN: Type inference failed for: r7v25 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                b78 b78Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b3 = objArr;
                b78 b78Var2 = this.b;
                switch (b3) {
                    case 0:
                        b78Var2.n(false);
                        break;
                    case 1:
                        b78Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = b78Var2.W;
                        LinkedList linkedList5 = b78Var2.V;
                        w68 w68Var2 = b78Var2.s;
                        if (b78Var2.g0 && !b78Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b78Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) w68Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) w68Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) w68Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            w68Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            b78 b78Var3 = b78Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = w68Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr9));
                                                float c = w68Var2.c(i7);
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = c;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            b78Var2 = b78Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, w68Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, w68Var2.c(i8)));
                                        }
                                        og0 og0Var = (og0) w68Var2.f;
                                        if (og0Var != null) {
                                            bm.r(og0Var);
                                            w68Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) w68Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        w68Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) w68Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) w68Var2.e).addListener(new v68(w68Var2, (byte) 1));
                                        ((AnimatorSet) w68Var2.e).start();
                                        ((b78) w68Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            b78 b78Var4 = b78Var;
                            if (intValue != 11) {
                                Drawable drawable = b78Var4.a;
                                if (drawable instanceof kn7) {
                                    kn7 kn7Var = (kn7) drawable;
                                    kn7Var.A = null;
                                    kn7Var.z();
                                    float f = kn7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            kn7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        kn7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            b78Var4.a(kn7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new ox6((Object) b78Var4, z3, (Object) kn7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new bs7((byte) 4));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) w68Var2.d).length() == 4) {
                                b78Var4.n(z);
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
        frameLayout.addView(imageView2, k1f.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView2.setContentDescription(kh6.M0(2131754877, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: r68
            public final /* synthetic */ b78 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v31, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v10 */
            /* JADX WARN: Type inference failed for: r3v5, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v8, types: [int] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v18 */
            /* JADX WARN: Type inference failed for: r7v19, types: [int] */
            /* JADX WARN: Type inference failed for: r7v20 */
            /* JADX WARN: Type inference failed for: r7v21, types: [int] */
            /* JADX WARN: Type inference failed for: r7v24 */
            /* JADX WARN: Type inference failed for: r7v25 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                b78 b78Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b3 = b2;
                b78 b78Var2 = this.b;
                switch (b3) {
                    case 0:
                        b78Var2.n(false);
                        break;
                    case 1:
                        b78Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = b78Var2.W;
                        LinkedList linkedList5 = b78Var2.V;
                        w68 w68Var2 = b78Var2.s;
                        if (b78Var2.g0 && !b78Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    w68Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    b78Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) w68Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) w68Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) w68Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            w68Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            b78 b78Var3 = b78Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = w68Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr9));
                                                float c = w68Var2.c(i7);
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = c;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            b78Var2 = b78Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, w68Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, w68Var2.c(i8)));
                                        }
                                        og0 og0Var = (og0) w68Var2.f;
                                        if (og0Var != null) {
                                            bm.r(og0Var);
                                            w68Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) w68Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        w68Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) w68Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) w68Var2.e).addListener(new v68(w68Var2, (byte) 1));
                                        ((AnimatorSet) w68Var2.e).start();
                                        ((b78) w68Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    b78Var = b78Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            b78 b78Var4 = b78Var;
                            if (intValue != 11) {
                                Drawable drawable = b78Var4.a;
                                if (drawable instanceof kn7) {
                                    kn7 kn7Var = (kn7) drawable;
                                    kn7Var.A = null;
                                    kn7Var.z();
                                    float f = kn7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            kn7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        kn7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            b78Var4.a(kn7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new ox6((Object) b78Var4, z3, (Object) kn7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new bs7((byte) 4));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) w68Var2.d).length() == 4) {
                                b78Var4.n(z);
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
        frameLayout.addView(view, k1f.a(-1.0f, 1.0f / bm.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        puVar.addView(frameLayout2, k1f.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, k1f.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, k1f.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = js8.l(frameLayout3, textView2, k1f.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, k1f.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            y68 y68Var = new y68(context);
            w7f.b(y68Var, 0.15f, 1.5f);
            y68Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                y68Var.setBackground(f(y68Var));
                int M = bm.M(30.0f);
                y68Var.setForeground(nwb.i0(M, M, M, M, 0, 654311423, 654311423));
                y68Var.setImage(R.drawable.filled_clear);
                y68Var.setOnLongClickListener(new xt(this, (byte) 7));
                y68Var.setContentDescription(kh6.M0(2131754916, null));
                y68Var.setNextFocusForwardId(R.id.passcode_btn_0);
                y68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
            } else if (i2 == 10) {
                this.n = y68Var;
                y68Var.setBackground(f(y68Var));
                int M2 = bm.M(30.0f);
                y68Var.setForeground(nwb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                y68Var.setContentDescription(kh6.M0(2131754877, null));
                y68Var.setImage(R.drawable.fingerprint);
                y68Var.setNextFocusForwardId(R.id.passcode_btn_1);
                y68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_1);
            } else {
                y68Var.setBackground(f(y68Var));
                int M3 = bm.M(30.0f);
                y68Var.setForeground(nwb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                y68Var.setContentDescription(i2 + "");
                y68Var.setNum(i2);
                if (i2 == 0) {
                    y68Var.setNextFocusForwardId(R.id.passcode_btn_backspace);
                    y68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_backspace);
                } else if (i2 != 9) {
                    int i3 = iArr[i2 + 1];
                    y68Var.setNextFocusForwardId(i3);
                    y68Var.setAccessibilityTraversalBefore(i3);
                } else if (g()) {
                    y68Var.setNextFocusForwardId(R.id.passcode_btn_fingerprint);
                    y68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_fingerprint);
                } else {
                    y68Var.setNextFocusForwardId(R.id.passcode_btn_0);
                    y68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
                }
            }
            y68Var.setId(iArr[i2]);
            final byte b3 = 2;
            y68Var.setOnClickListener(new View.OnClickListener(this) { // from class: r68
                public final /* synthetic */ b78 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r2v31, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v10 */
                /* JADX WARN: Type inference failed for: r3v5, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v7 */
                /* JADX WARN: Type inference failed for: r3v8, types: [int] */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
                /* JADX WARN: Type inference failed for: r7v18 */
                /* JADX WARN: Type inference failed for: r7v19, types: [int] */
                /* JADX WARN: Type inference failed for: r7v20 */
                /* JADX WARN: Type inference failed for: r7v21, types: [int] */
                /* JADX WARN: Type inference failed for: r7v24 */
                /* JADX WARN: Type inference failed for: r7v25 */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    b78 b78Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    int i4;
                    boolean z3;
                    boolean z4;
                    byte b32 = b3;
                    b78 b78Var2 = this.b;
                    switch (b32) {
                        case 0:
                            b78Var2.n(false);
                            break;
                        case 1:
                            b78Var2.b();
                            break;
                        default:
                            LinkedList linkedList4 = b78Var2.W;
                            LinkedList linkedList5 = b78Var2.V;
                            w68 w68Var2 = b78Var2.s;
                            if (b78Var2.g0 && !b78Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                int i5 = 4;
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        w68Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        b78Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) w68Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        ArrayList arrayList2 = (ArrayList) w68Var2.b;
                                        z = false;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) w68Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            b78Var = b78Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                w68Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int i6 = 1;
                                            int length = sb.length() - 1;
                                            if (length != 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            linkedList = linkedList4;
                                            int i7 = length;
                                            while (i7 < i5) {
                                                TextView textView22 = (TextView) arrayList2.get(i7);
                                                b78 b78Var3 = b78Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = w68Var2.c(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property5, fArr5));
                                                } else {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                }
                                                TextView textView3 = (TextView) arrayList.get(i7);
                                                if (textView3.getAlpha() != 0.0f) {
                                                    float[] fArr6 = new float[i32];
                                                    fArr6[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr6));
                                                    float[] fArr7 = new float[i32];
                                                    fArr7[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr7));
                                                    float[] fArr8 = new float[i32];
                                                    fArr8[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr8));
                                                    float[] fArr9 = new float[i32];
                                                    fArr9[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr9));
                                                    float c = w68Var2.c(i7);
                                                    i4 = i7;
                                                    float[] fArr10 = new float[i32];
                                                    fArr10[0] = c;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                                } else {
                                                    i4 = i7;
                                                }
                                                i7 = i4 + 1;
                                                linkedList5 = linkedList3;
                                                b78Var2 = b78Var3;
                                                i5 = 4;
                                                i6 = 1;
                                            }
                                            b78Var = b78Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i8 = 0; i8 < length; i8++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, w68Var2.c(i8)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, w68Var2.c(i8)));
                                            }
                                            og0 og0Var = (og0) w68Var2.f;
                                            if (og0Var != null) {
                                                bm.r(og0Var);
                                                w68Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) w68Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            w68Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) w68Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) w68Var2.e).addListener(new v68(w68Var2, (byte) 1));
                                            ((AnimatorSet) w68Var2.e).start();
                                            ((b78) w68Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        b78Var = b78Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                b78 b78Var4 = b78Var;
                                if (intValue != 11) {
                                    Drawable drawable = b78Var4.a;
                                    if (drawable instanceof kn7) {
                                        kn7 kn7Var = (kn7) drawable;
                                        kn7Var.A = null;
                                        kn7Var.z();
                                        float f = kn7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                kn7Var.y();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            kn7Var.x(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                b78Var4.a(kn7Var);
                                            } else {
                                                ?? r3 = linkedList2;
                                                r3.offer(new ox6((Object) b78Var4, z3, (Object) kn7Var, (byte) 7));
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
                                                Collections.sort(arrayList5, new bs7((byte) 4));
                                                int size2 = arrayList5.size();
                                                for (?? r32 = z; r32 < size2; r32++) {
                                                    r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) w68Var2.d).length() == 4) {
                                    b78Var4.n(z);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.f.add(y68Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), k1f.e(60, 60, 51));
        }
        c();
    }

    public final void a(kn7 kn7Var) {
        fya fyaVar = this.U;
        if (fyaVar != null && fyaVar.f) {
            fyaVar.d();
        }
        fo4 fo4Var = new fo4(0.0f);
        kn7Var.A = new p68((Object) fo4Var, (byte) 0);
        kn7Var.z();
        fya fyaVar2 = new fya(fo4Var);
        fyaVar2.m = nq1.l(100.0f, 300.0f, 1.0f);
        this.U = fyaVar2;
        fyaVar2.a(new g31(this, kn7Var, (byte) 4));
        this.U.b(new q20(kn7Var, (byte) 9));
        this.U.h();
    }

    public final void b() {
        Activity X;
        d78 d78Var;
        if (this.Q || (X = bm.X(getContext())) == null || this.n.getVisibility() != 0 || a.x) {
            return;
        }
        byte b = 1;
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            ArrayList arrayList = launchActivity.A0;
            if (!arrayList.isEmpty() || (d78Var = launchActivity.z0) == null) {
                if (k10.g(1, arrayList) != this) {
                    return;
                }
            } else if (this != d78Var.b) {
                return;
            }
        }
        try {
            if (new ok0(new nk0(getContext(), (byte) 0)).a(15) == 0 && rue.d() && !rue.a()) {
                fid fidVar = new fid(LaunchActivity.H1, td.g(getContext()), new aq0(this, b));
                rk0 rk0Var = new rk0();
                rk0Var.a = kh6.M0(2131743438, null);
                rk0Var.c = kh6.M0(2131743380, null);
                rk0Var.d = (byte) 15;
                fidVar.w(rk0Var.a(), null);
                o(false);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void c() {
        boolean g = g();
        int i = g ? 0 : 8;
        y68 y68Var = this.n;
        y68Var.setVisibility(i);
        if (bna.q == 1) {
            this.F.setVisibility(y68Var.getVisibility());
        }
        this.c.setText(kh6.M0(bna.q == 1 ? 2131751074 : g ? 2131751075 : 2131751076, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > bna.t) {
            long j = bna.s - (elapsedRealtime - bna.t);
            bna.s = j;
            if (j < 0) {
                bna.s = 0L;
            }
        }
        bna.t = elapsedRealtime;
        bna.x();
        long j2 = bna.s;
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        va7 va7Var = this.d0;
        TextView textView = this.y;
        if (j2 <= 0) {
            bm.r(va7Var);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                frameLayout.setVisibility(0);
                o(true);
                if (bna.q == 1) {
                    bm.H3(editTextBoldCursor);
                    return;
                }
                return;
            }
            return;
        }
        int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
        if (max != this.e0) {
            textView.setText(kh6.a0(null, null, 2131743623, kh6.G(max, "Seconds", new Object[0])));
            this.e0 = max;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            frameLayout.setVisibility(4);
            o(false);
            bm.w1(editTextBoldCursor);
        }
        bm.r(va7Var);
        bm.g3(va7Var, 100L);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && bna.w) {
                b();
                return;
            }
            return;
        }
        if (i != dv7.q0 || objArr[0] == this) {
            return;
        }
        setVisibility(8);
        j();
    }

    public final void e() {
        w68 w68Var = this.s;
        boolean z = w68Var == null || ((StringBuilder) w68Var.d).length() > 0;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            js8.t(frameLayout.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f), t63.h, 320L);
        }
    }

    public final a78 f(y68 y68Var) {
        wm0 wm0Var = new wm0(null);
        wm0Var.e = new yt7((byte) 24);
        if (Build.VERSION.SDK_INT < 29) {
            wm0Var.d(1308622847, 1308622847);
            wm0Var.c(452984831, 452984831);
            float O = bm.O(1.0f);
            float O2 = bm.O(0.6666667f);
            wm0Var.f = O;
            wm0Var.h = O2;
        }
        qm0 c = this.J.c(y68Var, wm0Var, true);
        c.s(bm.M(30.0f));
        return new a78(c);
    }

    public final boolean g() {
        if (bm.X(getContext()) != null && bna.C) {
            try {
                Context context = a.b;
                if (nl4.b(context) && nl4.a(context) && rue.d()) {
                    if (!rue.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                mf4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        h36 h36Var = this.f0;
        if (h36Var == null || !h36Var.c()) {
            return true;
        }
        bm.w1(this.r);
        return false;
    }

    public final void k() {
        bm.r(this.d0);
    }

    public final void l() {
        if (this.Q) {
            return;
        }
        d();
        if (this.y.getVisibility() != 0) {
            if (bna.q == 1) {
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    bm.H3(editTextBoldCursor);
                }
                bm.g3(new o68(this, (byte) 0), 200L);
            }
            b();
        }
    }

    public final void m(boolean z, int i, int i2, ui5 ui5Var) {
        View currentFocus;
        boolean z2;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = bm.X(getContext());
        int i5 = bna.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            bm.w1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = nwb.r0() instanceof kn7;
        pu puVar = this.w;
        if (z3) {
            z2 = !nwb.I.o();
            this.a = nwb.r0();
            puVar.setBackgroundColor(-1090519040);
        } else {
            if (!nwb.V || "CJz3BZ6YGEYBAAAABboWp6SAv04".equals(nwb.J0()) || "qeZWES8rGVIEAAAARfWlK1lnfiI".equals(nwb.J0())) {
                if (!"d".equals(nwb.J0())) {
                    String J0 = nwb.J0();
                    if (!nwb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(J0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(J0)) {
                        Drawable r0 = nwb.r0();
                        this.a = r0;
                        if (r0 instanceof gf0) {
                            puVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            puVar.setBackgroundColor(-1090519040);
                        } else {
                            puVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                puVar.setBackgroundColor(-11436898);
            } else {
                hwb hwbVar = nwb.I.j0;
                gf0 gf0Var = (hwbVar == null || (i3 = hwbVar.d) == 0 || (i4 = hwbVar.e) == 0) ? null : new gf0(gf0.c(hwbVar.h), new int[]{i3, i4});
                this.a = gf0Var;
                if (gf0Var == null) {
                    this.a = nwb.r0();
                }
                if (this.a instanceof gf0) {
                    puVar.setBackgroundColor(570425344);
                } else {
                    puVar.setBackgroundColor(-1090519040);
                }
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof kn7) {
            kn7 kn7Var = (kn7) drawable;
            int[] iArr = kn7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = nwb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new kn7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (kn7Var.t == null || kn7Var.s >= 0) {
                puVar.setBackgroundColor(570425344);
            } else {
                puVar.setBackgroundColor(2130706432);
            }
            ((kn7) this.a).s(puVar);
        }
        this.x.setText(kh6.M0(2131754217, null));
        int i7 = bna.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        w68 w68Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            w68Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(dv7.M1);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            w68Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        w68Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new u68(this, i, i2, ui5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            la9 la9Var = this.N;
            la9Var.setScaleX(1.0f);
            la9Var.setScaleY(1.0f);
            la9Var.i();
            la9Var.getAnimatedDrawable().J(38, false, false);
            if (ui5Var != null) {
                ui5Var.run();
            }
        }
        setOnTouchListener(new m12((byte) 15));
    }

    public final void n(boolean z) {
        if (this.Q || getVisibility() != 0) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.r;
        byte b = 1;
        if (!z) {
            if (bna.s > 0) {
                return;
            }
            int i = bna.q;
            w68 w68Var = this.s;
            String sb = i == 0 ? ((StringBuilder) w68Var.d).toString() : i == 1 ? editTextBoldCursor.getText().toString() : "";
            int length = sb.length();
            FrameLayout frameLayout = this.b;
            gy0 gy0Var = gy0.s;
            if (length == 0) {
                gy0Var.a();
                int i2 = -this.c0;
                this.c0 = i2;
                bm.D3(i2, frameLayout, null);
                return;
            }
            if (!bna.g(sb)) {
                bna.r();
                if (bna.s > 0) {
                    d();
                }
                editTextBoldCursor.setText("");
                w68Var.b(true);
                gy0Var.a();
                int i3 = -this.c0;
                this.c0 = i3;
                bm.D3(i3, frameLayout, null);
                Drawable drawable = this.a;
                if (drawable instanceof kn7) {
                    kn7 kn7Var = (kn7) drawable;
                    LinkedList linkedList = this.V;
                    linkedList.clear();
                    LinkedList linkedList2 = this.W;
                    linkedList2.clear();
                    fya fyaVar = this.U;
                    if (fyaVar == null || !fyaVar.f) {
                        kn7Var.o(true);
                        return;
                    } else {
                        linkedList.offer(new in7(kn7Var, (byte) 2));
                        linkedList2.offer(Boolean.FALSE);
                        return;
                    }
                }
                return;
            }
        }
        this.Q = true;
        k();
        bna.u = 0;
        editTextBoldCursor.clearFocus();
        bm.w1(editTextBoldCursor);
        if (rue.d() && rue.a()) {
            try {
                rue.c().deleteEntry("tmessages_passcode");
            } catch (KeyStoreException e) {
                mf4.g(e, true);
            }
            rue.c = null;
            rue.b(false);
        }
        bna.w = false;
        bna.x();
        dv7.e().k(dv7.p0, new Object[0]);
        setOnTouchListener(null);
        z68 z68Var = this.P;
        if (z68Var != null) {
            z68Var.b(this);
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
        la9 la9Var = this.N;
        la9Var.getAnimatedDrawable().L(71);
        la9Var.getAnimatedDrawable().J(37, false, false);
        la9Var.d();
        bm.f3(new o68(this, b));
    }

    public final void o(boolean z) {
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g0 = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new q68(this, (byte) 1));
        this.h0.addListener(new si4((byte) 19, this, z));
        this.h0.setInterpolator(t63.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.S1);
        dv7.e().b(this, dv7.q0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new h36((View) getParent(), false, new io7(this, (byte) 8));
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
        dv7.e().n(this, dv7.S1);
        dv7.e().n(this, dv7.q0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View rootView = getRootView();
        int height = (rootView.getHeight() - bm.m) - bm.r1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (bna.q == 1 && (bm.R1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            int intValue = frameLayout.getTag() != null ? ((Integer) frameLayout.getTag()).intValue() : 0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((intValue + layoutParams.height) - (this.H / 2)) - bm.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean R1 = bm.R1();
        la9 la9Var = this.N;
        if (R1 || getContext().getResources().getConfiguration().orientation != 2) {
            int M = iArr[1] - bm.M(100.0f);
            this.M = M;
            la9Var.setTranslationY(M);
        } else {
            int M2 = iArr[1] - bm.M(100.0f);
            this.M = M2;
            la9Var.setTranslationY(M2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        int i4 = bm.q.y;
        int M = bm.M(28.0f);
        int M2 = bm.M(16.0f);
        int M3 = bm.M(60.0f);
        boolean z = !bm.R1() && getContext().getResources().getConfiguration().orientation == 2;
        View view = this.G;
        if (view != null) {
            view.setVisibility(bna.q == 1 ? 0 : 8);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        la9 la9Var = this.N;
        if (z) {
            if (bna.q == 0) {
                f2 = 29.0f;
                f3 = size / 2.0f;
            } else {
                f2 = 29.0f;
                f3 = size;
            }
            la9Var.setTranslationX((f3 / 2.0f) - bm.M(f2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.width = bna.q == 0 ? size / 2 : size;
            layoutParams.height = bm.M(180.0f);
            layoutParams.topMargin = js8.E(140.0f, i4, 2) + (bna.q == 0 ? bm.M(40.0f) : 0);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i4;
            int i5 = size / 2;
            layoutParams2.leftMargin = i5;
            layoutParams2.topMargin = bm.m;
            layoutParams2.width = i5;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + bm.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            la9Var.setTranslationX((size / 2.0f) - bm.M(29.0f));
            int i6 = bm.m;
            if (bm.R1()) {
                if (size > bm.M(498.0f)) {
                    i3 = js8.E(498.0f, size, 2);
                    size = bm.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i4 > bm.M(528.0f)) {
                    i6 = js8.E(528.0f, i4, 2);
                    i4 = bm.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams4.height = (i4 / 3) + (bna.q == 0 ? bm.M(40.0f) : 0);
            layoutParams4.width = size;
            layoutParams4.topMargin = i6;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i6));
            frameLayout2.setLayoutParams(layoutParams4);
            int i7 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + bm.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (bm.R1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i8 = i4 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (bm.R1()) {
                layoutParams6.topMargin = (i4 - i8) / 2;
            } else {
                layoutParams6.topMargin = i7;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        int M4 = bm.M(z ? 52.0f : f);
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

    public void setDelegate(z68 z68Var) {
        this.P = z68Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
