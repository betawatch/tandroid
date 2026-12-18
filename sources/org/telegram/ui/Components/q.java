package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class q extends FrameLayout implements c6c {
    public AnimatorSet H;
    public final EditTextBoldCursor[] I;
    public final e7 J;
    public final ImageView K;
    public final TextView L;
    public final t7 M;
    public int N;
    public byte O;
    public byte P;
    public int Q;
    public final float[] R;
    public final float[] S;
    public LinearGradient T;
    public boolean U;
    public boolean V;
    public int W;
    public final xp2 a;
    public int a0;
    public final Paint b;
    public float b0;
    public final Paint c;
    public long c0;
    public final Paint d;
    public float d0;
    public final Paint e;
    public float e0;
    public final Drawable f;
    public float f0;
    public float g0;
    public boolean h;
    public f6c h0;
    public int i0;
    public final RectF n;
    public boolean r;
    public Bitmap s;
    public final ColorPicker$RadioButton[] w;
    public final FrameLayout x;
    public final fk2 y;

    public q(Context context, boolean z, xp2 xp2Var) {
        super(context);
        this.n = new RectF();
        this.w = new ColorPicker$RadioButton[4];
        final byte b = 1;
        this.O = (byte) 1;
        this.P = (byte) 1;
        this.R = new float[]{0.0f, 0.0f, 1.0f};
        this.S = new float[3];
        this.b0 = 1.0f;
        this.d0 = 0.0f;
        this.e0 = 1.0f;
        this.f0 = 0.0f;
        this.g0 = 1.0f;
        this.a = xp2Var;
        this.I = new EditTextBoldCursor[2];
        final byte b2 = 0;
        setWillNotDraw(false);
        this.f = context.getResources().getDrawable(R.drawable.knob_shadow).mutate();
        this.d = new Paint(1);
        this.b = new Paint(5);
        this.c = new Paint(5);
        Paint paint = new Paint();
        this.e = paint;
        paint.setColor(301989888);
        setClipChildren(false);
        fk2 fk2Var = new fk2(this, context);
        this.y = fk2Var;
        fk2Var.setOrientation(0);
        addView(fk2Var, zdf.d(-1, 54.0f, 51, 27.0f, -6.0f, 17.0f, 0.0f));
        fk2Var.setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClipChildren(false);
        addView(frameLayout, zdf.d(v18.D2, 30.0f, 49, 72.0f, 1.0f, 0.0f, 0.0f));
        int i = 0;
        while (i < 4) {
            this.w[i] = new ColorPicker$RadioButton(context);
            ColorPicker$RadioButton colorPicker$RadioButton = this.w[i];
            colorPicker$RadioButton.d = this.W == i;
            colorPicker$RadioButton.b(false);
            this.x.addView(this.w[i], zdf.d(30, 30.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.w[i].setOnClickListener(new View.OnClickListener(this) { // from class: tp2
                public final /* synthetic */ q b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b2;
                    q qVar = this.b;
                    switch (b3) {
                        case 0:
                            qVar.d(view);
                            break;
                        default:
                            qVar.M.U(null, null);
                            break;
                    }
                }
            });
            i++;
        }
        int i2 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.I;
            if (i2 >= editTextBoldCursorArr.length) {
                break;
            }
            if (i2 % 2 == 0) {
                editTextBoldCursorArr[i2] = new up2(this, context, i2, b2);
                this.I[i2].setBackgroundDrawable(null);
                this.I[i2].setText("#");
                this.I[i2].setEnabled(false);
                this.I[i2].setFocusable(false);
                this.I[i2].setPadding(0, cm.M(5.0f), 0, cm.M(16.0f));
                this.y.addView(this.I[i2], zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -1));
            } else {
                editTextBoldCursorArr[i2] = new up2(this, context, i2, b);
                this.I[i2].setBackgroundDrawable(null);
                this.I[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
                this.I[i2].setHint("8BC6ED");
                this.I[i2].setPadding(0, cm.M(5.0f), 0, cm.M(16.0f));
                this.y.addView(this.I[i2], zdf.k(0.0f, 0.0f, 0.0f, 0.0f, 71, -1));
                this.I[i2].addTextChangedListener(new p(this, i2));
                this.I[i2].setOnEditorActionListener(new hi(b));
            }
            this.I[i2].setTextSize(1, 16.0f);
            m7c.D(this.I[i2], j6c.B6, this.h0);
            EditTextBoldCursor editTextBoldCursor = this.I[i2];
            int i3 = j6c.A6;
            m7c.X(editTextBoldCursor, i3, this.h0);
            this.I[i2].setCursorColor(j6c.u0(i3, this.h0));
            this.I[i2].setCursorSize(cm.M(18.0f));
            this.I[i2].setCursorWidth(1.5f);
            this.I[i2].setSingleLine(true);
            this.I[i2].setGravity(19);
            this.I[i2].setHeaderHintColor(j6c.u0(j6c.F6, this.h0));
            this.I[i2].setTransformHintToHeader(true);
            this.I[i2].setInputType(524416);
            this.I[i2].setImeOptions(268435462);
            if (i2 == 1) {
                this.I[i2].requestFocus();
            } else if (i2 == 2 || i2 == 3) {
                this.I[i2].setVisibility(8);
            }
            i2++;
        }
        ImageView imageView = new ImageView(getContext());
        this.K = imageView;
        int i4 = j6c.C5;
        w2a c0 = j6c.c0(j6c.u0(i4, this.h0), 1, -1);
        i7c M = m7c.M(i4);
        f6c f6cVar = this.h0;
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, f6cVar);
        imageView.setImageResource(R.drawable.msg_add);
        int i5 = j6c.A6;
        f6c f6cVar2 = this.h0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i5, f6cVar2, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: org.telegram.ui.Components.o
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                q qVar = this.b;
                byte b4 = 1;
                byte b5 = 0;
                switch (b3) {
                    case 0:
                        Property property = View.TRANSLATION_X;
                        Property property2 = View.SCALE_Y;
                        Property property3 = View.SCALE_X;
                        Property property4 = View.ALPHA;
                        xp2 xp2Var2 = qVar.a;
                        e7 e7Var = qVar.J;
                        ImageView imageView2 = qVar.K;
                        ColorPicker$RadioButton[] colorPicker$RadioButtonArr = qVar.w;
                        if (qVar.H == null) {
                            byte b6 = qVar.O;
                            if (b6 == 1) {
                                ColorPicker$RadioButton colorPicker$RadioButton2 = colorPicker$RadioButtonArr[1];
                                if (colorPicker$RadioButton2.e == 0) {
                                    colorPicker$RadioButton2.a(q.c(colorPicker$RadioButtonArr[0].e));
                                }
                                if (qVar.h) {
                                    xp2Var2.c(colorPicker$RadioButtonArr[0].e, 0, true);
                                }
                                xp2Var2.c(colorPicker$RadioButtonArr[1].e, 1, true);
                                qVar.O = (byte) 2;
                            } else if (b6 == 2) {
                                qVar.O = (byte) 3;
                                if (colorPicker$RadioButtonArr[2].e == 0) {
                                    float[] fArr = new float[3];
                                    Color.colorToHSV(colorPicker$RadioButtonArr[0].e, fArr);
                                    float f = fArr[0];
                                    if (f > 180.0f) {
                                        fArr[0] = f - 60.0f;
                                    } else {
                                        fArr[0] = f + 60.0f;
                                    }
                                    colorPicker$RadioButtonArr[2].a(Color.HSVToColor(v18.d4, fArr));
                                }
                                xp2Var2.c(colorPicker$RadioButtonArr[2].e, 2, true);
                            } else if (b6 == 3) {
                                qVar.O = (byte) 4;
                                ColorPicker$RadioButton colorPicker$RadioButton3 = colorPicker$RadioButtonArr[3];
                                if (colorPicker$RadioButton3.e == 0) {
                                    colorPicker$RadioButton3.a(q.c(colorPicker$RadioButtonArr[2].e));
                                }
                                xp2Var2.c(colorPicker$RadioButtonArr[3].e, 3, true);
                            }
                            ArrayList arrayList = new ArrayList();
                            if (qVar.O < qVar.P) {
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property4, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property3, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, fr1.i(qVar.O, 1, cm.M(13.0f), (qVar.O - 1) * cm.M(30.0f))));
                            } else {
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, fr1.i(qVar.O, 1, cm.M(13.0f), (qVar.O - 1) * cm.M(30.0f))));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property4, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f));
                            }
                            if (qVar.O > 1) {
                                if (e7Var.getVisibility() != 0) {
                                    e7Var.setScaleX(0.0f);
                                    e7Var.setScaleY(0.0f);
                                }
                                e7Var.setVisibility(0);
                                arrayList.add(ObjectAnimator.ofFloat(e7Var, (Property<e7, Float>) property4, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(e7Var, (Property<e7, Float>) property3, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(e7Var, (Property<e7, Float>) property2, 1.0f));
                            }
                            colorPicker$RadioButtonArr[qVar.O - 1].callOnClick();
                            qVar.H = new AnimatorSet();
                            qVar.g(qVar.getMeasuredWidth(), arrayList, false);
                            qVar.H.playTogether(arrayList);
                            qVar.H.setDuration(180L);
                            qVar.H.setInterpolator(i83.g);
                            qVar.H.addListener(new vp2(qVar, b5));
                            qVar.H.start();
                            break;
                        }
                        break;
                    default:
                        Property property5 = View.TRANSLATION_X;
                        Property property6 = View.SCALE_Y;
                        Property property7 = View.SCALE_X;
                        Property property8 = View.ALPHA;
                        e7 e7Var2 = qVar.J;
                        ColorPicker$RadioButton[] colorPicker$RadioButtonArr2 = qVar.w;
                        ImageView imageView3 = qVar.K;
                        if (qVar.H == null) {
                            ArrayList arrayList2 = new ArrayList();
                            byte b7 = qVar.O;
                            if (b7 == 2) {
                                qVar.O = (byte) 1;
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var2, (Property<e7, Float>) property8, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var2, (Property<e7, Float>) property7, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var2, (Property<e7, Float>) property6, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property5, 0.0f));
                            } else if (b7 == 3) {
                                qVar.O = (byte) 2;
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property5, cm.M(13.0f) + cm.M(30.0f)));
                            } else if (b7 == 4) {
                                qVar.O = (byte) 3;
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property5, (cm.M(30.0f) << 1) + (cm.M(13.0f) << 1)));
                            }
                            if (qVar.O < qVar.P) {
                                imageView3.setVisibility(0);
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property8, 1.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property7, 1.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property6, 1.0f));
                            } else {
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property8, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property7, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property6, 0.0f));
                            }
                            int i6 = qVar.W;
                            if (i6 != 3) {
                                ColorPicker$RadioButton colorPicker$RadioButton4 = colorPicker$RadioButtonArr2[i6];
                                for (int i7 = i6 + 1; i7 < colorPicker$RadioButtonArr2.length; i7++) {
                                    colorPicker$RadioButtonArr2[i7 - 1] = colorPicker$RadioButtonArr2[i7];
                                }
                                colorPicker$RadioButtonArr2[3] = colorPicker$RadioButton4;
                            }
                            int i8 = qVar.a0;
                            if (i8 < 0 || i8 >= qVar.W) {
                                colorPicker$RadioButtonArr2[qVar.O - 1].callOnClick();
                            } else {
                                colorPicker$RadioButtonArr2[i8].callOnClick();
                            }
                            int i9 = 0;
                            while (i9 < colorPicker$RadioButtonArr2.length) {
                                byte b8 = qVar.O;
                                xp2 xp2Var3 = qVar.a;
                                if (i9 < b8) {
                                    xp2Var3.c(colorPicker$RadioButtonArr2[i9].e, i9, i9 == colorPicker$RadioButtonArr2.length - 1);
                                } else {
                                    xp2Var3.c(0, i9, i9 == colorPicker$RadioButtonArr2.length - 1);
                                }
                                i9++;
                            }
                            qVar.H = new AnimatorSet();
                            qVar.g(qVar.getMeasuredWidth(), arrayList2, true);
                            qVar.H.playTogether(arrayList2);
                            qVar.H.setDuration(180L);
                            qVar.H.setInterpolator(i83.g);
                            qVar.H.addListener(new vp2(qVar, b4));
                            qVar.H.start();
                            break;
                        }
                        break;
                }
            }
        });
        imageView.setContentDescription(on6.M0(2131754479, null));
        addView(imageView, zdf.d(30, 30.0f, 49, 36.0f, 1.0f, 0.0f, 0.0f));
        e7 e7Var = new e7((byte) 1, getContext(), this);
        this.J = e7Var;
        w2a c02 = j6c.c0(j6c.u0(i4, this.h0), 1, -1);
        i7c M2 = m7c.M(i4);
        f6c f6cVar3 = this.h0;
        e7Var.setBackground(c02);
        m7c.j(e7Var, c02, null, M2, f6cVar3);
        e7Var.setImageResource(R.drawable.msg_close);
        m7c.s(e7Var, i5, this.h0, mode);
        e7Var.setAlpha(0.0f);
        e7Var.setScaleX(0.0f);
        e7Var.setScaleY(0.0f);
        e7Var.setScaleType(scaleType);
        e7Var.setVisibility(4);
        e7Var.setOnClickListener(new View.OnClickListener(this) { // from class: org.telegram.ui.Components.o
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                q qVar = this.b;
                byte b4 = 1;
                byte b5 = 0;
                switch (b3) {
                    case 0:
                        Property property = View.TRANSLATION_X;
                        Property property2 = View.SCALE_Y;
                        Property property3 = View.SCALE_X;
                        Property property4 = View.ALPHA;
                        xp2 xp2Var2 = qVar.a;
                        e7 e7Var2 = qVar.J;
                        ImageView imageView2 = qVar.K;
                        ColorPicker$RadioButton[] colorPicker$RadioButtonArr = qVar.w;
                        if (qVar.H == null) {
                            byte b6 = qVar.O;
                            if (b6 == 1) {
                                ColorPicker$RadioButton colorPicker$RadioButton2 = colorPicker$RadioButtonArr[1];
                                if (colorPicker$RadioButton2.e == 0) {
                                    colorPicker$RadioButton2.a(q.c(colorPicker$RadioButtonArr[0].e));
                                }
                                if (qVar.h) {
                                    xp2Var2.c(colorPicker$RadioButtonArr[0].e, 0, true);
                                }
                                xp2Var2.c(colorPicker$RadioButtonArr[1].e, 1, true);
                                qVar.O = (byte) 2;
                            } else if (b6 == 2) {
                                qVar.O = (byte) 3;
                                if (colorPicker$RadioButtonArr[2].e == 0) {
                                    float[] fArr = new float[3];
                                    Color.colorToHSV(colorPicker$RadioButtonArr[0].e, fArr);
                                    float f = fArr[0];
                                    if (f > 180.0f) {
                                        fArr[0] = f - 60.0f;
                                    } else {
                                        fArr[0] = f + 60.0f;
                                    }
                                    colorPicker$RadioButtonArr[2].a(Color.HSVToColor(v18.d4, fArr));
                                }
                                xp2Var2.c(colorPicker$RadioButtonArr[2].e, 2, true);
                            } else if (b6 == 3) {
                                qVar.O = (byte) 4;
                                ColorPicker$RadioButton colorPicker$RadioButton3 = colorPicker$RadioButtonArr[3];
                                if (colorPicker$RadioButton3.e == 0) {
                                    colorPicker$RadioButton3.a(q.c(colorPicker$RadioButtonArr[2].e));
                                }
                                xp2Var2.c(colorPicker$RadioButtonArr[3].e, 3, true);
                            }
                            ArrayList arrayList = new ArrayList();
                            if (qVar.O < qVar.P) {
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property4, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property3, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, fr1.i(qVar.O, 1, cm.M(13.0f), (qVar.O - 1) * cm.M(30.0f))));
                            } else {
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, fr1.i(qVar.O, 1, cm.M(13.0f), (qVar.O - 1) * cm.M(30.0f))));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property4, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property3, 0.0f));
                                arrayList.add(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 0.0f));
                            }
                            if (qVar.O > 1) {
                                if (e7Var2.getVisibility() != 0) {
                                    e7Var2.setScaleX(0.0f);
                                    e7Var2.setScaleY(0.0f);
                                }
                                e7Var2.setVisibility(0);
                                arrayList.add(ObjectAnimator.ofFloat(e7Var2, (Property<e7, Float>) property4, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(e7Var2, (Property<e7, Float>) property3, 1.0f));
                                arrayList.add(ObjectAnimator.ofFloat(e7Var2, (Property<e7, Float>) property2, 1.0f));
                            }
                            colorPicker$RadioButtonArr[qVar.O - 1].callOnClick();
                            qVar.H = new AnimatorSet();
                            qVar.g(qVar.getMeasuredWidth(), arrayList, false);
                            qVar.H.playTogether(arrayList);
                            qVar.H.setDuration(180L);
                            qVar.H.setInterpolator(i83.g);
                            qVar.H.addListener(new vp2(qVar, b5));
                            qVar.H.start();
                            break;
                        }
                        break;
                    default:
                        Property property5 = View.TRANSLATION_X;
                        Property property6 = View.SCALE_Y;
                        Property property7 = View.SCALE_X;
                        Property property8 = View.ALPHA;
                        e7 e7Var22 = qVar.J;
                        ColorPicker$RadioButton[] colorPicker$RadioButtonArr2 = qVar.w;
                        ImageView imageView3 = qVar.K;
                        if (qVar.H == null) {
                            ArrayList arrayList2 = new ArrayList();
                            byte b7 = qVar.O;
                            if (b7 == 2) {
                                qVar.O = (byte) 1;
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var22, (Property<e7, Float>) property8, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var22, (Property<e7, Float>) property7, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(e7Var22, (Property<e7, Float>) property6, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property5, 0.0f));
                            } else if (b7 == 3) {
                                qVar.O = (byte) 2;
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property5, cm.M(13.0f) + cm.M(30.0f)));
                            } else if (b7 == 4) {
                                qVar.O = (byte) 3;
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property5, (cm.M(30.0f) << 1) + (cm.M(13.0f) << 1)));
                            }
                            if (qVar.O < qVar.P) {
                                imageView3.setVisibility(0);
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property8, 1.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property7, 1.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property6, 1.0f));
                            } else {
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property8, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property7, 0.0f));
                                arrayList2.add(ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property6, 0.0f));
                            }
                            int i6 = qVar.W;
                            if (i6 != 3) {
                                ColorPicker$RadioButton colorPicker$RadioButton4 = colorPicker$RadioButtonArr2[i6];
                                for (int i7 = i6 + 1; i7 < colorPicker$RadioButtonArr2.length; i7++) {
                                    colorPicker$RadioButtonArr2[i7 - 1] = colorPicker$RadioButtonArr2[i7];
                                }
                                colorPicker$RadioButtonArr2[3] = colorPicker$RadioButton4;
                            }
                            int i8 = qVar.a0;
                            if (i8 < 0 || i8 >= qVar.W) {
                                colorPicker$RadioButtonArr2[qVar.O - 1].callOnClick();
                            } else {
                                colorPicker$RadioButtonArr2[i8].callOnClick();
                            }
                            int i9 = 0;
                            while (i9 < colorPicker$RadioButtonArr2.length) {
                                byte b8 = qVar.O;
                                xp2 xp2Var3 = qVar.a;
                                if (i9 < b8) {
                                    xp2Var3.c(colorPicker$RadioButtonArr2[i9].e, i9, i9 == colorPicker$RadioButtonArr2.length - 1);
                                } else {
                                    xp2Var3.c(0, i9, i9 == colorPicker$RadioButtonArr2.length - 1);
                                }
                                i9++;
                            }
                            qVar.H = new AnimatorSet();
                            qVar.g(qVar.getMeasuredWidth(), arrayList2, true);
                            qVar.H.playTogether(arrayList2);
                            qVar.H.setDuration(180L);
                            qVar.H.setInterpolator(i83.g);
                            qVar.H.addListener(new vp2(qVar, b4));
                            qVar.H.start();
                            break;
                        }
                        break;
                }
            }
        });
        e7Var.setContentDescription(on6.M0(2131752058, null));
        addView(e7Var, zdf.d(30, 30.0f, 51, 97.0f, 1.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        textView.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        m7c.X(textView, i5, this.h0);
        addView(textView, zdf.d(-2, 36.0f, 53, 0.0f, 3.0f, 14.0f, 0.0f));
        textView.setOnClickListener(new p20(b));
        if (z) {
            t7 t7Var = new t7(context, (s6) null, j6c.u0(i5, this.h0));
            this.M = t7Var;
            t7Var.setLongClickEnabled(false);
            t7Var.setIcon(R.drawable.ic_ab_other);
            t7Var.setContentDescription(on6.M0(2131754834, null));
            t7Var.e(1, R.drawable.msg_edit, on6.M0(2131747403, null));
            t7Var.e(2, R.drawable.msg_share, on6.M0(2131745024, null));
            t7Var.e(3, R.drawable.msg_delete, on6.M0(2131751445, null));
            t7Var.setMenuYOffset(-cm.M(80.0f));
            t7Var.setSubMenuOpenSide(2);
            t7Var.setDelegate(new wf1((Object) this, (byte) 27));
            t7Var.setAdditionalYOffset(cm.M(72.0f));
            t7Var.setTranslationX(cm.M(6.0f));
            w2a c03 = j6c.c0(j6c.u0(i4, this.h0), 1, -1);
            i7c M3 = m7c.M(i4);
            f6c f6cVar4 = this.h0;
            t7Var.setBackground(c03);
            m7c.j(t7Var, c03, null, M3, f6cVar4);
            addView(t7Var, zdf.d(30, 30.0f, 53, 0.0f, 2.0f, 10.0f, 0.0f));
            t7Var.setOnClickListener(new View.OnClickListener(this) { // from class: tp2
                public final /* synthetic */ q b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3 = b;
                    q qVar = this.b;
                    switch (b3) {
                        case 0:
                            qVar.d(view);
                            break;
                        default:
                            qVar.M.U(null, null);
                            break;
                    }
                }
            });
        }
        g(getMeasuredWidth(), null, false);
    }

    public static int c(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float f = fArr[1];
        if (f > 0.5f) {
            fArr[1] = f - 0.15f;
        } else {
            fArr[1] = f + 0.15f;
        }
        float f2 = fArr[0];
        if (f2 > 180.0f) {
            fArr[0] = f2 - 20.0f;
        } else {
            fArr[0] = f2 + 20.0f;
        }
        return Color.HSVToColor(v18.d4, fArr);
    }

    private float getBrightness() {
        return Math.max(this.f0, Math.min(this.R[2], this.g0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColorInner(int i) {
        Color.colorToHSV(i, this.R);
        int d = this.a.d(this.W);
        if (d == 0 || d != i) {
            h();
        }
        this.T = null;
        invalidate();
    }

    public final void b(Canvas canvas, int i, int i2, int i3, boolean z) {
        int M = cm.M(z ? 12.0f : 16.0f);
        Drawable drawable = this.f;
        drawable.setBounds(i - M, i2 - M, i + M, M + i2);
        drawable.draw(canvas);
        Paint paint = this.d;
        paint.setColor(-1);
        float f = i;
        float f2 = i2;
        canvas.drawCircle(f, f2, cm.M(z ? 11.0f : 15.0f), paint);
        paint.setColor(i3);
        canvas.drawCircle(f, f2, cm.M(z ? 9.0f : 13.0f), paint);
    }

    public final void d(View view) {
        ColorPicker$RadioButton colorPicker$RadioButton = (ColorPicker$RadioButton) view;
        int i = 0;
        while (true) {
            ColorPicker$RadioButton[] colorPicker$RadioButtonArr = this.w;
            if (i >= colorPicker$RadioButtonArr.length) {
                int i2 = colorPicker$RadioButton.e;
                setColorInner(i2);
                this.I[1].setText(String.format("%02x%02x%02x", Byte.valueOf((byte) Color.red(i2)), Byte.valueOf((byte) Color.green(i2)), Byte.valueOf((byte) Color.blue(i2))).toUpperCase());
                return;
            }
            ColorPicker$RadioButton colorPicker$RadioButton2 = colorPicker$RadioButtonArr[i];
            boolean z = colorPicker$RadioButton2 == colorPicker$RadioButton;
            colorPicker$RadioButton2.d = z;
            colorPicker$RadioButton2.b(true);
            if (z) {
                this.a0 = this.W;
                this.W = i;
            }
            i++;
        }
    }

    public final void e(int i, int i2) {
        if (!this.r) {
            this.r = true;
            if (this.W == i2) {
                String upperCase = String.format("%02x%02x%02x", Byte.valueOf((byte) Color.red(i)), Byte.valueOf((byte) Color.green(i)), Byte.valueOf((byte) Color.blue(i))).toUpperCase();
                EditTextBoldCursor[] editTextBoldCursorArr = this.I;
                editTextBoldCursorArr[1].setText(upperCase);
                editTextBoldCursorArr[1].setSelection(upperCase.length());
            }
            this.w[i2].a(i);
            this.r = false;
        }
        setColorInner(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i, int i2, int i3, boolean z) {
        if (i != this.N) {
            this.a0 = 0;
            this.W = 0;
            int i4 = 0;
            while (i4 < 4) {
                ColorPicker$RadioButton colorPicker$RadioButton = this.w[i4];
                colorPicker$RadioButton.d = i4 == this.W;
                colorPicker$RadioButton.b(true);
                i4++;
            }
        }
        this.P = i2;
        this.N = i;
        this.h = z;
        this.O = i3;
        ImageView imageView = this.K;
        if (i3 == 1) {
            imageView.setTranslationX(0.0f);
        } else if (i3 == 2) {
            imageView.setTranslationX(cm.M(13.0f) + cm.M(30.0f));
        } else if (i3 == 3) {
            imageView.setTranslationX((cm.M(30.0f) << 1) + (cm.M(13.0f) << 1));
        } else {
            imageView.setTranslationX(le9.y(13.0f, 3, cm.M(30.0f) * 3));
        }
        e7 e7Var = this.J;
        t7 t7Var = this.M;
        if (t7Var != null) {
            if (i == 1) {
                t7Var.setVisibility(0);
            } else {
                t7Var.setVisibility(8);
                e7Var.setTranslationX(0.0f);
            }
        }
        if (i2 <= 1) {
            imageView.setVisibility(8);
            e7Var.setVisibility(8);
        } else {
            if (i3 < i2) {
                imageView.setVisibility(0);
                imageView.setScaleX(1.0f);
                imageView.setScaleY(1.0f);
                imageView.setAlpha(1.0f);
            } else {
                imageView.setVisibility(8);
            }
            if (i3 > 1) {
                e7Var.setVisibility(0);
                e7Var.setScaleX(1.0f);
                e7Var.setScaleY(1.0f);
                e7Var.setAlpha(1.0f);
            } else {
                e7Var.setVisibility(8);
            }
        }
        this.y.invalidate();
        g(getMeasuredWidth(), null, false);
    }

    public final void g(int i, ArrayList arrayList, boolean z) {
        byte b = this.O;
        float f = 30.0f;
        int y = le9.y(13.0f, b - 1, cm.M(30.0f) * b);
        FrameLayout frameLayout = this.x;
        float f2 = frameLayout.getLeft() + y > i - cm.M(this.N == 1 ? 50.0f : 0.0f) ? r7 - r2 : 0.0f;
        Property property = View.TRANSLATION_X;
        float f3 = -f2;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, f3));
        } else {
            frameLayout.setTranslationX(f3);
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ColorPicker$RadioButton[] colorPicker$RadioButtonArr = this.w;
            if (i2 >= colorPicker$RadioButtonArr.length) {
                return;
            }
            boolean z2 = colorPicker$RadioButtonArr[i2].getTag(R.id.index_tag) != null;
            byte b2 = this.O;
            Property property2 = View.SCALE_Y;
            Property property3 = View.SCALE_X;
            float f4 = f;
            Property property4 = View.ALPHA;
            if (i2 < b2) {
                colorPicker$RadioButtonArr[i2].setVisibility(0);
                if (arrayList != null) {
                    if (!z2) {
                        arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], (Property<ColorPicker$RadioButton, Float>) property4, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], (Property<ColorPicker$RadioButton, Float>) property3, 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], (Property<ColorPicker$RadioButton, Float>) property2, 1.0f));
                    }
                    if (z || !(z || i2 == this.O - 1)) {
                        arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], (Property<ColorPicker$RadioButton, Float>) property, i3));
                    } else {
                        colorPicker$RadioButtonArr[i2].setTranslationX(i3);
                    }
                } else {
                    colorPicker$RadioButtonArr[i2].setVisibility(0);
                    if (this.H == null) {
                        colorPicker$RadioButtonArr[i2].setAlpha(1.0f);
                        colorPicker$RadioButtonArr[i2].setScaleX(1.0f);
                        colorPicker$RadioButtonArr[i2].setScaleY(1.0f);
                    }
                    colorPicker$RadioButtonArr[i2].setTranslationX(i3);
                }
                colorPicker$RadioButtonArr[i2].setTag(R.id.index_tag, 1);
            } else {
                if (arrayList == null) {
                    colorPicker$RadioButtonArr[i2].setVisibility(4);
                    if (this.H == null) {
                        colorPicker$RadioButtonArr[i2].setAlpha(0.0f);
                        colorPicker$RadioButtonArr[i2].setScaleX(0.0f);
                        colorPicker$RadioButtonArr[i2].setScaleY(0.0f);
                    }
                } else if (z2) {
                    arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], (Property<ColorPicker$RadioButton, Float>) property4, 0.0f));
                    arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], (Property<ColorPicker$RadioButton, Float>) property3, 0.0f));
                    arrayList.add(ObjectAnimator.ofFloat(colorPicker$RadioButtonArr[i2], (Property<ColorPicker$RadioButton, Float>) property2, 0.0f));
                }
                if (!z) {
                    colorPicker$RadioButtonArr[i2].setTranslationX(i3);
                }
                colorPicker$RadioButtonArr[i2].setTag(R.id.index_tag, null);
            }
            i3 = le9.w(13.0f, cm.M(f4), i3);
            i2++;
            f = f4;
        }
    }

    public int getColor() {
        float[] fArr = this.R;
        float f = fArr[0];
        float[] fArr2 = this.S;
        fArr2[0] = f;
        fArr2[1] = fArr[1];
        fArr2[2] = getBrightness();
        return (Color.HSVToColor(fArr2) & 16777215) | (-16777216);
    }

    public final void h() {
        e7 e7Var = this.J;
        if (e7Var == null) {
            return;
        }
        float f = e7Var.getTag() != null ? 0.0f : this.d0;
        float f2 = e7Var.getTag() != null ? 1.0f : this.e0;
        float[] fArr = this.R;
        float f3 = fArr[2];
        if (f == 0.0f && f2 == 1.0f) {
            this.f0 = 0.0f;
            this.g0 = 1.0f;
            return;
        }
        fArr[2] = 1.0f;
        int HSVToColor = Color.HSVToColor(fArr);
        fArr[2] = f3;
        float B = cm.B(HSVToColor);
        float max = Math.max(0.0f, Math.min(f / B, 1.0f));
        this.f0 = max;
        this.g0 = Math.max(max, Math.min(f2 / B, 1.0f));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.y.invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int M = cm.M(45.0f);
        float f2 = M;
        canvas.drawBitmap(this.s, 0.0f, f2, (Paint) null);
        int height = this.s.getHeight() + M;
        Paint paint = this.e;
        canvas.drawRect(0.0f, f2, getMeasuredWidth(), M + 1, paint);
        canvas.drawRect(0.0f, height - 1, getMeasuredWidth(), height, paint);
        float[] fArr = this.R;
        float f3 = fArr[0];
        float[] fArr2 = this.S;
        fArr2[0] = f3;
        fArr2[1] = fArr[1];
        fArr2[2] = 1.0f;
        int measuredWidth = (int) ((fArr[0] * getMeasuredWidth()) / 360.0f);
        int z = (int) nk4.z(1.0f, fArr[1], this.s.getHeight(), f2);
        if (!this.U) {
            int M2 = cm.M(16.0f);
            float interpolation = i83.g.getInterpolation(this.b0);
            if (measuredWidth < M2) {
                measuredWidth = (int) (((M2 - measuredWidth) * interpolation) + measuredWidth);
            } else if (measuredWidth > getMeasuredWidth() - M2) {
                measuredWidth = (int) (measuredWidth - ((measuredWidth - (getMeasuredWidth() - M2)) * interpolation));
            }
            if (z < M + M2) {
                z = (int) ((interpolation * (r5 - z)) + z);
            } else if (z > (this.s.getHeight() + M) - M2) {
                z = (int) (z - (interpolation * (z - ((this.s.getHeight() + M) - M2))));
            }
        }
        b(canvas, measuredWidth, z, Color.HSVToColor(fArr2), false);
        float M3 = cm.M(22.0f);
        float M4 = cm.M(26.0f) + height;
        float measuredWidth2 = getMeasuredWidth() - cm.M(22.0f);
        float M5 = cm.M(34.0f) + height;
        RectF rectF = this.n;
        rectF.set(M3, M4, measuredWidth2, M5);
        LinearGradient linearGradient = this.T;
        Paint paint2 = this.c;
        if (linearGradient == null) {
            fArr2[2] = this.f0;
            int HSVToColor = Color.HSVToColor(fArr2);
            fArr2[2] = this.g0;
            int HSVToColor2 = Color.HSVToColor(fArr2);
            float f4 = rectF.left;
            float f5 = rectF.top;
            LinearGradient linearGradient2 = new LinearGradient(f4, f5, rectF.right, f5, new int[]{HSVToColor2, HSVToColor}, (float[]) null, Shader.TileMode.CLAMP);
            this.T = linearGradient2;
            paint2.setShader(linearGradient2);
        }
        canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint2);
        if (this.f0 == this.g0) {
            f = 0.5f;
        } else {
            float brightness = getBrightness();
            float f6 = this.f0;
            f = (brightness - f6) / (this.g0 - f6);
        }
        b(canvas, (int) ((rectF.width() * (1.0f - f)) + rectF.left), (int) rectF.centerY(), getColor(), true);
        if (this.U || this.b0 >= 1.0f) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c0;
        this.c0 = elapsedRealtime;
        float f7 = (j / 180.0f) + this.b0;
        this.b0 = f7;
        if (f7 > 1.0f) {
            this.b0 = 1.0f;
        }
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g(getMeasuredWidth(), null, false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (this.Q != i) {
            this.Q = i;
            int M = cm.M(180.0f);
            Bitmap createBitmap = Bitmap.createBitmap(i, M, Bitmap.Config.ARGB_8888);
            float f = i;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            float f2 = M;
            ComposeShader composeShader = new ComposeShader(new LinearGradient(0.0f, M / 3, 0.0f, f2, new int[]{-1, 0}, (float[]) null, tileMode), new LinearGradient(0.0f, 0.0f, f, 0.0f, new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536}, (float[]) null, tileMode), PorterDuff.Mode.MULTIPLY);
            Paint paint = this.b;
            paint.setShader(composeShader);
            new Canvas(createBitmap).drawRect(0.0f, 0.0f, f, f2, paint);
            this.s = createBitmap;
            this.T = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f0, code lost:
    
        if (r12 <= (r5.bottom + cm.M(7.0f))) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (r0 != 2) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0130  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.V = false;
                this.U = false;
                this.c0 = SystemClock.elapsedRealtime();
                invalidate();
            }
            return super.onTouchEvent(motionEvent);
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int M = cm.M(45.0f);
        boolean z = this.U;
        float[] fArr = this.R;
        if (z || (!this.V && y >= M && y <= this.s.getHeight() + M)) {
            if (!this.U) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.U = true;
            this.b0 = 0.0f;
            this.c0 = SystemClock.elapsedRealtime();
            x = Math.max(0, Math.min(x, this.s.getWidth()));
            y = Math.max(M, Math.min(y, this.s.getHeight() + M));
            if (this.f0 == this.g0) {
                f = 0.5f;
            } else {
                float brightness = getBrightness();
                float f2 = this.f0;
                f = (brightness - f2) / (this.g0 - f2);
            }
            fArr[0] = (x * 360.0f) / this.s.getWidth();
            fArr[1] = 1.0f - ((1.0f / this.s.getHeight()) * (y - M));
            h();
            fArr[2] = (this.g0 * f) + ((1.0f - f) * this.f0);
            this.T = null;
        }
        boolean z2 = this.V;
        RectF rectF = this.n;
        if (!z2) {
            if (!this.U) {
                float f3 = x;
                if (f3 >= rectF.left && f3 <= rectF.right) {
                    float f4 = y;
                    if (f4 >= rectF.top - cm.M(7.0f)) {
                    }
                }
            }
            if (this.V && !this.U) {
                return true;
            }
            int color = getColor();
            if (!this.r) {
                int red = Color.red(color);
                int green = Color.green(color);
                int blue = Color.blue(color);
                this.r = true;
                String upperCase = String.format("%02x%02x%02x", Byte.valueOf((byte) red), Byte.valueOf((byte) green), Byte.valueOf((byte) blue)).toUpperCase();
                Editable text = this.I[1].getText();
                text.replace(0, text.length(), upperCase);
                this.w[this.W].a(color);
                this.r = false;
            }
            this.a.c(color, this.W, false);
            invalidate();
            return true;
        }
        float width = 1.0f - ((x - rectF.left) / rectF.width());
        float f5 = width >= 0.0f ? width > 1.0f ? 1.0f : width : 0.0f;
        fArr[2] = (this.g0 * f5) + ((1.0f - f5) * this.f0);
        if (!this.V) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        this.V = true;
        if (this.V) {
        }
        int color2 = getColor();
        if (!this.r) {
        }
        this.a.c(color2, this.W, false);
        invalidate();
        return true;
    }

    public void setHasChanges(boolean z) {
        TextView textView = this.L;
        Object tag = textView.getTag();
        if (z) {
            if (tag != null) {
                return;
            }
        } else if (tag == null) {
            return;
        }
        if (this.J.getTag() == null) {
            textView.setTag(z ? 1 : null);
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            if (z) {
                textView.setVisibility(0);
            }
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z ? 1.0f : 0.0f));
            animatorSet.addListener(new a8((byte) 21, (Object) this, z));
            animatorSet.playTogether(arrayList);
            animatorSet.setDuration(180L);
            animatorSet.start();
        }
    }

    public void setMaxBrightness(float f) {
        this.e0 = f;
        h();
    }

    public void setMinBrightness(float f) {
        this.d0 = f;
        h();
    }

    public void setResourcesProvider(f6c f6cVar) {
        this.h0 = f6cVar;
    }

    @Override // c6c
    public final void updateColors() {
        t7 t7Var = this.M;
        if (t7Var != null) {
            try {
                int u0 = j6c.u0(j6c.A6, this.h0);
                if (u0 != this.i0) {
                    this.i0 = u0;
                    t7Var.setIconColor(u0);
                }
                t7Var.O(j6c.u0(j6c.y8, this.h0), false);
                t7Var.O(j6c.u0(j6c.z8, this.h0), true);
                t7Var.I(j6c.u0(j6c.A8, this.h0));
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        EditTextBoldCursor[] editTextBoldCursorArr = this.I;
        if (editTextBoldCursorArr != null) {
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setCursorColor(j6c.u0(j6c.A6, this.h0));
                    editTextBoldCursorArr[i].setHeaderHintColor(j6c.u0(j6c.F6, this.h0));
                }
            }
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
