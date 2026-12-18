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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements r18 {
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
    public final hp6 Y0;
    public int Z;
    public final hp6 Z0;
    public f0 a;
    public int a0;
    public bi9 a1;
    private int appIconSelectorRow;
    public bn9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public z6c c;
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
    public i6c h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public h6c n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public ee r;
    public int r0;
    private int raiseToListenRow;
    public g3b s;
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
    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public i6c d;
        public h6c e;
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
            float M = cm.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cm.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(v18.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (cm.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, cm.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (cm.M(7.0f) * this.c), measuredHeight, cm.M(2.0f), paint);
                canvas.drawCircle((cm.M(7.0f) * this.c) + measuredWidth, measuredHeight, cm.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * cm.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(on6.M0(2131751974, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(62.0f), TLObject.FLAG_30));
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
        this.p0 = hwa.C0 ? 1 : hwa.D0 ? 2 : 0;
        byte b = 2;
        this.Y0 = new hp6(this, b);
        this.Z0 = new hp6(this, b);
        this.f = i;
        O0(true);
    }

    public static String F0() {
        int i = j6c.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = j6c.t;
        int i4 = i3 / 60;
        return on6.a0("AutoNightUpdateLocationInfo", null, 2131753766, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final f6c f6cVar, final yvc yvcVar, final Context context) {
        final ep7 s1 = ep7.s1(i);
        final String str = s1.q4.Z2.f;
        String str2 = s1.q4.a3.f;
        final int f = s1.q4.P0.f();
        if (TextUtils.isEmpty(str) || !s1.q4.l.f) {
            yvcVar.a(Boolean.TRUE);
            return;
        }
        jz0 i2 = le9.i(1, f6cVar, context, false);
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        k.setClipChildren(false);
        k.setClipToPadding(false);
        i2.Q = k;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cm.M(80.0f);
        int i3 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i3, f6cVar));
        i7c M2 = m7c.M(i3);
        frameLayout.setBackground(H);
        m7c.j(frameLayout, H, M2, null, f6cVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, zdf.e(50, 50, 17));
        k.addView(frameLayout, zdf.t(80, 80, 1, 0, 20, 0, 8));
        int i4 = j6c.d5;
        TextView b = ymf.b(context, 20.0f, i4, true, f6cVar);
        b.setText(on6.M0(2131754292, null));
        b.setGravity(17);
        k.addView(b, zdf.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = ymf.b(context, 14.0f, i4, false, f6cVar);
        b2.setText(cm.V2(on6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        k.addView(b2, zdf.t(-1, -2, 7, 24, 0, 24, 0));
        final f71 f71Var = new f71(f6cVar, context, true);
        f71Var.i(on6.M0(2131754298, null), false, true);
        f71Var.setOnClickListener(new View.OnClickListener() { // from class: n6c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final f71 f71Var2 = f71.this;
                if (f71Var2.U) {
                    return;
                }
                f71Var2.setLoading(true);
                final ep7 ep7Var = s1;
                final String str3 = str;
                final int i5 = i;
                final Context context2 = context;
                final f6c f6cVar2 = f6cVar;
                final int i6 = f;
                final yvc yvcVar2 = yvcVar;
                final jz0[] jz0VarArr = r9;
                uhf.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new yvc() { // from class: o6c
                    @Override // yvc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final f71 f71Var3 = f71.this;
                        if (!booleanValue) {
                            f71Var3.setLoading(false);
                            return;
                        }
                        final ep7 ep7Var2 = ep7Var;
                        luc a2 = ep7Var2.a2();
                        final int i7 = i5;
                        final Context context3 = context2;
                        final f6c f6cVar3 = f6cVar2;
                        final int i8 = i6;
                        final yvc yvcVar3 = yvcVar2;
                        final jz0[] jz0VarArr2 = jz0VarArr;
                        a2.a(str3, null, new yvc() { // from class: p6c
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [q6c, vvc] */
                            @Override // yvc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                f71 f71Var4 = f71.this;
                                if (l == null) {
                                    f71Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User X1 = ep7Var2.X1(l);
                                if (X1 == null) {
                                    f71Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    f71Var4.setLoading(false);
                                    return;
                                }
                                tkd b3 = tkd.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final ty0 ty0Var = new ty0(context3, f6cVar3);
                                final int i9 = i8;
                                final yvc yvcVar4 = yvcVar3;
                                ?? r6 = new vvc() { // from class: q6c
                                    @Override // vvc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i9) : ((Boolean) obj3).booleanValue();
                                        ty0Var.m(false);
                                        yvcVar4.a(Boolean.valueOf(booleanValue2));
                                        e S2 = LaunchActivity.S();
                                        if (!booleanValue2 || S2 == null) {
                                            return;
                                        }
                                        xv2.v(null, 2131754294, d51.b0(S2), R.raw.contact_check, 36);
                                    }
                                };
                                ty0Var.P0 = r6;
                                ly0 ly0Var = ty0Var.H;
                                if (ly0Var != 0) {
                                    ly0Var.setOnVerifiedAge(r6);
                                }
                                ty0Var.B(true);
                                ty0Var.F0 = false;
                                ty0Var.p0 = S.getParentActivity();
                                ty0Var.x(S, b3);
                                ty0Var.show();
                                f71Var4.setLoading(false);
                                jz0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        k.addView(f71Var, zdf.t(-1, 48, 7, 2, 29, 2, 14));
        i2.show();
        final jz0[] jz0VarArr = {i2};
        i2.D();
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131747933, "NewTheme");
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131751670, "CreateNewThemeAlert");
        alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
        alertDialog$Builder.j(on6.M0(2131751662, "CreateTheme"), new s6c(this, (byte) 1));
        showDialog(eeVar);
    }

    public final void E0() {
        i6c A0 = j6c.A0();
        presentFragment(new f9c(A0, false, 1, A0.i(false).a >= 100, this.f == 1));
    }

    public final void G0(hob hobVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new tv9(this, hobVar, (byte) 21), parentActivity);
    }

    public final void H0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.R) {
            SharedPreferences e1 = ep7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            hwa.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(z2);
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
            qj8 qj8Var = new qj8();
            qj8Var.L = this;
            presentFragment(qj8Var);
            return;
        }
        if (i == this.K) {
            SharedPreferences e12 = ep7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.I) {
            hwa.n0 = !hwa.n0;
            SharedPreferences.Editor edit3 = ep7.e1().edit();
            edit3.putBoolean("raise_to_speak", hwa.n0);
            edit3.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.n0);
                return;
            }
            return;
        }
        if (i == this.J) {
            hwa.p0 = !hwa.p0;
            SharedPreferences.Editor edit4 = ep7.e1().edit();
            edit4.putBoolean("next_media_on_tap", hwa.p0);
            edit4.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.p0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            hwa.o0 = !hwa.o0;
            SharedPreferences.Editor edit5 = ep7.e1().edit();
            edit5.putBoolean("raise_to_listen", hwa.o0);
            edit5.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.o0);
            }
            if (!hwa.o0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof f3c) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((f3c) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            hwa.A0 = !hwa.A0;
            SharedPreferences.Editor edit6 = ep7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", hwa.A0);
            edit6.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.A0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            hwa.B0 = !hwa.B0;
            SharedPreferences.Editor edit7 = ep7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", hwa.B0);
            edit7.apply();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.B0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.O) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout k = le9.k(context, 1);
                CharSequence[] charSequenceArr = {on6.M0(2131751325, "DistanceUnitsAutomatic"), on6.M0(2131751324, "DistanceUnitsKilometers"), on6.M0(2131751323, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    ji9 ji9Var = new ji9(getParentActivity(), null);
                    float f3 = f2;
                    ji9Var.setPadding(cm.M(f2), 0, cm.M(f3), 0);
                    ji9Var.a(j6c.v0(null, j6c.a7, false), j6c.v0(null, j6c.y5, false));
                    ji9Var.b(charSequenceArr[i5], i5 == hwa.o1);
                    int i6 = j6c.c6;
                    w2a c0 = j6c.c0(j6c.v0(null, i6, false), 2, -1);
                    i7c M = m7c.M(i6);
                    ji9Var.setBackground(c0);
                    m7c.j(ji9Var, c0, null, M, null);
                    k.addView(ji9Var);
                    ji9Var.setOnClickListener(new View.OnClickListener(this) { // from class: k6c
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
                                    hwa.o1 = i7;
                                    SharedPreferences.Editor edit8 = ep7.e1().edit();
                                    edit8.putInt("distanceSystemType", hwa.o1);
                                    edit8.apply();
                                    on6.g0 = null;
                                    themeActivity.W0 = true;
                                    co9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    hwa.l0 = i7;
                                    SharedPreferences.Editor edit9 = ep7.e1().edit();
                                    edit9.putInt("searchEngineType", hwa.l0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    co9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder.a.V = on6.M0(2131751322, "DistanceUnitsTitle");
                alertDialog$Builder.n(k);
                alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                ee eeVar = alertDialog$Builder.a;
                atomicReference.set(eeVar);
                showDialog(eeVar);
                return;
            }
            return;
        }
        if (i == this.P) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout k2 = le9.k(context, 1);
                ArrayList b4 = sca.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((sca) b4.get(i7)).a;
                    ji9 ji9Var2 = new ji9(getParentActivity(), null);
                    ji9Var2.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                    ji9Var2.a(j6c.v0(null, j6c.a7, false), j6c.v0(null, j6c.y5, false));
                    ji9Var2.b(charSequenceArr2[i7], i7 == hwa.l0);
                    int i8 = j6c.c6;
                    w2a c02 = j6c.c0(j6c.v0(null, i8, false), 2, -1);
                    i7c M2 = m7c.M(i8);
                    ji9Var2.setBackground(c02);
                    m7c.j(ji9Var2, c02, null, M2, null);
                    k2.addView(ji9Var2);
                    ji9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: k6c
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
                                    hwa.o1 = i72;
                                    SharedPreferences.Editor edit8 = ep7.e1().edit();
                                    edit8.putInt("distanceSystemType", hwa.o1);
                                    edit8.apply();
                                    on6.g0 = null;
                                    themeActivity.W0 = true;
                                    co9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    hwa.l0 = i72;
                                    SharedPreferences.Editor edit9 = ep7.e1().edit();
                                    edit9.putInt("searchEngineType", hwa.l0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    co9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder2.a.V = on6.M0(2131745403, null);
                alertDialog$Builder2.n(k2);
                alertDialog$Builder2.g(on6.M0(2131752564, "Cancel"), null);
                ee eeVar2 = alertDialog$Builder2.a;
                atomicReference2.set(eeVar2);
                showDialog(eeVar2);
                return;
            }
            return;
        }
        if (i == this.Q) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout k3 = le9.k(context, 1);
                ji9 ji9Var3 = new ji9(getParentActivity(), null);
                ji9Var3.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                int i9 = j6c.a7;
                int v0 = j6c.v0(null, i9, false);
                int i10 = j6c.y5;
                ji9Var3.a(v0, j6c.v0(null, i10, false));
                ji9Var3.b(on6.M0(2131748113, null), !hwa.q0);
                int i11 = j6c.c6;
                w2a c03 = j6c.c0(j6c.v0(null, i11, false), 2, -1);
                i7c M3 = m7c.M(i11);
                ji9Var3.setBackground(c03);
                m7c.j(ji9Var3, c03, null, M3, null);
                k3.addView(ji9Var3);
                ji9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: l6c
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
                                hwa.q0 = false;
                                hwa.x();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                co9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                uhf.c(R.raw.permission_request_microphone, 2131746916, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new tv9(themeActivity, atomicReference4, (byte) 20));
                                hwa.q0 = true;
                                hwa.x();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                co9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                ji9 ji9Var4 = new ji9(getParentActivity(), null);
                ji9Var4.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
                ji9Var4.a(j6c.v0(null, i9, false), j6c.v0(null, i10, false));
                String M0 = on6.M0(2131748110, null);
                String M02 = on6.M0(2131748111, null);
                boolean z5 = hwa.q0;
                ji9Var4.a.setText(M0);
                TextView textView = ji9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                ji9Var4.c.a(z5, false);
                w2a c04 = j6c.c0(j6c.v0(null, i11, false), 2, -1);
                i7c M4 = m7c.M(i11);
                ji9Var4.setBackground(c04);
                m7c.j(ji9Var4, c04, null, M4, null);
                k3.addView(ji9Var4);
                ji9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: l6c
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
                                hwa.q0 = false;
                                hwa.x();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                co9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                uhf.c(R.raw.permission_request_microphone, 2131746916, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new tv9(themeActivity, atomicReference4, (byte) 20));
                                hwa.q0 = true;
                                hwa.x();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                co9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.V = on6.M0(2131748114, null);
                alertDialog$Builder3.n(k3);
                alertDialog$Builder3.g(on6.M0(2131752564, "Cancel"), null);
                ee eeVar3 = alertDialog$Builder3.a;
                atomicReference3.set(eeVar3);
                showDialog(eeVar3);
                return;
            }
            return;
        }
        if (i == this.H) {
            hwa.t0 = !hwa.t0;
            SharedPreferences.Editor edit8 = ep7.e1().edit();
            edit8.putBoolean("direct_share", hwa.t0);
            edit8.apply();
            s1b.o(org.telegram.messenger.a.b);
            l47.d0(ztc.w0).o();
            if (view instanceof f3c) {
                ((f3c) view).setChecked(hwa.t0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().h5()) {
                getMessagesController().T4(false);
                if (view instanceof f3c) {
                    ((f3c) view).setChecked(getMessagesController().h5());
                    return;
                }
                return;
            }
            hob hobVar = new hob(this, view, (byte) 19);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.V = on6.M0(2131751772, null);
            alertDialog$Builder4.a.X = on6.M0(2131751773, null);
            alertDialog$Builder4.j(on6.M0(2131751776, null), new g8a((Object) this, (Object) hobVar, (byte) 12));
            alertDialog$Builder4.g(on6.M0(2131752564, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.T) {
            if (i == this.U) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.V = on6.M0(2131744889, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{on6.M0(2131751559, "Default"), on6.M0(2131744885, "SortFirstName"), on6.M0(2131744884, "SortLastName")}, new c04(this, i, b3));
                    alertDialog$Builder5.g(on6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!on6.a0 || f > cm.M(76.0f)) && (on6.a0 || f < view.getMeasuredWidth() - cm.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                g38 g38Var = (g38) view;
                if (j6c.o == 0) {
                    j6c.o = 2;
                    g38Var.setChecked(true);
                } else {
                    j6c.o = 0;
                    g38Var.setChecked(false);
                }
                j6c.u1();
                j6c.B(true);
                boolean z6 = j6c.o != 0;
                String z0 = z6 ? j6c.z0() : on6.M0(2131753769, "AutoNightThemeOff");
                if (z6) {
                    int i12 = j6c.o;
                    z0 = ny6.m(i12 == 1 ? on6.M0(2131753773, "AutoNightScheduled") : i12 == 3 ? on6.M0(2131753772, "AutoNightSystemDefault") : on6.M0(2131753782, "AutoNightAdaptive"), " ", z0);
                }
                g38Var.b(on6.M0(2131753770, "AutoNightTheme"), z0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!on6.a0 || f > cm.M(76.0f)) && (on6.a0 || f < view.getMeasuredWidth() - cm.M(76.0f))) {
                    presentFragment(new uid(null));
                    return;
                }
                g38 g38Var2 = (g38) view;
                ep7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.v5;
                if (tL_webBrowserSettings != null) {
                    messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                g38Var2.setChecked(getMessagesController().S2());
                return;
            }
            if (i == this.V) {
                if (j6c.o != 0) {
                    j6c.o = 0;
                    O0(true);
                    j6c.B(false);
                    return;
                }
                return;
            }
            if (i == this.W) {
                if (j6c.o != 1) {
                    j6c.o = 1;
                    if (j6c.p) {
                        P0(null, true);
                    }
                    O0(true);
                    j6c.B(false);
                    return;
                }
                return;
            }
            if (i == this.X) {
                if (j6c.o != 2) {
                    j6c.o = 2;
                    O0(true);
                    j6c.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                if (j6c.o != 3) {
                    j6c.o = 3;
                    O0(true);
                    j6c.B(false);
                    return;
                }
                return;
            }
            if (i == this.b0) {
                boolean z7 = !j6c.p;
                j6c.p = z7;
                ((f3c) view).setChecked(z7);
                O0(true);
                if (j6c.p) {
                    P0(null, true);
                }
                j6c.B(false);
                return;
            }
            if (i == this.e0 || i == this.f0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.e0) {
                    i2 = j6c.r;
                    i3 = i2 / 60;
                } else {
                    i2 = j6c.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final z4c z4cVar = (z4c) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: m6c
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.e0;
                        int i18 = i;
                        z4c z4cVar2 = z4cVar;
                        if (i18 == i17) {
                            j6c.r = i16;
                            z4cVar2.c(on6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            j6c.s = i16;
                            z4cVar2.c(on6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
                presentFragment(new k6b());
            } else if (i == this.liteModeRow) {
                presentFragment(new nk6());
            }
        }
    }

    public final /* synthetic */ int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        bn9 bn9Var = this.b;
        if (bn9Var == null || !bn9Var.K || (f0Var = this.a) == null) {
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
            O0(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(float f, int i) {
        f7c f7cVar;
        int i2;
        int i3;
        co9 N;
        int i4 = this.p0;
        if (i4 != i) {
            this.p0 = i;
            cy0 cy0Var = new cy0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            bn9 bn9Var = this.b;
            if (bn9Var != null && (i3 = this.textSizeRow) >= 0 && (N = bn9Var.N(i3)) != null) {
                View view = N.a;
                if (view instanceof f7c) {
                    f7cVar = (f7c) view;
                    if (z || f7cVar == null) {
                        cy0Var.run();
                        if (f7cVar != null) {
                            f7cVar.b();
                        }
                    } else {
                        f7cVar.a(f, cy0Var);
                    }
                    if (this.a != null || (i2 = this.o0) < 0) {
                    }
                    co9 N2 = this.b.N(i2);
                    if (N2 != null) {
                        View view2 = N2.a;
                        if (view2 instanceof b7c) {
                            b7c b7cVar = (b7c) view2;
                            int i5 = this.p0;
                            b7cVar.d(on6.M0(i5 == 1 ? 2131748147 : i5 == 2 ? 2131748149 : 2131748151, null), true);
                            return;
                        }
                    }
                    this.a.g(this.o0);
                    return;
                }
            }
            f7cVar = null;
            if (z) {
            }
            cy0Var.run();
            if (f7cVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean L0(int i, boolean z) {
        if (i == hwa.U0) {
            return false;
        }
        hwa.U0 = i;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putInt("bubbleRadius", hwa.U0);
        edit.commit();
        co9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof f7c) {
                f7c f7cVar = (f7c) view;
                bf2[] cells = f7cVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                f7cVar.invalidate();
            }
        }
        co9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof v6c) {
                v6c v6cVar = (v6c) view2;
                if (z) {
                    v6cVar.requestLayout();
                } else {
                    v6cVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != hwa.S0) {
            hwa.S0 = i;
            hwa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", hwa.S0);
                edit.commit();
                j6c.M();
                co9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof f7c) {
                        bf2[] cells = ((f7c) view).a.getCells();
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
        e6c e6cVar;
        if (this.s == null) {
            return;
        }
        i6c A0 = j6c.A0();
        h6c i = A0.i(false);
        ArrayList arrayList = A0.f0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = cm.R1() ? 18 : 16;
        i6c A02 = j6c.A0();
        if (hwa.S0 == i2 && hwa.U0 == 17 && A02.W && A02.c0 == j6c.n && (i == null || (e6cVar = i.y) == null || "d".equals(e6cVar.c))) {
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
        int size = j6c.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            i6c i6cVar = (i6c) j6c.F.get(i8);
            if (b == 0 || b == 3 || ((i6cVar.b != null || i6cVar.o()) && ((tL_theme = i6cVar.J) == null || tL_theme.document != null))) {
                if (i6cVar.b != null) {
                    arrayList2.add(i6cVar);
                } else {
                    arrayList.add(i6cVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new lfa((byte) 15));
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
            boolean z2 = j6c.A0().a0 != 0;
            this.w = z2;
            z6c z6cVar = this.c;
            if (z6cVar != null) {
                z6cVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.R0;
                this.R0 = i11 + 1;
                this.y0 = i11;
            }
            int i12 = this.R0;
            this.R0 = i12 + 1;
            this.s0 = i12;
            i6c A0 = j6c.A0();
            h6c i13 = A0.i(false);
            ArrayList arrayList3 = A0.f0;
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
            if (DictationAsr.P()) {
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
            if (hwa.o0) {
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
            TL_account.contentSettings contentsettings = getMessagesController().j5;
            if (contentsettings != null && contentsettings.sensitive_can_change) {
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
            int i25 = j6c.o;
            if (i25 == 1) {
                this.a0 = i24;
                int i26 = i22 + 3;
                this.R0 = i26;
                this.b0 = i22 + 2;
                if (j6c.p) {
                    this.c0 = i26;
                    i24 = i22 + 5;
                    this.R0 = i24;
                    this.d0 = i22 + 4;
                    if (j6c.o != 0) {
                        this.k0 = i24;
                        this.R0 = i24 + 2;
                        this.w0 = i24 + 1;
                        boolean z3 = j6c.J.a0 != 0;
                        this.w = z3;
                        z6c z6cVar2 = this.c;
                        if (z6cVar2 != null) {
                            z6cVar2.setDrawDivider(z3);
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
                    if (j6c.o != 0) {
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
                if (j6c.o != 0) {
                }
            }
        }
        z6c z6cVar3 = this.c;
        if (z6cVar3 != null) {
            int width = this.b.getWidth();
            int i29 = z6cVar3.s3;
            org.telegram.ui.Cells.e eVar = z6cVar3.o3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (z6cVar3.n3 != (z6cVar3.r3 == 1 ? j6c.J : j6c.A0())) {
                    z6cVar3.H1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.T0) != (i3 = j6c.o) && i2 != -1) {
                int i30 = this.Z;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        lm9 lm9Var = (lm9) this.b.N(i32);
                        if (lm9Var != null) {
                            View view = lm9Var.a;
                            if (view instanceof r9c) {
                                ((r9c) view).setTypeChecked(i32 == j6c.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = j6c.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.T0;
                        if (i34 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, j6c.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, j6c.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.T0;
                        if (i35 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, j6c.p ? 4 : 5);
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
                            this.a.q(i31, j6c.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.U0;
                    boolean z5 = j6c.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, j6c.p ? 2 : 3);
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
            this.U0 = j6c.p;
            this.T0 = j6c.o;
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
        lm9 lm9Var;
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
                    int i = j6c.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, j6c.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.X = on6.M0(2131749232, "GpsDisabledAlertText");
                    alertDialog$Builder.j(on6.M0(2131751765, "ConnectingToProxyEnable"), new s6c(this, b));
                    alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    pj4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.S0) {
                    }
                    if (location2 == null) {
                    }
                    j6c.x = location2.getLatitude();
                    j6c.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(j6c.x, j6c.y);
                    j6c.v = calculateSunriseSunset[0];
                    j6c.t = calculateSunriseSunset[1];
                    j6c.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    j6c.u = calendar.get(5);
                    Utilities.e.b(new r6c(this, b2));
                    lm9Var = (lm9) this.b.N(this.d0);
                    if (lm9Var != null) {
                    }
                    if (j6c.p) {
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
                    pj4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.Z0);
                } catch (Exception e5) {
                    pj4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        j6c.x = location2.getLatitude();
        j6c.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(j6c.x, j6c.y);
        j6c.v = calculateSunriseSunset2[0];
        j6c.t = calculateSunriseSunset2[1];
        j6c.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        j6c.u = calendar2.get(5);
        Utilities.e.b(new r6c(this, b2));
        lm9Var = (lm9) this.b.N(this.d0);
        if (lm9Var != null) {
            View view = lm9Var.a;
            if (view instanceof r3c) {
                ((r3c) view).setText(F0());
            }
        }
        if (j6c.p || j6c.o != 1) {
            return;
        }
        j6c.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.dd));
        hashSet.add(Integer.valueOf(j6c.xb));
        hashSet.add(Integer.valueOf(j6c.wb));
        hashSet.add(Integer.valueOf(j6c.vb));
        hashSet.add(Integer.valueOf(j6c.ub));
        hashSet.add(Integer.valueOf(j6c.Qc));
        hashSet.add(Integer.valueOf(j6c.na));
        hashSet.add(Integer.valueOf(j6c.nb));
        hashSet.add(Integer.valueOf(j6c.mb));
        hashSet.add(Integer.valueOf(j6c.qb));
        hashSet.add(Integer.valueOf(j6c.pb));
        hashSet.add(Integer.valueOf(j6c.ob));
        hashSet.add(Integer.valueOf(j6c.lb));
        hashSet.add(Integer.valueOf(j6c.Oc));
        hashSet.add(Integer.valueOf(j6c.la));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.Cj));
        hashSet.add(Integer.valueOf(j6c.Ej));
        hashSet.add(Integer.valueOf(j6c.vi));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !j6c.i1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        z2b z2bVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            z2bVar.setTitle(on6.M0(2131752853, "BrowseThemes"));
            f3b C = this.simpleActionBar.C();
            bi9 bi9Var = new bi9(R.raw.sun, cm.M(28.0f), cm.M(28.0f), true, null);
            this.a1 = bi9Var;
            if (this.c1) {
                bi9Var.I(bi9Var.e[0] - 1);
            } else {
                bi9Var.I(0);
            }
            bi9 bi9Var2 = this.a1;
            bi9Var2.h = true;
            C.getClass();
            this.s = C.b(5, 0, null, bi9Var2, cm.M(48.0f), null);
        } else if (b2 == 0) {
            z2bVar.setTitle(on6.M0(2131752169, "ChatSettings"));
            g3b a = this.simpleActionBar.C().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(on6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, on6.M0(2131745024, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, on6.M0(2131751178, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, on6.M0(2131751668, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, on6.M0(2131743668, "ThemeResetToDefaults"));
            if (getMessagesController().j5 == null) {
                getMessagesController().R0(new nx9(this, (byte) 21));
            }
        } else {
            z2bVar.setTitle(on6.M0(2131753770, null));
        }
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u6c(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new ug6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((pg3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, zdf.c(-1.0f, -1));
        this.b.setOnItemClickListener(new g8a((Object) this, (Object) context, (byte) 13));
        if (b2 == 0) {
            pg3 pg3Var = new pg3();
            pg3Var.n(350L);
            pg3Var.o(i83.h);
            pg3Var.C = false;
            pg3Var.m = false;
            this.b.setItemAnimator(pg3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            cm.g3(new r6c(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        ee eeVar;
        int i4;
        int i5;
        if (i == v18.A4) {
            P0(null, true);
            return;
        }
        if (i == v18.E4 || i == v18.n4) {
            bn9 bn9Var = this.b;
            if (bn9Var != null) {
                bn9Var.m1();
            }
            N0();
            return;
        }
        if (i == v18.W5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == v18.v4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.y0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == v18.t4) {
            O0(true);
            return;
        }
        if (i == v18.N2) {
            i6c i6cVar = (i6c) objArr[0];
            h6c h6cVar = (h6c) objArr[1];
            if (i6cVar == this.h && h6cVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().S2);
                sb.append("/addtheme/");
                sb.append((h6cVar != null ? h6cVar.r : i6cVar.J).slug);
                String sb2 = sb.toString();
                showDialog(new tva(getParentActivity(), null, sb2, false, sb2, false, null));
                ee eeVar2 = this.r;
                if (eeVar2 != null) {
                    eeVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == v18.O2) {
            i6c i6cVar2 = (i6c) objArr[0];
            h6c h6cVar2 = (h6c) objArr[1];
            if (i6cVar2 == this.h && h6cVar2 == this.n && (eeVar = this.r) == null) {
                eeVar.dismiss();
                return;
            }
            return;
        }
        if (i == v18.x4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (i6c) objArr[0];
            this.n = (h6c) objArr[1];
            ee eeVar3 = new ee(3, null, getParentActivity());
            this.r = eeVar3;
            eeVar3.m0 = true;
            showDialog(eeVar3, new rp8(this, (byte) 12));
            return;
        }
        if (i != v18.y4) {
            if (i == v18.Z4) {
                int i6 = this.x0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == v18.W3 || i == v18.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        N0();
        if (this.f == 3) {
            boolean i1 = j6c.i1();
            boolean z = !i1;
            if (this.c1 != z) {
                this.c1 = z;
                bi9 bi9Var = this.a1;
                bi9Var.L(!i1 ? bi9Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.x0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof th3) {
                        ((th3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.b, 16, new Class[]{z4c.class, f3c.class, qq5.class, b11.class, r9c.class, f7c.class, v6c.class, y6c.class, g38.class, org.telegram.ui.Cells.f.class, a7c.class, b3c.class, ui8.class, tyb.class, th3.class, ps.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        int i = j6c.k6;
        arrayList.add(new o7c(this.b, 0, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.b, 0, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.G6;
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        int i3 = j6c.H6;
        arrayList.add(new o7c(this.b, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.b, 0, new Class[]{y6c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.a7));
        arrayList.add(new o7c(this.b, 0, new Class[]{y6c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b7));
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.b, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Pc));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Fd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Lb));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Nb));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Jd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ob));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ld));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qb));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Yd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.dc));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Zd));
        arrayList.add(new o7c(this.b, 0, new Class[]{f7c.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Yb));
        int i4 = j6c.B6;
        arrayList.add(new o7c(this.b, 0, new Class[]{ps.class}, (Paint) null, (Drawable[]) null, (n7c) null, i4));
        int i5 = j6c.C6;
        arrayList.add(new o7c(this.b, 0, new Class[]{ps.class}, (Paint) null, (Drawable[]) null, (n7c) null, i5));
        arrayList.addAll(dlf.a(new l20(this, (byte) 21), i4, j6c.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.e().b(this, v18.A4);
        v18.e().b(this, v18.E4);
        v18.e().b(this, v18.t4);
        v18.e().b(this, v18.v4);
        v18.e().b(this, v18.n4);
        v18.e().b(this, v18.x4);
        v18.e().b(this, v18.y4);
        v18.e().b(this, v18.Z4);
        getNotificationCenter().b(this, v18.T3);
        getNotificationCenter().b(this, v18.W3);
        getNotificationCenter().b(this, v18.N2);
        getNotificationCenter().b(this, v18.O2);
        getNotificationCenter().b(this, v18.W5);
        if (this.f == 0) {
            j6c.k1(this.currentAccount, true);
            j6c.C(true);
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
        v18.e().n(this, v18.A4);
        v18.e().n(this, v18.E4);
        v18.e().n(this, v18.t4);
        v18.e().n(this, v18.v4);
        v18.e().n(this, v18.n4);
        v18.e().n(this, v18.x4);
        v18.e().n(this, v18.y4);
        v18.e().n(this, v18.Z4);
        getNotificationCenter().n(this, v18.T3);
        getNotificationCenter().n(this, v18.W3);
        getNotificationCenter().n(this, v18.N2);
        getNotificationCenter().n(this, v18.O2);
        getNotificationCenter().n(this, v18.W5);
        j6c.u1();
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
            cm.Y2(getParentActivity(), this.classGuid);
            cm.j3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
