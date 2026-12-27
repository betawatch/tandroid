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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements m28 {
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
    public final hq6 Y0;
    public int Z;
    public final hq6 Z0;
    public f0 a;
    public int a0;
    public qi9 a1;
    private int appIconSelectorRow;
    public pn9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public uqd c;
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
    public eqd h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public dqd n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public df r;
    public int r0;
    private int raiseToListenRow;
    public v3b s;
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
    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public eqd d;
        public dqd e;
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
            float M = an.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(an.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(q28.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (an.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, an.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (an.M(7.0f) * this.c), measuredHeight, an.M(2.0f), paint);
                canvas.drawCircle((an.M(7.0f) * this.c) + measuredWidth, measuredHeight, an.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * an.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(oo6.M0(2131751938, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(62.0f), TLObject.FLAG_30));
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
        this.p0 = pwa.B0 ? 1 : 0;
        byte b = 2;
        this.Y0 = new hq6(this, b);
        this.Z0 = new hq6(this, b);
        this.f = i;
        O0(true);
    }

    public static String F0() {
        int i = fqd.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = fqd.t;
        int i4 = i3 / 60;
        return oo6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final bqd bqdVar, final ege egeVar, final Context context) {
        final wp7 w1 = wp7.w1(i);
        final String str = w1.r4.f3.f;
        String str2 = w1.r4.g3.f;
        final int f = w1.r4.V0.f();
        if (TextUtils.isEmpty(str) || !w1.r4.l.f) {
            egeVar.a(Boolean.TRUE);
            return;
        }
        d01 h = dd9.h(1, bqdVar, context, false);
        LinearLayout j = dd9.j(context, 1);
        j.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        h.Q = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(80.0f);
        int i2 = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.u0(i2, bqdVar));
        drd M2 = hrd.M(i2);
        frameLayout.setBackground(I);
        hrd.j(frameLayout, I, M2, null, bqdVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, hyg.e(50, 50, 17));
        j.addView(frameLayout, hyg.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = fqd.d5;
        TextView b = q7h.b(context, 20.0f, i3, true, bqdVar);
        b.setText(oo6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, hyg.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = q7h.b(context, 14.0f, i3, false, bqdVar);
        b2.setText(an.X2(oo6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, hyg.t(-1, -2, 7, 24, 0, 24, 0));
        final y71 y71Var = new y71(bqdVar, context, true);
        y71Var.i(oo6.M0(2131754298, null), false, true);
        y71Var.setOnClickListener(new View.OnClickListener() { // from class: jqd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final y71 y71Var2 = y71.this;
                if (y71Var2.U) {
                    return;
                }
                y71Var2.setLoading(true);
                final wp7 wp7Var = w1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final bqd bqdVar2 = bqdVar;
                final int i5 = f;
                final ege egeVar2 = egeVar;
                final d01[] d01VarArr = r9;
                a2h.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new ege() { // from class: kqd
                    @Override // ege
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final y71 y71Var3 = y71.this;
                        if (!booleanValue) {
                            y71Var3.setLoading(false);
                            return;
                        }
                        final wp7 wp7Var2 = wp7Var;
                        mee e2 = wp7Var2.e2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final bqd bqdVar3 = bqdVar2;
                        final int i7 = i5;
                        final ege egeVar3 = egeVar2;
                        final d01[] d01VarArr2 = d01VarArr;
                        e2.a(str3, null, new ege() { // from class: lqd
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [bge, mqd] */
                            @Override // ege
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                y71 y71Var4 = y71.this;
                                if (l == null) {
                                    y71Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User b22 = wp7Var2.b2(l);
                                if (b22 == null) {
                                    y71Var4.setLoading(false);
                                    return;
                                }
                                e T = LaunchActivity.T();
                                if (T == null) {
                                    y71Var4.setLoading(false);
                                    return;
                                }
                                z4f b3 = z4f.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                final nz0 nz0Var = new nz0(context3, bqdVar3);
                                final int i8 = i7;
                                final ege egeVar4 = egeVar3;
                                ?? r6 = new bge() { // from class: mqd
                                    @Override // bge
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        nz0Var.m(false);
                                        egeVar4.a(Boolean.valueOf(booleanValue2));
                                        e T2 = LaunchActivity.T();
                                        if (!booleanValue2 || T2 == null) {
                                            return;
                                        }
                                        rw2.v(null, 2131754294, w51.b0(T2), R.raw.contact_check, 36);
                                    }
                                };
                                nz0Var.P0 = r6;
                                fz0 fz0Var = nz0Var.H;
                                if (fz0Var != 0) {
                                    fz0Var.setOnVerifiedAge(r6);
                                }
                                nz0Var.B(true);
                                nz0Var.F0 = false;
                                nz0Var.p0 = T.getParentActivity();
                                nz0Var.x(T, b3);
                                nz0Var.show();
                                y71Var4.setLoading(false);
                                d01VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(y71Var, hyg.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final d01[] d01VarArr = {h};
        h.D();
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131747892, "NewTheme");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(oo6.M0(2131751626, "CreateTheme"), new oqd(this, (byte) 1));
        showDialog(dfVar);
    }

    public final void E0() {
        eqd B0 = fqd.B0();
        presentFragment(new atd(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void G0(yob yobVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new qt9(this, yobVar, (byte) 26), parentActivity);
    }

    public final void H0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.R) {
            SharedPreferences g1 = wp7.g1();
            boolean z = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            pwa.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof cnd) {
                ((cnd) view).setChecked(z2);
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
            xj8 xj8Var = new xj8();
            xj8Var.L = this;
            presentFragment(xj8Var);
            return;
        }
        if (i == this.K) {
            SharedPreferences g12 = wp7.g1();
            boolean z3 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof cnd) {
                ((cnd) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.I) {
            pwa.m0 = !pwa.m0;
            SharedPreferences.Editor edit3 = wp7.g1().edit();
            edit3.putBoolean("raise_to_speak", pwa.m0);
            edit3.apply();
            if (view instanceof cnd) {
                ((cnd) view).setChecked(pwa.m0);
                return;
            }
            return;
        }
        if (i == this.J) {
            pwa.o0 = !pwa.o0;
            SharedPreferences.Editor edit4 = wp7.g1().edit();
            edit4.putBoolean("next_media_on_tap", pwa.o0);
            edit4.apply();
            if (view instanceof cnd) {
                ((cnd) view).setChecked(pwa.o0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            pwa.n0 = !pwa.n0;
            SharedPreferences.Editor edit5 = wp7.g1().edit();
            edit5.putBoolean("raise_to_listen", pwa.n0);
            edit5.apply();
            if (view instanceof cnd) {
                ((cnd) view).setChecked(pwa.n0);
            }
            if (!pwa.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof cnd) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((cnd) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            pwa.z0 = !pwa.z0;
            SharedPreferences.Editor edit6 = wp7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", pwa.z0);
            edit6.apply();
            if (view instanceof cnd) {
                ((cnd) view).setChecked(pwa.z0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            pwa.A0 = !pwa.A0;
            SharedPreferences.Editor edit7 = wp7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", pwa.A0);
            edit7.apply();
            if (view instanceof cnd) {
                ((cnd) view).setChecked(pwa.A0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.O) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout j = dd9.j(context, 1);
                CharSequence[] charSequenceArr = {oo6.M0(2131751289, "DistanceUnitsAutomatic"), oo6.M0(2131751288, "DistanceUnitsKilometers"), oo6.M0(2131751287, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    yi9 yi9Var = new yi9(getParentActivity(), null);
                    float f3 = f2;
                    yi9Var.setPadding(an.M(f2), 0, an.M(f3), 0);
                    yi9Var.a(fqd.v0(null, fqd.a7, false), fqd.v0(null, fqd.y5, false));
                    yi9Var.b(charSequenceArr[i5], i5 == pwa.o1);
                    int i6 = fqd.c6;
                    f3a d0 = fqd.d0(fqd.v0(null, i6, false), 2, -1);
                    drd M = hrd.M(i6);
                    yi9Var.setBackground(d0);
                    hrd.j(yi9Var, d0, null, M, null);
                    j.addView(yi9Var);
                    yi9Var.setOnClickListener(new View.OnClickListener(this) { // from class: gqd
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
                                    pwa.o1 = i7;
                                    SharedPreferences.Editor edit8 = wp7.g1().edit();
                                    edit8.putInt("distanceSystemType", pwa.o1);
                                    edit8.apply();
                                    oo6.g0 = null;
                                    themeActivity.W0 = true;
                                    qo9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    pwa.k0 = i7;
                                    SharedPreferences.Editor edit9 = wp7.g1().edit();
                                    edit9.putInt("searchEngineType", pwa.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    qo9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder.a.V = oo6.M0(2131751286, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
                df dfVar = alertDialog$Builder.a;
                atomicReference.set(dfVar);
                showDialog(dfVar);
                return;
            }
            return;
        }
        if (i == this.P) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout j2 = dd9.j(context, 1);
                ArrayList b4 = ada.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((ada) b4.get(i7)).a;
                    yi9 yi9Var2 = new yi9(getParentActivity(), null);
                    yi9Var2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                    yi9Var2.a(fqd.v0(null, fqd.a7, false), fqd.v0(null, fqd.y5, false));
                    yi9Var2.b(charSequenceArr2[i7], i7 == pwa.k0);
                    int i8 = fqd.c6;
                    f3a d02 = fqd.d0(fqd.v0(null, i8, false), 2, -1);
                    drd M2 = hrd.M(i8);
                    yi9Var2.setBackground(d02);
                    hrd.j(yi9Var2, d02, null, M2, null);
                    j2.addView(yi9Var2);
                    yi9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: gqd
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
                                    pwa.o1 = i72;
                                    SharedPreferences.Editor edit8 = wp7.g1().edit();
                                    edit8.putInt("distanceSystemType", pwa.o1);
                                    edit8.apply();
                                    oo6.g0 = null;
                                    themeActivity.W0 = true;
                                    qo9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    pwa.k0 = i72;
                                    SharedPreferences.Editor edit9 = wp7.g1().edit();
                                    edit9.putInt("searchEngineType", pwa.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    qo9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder2.a.V = oo6.M0(2131745361, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(oo6.M0(2131752532, "Cancel"), null);
                df dfVar2 = alertDialog$Builder2.a;
                atomicReference2.set(dfVar2);
                showDialog(dfVar2);
                return;
            }
            return;
        }
        if (i == this.Q) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout j3 = dd9.j(context, 1);
                yi9 yi9Var3 = new yi9(getParentActivity(), null);
                yi9Var3.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                int i9 = fqd.a7;
                int v0 = fqd.v0(null, i9, false);
                int i10 = fqd.y5;
                yi9Var3.a(v0, fqd.v0(null, i10, false));
                yi9Var3.b(oo6.M0(2131748072, null), !pwa.p0);
                int i11 = fqd.c6;
                f3a d03 = fqd.d0(fqd.v0(null, i11, false), 2, -1);
                drd M3 = hrd.M(i11);
                yi9Var3.setBackground(d03);
                hrd.j(yi9Var3, d03, null, M3, null);
                j3.addView(yi9Var3);
                yi9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: hqd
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
                                pwa.p0 = false;
                                pwa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                qo9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                a2h.c(R.raw.permission_request_microphone, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new qt9(themeActivity, atomicReference4, (byte) 25));
                                pwa.p0 = true;
                                pwa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                qo9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                yi9 yi9Var4 = new yi9(getParentActivity(), null);
                yi9Var4.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                yi9Var4.a(fqd.v0(null, i9, false), fqd.v0(null, i10, false));
                String M0 = oo6.M0(2131748069, null);
                String M02 = oo6.M0(2131748070, null);
                boolean z5 = pwa.p0;
                yi9Var4.a.setText(M0);
                TextView textView = yi9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                yi9Var4.c.a(z5, false);
                f3a d04 = fqd.d0(fqd.v0(null, i11, false), 2, -1);
                drd M4 = hrd.M(i11);
                yi9Var4.setBackground(d04);
                hrd.j(yi9Var4, d04, null, M4, null);
                j3.addView(yi9Var4);
                yi9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: hqd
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
                                pwa.p0 = false;
                                pwa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                qo9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                a2h.c(R.raw.permission_request_microphone, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new qt9(themeActivity, atomicReference4, (byte) 25));
                                pwa.p0 = true;
                                pwa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                qo9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.V = oo6.M0(2131748073, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(oo6.M0(2131752532, "Cancel"), null);
                df dfVar3 = alertDialog$Builder3.a;
                atomicReference3.set(dfVar3);
                showDialog(dfVar3);
                return;
            }
            return;
        }
        if (i == this.H) {
            pwa.s0 = !pwa.s0;
            SharedPreferences.Editor edit8 = wp7.g1().edit();
            edit8.putBoolean("direct_share", pwa.s0);
            edit8.apply();
            z1b.o(org.telegram.messenger.a.b);
            c57.e0(aee.w0).p();
            if (view instanceof cnd) {
                ((cnd) view).setChecked(pwa.s0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().n5()) {
                getMessagesController().Z4(false);
                if (view instanceof cnd) {
                    ((cnd) view).setChecked(getMessagesController().n5());
                    return;
                }
                return;
            }
            yob yobVar = new yob(this, view, (byte) 24);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.V = oo6.M0(2131751736, null);
            alertDialog$Builder4.a.X = oo6.M0(2131751737, null);
            alertDialog$Builder4.j(oo6.M0(2131751740, null), new m5a((Object) this, (Object) yobVar, (byte) 13));
            alertDialog$Builder4.g(oo6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.T) {
            if (i == this.U) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.V = oo6.M0(2131744818, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{oo6.M0(2131751523, "Default"), oo6.M0(2131744814, "SortFirstName"), oo6.M0(2131744813, "SortLastName")}, new d14(this, i, b3));
                    alertDialog$Builder5.g(oo6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!oo6.a0 || f > an.M(76.0f)) && (oo6.a0 || f < view.getMeasuredWidth() - an.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                b48 b48Var = (b48) view;
                if (fqd.o == 0) {
                    fqd.o = 2;
                    b48Var.setChecked(true);
                } else {
                    fqd.o = 0;
                    b48Var.setChecked(false);
                }
                fqd.v1();
                fqd.B(true);
                boolean z6 = fqd.o != 0;
                String A0 = z6 ? fqd.A0() : oo6.M0(2131753737, "AutoNightThemeOff");
                if (z6) {
                    int i12 = fqd.o;
                    A0 = cz6.n(i12 == 1 ? oo6.M0(2131753741, "AutoNightScheduled") : i12 == 3 ? oo6.M0(2131753740, "AutoNightSystemDefault") : oo6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                }
                b48Var.b(oo6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!oo6.a0 || f > an.M(76.0f)) && (oo6.a0 || f < view.getMeasuredWidth() - an.M(76.0f))) {
                    presentFragment(new a3f(null));
                    return;
                }
                b48 b48Var2 = (b48) view;
                wp7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.w5;
                if (tL_webBrowserSettings != null) {
                    messagesController.Q5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                b48Var2.setChecked(getMessagesController().W2());
                return;
            }
            if (i == this.V) {
                if (fqd.o != 0) {
                    fqd.o = 0;
                    O0(true);
                    fqd.B(false);
                    return;
                }
                return;
            }
            if (i == this.W) {
                if (fqd.o != 1) {
                    fqd.o = 1;
                    if (fqd.p) {
                        P0(null, true);
                    }
                    O0(true);
                    fqd.B(false);
                    return;
                }
                return;
            }
            if (i == this.X) {
                if (fqd.o != 2) {
                    fqd.o = 2;
                    O0(true);
                    fqd.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                if (fqd.o != 3) {
                    fqd.o = 3;
                    O0(true);
                    fqd.B(false);
                    return;
                }
                return;
            }
            if (i == this.b0) {
                boolean z7 = !fqd.p;
                fqd.p = z7;
                ((cnd) view).setChecked(z7);
                O0(true);
                if (fqd.p) {
                    P0(null, true);
                }
                fqd.B(false);
                return;
            }
            if (i == this.e0 || i == this.f0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.e0) {
                    i2 = fqd.r;
                    i3 = i2 / 60;
                } else {
                    i2 = fqd.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final wod wodVar = (wod) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: iqd
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.e0;
                        int i18 = i;
                        wod wodVar2 = wodVar;
                        if (i18 == i17) {
                            fqd.r = i16;
                            wodVar2.c(oo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            fqd.s = i16;
                            wodVar2.c(oo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
                presentFragment(new a7b());
            } else if (i == this.liteModeRow) {
                presentFragment(new ol6());
            }
        }
    }

    public final /* synthetic */ int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(sfc sfcVar) {
        f0 f0Var;
        pn9 pn9Var = this.b;
        if (pn9Var == null || !pn9Var.K || (f0Var = this.a) == null) {
            return;
        }
        int i = this.sensitiveContentRow;
        boolean z = false;
        boolean z2 = i >= 0;
        if (sfcVar != null && sfcVar.sensitive_can_change) {
            z = true;
        }
        if (z2 == z) {
            f0Var.g(i);
        } else {
            O0(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(float f, int i) {
        ard ardVar;
        int i2;
        int i3;
        qo9 N;
        int i4 = this.p0;
        if (i4 != i) {
            this.p0 = i;
            wy0 wy0Var = new wy0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            pn9 pn9Var = this.b;
            if (pn9Var != null && (i3 = this.textSizeRow) >= 0 && (N = pn9Var.N(i3)) != null) {
                View view = N.a;
                if (view instanceof ard) {
                    ardVar = (ard) view;
                    if (z || ardVar == null) {
                        wy0Var.run();
                        if (ardVar != null) {
                            ardVar.b();
                        }
                    } else {
                        ardVar.a(f, wy0Var);
                    }
                    if (this.a != null || (i2 = this.o0) < 0) {
                    }
                    qo9 N2 = this.b.N(i2);
                    if (N2 != null) {
                        View view2 = N2.a;
                        if (view2 instanceof wqd) {
                            ((wqd) view2).d(oo6.M0(this.p0 == 1 ? 2131748106 : 2131748108, null), true);
                            return;
                        }
                    }
                    this.a.g(this.o0);
                    return;
                }
            }
            ardVar = null;
            if (z) {
            }
            wy0Var.run();
            if (ardVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean L0(int i, boolean z) {
        if (i == pwa.U0) {
            return false;
        }
        pwa.U0 = i;
        SharedPreferences.Editor edit = wp7.g1().edit();
        edit.putInt("bubbleRadius", pwa.U0);
        edit.commit();
        qo9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof ard) {
                ard ardVar = (ard) view;
                vf2[] cells = ardVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                ardVar.invalidate();
            }
        }
        qo9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof qqd) {
                qqd qqdVar = (qqd) view2;
                if (z) {
                    qqdVar.requestLayout();
                } else {
                    qqdVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != pwa.S0) {
            pwa.S0 = i;
            pwa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", pwa.S0);
                edit.commit();
                fqd.N();
                qo9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof ard) {
                        vf2[] cells = ((ard) view).a.getCells();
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
        aqd aqdVar;
        if (this.s == null) {
            return;
        }
        eqd B0 = fqd.B0();
        dqd i = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = an.S1() ? 18 : 16;
        eqd B02 = fqd.B0();
        if (pwa.S0 == i2 && pwa.U0 == 17 && B02.W && B02.c0 == fqd.n && (i == null || (aqdVar = i.y) == null || "d".equals(aqdVar.c))) {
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
        int size = fqd.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            eqd eqdVar = (eqd) fqd.F.get(i8);
            if (b == 0 || b == 3 || ((eqdVar.b != null || eqdVar.o()) && ((tL_theme = eqdVar.J) == null || tL_theme.document != null))) {
                if (eqdVar.b != null) {
                    arrayList2.add(eqdVar);
                } else {
                    arrayList.add(eqdVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new sea((byte) 17));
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
            boolean z2 = fqd.B0().a0 != 0;
            this.w = z2;
            uqd uqdVar = this.c;
            if (uqdVar != null) {
                uqdVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.R0;
                this.R0 = i11 + 1;
                this.y0 = i11;
            }
            int i12 = this.R0;
            this.R0 = i12 + 1;
            this.s0 = i12;
            eqd B0 = fqd.B0();
            dqd i13 = B0.i(false);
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
            if (pwa.n0) {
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
            sfc sfcVar = getMessagesController().k5;
            if (sfcVar != null && sfcVar.sensitive_can_change) {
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
            int i25 = fqd.o;
            if (i25 == 1) {
                this.a0 = i24;
                int i26 = i22 + 3;
                this.R0 = i26;
                this.b0 = i22 + 2;
                if (fqd.p) {
                    this.c0 = i26;
                    i24 = i22 + 5;
                    this.R0 = i24;
                    this.d0 = i22 + 4;
                    if (fqd.o != 0) {
                        this.k0 = i24;
                        this.R0 = i24 + 2;
                        this.w0 = i24 + 1;
                        boolean z3 = fqd.J.a0 != 0;
                        this.w = z3;
                        uqd uqdVar2 = this.c;
                        if (uqdVar2 != null) {
                            uqdVar2.setDrawDivider(z3);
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
                    if (fqd.o != 0) {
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
                if (fqd.o != 0) {
                }
            }
        }
        uqd uqdVar3 = this.c;
        if (uqdVar3 != null) {
            int width = this.b.getWidth();
            int i29 = uqdVar3.r3;
            org.telegram.ui.Cells.e eVar = uqdVar3.n3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (uqdVar3.m3 != (uqdVar3.q3 == 1 ? fqd.J : fqd.B0())) {
                    uqdVar3.J1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.T0) != (i3 = fqd.o) && i2 != -1) {
                int i30 = this.Z;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        zm9 zm9Var = (zm9) this.b.N(i32);
                        if (zm9Var != null) {
                            View view = zm9Var.a;
                            if (view instanceof ntd) {
                                ((ntd) view).setTypeChecked(i32 == fqd.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = fqd.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.T0;
                        if (i34 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, fqd.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, fqd.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.T0;
                        if (i35 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, fqd.p ? 4 : 5);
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
                            this.a.q(i31, fqd.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.U0;
                    boolean z5 = fqd.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, fqd.p ? 2 : 3);
                    }
                }
            } else if (z || this.T0 == -1) {
                f0Var.f();
            } else {
                int i38 = this.y0;
                if (i5 == -1) {
                    if (i38 != -1) {
                        f0Var.i(i38);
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
                        f0Var.g(i38);
                    }
                    int i392 = this.F0;
                    if (i6 != -1) {
                    }
                    int i402 = this.I;
                    if (i7 != -1) {
                    }
                } else {
                    if (i38 == -1) {
                        f0Var.s(i5);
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
            this.U0 = fqd.p;
            this.T0 = fqd.o;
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
        zm9 zm9Var;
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
                    int i = fqd.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, fqd.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.X = oo6.M0(2131749189, "GpsDisabledAlertText");
                    alertDialog$Builder.j(oo6.M0(2131751729, "ConnectingToProxyEnable"), new oqd(this, b));
                    alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    lk4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.S0) {
                    }
                    if (location2 == null) {
                    }
                    fqd.x = location2.getLatitude();
                    fqd.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(fqd.x, fqd.y);
                    fqd.v = calculateSunriseSunset[0];
                    fqd.t = calculateSunriseSunset[1];
                    fqd.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    fqd.u = calendar.get(5);
                    Utilities.e.b(new nqd(this, b2));
                    zm9Var = (zm9) this.b.N(this.d0);
                    if (zm9Var != null) {
                    }
                    if (fqd.p) {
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
                    lk4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.Z0);
                } catch (Exception e5) {
                    lk4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        fqd.x = location2.getLatitude();
        fqd.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(fqd.x, fqd.y);
        fqd.v = calculateSunriseSunset2[0];
        fqd.t = calculateSunriseSunset2[1];
        fqd.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        fqd.u = calendar2.get(5);
        Utilities.e.b(new nqd(this, b2));
        zm9Var = (zm9) this.b.N(this.d0);
        if (zm9Var != null) {
            View view = zm9Var.a;
            if (view instanceof ond) {
                ((ond) view).setText(F0());
            }
        }
        if (fqd.p || fqd.o != 1) {
            return;
        }
        fqd.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.X5));
        hashSet.add(Integer.valueOf(fqd.dd));
        hashSet.add(Integer.valueOf(fqd.xb));
        hashSet.add(Integer.valueOf(fqd.wb));
        hashSet.add(Integer.valueOf(fqd.vb));
        hashSet.add(Integer.valueOf(fqd.ub));
        hashSet.add(Integer.valueOf(fqd.Qc));
        hashSet.add(Integer.valueOf(fqd.na));
        hashSet.add(Integer.valueOf(fqd.nb));
        hashSet.add(Integer.valueOf(fqd.mb));
        hashSet.add(Integer.valueOf(fqd.qb));
        hashSet.add(Integer.valueOf(fqd.pb));
        hashSet.add(Integer.valueOf(fqd.ob));
        hashSet.add(Integer.valueOf(fqd.lb));
        hashSet.add(Integer.valueOf(fqd.Oc));
        hashSet.add(Integer.valueOf(fqd.la));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.Cj));
        hashSet.add(Integer.valueOf(fqd.Ej));
        hashSet.add(Integer.valueOf(fqd.vi));
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.C6));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !fqd.j1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        o3b o3bVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            o3bVar.setTitle(oo6.M0(2131752821, "BrowseThemes"));
            u3b E = this.simpleActionBar.E();
            qi9 qi9Var = new qi9(R.raw.sun, an.M(28.0f), an.M(28.0f), true, null);
            this.a1 = qi9Var;
            if (this.c1) {
                qi9Var.I(qi9Var.e[0] - 1);
            } else {
                qi9Var.I(0);
            }
            qi9 qi9Var2 = this.a1;
            qi9Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, qi9Var2, an.M(48.0f), null);
        } else if (b2 == 0) {
            o3bVar.setTitle(oo6.M0(2131752134, "ChatSettings"));
            v3b a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(oo6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, oo6.M0(2131744982, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, oo6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, oo6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, oo6.M0(2131743597, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new sw9(this, (byte) 24));
            }
        } else {
            o3bVar.setTitle(oo6.M0(2131753738, null));
        }
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pqd(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new vh6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((kh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, hyg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new m5a((Object) this, (Object) context, (byte) 14));
        if (b2 == 0) {
            kh3 kh3Var = new kh3();
            kh3Var.n(350L);
            kh3Var.o(c93.h);
            kh3Var.C = false;
            kh3Var.m = false;
            this.b.setItemAnimator(kh3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            an.i3(new nqd(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        df dfVar;
        int i4;
        int i5;
        if (i == q28.E4) {
            P0(null, true);
            return;
        }
        if (i == q28.I4 || i == q28.r4) {
            pn9 pn9Var = this.b;
            if (pn9Var != null) {
                pn9Var.n1();
            }
            N0();
            return;
        }
        if (i == q28.a6) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == q28.z4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.y0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == q28.x4) {
            O0(true);
            return;
        }
        if (i == q28.N2) {
            eqd eqdVar = (eqd) objArr[0];
            dqd dqdVar = (dqd) objArr[1];
            if (eqdVar == this.h && dqdVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().S2);
                sb.append("/addtheme/");
                sb.append((dqdVar != null ? dqdVar.r : eqdVar.J).slug);
                String sb2 = sb.toString();
                showDialog(new bwa(getParentActivity(), null, sb2, false, sb2, false, null));
                df dfVar2 = this.r;
                if (dfVar2 != null) {
                    dfVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.O2) {
            eqd eqdVar2 = (eqd) objArr[0];
            dqd dqdVar2 = (dqd) objArr[1];
            if (eqdVar2 == this.h && dqdVar2 == this.n && (dfVar = this.r) == null) {
                dfVar.dismiss();
                return;
            }
            return;
        }
        if (i == q28.B4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (eqd) objArr[0];
            this.n = (dqd) objArr[1];
            df dfVar3 = new df(3, null, getParentActivity());
            this.r = dfVar3;
            dfVar3.m0 = true;
            showDialog(dfVar3, new aq8(this, (byte) 12));
            return;
        }
        if (i != q28.C4) {
            if (i == q28.d5) {
                int i6 = this.x0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == q28.Z3 || i == q28.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        N0();
        if (this.f == 3) {
            boolean j1 = fqd.j1();
            boolean z = !j1;
            if (this.c1 != z) {
                this.c1 = z;
                qi9 qi9Var = this.a1;
                qi9Var.L(!j1 ? qi9Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.x0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof oi3) {
                        ((oi3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.b, 16, new Class[]{wod.class, cnd.class, mr5.class, u11.class, ntd.class, ard.class, qqd.class, tqd.class, b48.class, org.telegram.ui.Cells.f.class, vqd.class, ymd.class, aj8.class, hzb.class, oi3.class, ot.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        arrayList.add(new jrd(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.m8));
        int i = fqd.k6;
        arrayList.add(new jrd(this.b, 0, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.b, 0, new Class[]{ymd.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, i));
        int i2 = fqd.G6;
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i2));
        int i3 = fqd.H6;
        arrayList.add(new jrd(this.b, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(this.b, 0, new Class[]{tqd.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.a7));
        arrayList.add(new jrd(this.b, 0, new Class[]{tqd.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.b7));
        arrayList.add(new jrd(this.b, 0, new Class[]{b48.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(this.b, 0, new Class[]{b48.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Pc));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Fd));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Lb));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Hd));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Nb));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Jd));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ob));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ld));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Qb));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Yd));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.dc));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Zd));
        arrayList.add(new jrd(this.b, 0, new Class[]{ard.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Yb));
        int i4 = fqd.B6;
        arrayList.add(new jrd(this.b, 0, new Class[]{ot.class}, (Paint) null, (Drawable[]) null, (ird) null, i4));
        int i5 = fqd.C6;
        arrayList.add(new jrd(this.b, 0, new Class[]{ot.class}, (Paint) null, (Drawable[]) null, (ird) null, i5));
        arrayList.addAll(o5h.a(new k30(this, (byte) 21), i4, fqd.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        q28.e().b(this, q28.E4);
        q28.e().b(this, q28.I4);
        q28.e().b(this, q28.x4);
        q28.e().b(this, q28.z4);
        q28.e().b(this, q28.r4);
        q28.e().b(this, q28.B4);
        q28.e().b(this, q28.C4);
        q28.e().b(this, q28.d5);
        getNotificationCenter().b(this, q28.W3);
        getNotificationCenter().b(this, q28.Z3);
        getNotificationCenter().b(this, q28.N2);
        getNotificationCenter().b(this, q28.O2);
        getNotificationCenter().b(this, q28.a6);
        if (this.f == 0) {
            fqd.l1(this.currentAccount, true);
            fqd.C(true);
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
        q28.e().n(this, q28.E4);
        q28.e().n(this, q28.I4);
        q28.e().n(this, q28.x4);
        q28.e().n(this, q28.z4);
        q28.e().n(this, q28.r4);
        q28.e().n(this, q28.B4);
        q28.e().n(this, q28.C4);
        q28.e().n(this, q28.d5);
        getNotificationCenter().n(this, q28.W3);
        getNotificationCenter().n(this, q28.Z3);
        getNotificationCenter().n(this, q28.N2);
        getNotificationCenter().n(this, q28.O2);
        getNotificationCenter().n(this, q28.a6);
        fqd.v1();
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
            an.a3(getParentActivity(), this.classGuid);
            an.l3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
