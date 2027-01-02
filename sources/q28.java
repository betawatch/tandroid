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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class q28 extends FrameLayout implements fq7 {
    public static final int[] m0 = {R.id.passcode_btn_0, R.id.passcode_btn_1, R.id.passcode_btn_2, R.id.passcode_btn_3, R.id.passcode_btn_4, R.id.passcode_btn_5, R.id.passcode_btn_6, R.id.passcode_btn_7, R.id.passcode_btn_8, R.id.passcode_btn_9, R.id.passcode_btn_backspace, R.id.passcode_btn_fingerprint};
    public final ImageView H;
    public final ImageView I;
    public final View J;
    public int K;
    public final j25 L;
    public final bn0 M;
    public Bitmap N;
    public Canvas O;
    public int P;
    public final p39 Q;
    public final Rect R;
    public o28 S;
    public boolean T;
    public AnimatorSet U;
    public AnimatorSet V;
    public ValueAnimator W;
    public Drawable a;
    public eoa a0;
    public final FrameLayout b;
    public final LinkedList b0;
    public final TextView c;
    public final LinkedList c0;
    public final FrameLayout d;
    public final ArrayList d0;
    public final c6 e;
    public float e0;
    public final ArrayList f;
    public int f0;
    public final ci6 g0;
    public final FrameLayout h;
    public int h0;
    public bz5 i0;
    public boolean j0;
    public ValueAnimator k0;
    public final int[] l0;
    public final n28 n;
    public final EditTextBoldCursor r;
    public final l28 s;
    public final ey9 w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q28(Context context) {
        super(context);
        int i;
        String M0 = md6.M0(2131743201, null);
        int i2 = 0;
        this.K = 0;
        j25 j25Var = new j25();
        this.L = j25Var;
        bn0 bn0Var = new bn0(j25Var, j25Var, j25Var);
        this.M = bn0Var;
        l99 l99Var = new l99(0, false);
        this.R = new Rect();
        this.b0 = new LinkedList();
        this.c0 = new LinkedList();
        this.d0 = new ArrayList();
        this.f0 = -12;
        this.g0 = new ci6(this, (byte) 13);
        final byte b = 1;
        this.j0 = true;
        this.l0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        ey9 ey9Var = new ey9(this, context);
        this.w = ey9Var;
        ey9Var.setWillNotDraw(false);
        addView(ey9Var, f2i.c(-1.0f, -1));
        bn0Var.h = new vrf(ey9Var);
        bn0Var.i = ey9Var;
        bn0Var.g = l99Var;
        p39 p39Var = new p39(context);
        this.Q = p39Var;
        p39Var.f(R.raw.passcode_lock, 58, 58, null);
        p39Var.setAutoRepeat(false);
        addView(p39Var, f2i.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        ey9Var.addView(frameLayout, f2i.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(pm.o());
        textView.setAlpha(0.0f);
        TextView m = qm8.m(frameLayout, textView, f2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = m;
        m.setTextColor(-1);
        m.setTextSize(1, 15.0f);
        m.setGravity(1);
        m.setVisibility(4);
        ey9Var.addView(m, f2i.e(-2, -2, 17));
        l28 l28Var = new l28(this, context);
        this.s = l28Var;
        frameLayout.addView(l28Var, f2i.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(pm.M(32.0f));
        frameLayout.addView(editTextBoldCursor, f2i.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new u6(this, (byte) 19));
        editTextBoldCursor.addTextChangedListener(new jx4(this, (byte) 17));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new c28((byte) 1));
        ImageView imageView = new ImageView(context);
        this.H = imageView;
        imageView.setImageResource(R.drawable.passcode_check);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView, f2i.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView.setContentDescription(md6.M0(2131751277, null));
        final Object[] objArr = 0 == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: g28
            public final /* synthetic */ q28 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v32, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v4, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v6 */
            /* JADX WARN: Type inference failed for: r3v7, types: [int] */
            /* JADX WARN: Type inference failed for: r3v9 */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v13 */
            /* JADX WARN: Type inference failed for: r7v14 */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference failed for: r7v5, types: [int] */
            /* JADX WARN: Type inference failed for: r7v6 */
            /* JADX WARN: Type inference failed for: r7v7, types: [int] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                q28 q28Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b2 = objArr;
                q28 q28Var2 = this.b;
                switch (b2) {
                    case 0:
                        q28Var2.n(false);
                        break;
                    case 1:
                        q28Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = q28Var2.c0;
                        LinkedList linkedList5 = q28Var2.b0;
                        l28 l28Var2 = q28Var2.s;
                        if (q28Var2.j0 && !q28Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q28Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) l28Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) l28Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) l28Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            l28Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            xc4.g(e, true);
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
                                            q28 q28Var3 = q28Var2;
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
                                                fArr5[0] = l28Var2.d(i7);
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
                                                float d = l28Var2.d(i7);
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = d;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            q28Var2 = q28Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, l28Var2.d(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, l28Var2.d(i8)));
                                        }
                                        yg0 yg0Var = (yg0) l28Var2.f;
                                        if (yg0Var != null) {
                                            pm.r(yg0Var);
                                            l28Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) l28Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        l28Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) l28Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) l28Var2.e).addListener(new k28(l28Var2, (byte) 1));
                                        ((AnimatorSet) l28Var2.e).start();
                                        ((q28) l28Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            q28 q28Var4 = q28Var;
                            if (intValue != 11) {
                                Drawable drawable = q28Var4.a;
                                if (drawable instanceof gi7) {
                                    gi7 gi7Var = (gi7) drawable;
                                    gi7Var.A = null;
                                    gi7Var.A();
                                    float f = gi7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            gi7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        gi7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            q28Var4.a(gi7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new pq6((Object) q28Var4, z3, (Object) gi7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new pe7((byte) 9));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) l28Var2.d).length() == 4) {
                                q28Var4.n(z);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.I = imageView2;
        imageView2.setImageResource(R.drawable.fingerprint);
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView2, f2i.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView2.setContentDescription(md6.M0(2131754877, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: g28
            public final /* synthetic */ q28 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v32, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v4, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v6 */
            /* JADX WARN: Type inference failed for: r3v7, types: [int] */
            /* JADX WARN: Type inference failed for: r3v9 */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v13 */
            /* JADX WARN: Type inference failed for: r7v14 */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference failed for: r7v5, types: [int] */
            /* JADX WARN: Type inference failed for: r7v6 */
            /* JADX WARN: Type inference failed for: r7v7, types: [int] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                q28 q28Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b2 = b;
                q28 q28Var2 = this.b;
                switch (b2) {
                    case 0:
                        q28Var2.n(false);
                        break;
                    case 1:
                        q28Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = q28Var2.c0;
                        LinkedList linkedList5 = q28Var2.b0;
                        l28 l28Var2 = q28Var2.s;
                        if (q28Var2.j0 && !q28Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l28Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q28Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) l28Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) l28Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) l28Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            l28Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            xc4.g(e, true);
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
                                            q28 q28Var3 = q28Var2;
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
                                                fArr5[0] = l28Var2.d(i7);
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
                                                float d = l28Var2.d(i7);
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = d;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            q28Var2 = q28Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, l28Var2.d(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, l28Var2.d(i8)));
                                        }
                                        yg0 yg0Var = (yg0) l28Var2.f;
                                        if (yg0Var != null) {
                                            pm.r(yg0Var);
                                            l28Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) l28Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        l28Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) l28Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) l28Var2.e).addListener(new k28(l28Var2, (byte) 1));
                                        ((AnimatorSet) l28Var2.e).start();
                                        ((q28) l28Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    q28Var = q28Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            q28 q28Var4 = q28Var;
                            if (intValue != 11) {
                                Drawable drawable = q28Var4.a;
                                if (drawable instanceof gi7) {
                                    gi7 gi7Var = (gi7) drawable;
                                    gi7Var.A = null;
                                    gi7Var.A();
                                    float f = gi7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            gi7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        gi7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            q28Var4.a(gi7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new pq6((Object) q28Var4, z3, (Object) gi7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new pe7((byte) 9));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) l28Var2.d).length() == 4) {
                                q28Var4.n(z);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        View view = new View(context);
        this.J = view;
        view.setBackgroundColor(822083583);
        frameLayout.addView(view, f2i.a(-1.0f, 1.0f / pm.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        ey9Var.addView(frameLayout2, f2i.e(-1, -1, 51));
        c6 c6Var = new c6(context, (byte) 26);
        this.e = c6Var;
        c6Var.setClipChildren(false);
        frameLayout2.addView(c6Var, f2i.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        c6Var.addView(frameLayout3, f2i.e(-2, -2, 49));
        TextView k = s98.k(context, 1, 15.0f);
        k.setTypeface(pm.o());
        k.setTextColor(-1);
        k.setText(M0);
        TextView m2 = qm8.m(frameLayout3, k, f2i.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = m2;
        m2.setTextSize(1, 14.0f);
        m2.setTextColor(-1);
        m2.setText((CharSequence) null);
        frameLayout3.addView(m2, f2i.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            n28 n28Var = new n28(context);
            bai.b(n28Var, 0.15f, 1.5f);
            n28Var.setTag(Integer.valueOf(i2));
            int[] iArr = m0;
            if (i2 == 11) {
                n28Var.setBackground(f(n28Var));
                int M = pm.M(30.0f);
                n28Var.setForeground(eve.h0(M, M, M, M, 0, 654311423, 654311423));
                n28Var.setImage(R.drawable.filled_clear);
                n28Var.setOnLongClickListener(new lu(this, (byte) 8));
                n28Var.setContentDescription(md6.M0(2131754916, null));
                n28Var.setNextFocusForwardId(R.id.passcode_btn_0);
                n28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
            } else if (i2 == 10) {
                this.n = n28Var;
                n28Var.setBackground(f(n28Var));
                int M2 = pm.M(30.0f);
                n28Var.setForeground(eve.h0(M2, M2, M2, M2, 0, 654311423, 654311423));
                n28Var.setContentDescription(md6.M0(2131754877, null));
                n28Var.setImage(R.drawable.fingerprint);
                n28Var.setNextFocusForwardId(R.id.passcode_btn_1);
                n28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_1);
            } else {
                n28Var.setBackground(f(n28Var));
                int M3 = pm.M(30.0f);
                n28Var.setForeground(eve.h0(M3, M3, M3, M3, 0, 654311423, 654311423));
                n28Var.setContentDescription(i2 + "");
                n28Var.setNum(i2);
                if (i2 == 0) {
                    n28Var.setNextFocusForwardId(R.id.passcode_btn_backspace);
                    n28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_backspace);
                } else if (i2 != 9) {
                    int i3 = iArr[i2 + 1];
                    n28Var.setNextFocusForwardId(i3);
                    n28Var.setAccessibilityTraversalBefore(i3);
                } else if (g()) {
                    n28Var.setNextFocusForwardId(R.id.passcode_btn_fingerprint);
                    n28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_fingerprint);
                } else {
                    n28Var.setNextFocusForwardId(R.id.passcode_btn_0);
                    n28Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
                }
            }
            n28Var.setId(iArr[i2]);
            final byte b2 = 2;
            n28Var.setOnClickListener(new View.OnClickListener(this) { // from class: g28
                public final /* synthetic */ q28 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r2v32, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v4, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v6 */
                /* JADX WARN: Type inference failed for: r3v7, types: [int] */
                /* JADX WARN: Type inference failed for: r3v9 */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
                /* JADX WARN: Type inference failed for: r7v13 */
                /* JADX WARN: Type inference failed for: r7v14 */
                /* JADX WARN: Type inference failed for: r7v4 */
                /* JADX WARN: Type inference failed for: r7v5, types: [int] */
                /* JADX WARN: Type inference failed for: r7v6 */
                /* JADX WARN: Type inference failed for: r7v7, types: [int] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    q28 q28Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    int i4;
                    boolean z3;
                    boolean z4;
                    byte b22 = b2;
                    q28 q28Var2 = this.b;
                    switch (b22) {
                        case 0:
                            q28Var2.n(false);
                            break;
                        case 1:
                            q28Var2.b();
                            break;
                        default:
                            LinkedList linkedList4 = q28Var2.c0;
                            LinkedList linkedList5 = q28Var2.b0;
                            l28 l28Var2 = q28Var2.s;
                            if (q28Var2.j0 && !q28Var2.T) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                int i5 = 4;
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l28Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q28Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) l28Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        ArrayList arrayList2 = (ArrayList) l28Var2.b;
                                        z = false;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) l28Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            q28Var = q28Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                l28Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                xc4.g(e, true);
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
                                                q28 q28Var3 = q28Var2;
                                                if (textView2.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = l28Var2.d(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, fArr5));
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
                                                    float d = l28Var2.d(i7);
                                                    i4 = i7;
                                                    float[] fArr10 = new float[i32];
                                                    fArr10[0] = d;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                                } else {
                                                    i4 = i7;
                                                }
                                                i7 = i4 + 1;
                                                linkedList5 = linkedList3;
                                                q28Var2 = q28Var3;
                                                i5 = 4;
                                                i6 = 1;
                                            }
                                            q28Var = q28Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i8 = 0; i8 < length; i8++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, l28Var2.d(i8)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, l28Var2.d(i8)));
                                            }
                                            yg0 yg0Var = (yg0) l28Var2.f;
                                            if (yg0Var != null) {
                                                pm.r(yg0Var);
                                                l28Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) l28Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            l28Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) l28Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) l28Var2.e).addListener(new k28(l28Var2, (byte) 1));
                                            ((AnimatorSet) l28Var2.e).start();
                                            ((q28) l28Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        q28Var = q28Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                q28 q28Var4 = q28Var;
                                if (intValue != 11) {
                                    Drawable drawable = q28Var4.a;
                                    if (drawable instanceof gi7) {
                                        gi7 gi7Var = (gi7) drawable;
                                        gi7Var.A = null;
                                        gi7Var.A();
                                        float f = gi7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                gi7Var.z();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            gi7Var.y(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                q28Var4.a(gi7Var);
                                            } else {
                                                ?? r3 = linkedList2;
                                                r3.offer(new pq6((Object) q28Var4, z3, (Object) gi7Var, (byte) 7));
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
                                                Collections.sort(arrayList5, new pe7((byte) 9));
                                                int size2 = arrayList5.size();
                                                for (?? r32 = z; r32 < size2; r32++) {
                                                    r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) l28Var2.d).length() == 4) {
                                    q28Var4.n(z);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.f.add(n28Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), f2i.e(60, 60, 51));
        }
        c();
    }

    public final void a(gi7 gi7Var) {
        eoa eoaVar = this.a0;
        if (eoaVar != null && eoaVar.f) {
            eoaVar.d();
        }
        jl4 jl4Var = new jl4(0.0f);
        byte b = 9;
        gi7Var.A = new ws7(jl4Var, b);
        gi7Var.A();
        eoa eoaVar2 = new eoa(jl4Var);
        eoaVar2.m = op1.k(100.0f, 300.0f, 1.0f);
        this.a0 = eoaVar2;
        eoaVar2.a(new a31(this, gi7Var, (byte) 4));
        this.a0.b(new d30(gi7Var, b));
        this.a0.h();
    }

    public final void b() {
        Activity X;
        t28 t28Var;
        if (this.T || (X = pm.X(getContext())) == null || this.n.getVisibility() != 0 || a.x) {
            return;
        }
        byte b = 1;
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            ArrayList arrayList = launchActivity.D0;
            if (!arrayList.isEmpty() || (t28Var = launchActivity.C0) == null) {
                if (b50.g(1, arrayList) != this) {
                    return;
                }
            } else if (this != t28Var.b) {
                return;
            }
        }
        try {
            if (new vk0(new mm9(getContext())).a(15) == 0 && bxh.d() && !bxh.a()) {
                t25 t25Var = new t25(LaunchActivity.N1, re.k(getContext()), new dq0(this, b));
                yk0 yk0Var = new yk0();
                yk0Var.a = md6.M0(2131743201, null);
                yk0Var.c = md6.M0(2131743143, null);
                yk0Var.d = (byte) 15;
                t25Var.u(yk0Var.a(), null);
                o(false);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void c() {
        boolean g = g();
        int i = g ? 0 : 8;
        n28 n28Var = this.n;
        n28Var.setVisibility(i);
        if (yda.p == 1) {
            this.I.setVisibility(n28Var.getVisibility());
        }
        this.c.setText(md6.M0(yda.p == 1 ? 2131751039 : g ? 2131751040 : 2131751041, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > yda.s) {
            long j = yda.r - (elapsedRealtime - yda.s);
            yda.r = j;
            if (j < 0) {
                yda.r = 0L;
            }
        }
        yda.s = elapsedRealtime;
        yda.z();
        long j2 = yda.r;
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        ci6 ci6Var = this.g0;
        TextView textView = this.y;
        if (j2 <= 0) {
            pm.r(ci6Var);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                frameLayout.setVisibility(0);
                o(true);
                if (yda.p == 1) {
                    pm.J3(editTextBoldCursor);
                    return;
                }
                return;
            }
            return;
        }
        int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
        if (max != this.h0) {
            textView.setText(md6.a0(null, null, 2131743386, md6.G(max, "Seconds", new Object[0])));
            this.h0 = max;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            frameLayout.setVisibility(4);
            o(false);
            pm.x1(editTextBoldCursor);
        }
        pm.r(ci6Var);
        pm.i3(ci6Var, 100L);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && yda.v) {
                b();
                return;
            }
            return;
        }
        if (i != jq7.q0 || objArr[0] == this) {
            return;
        }
        setVisibility(8);
        j();
    }

    public final void e() {
        l28 l28Var = this.s;
        boolean z = l28Var == null || ((StringBuilder) l28Var.d).length() > 0;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            qm8.u(frameLayout.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f), q33.h, 320L);
        }
    }

    public final p28 f(n28 n28Var) {
        en0 en0Var = new en0(null);
        en0Var.e = new ig7((byte) 29);
        if (Build.VERSION.SDK_INT < 29) {
            en0Var.f(1308622847, 1308622847);
            en0Var.e(452984831, 452984831);
            float O = pm.O(1.0f);
            float O2 = pm.O(0.6666667f);
            en0Var.f = O;
            en0Var.h = O2;
        }
        zm0 c = this.M.c(n28Var, en0Var, true);
        c.s(pm.M(30.0f));
        return new p28(c);
    }

    public final boolean g() {
        if (pm.X(getContext()) != null && yda.B) {
            try {
                Context context = a.b;
                if (si4.b(context) && si4.a(context) && bxh.d()) {
                    if (!bxh.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        bz5 bz5Var = this.i0;
        if (bz5Var == null || !bz5Var.c()) {
            return true;
        }
        pm.x1(this.r);
        return false;
    }

    public final void k() {
        pm.r(this.g0);
    }

    public final void l() {
        if (this.T) {
            return;
        }
        d();
        if (this.y.getVisibility() != 0) {
            if (yda.p == 1) {
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    pm.J3(editTextBoldCursor);
                }
                pm.i3(new e28(this, (byte) 0), 200L);
            }
            b();
        }
    }

    public final void m(boolean z, int i, int i2, y06 y06Var) {
        View currentFocus;
        boolean z2;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.T = false;
        }
        c();
        d();
        Activity X = pm.X(getContext());
        int i5 = yda.p;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            pm.x1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = eve.q0() instanceof gi7;
        ey9 ey9Var = this.w;
        if (z3) {
            z2 = !eve.I.o();
            this.a = eve.q0();
            ey9Var.setBackgroundColor(-1090519040);
        } else {
            if (!eve.V || "CJz3BZ6YGEYBAAAABboWp6SAv04".equals(eve.I0()) || "qeZWES8rGVIEAAAARfWlK1lnfiI".equals(eve.I0())) {
                if (!"d".equals(eve.I0())) {
                    String I0 = eve.I0();
                    if (!eve.g0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable q0 = eve.q0();
                        this.a = q0;
                        if (q0 instanceof pf0) {
                            ey9Var.setBackgroundColor(570425344);
                        } else if (q0 != null) {
                            ey9Var.setBackgroundColor(-1090519040);
                        } else {
                            ey9Var.setBackgroundColor(-11436898);
                        }
                    }
                }
                ey9Var.setBackgroundColor(-11436898);
            } else {
                zue zueVar = eve.I.m0;
                pf0 pf0Var = (zueVar == null || (i3 = zueVar.d) == 0 || (i4 = zueVar.e) == 0) ? null : new pf0(pf0.c(zueVar.h), new int[]{i3, i4});
                this.a = pf0Var;
                if (pf0Var == null) {
                    this.a = eve.q0();
                }
                if (this.a instanceof pf0) {
                    ey9Var.setBackgroundColor(570425344);
                } else {
                    ey9Var.setBackgroundColor(-1090519040);
                }
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof gi7) {
            gi7 gi7Var = (gi7) drawable;
            int[] iArr = gi7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = eve.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new gi7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (gi7Var.t == null || gi7Var.s >= 0) {
                ey9Var.setBackgroundColor(570425344);
            } else {
                ey9Var.setBackgroundColor(2130706432);
            }
            ((gi7) this.a).t(ey9Var);
        }
        this.x.setText(md6.M0(2131754185, null));
        int i7 = yda.p;
        ImageView imageView = this.I;
        ImageView imageView2 = this.H;
        c6 c6Var = this.e;
        l28 l28Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                c6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            l28Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(jq7.M1);
            c6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            l28Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        l28Var.c(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new j28(this, i, i2, y06Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.e0 = 1.0f;
            h(1.0f);
            p39 p39Var = this.Q;
            p39Var.setScaleX(1.0f);
            p39Var.setScaleY(1.0f);
            p39Var.i();
            p39Var.getAnimatedDrawable().J(38, false, false);
            if (y06Var != null) {
                y06Var.run();
            }
        }
        setOnTouchListener(new a42((byte) 11));
    }

    public final void n(boolean z) {
        if (this.T || getVisibility() != 0) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.r;
        byte b = 1;
        if (!z) {
            if (yda.r > 0) {
                return;
            }
            int i = yda.p;
            l28 l28Var = this.s;
            String sb = i == 0 ? ((StringBuilder) l28Var.d).toString() : i == 1 ? editTextBoldCursor.getText().toString() : "";
            int length = sb.length();
            FrameLayout frameLayout = this.b;
            yx0 yx0Var = yx0.s;
            if (length == 0) {
                yx0Var.a();
                int i2 = -this.f0;
                this.f0 = i2;
                pm.F3(i2, frameLayout, null);
                return;
            }
            if (!yda.g(sb)) {
                yda.r();
                if (yda.r > 0) {
                    d();
                }
                editTextBoldCursor.setText("");
                l28Var.c(true);
                yx0Var.a();
                int i3 = -this.f0;
                this.f0 = i3;
                pm.F3(i3, frameLayout, null);
                Drawable drawable = this.a;
                if (drawable instanceof gi7) {
                    gi7 gi7Var = (gi7) drawable;
                    LinkedList linkedList = this.b0;
                    linkedList.clear();
                    LinkedList linkedList2 = this.c0;
                    linkedList2.clear();
                    eoa eoaVar = this.a0;
                    if (eoaVar == null || !eoaVar.f) {
                        gi7Var.p(true);
                        return;
                    } else {
                        linkedList.offer(new ei7(gi7Var, (byte) 2));
                        linkedList2.offer(Boolean.FALSE);
                        return;
                    }
                }
                return;
            }
        }
        this.T = true;
        k();
        yda.t = 0;
        editTextBoldCursor.clearFocus();
        pm.x1(editTextBoldCursor);
        if (bxh.d() && bxh.a()) {
            try {
                bxh.c().deleteEntry("tmessages_passcode");
            } catch (KeyStoreException e) {
                xc4.g(e, true);
            }
            bxh.c = null;
            bxh.b(false);
        }
        yda.v = false;
        yda.z();
        jq7.e().k(jq7.p0, new Object[0]);
        setOnTouchListener(null);
        o28 o28Var = this.S;
        if (o28Var != null) {
            o28Var.c(this);
        }
        AnimatorSet animatorSet = this.U;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.U = null;
        }
        AnimatorSet animatorSet2 = this.V;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.V = null;
        }
        p39 p39Var = this.Q;
        p39Var.getAnimatedDrawable().L(71);
        p39Var.getAnimatedDrawable().J(37, false, false);
        p39Var.d();
        pm.h3(new e28(this, b));
    }

    public final void o(boolean z) {
        ValueAnimator valueAnimator = this.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.j0 = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), z ? 1.0f : 0.0f);
        this.k0 = ofFloat;
        ofFloat.addUpdateListener(new f28(this, (byte) 1));
        this.k0.addListener(new ph4(this, z, (byte) 18));
        this.k0.setInterpolator(q33.h);
        this.k0.setDuration(320L);
        this.k0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.S1);
        jq7.e().b(this, jq7.q0);
        if (this.i0 == null && (getParent() instanceof View)) {
            this.i0 = new bz5((View) getParent(), false, new w57(this, (byte) 10));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.T = true;
        AnimatorSet animatorSet = this.U;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.V;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.W;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W.cancel();
            this.W = null;
        }
        jq7.e().n(this, jq7.S1);
        jq7.e().n(this, jq7.q0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View rootView = getRootView();
        int height = (rootView.getHeight() - pm.m) - pm.s1(rootView);
        Rect rect = this.R;
        getWindowVisibleDisplayFrame(rect);
        this.K = height - (rect.bottom - rect.top);
        if (yda.p == 1 && (pm.S1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            int intValue = frameLayout.getTag() != null ? ((Integer) frameLayout.getTag()).intValue() : 0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((intValue + layoutParams.height) - (this.K / 2)) - pm.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.l0;
        textView.getLocationInWindow(iArr);
        boolean S1 = pm.S1();
        p39 p39Var = this.Q;
        if (S1 || getContext().getResources().getConfiguration().orientation != 2) {
            int M = iArr[1] - pm.M(100.0f);
            this.P = M;
            p39Var.setTranslationY(M);
        } else {
            int M2 = iArr[1] - pm.M(100.0f);
            this.P = M2;
            p39Var.setTranslationY(M2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        int i4 = pm.q.y;
        int M = pm.M(28.0f);
        int M2 = pm.M(16.0f);
        int M3 = pm.M(60.0f);
        boolean z = !pm.S1() && getContext().getResources().getConfiguration().orientation == 2;
        View view = this.J;
        if (view != null) {
            view.setVisibility(yda.p == 1 ? 0 : 8);
        }
        c6 c6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        p39 p39Var = this.Q;
        if (z) {
            if (yda.p == 0) {
                f2 = 29.0f;
                f3 = size / 2.0f;
            } else {
                f2 = 29.0f;
                f3 = size;
            }
            p39Var.setTranslationX((f3 / 2.0f) - pm.M(f2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.width = yda.p == 0 ? size / 2 : size;
            layoutParams.height = pm.M(180.0f);
            layoutParams.topMargin = qm8.E(140.0f, i4, 2) + (yda.p == 0 ? pm.M(40.0f) : 0);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i4;
            int i5 = size / 2;
            layoutParams2.leftMargin = i5;
            layoutParams2.topMargin = pm.m;
            layoutParams2.width = i5;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) c6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + pm.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            c6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            p39Var.setTranslationX((size / 2.0f) - pm.M(29.0f));
            int i6 = pm.m;
            if (pm.S1()) {
                if (size > pm.M(498.0f)) {
                    i3 = qm8.E(498.0f, size, 2);
                    size = pm.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i4 > pm.M(528.0f)) {
                    i6 = qm8.E(528.0f, i4, 2);
                    i4 = pm.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams4.height = (i4 / 3) + (yda.p == 0 ? pm.M(40.0f) : 0);
            layoutParams4.width = size;
            layoutParams4.topMargin = i6;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i6));
            frameLayout2.setLayoutParams(layoutParams4);
            int i7 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) c6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + pm.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (pm.S1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            c6Var.setLayoutParams(layoutParams5);
            int i8 = i4 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (pm.S1()) {
                layoutParams6.topMargin = (i4 - i8) / 2;
            } else {
                layoutParams6.topMargin = i7;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        int M4 = pm.M(z ? 52.0f : f);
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

    public void setDelegate(o28 o28Var) {
        this.S = o28Var;
    }

    public void j() {
    }

    public void h(float f) {
    }
}
