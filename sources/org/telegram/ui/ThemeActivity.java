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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements tw7 {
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
    public final ok6 V0;
    public int W;
    public final ok6 W0;
    public int X;
    public cd9 X0;
    public int Y;
    public boolean Y0;
    public int Z;
    public boolean Z0;
    public f0 a;
    public int a0;
    private int appIconSelectorRow;
    public bi9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public e1c c;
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
    public o0c h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public n0c n;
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
    public kxa s;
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
    /* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public o0c d;
        public n0c e;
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
            paint.setAlpha(xw7.d4);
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
            accessibilityNodeInfo.setText(wi6.M0(2131751971, "ColorPickerMainColor"));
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
        this.m0 = hqa.B0 ? 1 : hqa.E0 ? 2 : 0;
        byte b = 2;
        this.V0 = new ok6(this, b);
        this.W0 = new ok6(this, b);
        this.f = i;
        H0(true);
    }

    public static void J0(final int i, final k0c k0cVar, final cqc cqcVar, final Context context) {
        final pk7 u1 = pk7.u1(i);
        final String str = u1.n4.e3.f;
        String str2 = u1.n4.f3.f;
        final int f = u1.n4.U0.f();
        if (TextUtils.isEmpty(str) || !u1.n4.l.f) {
            cqcVar.a(Boolean.TRUE);
            return;
        }
        ry0 g = nu9.g(1, k0cVar, context, false);
        LinearLayout i2 = nu9.i(context, 1);
        i2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        g.N = i2;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(80.0f);
        int i3 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i3, k0cVar));
        n1c M2 = r1c.M(i3);
        frameLayout.setBackground(I);
        r1c.j(frameLayout, I, M2, null, k0cVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, o6f.e(50, 50, 17));
        i2.addView(frameLayout, o6f.t(80, 80, 1, 0, 20, 0, 8));
        int i4 = p0c.d5;
        TextView b = tef.b(context, 20.0f, i4, true, k0cVar);
        b.setText(wi6.M0(2131754292, null));
        b.setGravity(17);
        i2.addView(b, o6f.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = tef.b(context, 14.0f, i4, false, k0cVar);
        b2.setText(bm.W2(wi6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        i2.addView(b2, o6f.t(-1, -2, 7, 24, 0, 24, 0));
        final l61 l61Var = new l61(k0cVar, context, true);
        l61Var.i(wi6.M0(2131754298, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener() { // from class: t0c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final l61 l61Var2 = l61.this;
                if (l61Var2.R) {
                    return;
                }
                l61Var2.setLoading(true);
                final pk7 pk7Var = u1;
                final String str3 = str;
                final int i5 = i;
                final Context context2 = context;
                final k0c k0cVar2 = k0cVar;
                final int i6 = f;
                final cqc cqcVar2 = cqcVar;
                final ry0[] ry0VarArr = r9;
                iaf.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new cqc() { // from class: u0c
                    @Override // cqc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final l61 l61Var3 = l61.this;
                        if (!booleanValue) {
                            l61Var3.setLoading(false);
                            return;
                        }
                        final pk7 pk7Var2 = pk7Var;
                        loc c2 = pk7Var2.c2();
                        final int i7 = i5;
                        final Context context3 = context2;
                        final k0c k0cVar3 = k0cVar2;
                        final int i8 = i6;
                        final cqc cqcVar3 = cqcVar2;
                        final ry0[] ry0VarArr2 = ry0VarArr;
                        c2.a(str3, null, new cqc() { // from class: v0c
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [w0c, zpc] */
                            @Override // cqc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                l61 l61Var4 = l61.this;
                                if (l == null) {
                                    l61Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User Z1 = pk7Var2.Z1(l);
                                if (Z1 == null) {
                                    l61Var4.setLoading(false);
                                    return;
                                }
                                e T = LaunchActivity.T();
                                if (T == null) {
                                    l61Var4.setLoading(false);
                                    return;
                                }
                                sdd b3 = sdd.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, Z1, 0, false, false);
                                final by0 by0Var = new by0(context3, k0cVar3);
                                final int i9 = i8;
                                final cqc cqcVar4 = cqcVar3;
                                ?? r6 = new zpc() { // from class: w0c
                                    @Override // zpc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i9) : ((Boolean) obj3).booleanValue();
                                        by0Var.m(false);
                                        cqcVar4.a(Boolean.valueOf(booleanValue2));
                                        e T2 = LaunchActivity.T();
                                        if (!booleanValue2 || T2 == null) {
                                            return;
                                        }
                                        xu2.u(null, 2131754294, j41.b0(T2), R.raw.contact_check, 36);
                                    }
                                };
                                by0Var.M0 = r6;
                                tx0 tx0Var = by0Var.E;
                                if (tx0Var != 0) {
                                    tx0Var.setOnVerifiedAge(r6);
                                }
                                by0Var.B(true);
                                by0Var.C0 = false;
                                by0Var.m0 = T.getParentActivity();
                                by0Var.x(T, b3);
                                by0Var.show();
                                l61Var4.setLoading(false);
                                ry0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        i2.addView(l61Var, o6f.t(-1, 48, 7, 2, 29, 2, 14));
        g.show();
        final ry0[] ry0VarArr = {g};
        g.F();
    }

    public static String y0() {
        int i = p0c.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = p0c.t;
        int i4 = i3 / 60;
        return wi6.a0("AutoNightUpdateLocationInfo", null, 2131753766, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final void A0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences e1 = pk7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            hqa.z1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(z2);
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
            oe8 oe8Var = new oe8();
            oe8Var.I = this;
            presentFragment(oe8Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences e12 = pk7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            hqa.m0 = !hqa.m0;
            SharedPreferences.Editor edit3 = pk7.e1().edit();
            edit3.putBoolean("raise_to_speak", hqa.m0);
            edit3.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.m0);
                return;
            }
            return;
        }
        if (i == this.G) {
            hqa.o0 = !hqa.o0;
            SharedPreferences.Editor edit4 = pk7.e1().edit();
            edit4.putBoolean("next_media_on_tap", hqa.o0);
            edit4.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.o0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            hqa.n0 = !hqa.n0;
            SharedPreferences.Editor edit5 = pk7.e1().edit();
            edit5.putBoolean("raise_to_listen", hqa.n0);
            edit5.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.n0);
            }
            if (!hqa.n0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof kxb) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.F) {
                            ((kxb) childAt).setChecked(false);
                        }
                    }
                }
            }
            H0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            hqa.z0 = !hqa.z0;
            SharedPreferences.Editor edit6 = pk7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", hqa.z0);
            edit6.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.z0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            hqa.A0 = !hqa.A0;
            SharedPreferences.Editor edit7 = pk7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", hqa.A0);
            edit7.apply();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.A0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.L) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout i5 = nu9.i(context, 1);
                CharSequence[] charSequenceArr = {wi6.M0(2131751322, "DistanceUnitsAutomatic"), wi6.M0(2131751321, "DistanceUnitsKilometers"), wi6.M0(2131751320, "DistanceUnitsMiles")};
                final int i6 = 0;
                while (i6 < 3) {
                    kd9 kd9Var = new kd9(getParentActivity(), null);
                    float f3 = f2;
                    kd9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                    kd9Var.a(p0c.v0(null, p0c.a7, false), p0c.v0(null, p0c.y5, false));
                    kd9Var.b(charSequenceArr[i6], i6 == hqa.p1);
                    int i7 = p0c.c6;
                    tx9 d0 = p0c.d0(p0c.v0(null, i7, false), 2, -1);
                    n1c M = r1c.M(i7);
                    kd9Var.setBackground(d0);
                    r1c.j(kd9Var, d0, null, M, null);
                    i5.addView(kd9Var);
                    kd9Var.setOnClickListener(new View.OnClickListener(this) { // from class: q0c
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
                                    hqa.p1 = i8;
                                    SharedPreferences.Editor edit8 = pk7.e1().edit();
                                    edit8.putInt("distanceSystemType", hqa.p1);
                                    edit8.apply();
                                    wi6.g0 = null;
                                    themeActivity.T0 = true;
                                    cj9 N = themeActivity.b.N(themeActivity.L);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    hqa.k0 = i8;
                                    SharedPreferences.Editor edit9 = pk7.e1().edit();
                                    edit9.putInt("searchEngineType", hqa.k0);
                                    edit9.apply();
                                    themeActivity.U0 = true;
                                    cj9 N2 = themeActivity.b.N(themeActivity.M);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.M);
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
                alertDialog$Builder.a.S = wi6.M0(2131751319, "DistanceUnitsTitle");
                alertDialog$Builder.n(i5);
                alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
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
                LinearLayout i8 = nu9.i(context, 1);
                ArrayList b4 = x6a.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i9 = 0;
                while (i9 < size) {
                    charSequenceArr2[i9] = ((x6a) b4.get(i9)).a;
                    kd9 kd9Var2 = new kd9(getParentActivity(), null);
                    kd9Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    kd9Var2.a(p0c.v0(null, p0c.a7, false), p0c.v0(null, p0c.y5, false));
                    kd9Var2.b(charSequenceArr2[i9], i9 == hqa.k0);
                    int i10 = p0c.c6;
                    tx9 d02 = p0c.d0(p0c.v0(null, i10, false), 2, -1);
                    n1c M2 = r1c.M(i10);
                    kd9Var2.setBackground(d02);
                    r1c.j(kd9Var2, d02, null, M2, null);
                    i8.addView(kd9Var2);
                    kd9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: q0c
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
                                    hqa.p1 = i82;
                                    SharedPreferences.Editor edit8 = pk7.e1().edit();
                                    edit8.putInt("distanceSystemType", hqa.p1);
                                    edit8.apply();
                                    wi6.g0 = null;
                                    themeActivity.T0 = true;
                                    cj9 N = themeActivity.b.N(themeActivity.L);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    hqa.k0 = i82;
                                    SharedPreferences.Editor edit9 = pk7.e1().edit();
                                    edit9.putInt("searchEngineType", hqa.k0);
                                    edit9.apply();
                                    themeActivity.U0 = true;
                                    cj9 N2 = themeActivity.b.N(themeActivity.M);
                                    if (N2 != null) {
                                        themeActivity.a.t(N2, themeActivity.M);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                            }
                        }
                    });
                    i9++;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder2.a.S = wi6.M0(2131745389, null);
                alertDialog$Builder2.n(i8);
                alertDialog$Builder2.g(wi6.M0(2131752564, "Cancel"), null);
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
                LinearLayout i11 = nu9.i(context, 1);
                kd9 kd9Var3 = new kd9(getParentActivity(), null);
                kd9Var3.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                int i12 = p0c.a7;
                int v0 = p0c.v0(null, i12, false);
                int i13 = p0c.y5;
                kd9Var3.a(v0, p0c.v0(null, i13, false));
                kd9Var3.b(wi6.M0(2131748100, null), !hqa.p0);
                int i14 = p0c.c6;
                tx9 d03 = p0c.d0(p0c.v0(null, i14, false), 2, -1);
                n1c M3 = r1c.M(i14);
                kd9Var3.setBackground(d03);
                r1c.j(kd9Var3, d03, null, M3, null);
                i11.addView(kd9Var3);
                kd9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: r0c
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
                                hqa.p0 = false;
                                hqa.z();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                cj9 N = themeActivity.b.N(themeActivity.N);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                iaf.c(R.raw.permission_request_microphone, 2131746903, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new co9(themeActivity, atomicReference4, (byte) 25));
                                hqa.p0 = true;
                                hqa.z();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                cj9 N2 = themeActivity.b.N(themeActivity.N);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                kd9 kd9Var4 = new kd9(getParentActivity(), null);
                kd9Var4.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                kd9Var4.a(p0c.v0(null, i12, false), p0c.v0(null, i13, false));
                String M0 = wi6.M0(2131748097, null);
                String M02 = wi6.M0(2131748098, null);
                boolean z5 = hqa.p0;
                kd9Var4.a.setText(M0);
                TextView textView = kd9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                kd9Var4.c.a(z5, false);
                tx9 d04 = p0c.d0(p0c.v0(null, i14, false), 2, -1);
                n1c M4 = r1c.M(i14);
                kd9Var4.setBackground(d04);
                r1c.j(kd9Var4, d04, null, M4, null);
                i11.addView(kd9Var4);
                kd9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: r0c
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
                                hqa.p0 = false;
                                hqa.z();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                cj9 N = themeActivity.b.N(themeActivity.N);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                iaf.c(R.raw.permission_request_microphone, 2131746903, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new co9(themeActivity, atomicReference4, (byte) 25));
                                hqa.p0 = true;
                                hqa.z();
                                themeActivity.S0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                cj9 N2 = themeActivity.b.N(themeActivity.N);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = wi6.M0(2131748101, null);
                alertDialog$Builder3.n(i11);
                alertDialog$Builder3.g(wi6.M0(2131752564, "Cancel"), null);
                de deVar3 = alertDialog$Builder3.a;
                atomicReference3.set(deVar3);
                showDialog(deVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            hqa.s0 = !hqa.s0;
            SharedPreferences.Editor edit8 = pk7.e1().edit();
            edit8.putBoolean("direct_share", hqa.s0);
            edit8.apply();
            qva.o(org.telegram.messenger.a.b);
            uz6.e0(znc.t0).p();
            if (view instanceof kxb) {
                ((kxb) view).setChecked(hqa.s0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().j5()) {
                getMessagesController().V4(false);
                if (view instanceof kxb) {
                    ((kxb) view).setChecked(getMessagesController().j5());
                    return;
                }
                return;
            }
            ijb ijbVar = new ijb((Object) this, (Object) view, (byte) 15);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = wi6.M0(2131751769, null);
            alertDialog$Builder4.a.U = wi6.M0(2131751770, null);
            alertDialog$Builder4.j(wi6.M0(2131751773, null), new n2a(this, ijbVar, (byte) 11));
            alertDialog$Builder4.g(wi6.M0(2131752564, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = wi6.M0(2131744846, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{wi6.M0(2131751556, "Default"), wi6.M0(2131744842, "SortFirstName"), wi6.M0(2131744841, "SortLastName")}, new qx3(this, i, b3));
                    alertDialog$Builder5.g(wi6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!wi6.a0 || f > bm.M(76.0f)) && (wi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                iy7 iy7Var = (iy7) view;
                if (p0c.o == 0) {
                    p0c.o = 2;
                    iy7Var.setChecked(true);
                } else {
                    p0c.o = 0;
                    iy7Var.setChecked(false);
                }
                p0c.u1();
                p0c.B(true);
                boolean z6 = p0c.o != 0;
                String A0 = z6 ? p0c.A0() : wi6.M0(2131753769, "AutoNightThemeOff");
                if (z6) {
                    int i15 = p0c.o;
                    A0 = ho4.x(i15 == 1 ? wi6.M0(2131753773, "AutoNightScheduled") : i15 == 3 ? wi6.M0(2131753772, "AutoNightSystemDefault") : wi6.M0(2131753782, "AutoNightAdaptive"), " ", A0);
                }
                iy7Var.b(wi6.M0(2131753770, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!wi6.a0 || f > bm.M(76.0f)) && (wi6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                    presentFragment(new ubd(null));
                    return;
                }
                iy7 iy7Var2 = (iy7) view;
                pk7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
                if (tL_webBrowserSettings != null) {
                    messagesController.M5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                iy7Var2.setChecked(getMessagesController().T2());
                return;
            }
            if (i == this.S) {
                if (p0c.o != 0) {
                    p0c.o = 0;
                    H0(true);
                    p0c.B(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (p0c.o != 1) {
                    p0c.o = 1;
                    if (p0c.p) {
                        I0(null, true);
                    }
                    H0(true);
                    p0c.B(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (p0c.o != 2) {
                    p0c.o = 2;
                    H0(true);
                    p0c.B(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (p0c.o != 3) {
                    p0c.o = 3;
                    H0(true);
                    p0c.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z7 = !p0c.p;
                p0c.p = z7;
                ((kxb) view).setChecked(z7);
                H0(true);
                if (p0c.p) {
                    I0(null, true);
                }
                p0c.B(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = p0c.r;
                    i3 = i2 / 60;
                } else {
                    i2 = p0c.s;
                    i3 = i2 / 60;
                }
                int i16 = i2 - (i3 * 60);
                final fzb fzbVar = (fzb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: s0c
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                        int i19 = (i17 * 60) + i18;
                        int i20 = ThemeActivity.this.b0;
                        int i21 = i;
                        fzb fzbVar2 = fzbVar;
                        if (i21 == i20) {
                            p0c.r = i19;
                            fzbVar2.c(wi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        } else {
                            p0c.s = i19;
                            fzbVar2.c(wi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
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
                presentFragment(new m0b());
            } else if (i == this.liteModeRow) {
                presentFragment(new vf6());
            }
        }
    }

    public final /* synthetic */ int B0() {
        return this.sensitiveContentRow;
    }

    public final void C0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        bi9 bi9Var = this.b;
        if (bi9Var == null || !bi9Var.H || (f0Var = this.a) == null) {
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
        k1c k1cVar;
        int i2;
        int i3;
        cj9 N;
        int i4 = this.m0;
        if (i4 != i) {
            this.m0 = i;
            kx0 kx0Var = new kx0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            bi9 bi9Var = this.b;
            if (bi9Var != null && (i3 = this.textSizeRow) >= 0 && (N = bi9Var.N(i3)) != null) {
                View view = N.a;
                if (view instanceof k1c) {
                    k1cVar = (k1c) view;
                    if (z || k1cVar == null) {
                        kx0Var.run();
                        if (k1cVar != null) {
                            k1cVar.b();
                        }
                    } else {
                        k1cVar.a(f, kx0Var);
                    }
                    if (this.a != null || (i2 = this.l0) < 0) {
                    }
                    cj9 N2 = this.b.N(i2);
                    if (N2 != null) {
                        View view2 = N2.a;
                        if (view2 instanceof g1c) {
                            g1c g1cVar = (g1c) view2;
                            int i5 = this.m0;
                            g1cVar.d(wi6.M0(i5 == 1 ? 2131748134 : i5 == 2 ? 2131748136 : 2131748138, null), true);
                            return;
                        }
                    }
                    this.a.g(this.l0);
                    return;
                }
            }
            k1cVar = null;
            if (z) {
            }
            kx0Var.run();
            if (k1cVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean E0(int i, boolean z) {
        if (i == hqa.V0) {
            return false;
        }
        hqa.V0 = i;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("bubbleRadius", hqa.V0);
        edit.commit();
        cj9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof k1c) {
                k1c k1cVar = (k1c) view;
                yd2[] cells = k1cVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                k1cVar.invalidate();
            }
        }
        cj9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof a1c) {
                a1c a1cVar = (a1c) view2;
                if (z) {
                    a1cVar.requestLayout();
                } else {
                    a1cVar.invalidate();
                }
            }
        }
        G0();
        return true;
    }

    public final boolean F0(int i) {
        if (i != hqa.T0) {
            hqa.T0 = i;
            hqa.U0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", hqa.T0);
                edit.commit();
                p0c.N();
                cj9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof k1c) {
                        yd2[] cells = ((k1c) view).a.getCells();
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
        j0c j0cVar;
        if (this.s == null) {
            return;
        }
        o0c B0 = p0c.B0();
        n0c i = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = bm.S1() ? 18 : 16;
        o0c B02 = p0c.B0();
        if (hqa.T0 == i2 && hqa.V0 == 17 && B02.T && B02.Z == p0c.n && (i == null || (j0cVar = i.y) == null || "d".equals(j0cVar.c))) {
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
        int size = p0c.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            o0c o0cVar = (o0c) p0c.F.get(i8);
            if (b == 0 || b == 3 || ((o0cVar.b != null || o0cVar.o()) && ((tL_theme = o0cVar.G) == null || tL_theme.document != null))) {
                if (o0cVar.b != null) {
                    arrayList2.add(o0cVar);
                } else {
                    arrayList.add(o0cVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new jla((byte) 13));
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
            boolean z2 = p0c.B0().X != 0;
            this.w = z2;
            e1c e1cVar = this.c;
            if (e1cVar != null) {
                e1cVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.O0;
                this.O0 = i11 + 1;
                this.v0 = i11;
            }
            int i12 = this.O0;
            this.O0 = i12 + 1;
            this.p0 = i12;
            o0c B0 = p0c.B0();
            n0c i13 = B0.i(false);
            ArrayList arrayList3 = B0.c0;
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
            if (DictationAsr.Z()) {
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
            if (hqa.n0) {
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
            int i25 = p0c.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.O0 = i26;
                this.Y = i22 + 2;
                if (p0c.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.O0 = i24;
                    this.a0 = i22 + 4;
                    if (p0c.o != 0) {
                        this.h0 = i24;
                        this.O0 = i24 + 2;
                        this.t0 = i24 + 1;
                        boolean z3 = p0c.J.X != 0;
                        this.w = z3;
                        e1c e1cVar2 = this.c;
                        if (e1cVar2 != null) {
                            e1cVar2.setDrawDivider(z3);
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
                    if (p0c.o != 0) {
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
                if (p0c.o != 0) {
                }
            }
        }
        e1c e1cVar3 = this.c;
        if (e1cVar3 != null) {
            int width = this.b.getWidth();
            int i29 = e1cVar3.o3;
            org.telegram.ui.Cells.e eVar = e1cVar3.k3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (e1cVar3.j3 != (e1cVar3.n3 == 1 ? p0c.J : p0c.B0())) {
                    e1cVar3.I1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.Q0) != (i3 = p0c.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        lh9 lh9Var = (lh9) this.b.N(i32);
                        if (lh9Var != null) {
                            View view = lh9Var.a;
                            if (view instanceof w3c) {
                                ((w3c) view).setTypeChecked(i32 == p0c.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = p0c.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.Q0;
                        if (i34 == 0) {
                            this.a.p(i31, this.O0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, p0c.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, p0c.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.Q0;
                        if (i35 == 0) {
                            this.a.p(i31, this.O0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, p0c.p ? 4 : 5);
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
                            this.a.q(i31, p0c.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.R0;
                    boolean z5 = p0c.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, p0c.p ? 2 : 3);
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
            this.R0 = p0c.p;
            this.Q0 = p0c.o;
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
        lh9 lh9Var;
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
                    int i = p0c.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, p0c.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = wi6.M0(2131749219, "GpsDisabledAlertText");
                    alertDialog$Builder.j(wi6.M0(2131751762, "ConnectingToProxyEnable"), new y0c(this, b));
                    alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    zf4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.P0) {
                    }
                    if (location2 == null) {
                    }
                    p0c.x = location2.getLatitude();
                    p0c.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(p0c.x, p0c.y);
                    p0c.v = calculateSunriseSunset[0];
                    p0c.t = calculateSunriseSunset[1];
                    p0c.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    p0c.u = calendar.get(5);
                    Utilities.e.b(new x0c(this, b2));
                    lh9Var = (lh9) this.b.N(this.a0);
                    if (lh9Var != null) {
                    }
                    if (p0c.p) {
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
                    zf4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.W0);
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        p0c.x = location2.getLatitude();
        p0c.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(p0c.x, p0c.y);
        p0c.v = calculateSunriseSunset2[0];
        p0c.t = calculateSunriseSunset2[1];
        p0c.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        p0c.u = calendar2.get(5);
        Utilities.e.b(new x0c(this, b2));
        lh9Var = (lh9) this.b.N(this.a0);
        if (lh9Var != null) {
            View view = lh9Var.a;
            if (view instanceof wxb) {
                ((wxb) view).setText(y0());
            }
        }
        if (p0c.p || p0c.o != 1) {
            return;
        }
        p0c.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.X5));
        hashSet.add(Integer.valueOf(p0c.dd));
        hashSet.add(Integer.valueOf(p0c.xb));
        hashSet.add(Integer.valueOf(p0c.wb));
        hashSet.add(Integer.valueOf(p0c.vb));
        hashSet.add(Integer.valueOf(p0c.ub));
        hashSet.add(Integer.valueOf(p0c.Qc));
        hashSet.add(Integer.valueOf(p0c.na));
        hashSet.add(Integer.valueOf(p0c.nb));
        hashSet.add(Integer.valueOf(p0c.mb));
        hashSet.add(Integer.valueOf(p0c.qb));
        hashSet.add(Integer.valueOf(p0c.pb));
        hashSet.add(Integer.valueOf(p0c.ob));
        hashSet.add(Integer.valueOf(p0c.lb));
        hashSet.add(Integer.valueOf(p0c.Oc));
        hashSet.add(Integer.valueOf(p0c.la));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.Cj));
        hashSet.add(Integer.valueOf(p0c.Ej));
        hashSet.add(Integer.valueOf(p0c.vi));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.C6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.Z0 = !p0c.i1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        dxa dxaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            dxaVar.setTitle(wi6.M0(2131752853, "BrowseThemes"));
            jxa D = this.simpleActionBar.D();
            cd9 cd9Var = new cd9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
            this.X0 = cd9Var;
            if (this.Z0) {
                cd9Var.I(cd9Var.e[0] - 1);
            } else {
                cd9Var.I(0);
            }
            cd9 cd9Var2 = this.X0;
            cd9Var2.h = true;
            D.getClass();
            this.s = D.b(5, 0, null, cd9Var2, bm.M(48.0f), null);
        } else if (b2 == 0) {
            dxaVar.setTitle(wi6.M0(2131752166, "ChatSettings"));
            kxa a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(wi6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, wi6.M0(2131745010, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, wi6.M0(2131751175, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, wi6.M0(2131751665, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, wi6.M0(2131743625, "ThemeResetToDefaults"));
            if (getMessagesController().g5 == null) {
                getMessagesController().R0(new gr9(this, (byte) 25));
            }
        } else {
            dxaVar.setTitle(wi6.M0(2131753770, null));
        }
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new z0c(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.b = bi9Var;
        bi9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new cc6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((qe3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, o6f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new n2a(this, context, (byte) 12));
        if (b2 == 0) {
            qe3 qe3Var = new qe3();
            qe3Var.n(350L);
            qe3Var.o(a73.h);
            qe3Var.C = false;
            qe3Var.m = false;
            this.b.setItemAnimator(qe3Var);
        }
        if (this.Y0) {
            H0(false);
            this.Y0 = false;
            this.b.B0(this.a.e.O0 - 1);
            bm.h3(new x0c(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        de deVar;
        int i4;
        int i5;
        if (i == xw7.D4) {
            I0(null, true);
            return;
        }
        if (i == xw7.H4 || i == xw7.q4) {
            bi9 bi9Var = this.b;
            if (bi9Var != null) {
                bi9Var.n1();
            }
            G0();
            return;
        }
        if (i == xw7.Z5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == xw7.y4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.v0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == xw7.w4) {
            H0(true);
            return;
        }
        if (i == xw7.N2) {
            o0c o0cVar = (o0c) objArr[0];
            n0c n0cVar = (n0c) objArr[1];
            if (o0cVar == this.h && n0cVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().P2);
                sb.append("/addtheme/");
                sb.append((n0cVar != null ? n0cVar.r : o0cVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new tpa(getParentActivity(), null, sb2, false, sb2, false, null));
                de deVar2 = this.r;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == xw7.O2) {
            o0c o0cVar2 = (o0c) objArr[0];
            n0c n0cVar2 = (n0c) objArr[1];
            if (o0cVar2 == this.h && n0cVar2 == this.n && (deVar = this.r) == null) {
                deVar.dismiss();
                return;
            }
            return;
        }
        if (i == xw7.A4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (o0c) objArr[0];
            this.n = (n0c) objArr[1];
            de deVar3 = new de(3, null, getParentActivity());
            this.r = deVar3;
            deVar3.j0 = true;
            showDialog(deVar3, new qk8(this, (byte) 12));
            return;
        }
        if (i != xw7.B4) {
            if (i == xw7.c5) {
                int i6 = this.u0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == xw7.Z3 || i == xw7.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        G0();
        if (this.f == 3) {
            boolean i1 = p0c.i1();
            boolean z = !i1;
            if (this.Z0 != z) {
                this.Z0 = z;
                cd9 cd9Var = this.X0;
                cd9Var.L(!i1 ? cd9Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.u0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof sf3) {
                        ((sf3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.b, 16, new Class[]{fzb.class, kxb.class, jm5.class, i01.class, w3c.class, k1c.class, a1c.class, d1c.class, iy7.class, org.telegram.ui.Cells.f.class, f1c.class, gxb.class, sd8.class, ysb.class, sf3.class, os.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
        int i = p0c.k6;
        arrayList.add(new t1c(this.b, 0, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.b, 0, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.G6;
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        int i3 = p0c.H6;
        arrayList.add(new t1c(this.b, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.b, 0, new Class[]{d1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.a7));
        arrayList.add(new t1c(this.b, 0, new Class[]{d1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b7));
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.b, 0, new Class[]{iy7.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Pc));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Fd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Lb));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Nb));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Jd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ob));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ld));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Qb));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Yd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.dc));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Zd));
        arrayList.add(new t1c(this.b, 0, new Class[]{k1c.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Yb));
        int i4 = p0c.B6;
        arrayList.add(new t1c(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (s1c) null, i4));
        int i5 = p0c.C6;
        arrayList.add(new t1c(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (s1c) null, i5));
        arrayList.addAll(sdf.a(new b20(this, (byte) 21), i4, p0c.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.e().b(this, xw7.D4);
        xw7.e().b(this, xw7.H4);
        xw7.e().b(this, xw7.w4);
        xw7.e().b(this, xw7.y4);
        xw7.e().b(this, xw7.q4);
        xw7.e().b(this, xw7.A4);
        xw7.e().b(this, xw7.B4);
        xw7.e().b(this, xw7.c5);
        getNotificationCenter().b(this, xw7.W3);
        getNotificationCenter().b(this, xw7.Z3);
        getNotificationCenter().b(this, xw7.N2);
        getNotificationCenter().b(this, xw7.O2);
        getNotificationCenter().b(this, xw7.Z5);
        if (this.f == 0) {
            p0c.k1(this.currentAccount, true);
            p0c.C(true);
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
        xw7.e().n(this, xw7.D4);
        xw7.e().n(this, xw7.H4);
        xw7.e().n(this, xw7.w4);
        xw7.e().n(this, xw7.y4);
        xw7.e().n(this, xw7.q4);
        xw7.e().n(this, xw7.A4);
        xw7.e().n(this, xw7.B4);
        xw7.e().n(this, xw7.c5);
        getNotificationCenter().n(this, xw7.W3);
        getNotificationCenter().n(this, xw7.Z3);
        getNotificationCenter().n(this, xw7.N2);
        getNotificationCenter().n(this, xw7.O2);
        getNotificationCenter().n(this, xw7.Z5);
        p0c.u1();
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
            bm.Z2(getParentActivity(), this.classGuid);
            bm.k3(getParentActivity(), this.classGuid);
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
        String M0 = wi6.M0(2131747920, "NewTheme");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131751667, "CreateNewThemeAlert");
        alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
        alertDialog$Builder.j(wi6.M0(2131751659, "CreateTheme"), new y0c(this, (byte) 1));
        showDialog(deVar);
    }

    public final void x0() {
        o0c B0 = p0c.B0();
        presentFragment(new k3c(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void z0(ijb ijbVar) {
        Activity parentActivity = getParentActivity();
        J0(this.currentAccount, getResourceProvider(), new co9(this, ijbVar, (byte) 26), parentActivity);
    }
}
