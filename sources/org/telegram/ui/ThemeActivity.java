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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements ax7 {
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
    public final xk6 Y0;
    public int Z;
    public final xk6 Z0;
    public c0 a;
    public int a0;
    public ic9 a1;
    private int appIconSelectorRow;
    public ch9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public nme c;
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
    public xle h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public wle n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public ze r;
    public int r0;
    private int raiseToListenRow;
    public nva s;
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
    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public xle d;
        public wle e;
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
            float M = nm.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(nm.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(ex7.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (nm.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, nm.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (nm.M(7.0f) * this.c), measuredHeight, nm.M(2.0f), paint);
                canvas.drawCircle((nm.M(7.0f) * this.c) + measuredWidth, measuredHeight, nm.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * nm.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(fj6.M0(2131751938, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(62.0f), TLObject.FLAG_30));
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
        this.p0 = apa.B0 ? 1 : 0;
        byte b = 2;
        this.Y0 = new xk6(this, b);
        this.Z0 = new xk6(this, b);
        this.f = i;
        O0(true);
    }

    public static String F0() {
        int i = yle.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = yle.t;
        int i4 = i3 / 60;
        return fj6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final ule uleVar, final ubf ubfVar, final Context context) {
        final mk7 w1 = mk7.w1(i);
        final String str = (String) w1.r4.h3.g;
        String str2 = (String) w1.r4.i3.g;
        final int f = w1.r4.X0.f();
        if (TextUtils.isEmpty(str) || !w1.r4.l.f) {
            ubfVar.a(Boolean.TRUE);
            return;
        }
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout j = y69.j(context, 1);
        j.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        h.Q = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(80.0f);
        int i2 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i2, uleVar));
        wme M2 = ane.M(i2);
        frameLayout.setBackground(I);
        ane.j(frameLayout, I, M2, null, uleVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, euh.e(50, 50, 17));
        j.addView(frameLayout, euh.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = yle.d5;
        TextView b = s3i.b(context, 20.0f, i3, true, uleVar);
        b.setText(fj6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, euh.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = s3i.b(context, 14.0f, i3, false, uleVar);
        b2.setText(nm.X2(fj6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, euh.t(-1, -2, 7, 24, 0, 24, 0));
        final w61 w61Var = new w61(uleVar, context, true);
        w61Var.i(fj6.M0(2131754298, null), false, true);
        w61Var.setOnClickListener(new View.OnClickListener() { // from class: cme
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final w61 w61Var2 = w61.this;
                if (w61Var2.U) {
                    return;
                }
                w61Var2.setLoading(true);
                final mk7 mk7Var = w1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final ule uleVar2 = uleVar;
                final int i5 = f;
                final ubf ubfVar2 = ubfVar;
                final dz0[] dz0VarArr = r9;
                gyh.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new ubf() { // from class: dme
                    @Override // ubf
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final w61 w61Var3 = w61.this;
                        if (!booleanValue) {
                            w61Var3.setLoading(false);
                            return;
                        }
                        final mk7 mk7Var2 = mk7Var;
                        eaf e2 = mk7Var2.e2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final ule uleVar3 = uleVar2;
                        final int i7 = i5;
                        final ubf ubfVar3 = ubfVar2;
                        final dz0[] dz0VarArr2 = dz0VarArr;
                        e2.a(str3, null, new ubf() { // from class: eme
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [fme, rbf] */
                            @Override // ubf
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                w61 w61Var4 = w61.this;
                                if (l == null) {
                                    w61Var4.setLoading(false);
                                    return;
                                }
                                k2d b22 = mk7Var2.b2(l);
                                if (b22 == null) {
                                    w61Var4.setLoading(false);
                                    return;
                                }
                                e T = LaunchActivity.T();
                                if (T == null) {
                                    w61Var4.setLoading(false);
                                    return;
                                }
                                t0g b3 = t0g.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                final ny0 ny0Var = new ny0(context3, uleVar3);
                                final int i8 = i7;
                                final ubf ubfVar4 = ubfVar3;
                                ?? r6 = new rbf() { // from class: fme
                                    @Override // rbf
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        ny0Var.m(false);
                                        ubfVar4.a(Boolean.valueOf(booleanValue2));
                                        e T2 = LaunchActivity.T();
                                        if (!booleanValue2 || T2 == null) {
                                            return;
                                        }
                                        eu2.v(null, 2131754294, v41.b0(T2), R.raw.contact_check, 36);
                                    }
                                };
                                ny0Var.P0 = r6;
                                fy0 fy0Var = ny0Var.H;
                                if (fy0Var != 0) {
                                    fy0Var.setOnVerifiedAge(r6);
                                }
                                ny0Var.B(true);
                                ny0Var.F0 = false;
                                ny0Var.p0 = T.getParentActivity();
                                ny0Var.x(T, b3);
                                ny0Var.show();
                                w61Var4.setLoading(false);
                                dz0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(w61Var, euh.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final dz0[] dz0VarArr = {h};
        h.D();
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131747859, "NewTheme");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(fj6.M0(2131751626, "CreateTheme"), new hme(this, (byte) 1));
        showDialog(zeVar);
    }

    public final void E0() {
        xle B0 = yle.B0();
        presentFragment(new ooe(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void G0(ufb ufbVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new yn9(this, ufbVar, (byte) 25), parentActivity);
    }

    public final void H0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.R) {
            SharedPreferences g1 = mk7.g1();
            boolean z = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            apa.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof tie) {
                ((tie) view).setChecked(z2);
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
            ne8 ne8Var = new ne8();
            ne8Var.L = this;
            presentFragment(ne8Var);
            return;
        }
        if (i == this.K) {
            SharedPreferences g12 = mk7.g1();
            boolean z3 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof tie) {
                ((tie) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.I) {
            apa.m0 = !apa.m0;
            SharedPreferences.Editor edit3 = mk7.g1().edit();
            edit3.putBoolean("raise_to_speak", apa.m0);
            edit3.apply();
            if (view instanceof tie) {
                ((tie) view).setChecked(apa.m0);
                return;
            }
            return;
        }
        if (i == this.J) {
            apa.o0 = !apa.o0;
            SharedPreferences.Editor edit4 = mk7.g1().edit();
            edit4.putBoolean("next_media_on_tap", apa.o0);
            edit4.apply();
            if (view instanceof tie) {
                ((tie) view).setChecked(apa.o0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            apa.n0 = !apa.n0;
            SharedPreferences.Editor edit5 = mk7.g1().edit();
            edit5.putBoolean("raise_to_listen", apa.n0);
            edit5.apply();
            if (view instanceof tie) {
                ((tie) view).setChecked(apa.n0);
            }
            if (!apa.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof tie) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((tie) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            apa.z0 = !apa.z0;
            SharedPreferences.Editor edit6 = mk7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", apa.z0);
            edit6.apply();
            if (view instanceof tie) {
                ((tie) view).setChecked(apa.z0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            apa.A0 = !apa.A0;
            SharedPreferences.Editor edit7 = mk7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", apa.A0);
            edit7.apply();
            if (view instanceof tie) {
                ((tie) view).setChecked(apa.A0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.O) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout j = y69.j(context, 1);
                CharSequence[] charSequenceArr = {fj6.M0(2131751289, "DistanceUnitsAutomatic"), fj6.M0(2131751288, "DistanceUnitsKilometers"), fj6.M0(2131751287, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    qc9 qc9Var = new qc9(getParentActivity(), null);
                    float f3 = f2;
                    qc9Var.setPadding(nm.M(f2), 0, nm.M(f3), 0);
                    qc9Var.a(yle.v0(null, yle.a7, false), yle.v0(null, yle.y5, false));
                    qc9Var.b(charSequenceArr[i5], i5 == apa.o1);
                    int i6 = yle.c6;
                    qw9 d0 = yle.d0(yle.v0(null, i6, false), 2, -1);
                    wme M = ane.M(i6);
                    qc9Var.setBackground(d0);
                    ane.j(qc9Var, d0, null, M, null);
                    j.addView(qc9Var);
                    qc9Var.setOnClickListener(new View.OnClickListener(this) { // from class: zle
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
                                    apa.o1 = i7;
                                    SharedPreferences.Editor edit8 = mk7.g1().edit();
                                    edit8.putInt("distanceSystemType", apa.o1);
                                    edit8.apply();
                                    fj6.g0 = null;
                                    themeActivity.W0 = true;
                                    ci9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    apa.k0 = i7;
                                    SharedPreferences.Editor edit9 = mk7.g1().edit();
                                    edit9.putInt("searchEngineType", apa.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    ci9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder.a.V = fj6.M0(2131751286, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                ze zeVar = alertDialog$Builder.a;
                atomicReference.set(zeVar);
                showDialog(zeVar);
                return;
            }
            return;
        }
        if (i == this.P) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout j2 = y69.j(context, 1);
                ArrayList b4 = a6a.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((a6a) b4.get(i7)).a;
                    qc9 qc9Var2 = new qc9(getParentActivity(), null);
                    qc9Var2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                    qc9Var2.a(yle.v0(null, yle.a7, false), yle.v0(null, yle.y5, false));
                    qc9Var2.b(charSequenceArr2[i7], i7 == apa.k0);
                    int i8 = yle.c6;
                    qw9 d02 = yle.d0(yle.v0(null, i8, false), 2, -1);
                    wme M2 = ane.M(i8);
                    qc9Var2.setBackground(d02);
                    ane.j(qc9Var2, d02, null, M2, null);
                    j2.addView(qc9Var2);
                    qc9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: zle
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
                                    apa.o1 = i72;
                                    SharedPreferences.Editor edit8 = mk7.g1().edit();
                                    edit8.putInt("distanceSystemType", apa.o1);
                                    edit8.apply();
                                    fj6.g0 = null;
                                    themeActivity.W0 = true;
                                    ci9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    apa.k0 = i72;
                                    SharedPreferences.Editor edit9 = mk7.g1().edit();
                                    edit9.putInt("searchEngineType", apa.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    ci9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder2.a.V = fj6.M0(2131745328, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(fj6.M0(2131752532, "Cancel"), null);
                ze zeVar2 = alertDialog$Builder2.a;
                atomicReference2.set(zeVar2);
                showDialog(zeVar2);
                return;
            }
            return;
        }
        if (i == this.Q) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout j3 = y69.j(context, 1);
                qc9 qc9Var3 = new qc9(getParentActivity(), null);
                qc9Var3.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                int i9 = yle.a7;
                int v0 = yle.v0(null, i9, false);
                int i10 = yle.y5;
                qc9Var3.a(v0, yle.v0(null, i10, false));
                qc9Var3.b(fj6.M0(2131748039, null), !apa.p0);
                int i11 = yle.c6;
                qw9 d03 = yle.d0(yle.v0(null, i11, false), 2, -1);
                wme M3 = ane.M(i11);
                qc9Var3.setBackground(d03);
                ane.j(qc9Var3, d03, null, M3, null);
                j3.addView(qc9Var3);
                qc9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ame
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
                                apa.p0 = false;
                                apa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ci9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                gyh.c(R.raw.permission_request_microphone, 2131746842, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new yn9(themeActivity, atomicReference4, (byte) 24));
                                apa.p0 = true;
                                apa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ci9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                qc9 qc9Var4 = new qc9(getParentActivity(), null);
                qc9Var4.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                qc9Var4.a(yle.v0(null, i9, false), yle.v0(null, i10, false));
                String M0 = fj6.M0(2131748036, null);
                String M02 = fj6.M0(2131748037, null);
                boolean z5 = apa.p0;
                qc9Var4.a.setText(M0);
                TextView textView = qc9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                qc9Var4.c.a(z5, false);
                qw9 d04 = yle.d0(yle.v0(null, i11, false), 2, -1);
                wme M4 = ane.M(i11);
                qc9Var4.setBackground(d04);
                ane.j(qc9Var4, d04, null, M4, null);
                j3.addView(qc9Var4);
                qc9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: ame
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
                                apa.p0 = false;
                                apa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ci9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                gyh.c(R.raw.permission_request_microphone, 2131746842, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new yn9(themeActivity, atomicReference4, (byte) 24));
                                apa.p0 = true;
                                apa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ci9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.V = fj6.M0(2131748040, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(fj6.M0(2131752532, "Cancel"), null);
                ze zeVar3 = alertDialog$Builder3.a;
                atomicReference3.set(zeVar3);
                showDialog(zeVar3);
                return;
            }
            return;
        }
        if (i == this.H) {
            apa.s0 = !apa.s0;
            SharedPreferences.Editor edit8 = mk7.g1().edit();
            edit8.putBoolean("direct_share", apa.s0);
            edit8.apply();
            tta.o(org.telegram.messenger.a.b);
            zz6.e0(t9f.w0).p();
            if (view instanceof tie) {
                ((tie) view).setChecked(apa.s0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().l5()) {
                getMessagesController().X4(false);
                if (view instanceof tie) {
                    ((tie) view).setChecked(getMessagesController().l5());
                    return;
                }
                return;
            }
            ufb ufbVar = new ufb(this, view, (byte) 29);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.V = fj6.M0(2131751736, null);
            alertDialog$Builder4.a.X = fj6.M0(2131751737, null);
            alertDialog$Builder4.j(fj6.M0(2131751740, null), new hv9((Object) this, (Object) ufbVar, (byte) 14));
            alertDialog$Builder4.g(fj6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.T) {
            if (i == this.U) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.V = fj6.M0(2131744785, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{fj6.M0(2131751523, "Default"), fj6.M0(2131744781, "SortFirstName"), fj6.M0(2131744780, "SortLastName")}, new dy3(this, i, b3));
                    alertDialog$Builder5.g(fj6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!fj6.a0 || f > nm.M(76.0f)) && (fj6.a0 || f < view.getMeasuredWidth() - nm.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                qy7 qy7Var = (qy7) view;
                if (yle.o == 0) {
                    yle.o = 2;
                    qy7Var.setChecked(true);
                } else {
                    yle.o = 0;
                    qy7Var.setChecked(false);
                }
                yle.v1();
                yle.B(true);
                boolean z6 = yle.o != 0;
                String A0 = z6 ? yle.A0() : fj6.M0(2131753737, "AutoNightThemeOff");
                if (z6) {
                    int i12 = yle.o;
                    A0 = zt6.o(i12 == 1 ? fj6.M0(2131753741, "AutoNightScheduled") : i12 == 3 ? fj6.M0(2131753740, "AutoNightSystemDefault") : fj6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                }
                qy7Var.b(fj6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!fj6.a0 || f > nm.M(76.0f)) && (fj6.a0 || f < view.getMeasuredWidth() - nm.M(76.0f))) {
                    presentFragment(new vyf(null));
                    return;
                }
                qy7 qy7Var2 = (qy7) view;
                mk7 messagesController = getMessagesController();
                p7d p7dVar = messagesController.w5;
                if (p7dVar != null) {
                    messagesController.O5(!p7dVar.open_external_browser, p7dVar.display_close_button);
                }
                qy7Var2.setChecked(getMessagesController().U2());
                return;
            }
            if (i == this.V) {
                if (yle.o != 0) {
                    yle.o = 0;
                    O0(true);
                    yle.B(false);
                    return;
                }
                return;
            }
            if (i == this.W) {
                if (yle.o != 1) {
                    yle.o = 1;
                    if (yle.p) {
                        P0(null, true);
                    }
                    O0(true);
                    yle.B(false);
                    return;
                }
                return;
            }
            if (i == this.X) {
                if (yle.o != 2) {
                    yle.o = 2;
                    O0(true);
                    yle.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                if (yle.o != 3) {
                    yle.o = 3;
                    O0(true);
                    yle.B(false);
                    return;
                }
                return;
            }
            if (i == this.b0) {
                boolean z7 = !yle.p;
                yle.p = z7;
                ((tie) view).setChecked(z7);
                O0(true);
                if (yle.p) {
                    P0(null, true);
                }
                yle.B(false);
                return;
            }
            if (i == this.e0 || i == this.f0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.e0) {
                    i2 = yle.r;
                    i3 = i2 / 60;
                } else {
                    i2 = yle.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final nke nkeVar = (nke) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: bme
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.e0;
                        int i18 = i;
                        nke nkeVar2 = nkeVar;
                        if (i18 == i17) {
                            yle.r = i16;
                            nkeVar2.c(fj6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            yle.s = i16;
                            nkeVar2.c(fj6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
                D0();
                return;
            }
            if (i == this.F0) {
                E0();
                return;
            }
            if (i == this.stickersRow) {
                presentFragment(new StickersActivity(0, null));
            } else if (i == this.H0) {
                presentFragment(new sya());
            } else if (i == this.liteModeRow) {
                presentFragment(new of6());
            }
        }
    }

    public final /* synthetic */ int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(z5d z5dVar) {
        c0 c0Var;
        ch9 ch9Var = this.b;
        if (ch9Var == null || !ch9Var.K || (c0Var = this.a) == null) {
            return;
        }
        int i = this.sensitiveContentRow;
        boolean z = false;
        boolean z2 = i >= 0;
        if (z5dVar != null && z5dVar.sensitive_can_change) {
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
        tme tmeVar;
        int i2;
        int i3;
        ci9 N;
        int i4 = this.p0;
        if (i4 != i) {
            this.p0 = i;
            wx0 wx0Var = new wx0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            ch9 ch9Var = this.b;
            if (ch9Var != null && (i3 = this.textSizeRow) >= 0 && (N = ch9Var.N(i3)) != null) {
                View view = N.a;
                if (view instanceof tme) {
                    tmeVar = (tme) view;
                    if (z || tmeVar == null) {
                        wx0Var.run();
                        if (tmeVar != null) {
                            tmeVar.b();
                        }
                    } else {
                        tmeVar.a(f, wx0Var);
                    }
                    if (this.a != null || (i2 = this.o0) < 0) {
                    }
                    ci9 N2 = this.b.N(i2);
                    if (N2 != null) {
                        View view2 = N2.a;
                        if (view2 instanceof pme) {
                            ((pme) view2).d(fj6.M0(this.p0 == 1 ? 2131748073 : 2131748075, null), true);
                            return;
                        }
                    }
                    this.a.g(this.o0);
                    return;
                }
            }
            tmeVar = null;
            if (z) {
            }
            wx0Var.run();
            if (tmeVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean L0(int i, boolean z) {
        if (i == apa.U0) {
            return false;
        }
        apa.U0 = i;
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putInt("bubbleRadius", apa.U0);
        edit.commit();
        ci9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof tme) {
                tme tmeVar = (tme) view;
                pd2[] cells = tmeVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                tmeVar.invalidate();
            }
        }
        ci9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof jme) {
                jme jmeVar = (jme) view2;
                if (z) {
                    jmeVar.requestLayout();
                } else {
                    jmeVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != apa.S0) {
            apa.S0 = i;
            apa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", apa.S0);
                edit.commit();
                yle.N();
                ci9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof tme) {
                        pd2[] cells = ((tme) view).a.getCells();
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
        tle tleVar;
        if (this.s == null) {
            return;
        }
        xle B0 = yle.B0();
        wle i = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.T(2);
            this.s.T(3);
        }
        int i2 = nm.S1() ? 18 : 16;
        xle B02 = yle.B0();
        if (apa.S0 == i2 && apa.U0 == 17 && B02.W && B02.c0 == yle.n && (i == null || (tleVar = i.y) == null || "d".equals(tleVar.c))) {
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
        TLRPC.TL_theme tL_theme;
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
        int size = yle.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            xle xleVar = (xle) yle.F.get(i8);
            if (b == 0 || b == 3 || ((xleVar.b != null || xleVar.o()) && ((tL_theme = xleVar.J) == null || tL_theme.document != null))) {
                if (xleVar.b != null) {
                    arrayList2.add(xleVar);
                } else {
                    arrayList.add(xleVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new k3a((byte) 21));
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
            boolean z2 = yle.B0().a0 != 0;
            this.w = z2;
            nme nmeVar = this.c;
            if (nmeVar != null) {
                nmeVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.R0;
                this.R0 = i11 + 1;
                this.y0 = i11;
            }
            int i12 = this.R0;
            this.R0 = i12 + 1;
            this.s0 = i12;
            xle B0 = yle.B0();
            wle i13 = B0.i(false);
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
            if (apa.n0) {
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
            z5d z5dVar = getMessagesController().k5;
            if (z5dVar != null && z5dVar.sensitive_can_change) {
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
            int i25 = yle.o;
            if (i25 == 1) {
                this.a0 = i24;
                int i26 = i22 + 3;
                this.R0 = i26;
                this.b0 = i22 + 2;
                if (yle.p) {
                    this.c0 = i26;
                    i24 = i22 + 5;
                    this.R0 = i24;
                    this.d0 = i22 + 4;
                    if (yle.o != 0) {
                        this.k0 = i24;
                        this.R0 = i24 + 2;
                        this.w0 = i24 + 1;
                        boolean z3 = yle.J.a0 != 0;
                        this.w = z3;
                        nme nmeVar2 = this.c;
                        if (nmeVar2 != null) {
                            nmeVar2.setDrawDivider(z3);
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
                    if (yle.o != 0) {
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
                if (yle.o != 0) {
                }
            }
        }
        nme nmeVar3 = this.c;
        if (nmeVar3 != null) {
            int width = this.b.getWidth();
            int i29 = nmeVar3.r3;
            org.telegram.ui.Cells.e eVar = nmeVar3.n3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (nmeVar3.m3 != (nmeVar3.q3 == 1 ? yle.J : yle.B0())) {
                    nmeVar3.J1(width);
                }
            }
        }
        c0 c0Var = this.a;
        if (c0Var != null) {
            if (b == 1 && (i2 = this.T0) != (i3 = yle.o) && i2 != -1) {
                int i30 = this.Z;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        mg9 mg9Var = (mg9) this.b.N(i32);
                        if (mg9Var != null) {
                            View view = mg9Var.a;
                            if (view instanceof ape) {
                                ((ape) view).setTypeChecked(i32 == yle.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = yle.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.T0;
                        if (i34 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, yle.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, yle.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.T0;
                        if (i35 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, yle.p ? 4 : 5);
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
                            this.a.q(i31, yle.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.U0;
                    boolean z5 = yle.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        c0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, yle.p ? 2 : 3);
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
            this.U0 = yle.p;
            this.T0 = yle.o;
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
        mg9 mg9Var;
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
                    int i = yle.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, yle.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.X = fj6.M0(2131749189, "GpsDisabledAlertText");
                    alertDialog$Builder.j(fj6.M0(2131751729, "ConnectingToProxyEnable"), new hme(this, b));
                    alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    ug4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.S0) {
                    }
                    if (location2 == null) {
                    }
                    yle.x = location2.getLatitude();
                    yle.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(yle.x, yle.y);
                    yle.v = calculateSunriseSunset[0];
                    yle.t = calculateSunriseSunset[1];
                    yle.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    yle.u = calendar.get(5);
                    Utilities.e.b(new gme(this, b2));
                    mg9Var = (mg9) this.b.N(this.d0);
                    if (mg9Var != null) {
                    }
                    if (yle.p) {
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
                    ug4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.Z0);
                } catch (Exception e5) {
                    ug4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        yle.x = location2.getLatitude();
        yle.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(yle.x, yle.y);
        yle.v = calculateSunriseSunset2[0];
        yle.t = calculateSunriseSunset2[1];
        yle.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        yle.u = calendar2.get(5);
        Utilities.e.b(new gme(this, b2));
        mg9Var = (mg9) this.b.N(this.d0);
        if (mg9Var != null) {
            View view = mg9Var.a;
            if (view instanceof fje) {
                ((fje) view).setText(F0());
            }
        }
        if (yle.p || yle.o != 1) {
            return;
        }
        yle.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.dd));
        hashSet.add(Integer.valueOf(yle.xb));
        hashSet.add(Integer.valueOf(yle.wb));
        hashSet.add(Integer.valueOf(yle.vb));
        hashSet.add(Integer.valueOf(yle.ub));
        hashSet.add(Integer.valueOf(yle.Qc));
        hashSet.add(Integer.valueOf(yle.na));
        hashSet.add(Integer.valueOf(yle.nb));
        hashSet.add(Integer.valueOf(yle.mb));
        hashSet.add(Integer.valueOf(yle.qb));
        hashSet.add(Integer.valueOf(yle.pb));
        hashSet.add(Integer.valueOf(yle.ob));
        hashSet.add(Integer.valueOf(yle.lb));
        hashSet.add(Integer.valueOf(yle.Oc));
        hashSet.add(Integer.valueOf(yle.la));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.Cj));
        hashSet.add(Integer.valueOf(yle.Ej));
        hashSet.add(Integer.valueOf(yle.vi));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !yle.j1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        gva gvaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            gvaVar.setTitle(fj6.M0(2131752821, "BrowseThemes"));
            mva E = this.simpleActionBar.E();
            ic9 ic9Var = new ic9(R.raw.sun, nm.M(28.0f), nm.M(28.0f), true, null);
            this.a1 = ic9Var;
            if (this.c1) {
                ic9Var.I(ic9Var.e[0] - 1);
            } else {
                ic9Var.I(0);
            }
            ic9 ic9Var2 = this.a1;
            ic9Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, ic9Var2, nm.M(48.0f), null);
        } else if (b2 == 0) {
            gvaVar.setTitle(fj6.M0(2131752134, "ChatSettings"));
            nva a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(fj6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, fj6.M0(2131744949, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, fj6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, fj6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, fj6.M0(2131743563, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new fq9(this, (byte) 24));
            }
        } else {
            gvaVar.setTitle(fj6.M0(2131753738, null));
        }
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ime(this));
        this.a = new c0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new xb6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((re3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new hv9((Object) this, (Object) context, (byte) 15));
        if (b2 == 0) {
            re3 re3Var = new re3();
            re3Var.n(350L);
            re3Var.o(i63.h);
            re3Var.C = false;
            re3Var.m = false;
            this.b.setItemAnimator(re3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            nm.i3(new gme(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        ze zeVar;
        int i4;
        int i5;
        if (i == ex7.E4) {
            P0(null, true);
            return;
        }
        if (i == ex7.I4 || i == ex7.r4) {
            ch9 ch9Var = this.b;
            if (ch9Var != null) {
                ch9Var.n1();
            }
            N0();
            return;
        }
        if (i == ex7.a6) {
            c0 c0Var = this.a;
            if (c0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            c0Var.g(i5);
            return;
        }
        if (i == ex7.z4) {
            c0 c0Var2 = this.a;
            if (c0Var2 == null || (i4 = this.y0) == -1) {
                return;
            }
            c0Var2.h(i4, new Object());
            return;
        }
        if (i == ex7.x4) {
            O0(true);
            return;
        }
        if (i == ex7.N2) {
            xle xleVar = (xle) objArr[0];
            wle wleVar = (wle) objArr[1];
            if (xleVar == this.h && wleVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().S2);
                sb.append("/addtheme/");
                sb.append((wleVar != null ? wleVar.r : xleVar.J).slug);
                String sb2 = sb.toString();
                showDialog(new noa(getParentActivity(), null, sb2, false, sb2, false, null));
                ze zeVar2 = this.r;
                if (zeVar2 != null) {
                    zeVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ex7.O2) {
            xle xleVar2 = (xle) objArr[0];
            wle wleVar2 = (wle) objArr[1];
            if (xleVar2 == this.h && wleVar2 == this.n && (zeVar = this.r) == null) {
                zeVar.dismiss();
                return;
            }
            return;
        }
        if (i == ex7.B4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (xle) objArr[0];
            this.n = (wle) objArr[1];
            ze zeVar3 = new ze(3, null, getParentActivity());
            this.r = zeVar3;
            zeVar3.m0 = true;
            showDialog(zeVar3, new jk8(this, (byte) 12));
            return;
        }
        if (i != ex7.C4) {
            if (i == ex7.d5) {
                int i6 = this.x0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == ex7.Z3 || i == ex7.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        N0();
        if (this.f == 3) {
            boolean j1 = yle.j1();
            boolean z = !j1;
            if (this.c1 != z) {
                this.c1 = z;
                ic9 ic9Var = this.a1;
                ic9Var.L(!j1 ? ic9Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.x0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof vf3) {
                        ((vf3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 16, new Class[]{nke.class, tie.class, bm5.class, u01.class, ape.class, tme.class, jme.class, mme.class, qy7.class, org.telegram.ui.Cells.f.class, ome.class, pie.class, qd8.class, yqb.class, vf3.class, at.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        int i = yle.k6;
        arrayList.add(new cne(this.b, 0, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.b, 0, new Class[]{pie.class}, new String[]{"imageView"}, (Drawable[]) null, (bne) null, i));
        int i2 = yle.G6;
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        int i3 = yle.H6;
        arrayList.add(new cne(this.b, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.b, 0, new Class[]{mme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.a7));
        arrayList.add(new cne(this.b, 0, new Class[]{mme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.b7));
        arrayList.add(new cne(this.b, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.b, 0, new Class[]{qy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Pc));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Fd));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Lb));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Hd));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Nb));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Jd));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Ob));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Ld));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Qb));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Yd));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.dc));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Zd));
        arrayList.add(new cne(this.b, 0, new Class[]{tme.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Yb));
        int i4 = yle.B6;
        arrayList.add(new cne(this.b, 0, new Class[]{at.class}, (Paint) null, (Drawable[]) null, (bne) null, i4));
        int i5 = yle.C6;
        arrayList.add(new cne(this.b, 0, new Class[]{at.class}, (Paint) null, (Drawable[]) null, (bne) null, i5));
        arrayList.addAll(i1i.a(new v20(this, (byte) 21), i4, yle.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ex7.e().b(this, ex7.E4);
        ex7.e().b(this, ex7.I4);
        ex7.e().b(this, ex7.x4);
        ex7.e().b(this, ex7.z4);
        ex7.e().b(this, ex7.r4);
        ex7.e().b(this, ex7.B4);
        ex7.e().b(this, ex7.C4);
        ex7.e().b(this, ex7.d5);
        getNotificationCenter().b(this, ex7.W3);
        getNotificationCenter().b(this, ex7.Z3);
        getNotificationCenter().b(this, ex7.N2);
        getNotificationCenter().b(this, ex7.O2);
        getNotificationCenter().b(this, ex7.a6);
        if (this.f == 0) {
            yle.l1(this.currentAccount, true);
            yle.C(true);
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
        ex7.e().n(this, ex7.E4);
        ex7.e().n(this, ex7.I4);
        ex7.e().n(this, ex7.x4);
        ex7.e().n(this, ex7.z4);
        ex7.e().n(this, ex7.r4);
        ex7.e().n(this, ex7.B4);
        ex7.e().n(this, ex7.C4);
        ex7.e().n(this, ex7.d5);
        getNotificationCenter().n(this, ex7.W3);
        getNotificationCenter().n(this, ex7.Z3);
        getNotificationCenter().n(this, ex7.N2);
        getNotificationCenter().n(this, ex7.O2);
        getNotificationCenter().n(this, ex7.a6);
        yle.v1();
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
            nm.a3(getParentActivity(), this.classGuid);
            nm.l3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
