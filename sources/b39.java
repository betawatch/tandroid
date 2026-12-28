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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class b39 extends LinearLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public final wie a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final wk2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public b39(Context context, wie wieVar) {
        super(context);
        this.c = new TextView[2];
        this.f = new ViewGroup[7];
        this.h = new TextView[7];
        this.n = new TextView[7][];
        this.x = 1;
        this.y = 0;
        this.H = true;
        this.a = wieVar;
        setOrientation(1);
        setClipChildren(false);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            if (i == 0) {
                ViewGroup am8Var = new am8(context, (byte) 5);
                am8Var.setMinimumHeight(nm.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setGravity(ki6.a0 ? 5 : 3);
                textView.setTextSize(1, 16.0f);
                am8Var.addView(textView, nqh.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i] = new TextView(context);
                this.h[i].setGravity(ki6.a0 ? 5 : 3);
                this.h[i].setTextSize(1, 13.0f);
                cke.X(this.h[i], aje.t6, wieVar);
                am8Var.addView(this.h[i], nqh.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i] = new TextView[2];
                for (int i3 = 0; i3 < 2; i3++) {
                    this.n[i][i3] = new TextView(context);
                    this.n[i][i3].setTextSize(1, 14.0f);
                    cke.X(this.n[i][i3], aje.t6, wieVar);
                    this.n[i][i3].setGravity(ki6.a0 ? 3 : 5);
                    this.s.addView(this.n[i][i3], nqh.i(-1.0f, -1.0f, yv7.D1, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i4 = 0; i4 < 2; i4++) {
                    this.c[i4] = new TextView(context);
                    this.c[i4].setTextSize(1, 14.0f);
                    cke.X(this.c[i4], aje.t6, wieVar);
                    this.c[i4].setGravity(ki6.a0 ? 3 : 5);
                    this.s.addView(this.c[i4], nqh.i(-1.0f, -1.0f, yv7.D1, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(R.drawable.arrow_more);
                cke.s(imageView, aje.t6, wieVar, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, nqh.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(nqh.z(-1.0f), nqh.z(-1.0f), Gravity.getAbsoluteGravity(yv7.D1, ki6.a0 ? 1 : 0)));
                wk2 wk2Var = new wk2(context);
                this.r = wk2Var;
                wk2Var.getDrawable().M = true;
                wk2Var.setTextSize(nm.M(13.0f));
                wk2Var.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
                wk2Var.setGravity(ki6.a0 ? 3 : 5);
                int M = nm.M(8.0f);
                int i5 = aje.i6;
                int u0 = aje.u0(i5, wieVar);
                RectF rectF = ProfileActivity.o7;
                int q1 = aje.q1(0.1f, u0);
                int q12 = aje.q1(0.22f, aje.u0(i5, wieVar));
                wk2Var.setBackground(aje.h0(M, M, M, M, q1, q12, q12));
                wk2Var.setTextColor(aje.u0(i5, wieVar));
                wk2Var.getDrawable().B = 0.6f;
                wk2Var.setVisibility(8);
                this.w.addView(wk2Var, nqh.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, nqh.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                am8Var.addView(frameLayout, nqh.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i] = am8Var;
                addView(am8Var, nqh.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup j = g59.j(context, 0);
                this.h[i] = new TextView(context);
                this.h[i].setTextSize(1, 14.0f);
                cke.X(this.h[i], aje.A6, wieVar);
                this.h[i].setGravity(ki6.a0 ? 5 : 3);
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.n[i] = new TextView[2];
                for (int i6 = 0; i6 < 2; i6++) {
                    this.n[i][i6] = new TextView(context);
                    this.n[i][i6].setTextSize(1, 14.0f);
                    cke.X(this.n[i][i6], aje.t6, wieVar);
                    this.n[i][i6].setGravity(ki6.a0 ? 3 : 5);
                    frameLayout2.addView(this.n[i][i6], nqh.e(-1, -1, yv7.D1));
                }
                if (ki6.a0) {
                    j.addView(frameLayout2, nqh.r(-2, -1, 51));
                    j.addView(this.h[i], nqh.r(-1, -1, 53));
                } else {
                    j.addView(this.h[i], nqh.r(-2, -1, 51));
                    j.addView(frameLayout2, nqh.r(-1, -1, 53));
                }
                this.f[i] = j;
                addView(j, nqh.u(-1.0f, -2.0f, 51, 18.0f, i == 1 ? 1.0f : 11.66f, 28.0f, i == 6 ? 16.66f : 0.0f));
            }
            i++;
        }
        setWillNotDraw(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0229, code lost:
    
        if (r4 == 1439) goto L116;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0186  */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [int] */
    /* JADX WARN: Type inference failed for: r4v89 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32, types: [int] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(csb csbVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i;
        boolean z5;
        float f;
        boolean z6;
        ArrayList[] arrayListArr;
        boolean z7;
        ArrayList arrayList;
        int i2;
        ArrayList[] arrayListArr2;
        int i3;
        int i4;
        int i5;
        boolean z8;
        ArrayList[] arrayListArr3;
        int i6;
        boolean z9;
        float f2;
        boolean z10 = z;
        this.J = z10;
        this.I = z3;
        if (csbVar != null) {
            boolean z11 = true;
            if (!csbVar.weekly_open.isEmpty()) {
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    if (i7 < csbVar.weekly_open.size()) {
                        bsb bsbVar = csbVar.weekly_open.get(i7);
                        if (bsbVar.start_minute > i8 + 1) {
                            break;
                        }
                        i8 = bsbVar.end_minute;
                        i7++;
                    } else if (i8 >= 10079) {
                        z4 = true;
                    }
                }
            }
            z4 = false;
            int i9 = 8;
            if (z4) {
                this.J = false;
                z10 = false;
                i = 8;
            } else {
                i = 0;
            }
            ImageView imageView = this.d;
            imageView.setVisibility(i);
            this.w.setTranslationX(z4 ? nm.M(11.0f) : 0.0f);
            ksc a = coe.b(b6f.w0).a(csbVar.timezone_id);
            Calendar calendar = Calendar.getInstance();
            int offset = ((calendar.getTimeZone().getOffset(System.currentTimeMillis()) / 1000) - (a == null ? 0 : a.utc_offset)) / 60;
            if (offset != 0 && !z4) {
                i9 = 0;
            }
            wk2 wk2Var = this.r;
            wk2Var.setVisibility(i9);
            boolean z12 = offset == 0 ? false : z2;
            invalidate();
            boolean z13 = this.H;
            TextView[] textViewArr = this.c;
            int i10 = 60;
            TextView[][] textViewArr2 = this.n;
            if (z13) {
                textViewArr[0].setAlpha((z10 || z12) ? 0.0f : 1.0f);
                textViewArr[1].setAlpha((z10 || !z12) ? 0.0f : 1.0f);
                imageView.setRotation(z10 ? 180.0f : 0.0f);
                z5 = false;
            } else {
                ViewPropertyAnimator duration = textViewArr[0].animate().alpha((z10 || z12) ? 0.0f : 1.0f).setDuration(320L);
                h63 h63Var = h63.h;
                duration.setInterpolator(h63Var).start();
                ViewPropertyAnimator animate = textViewArr[1].animate();
                if (z10 || !z12) {
                    z5 = false;
                    f = 0.0f;
                } else {
                    z5 = false;
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(320L).setInterpolator(h63Var).start();
                textViewArr2[z5 ? 1 : 0][z5 ? 1 : 0].animate().alpha(z10 ? 1.0f : 0.0f).setDuration(320L).setInterpolator(h63Var).start();
                textViewArr2[z5 ? 1 : 0][1].animate().alpha(z10 ? 1.0f : 0.0f).setDuration(320L).setInterpolator(h63Var).start();
                imageView.animate().rotation(z10 ? 180.0f : 0.0f).setDuration(320L).setInterpolator(h63Var).start();
            }
            for (?? r4 = z5; r4 < textViewArr2.length; r4++) {
                ?? r6 = z5;
                while (true) {
                    TextView[] textViewArr3 = textViewArr2[r4];
                    if (r6 < textViewArr3.length) {
                        if (r4 != 0 || z10) {
                            if ((r6 == z11 ? z11 : z5) == z12) {
                                f2 = 1.0f;
                                if (this.H) {
                                    textViewArr3[r6].animate().alpha(f2).setDuration(320L).setInterpolator(h63.h).start();
                                } else {
                                    textViewArr3[r6].setAlpha(f2);
                                }
                                z11 = true;
                                r6++;
                            }
                        }
                        f2 = 0.0f;
                        if (this.H) {
                        }
                        z11 = true;
                        r6++;
                    }
                }
                z11 = true;
            }
            wk2Var.c(ki6.M0(z12 ? 2131752673 : 2131752674, null), (ki6.a0 || this.H) ? z5 : true, true);
            this.H = z5;
            ArrayList[] k0 = q28.k0(new ArrayList(csbVar.weekly_open));
            int i11 = (calendar.get(7) + 5) % 7;
            int i12 = calendar.get(11);
            int i13 = calendar.get(12);
            ArrayList arrayList2 = new ArrayList(csbVar.weekly_open);
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int i14 = 0;
            boolean z14 = z4;
            while (i14 < arrayList2.size()) {
                bsb bsbVar2 = (bsb) arrayList2.get(i14);
                bsb bsbVar3 = new bsb();
                boolean z15 = z10;
                if (offset != 0) {
                    int i15 = bsbVar2.start_minute;
                    z9 = z14;
                    int i16 = i15 % 1440;
                    int i17 = bsbVar2.end_minute;
                    arrayListArr3 = k0;
                    int i18 = (i17 - i15) + i16;
                    z8 = z9;
                    if (i16 == 0) {
                        i6 = i14;
                        if (i18 != 1440) {
                            z9 = z9;
                        }
                        bsbVar3.start_minute = i15;
                        bsbVar3.end_minute = i17;
                        arrayList3.add(bsbVar3);
                        i14 = i6 + 1;
                        z10 = z15;
                        z14 = z9;
                        k0 = arrayListArr3;
                    }
                } else {
                    z8 = z14;
                    arrayListArr3 = k0;
                }
                i6 = i14;
                z9 = z8;
                bsbVar3.start_minute = bsbVar2.start_minute + offset;
                bsbVar3.end_minute = bsbVar2.end_minute + offset;
                arrayList3.add(bsbVar3);
                int i19 = bsbVar3.start_minute;
                int i20 = bsbVar3.end_minute;
                if (i19 < 0) {
                    if (i20 < 0) {
                        bsbVar3.start_minute = i19 + 10080;
                        bsbVar3.end_minute = i20 + 10080;
                    } else {
                        bsbVar3.start_minute = 0;
                        bsb bsbVar4 = new bsb();
                        bsbVar4.start_minute = bsbVar2.start_minute + 10080 + offset;
                        bsbVar4.end_minute = 10079;
                        arrayList3.add(bsbVar4);
                    }
                } else if (i20 > 10080) {
                    if (i19 > 10080) {
                        bsbVar3.start_minute = i19 - 10080;
                        bsbVar3.end_minute = i20 - 10080;
                    } else {
                        bsbVar3.end_minute = 10079;
                        bsb bsbVar5 = new bsb();
                        bsbVar5.start_minute = 0;
                        bsbVar5.end_minute = (bsbVar2.end_minute + offset) - 10079;
                        arrayList3.add(bsbVar5);
                    }
                }
                i14 = i6 + 1;
                z10 = z15;
                z14 = z9;
                k0 = arrayListArr3;
            }
            boolean z16 = z10;
            boolean z17 = z14;
            ArrayList[] arrayListArr4 = k0;
            Collections.sort(arrayList3, new yk7((byte) 5));
            int i21 = (i11 * 1440) + (i12 * 60) + i13;
            for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                bsb bsbVar6 = (bsb) arrayList3.get(i22);
                int i23 = bsbVar6.start_minute;
                if ((i21 >= i23 && i21 <= bsbVar6.end_minute) || (((i4 = i21 + 10080) >= i23 && i4 <= bsbVar6.end_minute) || (i21 - 10080 >= i23 && i5 <= bsbVar6.end_minute))) {
                    z6 = true;
                    break;
                }
            }
            z6 = false;
            ArrayList[] k02 = q28.k0(arrayList3);
            String M0 = ki6.M0(z6 ? 2131752685 : 2131752686, null);
            TextView textView = this.b;
            textView.setText(M0);
            cke.X(textView, z6 ? aje.f8 : aje.j7, this.a);
            int i24 = this.y;
            int i25 = this.x;
            this.x = 1;
            this.y = 0;
            int i26 = 0;
            while (i26 < 2) {
                ArrayList[] arrayListArr5 = i26 == 0 ? arrayListArr4 : k02;
                int i27 = 0;
                while (i27 < 7) {
                    int i28 = (i11 + i27) % 7;
                    TextView[] textViewArr4 = this.h;
                    if (i27 == 0) {
                        arrayListArr = k02;
                        textViewArr4[i27].setText(ki6.M0(2131752689, null));
                        z7 = z6;
                    } else {
                        arrayListArr = k02;
                        String displayName = DayOfWeek.values()[i28].getDisplayName(TextStyle.FULL, ki6.D0().y);
                        StringBuilder sb = new StringBuilder();
                        z7 = z6;
                        sb.append(displayName.substring(0, 1).toUpperCase());
                        sb.append(displayName.substring(1));
                        textViewArr4[i27].setText(sb.toString());
                        textViewArr2[i27][0].setVisibility(z16 ? 0 : 4);
                        textViewArr2[i27][1].setVisibility(z16 ? 0 : 4);
                        textViewArr4[i27].setVisibility(z16 ? 0 : 4);
                    }
                    int i29 = 0;
                    while (true) {
                        if (i29 < (i27 == 0 ? 2 : 1)) {
                            TextView textView2 = i29 == 0 ? textViewArr2[i27][i26] : textViewArr[i26];
                            if (i27 == 0 && !z7 && i29 == 1) {
                                int i30 = 0;
                                while (true) {
                                    i2 = i29;
                                    if (i30 >= arrayList3.size()) {
                                        i3 = -1;
                                        break;
                                    }
                                    i3 = ((bsb) arrayList3.get(i30)).start_minute;
                                    if (i21 < i3) {
                                        break;
                                    }
                                    i30++;
                                    i29 = i2;
                                }
                                if (i3 == -1 && !arrayList3.isEmpty()) {
                                    i3 = ((bsb) arrayList3.get(0)).start_minute;
                                }
                                if (i3 == -1) {
                                    textView2.setText(ki6.M0(2131752688, null));
                                    arrayList = arrayList3;
                                } else {
                                    int i31 = i3 < i21 ? (10080 - i21) + i3 : i3 - i21;
                                    if (i31 < i10) {
                                        arrayList = arrayList3;
                                        textView2.setText(ki6.G(i31, "BusinessHoursProfileOpensInMinutes", new Object[0]));
                                    } else {
                                        arrayList = arrayList3;
                                        if (i31 < 1440) {
                                            arrayListArr2 = arrayListArr5;
                                            textView2.setText(ki6.G((int) Math.ceil(i31 / 60.0f), "BusinessHoursProfileOpensInHours", new Object[0]));
                                        } else {
                                            arrayListArr2 = arrayListArr5;
                                            textView2.setText(ki6.G((int) Math.ceil((i31 / 60.0f) / 24.0f), "BusinessHoursProfileOpensInDays", new Object[0]));
                                        }
                                    }
                                }
                                arrayListArr2 = arrayListArr5;
                            } else {
                                arrayList = arrayList3;
                                i2 = i29;
                                arrayListArr2 = arrayListArr5;
                                if (z17) {
                                    textView2.setText(ki6.M0(2131752687, null));
                                } else if (arrayListArr2[i28].isEmpty()) {
                                    textView2.setText(ki6.M0(2131752688, null));
                                } else if (q28.n0(arrayListArr2[i28])) {
                                    textView2.setText(ki6.M0(2131752684, null));
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    for (int i32 = 0; i32 < arrayListArr2[i28].size(); i32++) {
                                        if (i32 > 0) {
                                            sb2.append("\n");
                                        }
                                        sb2.append(arrayListArr2[i28].get(i32));
                                    }
                                    int size = arrayListArr2[i28].size();
                                    textView2.setText(sb2);
                                    if (i27 == 0) {
                                        this.x = Math.max(this.x, size);
                                        this.y = Math.max(this.y, textView2.getLineHeight() * size);
                                    }
                                }
                            }
                            arrayListArr5 = arrayListArr2;
                            i29 = i2 + 1;
                            arrayList3 = arrayList;
                            i10 = 60;
                        }
                    }
                    i27++;
                    k02 = arrayListArr;
                    z6 = z7;
                    i10 = 60;
                }
                i26++;
                k02 = k02;
                i10 = 60;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e.getLayoutParams();
            float f3 = 6.0f;
            layoutParams.topMargin = nm.M((this.x > 2 || wk2Var.getVisibility() == 0) ? 6.0f : 12.0f);
            if (this.x <= 2 && wk2Var.getVisibility() != 0) {
                f3 = 12.0f;
            }
            layoutParams.bottomMargin = nm.M(f3);
            layoutParams.gravity = ((this.x > 2 || wk2Var.getVisibility() == 0) ? 16 : 80) | (ki6.a0 ? 3 : 5);
            if (i25 == this.x && i24 == this.y) {
                return;
            }
            requestLayout();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.I) {
            Paint V0 = aje.V0(this.a);
            if (V0 == null) {
                V0 = aje.h0;
            }
            canvas.drawRect(nm.M(ki6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - nm.M(ki6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        if (!this.J) {
            int M2 = nm.M(60.0f);
            int i3 = this.x;
            wk2 wk2Var = this.r;
            if (i3 > 2 || wk2Var.getVisibility() == 0) {
                M = nm.M(wk2Var.getVisibility() == 0 ? 21.0f : 0.0f) + nm.M(15.0f) + this.y;
            } else {
                M = 0;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.I ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wk2 wk2Var = this.r;
        if (wk2Var == null || wk2Var.getVisibility() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        ViewGroup[] viewGroupArr = this.f;
        float x2 = x - viewGroupArr[0].getX();
        FrameLayout frameLayout = this.e;
        float x3 = x2 - frameLayout.getX();
        FrameLayout frameLayout2 = this.s;
        return wk2Var.getClickBounds().contains((int) ((x3 - frameLayout2.getX()) - wk2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - wk2Var.getY()));
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        wk2 wk2Var = this.r;
        if (wk2Var != null) {
            wk2Var.setOnClickListener(onClickListener);
        }
    }
}
