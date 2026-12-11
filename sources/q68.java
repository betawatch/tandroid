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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class q68 extends FrameLayout implements nu7 {
    public static final int[] j0 = {R.id.passcode_btn_0, R.id.passcode_btn_1, R.id.passcode_btn_2, R.id.passcode_btn_3, R.id.passcode_btn_4, R.id.passcode_btn_5, R.id.passcode_btn_6, R.id.passcode_btn_7, R.id.passcode_btn_8, R.id.passcode_btn_9, R.id.passcode_btn_backspace, R.id.passcode_btn_fingerprint};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final r45 I;
    public final tm0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final ca9 N;
    public final Rect O;
    public o68 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public zxa U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final ic7 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public f36 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final n68 n;
    public final EditTextBoldCursor r;
    public final l68 s;
    public final f6a w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q68(Context context) {
        super(context);
        int i;
        String M0 = jh6.M0(2131743424, null);
        int i2 = 0;
        this.H = 0;
        r45 r45Var = new r45();
        this.I = r45Var;
        tm0 tm0Var = new tm0(r45Var, r45Var, r45Var);
        this.J = tm0Var;
        lg9 lg9Var = new lg9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new ic7(this, (byte) 6);
        final byte b = 1;
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        f6a f6aVar = new f6a(this, context);
        this.w = f6aVar;
        f6aVar.setWillNotDraw(false);
        addView(f6aVar, b1f.c(-1.0f, -1));
        tm0Var.h = new frc(f6aVar);
        tm0Var.i = f6aVar;
        tm0Var.g = lg9Var;
        ca9 ca9Var = new ca9(context);
        this.N = ca9Var;
        ca9Var.f(R.raw.passcode_lock, 58, 58, null);
        ca9Var.setAutoRepeat(false);
        addView(ca9Var, b1f.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        f6aVar.addView(frameLayout, b1f.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(am.o());
        textView.setAlpha(0.0f);
        TextView l = zr8.l(frameLayout, textView, b1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        f6aVar.addView(l, b1f.e(-2, -2, 17));
        l68 l68Var = new l68(this, context);
        this.s = l68Var;
        frameLayout.addView(l68Var, b1f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(am.M(32.0f));
        frameLayout.addView(editTextBoldCursor, b1f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 18));
        editTextBoldCursor.addTextChangedListener(new rl6(this, (byte) 7));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new b68((byte) 1));
        ImageView imageView = new ImageView(context);
        this.E = imageView;
        imageView.setImageResource(R.drawable.passcode_check);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView, b1f.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView.setContentDescription(jh6.M0(2131751313, null));
        final Object[] objArr = 0 == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: g68
            public final /* synthetic */ q68 b;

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
                q68 q68Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b2 = objArr;
                q68 q68Var2 = this.b;
                switch (b2) {
                    case 0:
                        q68Var2.n(false);
                        break;
                    case 1:
                        q68Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = q68Var2.W;
                        LinkedList linkedList5 = q68Var2.V;
                        l68 l68Var2 = q68Var2.s;
                        if (q68Var2.g0 && !q68Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q68Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) l68Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) l68Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) l68Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            l68Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            lf4.g(e, true);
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
                                            q68 q68Var3 = q68Var2;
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
                                                fArr5[0] = l68Var2.c(i7);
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
                                                float c = l68Var2.c(i7);
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = c;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            q68Var2 = q68Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, l68Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, l68Var2.c(i8)));
                                        }
                                        og0 og0Var = (og0) l68Var2.f;
                                        if (og0Var != null) {
                                            am.r(og0Var);
                                            l68Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) l68Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        l68Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) l68Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) l68Var2.e).addListener(new k68(l68Var2, (byte) 1));
                                        ((AnimatorSet) l68Var2.e).start();
                                        ((q68) l68Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            q68 q68Var4 = q68Var;
                            if (intValue != 11) {
                                Drawable drawable = q68Var4.a;
                                if (drawable instanceof xm7) {
                                    xm7 xm7Var = (xm7) drawable;
                                    xm7Var.A = null;
                                    xm7Var.z();
                                    float f = xm7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            xm7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        xm7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            q68Var4.a(xm7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new jx6((Object) q68Var4, z3, (Object) xm7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new or7((byte) 4));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) l68Var2.d).length() == 4) {
                                q68Var4.n(z);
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
        frameLayout.addView(imageView2, b1f.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView2.setContentDescription(jh6.M0(2131754877, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: g68
            public final /* synthetic */ q68 b;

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
                q68 q68Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b2 = b;
                q68 q68Var2 = this.b;
                switch (b2) {
                    case 0:
                        q68Var2.n(false);
                        break;
                    case 1:
                        q68Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = q68Var2.W;
                        LinkedList linkedList5 = q68Var2.V;
                        l68 l68Var2 = q68Var2.s;
                        if (q68Var2.g0 && !q68Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    l68Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q68Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) l68Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) l68Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) l68Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            l68Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            lf4.g(e, true);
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
                                            q68 q68Var3 = q68Var2;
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
                                                fArr5[0] = l68Var2.c(i7);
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
                                                float c = l68Var2.c(i7);
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = c;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            q68Var2 = q68Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, l68Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, l68Var2.c(i8)));
                                        }
                                        og0 og0Var = (og0) l68Var2.f;
                                        if (og0Var != null) {
                                            am.r(og0Var);
                                            l68Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) l68Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        l68Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) l68Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) l68Var2.e).addListener(new k68(l68Var2, (byte) 1));
                                        ((AnimatorSet) l68Var2.e).start();
                                        ((q68) l68Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    q68Var = q68Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            q68 q68Var4 = q68Var;
                            if (intValue != 11) {
                                Drawable drawable = q68Var4.a;
                                if (drawable instanceof xm7) {
                                    xm7 xm7Var = (xm7) drawable;
                                    xm7Var.A = null;
                                    xm7Var.z();
                                    float f = xm7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            xm7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        xm7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            q68Var4.a(xm7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new jx6((Object) q68Var4, z3, (Object) xm7Var, (byte) 6));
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
                                            Collections.sort(arrayList5, new or7((byte) 4));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) l68Var2.d).length() == 4) {
                                q68Var4.n(z);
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
        frameLayout.addView(view, b1f.a(-1.0f, 1.0f / am.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        f6aVar.addView(frameLayout2, b1f.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, b1f.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, b1f.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(am.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = zr8.l(frameLayout3, textView2, b1f.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, b1f.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            n68 n68Var = new n68(context);
            n7f.b(n68Var, 0.15f, 1.5f);
            n68Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                n68Var.setBackground(f(n68Var));
                int M = am.M(30.0f);
                n68Var.setForeground(jwb.i0(M, M, M, M, 0, 654311423, 654311423));
                n68Var.setImage(R.drawable.filled_clear);
                n68Var.setOnLongClickListener(new xt(this, (byte) 7));
                n68Var.setContentDescription(jh6.M0(2131754916, null));
                n68Var.setNextFocusForwardId(R.id.passcode_btn_0);
                n68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
            } else if (i2 == 10) {
                this.n = n68Var;
                n68Var.setBackground(f(n68Var));
                int M2 = am.M(30.0f);
                n68Var.setForeground(jwb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                n68Var.setContentDescription(jh6.M0(2131754877, null));
                n68Var.setImage(R.drawable.fingerprint);
                n68Var.setNextFocusForwardId(R.id.passcode_btn_1);
                n68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_1);
            } else {
                n68Var.setBackground(f(n68Var));
                int M3 = am.M(30.0f);
                n68Var.setForeground(jwb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                n68Var.setContentDescription(i2 + "");
                n68Var.setNum(i2);
                if (i2 == 0) {
                    n68Var.setNextFocusForwardId(R.id.passcode_btn_backspace);
                    n68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_backspace);
                } else if (i2 != 9) {
                    int i3 = iArr[i2 + 1];
                    n68Var.setNextFocusForwardId(i3);
                    n68Var.setAccessibilityTraversalBefore(i3);
                } else if (g()) {
                    n68Var.setNextFocusForwardId(R.id.passcode_btn_fingerprint);
                    n68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_fingerprint);
                } else {
                    n68Var.setNextFocusForwardId(R.id.passcode_btn_0);
                    n68Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
                }
            }
            n68Var.setId(iArr[i2]);
            final byte b2 = 2;
            n68Var.setOnClickListener(new View.OnClickListener(this) { // from class: g68
                public final /* synthetic */ q68 b;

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
                    q68 q68Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    int i4;
                    boolean z3;
                    boolean z4;
                    byte b22 = b2;
                    q68 q68Var2 = this.b;
                    switch (b22) {
                        case 0:
                            q68Var2.n(false);
                            break;
                        case 1:
                            q68Var2.b();
                            break;
                        default:
                            LinkedList linkedList4 = q68Var2.W;
                            LinkedList linkedList5 = q68Var2.V;
                            l68 l68Var2 = q68Var2.s;
                            if (q68Var2.g0 && !q68Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                int i5 = 4;
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        l68Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q68Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) l68Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        ArrayList arrayList2 = (ArrayList) l68Var2.b;
                                        z = false;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) l68Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            q68Var = q68Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                l68Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                lf4.g(e, true);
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
                                                q68 q68Var3 = q68Var2;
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
                                                    fArr5[0] = l68Var2.c(i7);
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
                                                    float c = l68Var2.c(i7);
                                                    i4 = i7;
                                                    float[] fArr10 = new float[i32];
                                                    fArr10[0] = c;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                                } else {
                                                    i4 = i7;
                                                }
                                                i7 = i4 + 1;
                                                linkedList5 = linkedList3;
                                                q68Var2 = q68Var3;
                                                i5 = 4;
                                                i6 = 1;
                                            }
                                            q68Var = q68Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i8 = 0; i8 < length; i8++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, l68Var2.c(i8)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, l68Var2.c(i8)));
                                            }
                                            og0 og0Var = (og0) l68Var2.f;
                                            if (og0Var != null) {
                                                am.r(og0Var);
                                                l68Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) l68Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            l68Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) l68Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) l68Var2.e).addListener(new k68(l68Var2, (byte) 1));
                                            ((AnimatorSet) l68Var2.e).start();
                                            ((q68) l68Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        q68Var = q68Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                q68 q68Var4 = q68Var;
                                if (intValue != 11) {
                                    Drawable drawable = q68Var4.a;
                                    if (drawable instanceof xm7) {
                                        xm7 xm7Var = (xm7) drawable;
                                        xm7Var.A = null;
                                        xm7Var.z();
                                        float f = xm7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                xm7Var.y();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            xm7Var.x(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                q68Var4.a(xm7Var);
                                            } else {
                                                ?? r3 = linkedList2;
                                                r3.offer(new jx6((Object) q68Var4, z3, (Object) xm7Var, (byte) 6));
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
                                                Collections.sort(arrayList5, new or7((byte) 4));
                                                int size2 = arrayList5.size();
                                                for (?? r32 = z; r32 < size2; r32++) {
                                                    r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) l68Var2.d).length() == 4) {
                                    q68Var4.n(z);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.f.add(n68Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), b1f.e(60, 60, 51));
        }
        c();
    }

    public final void a(xm7 xm7Var) {
        zxa zxaVar = this.U;
        if (zxaVar != null && zxaVar.f) {
            zxaVar.d();
        }
        eo4 eo4Var = new eo4(0.0f);
        xm7Var.A = new e68((Object) eo4Var, (byte) 0);
        xm7Var.z();
        zxa zxaVar2 = new zxa(eo4Var);
        zxaVar2.m = kq1.l(100.0f, 300.0f, 1.0f);
        this.U = zxaVar2;
        zxaVar2.a(new g31(this, xm7Var, (byte) 4));
        this.U.b(new p20(xm7Var, (byte) 9));
        this.U.h();
    }

    public final void b() {
        Activity X;
        s68 s68Var;
        if (this.Q || (X = am.X(getContext())) == null || this.n.getVisibility() != 0 || a.x) {
            return;
        }
        byte b = 1;
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            ArrayList arrayList = launchActivity.A0;
            if (!arrayList.isEmpty() || (s68Var = launchActivity.z0) == null) {
                if (j10.g(1, arrayList) != this) {
                    return;
                }
            } else if (this != s68Var.b) {
                return;
            }
        }
        try {
            if (new pk0(new ok0(getContext(), (byte) 0)).a(15) == 0 && jue.d() && !jue.a()) {
                ou9 ou9Var = new ou9(LaunchActivity.I1, sd.g(getContext()), new bq0(this, b));
                sk0 sk0Var = new sk0();
                sk0Var.a = jh6.M0(2131743424, null);
                sk0Var.c = jh6.M0(2131743366, null);
                sk0Var.d = (byte) 15;
                ou9Var.q(sk0Var.a(), null);
                o(false);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void c() {
        boolean g = g();
        int i = g ? 0 : 8;
        n68 n68Var = this.n;
        n68Var.setVisibility(i);
        if (uma.q == 1) {
            this.F.setVisibility(n68Var.getVisibility());
        }
        this.c.setText(jh6.M0(uma.q == 1 ? 2131751075 : g ? 2131751076 : 2131751077, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > uma.t) {
            long j = uma.s - (elapsedRealtime - uma.t);
            uma.s = j;
            if (j < 0) {
                uma.s = 0L;
            }
        }
        uma.t = elapsedRealtime;
        uma.x();
        long j2 = uma.s;
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        ic7 ic7Var = this.d0;
        TextView textView = this.y;
        if (j2 <= 0) {
            am.r(ic7Var);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                frameLayout.setVisibility(0);
                o(true);
                if (uma.q == 1) {
                    am.H3(editTextBoldCursor);
                    return;
                }
                return;
            }
            return;
        }
        int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
        if (max != this.e0) {
            textView.setText(jh6.a0(null, null, 2131743609, jh6.G(max, "Seconds", new Object[0])));
            this.e0 = max;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            frameLayout.setVisibility(4);
            o(false);
            am.w1(editTextBoldCursor);
        }
        am.r(ic7Var);
        am.g3(ic7Var, 100L);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && uma.w) {
                b();
                return;
            }
            return;
        }
        if (i != ru7.q0 || objArr[0] == this) {
            return;
        }
        setVisibility(8);
        j();
    }

    public final void e() {
        l68 l68Var = this.s;
        boolean z = l68Var == null || ((StringBuilder) l68Var.d).length() > 0;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            zr8.t(frameLayout.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f), r63.h, 320L);
        }
    }

    public final p68 f(n68 n68Var) {
        xm0 xm0Var = new xm0(null);
        xm0Var.e = new mt7((byte) 24);
        if (Build.VERSION.SDK_INT < 29) {
            xm0Var.d(1308622847, 1308622847);
            xm0Var.c(452984831, 452984831);
            float O = am.O(1.0f);
            float O2 = am.O(0.6666667f);
            xm0Var.f = O;
            xm0Var.h = O2;
        }
        rm0 c = this.J.c(n68Var, xm0Var, true);
        c.s(am.M(30.0f));
        return new p68(c);
    }

    public final boolean g() {
        if (am.X(getContext()) != null && uma.C) {
            try {
                Context context = a.b;
                if (nl4.b(context) && nl4.a(context) && jue.d()) {
                    if (!jue.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                lf4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        f36 f36Var = this.f0;
        if (f36Var == null || !f36Var.c()) {
            return true;
        }
        am.w1(this.r);
        return false;
    }

    public final void k() {
        am.r(this.d0);
    }

    public final void l() {
        if (this.Q) {
            return;
        }
        d();
        if (this.y.getVisibility() != 0) {
            if (uma.q == 1) {
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    am.H3(editTextBoldCursor);
                }
                am.g3(new d68(this, (byte) 0), 200L);
            }
            b();
        }
    }

    public final void m(boolean z, int i, int i2, ti5 ti5Var) {
        View currentFocus;
        boolean z2;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = am.X(getContext());
        int i5 = uma.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            am.w1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = jwb.r0() instanceof xm7;
        f6a f6aVar = this.w;
        if (z3) {
            z2 = !jwb.I.o();
            this.a = jwb.r0();
            f6aVar.setBackgroundColor(-1090519040);
        } else {
            if (!jwb.V || "CJz3BZ6YGEYBAAAABboWp6SAv04".equals(jwb.J0()) || "qeZWES8rGVIEAAAARfWlK1lnfiI".equals(jwb.J0())) {
                if (!"d".equals(jwb.J0())) {
                    String J0 = jwb.J0();
                    if (!jwb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(J0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(J0)) {
                        Drawable r0 = jwb.r0();
                        this.a = r0;
                        if (r0 instanceof gf0) {
                            f6aVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            f6aVar.setBackgroundColor(-1090519040);
                        } else {
                            f6aVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                f6aVar.setBackgroundColor(-11436898);
            } else {
                dwb dwbVar = jwb.I.j0;
                gf0 gf0Var = (dwbVar == null || (i3 = dwbVar.d) == 0 || (i4 = dwbVar.e) == 0) ? null : new gf0(gf0.c(dwbVar.h), new int[]{i3, i4});
                this.a = gf0Var;
                if (gf0Var == null) {
                    this.a = jwb.r0();
                }
                if (this.a instanceof gf0) {
                    f6aVar.setBackgroundColor(570425344);
                } else {
                    f6aVar.setBackgroundColor(-1090519040);
                }
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof xm7) {
            xm7 xm7Var = (xm7) drawable;
            int[] iArr = xm7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = jwb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new xm7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (xm7Var.t == null || xm7Var.s >= 0) {
                f6aVar.setBackgroundColor(570425344);
            } else {
                f6aVar.setBackgroundColor(2130706432);
            }
            ((xm7) this.a).s(f6aVar);
        }
        this.x.setText(jh6.M0(2131754217, null));
        int i7 = uma.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        l68 l68Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            l68Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(ru7.M1);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            l68Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        l68Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new j68(this, i, i2, ti5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            ca9 ca9Var = this.N;
            ca9Var.setScaleX(1.0f);
            ca9Var.setScaleY(1.0f);
            ca9Var.i();
            ca9Var.getAnimatedDrawable().J(38, false, false);
            if (ti5Var != null) {
                ti5Var.run();
            }
        }
        setOnTouchListener(new y52((byte) 11));
    }

    public final void n(boolean z) {
        if (this.Q || getVisibility() != 0) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.r;
        byte b = 1;
        if (!z) {
            if (uma.s > 0) {
                return;
            }
            int i = uma.q;
            l68 l68Var = this.s;
            String sb = i == 0 ? ((StringBuilder) l68Var.d).toString() : i == 1 ? editTextBoldCursor.getText().toString() : "";
            int length = sb.length();
            FrameLayout frameLayout = this.b;
            gy0 gy0Var = gy0.s;
            if (length == 0) {
                gy0Var.a();
                int i2 = -this.c0;
                this.c0 = i2;
                am.D3(i2, frameLayout, null);
                return;
            }
            if (!uma.g(sb)) {
                uma.r();
                if (uma.s > 0) {
                    d();
                }
                editTextBoldCursor.setText("");
                l68Var.b(true);
                gy0Var.a();
                int i3 = -this.c0;
                this.c0 = i3;
                am.D3(i3, frameLayout, null);
                Drawable drawable = this.a;
                if (drawable instanceof xm7) {
                    xm7 xm7Var = (xm7) drawable;
                    LinkedList linkedList = this.V;
                    linkedList.clear();
                    LinkedList linkedList2 = this.W;
                    linkedList2.clear();
                    zxa zxaVar = this.U;
                    if (zxaVar == null || !zxaVar.f) {
                        xm7Var.o(true);
                        return;
                    } else {
                        linkedList.offer(new vm7(xm7Var, (byte) 2));
                        linkedList2.offer(Boolean.FALSE);
                        return;
                    }
                }
                return;
            }
        }
        this.Q = true;
        k();
        uma.u = 0;
        editTextBoldCursor.clearFocus();
        am.w1(editTextBoldCursor);
        if (jue.d() && jue.a()) {
            try {
                jue.c().deleteEntry("tmessages_passcode");
            } catch (KeyStoreException e) {
                lf4.g(e, true);
            }
            jue.c = null;
            jue.b(false);
        }
        uma.w = false;
        uma.x();
        ru7.e().k(ru7.p0, new Object[0]);
        setOnTouchListener(null);
        o68 o68Var = this.P;
        if (o68Var != null) {
            o68Var.b(this);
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
        ca9 ca9Var = this.N;
        ca9Var.getAnimatedDrawable().L(71);
        ca9Var.getAnimatedDrawable().J(37, false, false);
        ca9Var.d();
        am.f3(new d68(this, b));
    }

    public final void o(boolean z) {
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g0 = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new f68(this, (byte) 1));
        this.h0.addListener(new ri4((byte) 19, this, z));
        this.h0.setInterpolator(r63.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.S1);
        ru7.e().b(this, ru7.q0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new f36((View) getParent(), false, new vn7(this, (byte) 8));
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
        ru7.e().n(this, ru7.S1);
        ru7.e().n(this, ru7.q0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View rootView = getRootView();
        int height = (rootView.getHeight() - am.m) - am.r1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (uma.q == 1 && (am.R1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            int intValue = frameLayout.getTag() != null ? ((Integer) frameLayout.getTag()).intValue() : 0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((intValue + layoutParams.height) - (this.H / 2)) - am.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean R1 = am.R1();
        ca9 ca9Var = this.N;
        if (R1 || getContext().getResources().getConfiguration().orientation != 2) {
            int M = iArr[1] - am.M(100.0f);
            this.M = M;
            ca9Var.setTranslationY(M);
        } else {
            int M2 = iArr[1] - am.M(100.0f);
            this.M = M2;
            ca9Var.setTranslationY(M2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        int i4 = am.q.y;
        int M = am.M(28.0f);
        int M2 = am.M(16.0f);
        int M3 = am.M(60.0f);
        boolean z = !am.R1() && getContext().getResources().getConfiguration().orientation == 2;
        View view = this.G;
        if (view != null) {
            view.setVisibility(uma.q == 1 ? 0 : 8);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        ca9 ca9Var = this.N;
        if (z) {
            if (uma.q == 0) {
                f2 = 29.0f;
                f3 = size / 2.0f;
            } else {
                f2 = 29.0f;
                f3 = size;
            }
            ca9Var.setTranslationX((f3 / 2.0f) - am.M(f2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.width = uma.q == 0 ? size / 2 : size;
            layoutParams.height = am.M(180.0f);
            layoutParams.topMargin = zr8.E(140.0f, i4, 2) + (uma.q == 0 ? am.M(40.0f) : 0);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i4;
            int i5 = size / 2;
            layoutParams2.leftMargin = i5;
            layoutParams2.topMargin = am.m;
            layoutParams2.width = i5;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + am.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            ca9Var.setTranslationX((size / 2.0f) - am.M(29.0f));
            int i6 = am.m;
            if (am.R1()) {
                if (size > am.M(498.0f)) {
                    i3 = zr8.E(498.0f, size, 2);
                    size = am.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i4 > am.M(528.0f)) {
                    i6 = zr8.E(528.0f, i4, 2);
                    i4 = am.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams4.height = (i4 / 3) + (uma.q == 0 ? am.M(40.0f) : 0);
            layoutParams4.width = size;
            layoutParams4.topMargin = i6;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i6));
            frameLayout2.setLayoutParams(layoutParams4);
            int i7 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + am.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (am.R1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i8 = i4 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (am.R1()) {
                layoutParams6.topMargin = (i4 - i8) / 2;
            } else {
                layoutParams6.topMargin = i7;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        int M4 = am.M(z ? 52.0f : f);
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

    public void setDelegate(o68 o68Var) {
        this.P = o68Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
