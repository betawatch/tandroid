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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements r28 {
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
    public final nq6 Y0;
    public int Z;
    public final nq6 Z0;
    public f0 a;
    public int a0;
    public vi9 a1;
    private int appIconSelectorRow;
    public un9 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public s7c c;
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
    public c7c h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public b7c n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public ef r;
    public int r0;
    private int raiseToListenRow;
    public c4b s;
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
    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public c7c d;
        public b7c e;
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
            float M = cn.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(cn.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(v28.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (cn.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, cn.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (cn.M(7.0f) * this.c), measuredHeight, cn.M(2.0f), paint);
                canvas.drawCircle((cn.M(7.0f) * this.c) + measuredWidth, measuredHeight, cn.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * cn.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(uo6.M0(2131751938, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(62.0f), TLObject.FLAG_30));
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
        this.p0 = xwa.B0 ? 1 : 0;
        byte b = 2;
        this.Y0 = new nq6(this, b);
        this.Z0 = new nq6(this, b);
        this.f = i;
        O0(true);
    }

    public static String F0() {
        int i = d7c.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = d7c.t;
        int i4 = i3 / 60;
        return uo6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final z6c z6cVar, final cxc cxcVar, final Context context) {
        final cq7 w1 = cq7.w1(i);
        final String str = w1.r4.e3.f;
        String str2 = w1.r4.f3.f;
        final int f = w1.r4.U0.f();
        if (TextUtils.isEmpty(str) || !w1.r4.l.f) {
            cxcVar.a(Boolean.TRUE);
            return;
        }
        h01 h = hd9.h(1, z6cVar, context, false);
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        h.Q = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(80.0f);
        int i2 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i2, z6cVar));
        b8c M2 = f8c.M(i2);
        frameLayout.setBackground(I);
        f8c.j(frameLayout, I, M2, null, z6cVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, eff.e(50, 50, 17));
        j.addView(frameLayout, eff.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = d7c.d5;
        TextView b = eof.b(context, 20.0f, i3, true, z6cVar);
        b.setText(uo6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, eff.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = eof.b(context, 14.0f, i3, false, z6cVar);
        b2.setText(cn.W2(uo6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, eff.t(-1, -2, 7, 24, 0, 24, 0));
        final d81 d81Var = new d81(z6cVar, context, true);
        d81Var.i(uo6.M0(2131754298, null), false, true);
        d81Var.setOnClickListener(new View.OnClickListener() { // from class: h7c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final d81 d81Var2 = d81.this;
                if (d81Var2.U) {
                    return;
                }
                d81Var2.setLoading(true);
                final cq7 cq7Var = w1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final z6c z6cVar2 = z6cVar;
                final int i5 = f;
                final cxc cxcVar2 = cxcVar;
                final h01[] h01VarArr = r9;
                zif.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new cxc() { // from class: i7c
                    @Override // cxc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final d81 d81Var3 = d81.this;
                        if (!booleanValue) {
                            d81Var3.setLoading(false);
                            return;
                        }
                        final cq7 cq7Var2 = cq7Var;
                        kvc e2 = cq7Var2.e2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final z6c z6cVar3 = z6cVar2;
                        final int i7 = i5;
                        final cxc cxcVar3 = cxcVar2;
                        final h01[] h01VarArr2 = h01VarArr;
                        e2.a(str3, null, new cxc() { // from class: j7c
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [k7c, zwc] */
                            @Override // cxc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                d81 d81Var4 = d81.this;
                                if (l == null) {
                                    d81Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User b22 = cq7Var2.b2(l);
                                if (b22 == null) {
                                    d81Var4.setLoading(false);
                                    return;
                                }
                                e T = LaunchActivity.T();
                                if (T == null) {
                                    d81Var4.setLoading(false);
                                    return;
                                }
                                amd b3 = amd.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                final rz0 rz0Var = new rz0(context3, z6cVar3);
                                final int i8 = i7;
                                final cxc cxcVar4 = cxcVar3;
                                ?? r6 = new zwc() { // from class: k7c
                                    @Override // zwc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        rz0Var.m(false);
                                        cxcVar4.a(Boolean.valueOf(booleanValue2));
                                        e T2 = LaunchActivity.T();
                                        if (!booleanValue2 || T2 == null) {
                                            return;
                                        }
                                        yw2.v(null, 2131754294, b61.b0(T2), R.raw.contact_check, 36);
                                    }
                                };
                                rz0Var.P0 = r6;
                                jz0 jz0Var = rz0Var.H;
                                if (jz0Var != 0) {
                                    jz0Var.setOnVerifiedAge(r6);
                                }
                                rz0Var.B(true);
                                rz0Var.F0 = false;
                                rz0Var.p0 = T.getParentActivity();
                                rz0Var.x(T, b3);
                                rz0Var.show();
                                d81Var4.setLoading(false);
                                h01VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(d81Var, eff.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final h01[] h01VarArr = {h};
        h.E();
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131747892, "NewTheme");
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(uo6.M0(2131751626, "CreateTheme"), new m7c(this, (byte) 1));
        showDialog(efVar);
    }

    public final void E0() {
        c7c B0 = d7c.B0();
        presentFragment(new y9c(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void G0(epb epbVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new ut9(this, epbVar, (byte) 26), parentActivity);
    }

    public final void H0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.R) {
            SharedPreferences g1 = cq7.g1();
            boolean z = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            xwa.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(z2);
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
            ck8 ck8Var = new ck8();
            ck8Var.L = this;
            presentFragment(ck8Var);
            return;
        }
        if (i == this.K) {
            SharedPreferences g12 = cq7.g1();
            boolean z3 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.I) {
            xwa.m0 = !xwa.m0;
            SharedPreferences.Editor edit3 = cq7.g1().edit();
            edit3.putBoolean("raise_to_speak", xwa.m0);
            edit3.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.m0);
                return;
            }
            return;
        }
        if (i == this.J) {
            xwa.o0 = !xwa.o0;
            SharedPreferences.Editor edit4 = cq7.g1().edit();
            edit4.putBoolean("next_media_on_tap", xwa.o0);
            edit4.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.o0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            xwa.n0 = !xwa.n0;
            SharedPreferences.Editor edit5 = cq7.g1().edit();
            edit5.putBoolean("raise_to_listen", xwa.n0);
            edit5.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.n0);
            }
            if (!xwa.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof a4c) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((a4c) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            xwa.z0 = !xwa.z0;
            SharedPreferences.Editor edit6 = cq7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", xwa.z0);
            edit6.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.z0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            xwa.A0 = !xwa.A0;
            SharedPreferences.Editor edit7 = cq7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", xwa.A0);
            edit7.apply();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.A0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.O) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout j = hd9.j(context, 1);
                CharSequence[] charSequenceArr = {uo6.M0(2131751289, "DistanceUnitsAutomatic"), uo6.M0(2131751288, "DistanceUnitsKilometers"), uo6.M0(2131751287, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    dj9 dj9Var = new dj9(getParentActivity(), null);
                    float f3 = f2;
                    dj9Var.setPadding(cn.M(f2), 0, cn.M(f3), 0);
                    dj9Var.a(d7c.v0(null, d7c.a7, false), d7c.v0(null, d7c.y5, false));
                    dj9Var.b(charSequenceArr[i5], i5 == xwa.o1);
                    int i6 = d7c.c6;
                    k3a d0 = d7c.d0(d7c.v0(null, i6, false), 2, -1);
                    b8c M = f8c.M(i6);
                    dj9Var.setBackground(d0);
                    f8c.j(dj9Var, d0, null, M, null);
                    j.addView(dj9Var);
                    dj9Var.setOnClickListener(new View.OnClickListener(this) { // from class: e7c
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
                                    xwa.o1 = i7;
                                    SharedPreferences.Editor edit8 = cq7.g1().edit();
                                    edit8.putInt("distanceSystemType", xwa.o1);
                                    edit8.apply();
                                    uo6.g0 = null;
                                    themeActivity.W0 = true;
                                    vo9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    xwa.k0 = i7;
                                    SharedPreferences.Editor edit9 = cq7.g1().edit();
                                    edit9.putInt("searchEngineType", xwa.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    vo9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder.a.V = uo6.M0(2131751286, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                ef efVar = alertDialog$Builder.a;
                atomicReference.set(efVar);
                showDialog(efVar);
                return;
            }
            return;
        }
        if (i == this.P) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout j2 = hd9.j(context, 1);
                ArrayList b4 = hda.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((hda) b4.get(i7)).a;
                    dj9 dj9Var2 = new dj9(getParentActivity(), null);
                    dj9Var2.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                    dj9Var2.a(d7c.v0(null, d7c.a7, false), d7c.v0(null, d7c.y5, false));
                    dj9Var2.b(charSequenceArr2[i7], i7 == xwa.k0);
                    int i8 = d7c.c6;
                    k3a d02 = d7c.d0(d7c.v0(null, i8, false), 2, -1);
                    b8c M2 = f8c.M(i8);
                    dj9Var2.setBackground(d02);
                    f8c.j(dj9Var2, d02, null, M2, null);
                    j2.addView(dj9Var2);
                    dj9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: e7c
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
                                    xwa.o1 = i72;
                                    SharedPreferences.Editor edit8 = cq7.g1().edit();
                                    edit8.putInt("distanceSystemType", xwa.o1);
                                    edit8.apply();
                                    uo6.g0 = null;
                                    themeActivity.W0 = true;
                                    vo9 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    xwa.k0 = i72;
                                    SharedPreferences.Editor edit9 = cq7.g1().edit();
                                    edit9.putInt("searchEngineType", xwa.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    vo9 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder2.a.V = uo6.M0(2131745361, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(uo6.M0(2131752532, "Cancel"), null);
                ef efVar2 = alertDialog$Builder2.a;
                atomicReference2.set(efVar2);
                showDialog(efVar2);
                return;
            }
            return;
        }
        if (i == this.Q) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout j3 = hd9.j(context, 1);
                dj9 dj9Var3 = new dj9(getParentActivity(), null);
                dj9Var3.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                int i9 = d7c.a7;
                int v0 = d7c.v0(null, i9, false);
                int i10 = d7c.y5;
                dj9Var3.a(v0, d7c.v0(null, i10, false));
                dj9Var3.b(uo6.M0(2131748072, null), !xwa.p0);
                int i11 = d7c.c6;
                k3a d03 = d7c.d0(d7c.v0(null, i11, false), 2, -1);
                b8c M3 = f8c.M(i11);
                dj9Var3.setBackground(d03);
                f8c.j(dj9Var3, d03, null, M3, null);
                j3.addView(dj9Var3);
                dj9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: f7c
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
                                xwa.p0 = false;
                                xwa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                vo9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                zif.c(R.raw.permission_request_microphone, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new ut9(themeActivity, atomicReference4, (byte) 25));
                                xwa.p0 = true;
                                xwa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                vo9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                dj9 dj9Var4 = new dj9(getParentActivity(), null);
                dj9Var4.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
                dj9Var4.a(d7c.v0(null, i9, false), d7c.v0(null, i10, false));
                String M0 = uo6.M0(2131748069, null);
                String M02 = uo6.M0(2131748070, null);
                boolean z5 = xwa.p0;
                dj9Var4.a.setText(M0);
                TextView textView = dj9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                dj9Var4.c.a(z5, false);
                k3a d04 = d7c.d0(d7c.v0(null, i11, false), 2, -1);
                b8c M4 = f8c.M(i11);
                dj9Var4.setBackground(d04);
                f8c.j(dj9Var4, d04, null, M4, null);
                j3.addView(dj9Var4);
                dj9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: f7c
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
                                xwa.p0 = false;
                                xwa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                vo9 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                zif.c(R.raw.permission_request_microphone, 2131746875, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new ut9(themeActivity, atomicReference4, (byte) 25));
                                xwa.p0 = true;
                                xwa.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                vo9 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.V = uo6.M0(2131748073, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(uo6.M0(2131752532, "Cancel"), null);
                ef efVar3 = alertDialog$Builder3.a;
                atomicReference3.set(efVar3);
                showDialog(efVar3);
                return;
            }
            return;
        }
        if (i == this.H) {
            xwa.s0 = !xwa.s0;
            SharedPreferences.Editor edit8 = cq7.g1().edit();
            edit8.putBoolean("direct_share", xwa.s0);
            edit8.apply();
            g2b.o(org.telegram.messenger.a.b);
            i57.e0(yuc.w0).p();
            if (view instanceof a4c) {
                ((a4c) view).setChecked(xwa.s0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().m5()) {
                getMessagesController().Y4(false);
                if (view instanceof a4c) {
                    ((a4c) view).setChecked(getMessagesController().m5());
                    return;
                }
                return;
            }
            epb epbVar = new epb(this, view, (byte) 25);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.V = uo6.M0(2131751736, null);
            alertDialog$Builder4.a.X = uo6.M0(2131751737, null);
            alertDialog$Builder4.j(uo6.M0(2131751740, null), new l8a((Object) this, (Object) epbVar, (byte) 12));
            alertDialog$Builder4.g(uo6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.T) {
            if (i == this.U) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.V = uo6.M0(2131744818, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{uo6.M0(2131751523, "Default"), uo6.M0(2131744814, "SortFirstName"), uo6.M0(2131744813, "SortLastName")}, new h14(this, i, b3));
                    alertDialog$Builder5.g(uo6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!uo6.a0 || f > cn.M(76.0f)) && (uo6.a0 || f < view.getMeasuredWidth() - cn.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                g48 g48Var = (g48) view;
                if (d7c.o == 0) {
                    d7c.o = 2;
                    g48Var.setChecked(true);
                } else {
                    d7c.o = 0;
                    g48Var.setChecked(false);
                }
                d7c.v1();
                d7c.B(true);
                boolean z6 = d7c.o != 0;
                String A0 = z6 ? d7c.A0() : uo6.M0(2131753737, "AutoNightThemeOff");
                if (z6) {
                    int i12 = d7c.o;
                    A0 = jz6.n(i12 == 1 ? uo6.M0(2131753741, "AutoNightScheduled") : i12 == 3 ? uo6.M0(2131753740, "AutoNightSystemDefault") : uo6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                }
                g48Var.b(uo6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!uo6.a0 || f > cn.M(76.0f)) && (uo6.a0 || f < view.getMeasuredWidth() - cn.M(76.0f))) {
                    presentFragment(new akd(null));
                    return;
                }
                g48 g48Var2 = (g48) view;
                cq7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.w5;
                if (tL_webBrowserSettings != null) {
                    messagesController.P5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                g48Var2.setChecked(getMessagesController().W2());
                return;
            }
            if (i == this.V) {
                if (d7c.o != 0) {
                    d7c.o = 0;
                    O0(true);
                    d7c.B(false);
                    return;
                }
                return;
            }
            if (i == this.W) {
                if (d7c.o != 1) {
                    d7c.o = 1;
                    if (d7c.p) {
                        P0(null, true);
                    }
                    O0(true);
                    d7c.B(false);
                    return;
                }
                return;
            }
            if (i == this.X) {
                if (d7c.o != 2) {
                    d7c.o = 2;
                    O0(true);
                    d7c.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                if (d7c.o != 3) {
                    d7c.o = 3;
                    O0(true);
                    d7c.B(false);
                    return;
                }
                return;
            }
            if (i == this.b0) {
                boolean z7 = !d7c.p;
                d7c.p = z7;
                ((a4c) view).setChecked(z7);
                O0(true);
                if (d7c.p) {
                    P0(null, true);
                }
                d7c.B(false);
                return;
            }
            if (i == this.e0 || i == this.f0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.e0) {
                    i2 = d7c.r;
                    i3 = i2 / 60;
                } else {
                    i2 = d7c.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final u5c u5cVar = (u5c) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: g7c
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.e0;
                        int i18 = i;
                        u5c u5cVar2 = u5cVar;
                        if (i18 == i17) {
                            d7c.r = i16;
                            u5cVar2.c(uo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            d7c.s = i16;
                            u5cVar2.c(uo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
                presentFragment(new h7b());
            } else if (i == this.liteModeRow) {
                presentFragment(new ul6());
            }
        }
    }

    public final /* synthetic */ int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        un9 un9Var = this.b;
        if (un9Var == null || !un9Var.K || (f0Var = this.a) == null) {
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

    /* JADX WARN: Removed duplicated region for block: B:43:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(float f, int i) {
        y7c y7cVar;
        int i2;
        int i3;
        vo9 N;
        int i4 = this.p0;
        if (i4 != i) {
            this.p0 = i;
            az0 az0Var = new az0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            un9 un9Var = this.b;
            if (un9Var != null && (i3 = this.textSizeRow) >= 0 && (N = un9Var.N(i3)) != null) {
                View view = N.a;
                if (view instanceof y7c) {
                    y7cVar = (y7c) view;
                    if (z || y7cVar == null) {
                        az0Var.run();
                        if (y7cVar != null) {
                            y7cVar.b();
                        }
                    } else {
                        y7cVar.a(f, az0Var);
                    }
                    if (this.a != null || (i2 = this.o0) < 0) {
                    }
                    vo9 N2 = this.b.N(i2);
                    if (N2 != null) {
                        View view2 = N2.a;
                        if (view2 instanceof u7c) {
                            ((u7c) view2).d(uo6.M0(this.p0 == 1 ? 2131748106 : 2131748108, null), true);
                            return;
                        }
                    }
                    this.a.g(this.o0);
                    return;
                }
            }
            y7cVar = null;
            if (z) {
            }
            az0Var.run();
            if (y7cVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean L0(int i, boolean z) {
        if (i == xwa.U0) {
            return false;
        }
        xwa.U0 = i;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putInt("bubbleRadius", xwa.U0);
        edit.commit();
        vo9 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof y7c) {
                y7c y7cVar = (y7c) view;
                dg2[] cells = y7cVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                y7cVar.invalidate();
            }
        }
        vo9 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof o7c) {
                o7c o7cVar = (o7c) view2;
                if (z) {
                    o7cVar.requestLayout();
                } else {
                    o7cVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != xwa.S0) {
            xwa.S0 = i;
            xwa.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", xwa.S0);
                edit.commit();
                d7c.N();
                vo9 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof y7c) {
                        dg2[] cells = ((y7c) view).a.getCells();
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
        y6c y6cVar;
        if (this.s == null) {
            return;
        }
        c7c B0 = d7c.B0();
        b7c i = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = cn.S1() ? 18 : 16;
        c7c B02 = d7c.B0();
        if (xwa.S0 == i2 && xwa.U0 == 17 && B02.W && B02.c0 == d7c.n && (i == null || (y6cVar = i.y) == null || "d".equals(y6cVar.c))) {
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
        int size = d7c.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            c7c c7cVar = (c7c) d7c.F.get(i8);
            if (b == 0 || b == 3 || ((c7cVar.b != null || c7cVar.o()) && ((tL_theme = c7cVar.J) == null || tL_theme.document != null))) {
                if (c7cVar.b != null) {
                    arrayList2.add(c7cVar);
                } else {
                    arrayList.add(c7cVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new zea((byte) 17));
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
            boolean z2 = d7c.B0().a0 != 0;
            this.w = z2;
            s7c s7cVar = this.c;
            if (s7cVar != null) {
                s7cVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.R0;
                this.R0 = i11 + 1;
                this.y0 = i11;
            }
            int i12 = this.R0;
            this.R0 = i12 + 1;
            this.s0 = i12;
            c7c B0 = d7c.B0();
            b7c i13 = B0.i(false);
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
            if (xwa.n0) {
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
            TL_account.contentSettings contentsettings = getMessagesController().k5;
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
            int i25 = d7c.o;
            if (i25 == 1) {
                this.a0 = i24;
                int i26 = i22 + 3;
                this.R0 = i26;
                this.b0 = i22 + 2;
                if (d7c.p) {
                    this.c0 = i26;
                    i24 = i22 + 5;
                    this.R0 = i24;
                    this.d0 = i22 + 4;
                    if (d7c.o != 0) {
                        this.k0 = i24;
                        this.R0 = i24 + 2;
                        this.w0 = i24 + 1;
                        boolean z3 = d7c.J.a0 != 0;
                        this.w = z3;
                        s7c s7cVar2 = this.c;
                        if (s7cVar2 != null) {
                            s7cVar2.setDrawDivider(z3);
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
                    if (d7c.o != 0) {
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
                if (d7c.o != 0) {
                }
            }
        }
        s7c s7cVar3 = this.c;
        if (s7cVar3 != null) {
            int width = this.b.getWidth();
            int i29 = s7cVar3.r3;
            org.telegram.ui.Cells.e eVar = s7cVar3.n3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (s7cVar3.m3 != (s7cVar3.q3 == 1 ? d7c.J : d7c.B0())) {
                    s7cVar3.J1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.T0) != (i3 = d7c.o) && i2 != -1) {
                int i30 = this.Z;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        en9 en9Var = (en9) this.b.N(i32);
                        if (en9Var != null) {
                            View view = en9Var.a;
                            if (view instanceof kac) {
                                ((kac) view).setTypeChecked(i32 == d7c.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = d7c.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.T0;
                        if (i34 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, d7c.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, d7c.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.T0;
                        if (i35 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, d7c.p ? 4 : 5);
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
                            this.a.q(i31, d7c.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.U0;
                    boolean z5 = d7c.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, d7c.p ? 2 : 3);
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
            this.U0 = d7c.p;
            this.T0 = d7c.o;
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
        en9 en9Var;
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
                    int i = d7c.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, d7c.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.X = uo6.M0(2131749189, "GpsDisabledAlertText");
                    alertDialog$Builder.j(uo6.M0(2131751729, "ConnectingToProxyEnable"), new m7c(this, b));
                    alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    rk4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.S0) {
                    }
                    if (location2 == null) {
                    }
                    d7c.x = location2.getLatitude();
                    d7c.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(d7c.x, d7c.y);
                    d7c.v = calculateSunriseSunset[0];
                    d7c.t = calculateSunriseSunset[1];
                    d7c.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    d7c.u = calendar.get(5);
                    Utilities.e.b(new l7c(this, b2));
                    en9Var = (en9) this.b.N(this.d0);
                    if (en9Var != null) {
                    }
                    if (d7c.p) {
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
                    rk4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.Z0);
                } catch (Exception e5) {
                    rk4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        d7c.x = location2.getLatitude();
        d7c.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(d7c.x, d7c.y);
        d7c.v = calculateSunriseSunset2[0];
        d7c.t = calculateSunriseSunset2[1];
        d7c.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        d7c.u = calendar2.get(5);
        Utilities.e.b(new l7c(this, b2));
        en9Var = (en9) this.b.N(this.d0);
        if (en9Var != null) {
            View view = en9Var.a;
            if (view instanceof m4c) {
                ((m4c) view).setText(F0());
            }
        }
        if (d7c.p || d7c.o != 1) {
            return;
        }
        d7c.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.dd));
        hashSet.add(Integer.valueOf(d7c.xb));
        hashSet.add(Integer.valueOf(d7c.wb));
        hashSet.add(Integer.valueOf(d7c.vb));
        hashSet.add(Integer.valueOf(d7c.ub));
        hashSet.add(Integer.valueOf(d7c.Qc));
        hashSet.add(Integer.valueOf(d7c.na));
        hashSet.add(Integer.valueOf(d7c.nb));
        hashSet.add(Integer.valueOf(d7c.mb));
        hashSet.add(Integer.valueOf(d7c.qb));
        hashSet.add(Integer.valueOf(d7c.pb));
        hashSet.add(Integer.valueOf(d7c.ob));
        hashSet.add(Integer.valueOf(d7c.lb));
        hashSet.add(Integer.valueOf(d7c.Oc));
        hashSet.add(Integer.valueOf(d7c.la));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.Cj));
        hashSet.add(Integer.valueOf(d7c.Ej));
        hashSet.add(Integer.valueOf(d7c.vi));
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.C6));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !d7c.j1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        v3b v3bVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            v3bVar.setTitle(uo6.M0(2131752821, "BrowseThemes"));
            b4b F = this.simpleActionBar.F();
            vi9 vi9Var = new vi9(R.raw.sun, cn.M(28.0f), cn.M(28.0f), true, null);
            this.a1 = vi9Var;
            if (this.c1) {
                vi9Var.I(vi9Var.e[0] - 1);
            } else {
                vi9Var.I(0);
            }
            vi9 vi9Var2 = this.a1;
            vi9Var2.h = true;
            F.getClass();
            this.s = F.b(5, 0, null, vi9Var2, cn.M(48.0f), null);
        } else if (b2 == 0) {
            v3bVar.setTitle(uo6.M0(2131752134, "ChatSettings"));
            c4b a = this.simpleActionBar.F().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(uo6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, uo6.M0(2131744982, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, uo6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, uo6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, uo6.M0(2131743597, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new yw9(this, (byte) 24));
            }
        } else {
            v3bVar.setTitle(uo6.M0(2131753738, null));
        }
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new n7c(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.b = un9Var;
        un9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new bi6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((rh3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        this.b.setOnItemClickListener(new l8a((Object) this, (Object) context, (byte) 13));
        if (b2 == 0) {
            rh3 rh3Var = new rh3();
            rh3Var.n(350L);
            rh3Var.o(k93.h);
            rh3Var.C = false;
            rh3Var.m = false;
            this.b.setItemAnimator(rh3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            cn.h3(new l7c(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        ef efVar;
        int i4;
        int i5;
        if (i == v28.E4) {
            P0(null, true);
            return;
        }
        if (i == v28.I4 || i == v28.r4) {
            un9 un9Var = this.b;
            if (un9Var != null) {
                un9Var.n1();
            }
            N0();
            return;
        }
        if (i == v28.a6) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == v28.z4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.y0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == v28.x4) {
            O0(true);
            return;
        }
        if (i == v28.N2) {
            c7c c7cVar = (c7c) objArr[0];
            b7c b7cVar = (b7c) objArr[1];
            if (c7cVar == this.h && b7cVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().S2);
                sb.append("/addtheme/");
                sb.append((b7cVar != null ? b7cVar.r : c7cVar.J).slug);
                String sb2 = sb.toString();
                showDialog(new jwa(getParentActivity(), null, sb2, false, sb2, false, null));
                ef efVar2 = this.r;
                if (efVar2 != null) {
                    efVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == v28.O2) {
            c7c c7cVar2 = (c7c) objArr[0];
            b7c b7cVar2 = (b7c) objArr[1];
            if (c7cVar2 == this.h && b7cVar2 == this.n && (efVar = this.r) == null) {
                efVar.dismiss();
                return;
            }
            return;
        }
        if (i == v28.B4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (c7c) objArr[0];
            this.n = (b7c) objArr[1];
            ef efVar3 = new ef(3, null, getParentActivity());
            this.r = efVar3;
            efVar3.m0 = true;
            showDialog(efVar3, new fq8(this, (byte) 12));
            return;
        }
        if (i != v28.C4) {
            if (i == v28.d5) {
                int i6 = this.x0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == v28.Z3 || i == v28.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        N0();
        if (this.f == 3) {
            boolean j1 = d7c.j1();
            boolean z = !j1;
            if (this.c1 != z) {
                this.c1 = z;
                vi9 vi9Var = this.a1;
                vi9Var.L(!j1 ? vi9Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.x0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof wi3) {
                        ((wi3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.b, 16, new Class[]{u5c.class, a4c.class, tr5.class, z11.class, kac.class, y7c.class, o7c.class, r7c.class, g48.class, org.telegram.ui.Cells.f.class, t7c.class, w3c.class, fj8.class, ozb.class, wi3.class, qt.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.m8));
        int i = d7c.k6;
        arrayList.add(new h8c(this.b, 0, new Class[]{w3c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.b, 0, new Class[]{w3c.class}, new String[]{"imageView"}, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.G6;
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        int i3 = d7c.H6;
        arrayList.add(new h8c(this.b, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.b, 0, new Class[]{r7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.a7));
        arrayList.add(new h8c(this.b, 0, new Class[]{r7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b7));
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.b, 0, new Class[]{g48.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Pc));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Fd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Lb));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Nb));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Jd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ob));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ld));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qb));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Yd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.dc));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Zd));
        arrayList.add(new h8c(this.b, 0, new Class[]{y7c.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Yb));
        int i4 = d7c.B6;
        arrayList.add(new h8c(this.b, 0, new Class[]{qt.class}, (Paint) null, (Drawable[]) null, (g8c) null, i4));
        int i5 = d7c.C6;
        arrayList.add(new h8c(this.b, 0, new Class[]{qt.class}, (Paint) null, (Drawable[]) null, (g8c) null, i5));
        arrayList.addAll(jmf.a(new m30(this, (byte) 21), i4, d7c.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v28.e().b(this, v28.E4);
        v28.e().b(this, v28.I4);
        v28.e().b(this, v28.x4);
        v28.e().b(this, v28.z4);
        v28.e().b(this, v28.r4);
        v28.e().b(this, v28.B4);
        v28.e().b(this, v28.C4);
        v28.e().b(this, v28.d5);
        getNotificationCenter().b(this, v28.W3);
        getNotificationCenter().b(this, v28.Z3);
        getNotificationCenter().b(this, v28.N2);
        getNotificationCenter().b(this, v28.O2);
        getNotificationCenter().b(this, v28.a6);
        if (this.f == 0) {
            d7c.l1(this.currentAccount, true);
            d7c.C(true);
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
        v28.e().n(this, v28.E4);
        v28.e().n(this, v28.I4);
        v28.e().n(this, v28.x4);
        v28.e().n(this, v28.z4);
        v28.e().n(this, v28.r4);
        v28.e().n(this, v28.B4);
        v28.e().n(this, v28.C4);
        v28.e().n(this, v28.d5);
        getNotificationCenter().n(this, v28.W3);
        getNotificationCenter().n(this, v28.Z3);
        getNotificationCenter().n(this, v28.N2);
        getNotificationCenter().n(this, v28.O2);
        getNotificationCenter().n(this, v28.a6);
        d7c.v1();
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
            cn.Z2(getParentActivity(), this.classGuid);
            cn.k3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
