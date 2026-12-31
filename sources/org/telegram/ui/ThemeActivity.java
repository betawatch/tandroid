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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements ss7 {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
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
    public int P0;
    public int Q;
    public int Q0;
    public int R;
    public int R0;
    public int S;
    public boolean S0;
    public int T;
    public int T0;
    public int U;
    public boolean U0;
    public int V;
    public boolean V0;
    public int W;
    public boolean W0;
    public int X;
    public boolean X0;
    public int Y;
    public final gh6 Y0;
    public int Z;
    public final gh6 Z0;
    public c0 a;
    public int a0;
    public a79 a1;
    private int appIconSelectorRow;
    public rb9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public ove c;
    public int c0;
    public boolean c1;
    private int changeUserColor;
    private int createNewThemeRow;
    public final ArrayList d;
    public int d0;
    public final ArrayList e;
    public int e0;
    public final byte f;
    public int f0;
    public int g0;
    public zue h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public yue n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public bf r;
    public int r0;
    private int raiseToListenRow;
    public woa s;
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
    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public zue d;
        public yue e;
        public boolean f;

        public InnerAccentView(Context context) {
            super(context);
            this.a = new Paint(1);
        }

        public final void a(boolean z) {
            this.f = this.d.c0 == this.e.a;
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
            float M = pm.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(ws7.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (pm.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, pm.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (pm.M(7.0f) * this.c), measuredHeight, pm.M(2.0f), paint);
                canvas.drawCircle((pm.M(7.0f) * this.c) + measuredWidth, measuredHeight, pm.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * pm.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(rf6.M0(2131751938, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pm.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(62.0f), TLObject.FLAG_30));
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
        this.p0 = oia.B0 ? 1 : 0;
        byte b = 2;
        this.Y0 = new gh6(this, b);
        this.Z0 = new gh6(this, b);
        this.f = i;
        O0(true);
    }

    public static String E0() {
        int i = ave.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = ave.t;
        int i4 = i3 / 60;
        return rf6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final wue wueVar, final yjf yjfVar, final Context context) {
        final gg7 w1 = gg7.w1(i);
        final String str = (String) w1.r4.h3.g;
        String str2 = (String) w1.r4.i3.g;
        final int f = w1.r4.X0.f();
        if (TextUtils.isEmpty(str) || !w1.r4.l.f) {
            yjfVar.a(Boolean.TRUE);
            return;
        }
        sy0 g = dd8.g(1, wueVar, context, false);
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        g.Q = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(80.0f);
        int i2 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i2, wueVar));
        xve M2 = bwe.M(i2);
        frameLayout.setBackground(I);
        bwe.j(frameLayout, I, M2, null, wueVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, g2i.e(50, 50, 17));
        j.addView(frameLayout, g2i.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = ave.d5;
        TextView b = nci.b(context, 20.0f, i3, true, wueVar);
        b.setText(rf6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, g2i.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = nci.b(context, 14.0f, i3, false, wueVar);
        b2.setText(pm.X2(rf6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, g2i.t(-1, -2, 7, 24, 0, 24, 0));
        final k61 k61Var = new k61(wueVar, context, true);
        k61Var.i(rf6.M0(2131754298, null), false, true);
        k61Var.setOnClickListener(new View.OnClickListener() { // from class: eve
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final k61 k61Var2 = k61.this;
                if (k61Var2.U) {
                    return;
                }
                k61Var2.setLoading(true);
                final gg7 gg7Var = w1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final wue wueVar2 = wueVar;
                final int i5 = f;
                final yjf yjfVar2 = yjfVar;
                final sy0[] sy0VarArr = r9;
                l6i.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new yjf() { // from class: fve
                    @Override // yjf
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final k61 k61Var3 = k61.this;
                        if (!booleanValue) {
                            k61Var3.setLoading(false);
                            return;
                        }
                        final gg7 gg7Var2 = gg7Var;
                        yq e2 = gg7Var2.e2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final wue wueVar3 = wueVar2;
                        final int i7 = i5;
                        final yjf yjfVar3 = yjfVar2;
                        final sy0[] sy0VarArr2 = sy0VarArr;
                        e2.A(str3, null, new yjf() { // from class: gve
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [hve, vjf] */
                            @Override // yjf
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                k61 k61Var4 = k61.this;
                                if (l == null) {
                                    k61Var4.setLoading(false);
                                    return;
                                }
                                s8d b22 = gg7Var2.b2(l);
                                if (b22 == null) {
                                    k61Var4.setLoading(false);
                                    return;
                                }
                                e T = LaunchActivity.T();
                                if (T == null) {
                                    k61Var4.setLoading(false);
                                    return;
                                }
                                m8g b3 = m8g.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                final cy0 cy0Var = new cy0(context3, wueVar3);
                                final int i8 = i7;
                                final yjf yjfVar4 = yjfVar3;
                                ?? r6 = new vjf() { // from class: hve
                                    @Override // vjf
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        cy0Var.m(false);
                                        yjfVar4.a(Boolean.valueOf(booleanValue2));
                                        e T2 = LaunchActivity.T();
                                        if (!booleanValue2 || T2 == null) {
                                            return;
                                        }
                                        os2.v(null, 2131754294, j41.b0(T2), R.raw.contact_check, 36);
                                    }
                                };
                                cy0Var.P0 = r6;
                                ux0 ux0Var = cy0Var.H;
                                if (ux0Var != 0) {
                                    ux0Var.setOnVerifiedAge(r6);
                                }
                                cy0Var.B(true);
                                cy0Var.F0 = false;
                                cy0Var.p0 = T.getParentActivity();
                                cy0Var.x(T, b3);
                                cy0Var.show();
                                k61Var4.setLoading(false);
                                sy0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(k61Var, g2i.t(-1, 48, 7, 2, 29, 2, 14));
        g.show();
        final sy0[] sy0VarArr = {g};
        g.D();
    }

    public final void C0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131747859, "NewTheme");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(rf6.M0(2131751626, "CreateTheme"), new jve(this, (byte) 1));
        showDialog(bfVar);
    }

    public final void D0() {
        zue B0 = ave.B0();
        presentFragment(new kxe(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void F0(q8b q8bVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new li9(this, q8bVar, (byte) 25), parentActivity);
    }

    public final void H0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.R) {
            SharedPreferences g1 = gg7.g1();
            boolean z = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            oia.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof vre) {
                ((vre) view).setChecked(z2);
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
            w98 w98Var = new w98();
            w98Var.L = this;
            presentFragment(w98Var);
            return;
        }
        if (i == this.K) {
            SharedPreferences g12 = gg7.g1();
            boolean z3 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof vre) {
                ((vre) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.I) {
            oia.m0 = !oia.m0;
            SharedPreferences.Editor edit3 = gg7.g1().edit();
            edit3.putBoolean("raise_to_speak", oia.m0);
            edit3.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.m0);
                return;
            }
            return;
        }
        if (i == this.J) {
            oia.o0 = !oia.o0;
            SharedPreferences.Editor edit4 = gg7.g1().edit();
            edit4.putBoolean("next_media_on_tap", oia.o0);
            edit4.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.o0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            oia.n0 = !oia.n0;
            SharedPreferences.Editor edit5 = gg7.g1().edit();
            edit5.putBoolean("raise_to_listen", oia.n0);
            edit5.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.n0);
            }
            if (!oia.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof vre) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((vre) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            oia.z0 = !oia.z0;
            SharedPreferences.Editor edit6 = gg7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", oia.z0);
            edit6.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.z0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            oia.A0 = !oia.A0;
            SharedPreferences.Editor edit7 = gg7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", oia.A0);
            edit7.apply();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.A0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.O) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout j = dd8.j(context, 1);
                CharSequence[] charSequenceArr = {rf6.M0(2131751289, "DistanceUnitsAutomatic"), rf6.M0(2131751288, "DistanceUnitsKilometers"), rf6.M0(2131751287, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    i79 i79Var = new i79(getParentActivity(), null);
                    float f3 = f2;
                    i79Var.setPadding(pm.M(f2), 0, pm.M(f3), 0);
                    i79Var.a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                    i79Var.b(charSequenceArr[i5], i5 == oia.o1);
                    int i6 = ave.c6;
                    rq9 d0 = ave.d0(ave.v0(null, i6, false), 2, -1);
                    xve M = bwe.M(i6);
                    i79Var.setBackground(d0);
                    bwe.j(i79Var, d0, null, M, null);
                    j.addView(i79Var);
                    i79Var.setOnClickListener(new View.OnClickListener(this) { // from class: bve
                        public final /* synthetic */ ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b4 = b2;
                            AtomicReference atomicReference2 = atomicReference;
                            int i7 = i5;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b4) {
                                case 0:
                                    oia.o1 = i7;
                                    SharedPreferences.Editor edit8 = gg7.g1().edit();
                                    edit8.putInt("distanceSystemType", oia.o1);
                                    edit8.apply();
                                    rf6.g0 = null;
                                    themeActivity.W0 = true;
                                    rc9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    oia.k0 = i7;
                                    SharedPreferences.Editor edit9 = gg7.g1().edit();
                                    edit9.putInt("searchEngineType", oia.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    rc9 N2 = themeActivity.b.N(themeActivity.P);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.P);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                            }
                        }
                    });
                    i5++;
                    f2 = f3;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.a.V = rf6.M0(2131751286, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                bf bfVar = alertDialog$Builder.a;
                atomicReference.set(bfVar);
                showDialog(bfVar);
                return;
            }
            return;
        }
        if (i == this.P) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout j2 = dd8.j(context, 1);
                ArrayList b4 = c0a.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((c0a) b4.get(i7)).a;
                    i79 i79Var2 = new i79(getParentActivity(), null);
                    i79Var2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    i79Var2.a(ave.v0(null, ave.a7, false), ave.v0(null, ave.y5, false));
                    i79Var2.b(charSequenceArr2[i7], i7 == oia.k0);
                    int i8 = ave.c6;
                    rq9 d02 = ave.d0(ave.v0(null, i8, false), 2, -1);
                    xve M2 = bwe.M(i8);
                    i79Var2.setBackground(d02);
                    bwe.j(i79Var2, d02, null, M2, null);
                    j2.addView(i79Var2);
                    i79Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bve
                        public final /* synthetic */ ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b42 = b;
                            AtomicReference atomicReference22 = atomicReference2;
                            int i72 = i7;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b42) {
                                case 0:
                                    oia.o1 = i72;
                                    SharedPreferences.Editor edit8 = gg7.g1().edit();
                                    edit8.putInt("distanceSystemType", oia.o1);
                                    edit8.apply();
                                    rf6.g0 = null;
                                    themeActivity.W0 = true;
                                    rc9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    oia.k0 = i72;
                                    SharedPreferences.Editor edit9 = gg7.g1().edit();
                                    edit9.putInt("searchEngineType", oia.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    rc9 N2 = themeActivity.b.N(themeActivity.P);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.P);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                            }
                        }
                    });
                    i7++;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder2.a.V = rf6.M0(2131745328, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(rf6.M0(2131752532, "Cancel"), null);
                bf bfVar2 = alertDialog$Builder2.a;
                atomicReference2.set(bfVar2);
                showDialog(bfVar2);
                return;
            }
            return;
        }
        if (i == this.Q) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout j3 = dd8.j(context, 1);
                i79 i79Var3 = new i79(getParentActivity(), null);
                i79Var3.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                int i9 = ave.a7;
                int v0 = ave.v0(null, i9, false);
                int i10 = ave.y5;
                i79Var3.a(v0, ave.v0(null, i10, false));
                i79Var3.b(rf6.M0(2131748039, null), !oia.p0);
                int i11 = ave.c6;
                rq9 d03 = ave.d0(ave.v0(null, i11, false), 2, -1);
                xve M3 = bwe.M(i11);
                i79Var3.setBackground(d03);
                bwe.j(i79Var3, d03, null, M3, null);
                j3.addView(i79Var3);
                i79Var3.setOnClickListener(new View.OnClickListener(this) { // from class: cve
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
                                oia.p0 = false;
                                oia.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                rc9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                l6i.c(R.raw.permission_request_microphone, 2131746842, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new li9(themeActivity, atomicReference4, (byte) 24));
                                oia.p0 = true;
                                oia.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                rc9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                i79 i79Var4 = new i79(getParentActivity(), null);
                i79Var4.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                i79Var4.a(ave.v0(null, i9, false), ave.v0(null, i10, false));
                String M0 = rf6.M0(2131748036, null);
                String M02 = rf6.M0(2131748037, null);
                boolean z5 = oia.p0;
                i79Var4.a.setText(M0);
                TextView textView = i79Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                i79Var4.c.a(z5, false);
                rq9 d04 = ave.d0(ave.v0(null, i11, false), 2, -1);
                xve M4 = bwe.M(i11);
                i79Var4.setBackground(d04);
                bwe.j(i79Var4, d04, null, M4, null);
                j3.addView(i79Var4);
                i79Var4.setOnClickListener(new View.OnClickListener(this) { // from class: cve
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
                                oia.p0 = false;
                                oia.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                rc9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                l6i.c(R.raw.permission_request_microphone, 2131746842, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new li9(themeActivity, atomicReference4, (byte) 24));
                                oia.p0 = true;
                                oia.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                rc9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.V = rf6.M0(2131748040, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(rf6.M0(2131752532, "Cancel"), null);
                bf bfVar3 = alertDialog$Builder3.a;
                atomicReference3.set(bfVar3);
                showDialog(bfVar3);
                return;
            }
            return;
        }
        if (i == this.H) {
            oia.s0 = !oia.s0;
            SharedPreferences.Editor edit8 = gg7.g1().edit();
            edit8.putBoolean("direct_share", oia.s0);
            edit8.apply();
            bna.o(org.telegram.messenger.a.b);
            cw6.e0(zhf.w0).p();
            if (view instanceof vre) {
                ((vre) view).setChecked(oia.s0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().l5()) {
                getMessagesController().X4(false);
                if (view instanceof vre) {
                    ((vre) view).setChecked(getMessagesController().l5());
                    return;
                }
                return;
            }
            q8b q8bVar = new q8b(this, view, (byte) 29);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.V = rf6.M0(2131751736, null);
            alertDialog$Builder4.a.X = rf6.M0(2131751737, null);
            alertDialog$Builder4.j(rf6.M0(2131751740, null), new zs9((Object) this, (Object) q8bVar, (byte) 13));
            alertDialog$Builder4.g(rf6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.T) {
            if (i == this.U) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.V = rf6.M0(2131744783, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{rf6.M0(2131751523, "Default"), rf6.M0(2131744779, "SortFirstName"), rf6.M0(2131744778, "SortLastName")}, new mw3(this, i, b3));
                    alertDialog$Builder5.g(rf6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!rf6.a0 || f > pm.M(76.0f)) && (rf6.a0 || f < view.getMeasuredWidth() - pm.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                iu7 iu7Var = (iu7) view;
                if (ave.o == 0) {
                    ave.o = 2;
                    iu7Var.setChecked(true);
                } else {
                    ave.o = 0;
                    iu7Var.setChecked(false);
                }
                ave.v1();
                ave.B(true);
                boolean z6 = ave.o != 0;
                String A0 = z6 ? ave.A0() : rf6.M0(2131753737, "AutoNightThemeOff");
                if (z6) {
                    int i12 = ave.o;
                    A0 = zo6.o(i12 == 1 ? rf6.M0(2131753741, "AutoNightScheduled") : i12 == 3 ? rf6.M0(2131753740, "AutoNightSystemDefault") : rf6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                }
                iu7Var.b(rf6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!rf6.a0 || f > pm.M(76.0f)) && (rf6.a0 || f < view.getMeasuredWidth() - pm.M(76.0f))) {
                    presentFragment(new n6g(null));
                    return;
                }
                iu7 iu7Var2 = (iu7) view;
                gg7 messagesController = getMessagesController();
                rfd rfdVar = messagesController.w5;
                if (rfdVar != null) {
                    messagesController.O5(!rfdVar.open_external_browser, rfdVar.display_close_button);
                }
                iu7Var2.setChecked(getMessagesController().U2());
                return;
            }
            if (i == this.V) {
                if (ave.o != 0) {
                    ave.o = 0;
                    O0(true);
                    ave.B(false);
                    return;
                }
                return;
            }
            if (i == this.W) {
                if (ave.o != 1) {
                    ave.o = 1;
                    if (ave.p) {
                        P0(null, true);
                    }
                    O0(true);
                    ave.B(false);
                    return;
                }
                return;
            }
            if (i == this.X) {
                if (ave.o != 2) {
                    ave.o = 2;
                    O0(true);
                    ave.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                if (ave.o != 3) {
                    ave.o = 3;
                    O0(true);
                    ave.B(false);
                    return;
                }
                return;
            }
            if (i == this.b0) {
                boolean z7 = !ave.p;
                ave.p = z7;
                ((vre) view).setChecked(z7);
                O0(true);
                if (ave.p) {
                    P0(null, true);
                }
                ave.B(false);
                return;
            }
            if (i == this.e0 || i == this.f0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.e0) {
                    i2 = ave.r;
                    i3 = i2 / 60;
                } else {
                    i2 = ave.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final pte pteVar = (pte) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: dve
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.e0;
                        int i18 = i;
                        pte pteVar2 = pteVar;
                        if (i18 == i17) {
                            ave.r = i16;
                            pteVar2.c(rf6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            ave.s = i16;
                            pteVar2.c(rf6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }
                }, i3, i13, true));
                return;
            }
            if (i == this.c0) {
                P0(null, true);
                return;
            }
            if (i == this.createNewThemeRow) {
                C0();
                return;
            }
            if (i == this.F0) {
                D0();
                return;
            }
            if (i == this.stickersRow) {
                presentFragment(new StickersActivity(0, null));
            } else if (i == this.H0) {
                presentFragment(new asa());
            } else if (i == this.liteModeRow) {
                presentFragment(new ac6());
            }
        }
    }

    public final /* synthetic */ int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(bed bedVar) {
        c0 c0Var;
        rb9 rb9Var = this.b;
        if (rb9Var == null || !rb9Var.K || (c0Var = this.a) == null) {
            return;
        }
        int i = this.sensitiveContentRow;
        boolean z = false;
        boolean z2 = i >= 0;
        if (bedVar != null && bedVar.sensitive_can_change) {
            z = true;
        }
        if (z2 == z) {
            c0Var.g(i);
        } else {
            O0(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(float f, int i) {
        uve uveVar;
        int i2;
        int i3;
        rc9 N;
        int i4 = this.p0;
        if (i4 != i) {
            this.p0 = i;
            lx0 lx0Var = new lx0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            rb9 rb9Var = this.b;
            if (rb9Var != null && (i3 = this.textSizeRow) >= 0 && (N = rb9Var.N(i3)) != null) {
                View view = N.a;
                if (view instanceof uve) {
                    uveVar = (uve) view;
                    if (z || uveVar == null) {
                        lx0Var.run();
                        if (uveVar != null) {
                            uveVar.b();
                        }
                    } else {
                        uveVar.a(f, lx0Var);
                    }
                    if (this.a != null || (i2 = this.o0) < 0) {
                    }
                    rc9 N2 = this.b.N(i2);
                    if (N2 != null) {
                        View view2 = N2.a;
                        if (view2 instanceof qve) {
                            ((qve) view2).d(rf6.M0(this.p0 == 1 ? 2131748073 : 2131748075, null), true);
                            return;
                        }
                    }
                    this.a.g(this.o0);
                    return;
                }
            }
            uveVar = null;
            if (z) {
            }
            lx0Var.run();
            if (uveVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean L0(int i, boolean z) {
        if (i == oia.U0) {
            return false;
        }
        oia.U0 = i;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putInt("bubbleRadius", oia.U0);
        edit.commit();
        rc9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof uve) {
                uve uveVar = (uve) view;
                hc2[] cells = uveVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                uveVar.invalidate();
            }
        }
        rc9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof kve) {
                kve kveVar = (kve) view2;
                if (z) {
                    kveVar.requestLayout();
                } else {
                    kveVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != oia.S0) {
            oia.S0 = i;
            oia.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", oia.S0);
                edit.commit();
                ave.N();
                rc9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof uve) {
                        hc2[] cells = ((uve) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                N0();
                return true;
            }
        }
        return false;
    }

    public final void N0() {
        vue vueVar;
        if (this.s == null) {
            return;
        }
        zue B0 = ave.B0();
        yue i = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.T(2);
            this.s.T(3);
        }
        int i2 = pm.S1() ? 18 : 16;
        zue B02 = ave.B0();
        if (oia.S0 == i2 && oia.U0 == 17 && B02.W && B02.c0 == ave.n && (i == null || (vueVar = i.y) == null || "d".equals(vueVar.c))) {
            this.s.u(4);
        } else {
            this.s.T(4);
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
    public final void O0(boolean z) {
        byte b;
        int i;
        int i2;
        int i3;
        c1d c1dVar;
        int i4 = this.R0;
        int i5 = this.y0;
        int i6 = this.F0;
        int i7 = this.I;
        this.R0 = 0;
        this.T = -1;
        this.U = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.V = -1;
        this.W = -1;
        this.X = -1;
        this.Y = -1;
        this.Z = -1;
        this.a0 = -1;
        this.nightThemeRow = -1;
        this.browserRow = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.w0 = -1;
        this.x0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.k0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.x = -1;
        this.q0 = -1;
        this.r0 = -1;
        this.bubbleRadiusRow = -1;
        this.s0 = -1;
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.pauseOnRecordRow = -1;
        this.pauseOnMediaRow = -1;
        this.stickersRow = -1;
        this.H0 = -1;
        this.I0 = -1;
        this.J0 = -1;
        this.M0 = -1;
        this.N0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.liteModeRow = -1;
        this.O0 = -1;
        this.textSizeRow = -1;
        this.backgroundRow = -1;
        this.changeUserColor = -1;
        this.y = -1;
        this.H = -1;
        this.sensitiveContentRow = -1;
        this.R = -1;
        this.I = -1;
        this.raiseToListenRow = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.S = -1;
        this.A0 = -1;
        this.B0 = -1;
        this.C0 = -1;
        this.D0 = -1;
        this.E0 = -1;
        this.F0 = -1;
        this.createNewThemeRow = -1;
        this.P0 = -1;
        this.appIconSelectorRow = -1;
        this.Q0 = -1;
        this.G0 = -1;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        int size = ave.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            zue zueVar = (zue) ave.F.get(i8);
            if (b == 0 || b == 3 || ((zueVar.b != null || zueVar.o()) && ((c1dVar = zueVar.J) == null || c1dVar.document != null))) {
                if (zueVar.b != null) {
                    arrayList2.add(zueVar);
                } else {
                    arrayList.add(zueVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new mx9((byte) 21));
        int i9 = this.R0;
        int i10 = i9 + 1;
        if (b == 3) {
            this.D0 = i9;
            this.x0 = i10;
            this.v0 = i9 + 2;
            this.E0 = i9 + 3;
            this.q0 = i9 + 4;
            this.R0 = i9 + 6;
            this.w0 = i9 + 5;
            boolean z2 = ave.B0().a0 != 0;
            this.w = z2;
            ove oveVar = this.c;
            if (oveVar != null) {
                oveVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.R0;
                this.R0 = i11 + 1;
                this.y0 = i11;
            }
            int i12 = this.R0;
            this.R0 = i12 + 1;
            this.s0 = i12;
            zue B0 = ave.B0();
            yue i13 = B0.i(false);
            ArrayList arrayList3 = B0.f0;
            if (arrayList3 != null && !arrayList3.isEmpty() && i13 != null && i13.a >= 100) {
                int i14 = this.R0;
                this.R0 = i14 + 1;
                this.F0 = i14;
            }
            int i15 = this.R0;
            this.createNewThemeRow = i15;
            this.R0 = i15 + 2;
            this.G0 = i15 + 1;
        } else if (b == 0) {
            this.x = i9;
            this.textSizeRow = i10;
            this.backgroundRow = i9 + 2;
            this.changeUserColor = i9 + 3;
            this.l0 = i9 + 4;
            this.m0 = i9 + 5;
            this.n0 = i9 + 6;
            this.o0 = i9 + 7;
            this.q0 = i9 + 8;
            this.x0 = i9 + 9;
            this.z0 = i9 + 10;
            this.r0 = i9 + 11;
            this.bubbleRadiusRow = i9 + 12;
            this.s0 = i9 + 13;
            this.t0 = i9 + 14;
            this.u0 = i9 + 15;
            this.v0 = i9 + 16;
            this.P0 = i9 + 17;
            this.appIconSelectorRow = i9 + 18;
            this.Q0 = i9 + 19;
            this.A0 = i9 + 20;
            this.B0 = i9 + 21;
            this.C0 = i9 + 22;
            this.nightThemeRow = i9 + 23;
            this.browserRow = i9 + 24;
            this.liteModeRow = i9 + 25;
            this.R0 = i9 + 27;
            this.stickersRow = i9 + 26;
            if (DictationAsr.Z()) {
                int i16 = this.R0;
                this.R0 = i16 + 1;
                this.H0 = i16;
            }
            int i17 = this.R0;
            this.J0 = i17;
            this.M0 = i17 + 1;
            this.J = i17 + 2;
            int i18 = i17 + 4;
            this.R0 = i18;
            this.raiseToListenRow = i17 + 3;
            if (oia.n0) {
                int i19 = i17 + 5;
                this.R0 = i19;
                this.I = i18;
                i18 = i19;
            }
            this.pauseOnRecordRow = i18;
            this.pauseOnMediaRow = i18 + 1;
            this.Q = i18 + 2;
            this.K0 = i18 + 3;
            this.N0 = i18 + 4;
            this.R0 = i18 + 6;
            this.H = i18 + 5;
            bed bedVar = getMessagesController().k5;
            if (bedVar != null && bedVar.sensitive_can_change) {
                int i20 = this.R0;
                this.R0 = i20 + 1;
                this.sensitiveContentRow = i20;
            }
            int i21 = this.R0;
            this.K = i21;
            this.O = i21 + 1;
            this.R0 = i21 + 3;
            this.L0 = i21 + 2;
        } else {
            this.V = i9;
            this.W = i10;
            int i22 = i9 + 3;
            this.R0 = i22;
            this.X = i9 + 2;
            if (Build.VERSION.SDK_INT >= 29) {
                int i23 = i9 + 4;
                this.R0 = i23;
                this.Y = i22;
                i22 = i23;
            }
            int i24 = i22 + 1;
            this.R0 = i24;
            this.Z = i22;
            int i25 = ave.o;
            if (i25 == 1) {
                this.a0 = i24;
                int i26 = i22 + 3;
                this.R0 = i26;
                this.b0 = i22 + 2;
                if (ave.p) {
                    this.c0 = i26;
                    i24 = i22 + 5;
                    this.R0 = i24;
                    this.d0 = i22 + 4;
                    if (ave.o != 0) {
                        this.k0 = i24;
                        this.R0 = i24 + 2;
                        this.w0 = i24 + 1;
                        boolean z3 = ave.J.a0 != 0;
                        this.w = z3;
                        ove oveVar2 = this.c;
                        if (oveVar2 != null) {
                            oveVar2.setDrawDivider(z3);
                        }
                        if (this.w) {
                            int i27 = this.R0;
                            this.R0 = i27 + 1;
                            this.y0 = i27;
                        }
                        int i28 = this.R0;
                        this.R0 = i28 + 1;
                        this.z0 = i28;
                    }
                } else {
                    this.e0 = i26;
                    this.f0 = i22 + 4;
                    i = i22 + 6;
                    this.R0 = i;
                    this.g0 = i22 + 5;
                    i24 = i;
                    if (ave.o != 0) {
                    }
                }
            } else {
                if (i25 == 2) {
                    this.h0 = i24;
                    this.i0 = i22 + 2;
                    i = i22 + 4;
                    this.R0 = i;
                    this.j0 = i22 + 3;
                    i24 = i;
                }
                if (ave.o != 0) {
                }
            }
        }
        ove oveVar3 = this.c;
        if (oveVar3 != null) {
            int width = this.b.getWidth();
            int i29 = oveVar3.r3;
            org.telegram.ui.Cells.e eVar = oveVar3.n3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (oveVar3.m3 != (oveVar3.q3 == 1 ? ave.J : ave.B0())) {
                    oveVar3.J1(width);
                }
            }
        }
        c0 c0Var = this.a;
        if (c0Var != null) {
            if (b == 1 && (i2 = this.T0) != (i3 = ave.o) && i2 != -1) {
                int i30 = this.Z;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        bb9 bb9Var = (bb9) this.b.N(i32);
                        if (bb9Var != null) {
                            View view = bb9Var.a;
                            if (view instanceof wxe) {
                                ((wxe) view).setTypeChecked(i32 == ave.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = ave.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.T0;
                        if (i34 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, ave.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, ave.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.T0;
                        if (i35 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, ave.p ? 4 : 5);
                            this.a.p(i31, 3);
                        } else if (i35 == 3) {
                            this.a.p(i31, 3);
                        }
                    } else if (i33 == 3) {
                        int i36 = this.T0;
                        if (i36 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i36 == 2) {
                            this.a.q(i31, 3);
                        } else if (i36 == 1) {
                            this.a.q(i31, ave.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.U0;
                    boolean z5 = ave.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        c0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, ave.p ? 2 : 3);
                    }
                }
            } else if (z || this.T0 == -1) {
                c0Var.f();
            } else {
                int i38 = this.y0;
                if (i5 == -1) {
                    if (i38 != -1) {
                        c0Var.i(i38);
                        int i39 = this.F0;
                        if (i6 != -1) {
                            if (i39 != -1) {
                                this.a.i(i39);
                            }
                        } else if (i39 == -1) {
                            this.a.s(i6);
                        }
                        int i40 = this.I;
                        if (i7 != -1) {
                            if (i40 != -1) {
                                this.a.i(i40);
                            }
                        } else if (i40 == -1) {
                            this.a.s(i7);
                        }
                    }
                    if (i38 != -1) {
                        c0Var.g(i38);
                    }
                    int i392 = this.F0;
                    if (i6 != -1) {
                    }
                    int i402 = this.I;
                    if (i7 != -1) {
                    }
                } else {
                    if (i38 == -1) {
                        c0Var.s(i5);
                        if (i6 != -1) {
                            i6--;
                        }
                        int i3922 = this.F0;
                        if (i6 != -1) {
                        }
                        int i4022 = this.I;
                        if (i7 != -1) {
                        }
                    }
                    if (i38 != -1) {
                    }
                    int i39222 = this.F0;
                    if (i6 != -1) {
                    }
                    int i40222 = this.I;
                    if (i7 != -1) {
                    }
                }
            }
        }
        if (b == 1) {
            this.U0 = ave.p;
            this.T0 = ave.o;
        }
        N0();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(Location location, boolean z) {
        Location location2;
        bb9 bb9Var;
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
                    int i = ave.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, ave.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.X = rf6.M0(2131749189, "GpsDisabledAlertText");
                    alertDialog$Builder.j(rf6.M0(2131751729, "ConnectingToProxyEnable"), new jve(this, b));
                    alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    qe4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.S0) {
                    }
                    if (location2 == null) {
                    }
                    ave.x = location2.getLatitude();
                    ave.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(ave.x, ave.y);
                    ave.v = calculateSunriseSunset[0];
                    ave.t = calculateSunriseSunset[1];
                    ave.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    ave.u = calendar.get(5);
                    Utilities.e.b(new ive(this, b2));
                    bb9Var = (bb9) this.b.N(this.d0);
                    if (bb9Var != null) {
                    }
                    if (ave.p) {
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
            if (!this.S0) {
                this.S0 = true;
                LocationManager locationManager2 = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
                try {
                    locationManager2.requestLocationUpdates("gps", 1L, 0.0f, this.Y0);
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.Z0);
                } catch (Exception e5) {
                    qe4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        ave.x = location2.getLatitude();
        ave.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(ave.x, ave.y);
        ave.v = calculateSunriseSunset2[0];
        ave.t = calculateSunriseSunset2[1];
        ave.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        ave.u = calendar2.get(5);
        Utilities.e.b(new ive(this, b2));
        bb9Var = (bb9) this.b.N(this.d0);
        if (bb9Var != null) {
            View view = bb9Var.a;
            if (view instanceof hse) {
                ((hse) view).setText(E0());
            }
        }
        if (ave.p || ave.o != 1) {
            return;
        }
        ave.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.dd));
        hashSet.add(Integer.valueOf(ave.xb));
        hashSet.add(Integer.valueOf(ave.wb));
        hashSet.add(Integer.valueOf(ave.vb));
        hashSet.add(Integer.valueOf(ave.ub));
        hashSet.add(Integer.valueOf(ave.Qc));
        hashSet.add(Integer.valueOf(ave.na));
        hashSet.add(Integer.valueOf(ave.nb));
        hashSet.add(Integer.valueOf(ave.mb));
        hashSet.add(Integer.valueOf(ave.qb));
        hashSet.add(Integer.valueOf(ave.pb));
        hashSet.add(Integer.valueOf(ave.ob));
        hashSet.add(Integer.valueOf(ave.lb));
        hashSet.add(Integer.valueOf(ave.Oc));
        hashSet.add(Integer.valueOf(ave.la));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.Cj));
        hashSet.add(Integer.valueOf(ave.Ej));
        hashSet.add(Integer.valueOf(ave.vi));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !ave.j1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        poa poaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            poaVar.setTitle(rf6.M0(2131752821, "BrowseThemes"));
            voa E = this.simpleActionBar.E();
            a79 a79Var = new a79(R.raw.sun, pm.M(28.0f), pm.M(28.0f), true, null);
            this.a1 = a79Var;
            if (this.c1) {
                a79Var.I(a79Var.e[0] - 1);
            } else {
                a79Var.I(0);
            }
            a79 a79Var2 = this.a1;
            a79Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, a79Var2, pm.M(48.0f), null);
        } else if (b2 == 0) {
            poaVar.setTitle(rf6.M0(2131752134, "ChatSettings"));
            woa a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(rf6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, rf6.M0(2131744949, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, rf6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, rf6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, rf6.M0(2131743561, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new pk9(this, (byte) 24));
            }
        } else {
            poaVar.setTitle(rf6.M0(2131753738, null));
        }
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 25));
        this.a = new c0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.b = rb9Var;
        rb9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new l86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ad3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, g2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new zs9((Object) this, (Object) context, (byte) 14));
        if (b2 == 0) {
            ad3 ad3Var = new ad3();
            ad3Var.n(350L);
            ad3Var.o(t43.h);
            ad3Var.C = false;
            ad3Var.m = false;
            this.b.setItemAnimator(ad3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            pm.i3(new ive(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        bf bfVar;
        int i4;
        int i5;
        if (i == ws7.E4) {
            P0(null, true);
            return;
        }
        if (i == ws7.I4 || i == ws7.r4) {
            rb9 rb9Var = this.b;
            if (rb9Var != null) {
                rb9Var.n1();
            }
            N0();
            return;
        }
        if (i == ws7.a6) {
            c0 c0Var = this.a;
            if (c0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            c0Var.g(i5);
            return;
        }
        if (i == ws7.z4) {
            c0 c0Var2 = this.a;
            if (c0Var2 == null || (i4 = this.y0) == -1) {
                return;
            }
            c0Var2.h(i4, new Object());
            return;
        }
        if (i == ws7.x4) {
            O0(true);
            return;
        }
        if (i == ws7.N2) {
            zue zueVar = (zue) objArr[0];
            yue yueVar = (yue) objArr[1];
            if (zueVar == this.h && yueVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().S2);
                sb.append("/addtheme/");
                sb.append((yueVar != null ? yueVar.r : zueVar.J).slug);
                String sb2 = sb.toString();
                showDialog(new bia(getParentActivity(), null, sb2, false, sb2, false, null));
                bf bfVar2 = this.r;
                if (bfVar2 != null) {
                    bfVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.O2) {
            zue zueVar2 = (zue) objArr[0];
            yue yueVar2 = (yue) objArr[1];
            if (zueVar2 == this.h && yueVar2 == this.n && (bfVar = this.r) == null) {
                bfVar.dismiss();
                return;
            }
            return;
        }
        if (i == ws7.B4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (zue) objArr[0];
            this.n = (yue) objArr[1];
            bf bfVar3 = new bf(3, null, getParentActivity());
            this.r = bfVar3;
            bfVar3.m0 = true;
            showDialog(bfVar3, new of8(this, (byte) 12));
            return;
        }
        if (i != ws7.C4) {
            if (i == ws7.d5) {
                int i6 = this.x0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == ws7.Z3 || i == ws7.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        N0();
        if (this.f == 3) {
            boolean j1 = ave.j1();
            boolean z = !j1;
            if (this.c1 != z) {
                this.c1 = z;
                a79 a79Var = this.a1;
                a79Var.L(!j1 ? a79Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.x0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof ee3) {
                        ((ee3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.b, 16, new Class[]{pte.class, vre.class, xi5.class, j01.class, wxe.class, uve.class, kve.class, nve.class, iu7.class, org.telegram.ui.Cells.f.class, pve.class, rre.class, b98.class, njb.class, ee3.class, ct.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        int i = ave.k6;
        arrayList.add(new dwe(this.b, 0, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b, 0, new Class[]{rre.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.G6;
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        int i3 = ave.H6;
        arrayList.add(new dwe(this.b, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.b, 0, new Class[]{nve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.a7));
        arrayList.add(new dwe(this.b, 0, new Class[]{nve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.b7));
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.b, 0, new Class[]{iu7.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Pc));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Fd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Lb));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nb));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Jd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ob));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ld));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Qb));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.dc));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Zd));
        arrayList.add(new dwe(this.b, 0, new Class[]{uve.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Yb));
        int i4 = ave.B6;
        arrayList.add(new dwe(this.b, 0, new Class[]{ct.class}, (Paint) null, (Drawable[]) null, (cwe) null, i4));
        int i5 = ave.C6;
        arrayList.add(new dwe(this.b, 0, new Class[]{ct.class}, (Paint) null, (Drawable[]) null, (cwe) null, i5));
        arrayList.addAll(eai.a(new q20(this, (byte) 21), i4, ave.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.e().b(this, ws7.E4);
        ws7.e().b(this, ws7.I4);
        ws7.e().b(this, ws7.x4);
        ws7.e().b(this, ws7.z4);
        ws7.e().b(this, ws7.r4);
        ws7.e().b(this, ws7.B4);
        ws7.e().b(this, ws7.C4);
        ws7.e().b(this, ws7.d5);
        getNotificationCenter().b(this, ws7.W3);
        getNotificationCenter().b(this, ws7.Z3);
        getNotificationCenter().b(this, ws7.N2);
        getNotificationCenter().b(this, ws7.O2);
        getNotificationCenter().b(this, ws7.a6);
        if (this.f == 0) {
            ave.l1(this.currentAccount, true);
            ave.C(true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.S0 = false;
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
        locationManager.removeUpdates(this.Y0);
        locationManager.removeUpdates(this.Z0);
        ws7.e().n(this, ws7.E4);
        ws7.e().n(this, ws7.I4);
        ws7.e().n(this, ws7.x4);
        ws7.e().n(this, ws7.z4);
        ws7.e().n(this, ws7.r4);
        ws7.e().n(this, ws7.B4);
        ws7.e().n(this, ws7.C4);
        ws7.e().n(this, ws7.d5);
        getNotificationCenter().n(this, ws7.W3);
        getNotificationCenter().n(this, ws7.Z3);
        getNotificationCenter().n(this, ws7.N2);
        getNotificationCenter().n(this, ws7.O2);
        getNotificationCenter().n(this, ws7.a6);
        ave.v1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            O0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            pm.a3(getParentActivity(), this.classGuid);
            pm.l3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
