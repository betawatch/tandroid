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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class v29 extends LinearLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public final nz8 a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final cl2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public v29(Context context, nz8 nz8Var) {
        super(context);
        this.c = new TextView[2];
        this.f = new ViewGroup[7];
        this.h = new TextView[7];
        this.n = new TextView[7][];
        byte b = 1;
        this.x = 1;
        this.y = 0;
        this.E = true;
        this.a = nz8Var;
        setOrientation(1);
        setClipChildren(false);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            if (i == 0) {
                ViewGroup mz8Var = new mz8(context, b);
                mz8Var.setMinimumHeight(bm.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setGravity(kh6.a0 ? 5 : 3);
                textView.setTextSize(1, 16.0f);
                mz8Var.addView(textView, k1f.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i] = new TextView(context);
                this.h[i].setGravity(kh6.a0 ? 5 : 3);
                this.h[i].setTextSize(1, 13.0f);
                lxb.X(this.h[i], nwb.z6, nz8Var);
                mz8Var.addView(this.h[i], k1f.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i] = new TextView[2];
                for (int i3 = 0; i3 < 2; i3++) {
                    this.n[i][i3] = new TextView(context);
                    this.n[i][i3].setTextSize(1, 14.0f);
                    lxb.X(this.n[i][i3], nwb.z6, nz8Var);
                    this.n[i][i3].setGravity(kh6.a0 ? 3 : 5);
                    this.s.addView(this.n[i][i3], k1f.i(-1.0f, -1.0f, dv7.D1, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i4 = 0; i4 < 2; i4++) {
                    this.c[i4] = new TextView(context);
                    this.c[i4].setTextSize(1, 14.0f);
                    lxb.X(this.c[i4], nwb.z6, nz8Var);
                    this.c[i4].setGravity(kh6.a0 ? 3 : 5);
                    this.s.addView(this.c[i4], k1f.i(-1.0f, -1.0f, dv7.D1, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(R.drawable.arrow_more);
                lxb.s(imageView, nwb.z6, nz8Var, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, k1f.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(k1f.z(-1.0f), k1f.z(-1.0f), Gravity.getAbsoluteGravity(dv7.D1, kh6.a0 ? 1 : 0)));
                cl2 cl2Var = new cl2(context);
                this.r = cl2Var;
                cl2Var.getDrawable().M = true;
                cl2Var.setTextSize(bm.M(13.0f));
                cl2Var.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
                cl2Var.setGravity(kh6.a0 ? 3 : 5);
                int M = bm.M(8.0f);
                int i5 = nwb.o6;
                int w0 = nwb.w0(i5, nz8Var);
                RectF rectF = ProfileActivity.s7;
                int r1 = nwb.r1(0.1f, w0);
                int r12 = nwb.r1(0.22f, nwb.w0(i5, nz8Var));
                cl2Var.setBackground(nwb.i0(M, M, M, M, r1, r12, r12));
                cl2Var.setTextColor(nwb.w0(i5, nz8Var));
                cl2Var.getDrawable().B = 0.6f;
                cl2Var.setVisibility(8);
                this.w.addView(cl2Var, k1f.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, k1f.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                mz8Var.addView(frameLayout, k1f.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i] = mz8Var;
                addView(mz8Var, k1f.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup j = op9.j(context, 0);
                this.h[i] = new TextView(context);
                this.h[i].setTextSize(1, 14.0f);
                lxb.X(this.h[i], nwb.G6, nz8Var);
                this.h[i].setGravity(kh6.a0 ? 5 : 3);
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.n[i] = new TextView[2];
                for (int i6 = 0; i6 < 2; i6++) {
                    this.n[i][i6] = new TextView(context);
                    this.n[i][i6].setTextSize(1, 14.0f);
                    lxb.X(this.n[i][i6], nwb.z6, nz8Var);
                    this.n[i][i6].setGravity(kh6.a0 ? 3 : 5);
                    frameLayout2.addView(this.n[i][i6], k1f.e(-1, -1, dv7.D1));
                }
                if (kh6.a0) {
                    j.addView(frameLayout2, k1f.r(-2, -1, 51));
                    j.addView(this.h[i], k1f.r(-1, -1, 53));
                } else {
                    j.addView(this.h[i], k1f.r(-2, -1, 51));
                    j.addView(frameLayout2, k1f.r(-1, -1, 53));
                }
                this.f[i] = j;
                addView(j, k1f.u(-1.0f, -2.0f, 51, 18.0f, i == 1 ? 1.0f : 11.66f, 28.0f, i == 6 ? 16.66f : 0.0f));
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
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [int] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TL_account.TL_businessWorkHours tL_businessWorkHours, boolean z, boolean z2, boolean z3) {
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
        this.G = z10;
        this.F = z3;
        if (tL_businessWorkHours != null) {
            boolean z11 = true;
            if (!tL_businessWorkHours.weekly_open.isEmpty()) {
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    if (i7 < tL_businessWorkHours.weekly_open.size()) {
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = tL_businessWorkHours.weekly_open.get(i7);
                        if (tL_businessWeeklyOpen.start_minute > i8 + 1) {
                            break;
                        }
                        i8 = tL_businessWeeklyOpen.end_minute;
                        i7++;
                    } else if (i8 >= 10079) {
                        z4 = true;
                    }
                }
            }
            z4 = false;
            int i9 = 8;
            if (z4) {
                this.G = false;
                z10 = false;
                i = 8;
            } else {
                i = 0;
            }
            ImageView imageView = this.d;
            imageView.setVisibility(i);
            this.w.setTranslationX(z4 ? bm.M(11.0f) : 0.0f);
            TLRPC.TL_timezone a = l1c.b(njc.t0).a(tL_businessWorkHours.timezone_id);
            Calendar calendar = Calendar.getInstance();
            int offset = ((calendar.getTimeZone().getOffset(System.currentTimeMillis()) / 1000) - (a == null ? 0 : a.utc_offset)) / 60;
            if (offset != 0 && !z4) {
                i9 = 0;
            }
            cl2 cl2Var = this.r;
            cl2Var.setVisibility(i9);
            boolean z12 = offset == 0 ? false : z2;
            invalidate();
            boolean z13 = this.E;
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
                t63 t63Var = t63.h;
                duration.setInterpolator(t63Var).start();
                ViewPropertyAnimator animate = textViewArr[1].animate();
                if (z10 || !z12) {
                    z5 = false;
                    f = 0.0f;
                } else {
                    z5 = false;
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(320L).setInterpolator(t63Var).start();
                textViewArr2[z5 ? 1 : 0][z5 ? 1 : 0].animate().alpha(z10 ? 1.0f : 0.0f).setDuration(320L).setInterpolator(t63Var).start();
                textViewArr2[z5 ? 1 : 0][1].animate().alpha(z10 ? 1.0f : 0.0f).setDuration(320L).setInterpolator(t63Var).start();
                imageView.animate().rotation(z10 ? 180.0f : 0.0f).setDuration(320L).setInterpolator(t63Var).start();
            }
            for (?? r4 = z5; r4 < textViewArr2.length; r4++) {
                ?? r6 = z5;
                while (true) {
                    TextView[] textViewArr3 = textViewArr2[r4];
                    if (r6 < textViewArr3.length) {
                        if (r4 != 0 || z10) {
                            if ((r6 == z11 ? z11 : z5) == z12) {
                                f2 = 1.0f;
                                if (this.E) {
                                    textViewArr3[r6].animate().alpha(f2).setDuration(320L).setInterpolator(t63.h).start();
                                } else {
                                    textViewArr3[r6].setAlpha(f2);
                                }
                                z11 = true;
                                r6++;
                            }
                        }
                        f2 = 0.0f;
                        if (this.E) {
                        }
                        z11 = true;
                        r6++;
                    }
                }
                z11 = true;
            }
            cl2Var.c(kh6.M0(z12 ? 2131752704 : 2131752705, null), (kh6.a0 || this.E) ? z5 : true, true);
            this.E = z5;
            ArrayList[] c0 = n18.c0(new ArrayList(tL_businessWorkHours.weekly_open));
            int i11 = (calendar.get(7) + 5) % 7;
            int i12 = calendar.get(11);
            int i13 = calendar.get(12);
            ArrayList arrayList2 = new ArrayList(tL_businessWorkHours.weekly_open);
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int i14 = 0;
            boolean z14 = z4;
            while (i14 < arrayList2.size()) {
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen2 = (TL_account.TL_businessWeeklyOpen) arrayList2.get(i14);
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen3 = new TL_account.TL_businessWeeklyOpen();
                boolean z15 = z10;
                if (offset != 0) {
                    int i15 = tL_businessWeeklyOpen2.start_minute;
                    z9 = z14;
                    int i16 = i15 % 1440;
                    int i17 = tL_businessWeeklyOpen2.end_minute;
                    arrayListArr3 = c0;
                    int i18 = (i17 - i15) + i16;
                    z8 = z9;
                    if (i16 == 0) {
                        i6 = i13;
                        if (i18 != 1440) {
                            z9 = z9;
                        }
                        tL_businessWeeklyOpen3.start_minute = i15;
                        tL_businessWeeklyOpen3.end_minute = i17;
                        arrayList3.add(tL_businessWeeklyOpen3);
                        i14++;
                        z10 = z15;
                        z14 = z9;
                        i13 = i6;
                        c0 = arrayListArr3;
                    }
                } else {
                    z8 = z14;
                    arrayListArr3 = c0;
                }
                i6 = i13;
                z9 = z8;
                tL_businessWeeklyOpen3.start_minute = tL_businessWeeklyOpen2.start_minute + offset;
                tL_businessWeeklyOpen3.end_minute = tL_businessWeeklyOpen2.end_minute + offset;
                arrayList3.add(tL_businessWeeklyOpen3);
                int i19 = tL_businessWeeklyOpen3.start_minute;
                int i20 = tL_businessWeeklyOpen3.end_minute;
                if (i19 < 0) {
                    if (i20 < 0) {
                        tL_businessWeeklyOpen3.start_minute = i19 + 10080;
                        tL_businessWeeklyOpen3.end_minute = i20 + 10080;
                    } else {
                        tL_businessWeeklyOpen3.start_minute = 0;
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen4 = new TL_account.TL_businessWeeklyOpen();
                        tL_businessWeeklyOpen4.start_minute = tL_businessWeeklyOpen2.start_minute + 10080 + offset;
                        tL_businessWeeklyOpen4.end_minute = 10079;
                        arrayList3.add(tL_businessWeeklyOpen4);
                    }
                } else if (i20 > 10080) {
                    if (i19 > 10080) {
                        tL_businessWeeklyOpen3.start_minute = i19 - 10080;
                        tL_businessWeeklyOpen3.end_minute = i20 - 10080;
                    } else {
                        tL_businessWeeklyOpen3.end_minute = 10079;
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen5 = new TL_account.TL_businessWeeklyOpen();
                        tL_businessWeeklyOpen5.start_minute = 0;
                        tL_businessWeeklyOpen5.end_minute = (tL_businessWeeklyOpen2.end_minute + offset) - 10079;
                        arrayList3.add(tL_businessWeeklyOpen5);
                    }
                }
                i14++;
                z10 = z15;
                z14 = z9;
                i13 = i6;
                c0 = arrayListArr3;
            }
            boolean z16 = z10;
            boolean z17 = z14;
            ArrayList[] arrayListArr4 = c0;
            Collections.sort(arrayList3, new bs7((byte) 3));
            int i21 = (i11 * 1440) + (i12 * 60) + i13;
            for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen6 = (TL_account.TL_businessWeeklyOpen) arrayList3.get(i22);
                int i23 = tL_businessWeeklyOpen6.start_minute;
                if ((i21 >= i23 && i21 <= tL_businessWeeklyOpen6.end_minute) || (((i4 = i21 + 10080) >= i23 && i4 <= tL_businessWeeklyOpen6.end_minute) || (i21 - 10080 >= i23 && i5 <= tL_businessWeeklyOpen6.end_minute))) {
                    z6 = true;
                    break;
                }
            }
            z6 = false;
            ArrayList[] c02 = n18.c0(arrayList3);
            String M0 = kh6.M0(z6 ? 2131752716 : 2131752717, null);
            TextView textView = this.b;
            textView.setText(M0);
            lxb.X(textView, z6 ? nwb.l8 : nwb.p7, this.a);
            int i24 = this.y;
            int i25 = this.x;
            this.x = 1;
            this.y = 0;
            int i26 = 0;
            while (i26 < 2) {
                ArrayList[] arrayListArr5 = i26 == 0 ? arrayListArr4 : c02;
                int i27 = 0;
                while (i27 < 7) {
                    int i28 = (i11 + i27) % 7;
                    TextView[] textViewArr4 = this.h;
                    if (i27 == 0) {
                        arrayListArr = c02;
                        textViewArr4[i27].setText(kh6.M0(2131752720, null));
                        z7 = z6;
                    } else {
                        arrayListArr = c02;
                        String displayName = DayOfWeek.values()[i28].getDisplayName(TextStyle.FULL, kh6.D0().y);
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
                                    i3 = ((TL_account.TL_businessWeeklyOpen) arrayList3.get(i30)).start_minute;
                                    if (i21 < i3) {
                                        break;
                                    }
                                    i30++;
                                    i29 = i2;
                                }
                                if (i3 == -1 && !arrayList3.isEmpty()) {
                                    i3 = ((TL_account.TL_businessWeeklyOpen) arrayList3.get(0)).start_minute;
                                }
                                if (i3 == -1) {
                                    textView2.setText(kh6.M0(2131752719, null));
                                    arrayList = arrayList3;
                                } else {
                                    int i31 = i3 < i21 ? (10080 - i21) + i3 : i3 - i21;
                                    if (i31 < i10) {
                                        arrayList = arrayList3;
                                        textView2.setText(kh6.G(i31, "BusinessHoursProfileOpensInMinutes", new Object[0]));
                                    } else {
                                        arrayList = arrayList3;
                                        if (i31 < 1440) {
                                            arrayListArr2 = arrayListArr5;
                                            textView2.setText(kh6.G((int) Math.ceil(i31 / 60.0f), "BusinessHoursProfileOpensInHours", new Object[0]));
                                        } else {
                                            arrayListArr2 = arrayListArr5;
                                            textView2.setText(kh6.G((int) Math.ceil((i31 / 60.0f) / 24.0f), "BusinessHoursProfileOpensInDays", new Object[0]));
                                        }
                                    }
                                }
                                arrayListArr2 = arrayListArr5;
                            } else {
                                arrayList = arrayList3;
                                i2 = i29;
                                arrayListArr2 = arrayListArr5;
                                if (z17) {
                                    textView2.setText(kh6.M0(2131752718, null));
                                } else if (arrayListArr2[i28].isEmpty()) {
                                    textView2.setText(kh6.M0(2131752719, null));
                                } else if (n18.f0(arrayListArr2[i28])) {
                                    textView2.setText(kh6.M0(2131752715, null));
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
                    c02 = arrayListArr;
                    z6 = z7;
                    i10 = 60;
                }
                i26++;
                c02 = c02;
                i10 = 60;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e.getLayoutParams();
            float f3 = 6.0f;
            layoutParams.topMargin = bm.M((this.x > 2 || cl2Var.getVisibility() == 0) ? 6.0f : 12.0f);
            if (this.x <= 2 && cl2Var.getVisibility() != 0) {
                f3 = 12.0f;
            }
            layoutParams.bottomMargin = bm.M(f3);
            layoutParams.gravity = ((this.x > 2 || cl2Var.getVisibility() == 0) ? 16 : 80) | (kh6.a0 ? 3 : 5);
            if (i25 == this.x && i24 == this.y) {
                return;
            }
            requestLayout();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.F) {
            Paint V0 = nwb.V0("paintDivider", this.a);
            if (V0 == null) {
                V0 = nwb.j0;
            }
            canvas.drawRect(bm.M(kh6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - bm.M(kh6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        if (!this.G) {
            int M2 = bm.M(60.0f);
            int i3 = this.x;
            cl2 cl2Var = this.r;
            if (i3 > 2 || cl2Var.getVisibility() == 0) {
                M = bm.M(cl2Var.getVisibility() == 0 ? 21.0f : 0.0f) + bm.M(15.0f) + this.y;
            } else {
                M = 0;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.F ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cl2 cl2Var = this.r;
        if (cl2Var == null || cl2Var.getVisibility() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        ViewGroup[] viewGroupArr = this.f;
        float x2 = x - viewGroupArr[0].getX();
        FrameLayout frameLayout = this.e;
        float x3 = x2 - frameLayout.getX();
        FrameLayout frameLayout2 = this.s;
        return cl2Var.getClickBounds().contains((int) ((x3 - frameLayout2.getX()) - cl2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - cl2Var.getY()));
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        cl2 cl2Var = this.r;
        if (cl2Var != null) {
            cl2Var.setOnClickListener(onClickListener);
        }
    }
}
