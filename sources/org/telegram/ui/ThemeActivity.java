package org.telegram.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.time.SunDate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements ov7 {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public int E;
    public int E0;
    public int F;
    public int F0;
    public int G;
    public int G0;
    public int H;
    public int H0;
    public int I;
    public int I0;
    public int J;
    public int J0;
    public int K;
    public int K0;
    public int L;
    public int L0;
    public int M;
    public int M0;
    public int N;
    public int N0;
    public int O;
    public int O0;
    public int P;
    public boolean P0;
    public int Q;
    public int Q0;
    public int R;
    public boolean R0;
    public int S;
    public boolean S0;
    public int T;
    public boolean T0;
    public int U;
    public boolean U0;
    public int V;
    public final ak6 V0;
    public int W;
    public final ak6 W0;
    public int X;
    public eb9 X0;
    public int Y;
    public boolean Y0;
    public int Z;
    public boolean Z0;
    public f0 a;
    public int a0;
    private int appIconSelectorRow;
    public eg9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public tyb c;
    public int c0;
    private int changeUserColor;
    private int createNewThemeRow;
    public final ArrayList d;
    public int d0;
    public final ArrayList e;
    public int e0;
    public final byte f;
    public int f0;
    public int g0;
    public dyb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public cyb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public de r;
    public int r0;
    private int raiseToListenRow;
    public jva s;
    public int s0;
    private int sensitiveContentRow;
    private int stickersRow;
    public int t0;
    private int textSizeRow;
    public int u0;
    public int v0;
    public boolean w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public int y0;
    public int z0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public dyb d;
        public cyb e;
        public boolean f;

        public InnerAccentView(Context context) {
            super(context);
            this.a = new Paint(1);
        }

        public final void a(boolean z) {
            this.f = this.d.Z == this.e.a;
            ObjectAnimator objectAnimator = this.b;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            boolean z2 = this.f;
            if (!z) {
                setCheckedState(z2 ? 1.0f : 0.0f);
                return;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "checkedState", z2 ? 1.0f : 0.0f);
            this.b = ofFloat;
            ofFloat.setDuration(200L);
            this.b.start();
        }

        public float getCheckedState() {
            return this.c;
        }

        @Override // android.view.View
        public final void onAttachedToWindow() {
            super.onAttachedToWindow();
            a(false);
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            float M = bm.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(bm.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(sv7.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (bm.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, bm.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (bm.M(7.0f) * this.c), measuredHeight, bm.M(2.0f), paint);
                canvas.drawCircle((bm.M(7.0f) * this.c) + measuredWidth, measuredHeight, bm.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * bm.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(ii6.M0(2131751974, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(62.0f), TLObject.FLAG_30));
        }

        public void setCheckedState(float f) {
            this.c = f;
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThemeActivity(int i) {
        super(null);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.m0 = hoa.C0 ? 1 : hoa.D0 ? 2 : 0;
        byte b = 2;
        this.V0 = new ak6(this, b);
        this.W0 = new ak6(this, b);
        this.f = i;
        H0(true);
    }

    public static void J0(final int i, final ayb aybVar, final zmc zmcVar, final Context context) {
        final mj7 s1 = mj7.s1(i);
        final String str = s1.n4.Y2.f;
        String str2 = s1.n4.Z2.f;
        final int f = s1.n4.O0.f();
        if (TextUtils.isEmpty(str) || !s1.n4.l.f) {
            zmcVar.a(Boolean.TRUE);
            return;
        }
        vy0 g = qs9.g(1, aybVar, context, false);
        LinearLayout i2 = qs9.i(context, 1);
        i2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        g.N = i2;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(80.0f);
        int i3 = eyb.xi;
        ShapeDrawable H = eyb.H(M, eyb.u0(i3, aybVar));
        czb M2 = gzb.M(i3);
        frameLayout.setBackground(H);
        gzb.j(frameLayout, H, M2, null, aybVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, j3f.e(50, 50, 17));
        i2.addView(frameLayout, j3f.t(80, 80, 1, 0, 20, 0, 8));
        int i4 = eyb.d5;
        TextView b = mbf.b(context, 20.0f, i4, true, aybVar);
        b.setText(ii6.M0(2131754292, null));
        b.setGravity(17);
        i2.addView(b, j3f.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = mbf.b(context, 14.0f, i4, false, aybVar);
        b2.setText(bm.V2(ii6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        i2.addView(b2, j3f.t(-1, -2, 7, 24, 0, 24, 0));
        final o61 o61Var = new o61(aybVar, context, true);
        o61Var.i(ii6.M0(2131754298, null), false, true);
        o61Var.setOnClickListener(new View.OnClickListener() { // from class: iyb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final o61 o61Var2 = o61.this;
                if (o61Var2.R) {
                    return;
                }
                o61Var2.setLoading(true);
                final mj7 mj7Var = s1;
                final String str3 = str;
                final int i5 = i;
                final Context context2 = context;
                final ayb aybVar2 = aybVar;
                final int i6 = f;
                final zmc zmcVar2 = zmcVar;
                final vy0[] vy0VarArr = r9;
                z6f.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new zmc() { // from class: jyb
                    @Override // zmc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final o61 o61Var3 = o61.this;
                        if (!booleanValue) {
                            o61Var3.setLoading(false);
                            return;
                        }
                        final mj7 mj7Var2 = mj7Var;
                        slc a2 = mj7Var2.a2();
                        final int i7 = i5;
                        final Context context3 = context2;
                        final ayb aybVar3 = aybVar2;
                        final int i8 = i6;
                        final zmc zmcVar3 = zmcVar2;
                        final vy0[] vy0VarArr2 = vy0VarArr;
                        a2.a(str3, null, new zmc() { // from class: kyb
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [lyb, wmc] */
                            @Override // zmc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                o61 o61Var4 = o61.this;
                                if (l == null) {
                                    o61Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User X1 = mj7Var2.X1(l);
                                if (X1 == null) {
                                    o61Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    o61Var4.setLoading(false);
                                    return;
                                }
                                kad b3 = kad.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final fy0 fy0Var = new fy0(context3, aybVar3);
                                final int i9 = i8;
                                final zmc zmcVar4 = zmcVar3;
                                ?? r6 = new wmc() { // from class: lyb
                                    @Override // wmc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i9) : ((Boolean) obj3).booleanValue();
                                        fy0Var.m(false);
                                        zmcVar4.a(Boolean.valueOf(booleanValue2));
                                        e S2 = LaunchActivity.S();
                                        if (!booleanValue2 || S2 == null) {
                                            return;
                                        }
                                        zu2.u(null, 2131754294, m41.b0(S2), R.raw.contact_check, 36);
                                    }
                                };
                                fy0Var.M0 = r6;
                                xx0 xx0Var = fy0Var.E;
                                if (xx0Var != 0) {
                                    xx0Var.setOnVerifiedAge(r6);
                                }
                                fy0Var.B(true);
                                fy0Var.C0 = false;
                                fy0Var.m0 = S.getParentActivity();
                                fy0Var.x(S, b3);
                                fy0Var.show();
                                o61Var4.setLoading(false);
                                vy0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        i2.addView(o61Var, j3f.t(-1, 48, 7, 2, 29, 2, 14));
        g.show();
        final vy0[] vy0VarArr = {g};
        g.G();
    }

    public static String y0() {
        int i = eyb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = eyb.t;
        int i4 = i3 / 60;
        return ii6.a0("AutoNightUpdateLocationInfo", null, 2131753766, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final void A0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences e1 = mj7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            hoa.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof cvb) {
                ((cvb) view).setChecked(z2);
                return;
            }
            return;
        }
        final byte b2 = 0;
        if (i == this.backgroundRow) {
            presentFragment(new WallpapersListActivity(0));
            return;
        }
        if (i == this.changeUserColor) {
            yc8 yc8Var = new yc8();
            yc8Var.I = this;
            presentFragment(yc8Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences e12 = mj7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof cvb) {
                ((cvb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            hoa.n0 = !hoa.n0;
            SharedPreferences.Editor edit3 = mj7.e1().edit();
            edit3.putBoolean("raise_to_speak", hoa.n0);
            edit3.apply();
            if (view instanceof cvb) {
                ((cvb) view).setChecked(hoa.n0);
                return;
            }
            return;
        }
        if (i == this.G) {
            hoa.p0 = !hoa.p0;
            SharedPreferences.Editor edit4 = mj7.e1().edit();
            edit4.putBoolean("next_media_on_tap", hoa.p0);
            edit4.apply();
            if (view instanceof cvb) {
                ((cvb) view).setChecked(hoa.p0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            hoa.o0 = !hoa.o0;
            SharedPreferences.Editor edit5 = mj7.e1().edit();
            edit5.putBoolean("raise_to_listen", hoa.o0);
            edit5.apply();
            if (view instanceof cvb) {
                ((cvb) view).setChecked(hoa.o0);
            }
            if (!hoa.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof cvb) {
                        this.b.getClass();
                        if (RecyclerView.T(childAt) == this.F) {
                            ((cvb) childAt).setChecked(false);
                        }
                    }
                }
            }
            H0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            hoa.A0 = !hoa.A0;
            SharedPreferences.Editor edit6 = mj7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", hoa.A0);
            edit6.apply();
            if (view instanceof cvb) {
                ((cvb) view).setChecked(hoa.A0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            hoa.B0 = !hoa.B0;
            SharedPreferences.Editor edit7 = mj7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", hoa.B0);
            edit7.apply();
            if (view instanceof cvb) {
                ((cvb) view).setChecked(hoa.B0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.L) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout i5 = qs9.i(context, 1);
                CharSequence[] charSequenceArr = {ii6.M0(2131751325, "DistanceUnitsAutomatic"), ii6.M0(2131751324, "DistanceUnitsKilometers"), ii6.M0(2131751323, "DistanceUnitsMiles")};
                final int i6 = 0;
                while (i6 < 3) {
                    mb9 mb9Var = new mb9(getParentActivity(), null);
                    float f3 = f2;
                    mb9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                    mb9Var.a(eyb.v0(null, eyb.a7, false), eyb.v0(null, eyb.y5, false));
                    mb9Var.b(charSequenceArr[i6], i6 == hoa.o1);
                    int i7 = eyb.c6;
                    xv9 c0 = eyb.c0(eyb.v0(null, i7, false), 2, -1);
                    czb M = gzb.M(i7);
                    mb9Var.setBackground(c0);
                    gzb.j(mb9Var, c0, null, M, null);
                    i5.addView(mb9Var);
                    mb9Var.setOnClickListener(new View.OnClickListener(this) { // from class: fyb
                        public final /* synthetic */ ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = b2;
                            AtomicReference atomicReference2 = atomicReference;
                            int i8 = i6;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b4) {
                                case 0:
                                    hoa.o1 = i8;
                                    SharedPreferences.Editor edit8 = mj7.e1().edit();
                                    edit8.putInt("distanceSystemType", hoa.o1);
                                    edit8.apply();
                                    ii6.g0 = null;
                                    themeActivity.T0 = true;
                                    fh9 M2 = themeActivity.b.M(themeActivity.L);
                                    if (M2 != null) {
                                        themeActivity.a.t(M2, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    hoa.l0 = i8;
                                    SharedPreferences.Editor edit9 = mj7.e1().edit();
                                    edit9.putInt("searchEngineType", hoa.l0);
                                    edit9.apply();
                                    themeActivity.U0 = true;
                                    fh9 M3 = themeActivity.b.M(themeActivity.M);
                                    if (M3 != null) {
                                        themeActivity.a.t(M3, themeActivity.M);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                            }
                        }
                    });
                    i6++;
                    f2 = f3;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131751322, "DistanceUnitsTitle");
                alertDialog$Builder.n(i5);
                alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), null);
                de deVar = alertDialog$Builder.a;
                atomicReference.set(deVar);
                showDialog(deVar);
                return;
            }
            return;
        }
        if (i == this.M) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout i8 = qs9.i(context, 1);
                ArrayList b4 = z4a.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i9 = 0;
                while (i9 < size) {
                    charSequenceArr2[i9] = ((z4a) b4.get(i9)).a;
                    mb9 mb9Var2 = new mb9(getParentActivity(), null);
                    mb9Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    mb9Var2.a(eyb.v0(null, eyb.a7, false), eyb.v0(null, eyb.y5, false));
                    mb9Var2.b(charSequenceArr2[i9], i9 == hoa.l0);
                    int i10 = eyb.c6;
                    xv9 c02 = eyb.c0(eyb.v0(null, i10, false), 2, -1);
                    czb M2 = gzb.M(i10);
                    mb9Var2.setBackground(c02);
                    gzb.j(mb9Var2, c02, null, M2, null);
                    i8.addView(mb9Var2);
                    mb9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: fyb
                        public final /* synthetic */ ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b42 = b;
                            AtomicReference atomicReference22 = atomicReference2;
                            int i82 = i9;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b42) {
                                case 0:
                                    hoa.o1 = i82;
                                    SharedPreferences.Editor edit8 = mj7.e1().edit();
                                    edit8.putInt("distanceSystemType", hoa.o1);
                                    edit8.apply();
                                    ii6.g0 = null;
                                    themeActivity.T0 = true;
                                    fh9 M22 = themeActivity.b.M(themeActivity.L);
                                    if (M22 != null) {
                                        themeActivity.a.t(M22, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    hoa.l0 = i82;
                                    SharedPreferences.Editor edit9 = mj7.e1().edit();
                                    edit9.putInt("searchEngineType", hoa.l0);
                                    edit9.apply();
                                    themeActivity.U0 = true;
                                    fh9 M3 = themeActivity.b.M(themeActivity.M);
                                    if (M3 != null) {
                                        themeActivity.a.t(M3, themeActivity.M);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                            }
                        }
                    });
                    i9++;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder2.a.S = ii6.M0(2131745439, null);
                alertDialog$Builder2.n(i8);
                alertDialog$Builder2.g(ii6.M0(2131752564, "Cancel"), null);
                de deVar2 = alertDialog$Builder2.a;
                atomicReference2.set(deVar2);
                showDialog(deVar2);
                return;
            }
            return;
        }
        if (i == this.N) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout i11 = qs9.i(context, 1);
                mb9 mb9Var3 = new mb9(getParentActivity(), null);
                mb9Var3.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                int i12 = eyb.a7;
                int v0 = eyb.v0(null, i12, false);
                int i13 = eyb.y5;
                mb9Var3.a(v0, eyb.v0(null, i13, false));
                mb9Var3.b(ii6.M0(2131748149, null), !hoa.q0);
                int i14 = eyb.c6;
                xv9 c03 = eyb.c0(eyb.v0(null, i14, false), 2, -1);
                czb M3 = gzb.M(i14);
                mb9Var3.setBackground(c03);
                gzb.j(mb9Var3, c03, null, M3, null);
                i11.addView(mb9Var3);
                mb9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: gyb
                    public final /* synthetic */ ThemeActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b2;
                        AtomicReference atomicReference4 = atomicReference3;
                        ThemeActivity themeActivity = this.b;
                        themeActivity.getClass();
                        switch (b5) {
                            case 0:
                                hoa.q0 = false;
                                hoa.x();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                fh9 M4 = themeActivity.b.M(themeActivity.N);
                                if (M4 != null) {
                                    themeActivity.a.t(M4, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                z6f.c(R.raw.permission_request_microphone, 2131746952, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new uo9(themeActivity, atomicReference4, (byte) 20));
                                hoa.q0 = true;
                                hoa.x();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                fh9 M5 = themeActivity.b.M(themeActivity.N);
                                if (M5 != null) {
                                    themeActivity.a.t(M5, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                mb9 mb9Var4 = new mb9(getParentActivity(), null);
                mb9Var4.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                mb9Var4.a(eyb.v0(null, i12, false), eyb.v0(null, i13, false));
                String M0 = ii6.M0(2131748146, null);
                String M02 = ii6.M0(2131748147, null);
                boolean z5 = hoa.q0;
                mb9Var4.a.setText(M0);
                TextView textView = mb9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                mb9Var4.c.a(z5, false);
                xv9 c04 = eyb.c0(eyb.v0(null, i14, false), 2, -1);
                czb M4 = gzb.M(i14);
                mb9Var4.setBackground(c04);
                gzb.j(mb9Var4, c04, null, M4, null);
                i11.addView(mb9Var4);
                mb9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: gyb
                    public final /* synthetic */ ThemeActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b5 = b;
                        AtomicReference atomicReference4 = atomicReference3;
                        ThemeActivity themeActivity = this.b;
                        themeActivity.getClass();
                        switch (b5) {
                            case 0:
                                hoa.q0 = false;
                                hoa.x();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                fh9 M42 = themeActivity.b.M(themeActivity.N);
                                if (M42 != null) {
                                    themeActivity.a.t(M42, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                z6f.c(R.raw.permission_request_microphone, 2131746952, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new uo9(themeActivity, atomicReference4, (byte) 20));
                                hoa.q0 = true;
                                hoa.x();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                fh9 M5 = themeActivity.b.M(themeActivity.N);
                                if (M5 != null) {
                                    themeActivity.a.t(M5, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = ii6.M0(2131748150, null);
                alertDialog$Builder3.n(i11);
                alertDialog$Builder3.g(ii6.M0(2131752564, "Cancel"), null);
                de deVar3 = alertDialog$Builder3.a;
                atomicReference3.set(deVar3);
                showDialog(deVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            hoa.t0 = !hoa.t0;
            SharedPreferences.Editor edit8 = mj7.e1().edit();
            edit8.putBoolean("direct_share", hoa.t0);
            edit8.apply();
            xta.o(org.telegram.messenger.a.b);
            qy6.d0(glc.t0).o();
            if (view instanceof cvb) {
                ((cvb) view).setChecked(hoa.t0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().h5()) {
                getMessagesController().T4(false);
                if (view instanceof cvb) {
                    ((cvb) view).setChecked(getMessagesController().h5());
                    return;
                }
                return;
            }
            apb apbVar = new apb((Object) this, (Object) view, (byte) 4);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = ii6.M0(2131751772, null);
            alertDialog$Builder4.a.U = ii6.M0(2131751773, null);
            alertDialog$Builder4.j(ii6.M0(2131751776, null), new y0a(this, apbVar, (byte) 11));
            alertDialog$Builder4.g(ii6.M0(2131752564, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = ii6.M0(2131744925, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{ii6.M0(2131751559, "Default"), ii6.M0(2131744921, "SortFirstName"), ii6.M0(2131744920, "SortLastName")}, new px3(this, i, b3));
                    alertDialog$Builder5.g(ii6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!ii6.a0 || f > bm.M(76.0f)) && (ii6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                dx7 dx7Var = (dx7) view;
                if (eyb.o == 0) {
                    eyb.o = 2;
                    dx7Var.setChecked(true);
                } else {
                    eyb.o = 0;
                    dx7Var.setChecked(false);
                }
                eyb.u1();
                eyb.B(true);
                boolean z6 = eyb.o != 0;
                String z0 = z6 ? eyb.z0() : ii6.M0(2131753769, "AutoNightThemeOff");
                if (z6) {
                    int i15 = eyb.o;
                    z0 = jo4.x(i15 == 1 ? ii6.M0(2131753773, "AutoNightScheduled") : i15 == 3 ? ii6.M0(2131753772, "AutoNightSystemDefault") : ii6.M0(2131753782, "AutoNightAdaptive"), " ", z0);
                }
                dx7Var.b(ii6.M0(2131753770, "AutoNightTheme"), z0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!ii6.a0 || f > bm.M(76.0f)) && (ii6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                    presentFragment(new m8d(null));
                    return;
                }
                dx7 dx7Var2 = (dx7) view;
                mj7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
                if (tL_webBrowserSettings != null) {
                    messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                dx7Var2.setChecked(getMessagesController().S2());
                return;
            }
            if (i == this.S) {
                if (eyb.o != 0) {
                    eyb.o = 0;
                    H0(true);
                    eyb.B(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (eyb.o != 1) {
                    eyb.o = 1;
                    if (eyb.p) {
                        I0(null, true);
                    }
                    H0(true);
                    eyb.B(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (eyb.o != 2) {
                    eyb.o = 2;
                    H0(true);
                    eyb.B(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (eyb.o != 3) {
                    eyb.o = 3;
                    H0(true);
                    eyb.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z7 = !eyb.p;
                eyb.p = z7;
                ((cvb) view).setChecked(z7);
                H0(true);
                if (eyb.p) {
                    I0(null, true);
                }
                eyb.B(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = eyb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = eyb.s;
                    i3 = i2 / 60;
                }
                int i16 = i2 - (i3 * 60);
                final wwb wwbVar = (wwb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: hyb
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                        int i19 = (i17 * 60) + i18;
                        int i20 = ThemeActivity.this.b0;
                        int i21 = i;
                        wwb wwbVar2 = wwbVar;
                        if (i21 == i20) {
                            eyb.r = i19;
                            wwbVar2.c(ii6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        } else {
                            eyb.s = i19;
                            wwbVar2.c(ii6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        }
                    }
                }, i3, i16, true));
                return;
            }
            if (i == this.Z) {
                I0(null, true);
                return;
            }
            if (i == this.createNewThemeRow) {
                w0();
                return;
            }
            if (i == this.C0) {
                x0();
                return;
            }
            if (i == this.stickersRow) {
                presentFragment(new StickersActivity(0, null));
            } else if (i == this.E0) {
                presentFragment(new mya());
            } else if (i == this.liteModeRow) {
                presentFragment(new hf6());
            }
        }
    }

    public final /* synthetic */ int B0() {
        return this.sensitiveContentRow;
    }

    public final void C0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        eg9 eg9Var = this.b;
        if (eg9Var == null || !eg9Var.H || (f0Var = this.a) == null) {
            return;
        }
        int i = this.sensitiveContentRow;
        boolean z = false;
        boolean z2 = i >= 0;
        if (contentsettings != null && contentsettings.sensitive_can_change) {
            z = true;
        }
        if (z2 == z) {
            f0Var.g(i);
        } else {
            H0(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(float f, int i) {
        zyb zybVar;
        int i2;
        int i3;
        fh9 M;
        int i4 = this.m0;
        if (i4 != i) {
            this.m0 = i;
            ox0 ox0Var = new ox0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            eg9 eg9Var = this.b;
            if (eg9Var != null && (i3 = this.textSizeRow) >= 0 && (M = eg9Var.M(i3)) != null) {
                View view = M.a;
                if (view instanceof zyb) {
                    zybVar = (zyb) view;
                    if (z || zybVar == null) {
                        ox0Var.run();
                        if (zybVar != null) {
                            zybVar.b();
                        }
                    } else {
                        zybVar.a(f, ox0Var);
                    }
                    if (this.a != null || (i2 = this.l0) < 0) {
                    }
                    fh9 M2 = this.b.M(i2);
                    if (M2 != null) {
                        View view2 = M2.a;
                        if (view2 instanceof vyb) {
                            vyb vybVar = (vyb) view2;
                            int i5 = this.m0;
                            vybVar.d(ii6.M0(i5 == 1 ? 2131748183 : i5 == 2 ? 2131748185 : 2131748187, null), true);
                            return;
                        }
                    }
                    this.a.g(this.l0);
                    return;
                }
            }
            zybVar = null;
            if (z) {
            }
            ox0Var.run();
            if (zybVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean E0(int i, boolean z) {
        if (i == hoa.U0) {
            return false;
        }
        hoa.U0 = i;
        SharedPreferences.Editor edit = mj7.e1().edit();
        edit.putInt("bubbleRadius", hoa.U0);
        edit.commit();
        fh9 M = this.b.M(this.textSizeRow);
        if (M != null) {
            View view = M.a;
            if (view instanceof zyb) {
                zyb zybVar = (zyb) view;
                yd2[] cells = zybVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                zybVar.invalidate();
            }
        }
        fh9 M2 = this.b.M(this.bubbleRadiusRow);
        if (M2 != null) {
            View view2 = M2.a;
            if (view2 instanceof pyb) {
                pyb pybVar = (pyb) view2;
                if (z) {
                    pybVar.requestLayout();
                } else {
                    pybVar.invalidate();
                }
            }
        }
        G0();
        return true;
    }

    public final boolean F0(int i) {
        if (i != hoa.S0) {
            hoa.S0 = i;
            hoa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", hoa.S0);
                edit.commit();
                eyb.M();
                fh9 M = this.b.M(this.textSizeRow);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof zyb) {
                        yd2[] cells = ((zyb) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                G0();
                return true;
            }
        }
        return false;
    }

    public final void G0() {
        zxb zxbVar;
        if (this.s == null) {
            return;
        }
        dyb A0 = eyb.A0();
        cyb i = A0.i(false);
        ArrayList arrayList = A0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = bm.R1() ? 18 : 16;
        dyb A02 = eyb.A0();
        if (hoa.S0 == i2 && hoa.U0 == 17 && A02.T && A02.Z == eyb.n && (i == null || (zxbVar = i.y) == null || "d".equals(zxbVar.c))) {
            this.s.u(4);
        } else {
            this.s.S(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(boolean z) {
        byte b;
        int i;
        int i2;
        int i3;
        TLRPC.TL_theme tL_theme;
        int i4 = this.O0;
        int i5 = this.v0;
        int i6 = this.C0;
        int i7 = this.F;
        this.O0 = 0;
        this.Q = -1;
        this.R = -1;
        this.Y = -1;
        this.Z = -1;
        this.a0 = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.X = -1;
        this.nightThemeRow = -1;
        this.browserRow = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.l0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.h0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.x = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.bubbleRadiusRow = -1;
        this.p0 = -1;
        this.q0 = -1;
        this.r0 = -1;
        this.s0 = -1;
        this.pauseOnRecordRow = -1;
        this.pauseOnMediaRow = -1;
        this.stickersRow = -1;
        this.E0 = -1;
        this.F0 = -1;
        this.G0 = -1;
        this.J0 = -1;
        this.K0 = -1;
        this.H0 = -1;
        this.I0 = -1;
        this.liteModeRow = -1;
        this.L0 = -1;
        this.textSizeRow = -1;
        this.backgroundRow = -1;
        this.changeUserColor = -1;
        this.y = -1;
        this.E = -1;
        this.sensitiveContentRow = -1;
        this.O = -1;
        this.F = -1;
        this.raiseToListenRow = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.P = -1;
        this.x0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.A0 = -1;
        this.B0 = -1;
        this.C0 = -1;
        this.createNewThemeRow = -1;
        this.M0 = -1;
        this.appIconSelectorRow = -1;
        this.N0 = -1;
        this.D0 = -1;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        int size = eyb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            dyb dybVar = (dyb) eyb.F.get(i8);
            if (b == 0 || b == 3 || ((dybVar.b != null || dybVar.o()) && ((tL_theme = dybVar.G) == null || tL_theme.document != null))) {
                if (dybVar.b != null) {
                    arrayList2.add(dybVar);
                } else {
                    arrayList.add(dybVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new ona((byte) 11));
        int i9 = this.O0;
        int i10 = i9 + 1;
        if (b == 3) {
            this.A0 = i9;
            this.u0 = i10;
            this.s0 = i9 + 2;
            this.B0 = i9 + 3;
            this.n0 = i9 + 4;
            this.O0 = i9 + 6;
            this.t0 = i9 + 5;
            boolean z2 = eyb.A0().X != 0;
            this.w = z2;
            tyb tybVar = this.c;
            if (tybVar != null) {
                tybVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.O0;
                this.O0 = i11 + 1;
                this.v0 = i11;
            }
            int i12 = this.O0;
            this.O0 = i12 + 1;
            this.p0 = i12;
            dyb A0 = eyb.A0();
            cyb i13 = A0.i(false);
            ArrayList arrayList3 = A0.c0;
            if (arrayList3 != null && !arrayList3.isEmpty() && i13 != null && i13.a >= 100) {
                int i14 = this.O0;
                this.O0 = i14 + 1;
                this.C0 = i14;
            }
            int i15 = this.O0;
            this.createNewThemeRow = i15;
            this.O0 = i15 + 2;
            this.D0 = i15 + 1;
        } else if (b == 0) {
            this.x = i9;
            this.textSizeRow = i10;
            this.backgroundRow = i9 + 2;
            this.changeUserColor = i9 + 3;
            this.i0 = i9 + 4;
            this.j0 = i9 + 5;
            this.k0 = i9 + 6;
            this.l0 = i9 + 7;
            this.n0 = i9 + 8;
            this.u0 = i9 + 9;
            this.w0 = i9 + 10;
            this.o0 = i9 + 11;
            this.bubbleRadiusRow = i9 + 12;
            this.p0 = i9 + 13;
            this.q0 = i9 + 14;
            this.r0 = i9 + 15;
            this.s0 = i9 + 16;
            this.M0 = i9 + 17;
            this.appIconSelectorRow = i9 + 18;
            this.N0 = i9 + 19;
            this.x0 = i9 + 20;
            this.y0 = i9 + 21;
            this.z0 = i9 + 22;
            this.nightThemeRow = i9 + 23;
            this.browserRow = i9 + 24;
            this.liteModeRow = i9 + 25;
            this.O0 = i9 + 27;
            this.stickersRow = i9 + 26;
            if (DictationAsr.P()) {
                int i16 = this.O0;
                this.O0 = i16 + 1;
                this.E0 = i16;
            }
            int i17 = this.O0;
            this.G0 = i17;
            this.J0 = i17 + 1;
            this.G = i17 + 2;
            int i18 = i17 + 4;
            this.O0 = i18;
            this.raiseToListenRow = i17 + 3;
            if (hoa.o0) {
                int i19 = i17 + 5;
                this.O0 = i19;
                this.F = i18;
                i18 = i19;
            }
            this.pauseOnRecordRow = i18;
            this.pauseOnMediaRow = i18 + 1;
            this.N = i18 + 2;
            this.H0 = i18 + 3;
            this.K0 = i18 + 4;
            this.O0 = i18 + 6;
            this.E = i18 + 5;
            TL_account.contentSettings contentsettings = getMessagesController().g5;
            if (contentsettings != null && contentsettings.sensitive_can_change) {
                int i20 = this.O0;
                this.O0 = i20 + 1;
                this.sensitiveContentRow = i20;
            }
            int i21 = this.O0;
            this.H = i21;
            this.L = i21 + 1;
            this.O0 = i21 + 3;
            this.I0 = i21 + 2;
        } else {
            this.S = i9;
            this.T = i10;
            int i22 = i9 + 3;
            this.O0 = i22;
            this.U = i9 + 2;
            if (Build.VERSION.SDK_INT >= 29) {
                int i23 = i9 + 4;
                this.O0 = i23;
                this.V = i22;
                i22 = i23;
            }
            int i24 = i22 + 1;
            this.O0 = i24;
            this.W = i22;
            int i25 = eyb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.O0 = i26;
                this.Y = i22 + 2;
                if (eyb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.O0 = i24;
                    this.a0 = i22 + 4;
                    if (eyb.o != 0) {
                        this.h0 = i24;
                        this.O0 = i24 + 2;
                        this.t0 = i24 + 1;
                        boolean z3 = eyb.J.X != 0;
                        this.w = z3;
                        tyb tybVar2 = this.c;
                        if (tybVar2 != null) {
                            tybVar2.setDrawDivider(z3);
                        }
                        if (this.w) {
                            int i27 = this.O0;
                            this.O0 = i27 + 1;
                            this.v0 = i27;
                        }
                        int i28 = this.O0;
                        this.O0 = i28 + 1;
                        this.w0 = i28;
                    }
                } else {
                    this.b0 = i26;
                    this.c0 = i22 + 4;
                    i = i22 + 6;
                    this.O0 = i;
                    this.d0 = i22 + 5;
                    i24 = i;
                    if (eyb.o != 0) {
                    }
                }
            } else {
                if (i25 == 2) {
                    this.e0 = i24;
                    this.f0 = i22 + 2;
                    i = i22 + 4;
                    this.O0 = i;
                    this.g0 = i22 + 3;
                    i24 = i;
                }
                if (eyb.o != 0) {
                }
            }
        }
        tyb tybVar3 = this.c;
        if (tybVar3 != null) {
            int width = this.b.getWidth();
            int i29 = tybVar3.p3;
            org.telegram.ui.Cells.e eVar = tybVar3.l3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (tybVar3.k3 != (tybVar3.o3 == 1 ? eyb.J : eyb.A0())) {
                    tybVar3.H1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.Q0) != (i3 = eyb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        of9 of9Var = (of9) this.b.M(i32);
                        if (of9Var != null) {
                            View view = of9Var.a;
                            if (view instanceof k1c) {
                                ((k1c) view).setTypeChecked(i32 == eyb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = eyb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.Q0;
                        if (i34 == 0) {
                            this.a.p(i31, this.O0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, eyb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, eyb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.Q0;
                        if (i35 == 0) {
                            this.a.p(i31, this.O0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, eyb.p ? 4 : 5);
                            this.a.p(i31, 3);
                        } else if (i35 == 3) {
                            this.a.p(i31, 3);
                        }
                    } else if (i33 == 3) {
                        int i36 = this.Q0;
                        if (i36 == 0) {
                            this.a.p(i31, this.O0 - i31);
                        } else if (i36 == 2) {
                            this.a.q(i31, 3);
                        } else if (i36 == 1) {
                            this.a.q(i31, eyb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.R0;
                    boolean z5 = eyb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, eyb.p ? 2 : 3);
                    }
                }
            } else if (z || this.Q0 == -1) {
                f0Var.f();
            } else {
                int i38 = this.v0;
                if (i5 == -1) {
                    if (i38 != -1) {
                        f0Var.i(i38);
                        int i39 = this.C0;
                        if (i6 != -1) {
                            if (i39 != -1) {
                                this.a.i(i39);
                            }
                        } else if (i39 == -1) {
                            this.a.s(i6);
                        }
                        int i40 = this.F;
                        if (i7 != -1) {
                            if (i40 != -1) {
                                this.a.i(i40);
                            }
                        } else if (i40 == -1) {
                            this.a.s(i7);
                        }
                    }
                    if (i38 != -1) {
                        f0Var.g(i38);
                    }
                    int i392 = this.C0;
                    if (i6 != -1) {
                    }
                    int i402 = this.F;
                    if (i7 != -1) {
                    }
                } else {
                    if (i38 == -1) {
                        f0Var.s(i5);
                        if (i6 != -1) {
                            i6--;
                        }
                        int i3922 = this.C0;
                        if (i6 != -1) {
                        }
                        int i4022 = this.F;
                        if (i7 != -1) {
                        }
                    }
                    if (i38 != -1) {
                    }
                    int i39222 = this.C0;
                    if (i6 != -1) {
                    }
                    int i40222 = this.F;
                    if (i7 != -1) {
                    }
                }
            }
        }
        if (b == 1) {
            this.R0 = eyb.p;
            this.Q0 = eyb.o;
        }
        G0();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I0(Location location, boolean z) {
        Location location2;
        of9 of9Var;
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
        Activity parentActivity = getParentActivity();
        byte b = 2;
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            return;
        }
        byte b2 = 1;
        if (getParentActivity() != null) {
            if (!getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
                return;
            }
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = eyb.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, eyb.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = ii6.M0(2131749268, "GpsDisabledAlertText");
                    alertDialog$Builder.j(ii6.M0(2131751765, "ConnectingToProxyEnable"), new nyb(this, b));
                    alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    cg4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.P0) {
                    }
                    if (location2 == null) {
                    }
                    eyb.x = location2.getLatitude();
                    eyb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(eyb.x, eyb.y);
                    eyb.v = calculateSunriseSunset[0];
                    eyb.t = calculateSunriseSunset[1];
                    eyb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    eyb.u = calendar.get(5);
                    Utilities.e.b(new myb(this, b2));
                    of9Var = (of9) this.b.M(this.a0);
                    if (of9Var != null) {
                    }
                    if (eyb.p) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (location2 == null) {
                location2 = locationManager.getLastKnownLocation("passive");
            }
        } catch (Exception e3) {
            e = e3;
            location2 = location;
        }
        if (location2 != null || z) {
            if (!this.P0) {
                this.P0 = true;
                LocationManager locationManager2 = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
                try {
                    locationManager2.requestLocationUpdates("gps", 1L, 0.0f, this.V0);
                } catch (Exception e4) {
                    cg4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.W0);
                } catch (Exception e5) {
                    cg4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        eyb.x = location2.getLatitude();
        eyb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(eyb.x, eyb.y);
        eyb.v = calculateSunriseSunset2[0];
        eyb.t = calculateSunriseSunset2[1];
        eyb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        eyb.u = calendar2.get(5);
        Utilities.e.b(new myb(this, b2));
        of9Var = (of9) this.b.M(this.a0);
        if (of9Var != null) {
            View view = of9Var.a;
            if (view instanceof ovb) {
                ((ovb) view).setText(y0());
            }
        }
        if (eyb.p || eyb.o != 1) {
            return;
        }
        eyb.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.X5));
        hashSet.add(Integer.valueOf(eyb.dd));
        hashSet.add(Integer.valueOf(eyb.xb));
        hashSet.add(Integer.valueOf(eyb.wb));
        hashSet.add(Integer.valueOf(eyb.vb));
        hashSet.add(Integer.valueOf(eyb.ub));
        hashSet.add(Integer.valueOf(eyb.Qc));
        hashSet.add(Integer.valueOf(eyb.na));
        hashSet.add(Integer.valueOf(eyb.nb));
        hashSet.add(Integer.valueOf(eyb.mb));
        hashSet.add(Integer.valueOf(eyb.qb));
        hashSet.add(Integer.valueOf(eyb.pb));
        hashSet.add(Integer.valueOf(eyb.ob));
        hashSet.add(Integer.valueOf(eyb.lb));
        hashSet.add(Integer.valueOf(eyb.Oc));
        hashSet.add(Integer.valueOf(eyb.la));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.Cj));
        hashSet.add(Integer.valueOf(eyb.Ej));
        hashSet.add(Integer.valueOf(eyb.vi));
        hashSet.add(Integer.valueOf(eyb.g6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.C6));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.Z0 = !eyb.i1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        cva cvaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            cvaVar.setTitle(ii6.M0(2131752853, "BrowseThemes"));
            iva D = this.simpleActionBar.D();
            eb9 eb9Var = new eb9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
            this.X0 = eb9Var;
            if (this.Z0) {
                eb9Var.I(eb9Var.e[0] - 1);
            } else {
                eb9Var.I(0);
            }
            eb9 eb9Var2 = this.X0;
            eb9Var2.h = true;
            D.getClass();
            this.s = D.b(5, 0, null, eb9Var2, bm.M(48.0f), null);
        } else if (b2 == 0) {
            cvaVar.setTitle(ii6.M0(2131752169, "ChatSettings"));
            jva a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(ii6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, ii6.M0(2131745060, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, ii6.M0(2131751178, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, ii6.M0(2131751668, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, ii6.M0(2131743704, "ThemeResetToDefaults"));
            if (getMessagesController().g5 == null) {
                getMessagesController().R0(new ip9(this, (byte) 22));
            }
        } else {
            cvaVar.setTitle(ii6.M0(2131753770, null));
        }
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new oyb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eg9 eg9Var = new eg9(context, null);
        this.b = eg9Var;
        eg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new ob6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ve3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, j3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new y0a(this, context, (byte) 12));
        if (b2 == 0) {
            ve3 ve3Var = new ve3();
            ve3Var.n(350L);
            ve3Var.o(f73.h);
            ve3Var.C = false;
            ve3Var.m = false;
            this.b.setItemAnimator(ve3Var);
        }
        if (this.Y0) {
            H0(false);
            this.Y0 = false;
            this.b.A0(this.a.e.O0 - 1);
            bm.g3(new myb(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        de deVar;
        int i4;
        int i5;
        if (i == sv7.A4) {
            I0(null, true);
            return;
        }
        if (i == sv7.E4 || i == sv7.n4) {
            eg9 eg9Var = this.b;
            if (eg9Var != null) {
                eg9Var.m1();
            }
            G0();
            return;
        }
        if (i == sv7.W5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == sv7.v4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.v0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == sv7.t4) {
            H0(true);
            return;
        }
        if (i == sv7.N2) {
            dyb dybVar = (dyb) objArr[0];
            cyb cybVar = (cyb) objArr[1];
            if (dybVar == this.h && cybVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().P2);
                sb.append("/addtheme/");
                sb.append((cybVar != null ? cybVar.r : dybVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new una(getParentActivity(), null, sb2, false, sb2, false, null));
                de deVar2 = this.r;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == sv7.O2) {
            dyb dybVar2 = (dyb) objArr[0];
            cyb cybVar2 = (cyb) objArr[1];
            if (dybVar2 == this.h && cybVar2 == this.n && (deVar = this.r) == null) {
                deVar.dismiss();
                return;
            }
            return;
        }
        if (i == sv7.x4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (dyb) objArr[0];
            this.n = (cyb) objArr[1];
            de deVar3 = new de(3, null, getParentActivity());
            this.r = deVar3;
            deVar3.j0 = true;
            showDialog(deVar3, new zi8(this, (byte) 12));
            return;
        }
        if (i != sv7.y4) {
            if (i == sv7.Z4) {
                int i6 = this.u0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == sv7.W3 || i == sv7.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        G0();
        if (this.f == 3) {
            boolean i1 = eyb.i1();
            boolean z = !i1;
            if (this.Z0 != z) {
                this.Z0 = z;
                eb9 eb9Var = this.X0;
                eb9Var.L(!i1 ? eb9Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.u0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof vf3) {
                        ((vf3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.b, 16, new Class[]{wwb.class, cvb.class, wl5.class, l01.class, k1c.class, zyb.class, pyb.class, syb.class, dx7.class, org.telegram.ui.Cells.f.class, uyb.class, yub.class, bc8.class, qqb.class, vf3.class, os.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
        arrayList.add(new izb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.m8));
        int i = eyb.k6;
        arrayList.add(new izb(this.b, 0, new Class[]{yub.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.b, 0, new Class[]{yub.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, i));
        int i2 = eyb.G6;
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        int i3 = eyb.H6;
        arrayList.add(new izb(this.b, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i3));
        arrayList.add(new izb(this.b, 0, new Class[]{syb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.a7));
        arrayList.add(new izb(this.b, 0, new Class[]{syb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.b7));
        arrayList.add(new izb(this.b, 0, new Class[]{dx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(this.b, 0, new Class[]{dx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i3));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Pc));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Fd));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Lb));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Hd));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Nb));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Jd));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Ob));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Ld));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Qb));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Yd));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.dc));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Zd));
        arrayList.add(new izb(this.b, 0, new Class[]{zyb.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Yb));
        int i4 = eyb.B6;
        arrayList.add(new izb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (hzb) null, i4));
        int i5 = eyb.C6;
        arrayList.add(new izb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (hzb) null, i5));
        arrayList.addAll(laf.a(new b20(this, (byte) 21), i4, eyb.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        sv7.e().b(this, sv7.A4);
        sv7.e().b(this, sv7.E4);
        sv7.e().b(this, sv7.t4);
        sv7.e().b(this, sv7.v4);
        sv7.e().b(this, sv7.n4);
        sv7.e().b(this, sv7.x4);
        sv7.e().b(this, sv7.y4);
        sv7.e().b(this, sv7.Z4);
        getNotificationCenter().b(this, sv7.T3);
        getNotificationCenter().b(this, sv7.W3);
        getNotificationCenter().b(this, sv7.N2);
        getNotificationCenter().b(this, sv7.O2);
        getNotificationCenter().b(this, sv7.W5);
        if (this.f == 0) {
            eyb.k1(this.currentAccount, true);
            eyb.C(true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.P0 = false;
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
        locationManager.removeUpdates(this.V0);
        locationManager.removeUpdates(this.W0);
        sv7.e().n(this, sv7.A4);
        sv7.e().n(this, sv7.E4);
        sv7.e().n(this, sv7.t4);
        sv7.e().n(this, sv7.v4);
        sv7.e().n(this, sv7.n4);
        sv7.e().n(this, sv7.x4);
        sv7.e().n(this, sv7.y4);
        sv7.e().n(this, sv7.Z4);
        getNotificationCenter().n(this, sv7.T3);
        getNotificationCenter().n(this, sv7.W3);
        getNotificationCenter().n(this, sv7.N2);
        getNotificationCenter().n(this, sv7.O2);
        getNotificationCenter().n(this, sv7.W5);
        eyb.u1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            H0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            bm.Y2(getParentActivity(), this.classGuid);
            bm.j3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ii6.M0(2131747969, "NewTheme");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131751670, "CreateNewThemeAlert");
        alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), null);
        alertDialog$Builder.j(ii6.M0(2131751662, "CreateTheme"), new nyb(this, (byte) 1));
        showDialog(deVar);
    }

    public final void x0() {
        dyb A0 = eyb.A0();
        presentFragment(new y0c(A0, false, 1, A0.i(false).a >= 100, this.f == 1));
    }

    public final void z0(apb apbVar) {
        Activity parentActivity = getParentActivity();
        J0(this.currentAccount, getResourceProvider(), new uo9(this, apbVar, (byte) 21), parentActivity);
    }
}
