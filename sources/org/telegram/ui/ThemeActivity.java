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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements nu7 {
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
    public boolean L0;
    public int M;
    public int M0;
    public int N;
    public boolean N0;
    public int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public boolean Q0;
    public int R;
    public final bj6 R0;
    public int S;
    public final bj6 S0;
    public int T;
    public z99 T0;
    public int U;
    public boolean U0;
    public int V;
    public boolean V0;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public f0 a;
    public int a0;
    private int appIconSelectorRow;
    public ye9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public ywb c;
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
    public iwb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public hwb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public ce r;
    public int r0;
    private int raiseToListenRow;
    public xta s;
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
    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public iwb d;
        public hwb e;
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
            float M = am.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(am.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(ru7.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (am.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, am.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (am.M(7.0f) * this.c), measuredHeight, am.M(2.0f), paint);
                canvas.drawCircle((am.M(7.0f) * this.c) + measuredWidth, measuredHeight, am.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * am.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(jh6.M0(2131751974, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(62.0f), TLObject.FLAG_30));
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
        byte b = 2;
        this.R0 = new bj6(this, b);
        this.S0 = new bj6(this, b);
        this.f = i;
        G0(true);
    }

    public static void I0(final int i, final ewb ewbVar, final xkc xkcVar, final Context context) {
        final li7 s1 = li7.s1(i);
        final String str = s1.n4.Z2.f;
        String str2 = s1.n4.a3.f;
        final int f = s1.n4.P0.f();
        if (TextUtils.isEmpty(str) || !s1.n4.l.f) {
            xkcVar.a(Boolean.TRUE);
            return;
        }
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        h.N = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = am.M(80.0f);
        int i2 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i2, ewbVar));
        dxb M2 = hxb.M(i2);
        frameLayout.setBackground(K);
        hxb.j(frameLayout, K, M2, null, ewbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, b1f.e(50, 50, 17));
        j.addView(frameLayout, b1f.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = jwb.j5;
        TextView b = e9f.b(context, 20.0f, i3, true, ewbVar);
        b.setText(jh6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, b1f.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = e9f.b(context, 14.0f, i3, false, ewbVar);
        b2.setText(am.V2(jh6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, b1f.t(-1, -2, 7, 24, 0, 24, 0));
        final l61 l61Var = new l61(ewbVar, context, true);
        l61Var.i(jh6.M0(2131754298, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener() { // from class: nwb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final l61 l61Var2 = l61.this;
                if (l61Var2.R) {
                    return;
                }
                l61Var2.setLoading(true);
                final li7 li7Var = s1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final ewb ewbVar2 = ewbVar;
                final int i5 = f;
                final xkc xkcVar2 = xkcVar;
                final vy0[] vy0VarArr = r9;
                t4f.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new xkc() { // from class: owb
                    @Override // xkc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final l61 l61Var3 = l61.this;
                        if (!booleanValue) {
                            l61Var3.setLoading(false);
                            return;
                        }
                        final li7 li7Var2 = li7Var;
                        qjc a2 = li7Var2.a2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final ewb ewbVar3 = ewbVar2;
                        final int i7 = i5;
                        final xkc xkcVar3 = xkcVar2;
                        final vy0[] vy0VarArr2 = vy0VarArr;
                        a2.a(str3, null, new xkc() { // from class: pwb
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [qwb, ukc] */
                            @Override // xkc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                l61 l61Var4 = l61.this;
                                if (l == null) {
                                    l61Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User X1 = li7Var2.X1(l);
                                if (X1 == null) {
                                    l61Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    l61Var4.setLoading(false);
                                    return;
                                }
                                e8d b3 = e8d.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final fy0 fy0Var = new fy0(context3, ewbVar3);
                                final int i8 = i7;
                                final xkc xkcVar4 = xkcVar3;
                                ?? r6 = new ukc() { // from class: qwb
                                    @Override // ukc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        fy0Var.m(false);
                                        xkcVar4.a(Boolean.valueOf(booleanValue2));
                                        e S2 = LaunchActivity.S();
                                        if (!booleanValue2 || S2 == null) {
                                            return;
                                        }
                                        ku2.u(null, 2131754294, m41.b0(S2), R.raw.contact_check, 36);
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
                                l61Var4.setLoading(false);
                                vy0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(l61Var, b1f.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final vy0[] vy0VarArr = {h};
        h.F();
    }

    public static String y0() {
        int i = jwb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = jwb.t;
        int i4 = i3 / 60;
        return jh6.a0("AutoNightUpdateLocationInfo", null, 2131753766, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final void A0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences e1 = li7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            uma.x1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof ftb) {
                ((ftb) view).setChecked(z2);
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
            sb8 sb8Var = new sb8();
            sb8Var.I = this;
            presentFragment(sb8Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences e12 = li7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof ftb) {
                ((ftb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            uma.n0 = !uma.n0;
            SharedPreferences.Editor edit3 = li7.e1().edit();
            edit3.putBoolean("raise_to_speak", uma.n0);
            edit3.apply();
            if (view instanceof ftb) {
                ((ftb) view).setChecked(uma.n0);
                return;
            }
            return;
        }
        if (i == this.G) {
            uma.p0 = !uma.p0;
            SharedPreferences.Editor edit4 = li7.e1().edit();
            edit4.putBoolean("next_media_on_tap", uma.p0);
            edit4.apply();
            if (view instanceof ftb) {
                ((ftb) view).setChecked(uma.p0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            uma.o0 = !uma.o0;
            SharedPreferences.Editor edit5 = li7.e1().edit();
            edit5.putBoolean("raise_to_listen", uma.o0);
            edit5.apply();
            if (view instanceof ftb) {
                ((ftb) view).setChecked(uma.o0);
            }
            if (!uma.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof ftb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((ftb) childAt).setChecked(false);
                        }
                    }
                }
            }
            G0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            uma.A0 = !uma.A0;
            SharedPreferences.Editor edit6 = li7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", uma.A0);
            edit6.apply();
            if (view instanceof ftb) {
                ((ftb) view).setChecked(uma.A0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            uma.B0 = !uma.B0;
            SharedPreferences.Editor edit7 = li7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", uma.B0);
            edit7.apply();
            if (view instanceof ftb) {
                ((ftb) view).setChecked(uma.B0);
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
                LinearLayout j = gp9.j(context, 1);
                CharSequence[] charSequenceArr = {jh6.M0(2131751325, "DistanceUnitsAutomatic"), jh6.M0(2131751324, "DistanceUnitsKilometers"), jh6.M0(2131751323, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    ha9 ha9Var = new ha9(getParentActivity(), null);
                    float f3 = f2;
                    ha9Var.setPadding(am.M(f2), 0, am.M(f3), 0);
                    ha9Var.a(jwb.x0(null, jwb.g7, false), jwb.x0(null, jwb.E5, false));
                    ha9Var.b(charSequenceArr[i5], i5 == uma.n1);
                    int i6 = jwb.i6;
                    pg0 f0 = jwb.f0(jwb.x0(null, i6, false), 2, -1);
                    dxb M = hxb.M(i6);
                    ha9Var.setBackground(f0);
                    hxb.j(ha9Var, f0, null, M, null);
                    j.addView(ha9Var);
                    ha9Var.setOnClickListener(new View.OnClickListener(this) { // from class: kwb
                        public final /* synthetic */ ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b5 = b2;
                            AtomicReference atomicReference2 = atomicReference;
                            int i7 = i5;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b5) {
                                case 0:
                                    uma.n1 = i7;
                                    SharedPreferences.Editor edit8 = li7.e1().edit();
                                    edit8.putInt("distanceSystemType", uma.n1);
                                    edit8.apply();
                                    jh6.g0 = null;
                                    themeActivity.P0 = true;
                                    zf9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    uma.l0 = i7;
                                    SharedPreferences.Editor edit9 = li7.e1().edit();
                                    edit9.putInt("searchEngineType", uma.l0);
                                    edit9.apply();
                                    themeActivity.Q0 = true;
                                    zf9 L2 = themeActivity.b.L(themeActivity.M);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.M);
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
                alertDialog$Builder.a.S = jh6.M0(2131751322, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                ce ceVar = alertDialog$Builder.a;
                atomicReference.set(ceVar);
                showDialog(ceVar);
                return;
            }
            return;
        }
        if (i == this.M) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout j2 = gp9.j(context, 1);
                ArrayList b5 = q3a.b();
                int size = b5.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((q3a) b5.get(i7)).a;
                    ha9 ha9Var2 = new ha9(getParentActivity(), null);
                    ha9Var2.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                    ha9Var2.a(jwb.x0(null, jwb.g7, false), jwb.x0(null, jwb.E5, false));
                    ha9Var2.b(charSequenceArr2[i7], i7 == uma.l0);
                    int i8 = jwb.i6;
                    pg0 f02 = jwb.f0(jwb.x0(null, i8, false), 2, -1);
                    dxb M2 = hxb.M(i8);
                    ha9Var2.setBackground(f02);
                    hxb.j(ha9Var2, f02, null, M2, null);
                    j2.addView(ha9Var2);
                    ha9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: kwb
                        public final /* synthetic */ ThemeActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b52 = b;
                            AtomicReference atomicReference22 = atomicReference2;
                            int i72 = i7;
                            ThemeActivity themeActivity = this.b;
                            themeActivity.getClass();
                            switch (b52) {
                                case 0:
                                    uma.n1 = i72;
                                    SharedPreferences.Editor edit8 = li7.e1().edit();
                                    edit8.putInt("distanceSystemType", uma.n1);
                                    edit8.apply();
                                    jh6.g0 = null;
                                    themeActivity.P0 = true;
                                    zf9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    uma.l0 = i72;
                                    SharedPreferences.Editor edit9 = li7.e1().edit();
                                    edit9.putInt("searchEngineType", uma.l0);
                                    edit9.apply();
                                    themeActivity.Q0 = true;
                                    zf9 L2 = themeActivity.b.L(themeActivity.M);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.M);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                            }
                        }
                    });
                    i7++;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder2.a.S = jh6.M0(2131745455, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(jh6.M0(2131752564, "Cancel"), null);
                ce ceVar2 = alertDialog$Builder2.a;
                atomicReference2.set(ceVar2);
                showDialog(ceVar2);
                return;
            }
            return;
        }
        if (i == this.N) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout j3 = gp9.j(context, 1);
                ha9 ha9Var3 = new ha9(getParentActivity(), null);
                ha9Var3.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                int i9 = jwb.g7;
                int x0 = jwb.x0(null, i9, false);
                int i10 = jwb.E5;
                ha9Var3.a(x0, jwb.x0(null, i10, false));
                ha9Var3.b(jh6.M0(2131748165, null), !uma.q0);
                int i11 = jwb.i6;
                pg0 f03 = jwb.f0(jwb.x0(null, i11, false), 2, -1);
                dxb M3 = hxb.M(i11);
                ha9Var3.setBackground(f03);
                hxb.j(ha9Var3, f03, null, M3, null);
                j3.addView(ha9Var3);
                ha9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: lwb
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
                                uma.q0 = false;
                                uma.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                zf9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                t4f.c(R.raw.permission_request_microphone, 2131746968, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new yn9(themeActivity, atomicReference4, (byte) 18));
                                uma.q0 = true;
                                uma.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                zf9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                ha9 ha9Var4 = new ha9(getParentActivity(), null);
                ha9Var4.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                ha9Var4.a(jwb.x0(null, i9, false), jwb.x0(null, i10, false));
                String M0 = jh6.M0(2131748162, null);
                String M02 = jh6.M0(2131748163, null);
                boolean z5 = uma.q0;
                ha9Var4.a.setText(M0);
                TextView textView = ha9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                ha9Var4.c.a(z5, false);
                pg0 f04 = jwb.f0(jwb.x0(null, i11, false), 2, -1);
                dxb M4 = hxb.M(i11);
                ha9Var4.setBackground(f04);
                hxb.j(ha9Var4, f04, null, M4, null);
                j3.addView(ha9Var4);
                ha9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: lwb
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
                                uma.q0 = false;
                                uma.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                zf9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                t4f.c(R.raw.permission_request_microphone, 2131746968, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new yn9(themeActivity, atomicReference4, (byte) 18));
                                uma.q0 = true;
                                uma.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                zf9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = jh6.M0(2131748166, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(jh6.M0(2131752564, "Cancel"), null);
                ce ceVar3 = alertDialog$Builder3.a;
                atomicReference3.set(ceVar3);
                showDialog(ceVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            uma.t0 = !uma.t0;
            SharedPreferences.Editor edit8 = li7.e1().edit();
            edit8.putBoolean("direct_share", uma.t0);
            edit8.apply();
            ksa.o(org.telegram.messenger.a.b);
            rx6.d0(djc.t0).o();
            if (view instanceof ftb) {
                ((ftb) view).setChecked(uma.t0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().h5()) {
                getMessagesController().T4(false);
                if (view instanceof ftb) {
                    ((ftb) view).setChecked(getMessagesController().h5());
                    return;
                }
                return;
            }
            nqb nqbVar = new nqb(this, view, b3);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = jh6.M0(2131751772, null);
            alertDialog$Builder4.a.U = jh6.M0(2131751773, null);
            alertDialog$Builder4.j(jh6.M0(2131751776, null), new n4a(this, nqbVar, (byte) 10));
            alertDialog$Builder4.g(jh6.M0(2131752564, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = jh6.M0(2131744941, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{jh6.M0(2131751559, "Default"), jh6.M0(2131744937, "SortFirstName"), jh6.M0(2131744936, "SortLastName")}, new yw3(this, i, b4));
                    alertDialog$Builder5.g(jh6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!jh6.a0 || f > am.M(76.0f)) && (jh6.a0 || f < view.getMeasuredWidth() - am.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                cw7 cw7Var = (cw7) view;
                if (jwb.o == 0) {
                    jwb.o = 2;
                    cw7Var.setChecked(true);
                } else {
                    jwb.o = 0;
                    cw7Var.setChecked(false);
                }
                jwb.w1();
                jwb.E(true);
                boolean z6 = jwb.o != 0;
                String B0 = z6 ? jwb.B0() : jh6.M0(2131753769, "AutoNightThemeOff");
                if (z6) {
                    int i12 = jwb.o;
                    B0 = ah4.y(i12 == 1 ? jh6.M0(2131753773, "AutoNightScheduled") : i12 == 3 ? jh6.M0(2131753772, "AutoNightSystemDefault") : jh6.M0(2131753782, "AutoNightAdaptive"), " ", B0);
                }
                cw7Var.b(jh6.M0(2131753770, "AutoNightTheme"), B0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!jh6.a0 || f > am.M(76.0f)) && (jh6.a0 || f < view.getMeasuredWidth() - am.M(76.0f))) {
                    presentFragment(new f6d(null));
                    return;
                }
                cw7 cw7Var2 = (cw7) view;
                li7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
                if (tL_webBrowserSettings != null) {
                    messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                cw7Var2.setChecked(getMessagesController().S2());
                return;
            }
            if (i == this.S) {
                if (jwb.o != 0) {
                    jwb.o = 0;
                    G0(true);
                    jwb.E(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (jwb.o != 1) {
                    jwb.o = 1;
                    if (jwb.p) {
                        H0(null, true);
                    }
                    G0(true);
                    jwb.E(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (jwb.o != 2) {
                    jwb.o = 2;
                    G0(true);
                    jwb.E(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (jwb.o != 3) {
                    jwb.o = 3;
                    G0(true);
                    jwb.E(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z7 = !jwb.p;
                jwb.p = z7;
                ((ftb) view).setChecked(z7);
                G0(true);
                if (jwb.p) {
                    H0(null, true);
                }
                jwb.E(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = jwb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = jwb.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final avb avbVar = (avb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: mwb
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.b0;
                        int i18 = i;
                        avb avbVar2 = avbVar;
                        if (i18 == i17) {
                            jwb.r = i16;
                            avbVar2.c(jh6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            jwb.s = i16;
                            avbVar2.c(jh6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }
                }, i3, i13, true));
                return;
            }
            if (i == this.Z) {
                H0(null, true);
                return;
            }
            if (i == this.createNewThemeRow) {
                w0();
                return;
            }
            if (i == this.y0) {
                x0();
                return;
            }
            if (i == this.stickersRow) {
                presentFragment(new StickersActivity(0, null));
            } else if (i == this.A0) {
                presentFragment(new zwa());
            } else if (i == this.liteModeRow) {
                presentFragment(new ie6());
            }
        }
    }

    public final /* synthetic */ int B0() {
        return this.sensitiveContentRow;
    }

    public final void C0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        ye9 ye9Var = this.b;
        if (ye9Var == null || !ye9Var.H || (f0Var = this.a) == null) {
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
            G0(true);
        }
    }

    public final boolean D0(int i, boolean z) {
        if (i == uma.T0) {
            return false;
        }
        uma.T0 = i;
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putInt("bubbleRadius", uma.T0);
        edit.commit();
        zf9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof axb) {
                axb axbVar = (axb) view;
                td2[] cells = axbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                axbVar.invalidate();
            }
        }
        zf9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof uwb) {
                uwb uwbVar = (uwb) view2;
                if (z) {
                    uwbVar.requestLayout();
                } else {
                    uwbVar.invalidate();
                }
            }
        }
        F0();
        return true;
    }

    public final boolean E0(int i) {
        if (i != uma.R0) {
            uma.R0 = i;
            uma.S0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", uma.R0);
                edit.commit();
                jwb.P();
                zf9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof axb) {
                        td2[] cells = ((axb) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                F0();
                return true;
            }
        }
        return false;
    }

    public final void F0() {
        dwb dwbVar;
        if (this.s == null) {
            return;
        }
        iwb C0 = jwb.C0();
        hwb i = C0.i(false);
        ArrayList arrayList = C0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = am.R1() ? 18 : 16;
        iwb C02 = jwb.C0();
        if (uma.R0 == i2 && uma.T0 == 17 && C02.T && C02.Z == jwb.n && (i == null || (dwbVar = i.y) == null || "d".equals(dwbVar.c))) {
            this.s.u(4);
        } else {
            this.s.S(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0(boolean z) {
        byte b;
        int i;
        int i2;
        int i3;
        TLRPC.TL_theme tL_theme;
        int i4 = this.K0;
        int i5 = this.r0;
        int i6 = this.y0;
        int i7 = this.F;
        this.K0 = 0;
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
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = -1;
        this.p0 = -1;
        this.q0 = -1;
        this.r0 = -1;
        this.s0 = -1;
        this.h0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.x = -1;
        this.j0 = -1;
        this.k0 = -1;
        this.bubbleRadiusRow = -1;
        this.l0 = -1;
        this.m0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.pauseOnRecordRow = -1;
        this.pauseOnMediaRow = -1;
        this.stickersRow = -1;
        this.A0 = -1;
        this.B0 = -1;
        this.C0 = -1;
        this.F0 = -1;
        this.G0 = -1;
        this.D0 = -1;
        this.E0 = -1;
        this.liteModeRow = -1;
        this.H0 = -1;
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
        this.t0 = -1;
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.x0 = -1;
        this.y0 = -1;
        this.createNewThemeRow = -1;
        this.I0 = -1;
        this.appIconSelectorRow = -1;
        this.J0 = -1;
        this.z0 = -1;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        int size = jwb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            iwb iwbVar = (iwb) jwb.F.get(i8);
            if (b == 0 || b == 3 || ((iwbVar.b != null || iwbVar.o()) && ((tL_theme = iwbVar.G) == null || tL_theme.document != null))) {
                if (iwbVar.b != null) {
                    arrayList2.add(iwbVar);
                } else {
                    arrayList.add(iwbVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new ama((byte) 11));
        int i9 = this.K0;
        int i10 = i9 + 1;
        if (b == 3) {
            this.w0 = i9;
            this.q0 = i10;
            this.o0 = i9 + 2;
            this.x0 = i9 + 3;
            this.j0 = i9 + 4;
            this.K0 = i9 + 6;
            this.p0 = i9 + 5;
            boolean z2 = jwb.C0().X != 0;
            this.w = z2;
            ywb ywbVar = this.c;
            if (ywbVar != null) {
                ywbVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.K0;
                this.K0 = i11 + 1;
                this.r0 = i11;
            }
            int i12 = this.K0;
            this.K0 = i12 + 1;
            this.l0 = i12;
            iwb C0 = jwb.C0();
            hwb i13 = C0.i(false);
            ArrayList arrayList3 = C0.c0;
            if (arrayList3 != null && !arrayList3.isEmpty() && i13 != null && i13.a >= 100) {
                int i14 = this.K0;
                this.K0 = i14 + 1;
                this.y0 = i14;
            }
            int i15 = this.K0;
            this.createNewThemeRow = i15;
            this.K0 = i15 + 2;
            this.z0 = i15 + 1;
        } else if (b == 0) {
            this.x = i9;
            this.textSizeRow = i10;
            this.backgroundRow = i9 + 2;
            this.changeUserColor = i9 + 3;
            this.i0 = i9 + 4;
            this.j0 = i9 + 5;
            this.q0 = i9 + 6;
            this.s0 = i9 + 7;
            this.k0 = i9 + 8;
            this.bubbleRadiusRow = i9 + 9;
            this.l0 = i9 + 10;
            this.m0 = i9 + 11;
            this.n0 = i9 + 12;
            this.o0 = i9 + 13;
            this.I0 = i9 + 14;
            this.appIconSelectorRow = i9 + 15;
            this.J0 = i9 + 16;
            this.t0 = i9 + 17;
            this.u0 = i9 + 18;
            this.v0 = i9 + 19;
            this.nightThemeRow = i9 + 20;
            this.browserRow = i9 + 21;
            this.liteModeRow = i9 + 22;
            this.K0 = i9 + 24;
            this.stickersRow = i9 + 23;
            if (DictationAsr.M()) {
                int i16 = this.K0;
                this.K0 = i16 + 1;
                this.A0 = i16;
            }
            int i17 = this.K0;
            this.C0 = i17;
            this.F0 = i17 + 1;
            this.G = i17 + 2;
            int i18 = i17 + 4;
            this.K0 = i18;
            this.raiseToListenRow = i17 + 3;
            if (uma.o0) {
                int i19 = i17 + 5;
                this.K0 = i19;
                this.F = i18;
                i18 = i19;
            }
            this.pauseOnRecordRow = i18;
            this.pauseOnMediaRow = i18 + 1;
            this.N = i18 + 2;
            this.D0 = i18 + 3;
            this.G0 = i18 + 4;
            this.K0 = i18 + 6;
            this.E = i18 + 5;
            TL_account.contentSettings contentsettings = getMessagesController().g5;
            if (contentsettings != null && contentsettings.sensitive_can_change) {
                int i20 = this.K0;
                this.K0 = i20 + 1;
                this.sensitiveContentRow = i20;
            }
            int i21 = this.K0;
            this.H = i21;
            this.L = i21 + 1;
            this.K0 = i21 + 3;
            this.E0 = i21 + 2;
        } else {
            this.S = i9;
            this.T = i10;
            int i22 = i9 + 3;
            this.K0 = i22;
            this.U = i9 + 2;
            if (Build.VERSION.SDK_INT >= 29) {
                int i23 = i9 + 4;
                this.K0 = i23;
                this.V = i22;
                i22 = i23;
            }
            int i24 = i22 + 1;
            this.K0 = i24;
            this.W = i22;
            int i25 = jwb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.K0 = i26;
                this.Y = i22 + 2;
                if (jwb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.K0 = i24;
                    this.a0 = i22 + 4;
                    if (jwb.o != 0) {
                        this.h0 = i24;
                        this.K0 = i24 + 2;
                        this.p0 = i24 + 1;
                        boolean z3 = jwb.J.X != 0;
                        this.w = z3;
                        ywb ywbVar2 = this.c;
                        if (ywbVar2 != null) {
                            ywbVar2.setDrawDivider(z3);
                        }
                        if (this.w) {
                            int i27 = this.K0;
                            this.K0 = i27 + 1;
                            this.r0 = i27;
                        }
                        int i28 = this.K0;
                        this.K0 = i28 + 1;
                        this.s0 = i28;
                    }
                } else {
                    this.b0 = i26;
                    this.c0 = i22 + 4;
                    i = i22 + 6;
                    this.K0 = i;
                    this.d0 = i22 + 5;
                    i24 = i;
                    if (jwb.o != 0) {
                    }
                }
            } else {
                if (i25 == 2) {
                    this.e0 = i24;
                    this.f0 = i22 + 2;
                    i = i22 + 4;
                    this.K0 = i;
                    this.g0 = i22 + 3;
                    i24 = i;
                }
                if (jwb.o != 0) {
                }
            }
        }
        ywb ywbVar3 = this.c;
        if (ywbVar3 != null) {
            int width = this.b.getWidth();
            int i29 = ywbVar3.p3;
            org.telegram.ui.Cells.e eVar = ywbVar3.l3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (ywbVar3.k3 != (ywbVar3.o3 == 1 ? jwb.J : jwb.C0())) {
                    ywbVar3.H1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.M0) != (i3 = jwb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        ie9 ie9Var = (ie9) this.b.L(i32);
                        if (ie9Var != null) {
                            View view = ie9Var.a;
                            if (view instanceof kzb) {
                                ((kzb) view).setTypeChecked(i32 == jwb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = jwb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.M0;
                        if (i34 == 0) {
                            this.a.p(i31, this.K0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, jwb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, jwb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.M0;
                        if (i35 == 0) {
                            this.a.p(i31, this.K0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, jwb.p ? 4 : 5);
                            this.a.p(i31, 3);
                        } else if (i35 == 3) {
                            this.a.p(i31, 3);
                        }
                    } else if (i33 == 3) {
                        int i36 = this.M0;
                        if (i36 == 0) {
                            this.a.p(i31, this.K0 - i31);
                        } else if (i36 == 2) {
                            this.a.q(i31, 3);
                        } else if (i36 == 1) {
                            this.a.q(i31, jwb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.N0;
                    boolean z5 = jwb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, jwb.p ? 2 : 3);
                    }
                }
            } else if (z || this.M0 == -1) {
                f0Var.f();
            } else {
                int i38 = this.r0;
                if (i5 == -1) {
                    if (i38 != -1) {
                        f0Var.i(i38);
                        int i39 = this.y0;
                        if (i6 != -1) {
                            if (i39 != -1) {
                                this.a.i(i39);
                            }
                        } else if (i39 == -1) {
                            this.a.r(i6);
                        }
                        int i40 = this.F;
                        if (i7 != -1) {
                            if (i40 != -1) {
                                this.a.i(i40);
                            }
                        } else if (i40 == -1) {
                            this.a.r(i7);
                        }
                    }
                    if (i38 != -1) {
                        f0Var.g(i38);
                    }
                    int i392 = this.y0;
                    if (i6 != -1) {
                    }
                    int i402 = this.F;
                    if (i7 != -1) {
                    }
                } else {
                    if (i38 == -1) {
                        f0Var.r(i5);
                        if (i6 != -1) {
                            i6--;
                        }
                        int i3922 = this.y0;
                        if (i6 != -1) {
                        }
                        int i4022 = this.F;
                        if (i7 != -1) {
                        }
                    }
                    if (i38 != -1) {
                    }
                    int i39222 = this.y0;
                    if (i6 != -1) {
                    }
                    int i40222 = this.F;
                    if (i7 != -1) {
                    }
                }
            }
        }
        if (b == 1) {
            this.N0 = jwb.p;
            this.M0 = jwb.o;
        }
        F0();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(Location location, boolean z) {
        Location location2;
        ie9 ie9Var;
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
                    int i = jwb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, jwb.x0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = jh6.M0(2131749277, "GpsDisabledAlertText");
                    alertDialog$Builder.j(jh6.M0(2131751765, "ConnectingToProxyEnable"), new swb(this, b));
                    alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    lf4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.L0) {
                    }
                    if (location2 == null) {
                    }
                    jwb.x = location2.getLatitude();
                    jwb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(jwb.x, jwb.y);
                    jwb.v = calculateSunriseSunset[0];
                    jwb.t = calculateSunriseSunset[1];
                    jwb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    jwb.u = calendar.get(5);
                    Utilities.e.b(new rwb(this, b2));
                    ie9Var = (ie9) this.b.L(this.a0);
                    if (ie9Var != null) {
                    }
                    if (jwb.p) {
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
            if (!this.L0) {
                this.L0 = true;
                LocationManager locationManager2 = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
                try {
                    locationManager2.requestLocationUpdates("gps", 1L, 0.0f, this.R0);
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.S0);
                } catch (Exception e5) {
                    lf4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        jwb.x = location2.getLatitude();
        jwb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(jwb.x, jwb.y);
        jwb.v = calculateSunriseSunset2[0];
        jwb.t = calculateSunriseSunset2[1];
        jwb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        jwb.u = calendar2.get(5);
        Utilities.e.b(new rwb(this, b2));
        ie9Var = (ie9) this.b.L(this.a0);
        if (ie9Var != null) {
            View view = ie9Var.a;
            if (view instanceof rtb) {
                ((rtb) view).setText(y0());
            }
        }
        if (jwb.p || jwb.o != 1) {
            return;
        }
        jwb.E(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.jd));
        hashSet.add(Integer.valueOf(jwb.Db));
        hashSet.add(Integer.valueOf(jwb.Cb));
        hashSet.add(Integer.valueOf(jwb.Bb));
        hashSet.add(Integer.valueOf(jwb.Ab));
        hashSet.add(Integer.valueOf(jwb.Wc));
        hashSet.add(Integer.valueOf(jwb.ta));
        hashSet.add(Integer.valueOf(jwb.tb));
        hashSet.add(Integer.valueOf(jwb.sb));
        hashSet.add(Integer.valueOf(jwb.wb));
        hashSet.add(Integer.valueOf(jwb.vb));
        hashSet.add(Integer.valueOf(jwb.ub));
        hashSet.add(Integer.valueOf(jwb.rb));
        hashSet.add(Integer.valueOf(jwb.Uc));
        hashSet.add(Integer.valueOf(jwb.ra));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.Ij));
        hashSet.add(Integer.valueOf(jwb.Kj));
        hashSet.add(Integer.valueOf(jwb.Bi));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.V0 = !jwb.k1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        qta qtaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            qtaVar.setTitle(jh6.M0(2131752853, "BrowseThemes"));
            wta D = this.simpleActionBar.D();
            z99 z99Var = new z99(R.raw.sun, am.M(28.0f), am.M(28.0f), true, null);
            this.T0 = z99Var;
            if (this.V0) {
                z99Var.I(z99Var.e[0] - 1);
            } else {
                z99Var.I(0);
            }
            z99 z99Var2 = this.T0;
            z99Var2.h = true;
            D.getClass();
            this.s = D.b(5, 0, null, z99Var2, am.M(48.0f), null);
        } else if (b2 == 0) {
            qtaVar.setTitle(jh6.M0(2131752169, "ChatSettings"));
            xta a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(jh6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, jh6.M0(2131745076, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, jh6.M0(2131751178, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, jh6.M0(2131751668, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, jh6.M0(2131743720, "ThemeResetToDefaults"));
            if (getMessagesController().g5 == null) {
                getMessagesController().R0(new ox9(this, (byte) 20));
            }
        } else {
            qtaVar.setTitle(jh6.M0(2131753770, null));
        }
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new twb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.b = ye9Var;
        ye9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new pa6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((he3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, b1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new n4a(this, context, (byte) 11));
        if (b2 == 0) {
            he3 he3Var = new he3();
            he3Var.n(350L);
            he3Var.o(r63.h);
            he3Var.C = false;
            he3Var.m = false;
            this.b.setItemAnimator(he3Var);
        }
        if (this.U0) {
            G0(false);
            this.U0 = false;
            this.b.z0(this.a.e.K0 - 1);
            am.g3(new rwb(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        ce ceVar;
        int i4;
        int i5;
        if (i == ru7.A4) {
            H0(null, true);
            return;
        }
        if (i == ru7.E4 || i == ru7.n4) {
            ye9 ye9Var = this.b;
            if (ye9Var != null) {
                ye9Var.m1();
            }
            F0();
            return;
        }
        if (i == ru7.W5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == ru7.v4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.r0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == ru7.t4) {
            G0(true);
            return;
        }
        if (i == ru7.N2) {
            iwb iwbVar = (iwb) objArr[0];
            hwb hwbVar = (hwb) objArr[1];
            if (iwbVar == this.h && hwbVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().P2);
                sb.append("/addtheme/");
                sb.append((hwbVar != null ? hwbVar.r : iwbVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new gma(getParentActivity(), null, sb2, false, sb2, false, null));
                ce ceVar2 = this.r;
                if (ceVar2 != null) {
                    ceVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ru7.O2) {
            iwb iwbVar2 = (iwb) objArr[0];
            hwb hwbVar2 = (hwb) objArr[1];
            if (iwbVar2 == this.h && hwbVar2 == this.n && (ceVar = this.r) == null) {
                ceVar.dismiss();
                return;
            }
            return;
        }
        if (i == ru7.x4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (iwb) objArr[0];
            this.n = (hwb) objArr[1];
            ce ceVar3 = new ce(3, null, getParentActivity());
            this.r = ceVar3;
            ceVar3.j0 = true;
            showDialog(ceVar3, new uh8(this, (byte) 12));
            return;
        }
        if (i != ru7.y4) {
            if (i == ru7.Z4) {
                int i6 = this.q0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == ru7.W3 || i == ru7.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        F0();
        if (this.f == 3) {
            boolean k1 = jwb.k1();
            boolean z = !k1;
            if (this.V0 != z) {
                this.V0 = z;
                z99 z99Var = this.T0;
                z99Var.L(!k1 ? z99Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.q0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof if3) {
                        ((if3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.b, 16, new Class[]{avb.class, ftb.class, yk5.class, l01.class, kzb.class, axb.class, uwb.class, xwb.class, cw7.class, org.telegram.ui.Cells.f.class, zwb.class, btb.class, va8.class, uob.class, if3.class, ns.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s8));
        int i = jwb.q6;
        arrayList.add(new jxb(this.b, 0, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.b, 0, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, i));
        int i2 = jwb.M6;
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        int i3 = jwb.N6;
        arrayList.add(new jxb(this.b, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.b, 0, new Class[]{xwb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.g7));
        arrayList.add(new jxb(this.b, 0, new Class[]{xwb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h7));
        arrayList.add(new jxb(this.b, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.b, 0, new Class[]{cw7.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Vc));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ld));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Rb));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Nd));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Tb));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Pd));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ub));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Rd));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wb));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ee));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.jc));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.fe));
        arrayList.add(new jxb(this.b, 0, new Class[]{axb.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ec));
        int i4 = jwb.H6;
        arrayList.add(new jxb(this.b, 0, new Class[]{ns.class}, (Paint) null, (Drawable[]) null, (ixb) null, i4));
        int i5 = jwb.I6;
        arrayList.add(new jxb(this.b, 0, new Class[]{ns.class}, (Paint) null, (Drawable[]) null, (ixb) null, i5));
        arrayList.addAll(f8f.a(new b20(this, (byte) 21), i4, jwb.G6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ru7.e().b(this, ru7.A4);
        ru7.e().b(this, ru7.E4);
        ru7.e().b(this, ru7.t4);
        ru7.e().b(this, ru7.v4);
        ru7.e().b(this, ru7.n4);
        ru7.e().b(this, ru7.x4);
        ru7.e().b(this, ru7.y4);
        ru7.e().b(this, ru7.Z4);
        getNotificationCenter().b(this, ru7.T3);
        getNotificationCenter().b(this, ru7.W3);
        getNotificationCenter().b(this, ru7.N2);
        getNotificationCenter().b(this, ru7.O2);
        getNotificationCenter().b(this, ru7.W5);
        if (this.f == 0) {
            jwb.m1(this.currentAccount, true);
            jwb.F(true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.L0 = false;
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
        locationManager.removeUpdates(this.R0);
        locationManager.removeUpdates(this.S0);
        ru7.e().n(this, ru7.A4);
        ru7.e().n(this, ru7.E4);
        ru7.e().n(this, ru7.t4);
        ru7.e().n(this, ru7.v4);
        ru7.e().n(this, ru7.n4);
        ru7.e().n(this, ru7.x4);
        ru7.e().n(this, ru7.y4);
        ru7.e().n(this, ru7.Z4);
        getNotificationCenter().n(this, ru7.T3);
        getNotificationCenter().n(this, ru7.W3);
        getNotificationCenter().n(this, ru7.N2);
        getNotificationCenter().n(this, ru7.O2);
        getNotificationCenter().n(this, ru7.W5);
        jwb.w1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            G0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            am.Y2(getParentActivity(), this.classGuid);
            am.j3(getParentActivity(), this.classGuid);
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
        String M0 = jh6.M0(2131747985, "NewTheme");
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131751670, "CreateNewThemeAlert");
        alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
        alertDialog$Builder.j(jh6.M0(2131751662, "CreateTheme"), new swb(this, (byte) 1));
        showDialog(ceVar);
    }

    public final void x0() {
        iwb C0 = jwb.C0();
        presentFragment(new zyb(C0, false, 1, C0.i(false).a >= 100, this.f == 1));
    }

    public final void z0(nqb nqbVar) {
        Activity parentActivity = getParentActivity();
        I0(this.currentAccount, getResourceProvider(), new yn9(this, nqbVar, (byte) 19), parentActivity);
    }
}
