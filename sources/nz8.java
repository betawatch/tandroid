// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class nz8 extends LinearLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public final wue a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final lj2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public nz8(Context context, wue wueVar) {
        super(context);
        this.c = new TextView[2];
        this.f = new ViewGroup[7];
        this.h = new TextView[7];
        this.n = new TextView[7][];
        this.x = 1;
        this.y = 0;
        this.H = true;
        this.a = wueVar;
        setOrientation(1);
        setClipChildren(false);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            if (i == 0) {
                ViewGroup yi8Var = new yi8(context, (byte) 5);
                yi8Var.setMinimumHeight(pm.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setGravity(rf6.a0 ? 5 : 3);
                textView.setTextSize(1, 16.0f);
                yi8Var.addView(textView, g2i.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i] = new TextView(context);
                this.h[i].setGravity(rf6.a0 ? 5 : 3);
                this.h[i].setTextSize(1, 13.0f);
                bwe.X(this.h[i], ave.t6, wueVar);
                yi8Var.addView(this.h[i], g2i.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i] = new TextView[2];
                for (int i3 = 0; i3 < 2; i3++) {
                    this.n[i][i3] = new TextView(context);
                    this.n[i][i3].setTextSize(1, 14.0f);
                    bwe.X(this.n[i][i3], ave.t6, wueVar);
                    this.n[i][i3].setGravity(rf6.a0 ? 3 : 5);
                    this.s.addView(this.n[i][i3], g2i.i(-1.0f, -1.0f, ws7.D1, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i4 = 0; i4 < 2; i4++) {
                    this.c[i4] = new TextView(context);
                    this.c[i4].setTextSize(1, 14.0f);
                    bwe.X(this.c[i4], ave.t6, wueVar);
                    this.c[i4].setGravity(rf6.a0 ? 3 : 5);
                    this.s.addView(this.c[i4], g2i.i(-1.0f, -1.0f, ws7.D1, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(R.drawable.arrow_more);
                bwe.s(imageView, ave.t6, wueVar, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, g2i.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(g2i.z(-1.0f), g2i.z(-1.0f), Gravity.getAbsoluteGravity(ws7.D1, rf6.a0 ? 1 : 0)));
                lj2 lj2Var = new lj2(context);
                this.r = lj2Var;
                lj2Var.getDrawable().M = true;
                lj2Var.setTextSize(pm.M(13.0f));
                lj2Var.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
                lj2Var.setGravity(rf6.a0 ? 3 : 5);
                int M = pm.M(8.0f);
                int i5 = ave.i6;
                int u0 = ave.u0(i5, wueVar);
                RectF rectF = ProfileActivity.o7;
                int q1 = ave.q1(0.1f, u0);
                int q12 = ave.q1(0.22f, ave.u0(i5, wueVar));
                lj2Var.setBackground(ave.h0(M, M, M, M, q1, q12, q12));
                lj2Var.setTextColor(ave.u0(i5, wueVar));
                lj2Var.getDrawable().B = 0.6f;
                lj2Var.setVisibility(8);
                this.w.addView(lj2Var, g2i.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, g2i.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                yi8Var.addView(frameLayout, g2i.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i] = yi8Var;
                addView(yi8Var, g2i.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup j = dd8.j(context, 0);
                this.h[i] = new TextView(context);
                this.h[i].setTextSize(1, 14.0f);
                bwe.X(this.h[i], ave.A6, wueVar);
                this.h[i].setGravity(rf6.a0 ? 5 : 3);
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.n[i] = new TextView[2];
                for (int i6 = 0; i6 < 2; i6++) {
                    this.n[i][i6] = new TextView(context);
                    this.n[i][i6].setTextSize(1, 14.0f);
                    bwe.X(this.n[i][i6], ave.t6, wueVar);
                    this.n[i][i6].setGravity(rf6.a0 ? 3 : 5);
                    frameLayout2.addView(this.n[i][i6], g2i.e(-1, -1, ws7.D1));
                }
                if (rf6.a0) {
                    j.addView(frameLayout2, g2i.r(-2, -1, 51));
                    j.addView(this.h[i], g2i.r(-1, -1, 53));
                } else {
                    j.addView(this.h[i], g2i.r(-2, -1, 51));
                    j.addView(frameLayout2, g2i.r(-1, -1, 53));
                }
                this.f[i] = j;
                addView(j, g2i.u(-1.0f, -2.0f, 51, 18.0f, i == 1 ? 1.0f : 11.66f, 28.0f, i == 6 ? 16.66f : 0.0f));
            }
            i++;
        }
        setWillNotDraw(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0229, code lost:
    
        if (r3 == 1439) goto L116;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018a  */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [int] */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [int] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(rnb rnbVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i;
        boolean z5;
        float f;
        boolean z6;
        boolean z7;
        ArrayList[] arrayListArr;
        int i2;
        ArrayList arrayList;
        lj2 lj2Var;
        int i3;
        int i4;
        int i5;
        boolean z8;
        boolean z9;
        ArrayList[] arrayListArr2;
        boolean z10;
        float f2;
        boolean z11 = z;
        this.J = z11;
        this.I = z3;
        if (rnbVar != null) {
            boolean z12 = true;
            if (!rnbVar.weekly_open.isEmpty()) {
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i6 < rnbVar.weekly_open.size()) {
                        qnb qnbVar = rnbVar.weekly_open.get(i6);
                        if (qnbVar.start_minute > i7 + 1) {
                            break;
                        }
                        i7 = qnbVar.end_minute;
                        i6++;
                    } else if (i7 >= 10079) {
                        z4 = true;
                    }
                }
            }
            z4 = false;
            if (z4) {
                this.J = false;
                z11 = false;
                i = 8;
            } else {
                i = 0;
            }
            ImageView imageView = this.d;
            imageView.setVisibility(i);
            this.w.setTranslationX(z4 ? pm.M(11.0f) : 0.0f);
            l1d a = zze.b(zhf.w0).a(rnbVar.timezone_id);
            Calendar calendar = Calendar.getInstance();
            int offset = ((calendar.getTimeZone().getOffset(System.currentTimeMillis()) / 1000) - (a == null ? 0 : a.utc_offset)) / 60;
            int i8 = (offset == 0 || z4) ? 8 : 0;
            lj2 lj2Var2 = this.r;
            lj2Var2.setVisibility(i8);
            boolean z13 = offset == 0 ? false : z2;
            invalidate();
            boolean z14 = this.H;
            TextView[] textViewArr = this.c;
            int i9 = 60;
            TextView[][] textViewArr2 = this.n;
            if (z14) {
                textViewArr[0].setAlpha((z11 || z13) ? 0.0f : 1.0f);
                textViewArr[1].setAlpha((z11 || !z13) ? 0.0f : 1.0f);
                imageView.setRotation(z11 ? 180.0f : 0.0f);
                z5 = false;
            } else {
                ViewPropertyAnimator duration = textViewArr[0].animate().alpha((z11 || z13) ? 0.0f : 1.0f).setDuration(320L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                ViewPropertyAnimator animate = textViewArr[1].animate();
                if (z11 || !z13) {
                    z5 = false;
                    f = 0.0f;
                } else {
                    z5 = false;
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(320L).setInterpolator(t43Var).start();
                textViewArr2[z5 ? 1 : 0][z5 ? 1 : 0].animate().alpha(z11 ? 1.0f : 0.0f).setDuration(320L).setInterpolator(t43Var).start();
                textViewArr2[z5 ? 1 : 0][1].animate().alpha(z11 ? 1.0f : 0.0f).setDuration(320L).setInterpolator(t43Var).start();
                imageView.animate().rotation(z11 ? 180.0f : 0.0f).setDuration(320L).setInterpolator(t43Var).start();
            }
            for (?? r4 = z5; r4 < textViewArr2.length; r4++) {
                ?? r6 = z5;
                while (true) {
                    TextView[] textViewArr3 = textViewArr2[r4];
                    if (r6 < textViewArr3.length) {
                        if (r4 != 0 || z11) {
                            if ((r6 == z12 ? z12 : z5) == z13) {
                                f2 = 1.0f;
                                if (this.H) {
                                    textViewArr3[r6].animate().alpha(f2).setDuration(320L).setInterpolator(t43.h).start();
                                } else {
                                    textViewArr3[r6].setAlpha(f2);
                                }
                                z12 = true;
                                r6++;
                            }
                        }
                        f2 = 0.0f;
                        if (this.H) {
                        }
                        z12 = true;
                        r6++;
                    }
                }
                z12 = true;
            }
            lj2Var2.c(rf6.M0(z13 ? 2131752673 : 2131752674, null), (rf6.a0 || this.H) ? z5 : true, true);
            this.H = z5;
            ArrayList[] k0 = xz7.k0(new ArrayList(rnbVar.weekly_open));
            int i10 = (calendar.get(7) + 5) % 7;
            int i11 = calendar.get(11);
            int i12 = calendar.get(12);
            ArrayList arrayList2 = new ArrayList(rnbVar.weekly_open);
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int i13 = 0;
            boolean z15 = z4;
            while (i13 < arrayList2.size()) {
                qnb qnbVar2 = (qnb) arrayList2.get(i13);
                qnb qnbVar3 = new qnb();
                if (offset != 0) {
                    int i14 = qnbVar2.start_minute;
                    z8 = z11;
                    int i15 = i14 % 1440;
                    int i16 = qnbVar2.end_minute;
                    z10 = z15;
                    int i17 = (i16 - i14) + i15;
                    z9 = z10;
                    if (i15 == 0) {
                        arrayListArr2 = k0;
                        if (i17 != 1440) {
                            z10 = z10;
                        }
                        qnbVar3.start_minute = i14;
                        qnbVar3.end_minute = i16;
                        arrayList3.add(qnbVar3);
                        i13++;
                        z11 = z8;
                        k0 = arrayListArr2;
                        z15 = z10;
                    }
                } else {
                    z8 = z11;
                    z9 = z15;
                }
                arrayListArr2 = k0;
                z10 = z9;
                qnbVar3.start_minute = qnbVar2.start_minute + offset;
                qnbVar3.end_minute = qnbVar2.end_minute + offset;
                arrayList3.add(qnbVar3);
                int i18 = qnbVar3.start_minute;
                int i19 = qnbVar3.end_minute;
                if (i18 < 0) {
                    if (i19 < 0) {
                        qnbVar3.start_minute = i18 + 10080;
                        qnbVar3.end_minute = i19 + 10080;
                    } else {
                        qnbVar3.start_minute = 0;
                        qnb qnbVar4 = new qnb();
                        qnbVar4.start_minute = qnbVar2.start_minute + 10080 + offset;
                        qnbVar4.end_minute = 10079;
                        arrayList3.add(qnbVar4);
                    }
                } else if (i19 > 10080) {
                    if (i18 > 10080) {
                        qnbVar3.start_minute = i18 - 10080;
                        qnbVar3.end_minute = i19 - 10080;
                    } else {
                        qnbVar3.end_minute = 10079;
                        qnb qnbVar5 = new qnb();
                        qnbVar5.start_minute = 0;
                        qnbVar5.end_minute = (qnbVar2.end_minute + offset) - 10079;
                        arrayList3.add(qnbVar5);
                    }
                }
                i13++;
                z11 = z8;
                k0 = arrayListArr2;
                z15 = z10;
            }
            boolean z16 = z11;
            boolean z17 = z15;
            ArrayList[] arrayListArr3 = k0;
            Collections.sort(arrayList3, new eh7((byte) 8));
            int i20 = (i10 * 1440) + (i11 * 60) + i12;
            for (int i21 = 0; i21 < arrayList3.size(); i21++) {
                qnb qnbVar6 = (qnb) arrayList3.get(i21);
                int i22 = qnbVar6.start_minute;
                if ((i20 >= i22 && i20 <= qnbVar6.end_minute) || (((i4 = i20 + 10080) >= i22 && i4 <= qnbVar6.end_minute) || (i20 - 10080 >= i22 && i5 <= qnbVar6.end_minute))) {
                    z6 = true;
                    break;
                }
            }
            z6 = false;
            ArrayList[] k02 = xz7.k0(arrayList3);
            String M0 = rf6.M0(z6 ? 2131752685 : 2131752686, null);
            TextView textView = this.b;
            textView.setText(M0);
            bwe.X(textView, z6 ? ave.f8 : ave.j7, this.a);
            int i23 = this.y;
            int i24 = this.x;
            this.x = 1;
            this.y = 0;
            int i25 = 0;
            while (i25 < 2) {
                ArrayList[] arrayListArr4 = i25 == 0 ? arrayListArr3 : k02;
                int i26 = 0;
                while (i26 < 7) {
                    int i27 = (i10 + i26) % 7;
                    TextView[] textViewArr4 = this.h;
                    if (i26 == 0) {
                        z7 = z6;
                        textViewArr4[i26].setText(rf6.M0(2131752689, null));
                        arrayListArr = k02;
                        i2 = i10;
                    } else {
                        z7 = z6;
                        arrayListArr = k02;
                        String displayName = DayOfWeek.values()[i27].getDisplayName(TextStyle.FULL, rf6.D0().y);
                        StringBuilder sb = new StringBuilder();
                        i2 = i10;
                        sb.append(displayName.substring(0, 1).toUpperCase());
                        sb.append(displayName.substring(1));
                        textViewArr4[i26].setText(sb.toString());
                        textViewArr2[i26][0].setVisibility(z16 ? 0 : 4);
                        textViewArr2[i26][1].setVisibility(z16 ? 0 : 4);
                        textViewArr4[i26].setVisibility(z16 ? 0 : 4);
                    }
                    int i28 = 0;
                    while (true) {
                        if (i28 < (i26 == 0 ? 2 : 1)) {
                            TextView textView2 = i28 == 0 ? textViewArr2[i26][i25] : textViewArr[i25];
                            if (i26 == 0 && !z7 && i28 == 1) {
                                int i29 = 0;
                                while (true) {
                                    if (i29 >= arrayList3.size()) {
                                        i3 = -1;
                                        break;
                                    }
                                    i3 = ((qnb) arrayList3.get(i29)).start_minute;
                                    if (i20 < i3) {
                                        break;
                                    } else {
                                        i29++;
                                    }
                                }
                                if (i3 == -1 && !arrayList3.isEmpty()) {
                                    i3 = ((qnb) arrayList3.get(0)).start_minute;
                                }
                                if (i3 == -1) {
                                    textView2.setText(rf6.M0(2131752688, null));
                                    arrayList = arrayList3;
                                } else {
                                    int i30 = i3 < i20 ? (10080 - i20) + i3 : i3 - i20;
                                    if (i30 < i9) {
                                        arrayList = arrayList3;
                                        textView2.setText(rf6.G(i30, "BusinessHoursProfileOpensInMinutes", new Object[0]));
                                    } else {
                                        arrayList = arrayList3;
                                        if (i30 < 1440) {
                                            lj2Var = lj2Var2;
                                            textView2.setText(rf6.G((int) Math.ceil(i30 / 60.0f), "BusinessHoursProfileOpensInHours", new Object[0]));
                                        } else {
                                            lj2Var = lj2Var2;
                                            textView2.setText(rf6.G((int) Math.ceil((i30 / 60.0f) / 24.0f), "BusinessHoursProfileOpensInDays", new Object[0]));
                                        }
                                    }
                                }
                                lj2Var = lj2Var2;
                            } else {
                                arrayList = arrayList3;
                                lj2Var = lj2Var2;
                                if (z17) {
                                    textView2.setText(rf6.M0(2131752687, null));
                                } else if (arrayListArr4[i27].isEmpty()) {
                                    textView2.setText(rf6.M0(2131752688, null));
                                } else if (xz7.n0(arrayListArr4[i27])) {
                                    textView2.setText(rf6.M0(2131752684, null));
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    for (int i31 = 0; i31 < arrayListArr4[i27].size(); i31++) {
                                        if (i31 > 0) {
                                            sb2.append("\n");
                                        }
                                        sb2.append(arrayListArr4[i27].get(i31));
                                    }
                                    int size = arrayListArr4[i27].size();
                                    textView2.setText(sb2);
                                    if (i26 == 0) {
                                        this.x = Math.max(this.x, size);
                                        this.y = Math.max(this.y, textView2.getLineHeight() * size);
                                    }
                                }
                            }
                            i28++;
                            arrayList3 = arrayList;
                            lj2Var2 = lj2Var;
                            i9 = 60;
                        }
                    }
                    i26++;
                    z6 = z7;
                    k02 = arrayListArr;
                    i10 = i2;
                    i9 = 60;
                }
                i25++;
                i10 = i10;
                i9 = 60;
            }
            lj2 lj2Var3 = lj2Var2;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e.getLayoutParams();
            float f3 = 6.0f;
            layoutParams.topMargin = pm.M((this.x > 2 || lj2Var3.getVisibility() == 0) ? 6.0f : 12.0f);
            if (this.x <= 2 && lj2Var3.getVisibility() != 0) {
                f3 = 12.0f;
            }
            layoutParams.bottomMargin = pm.M(f3);
            layoutParams.gravity = ((this.x > 2 || lj2Var3.getVisibility() == 0) ? 16 : 80) | (rf6.a0 ? 3 : 5);
            if (i24 == this.x && i23 == this.y) {
                return;
            }
            requestLayout();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.I) {
            Paint V0 = ave.V0(this.a);
            if (V0 == null) {
                V0 = ave.h0;
            }
            canvas.drawRect(pm.M(rf6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - pm.M(rf6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        if (!this.J) {
            int M2 = pm.M(60.0f);
            int i3 = this.x;
            lj2 lj2Var = this.r;
            if (i3 > 2 || lj2Var.getVisibility() == 0) {
                M = pm.M(lj2Var.getVisibility() == 0 ? 21.0f : 0.0f) + pm.M(15.0f) + this.y;
            } else {
                M = 0;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.I ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        lj2 lj2Var = this.r;
        if (lj2Var == null || lj2Var.getVisibility() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        ViewGroup[] viewGroupArr = this.f;
        float x2 = x - viewGroupArr[0].getX();
        FrameLayout frameLayout = this.e;
        float x3 = x2 - frameLayout.getX();
        FrameLayout frameLayout2 = this.s;
        return lj2Var.getClickBounds().contains((int) ((x3 - frameLayout2.getX()) - lj2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - lj2Var.getY()));
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        lj2 lj2Var = this.r;
        if (lj2Var != null) {
            lj2Var.setOnClickListener(onClickListener);
        }
    }
}
