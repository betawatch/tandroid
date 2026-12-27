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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements a38 {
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
    public final jq6 Y0;
    public int Z;
    public final jq6 Z0;
    public f0 a;
    public int a0;
    public qj9 a1;
    private int appIconSelectorRow;
    public oo9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public dsd c;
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
    public nrd h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public mrd n;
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
    public u4b s;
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
    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public nrd d;
        public mrd e;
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
            paint.setAlpha(e38.d4);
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
            accessibilityNodeInfo.setText(qo6.M0(2131751938, "ColorPickerMainColor"));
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
        this.p0 = pxa.B0 ? 1 : 0;
        byte b = 2;
        this.Y0 = new jq6(this, b);
        this.Z0 = new jq6(this, b);
        this.f = i;
        O0(true);
    }

    public static String F0() {
        int i = ord.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = ord.t;
        int i4 = i3 / 60;
        return qo6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final krd krdVar, final qhe qheVar, final Context context) {
        final kq7 w1 = kq7.w1(i);
        final String str = w1.r4.g3.f;
        String str2 = w1.r4.h3.f;
        final int f = w1.r4.W0.f();
        if (TextUtils.isEmpty(str) || !w1.r4.l.f) {
            qheVar.a(Boolean.TRUE);
            return;
        }
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout j = de9.j(context, 1);
        j.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        h.Q = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(80.0f);
        int i2 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i2, krdVar));
        msd M2 = qsd.M(i2);
        frameLayout.setBackground(I);
        qsd.j(frameLayout, I, M2, null, krdVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, tzg.e(50, 50, 17));
        j.addView(frameLayout, tzg.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = ord.d5;
        TextView b = c9h.b(context, 20.0f, i3, true, krdVar);
        b.setText(qo6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, tzg.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = c9h.b(context, 14.0f, i3, false, krdVar);
        b2.setText(an.X2(qo6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, tzg.t(-1, -2, 7, 24, 0, 24, 0));
        final z71 z71Var = new z71(krdVar, context, true);
        z71Var.i(qo6.M0(2131754298, null), false, true);
        z71Var.setOnClickListener(new View.OnClickListener() { // from class: srd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final z71 z71Var2 = z71.this;
                if (z71Var2.U) {
                    return;
                }
                z71Var2.setLoading(true);
                final kq7 kq7Var = w1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final krd krdVar2 = krdVar;
                final int i5 = f;
                final qhe qheVar2 = qheVar;
                final d01[] d01VarArr = r9;
                o3h.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new qhe() { // from class: trd
                    @Override // qhe
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final z71 z71Var3 = z71.this;
                        if (!booleanValue) {
                            z71Var3.setLoading(false);
                            return;
                        }
                        final kq7 kq7Var2 = kq7Var;
                        yfe e2 = kq7Var2.e2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final krd krdVar3 = krdVar2;
                        final int i7 = i5;
                        final qhe qheVar3 = qheVar2;
                        final d01[] d01VarArr2 = d01VarArr;
                        e2.a(str3, null, new qhe() { // from class: urd
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [nhe, vrd] */
                            @Override // qhe
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                z71 z71Var4 = z71.this;
                                if (l == null) {
                                    z71Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User b22 = kq7Var2.b2(l);
                                if (b22 == null) {
                                    z71Var4.setLoading(false);
                                    return;
                                }
                                e T = LaunchActivity.T();
                                if (T == null) {
                                    z71Var4.setLoading(false);
                                    return;
                                }
                                o6f b3 = o6f.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                final nz0 nz0Var = new nz0(context3, krdVar3);
                                final int i8 = i7;
                                final qhe qheVar4 = qheVar3;
                                ?? r6 = new nhe() { // from class: vrd
                                    @Override // nhe
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        nz0Var.m(false);
                                        qheVar4.a(Boolean.valueOf(booleanValue2));
                                        e T2 = LaunchActivity.T();
                                        if (!booleanValue2 || T2 == null) {
                                            return;
                                        }
                                        sw2.v(null, 2131754294, x51.b0(T2), R.raw.contact_check, 36);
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
                                z71Var4.setLoading(false);
                                d01VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(z71Var, tzg.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final d01[] d01VarArr = {h};
        h.D();
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131747892, "NewTheme");
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(qo6.M0(2131751626, "CreateTheme"), new xrd(this, (byte) 1));
        showDialog(dfVar);
    }

    public final void E0() {
        nrd B0 = ord.B0();
        presentFragment(new jud(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void G0(lpb lpbVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new pu9(this, lpbVar, (byte) 26), parentActivity);
    }

    public final void H0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.R) {
            SharedPreferences g1 = kq7.g1();
            boolean z = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            pxa.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof lod) {
                ((lod) view).setChecked(z2);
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
            yk8 yk8Var = new yk8();
            yk8Var.L = this;
            presentFragment(yk8Var);
            return;
        }
        if (i == this.K) {
            SharedPreferences g12 = kq7.g1();
            boolean z3 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof lod) {
                ((lod) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.I) {
            pxa.m0 = !pxa.m0;
            SharedPreferences.Editor edit3 = kq7.g1().edit();
            edit3.putBoolean("raise_to_speak", pxa.m0);
            edit3.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.m0);
                return;
            }
            return;
        }
        if (i == this.J) {
            pxa.o0 = !pxa.o0;
            SharedPreferences.Editor edit4 = kq7.g1().edit();
            edit4.putBoolean("next_media_on_tap", pxa.o0);
            edit4.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.o0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            pxa.n0 = !pxa.n0;
            SharedPreferences.Editor edit5 = kq7.g1().edit();
            edit5.putBoolean("raise_to_listen", pxa.n0);
            edit5.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.n0);
            }
            if (!pxa.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof lod) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((lod) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            pxa.z0 = !pxa.z0;
            SharedPreferences.Editor edit6 = kq7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", pxa.z0);
            edit6.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.z0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            pxa.A0 = !pxa.A0;
            SharedPreferences.Editor edit7 = kq7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", pxa.A0);
            edit7.apply();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.A0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.O) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout j = de9.j(context, 1);
                CharSequence[] charSequenceArr = {qo6.M0(2131751289, "DistanceUnitsAutomatic"), qo6.M0(2131751288, "DistanceUnitsKilometers"), qo6.M0(2131751287, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    yj9 yj9Var = new yj9(getParentActivity(), null);
                    float f3 = f2;
                    yj9Var.setPadding(an.M(f2), 0, an.M(f3), 0);
                    yj9Var.a(ord.v0(null, ord.a7, false), ord.v0(null, ord.y5, false));
                    yj9Var.b(charSequenceArr[i5], i5 == pxa.o1);
                    int i6 = ord.c6;
                    e4a d0 = ord.d0(ord.v0(null, i6, false), 2, -1);
                    msd M = qsd.M(i6);
                    yj9Var.setBackground(d0);
                    qsd.j(yj9Var, d0, null, M, null);
                    j.addView(yj9Var);
                    yj9Var.setOnClickListener(new View.OnClickListener(this) { // from class: prd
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
                                    pxa.o1 = i7;
                                    SharedPreferences.Editor edit8 = kq7.g1().edit();
                                    edit8.putInt("distanceSystemType", pxa.o1);
                                    edit8.apply();
                                    qo6.g0 = null;
                                    themeActivity.W0 = true;
                                    pp9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    pxa.k0 = i7;
                                    SharedPreferences.Editor edit9 = kq7.g1().edit();
                                    edit9.putInt("searchEngineType", pxa.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    pp9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder.a.V = qo6.M0(2131751286, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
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
                LinearLayout j2 = de9.j(context, 1);
                ArrayList b4 = zda.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((zda) b4.get(i7)).a;
                    yj9 yj9Var2 = new yj9(getParentActivity(), null);
                    yj9Var2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                    yj9Var2.a(ord.v0(null, ord.a7, false), ord.v0(null, ord.y5, false));
                    yj9Var2.b(charSequenceArr2[i7], i7 == pxa.k0);
                    int i8 = ord.c6;
                    e4a d02 = ord.d0(ord.v0(null, i8, false), 2, -1);
                    msd M2 = qsd.M(i8);
                    yj9Var2.setBackground(d02);
                    qsd.j(yj9Var2, d02, null, M2, null);
                    j2.addView(yj9Var2);
                    yj9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: prd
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
                                    pxa.o1 = i72;
                                    SharedPreferences.Editor edit8 = kq7.g1().edit();
                                    edit8.putInt("distanceSystemType", pxa.o1);
                                    edit8.apply();
                                    qo6.g0 = null;
                                    themeActivity.W0 = true;
                                    pp9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    pxa.k0 = i72;
                                    SharedPreferences.Editor edit9 = kq7.g1().edit();
                                    edit9.putInt("searchEngineType", pxa.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    pp9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder2.a.V = qo6.M0(2131745361, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(qo6.M0(2131752532, "Cancel"), null);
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
                LinearLayout j3 = de9.j(context, 1);
                yj9 yj9Var3 = new yj9(getParentActivity(), null);
                yj9Var3.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                int i9 = ord.a7;
                int v0 = ord.v0(null, i9, false);
                int i10 = ord.y5;
                yj9Var3.a(v0, ord.v0(null, i10, false));
                yj9Var3.b(qo6.M0(2131748072, null), !pxa.p0);
                int i11 = ord.c6;
                e4a d03 = ord.d0(ord.v0(null, i11, false), 2, -1);
                msd M3 = qsd.M(i11);
                yj9Var3.setBackground(d03);
                qsd.j(yj9Var3, d03, null, M3, null);
                j3.addView(yj9Var3);
                yj9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: qrd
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
                                pxa.p0 = false;
                                pxa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                pp9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                o3h.c(R.raw.permission_request_microphone, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pu9(themeActivity, atomicReference4, (byte) 25));
                                pxa.p0 = true;
                                pxa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                pp9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                yj9 yj9Var4 = new yj9(getParentActivity(), null);
                yj9Var4.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
                yj9Var4.a(ord.v0(null, i9, false), ord.v0(null, i10, false));
                String M0 = qo6.M0(2131748069, null);
                String M02 = qo6.M0(2131748070, null);
                boolean z5 = pxa.p0;
                yj9Var4.a.setText(M0);
                TextView textView = yj9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                yj9Var4.c.a(z5, false);
                e4a d04 = ord.d0(ord.v0(null, i11, false), 2, -1);
                msd M4 = qsd.M(i11);
                yj9Var4.setBackground(d04);
                qsd.j(yj9Var4, d04, null, M4, null);
                j3.addView(yj9Var4);
                yj9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: qrd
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
                                pxa.p0 = false;
                                pxa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                pp9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                o3h.c(R.raw.permission_request_microphone, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pu9(themeActivity, atomicReference4, (byte) 25));
                                pxa.p0 = true;
                                pxa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                pp9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.V = qo6.M0(2131748073, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(qo6.M0(2131752532, "Cancel"), null);
                df dfVar3 = alertDialog$Builder3.a;
                atomicReference3.set(dfVar3);
                showDialog(dfVar3);
                return;
            }
            return;
        }
        if (i == this.H) {
            pxa.s0 = !pxa.s0;
            SharedPreferences.Editor edit8 = kq7.g1().edit();
            edit8.putBoolean("direct_share", pxa.s0);
            edit8.apply();
            y2b.o(org.telegram.messenger.a.b);
            q57.e0(mfe.w0).p();
            if (view instanceof lod) {
                ((lod) view).setChecked(pxa.s0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().n5()) {
                getMessagesController().Z4(false);
                if (view instanceof lod) {
                    ((lod) view).setChecked(getMessagesController().n5());
                    return;
                }
                return;
            }
            lpb lpbVar = new lpb(this, view, (byte) 27);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.V = qo6.M0(2131751736, null);
            alertDialog$Builder4.a.X = qo6.M0(2131751737, null);
            alertDialog$Builder4.j(qo6.M0(2131751740, null), new m6a((Object) this, (Object) lpbVar, (byte) 13));
            alertDialog$Builder4.g(qo6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.T) {
            if (i == this.U) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.V = qo6.M0(2131744818, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{qo6.M0(2131751523, "Default"), qo6.M0(2131744814, "SortFirstName"), qo6.M0(2131744813, "SortLastName")}, new e14(this, i, b3));
                    alertDialog$Builder5.g(qo6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!qo6.a0 || f > an.M(76.0f)) && (qo6.a0 || f < view.getMeasuredWidth() - an.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                p48 p48Var = (p48) view;
                if (ord.o == 0) {
                    ord.o = 2;
                    p48Var.setChecked(true);
                } else {
                    ord.o = 0;
                    p48Var.setChecked(false);
                }
                ord.v1();
                ord.B(true);
                boolean z6 = ord.o != 0;
                String A0 = z6 ? ord.A0() : qo6.M0(2131753737, "AutoNightThemeOff");
                if (z6) {
                    int i12 = ord.o;
                    A0 = qz6.n(i12 == 1 ? qo6.M0(2131753741, "AutoNightScheduled") : i12 == 3 ? qo6.M0(2131753740, "AutoNightSystemDefault") : qo6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                }
                p48Var.b(qo6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!qo6.a0 || f > an.M(76.0f)) && (qo6.a0 || f < view.getMeasuredWidth() - an.M(76.0f))) {
                    presentFragment(new q4f(null));
                    return;
                }
                p48 p48Var2 = (p48) view;
                kq7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.w5;
                if (tL_webBrowserSettings != null) {
                    messagesController.Q5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                p48Var2.setChecked(getMessagesController().W2());
                return;
            }
            if (i == this.V) {
                if (ord.o != 0) {
                    ord.o = 0;
                    O0(true);
                    ord.B(false);
                    return;
                }
                return;
            }
            if (i == this.W) {
                if (ord.o != 1) {
                    ord.o = 1;
                    if (ord.p) {
                        P0(null, true);
                    }
                    O0(true);
                    ord.B(false);
                    return;
                }
                return;
            }
            if (i == this.X) {
                if (ord.o != 2) {
                    ord.o = 2;
                    O0(true);
                    ord.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                if (ord.o != 3) {
                    ord.o = 3;
                    O0(true);
                    ord.B(false);
                    return;
                }
                return;
            }
            if (i == this.b0) {
                boolean z7 = !ord.p;
                ord.p = z7;
                ((lod) view).setChecked(z7);
                O0(true);
                if (ord.p) {
                    P0(null, true);
                }
                ord.B(false);
                return;
            }
            if (i == this.e0 || i == this.f0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.e0) {
                    i2 = ord.r;
                    i3 = i2 / 60;
                } else {
                    i2 = ord.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final fqd fqdVar = (fqd) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: rrd
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.e0;
                        int i18 = i;
                        fqd fqdVar2 = fqdVar;
                        if (i18 == i17) {
                            ord.r = i16;
                            fqdVar2.c(qo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            ord.s = i16;
                            fqdVar2.c(qo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
                presentFragment(new z7b());
            } else if (i == this.liteModeRow) {
                presentFragment(new ql6());
            }
        }
    }

    public final /* synthetic */ int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(ahc ahcVar) {
        f0 f0Var;
        oo9 oo9Var = this.b;
        if (oo9Var == null || !oo9Var.K || (f0Var = this.a) == null) {
            return;
        }
        int i = this.sensitiveContentRow;
        boolean z = false;
        boolean z2 = i >= 0;
        if (ahcVar != null && ahcVar.sensitive_can_change) {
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
        jsd jsdVar;
        int i2;
        int i3;
        pp9 N;
        int i4 = this.p0;
        if (i4 != i) {
            this.p0 = i;
            wy0 wy0Var = new wy0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            oo9 oo9Var = this.b;
            if (oo9Var != null && (i3 = this.textSizeRow) >= 0 && (N = oo9Var.N(i3)) != null) {
                View view = N.a;
                if (view instanceof jsd) {
                    jsdVar = (jsd) view;
                    if (z || jsdVar == null) {
                        wy0Var.run();
                        if (jsdVar != null) {
                            jsdVar.b();
                        }
                    } else {
                        jsdVar.a(f, wy0Var);
                    }
                    if (this.a != null || (i2 = this.o0) < 0) {
                    }
                    pp9 N2 = this.b.N(i2);
                    if (N2 != null) {
                        View view2 = N2.a;
                        if (view2 instanceof fsd) {
                            ((fsd) view2).d(qo6.M0(this.p0 == 1 ? 2131748106 : 2131748108, null), true);
                            return;
                        }
                    }
                    this.a.g(this.o0);
                    return;
                }
            }
            jsdVar = null;
            if (z) {
            }
            wy0Var.run();
            if (jsdVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean L0(int i, boolean z) {
        if (i == pxa.U0) {
            return false;
        }
        pxa.U0 = i;
        SharedPreferences.Editor edit = kq7.g1().edit();
        edit.putInt("bubbleRadius", pxa.U0);
        edit.commit();
        pp9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof jsd) {
                jsd jsdVar = (jsd) view;
                wf2[] cells = jsdVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                jsdVar.invalidate();
            }
        }
        pp9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof zrd) {
                zrd zrdVar = (zrd) view2;
                if (z) {
                    zrdVar.requestLayout();
                } else {
                    zrdVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != pxa.S0) {
            pxa.S0 = i;
            pxa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", pxa.S0);
                edit.commit();
                ord.N();
                pp9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof jsd) {
                        wf2[] cells = ((jsd) view).a.getCells();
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
        jrd jrdVar;
        if (this.s == null) {
            return;
        }
        nrd B0 = ord.B0();
        mrd i = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = an.S1() ? 18 : 16;
        nrd B02 = ord.B0();
        if (pxa.S0 == i2 && pxa.U0 == 17 && B02.W && B02.c0 == ord.n && (i == null || (jrdVar = i.y) == null || "d".equals(jrdVar.c))) {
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
        int size = ord.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            nrd nrdVar = (nrd) ord.F.get(i8);
            if (b == 0 || b == 3 || ((nrdVar.b != null || nrdVar.o()) && ((tL_theme = nrdVar.J) == null || tL_theme.document != null))) {
                if (nrdVar.b != null) {
                    arrayList2.add(nrdVar);
                } else {
                    arrayList.add(nrdVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new rfa((byte) 17));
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
            boolean z2 = ord.B0().a0 != 0;
            this.w = z2;
            dsd dsdVar = this.c;
            if (dsdVar != null) {
                dsdVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.R0;
                this.R0 = i11 + 1;
                this.y0 = i11;
            }
            int i12 = this.R0;
            this.R0 = i12 + 1;
            this.s0 = i12;
            nrd B0 = ord.B0();
            mrd i13 = B0.i(false);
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
            if (pxa.n0) {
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
            ahc ahcVar = getMessagesController().k5;
            if (ahcVar != null && ahcVar.sensitive_can_change) {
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
            int i25 = ord.o;
            if (i25 == 1) {
                this.a0 = i24;
                int i26 = i22 + 3;
                this.R0 = i26;
                this.b0 = i22 + 2;
                if (ord.p) {
                    this.c0 = i26;
                    i24 = i22 + 5;
                    this.R0 = i24;
                    this.d0 = i22 + 4;
                    if (ord.o != 0) {
                        this.k0 = i24;
                        this.R0 = i24 + 2;
                        this.w0 = i24 + 1;
                        boolean z3 = ord.J.a0 != 0;
                        this.w = z3;
                        dsd dsdVar2 = this.c;
                        if (dsdVar2 != null) {
                            dsdVar2.setDrawDivider(z3);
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
                    if (ord.o != 0) {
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
                if (ord.o != 0) {
                }
            }
        }
        dsd dsdVar3 = this.c;
        if (dsdVar3 != null) {
            int width = this.b.getWidth();
            int i29 = dsdVar3.r3;
            org.telegram.ui.Cells.e eVar = dsdVar3.n3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (dsdVar3.m3 != (dsdVar3.q3 == 1 ? ord.J : ord.B0())) {
                    dsdVar3.J1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.T0) != (i3 = ord.o) && i2 != -1) {
                int i30 = this.Z;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        yn9 yn9Var = (yn9) this.b.N(i32);
                        if (yn9Var != null) {
                            View view = yn9Var.a;
                            if (view instanceof xud) {
                                ((xud) view).setTypeChecked(i32 == ord.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = ord.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.T0;
                        if (i34 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, ord.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, ord.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.T0;
                        if (i35 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, ord.p ? 4 : 5);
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
                            this.a.q(i31, ord.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.U0;
                    boolean z5 = ord.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, ord.p ? 2 : 3);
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
            this.U0 = ord.p;
            this.T0 = ord.o;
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
        yn9 yn9Var;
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
                    int i = ord.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, ord.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.X = qo6.M0(2131749189, "GpsDisabledAlertText");
                    alertDialog$Builder.j(qo6.M0(2131751729, "ConnectingToProxyEnable"), new xrd(this, b));
                    alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    mk4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.S0) {
                    }
                    if (location2 == null) {
                    }
                    ord.x = location2.getLatitude();
                    ord.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(ord.x, ord.y);
                    ord.v = calculateSunriseSunset[0];
                    ord.t = calculateSunriseSunset[1];
                    ord.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    ord.u = calendar.get(5);
                    Utilities.e.b(new wrd(this, b2));
                    yn9Var = (yn9) this.b.N(this.d0);
                    if (yn9Var != null) {
                    }
                    if (ord.p) {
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
                    mk4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.Z0);
                } catch (Exception e5) {
                    mk4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        ord.x = location2.getLatitude();
        ord.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(ord.x, ord.y);
        ord.v = calculateSunriseSunset2[0];
        ord.t = calculateSunriseSunset2[1];
        ord.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        ord.u = calendar2.get(5);
        Utilities.e.b(new wrd(this, b2));
        yn9Var = (yn9) this.b.N(this.d0);
        if (yn9Var != null) {
            View view = yn9Var.a;
            if (view instanceof xod) {
                ((xod) view).setText(F0());
            }
        }
        if (ord.p || ord.o != 1) {
            return;
        }
        ord.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.dd));
        hashSet.add(Integer.valueOf(ord.xb));
        hashSet.add(Integer.valueOf(ord.wb));
        hashSet.add(Integer.valueOf(ord.vb));
        hashSet.add(Integer.valueOf(ord.ub));
        hashSet.add(Integer.valueOf(ord.Qc));
        hashSet.add(Integer.valueOf(ord.na));
        hashSet.add(Integer.valueOf(ord.nb));
        hashSet.add(Integer.valueOf(ord.mb));
        hashSet.add(Integer.valueOf(ord.qb));
        hashSet.add(Integer.valueOf(ord.pb));
        hashSet.add(Integer.valueOf(ord.ob));
        hashSet.add(Integer.valueOf(ord.lb));
        hashSet.add(Integer.valueOf(ord.Oc));
        hashSet.add(Integer.valueOf(ord.la));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.Cj));
        hashSet.add(Integer.valueOf(ord.Ej));
        hashSet.add(Integer.valueOf(ord.vi));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !ord.j1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        n4b n4bVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            n4bVar.setTitle(qo6.M0(2131752821, "BrowseThemes"));
            t4b E = this.simpleActionBar.E();
            qj9 qj9Var = new qj9(R.raw.sun, an.M(28.0f), an.M(28.0f), true, null);
            this.a1 = qj9Var;
            if (this.c1) {
                qj9Var.I(qj9Var.e[0] - 1);
            } else {
                qj9Var.I(0);
            }
            qj9 qj9Var2 = this.a1;
            qj9Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, qj9Var2, an.M(48.0f), null);
        } else if (b2 == 0) {
            n4bVar.setTitle(qo6.M0(2131752134, "ChatSettings"));
            u4b a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(qo6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, qo6.M0(2131744982, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, qo6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, qo6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, qo6.M0(2131743597, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new rx9(this, (byte) 24));
            }
        } else {
            n4bVar.setTitle(qo6.M0(2131753738, null));
        }
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yrd(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new xh6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((lh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, tzg.c(-1.0f, -1));
        this.b.setOnItemClickListener(new m6a((Object) this, (Object) context, (byte) 14));
        if (b2 == 0) {
            lh3 lh3Var = new lh3();
            lh3Var.n(350L);
            lh3Var.o(d93.h);
            lh3Var.C = false;
            lh3Var.m = false;
            this.b.setItemAnimator(lh3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            an.i3(new wrd(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        df dfVar;
        int i4;
        int i5;
        if (i == e38.E4) {
            P0(null, true);
            return;
        }
        if (i == e38.I4 || i == e38.r4) {
            oo9 oo9Var = this.b;
            if (oo9Var != null) {
                oo9Var.n1();
            }
            N0();
            return;
        }
        if (i == e38.a6) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == e38.z4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.y0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == e38.x4) {
            O0(true);
            return;
        }
        if (i == e38.N2) {
            nrd nrdVar = (nrd) objArr[0];
            mrd mrdVar = (mrd) objArr[1];
            if (nrdVar == this.h && mrdVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().S2);
                sb.append("/addtheme/");
                sb.append((mrdVar != null ? mrdVar.r : nrdVar.J).slug);
                String sb2 = sb.toString();
                showDialog(new bxa(getParentActivity(), null, sb2, false, sb2, false, null));
                df dfVar2 = this.r;
                if (dfVar2 != null) {
                    dfVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == e38.O2) {
            nrd nrdVar2 = (nrd) objArr[0];
            mrd mrdVar2 = (mrd) objArr[1];
            if (nrdVar2 == this.h && mrdVar2 == this.n && (dfVar = this.r) == null) {
                dfVar.dismiss();
                return;
            }
            return;
        }
        if (i == e38.B4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (nrd) objArr[0];
            this.n = (mrd) objArr[1];
            df dfVar3 = new df(3, null, getParentActivity());
            this.r = dfVar3;
            dfVar3.m0 = true;
            showDialog(dfVar3, new ar8(this, (byte) 12));
            return;
        }
        if (i != e38.C4) {
            if (i == e38.d5) {
                int i6 = this.x0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == e38.Z3 || i == e38.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        N0();
        if (this.f == 3) {
            boolean j1 = ord.j1();
            boolean z = !j1;
            if (this.c1 != z) {
                this.c1 = z;
                qj9 qj9Var = this.a1;
                qj9Var.L(!j1 ? qj9Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.x0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof pi3) {
                        ((pi3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.b, 16, new Class[]{fqd.class, lod.class, or5.class, v11.class, xud.class, jsd.class, zrd.class, csd.class, p48.class, org.telegram.ui.Cells.f.class, esd.class, hod.class, ck8.class, o0c.class, pi3.class, ot.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        int i = ord.k6;
        arrayList.add(new ssd(this.b, 0, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.b, 0, new Class[]{hod.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.G6;
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        int i3 = ord.H6;
        arrayList.add(new ssd(this.b, 0, new Class[]{lod.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.b, 0, new Class[]{csd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.a7));
        arrayList.add(new ssd(this.b, 0, new Class[]{csd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.b7));
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.b, 0, new Class[]{p48.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Pc));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Fd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Lb));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Nb));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Jd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ob));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ld));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qb));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Yd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.dc));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Zd));
        arrayList.add(new ssd(this.b, 0, new Class[]{jsd.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Yb));
        int i4 = ord.B6;
        arrayList.add(new ssd(this.b, 0, new Class[]{ot.class}, (Paint) null, (Drawable[]) null, (rsd) null, i4));
        int i5 = ord.C6;
        arrayList.add(new ssd(this.b, 0, new Class[]{ot.class}, (Paint) null, (Drawable[]) null, (rsd) null, i5));
        arrayList.addAll(c7h.a(new k30(this, (byte) 21), i4, ord.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e38.e().b(this, e38.E4);
        e38.e().b(this, e38.I4);
        e38.e().b(this, e38.x4);
        e38.e().b(this, e38.z4);
        e38.e().b(this, e38.r4);
        e38.e().b(this, e38.B4);
        e38.e().b(this, e38.C4);
        e38.e().b(this, e38.d5);
        getNotificationCenter().b(this, e38.W3);
        getNotificationCenter().b(this, e38.Z3);
        getNotificationCenter().b(this, e38.N2);
        getNotificationCenter().b(this, e38.O2);
        getNotificationCenter().b(this, e38.a6);
        if (this.f == 0) {
            ord.l1(this.currentAccount, true);
            ord.C(true);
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
        e38.e().n(this, e38.E4);
        e38.e().n(this, e38.I4);
        e38.e().n(this, e38.x4);
        e38.e().n(this, e38.z4);
        e38.e().n(this, e38.r4);
        e38.e().n(this, e38.B4);
        e38.e().n(this, e38.C4);
        e38.e().n(this, e38.d5);
        getNotificationCenter().n(this, e38.W3);
        getNotificationCenter().n(this, e38.Z3);
        getNotificationCenter().n(this, e38.N2);
        getNotificationCenter().n(this, e38.O2);
        getNotificationCenter().n(this, e38.a6);
        ord.v1();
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
