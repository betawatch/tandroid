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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements nv7 {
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
    public final zj6 V0;
    public int W;
    public final zj6 W0;
    public int X;
    public db9 X0;
    public int Y;
    public boolean Y0;
    public int Z;
    public boolean Z0;
    public f0 a;
    public int a0;
    private int appIconSelectorRow;
    public dg9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public ryb c;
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
    public byb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public ayb n;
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
    public iva s;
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
    /* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public byb d;
        public ayb e;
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
            paint.setAlpha(rv7.d4);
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
            accessibilityNodeInfo.setText(hi6.M0(2131751974, "ColorPickerMainColor"));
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
        this.m0 = goa.C0 ? 1 : goa.D0 ? 2 : 0;
        byte b = 2;
        this.V0 = new zj6(this, b);
        this.W0 = new zj6(this, b);
        this.f = i;
        H0(true);
    }

    public static void J0(final int i, final yxb yxbVar, final xmc xmcVar, final Context context) {
        final lj7 s1 = lj7.s1(i);
        final String str = s1.n4.Y2.f;
        String str2 = s1.n4.Z2.f;
        final int f = s1.n4.O0.f();
        if (TextUtils.isEmpty(str) || !s1.n4.l.f) {
            xmcVar.a(Boolean.TRUE);
            return;
        }
        vy0 g = ps9.g(1, yxbVar, context, false);
        LinearLayout i2 = ps9.i(context, 1);
        i2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        g.N = i2;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(80.0f);
        int i3 = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.u0(i3, yxbVar));
        azb M2 = ezb.M(i3);
        frameLayout.setBackground(H);
        ezb.j(frameLayout, H, M2, null, yxbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, h3f.e(50, 50, 17));
        i2.addView(frameLayout, h3f.t(80, 80, 1, 0, 20, 0, 8));
        int i4 = cyb.d5;
        TextView b = kbf.b(context, 20.0f, i4, true, yxbVar);
        b.setText(hi6.M0(2131754292, null));
        b.setGravity(17);
        i2.addView(b, h3f.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = kbf.b(context, 14.0f, i4, false, yxbVar);
        b2.setText(bm.V2(hi6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        i2.addView(b2, h3f.t(-1, -2, 7, 24, 0, 24, 0));
        final o61 o61Var = new o61(yxbVar, context, true);
        o61Var.i(hi6.M0(2131754298, null), false, true);
        o61Var.setOnClickListener(new View.OnClickListener() { // from class: gyb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final o61 o61Var2 = o61.this;
                if (o61Var2.R) {
                    return;
                }
                o61Var2.setLoading(true);
                final lj7 lj7Var = s1;
                final String str3 = str;
                final int i5 = i;
                final Context context2 = context;
                final yxb yxbVar2 = yxbVar;
                final int i6 = f;
                final xmc xmcVar2 = xmcVar;
                final vy0[] vy0VarArr = r9;
                x6f.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new xmc() { // from class: hyb
                    @Override // xmc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final o61 o61Var3 = o61.this;
                        if (!booleanValue) {
                            o61Var3.setLoading(false);
                            return;
                        }
                        final lj7 lj7Var2 = lj7Var;
                        qlc a2 = lj7Var2.a2();
                        final int i7 = i5;
                        final Context context3 = context2;
                        final yxb yxbVar3 = yxbVar2;
                        final int i8 = i6;
                        final xmc xmcVar3 = xmcVar2;
                        final vy0[] vy0VarArr2 = vy0VarArr;
                        a2.a(str3, null, new xmc() { // from class: iyb
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [jyb, umc] */
                            @Override // xmc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                o61 o61Var4 = o61.this;
                                if (l == null) {
                                    o61Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User X1 = lj7Var2.X1(l);
                                if (X1 == null) {
                                    o61Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    o61Var4.setLoading(false);
                                    return;
                                }
                                iad b3 = iad.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final fy0 fy0Var = new fy0(context3, yxbVar3);
                                final int i9 = i8;
                                final xmc xmcVar4 = xmcVar3;
                                ?? r6 = new umc() { // from class: jyb
                                    @Override // umc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i9) : ((Boolean) obj3).booleanValue();
                                        fy0Var.m(false);
                                        xmcVar4.a(Boolean.valueOf(booleanValue2));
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
        i2.addView(o61Var, h3f.t(-1, 48, 7, 2, 29, 2, 14));
        g.show();
        final vy0[] vy0VarArr = {g};
        g.G();
    }

    public static String y0() {
        int i = cyb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = cyb.t;
        int i4 = i3 / 60;
        return hi6.a0("AutoNightUpdateLocationInfo", null, 2131753766, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final void A0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences e1 = lj7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            goa.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof avb) {
                ((avb) view).setChecked(z2);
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
            xc8 xc8Var = new xc8();
            xc8Var.I = this;
            presentFragment(xc8Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences e12 = lj7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof avb) {
                ((avb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            goa.n0 = !goa.n0;
            SharedPreferences.Editor edit3 = lj7.e1().edit();
            edit3.putBoolean("raise_to_speak", goa.n0);
            edit3.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.n0);
                return;
            }
            return;
        }
        if (i == this.G) {
            goa.p0 = !goa.p0;
            SharedPreferences.Editor edit4 = lj7.e1().edit();
            edit4.putBoolean("next_media_on_tap", goa.p0);
            edit4.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.p0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            goa.o0 = !goa.o0;
            SharedPreferences.Editor edit5 = lj7.e1().edit();
            edit5.putBoolean("raise_to_listen", goa.o0);
            edit5.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.o0);
            }
            if (!goa.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof avb) {
                        this.b.getClass();
                        if (RecyclerView.T(childAt) == this.F) {
                            ((avb) childAt).setChecked(false);
                        }
                    }
                }
            }
            H0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            goa.A0 = !goa.A0;
            SharedPreferences.Editor edit6 = lj7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", goa.A0);
            edit6.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.A0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            goa.B0 = !goa.B0;
            SharedPreferences.Editor edit7 = lj7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", goa.B0);
            edit7.apply();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.B0);
                return;
            }
            return;
        }
        byte b3 = 3;
        byte b4 = 2;
        float f2 = 4.0f;
        if (i == this.L) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout i5 = ps9.i(context, 1);
                CharSequence[] charSequenceArr = {hi6.M0(2131751325, "DistanceUnitsAutomatic"), hi6.M0(2131751324, "DistanceUnitsKilometers"), hi6.M0(2131751323, "DistanceUnitsMiles")};
                final int i6 = 0;
                while (i6 < 3) {
                    lb9 lb9Var = new lb9(getParentActivity(), null);
                    float f3 = f2;
                    lb9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                    lb9Var.a(cyb.v0(null, cyb.a7, false), cyb.v0(null, cyb.y5, false));
                    lb9Var.b(charSequenceArr[i6], i6 == goa.o1);
                    int i7 = cyb.c6;
                    wv9 c0 = cyb.c0(cyb.v0(null, i7, false), 2, -1);
                    azb M = ezb.M(i7);
                    lb9Var.setBackground(c0);
                    ezb.j(lb9Var, c0, null, M, null);
                    i5.addView(lb9Var);
                    lb9Var.setOnClickListener(new View.OnClickListener(this) { // from class: dyb
                        public final /* synthetic */ ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b5 = b2;
                            AtomicReference atomicReference2 = atomicReference;
                            int i8 = i6;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b5) {
                                case 0:
                                    goa.o1 = i8;
                                    SharedPreferences.Editor edit8 = lj7.e1().edit();
                                    edit8.putInt("distanceSystemType", goa.o1);
                                    edit8.apply();
                                    hi6.g0 = null;
                                    themeActivity.T0 = true;
                                    eh9 M2 = themeActivity.b.M(themeActivity.L);
                                    if (M2 != null) {
                                        themeActivity.a.t(M2, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    goa.l0 = i8;
                                    SharedPreferences.Editor edit9 = lj7.e1().edit();
                                    edit9.putInt("searchEngineType", goa.l0);
                                    edit9.apply();
                                    themeActivity.U0 = true;
                                    eh9 M3 = themeActivity.b.M(themeActivity.M);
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
                alertDialog$Builder.a.S = hi6.M0(2131751322, "DistanceUnitsTitle");
                alertDialog$Builder.n(i5);
                alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), null);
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
                LinearLayout i8 = ps9.i(context, 1);
                ArrayList b5 = y4a.b();
                int size = b5.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i9 = 0;
                while (i9 < size) {
                    charSequenceArr2[i9] = ((y4a) b5.get(i9)).a;
                    lb9 lb9Var2 = new lb9(getParentActivity(), null);
                    lb9Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    lb9Var2.a(cyb.v0(null, cyb.a7, false), cyb.v0(null, cyb.y5, false));
                    lb9Var2.b(charSequenceArr2[i9], i9 == goa.l0);
                    int i10 = cyb.c6;
                    wv9 c02 = cyb.c0(cyb.v0(null, i10, false), 2, -1);
                    azb M2 = ezb.M(i10);
                    lb9Var2.setBackground(c02);
                    ezb.j(lb9Var2, c02, null, M2, null);
                    i8.addView(lb9Var2);
                    lb9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: dyb
                        public final /* synthetic */ ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b52 = b;
                            AtomicReference atomicReference22 = atomicReference2;
                            int i82 = i9;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b52) {
                                case 0:
                                    goa.o1 = i82;
                                    SharedPreferences.Editor edit8 = lj7.e1().edit();
                                    edit8.putInt("distanceSystemType", goa.o1);
                                    edit8.apply();
                                    hi6.g0 = null;
                                    themeActivity.T0 = true;
                                    eh9 M22 = themeActivity.b.M(themeActivity.L);
                                    if (M22 != null) {
                                        themeActivity.a.t(M22, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    goa.l0 = i82;
                                    SharedPreferences.Editor edit9 = lj7.e1().edit();
                                    edit9.putInt("searchEngineType", goa.l0);
                                    edit9.apply();
                                    themeActivity.U0 = true;
                                    eh9 M3 = themeActivity.b.M(themeActivity.M);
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
                alertDialog$Builder2.a.S = hi6.M0(2131745439, null);
                alertDialog$Builder2.n(i8);
                alertDialog$Builder2.g(hi6.M0(2131752564, "Cancel"), null);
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
                LinearLayout i11 = ps9.i(context, 1);
                lb9 lb9Var3 = new lb9(getParentActivity(), null);
                lb9Var3.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                int i12 = cyb.a7;
                int v0 = cyb.v0(null, i12, false);
                int i13 = cyb.y5;
                lb9Var3.a(v0, cyb.v0(null, i13, false));
                lb9Var3.b(hi6.M0(2131748149, null), !goa.q0);
                int i14 = cyb.c6;
                wv9 c03 = cyb.c0(cyb.v0(null, i14, false), 2, -1);
                azb M3 = ezb.M(i14);
                lb9Var3.setBackground(c03);
                ezb.j(lb9Var3, c03, null, M3, null);
                i11.addView(lb9Var3);
                lb9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: eyb
                    public final /* synthetic */ ThemeActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b6 = b2;
                        AtomicReference atomicReference4 = atomicReference3;
                        ThemeActivity themeActivity = this.b;
                        themeActivity.getClass();
                        switch (b6) {
                            case 0:
                                goa.q0 = false;
                                goa.x();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                eh9 M4 = themeActivity.b.M(themeActivity.N);
                                if (M4 != null) {
                                    themeActivity.a.t(M4, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                x6f.c(R.raw.permission_request_microphone, 2131746952, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new to9(themeActivity, atomicReference4, (byte) 20));
                                goa.q0 = true;
                                goa.x();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                eh9 M5 = themeActivity.b.M(themeActivity.N);
                                if (M5 != null) {
                                    themeActivity.a.t(M5, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                lb9 lb9Var4 = new lb9(getParentActivity(), null);
                lb9Var4.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                lb9Var4.a(cyb.v0(null, i12, false), cyb.v0(null, i13, false));
                String M0 = hi6.M0(2131748146, null);
                String M02 = hi6.M0(2131748147, null);
                boolean z5 = goa.q0;
                lb9Var4.a.setText(M0);
                TextView textView = lb9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                lb9Var4.c.a(z5, false);
                wv9 c04 = cyb.c0(cyb.v0(null, i14, false), 2, -1);
                azb M4 = ezb.M(i14);
                lb9Var4.setBackground(c04);
                ezb.j(lb9Var4, c04, null, M4, null);
                i11.addView(lb9Var4);
                lb9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: eyb
                    public final /* synthetic */ ThemeActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b6 = b;
                        AtomicReference atomicReference4 = atomicReference3;
                        ThemeActivity themeActivity = this.b;
                        themeActivity.getClass();
                        switch (b6) {
                            case 0:
                                goa.q0 = false;
                                goa.x();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                eh9 M42 = themeActivity.b.M(themeActivity.N);
                                if (M42 != null) {
                                    themeActivity.a.t(M42, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                x6f.c(R.raw.permission_request_microphone, 2131746952, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new to9(themeActivity, atomicReference4, (byte) 20));
                                goa.q0 = true;
                                goa.x();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                eh9 M5 = themeActivity.b.M(themeActivity.N);
                                if (M5 != null) {
                                    themeActivity.a.t(M5, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = hi6.M0(2131748150, null);
                alertDialog$Builder3.n(i11);
                alertDialog$Builder3.g(hi6.M0(2131752564, "Cancel"), null);
                de deVar3 = alertDialog$Builder3.a;
                atomicReference3.set(deVar3);
                showDialog(deVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            goa.t0 = !goa.t0;
            SharedPreferences.Editor edit8 = lj7.e1().edit();
            edit8.putBoolean("direct_share", goa.t0);
            edit8.apply();
            wta.o(org.telegram.messenger.a.b);
            py6.d0(dlc.t0).o();
            if (view instanceof avb) {
                ((avb) view).setChecked(goa.t0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().h5()) {
                getMessagesController().T4(false);
                if (view instanceof avb) {
                    ((avb) view).setChecked(getMessagesController().h5());
                    return;
                }
                return;
            }
            gsb gsbVar = new gsb(this, view, b3);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = hi6.M0(2131751772, null);
            alertDialog$Builder4.a.U = hi6.M0(2131751773, null);
            alertDialog$Builder4.j(hi6.M0(2131751776, null), new x0a(this, gsbVar, (byte) 11));
            alertDialog$Builder4.g(hi6.M0(2131752564, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = hi6.M0(2131744925, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{hi6.M0(2131751559, "Default"), hi6.M0(2131744921, "SortFirstName"), hi6.M0(2131744920, "SortLastName")}, new ox3(this, i, b4));
                    alertDialog$Builder5.g(hi6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!hi6.a0 || f > bm.M(76.0f)) && (hi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                cx7 cx7Var = (cx7) view;
                if (cyb.o == 0) {
                    cyb.o = 2;
                    cx7Var.setChecked(true);
                } else {
                    cyb.o = 0;
                    cx7Var.setChecked(false);
                }
                cyb.u1();
                cyb.B(true);
                boolean z6 = cyb.o != 0;
                String z0 = z6 ? cyb.z0() : hi6.M0(2131753769, "AutoNightThemeOff");
                if (z6) {
                    int i15 = cyb.o;
                    z0 = io4.x(i15 == 1 ? hi6.M0(2131753773, "AutoNightScheduled") : i15 == 3 ? hi6.M0(2131753772, "AutoNightSystemDefault") : hi6.M0(2131753782, "AutoNightAdaptive"), " ", z0);
                }
                cx7Var.b(hi6.M0(2131753770, "AutoNightTheme"), z0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!hi6.a0 || f > bm.M(76.0f)) && (hi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                    presentFragment(new j8d(null));
                    return;
                }
                cx7 cx7Var2 = (cx7) view;
                lj7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
                if (tL_webBrowserSettings != null) {
                    messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                cx7Var2.setChecked(getMessagesController().S2());
                return;
            }
            if (i == this.S) {
                if (cyb.o != 0) {
                    cyb.o = 0;
                    H0(true);
                    cyb.B(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (cyb.o != 1) {
                    cyb.o = 1;
                    if (cyb.p) {
                        I0(null, true);
                    }
                    H0(true);
                    cyb.B(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (cyb.o != 2) {
                    cyb.o = 2;
                    H0(true);
                    cyb.B(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (cyb.o != 3) {
                    cyb.o = 3;
                    H0(true);
                    cyb.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z7 = !cyb.p;
                cyb.p = z7;
                ((avb) view).setChecked(z7);
                H0(true);
                if (cyb.p) {
                    I0(null, true);
                }
                cyb.B(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = cyb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = cyb.s;
                    i3 = i2 / 60;
                }
                int i16 = i2 - (i3 * 60);
                final uwb uwbVar = (uwb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: fyb
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                        int i19 = (i17 * 60) + i18;
                        int i20 = ThemeActivity.this.b0;
                        int i21 = i;
                        uwb uwbVar2 = uwbVar;
                        if (i21 == i20) {
                            cyb.r = i19;
                            uwbVar2.c(hi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        } else {
                            cyb.s = i19;
                            uwbVar2.c(hi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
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
                presentFragment(new lya());
            } else if (i == this.liteModeRow) {
                presentFragment(new gf6());
            }
        }
    }

    public final /* synthetic */ int B0() {
        return this.sensitiveContentRow;
    }

    public final void C0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        dg9 dg9Var = this.b;
        if (dg9Var == null || !dg9Var.H || (f0Var = this.a) == null) {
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
        xyb xybVar;
        int i2;
        int i3;
        eh9 M;
        int i4 = this.m0;
        if (i4 != i) {
            this.m0 = i;
            ox0 ox0Var = new ox0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            dg9 dg9Var = this.b;
            if (dg9Var != null && (i3 = this.textSizeRow) >= 0 && (M = dg9Var.M(i3)) != null) {
                View view = M.a;
                if (view instanceof xyb) {
                    xybVar = (xyb) view;
                    if (z || xybVar == null) {
                        ox0Var.run();
                        if (xybVar != null) {
                            xybVar.b();
                        }
                    } else {
                        xybVar.a(f, ox0Var);
                    }
                    if (this.a != null || (i2 = this.l0) < 0) {
                    }
                    eh9 M2 = this.b.M(i2);
                    if (M2 != null) {
                        View view2 = M2.a;
                        if (view2 instanceof tyb) {
                            tyb tybVar = (tyb) view2;
                            int i5 = this.m0;
                            tybVar.d(hi6.M0(i5 == 1 ? 2131748183 : i5 == 2 ? 2131748185 : 2131748187, null), true);
                            return;
                        }
                    }
                    this.a.g(this.l0);
                    return;
                }
            }
            xybVar = null;
            if (z) {
            }
            ox0Var.run();
            if (xybVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean E0(int i, boolean z) {
        if (i == goa.U0) {
            return false;
        }
        goa.U0 = i;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putInt("bubbleRadius", goa.U0);
        edit.commit();
        eh9 M = this.b.M(this.textSizeRow);
        if (M != null) {
            View view = M.a;
            if (view instanceof xyb) {
                xyb xybVar = (xyb) view;
                yd2[] cells = xybVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                xybVar.invalidate();
            }
        }
        eh9 M2 = this.b.M(this.bubbleRadiusRow);
        if (M2 != null) {
            View view2 = M2.a;
            if (view2 instanceof nyb) {
                nyb nybVar = (nyb) view2;
                if (z) {
                    nybVar.requestLayout();
                } else {
                    nybVar.invalidate();
                }
            }
        }
        G0();
        return true;
    }

    public final boolean F0(int i) {
        if (i != goa.S0) {
            goa.S0 = i;
            goa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", goa.S0);
                edit.commit();
                cyb.M();
                eh9 M = this.b.M(this.textSizeRow);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof xyb) {
                        yd2[] cells = ((xyb) view).a.getCells();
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
        xxb xxbVar;
        if (this.s == null) {
            return;
        }
        byb A0 = cyb.A0();
        ayb i = A0.i(false);
        ArrayList arrayList = A0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = bm.R1() ? 18 : 16;
        byb A02 = cyb.A0();
        if (goa.S0 == i2 && goa.U0 == 17 && A02.T && A02.Z == cyb.n && (i == null || (xxbVar = i.y) == null || "d".equals(xxbVar.c))) {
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
        int size = cyb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            byb bybVar = (byb) cyb.F.get(i8);
            if (b == 0 || b == 3 || ((bybVar.b != null || bybVar.o()) && ((tL_theme = bybVar.G) == null || tL_theme.document != null))) {
                if (bybVar.b != null) {
                    arrayList2.add(bybVar);
                } else {
                    arrayList.add(bybVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new nna((byte) 11));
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
            boolean z2 = cyb.A0().X != 0;
            this.w = z2;
            ryb rybVar = this.c;
            if (rybVar != null) {
                rybVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.O0;
                this.O0 = i11 + 1;
                this.v0 = i11;
            }
            int i12 = this.O0;
            this.O0 = i12 + 1;
            this.p0 = i12;
            byb A0 = cyb.A0();
            ayb i13 = A0.i(false);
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
            if (DictationAsr.O()) {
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
            if (goa.o0) {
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
            int i25 = cyb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.O0 = i26;
                this.Y = i22 + 2;
                if (cyb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.O0 = i24;
                    this.a0 = i22 + 4;
                    if (cyb.o != 0) {
                        this.h0 = i24;
                        this.O0 = i24 + 2;
                        this.t0 = i24 + 1;
                        boolean z3 = cyb.J.X != 0;
                        this.w = z3;
                        ryb rybVar2 = this.c;
                        if (rybVar2 != null) {
                            rybVar2.setDrawDivider(z3);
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
                    if (cyb.o != 0) {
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
                if (cyb.o != 0) {
                }
            }
        }
        ryb rybVar3 = this.c;
        if (rybVar3 != null) {
            int width = this.b.getWidth();
            int i29 = rybVar3.p3;
            org.telegram.ui.Cells.e eVar = rybVar3.l3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (rybVar3.k3 != (rybVar3.o3 == 1 ? cyb.J : cyb.A0())) {
                    rybVar3.H1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.Q0) != (i3 = cyb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        nf9 nf9Var = (nf9) this.b.M(i32);
                        if (nf9Var != null) {
                            View view = nf9Var.a;
                            if (view instanceof i1c) {
                                ((i1c) view).setTypeChecked(i32 == cyb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = cyb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.Q0;
                        if (i34 == 0) {
                            this.a.p(i31, this.O0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, cyb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, cyb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.Q0;
                        if (i35 == 0) {
                            this.a.p(i31, this.O0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, cyb.p ? 4 : 5);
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
                            this.a.q(i31, cyb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.R0;
                    boolean z5 = cyb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, cyb.p ? 2 : 3);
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
            this.R0 = cyb.p;
            this.Q0 = cyb.o;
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
        nf9 nf9Var;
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
                    int i = cyb.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, cyb.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = hi6.M0(2131749268, "GpsDisabledAlertText");
                    alertDialog$Builder.j(hi6.M0(2131751765, "ConnectingToProxyEnable"), new lyb(this, b));
                    alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    bg4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.P0) {
                    }
                    if (location2 == null) {
                    }
                    cyb.x = location2.getLatitude();
                    cyb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(cyb.x, cyb.y);
                    cyb.v = calculateSunriseSunset[0];
                    cyb.t = calculateSunriseSunset[1];
                    cyb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    cyb.u = calendar.get(5);
                    Utilities.e.b(new kyb(this, b2));
                    nf9Var = (nf9) this.b.M(this.a0);
                    if (nf9Var != null) {
                    }
                    if (cyb.p) {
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
                    bg4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.W0);
                } catch (Exception e5) {
                    bg4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        cyb.x = location2.getLatitude();
        cyb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(cyb.x, cyb.y);
        cyb.v = calculateSunriseSunset2[0];
        cyb.t = calculateSunriseSunset2[1];
        cyb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        cyb.u = calendar2.get(5);
        Utilities.e.b(new kyb(this, b2));
        nf9Var = (nf9) this.b.M(this.a0);
        if (nf9Var != null) {
            View view = nf9Var.a;
            if (view instanceof mvb) {
                ((mvb) view).setText(y0());
            }
        }
        if (cyb.p || cyb.o != 1) {
            return;
        }
        cyb.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.X5));
        hashSet.add(Integer.valueOf(cyb.dd));
        hashSet.add(Integer.valueOf(cyb.xb));
        hashSet.add(Integer.valueOf(cyb.wb));
        hashSet.add(Integer.valueOf(cyb.vb));
        hashSet.add(Integer.valueOf(cyb.ub));
        hashSet.add(Integer.valueOf(cyb.Qc));
        hashSet.add(Integer.valueOf(cyb.na));
        hashSet.add(Integer.valueOf(cyb.nb));
        hashSet.add(Integer.valueOf(cyb.mb));
        hashSet.add(Integer.valueOf(cyb.qb));
        hashSet.add(Integer.valueOf(cyb.pb));
        hashSet.add(Integer.valueOf(cyb.ob));
        hashSet.add(Integer.valueOf(cyb.lb));
        hashSet.add(Integer.valueOf(cyb.Oc));
        hashSet.add(Integer.valueOf(cyb.la));
        hashSet.add(Integer.valueOf(cyb.t6));
        hashSet.add(Integer.valueOf(cyb.Cj));
        hashSet.add(Integer.valueOf(cyb.Ej));
        hashSet.add(Integer.valueOf(cyb.vi));
        hashSet.add(Integer.valueOf(cyb.g6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.C6));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.Z0 = !cyb.i1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        bva bvaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            bvaVar.setTitle(hi6.M0(2131752853, "BrowseThemes"));
            hva D = this.simpleActionBar.D();
            db9 db9Var = new db9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
            this.X0 = db9Var;
            if (this.Z0) {
                db9Var.I(db9Var.e[0] - 1);
            } else {
                db9Var.I(0);
            }
            db9 db9Var2 = this.X0;
            db9Var2.h = true;
            D.getClass();
            this.s = D.b(5, 0, null, db9Var2, bm.M(48.0f), null);
        } else if (b2 == 0) {
            bvaVar.setTitle(hi6.M0(2131752169, "ChatSettings"));
            iva a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(hi6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, hi6.M0(2131745060, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, hi6.M0(2131751178, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, hi6.M0(2131751668, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, hi6.M0(2131743704, "ThemeResetToDefaults"));
            if (getMessagesController().g5 == null) {
                getMessagesController().R0(new hp9(this, (byte) 22));
            }
        } else {
            bvaVar.setTitle(hi6.M0(2131753770, null));
        }
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new myb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        dg9 dg9Var = new dg9(context, null);
        this.b = dg9Var;
        dg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new nb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ve3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, h3f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new x0a(this, context, (byte) 12));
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
            bm.g3(new kyb(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        de deVar;
        int i4;
        int i5;
        if (i == rv7.A4) {
            I0(null, true);
            return;
        }
        if (i == rv7.E4 || i == rv7.n4) {
            dg9 dg9Var = this.b;
            if (dg9Var != null) {
                dg9Var.m1();
            }
            G0();
            return;
        }
        if (i == rv7.W5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == rv7.v4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.v0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == rv7.t4) {
            H0(true);
            return;
        }
        if (i == rv7.N2) {
            byb bybVar = (byb) objArr[0];
            ayb aybVar = (ayb) objArr[1];
            if (bybVar == this.h && aybVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().P2);
                sb.append("/addtheme/");
                sb.append((aybVar != null ? aybVar.r : bybVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new tna(getParentActivity(), null, sb2, false, sb2, false, null));
                de deVar2 = this.r;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == rv7.O2) {
            byb bybVar2 = (byb) objArr[0];
            ayb aybVar2 = (ayb) objArr[1];
            if (bybVar2 == this.h && aybVar2 == this.n && (deVar = this.r) == null) {
                deVar.dismiss();
                return;
            }
            return;
        }
        if (i == rv7.x4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (byb) objArr[0];
            this.n = (ayb) objArr[1];
            de deVar3 = new de(3, null, getParentActivity());
            this.r = deVar3;
            deVar3.j0 = true;
            showDialog(deVar3, new yi8(this, (byte) 12));
            return;
        }
        if (i != rv7.y4) {
            if (i == rv7.Z4) {
                int i6 = this.u0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == rv7.W3 || i == rv7.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        G0();
        if (this.f == 3) {
            boolean i1 = cyb.i1();
            boolean z = !i1;
            if (this.Z0 != z) {
                this.Z0 = z;
                db9 db9Var = this.X0;
                db9Var.L(!i1 ? db9Var.e[0] - 1 : 0);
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
    public final dg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.b, 16, new Class[]{uwb.class, avb.class, vl5.class, l01.class, i1c.class, xyb.class, nyb.class, qyb.class, cx7.class, org.telegram.ui.Cells.f.class, syb.class, wub.class, ac8.class, mqb.class, vf3.class, os.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        arrayList.add(new gzb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.m8));
        int i = cyb.k6;
        arrayList.add(new gzb(this.b, 0, new Class[]{wub.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.b, 0, new Class[]{wub.class}, new String[]{"imageView"}, (Drawable[]) null, (fzb) null, i));
        int i2 = cyb.G6;
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i2));
        int i3 = cyb.H6;
        arrayList.add(new gzb(this.b, 0, new Class[]{avb.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(this.b, 0, new Class[]{qyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.a7));
        arrayList.add(new gzb(this.b, 0, new Class[]{qyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.b7));
        arrayList.add(new gzb(this.b, 0, new Class[]{cx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(this.b, 0, new Class[]{cx7.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Pc));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Fd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Lb));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Hd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Nb));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Jd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ob));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ld));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Qb));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Yd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.dc));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Zd));
        arrayList.add(new gzb(this.b, 0, new Class[]{xyb.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Yb));
        int i4 = cyb.B6;
        arrayList.add(new gzb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (fzb) null, i4));
        int i5 = cyb.C6;
        arrayList.add(new gzb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (fzb) null, i5));
        arrayList.addAll(jaf.a(new b20(this, (byte) 21), i4, cyb.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rv7.e().b(this, rv7.A4);
        rv7.e().b(this, rv7.E4);
        rv7.e().b(this, rv7.t4);
        rv7.e().b(this, rv7.v4);
        rv7.e().b(this, rv7.n4);
        rv7.e().b(this, rv7.x4);
        rv7.e().b(this, rv7.y4);
        rv7.e().b(this, rv7.Z4);
        getNotificationCenter().b(this, rv7.T3);
        getNotificationCenter().b(this, rv7.W3);
        getNotificationCenter().b(this, rv7.N2);
        getNotificationCenter().b(this, rv7.O2);
        getNotificationCenter().b(this, rv7.W5);
        if (this.f == 0) {
            cyb.k1(this.currentAccount, true);
            cyb.C(true);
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
        rv7.e().n(this, rv7.A4);
        rv7.e().n(this, rv7.E4);
        rv7.e().n(this, rv7.t4);
        rv7.e().n(this, rv7.v4);
        rv7.e().n(this, rv7.n4);
        rv7.e().n(this, rv7.x4);
        rv7.e().n(this, rv7.y4);
        rv7.e().n(this, rv7.Z4);
        getNotificationCenter().n(this, rv7.T3);
        getNotificationCenter().n(this, rv7.W3);
        getNotificationCenter().n(this, rv7.N2);
        getNotificationCenter().n(this, rv7.O2);
        getNotificationCenter().n(this, rv7.W5);
        cyb.u1();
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
        String M0 = hi6.M0(2131747969, "NewTheme");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131751670, "CreateNewThemeAlert");
        alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), null);
        alertDialog$Builder.j(hi6.M0(2131751662, "CreateTheme"), new lyb(this, (byte) 1));
        showDialog(deVar);
    }

    public final void x0() {
        byb A0 = cyb.A0();
        presentFragment(new w0c(A0, false, 1, A0.i(false).a >= 100, this.f == 1));
    }

    public final void z0(gsb gsbVar) {
        Activity parentActivity = getParentActivity();
        J0(this.currentAccount, getResourceProvider(), new to9(this, gsbVar, (byte) 21), parentActivity);
    }
}
