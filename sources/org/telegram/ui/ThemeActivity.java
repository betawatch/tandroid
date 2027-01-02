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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements fq7 {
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
    public final bf6 Y0;
    public int Z;
    public final bf6 Z0;
    public c0 a;
    public int a0;
    public n39 a1;
    private int appIconSelectorRow;
    public a89 b;
    public int b0;
    public boolean b1;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public sve c;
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
    public dve h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public cve n;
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
    public zja s;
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
    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public dve d;
        public cve e;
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
            paint.setAlpha(jq7.d4);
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
            accessibilityNodeInfo.setText(md6.M0(2131751938, "ColorPickerMainColor"));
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
        this.p0 = yda.B0 ? 1 : 0;
        byte b = 2;
        this.Y0 = new bf6(this, b);
        this.Z0 = new bf6(this, b);
        this.f = i;
        O0(true);
    }

    public static String F0() {
        int i = eve.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = eve.t;
        int i4 = i3 / 60;
        return md6.a0("AutoNightUpdateLocationInfo", null, 2131753734, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public static void Q0(final int i, final ave aveVar, final xjf xjfVar, final Context context) {
        final rd7 w1 = rd7.w1(i);
        final String str = (String) w1.r4.h3.g;
        String str2 = (String) w1.r4.i3.g;
        final int f = w1.r4.X0.f();
        if (TextUtils.isEmpty(str) || !w1.r4.l.f) {
            xjfVar.a(Boolean.TRUE);
            return;
        }
        ny0 g = s98.g(1, aveVar, context, false);
        LinearLayout j = s98.j(context, 1);
        j.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        g.Q = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(80.0f);
        int i2 = eve.xi;
        ShapeDrawable I = eve.I(M, eve.u0(i2, aveVar));
        bwe M2 = fwe.M(i2);
        frameLayout.setBackground(I);
        fwe.j(frameLayout, I, M2, null, aveVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, f2i.e(50, 50, 17));
        j.addView(frameLayout, f2i.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = eve.d5;
        TextView b = wdi.b(context, 20.0f, i3, true, aveVar);
        b.setText(md6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, f2i.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = wdi.b(context, 14.0f, i3, false, aveVar);
        b2.setText(pm.X2(md6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, f2i.t(-1, -2, 7, 24, 0, 24, 0));
        final e61 e61Var = new e61(aveVar, context, true);
        e61Var.i(md6.M0(2131754298, null), false, true);
        e61Var.setOnClickListener(new View.OnClickListener() { // from class: ive
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final e61 e61Var2 = e61.this;
                if (e61Var2.U) {
                    return;
                }
                e61Var2.setLoading(true);
                final rd7 rd7Var = w1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final ave aveVar2 = aveVar;
                final int i5 = f;
                final xjf xjfVar2 = xjfVar;
                final ny0[] ny0VarArr = r9;
                s6i.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new xjf() { // from class: jve
                    @Override // xjf
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final e61 e61Var3 = e61.this;
                        if (!booleanValue) {
                            e61Var3.setLoading(false);
                            return;
                        }
                        final rd7 rd7Var2 = rd7Var;
                        yq e2 = rd7Var2.e2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final ave aveVar3 = aveVar2;
                        final int i7 = i5;
                        final xjf xjfVar3 = xjfVar2;
                        final ny0[] ny0VarArr2 = ny0VarArr;
                        e2.Q(str3, null, new xjf() { // from class: kve
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [lve, ujf] */
                            @Override // xjf
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                e61 e61Var4 = e61.this;
                                if (l == null) {
                                    e61Var4.setLoading(false);
                                    return;
                                }
                                w8d b22 = rd7Var2.b2(l);
                                if (b22 == null) {
                                    e61Var4.setLoading(false);
                                    return;
                                }
                                e T = LaunchActivity.T();
                                if (T == null) {
                                    e61Var4.setLoading(false);
                                    return;
                                }
                                g8g b3 = g8g.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, b22, 0, false, false);
                                final xx0 xx0Var = new xx0(context3, aveVar3);
                                final int i8 = i7;
                                final xjf xjfVar4 = xjfVar3;
                                ?? r6 = new ujf() { // from class: lve
                                    @Override // ujf
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        xx0Var.m(false);
                                        xjfVar4.a(Boolean.valueOf(booleanValue2));
                                        e T2 = LaunchActivity.T();
                                        if (!booleanValue2 || T2 == null) {
                                            return;
                                        }
                                        sr2.u(null, 2131754294, d41.b0(T2), R.raw.contact_check, 36);
                                    }
                                };
                                xx0Var.P0 = r6;
                                qx0 qx0Var = xx0Var.H;
                                if (qx0Var != 0) {
                                    qx0Var.setOnVerifiedAge(r6);
                                }
                                xx0Var.B(true);
                                xx0Var.F0 = false;
                                xx0Var.p0 = T.getParentActivity();
                                xx0Var.x(T, b3);
                                xx0Var.show();
                                e61Var4.setLoading(false);
                                ny0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(e61Var, f2i.t(-1, 48, 7, 2, 29, 2, 14));
        g.show();
        final ny0[] ny0VarArr = {g};
        g.D();
    }

    public final void D0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131747859, "NewTheme");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131751634, "CreateNewThemeAlert");
        alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
        alertDialog$Builder.j(md6.M0(2131751626, "CreateTheme"), new nve(this, (byte) 1));
        showDialog(bfVar);
    }

    public final void E0() {
        dve B0 = eve.B0();
        presentFragment(new oxe(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void G0(l3b l3bVar) {
        Activity parentActivity = getParentActivity();
        Q0(this.currentAccount, getResourceProvider(), new qe9(this, l3bVar, (byte) 25), parentActivity);
    }

    public final void H0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.R) {
            SharedPreferences g1 = rd7.g1();
            boolean z = g1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = g1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            yda.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof ase) {
                ((ase) view).setChecked(z2);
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
            d78 d78Var = new d78();
            d78Var.L = this;
            presentFragment(d78Var);
            return;
        }
        if (i == this.K) {
            SharedPreferences g12 = rd7.g1();
            boolean z3 = g12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = g12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof ase) {
                ((ase) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.I) {
            yda.m0 = !yda.m0;
            SharedPreferences.Editor edit3 = rd7.g1().edit();
            edit3.putBoolean("raise_to_speak", yda.m0);
            edit3.apply();
            if (view instanceof ase) {
                ((ase) view).setChecked(yda.m0);
                return;
            }
            return;
        }
        if (i == this.J) {
            yda.o0 = !yda.o0;
            SharedPreferences.Editor edit4 = rd7.g1().edit();
            edit4.putBoolean("next_media_on_tap", yda.o0);
            edit4.apply();
            if (view instanceof ase) {
                ((ase) view).setChecked(yda.o0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            yda.n0 = !yda.n0;
            SharedPreferences.Editor edit5 = rd7.g1().edit();
            edit5.putBoolean("raise_to_listen", yda.n0);
            edit5.apply();
            if (view instanceof ase) {
                ((ase) view).setChecked(yda.n0);
            }
            if (!yda.n0 && this.I != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof ase) {
                        this.b.getClass();
                        if (RecyclerView.U(childAt) == this.I) {
                            ((ase) childAt).setChecked(false);
                        }
                    }
                }
            }
            O0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            yda.z0 = !yda.z0;
            SharedPreferences.Editor edit6 = rd7.g1().edit();
            edit6.putBoolean("pauseMusicOnRecord", yda.z0);
            edit6.apply();
            if (view instanceof ase) {
                ((ase) view).setChecked(yda.z0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            yda.A0 = !yda.A0;
            SharedPreferences.Editor edit7 = rd7.g1().edit();
            edit7.putBoolean("pauseMusicOnMedia", yda.A0);
            edit7.apply();
            if (view instanceof ase) {
                ((ase) view).setChecked(yda.A0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.O) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout j = s98.j(context, 1);
                CharSequence[] charSequenceArr = {md6.M0(2131751289, "DistanceUnitsAutomatic"), md6.M0(2131751288, "DistanceUnitsKilometers"), md6.M0(2131751287, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    u39 u39Var = new u39(getParentActivity(), null);
                    float f3 = f2;
                    u39Var.setPadding(pm.M(f2), 0, pm.M(f3), 0);
                    u39Var.a(eve.v0(null, eve.a7, false), eve.v0(null, eve.y5, false));
                    u39Var.b(charSequenceArr[i5], i5 == yda.o1);
                    int i6 = eve.c6;
                    km9 d0 = eve.d0(eve.v0(null, i6, false), 2, -1);
                    bwe M = fwe.M(i6);
                    u39Var.setBackground(d0);
                    fwe.j(u39Var, d0, null, M, null);
                    j.addView(u39Var);
                    u39Var.setOnClickListener(new View.OnClickListener(this) { // from class: fve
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
                                    yda.o1 = i7;
                                    SharedPreferences.Editor edit8 = rd7.g1().edit();
                                    edit8.putInt("distanceSystemType", yda.o1);
                                    edit8.apply();
                                    md6.g0 = null;
                                    themeActivity.W0 = true;
                                    z89 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    yda.k0 = i7;
                                    SharedPreferences.Editor edit9 = rd7.g1().edit();
                                    edit9.putInt("searchEngineType", yda.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    z89 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder.a.V = md6.M0(2131751286, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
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
                LinearLayout j2 = s98.j(context, 1);
                ArrayList b4 = sv9.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((sv9) b4.get(i7)).a;
                    u39 u39Var2 = new u39(getParentActivity(), null);
                    u39Var2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                    u39Var2.a(eve.v0(null, eve.a7, false), eve.v0(null, eve.y5, false));
                    u39Var2.b(charSequenceArr2[i7], i7 == yda.k0);
                    int i8 = eve.c6;
                    km9 d02 = eve.d0(eve.v0(null, i8, false), 2, -1);
                    bwe M2 = fwe.M(i8);
                    u39Var2.setBackground(d02);
                    fwe.j(u39Var2, d02, null, M2, null);
                    j2.addView(u39Var2);
                    u39Var2.setOnClickListener(new View.OnClickListener(this) { // from class: fve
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
                                    yda.o1 = i72;
                                    SharedPreferences.Editor edit8 = rd7.g1().edit();
                                    edit8.putInt("distanceSystemType", yda.o1);
                                    edit8.apply();
                                    md6.g0 = null;
                                    themeActivity.W0 = true;
                                    z89 N = themeActivity.b.N(themeActivity.O);
                                    if (N != null) {
                                        themeActivity.a.t(N, themeActivity.O);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    yda.k0 = i72;
                                    SharedPreferences.Editor edit9 = rd7.g1().edit();
                                    edit9.putInt("searchEngineType", yda.k0);
                                    edit9.apply();
                                    themeActivity.X0 = true;
                                    z89 N2 = themeActivity.b.N(themeActivity.P);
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
                alertDialog$Builder2.a.V = md6.M0(2131745328, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(md6.M0(2131752532, "Cancel"), null);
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
                LinearLayout j3 = s98.j(context, 1);
                u39 u39Var3 = new u39(getParentActivity(), null);
                u39Var3.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                int i9 = eve.a7;
                int v0 = eve.v0(null, i9, false);
                int i10 = eve.y5;
                u39Var3.a(v0, eve.v0(null, i10, false));
                u39Var3.b(md6.M0(2131748039, null), !yda.p0);
                int i11 = eve.c6;
                km9 d03 = eve.d0(eve.v0(null, i11, false), 2, -1);
                bwe M3 = fwe.M(i11);
                u39Var3.setBackground(d03);
                fwe.j(u39Var3, d03, null, M3, null);
                j3.addView(u39Var3);
                u39Var3.setOnClickListener(new View.OnClickListener(this) { // from class: gve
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
                                yda.p0 = false;
                                yda.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                z89 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                s6i.c(R.raw.permission_request_microphone, 2131746842, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new qe9(themeActivity, atomicReference4, (byte) 24));
                                yda.p0 = true;
                                yda.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                z89 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                u39 u39Var4 = new u39(getParentActivity(), null);
                u39Var4.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
                u39Var4.a(eve.v0(null, i9, false), eve.v0(null, i10, false));
                String M0 = md6.M0(2131748036, null);
                String M02 = md6.M0(2131748037, null);
                boolean z5 = yda.p0;
                u39Var4.a.setText(M0);
                TextView textView = u39Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                u39Var4.c.a(z5, false);
                km9 d04 = eve.d0(eve.v0(null, i11, false), 2, -1);
                bwe M4 = fwe.M(i11);
                u39Var4.setBackground(d04);
                fwe.j(u39Var4, d04, null, M4, null);
                j3.addView(u39Var4);
                u39Var4.setOnClickListener(new View.OnClickListener(this) { // from class: gve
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
                                yda.p0 = false;
                                yda.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                z89 N = themeActivity.b.N(themeActivity.Q);
                                if (N != null) {
                                    themeActivity.a.t(N, themeActivity.Q);
                                    break;
                                }
                                break;
                            default:
                                s6i.c(R.raw.permission_request_microphone, 2131746842, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new qe9(themeActivity, atomicReference4, (byte) 24));
                                yda.p0 = true;
                                yda.z();
                                themeActivity.V0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                z89 N2 = themeActivity.b.N(themeActivity.Q);
                                if (N2 != null) {
                                    themeActivity.a.t(N2, themeActivity.Q);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.V = md6.M0(2131748040, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(md6.M0(2131752532, "Cancel"), null);
                bf bfVar3 = alertDialog$Builder3.a;
                atomicReference3.set(bfVar3);
                showDialog(bfVar3);
                return;
            }
            return;
        }
        if (i == this.H) {
            yda.s0 = !yda.s0;
            SharedPreferences.Editor edit8 = rd7.g1().edit();
            edit8.putBoolean("direct_share", yda.s0);
            edit8.apply();
            fia.o(org.telegram.messenger.a.b);
            ut6.e0(yhf.w0).p();
            if (view instanceof ase) {
                ((ase) view).setChecked(yda.s0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().l5()) {
                getMessagesController().X4(false);
                if (view instanceof ase) {
                    ((ase) view).setChecked(getMessagesController().l5());
                    return;
                }
                return;
            }
            l3b l3bVar = new l3b(this, view, (byte) 29);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.V = md6.M0(2131751736, null);
            alertDialog$Builder4.a.X = md6.M0(2131751737, null);
            alertDialog$Builder4.j(md6.M0(2131751740, null), new qo9((Object) this, (Object) l3bVar, (byte) 13));
            alertDialog$Builder4.g(md6.M0(2131752532, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.T) {
            if (i == this.U) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.V = md6.M0(2131744783, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{md6.M0(2131751523, "Default"), md6.M0(2131744778, "SortFirstName"), md6.M0(2131744777, "SortLastName")}, new cv3(this, i, b3));
                    alertDialog$Builder5.g(md6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!md6.a0 || f > pm.M(76.0f)) && (md6.a0 || f < view.getMeasuredWidth() - pm.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                vr7 vr7Var = (vr7) view;
                if (eve.o == 0) {
                    eve.o = 2;
                    vr7Var.setChecked(true);
                } else {
                    eve.o = 0;
                    vr7Var.setChecked(false);
                }
                eve.v1();
                eve.B(true);
                boolean z6 = eve.o != 0;
                String A0 = z6 ? eve.A0() : md6.M0(2131753737, "AutoNightThemeOff");
                if (z6) {
                    int i12 = eve.o;
                    A0 = tm6.p(i12 == 1 ? md6.M0(2131753741, "AutoNightScheduled") : i12 == 3 ? md6.M0(2131753740, "AutoNightSystemDefault") : md6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                }
                vr7Var.b(md6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!md6.a0 || f > pm.M(76.0f)) && (md6.a0 || f < view.getMeasuredWidth() - pm.M(76.0f))) {
                    presentFragment(new j6g(null));
                    return;
                }
                vr7 vr7Var2 = (vr7) view;
                rd7 messagesController = getMessagesController();
                ufd ufdVar = messagesController.w5;
                if (ufdVar != null) {
                    messagesController.O5(!ufdVar.open_external_browser, ufdVar.display_close_button);
                }
                vr7Var2.setChecked(getMessagesController().U2());
                return;
            }
            if (i == this.V) {
                if (eve.o != 0) {
                    eve.o = 0;
                    O0(true);
                    eve.B(false);
                    return;
                }
                return;
            }
            if (i == this.W) {
                if (eve.o != 1) {
                    eve.o = 1;
                    if (eve.p) {
                        P0(null, true);
                    }
                    O0(true);
                    eve.B(false);
                    return;
                }
                return;
            }
            if (i == this.X) {
                if (eve.o != 2) {
                    eve.o = 2;
                    O0(true);
                    eve.B(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                if (eve.o != 3) {
                    eve.o = 3;
                    O0(true);
                    eve.B(false);
                    return;
                }
                return;
            }
            if (i == this.b0) {
                boolean z7 = !eve.p;
                eve.p = z7;
                ((ase) view).setChecked(z7);
                O0(true);
                if (eve.p) {
                    P0(null, true);
                }
                eve.B(false);
                return;
            }
            if (i == this.e0 || i == this.f0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.e0) {
                    i2 = eve.r;
                    i3 = i2 / 60;
                } else {
                    i2 = eve.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final tte tteVar = (tte) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: hve
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.e0;
                        int i18 = i;
                        tte tteVar2 = tteVar;
                        if (i18 == i17) {
                            eve.r = i16;
                            tteVar2.c(md6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            eve.s = i16;
                            tteVar2.c(md6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
                presentFragment(new ena());
            } else if (i == this.liteModeRow) {
                presentFragment(new x96());
            }
        }
    }

    public final /* synthetic */ int I0() {
        return this.sensitiveContentRow;
    }

    public final void J0(eed eedVar) {
        c0 c0Var;
        a89 a89Var = this.b;
        if (a89Var == null || !a89Var.K || (c0Var = this.a) == null) {
            return;
        }
        int i = this.sensitiveContentRow;
        boolean z = false;
        boolean z2 = i >= 0;
        if (eedVar != null && eedVar.sensitive_can_change) {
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
        yve yveVar;
        int i2;
        int i3;
        z89 N;
        int i4 = this.p0;
        if (i4 != i) {
            this.p0 = i;
            hx0 hx0Var = new hx0(i, (byte) 16);
            boolean z = (i4 == 1) != (i == 1);
            a89 a89Var = this.b;
            if (a89Var != null && (i3 = this.textSizeRow) >= 0 && (N = a89Var.N(i3)) != null) {
                View view = N.a;
                if (view instanceof yve) {
                    yveVar = (yve) view;
                    if (z || yveVar == null) {
                        hx0Var.run();
                        if (yveVar != null) {
                            yveVar.b();
                        }
                    } else {
                        yveVar.a(f, hx0Var);
                    }
                    if (this.a != null || (i2 = this.o0) < 0) {
                    }
                    z89 N2 = this.b.N(i2);
                    if (N2 != null) {
                        View view2 = N2.a;
                        if (view2 instanceof uve) {
                            ((uve) view2).d(md6.M0(this.p0 == 1 ? 2131748073 : 2131748075, null), true);
                            return;
                        }
                    }
                    this.a.g(this.o0);
                    return;
                }
            }
            yveVar = null;
            if (z) {
            }
            hx0Var.run();
            if (yveVar != null) {
            }
            if (this.a != null) {
            }
        }
    }

    public final boolean L0(int i, boolean z) {
        if (i == yda.U0) {
            return false;
        }
        yda.U0 = i;
        SharedPreferences.Editor edit = rd7.g1().edit();
        edit.putInt("bubbleRadius", yda.U0);
        edit.commit();
        z89 N = this.b.N(this.textSizeRow);
        if (N != null) {
            View view = N.a;
            if (view instanceof yve) {
                yve yveVar = (yve) view;
                nb2[] cells = yveVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                yveVar.invalidate();
            }
        }
        z89 N2 = this.b.N(this.bubbleRadiusRow);
        if (N2 != null) {
            View view2 = N2.a;
            if (view2 instanceof ove) {
                ove oveVar = (ove) view2;
                if (z) {
                    oveVar.requestLayout();
                } else {
                    oveVar.invalidate();
                }
            }
        }
        N0();
        return true;
    }

    public final boolean M0(int i) {
        if (i != yda.S0) {
            yda.S0 = i;
            yda.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", yda.S0);
                edit.commit();
                eve.N();
                z89 N = this.b.N(this.textSizeRow);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof yve) {
                        nb2[] cells = ((yve) view).a.getCells();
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
        zue zueVar;
        if (this.s == null) {
            return;
        }
        dve B0 = eve.B0();
        cve i = B0.i(false);
        ArrayList arrayList = B0.f0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.T(2);
            this.s.T(3);
        }
        int i2 = pm.S1() ? 18 : 16;
        dve B02 = eve.B0();
        if (yda.S0 == i2 && yda.U0 == 17 && B02.W && B02.c0 == eve.n && (i == null || (zueVar = i.y) == null || "d".equals(zueVar.c))) {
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
        i1d i1dVar;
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
        int size = eve.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            dve dveVar = (dve) eve.F.get(i8);
            if (b == 0 || b == 3 || ((dveVar.b != null || dveVar.o()) && ((i1dVar = dveVar.J) == null || i1dVar.document != null))) {
                if (dveVar.b != null) {
                    arrayList2.add(dveVar);
                } else {
                    arrayList.add(dveVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new et9((byte) 21));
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
            boolean z2 = eve.B0().a0 != 0;
            this.w = z2;
            sve sveVar = this.c;
            if (sveVar != null) {
                sveVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.R0;
                this.R0 = i11 + 1;
                this.y0 = i11;
            }
            int i12 = this.R0;
            this.R0 = i12 + 1;
            this.s0 = i12;
            dve B0 = eve.B0();
            cve i13 = B0.i(false);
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
            if (DictationAsr.Y()) {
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
            if (yda.n0) {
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
            eed eedVar = getMessagesController().k5;
            if (eedVar != null && eedVar.sensitive_can_change) {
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
            int i25 = eve.o;
            if (i25 == 1) {
                this.a0 = i24;
                int i26 = i22 + 3;
                this.R0 = i26;
                this.b0 = i22 + 2;
                if (eve.p) {
                    this.c0 = i26;
                    i24 = i22 + 5;
                    this.R0 = i24;
                    this.d0 = i22 + 4;
                    if (eve.o != 0) {
                        this.k0 = i24;
                        this.R0 = i24 + 2;
                        this.w0 = i24 + 1;
                        boolean z3 = eve.J.a0 != 0;
                        this.w = z3;
                        sve sveVar2 = this.c;
                        if (sveVar2 != null) {
                            sveVar2.setDrawDivider(z3);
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
                    if (eve.o != 0) {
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
                if (eve.o != 0) {
                }
            }
        }
        sve sveVar3 = this.c;
        if (sveVar3 != null) {
            int width = this.b.getWidth();
            int i29 = sveVar3.r3;
            org.telegram.ui.Cells.e eVar = sveVar3.n3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (sveVar3.m3 != (sveVar3.q3 == 1 ? eve.J : eve.B0())) {
                    sveVar3.J1(width);
                }
            }
        }
        c0 c0Var = this.a;
        if (c0Var != null) {
            if (b == 1 && (i2 = this.T0) != (i3 = eve.o) && i2 != -1) {
                int i30 = this.Z;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        k79 k79Var = (k79) this.b.N(i32);
                        if (k79Var != null) {
                            View view = k79Var.a;
                            if (view instanceof aye) {
                                ((aye) view).setTypeChecked(i32 == eve.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = eve.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.T0;
                        if (i34 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, eve.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, eve.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.T0;
                        if (i35 == 0) {
                            this.a.p(i31, this.R0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, eve.p ? 4 : 5);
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
                            this.a.q(i31, eve.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.U0;
                    boolean z5 = eve.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        c0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, eve.p ? 2 : 3);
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
            this.U0 = eve.p;
            this.T0 = eve.o;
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
        k79 k79Var;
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
                    int i = eve.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, eve.v0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.X = md6.M0(2131749189, "GpsDisabledAlertText");
                    alertDialog$Builder.j(md6.M0(2131751729, "ConnectingToProxyEnable"), new nve(this, b));
                    alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    xc4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.S0) {
                    }
                    if (location2 == null) {
                    }
                    eve.x = location2.getLatitude();
                    eve.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(eve.x, eve.y);
                    eve.v = calculateSunriseSunset[0];
                    eve.t = calculateSunriseSunset[1];
                    eve.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    eve.u = calendar.get(5);
                    Utilities.e.b(new mve(this, b2));
                    k79Var = (k79) this.b.N(this.d0);
                    if (k79Var != null) {
                    }
                    if (eve.p) {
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
                    xc4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.Z0);
                } catch (Exception e5) {
                    xc4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        eve.x = location2.getLatitude();
        eve.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(eve.x, eve.y);
        eve.v = calculateSunriseSunset2[0];
        eve.t = calculateSunriseSunset2[1];
        eve.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        eve.u = calendar2.get(5);
        Utilities.e.b(new mve(this, b2));
        k79Var = (k79) this.b.N(this.d0);
        if (k79Var != null) {
            View view = k79Var.a;
            if (view instanceof mse) {
                ((mse) view).setText(F0());
            }
        }
        if (eve.p || eve.o != 1) {
            return;
        }
        eve.B(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.X5));
        hashSet.add(Integer.valueOf(eve.dd));
        hashSet.add(Integer.valueOf(eve.xb));
        hashSet.add(Integer.valueOf(eve.wb));
        hashSet.add(Integer.valueOf(eve.vb));
        hashSet.add(Integer.valueOf(eve.ub));
        hashSet.add(Integer.valueOf(eve.Qc));
        hashSet.add(Integer.valueOf(eve.na));
        hashSet.add(Integer.valueOf(eve.nb));
        hashSet.add(Integer.valueOf(eve.mb));
        hashSet.add(Integer.valueOf(eve.qb));
        hashSet.add(Integer.valueOf(eve.pb));
        hashSet.add(Integer.valueOf(eve.ob));
        hashSet.add(Integer.valueOf(eve.lb));
        hashSet.add(Integer.valueOf(eve.Oc));
        hashSet.add(Integer.valueOf(eve.la));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.Cj));
        hashSet.add(Integer.valueOf(eve.Ej));
        hashSet.add(Integer.valueOf(eve.vi));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.c1 = !eve.j1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        sja sjaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            sjaVar.setTitle(md6.M0(2131752821, "BrowseThemes"));
            yja E = this.simpleActionBar.E();
            n39 n39Var = new n39(R.raw.sun, pm.M(28.0f), pm.M(28.0f), true, null);
            this.a1 = n39Var;
            if (this.c1) {
                n39Var.I(n39Var.e[0] - 1);
            } else {
                n39Var.I(0);
            }
            n39 n39Var2 = this.a1;
            n39Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, n39Var2, pm.M(48.0f), null);
        } else if (b2 == 0) {
            sjaVar.setTitle(md6.M0(2131752134, "ChatSettings"));
            zja a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(md6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, md6.M0(2131744949, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, md6.M0(2131751142, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, md6.M0(2131751632, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, md6.M0(2131743499, "ThemeResetToDefaults"));
            if (getMessagesController().k5 == null) {
                getMessagesController().T0(new tg9(this, (byte) 24));
            }
        } else {
            sjaVar.setTitle(md6.M0(2131753738, null));
        }
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 27));
        this.a = new c0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new h66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((wb3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, f2i.c(-1.0f, -1));
        this.b.setOnItemClickListener(new qo9((Object) this, (Object) context, (byte) 14));
        if (b2 == 0) {
            wb3 wb3Var = new wb3();
            wb3Var.n(350L);
            wb3Var.o(q33.h);
            wb3Var.C = false;
            wb3Var.m = false;
            this.b.setItemAnimator(wb3Var);
        }
        if (this.b1) {
            O0(false);
            this.b1 = false;
            this.b.B0(this.a.e.R0 - 1);
            pm.i3(new mve(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        bf bfVar;
        int i4;
        int i5;
        if (i == jq7.E4) {
            P0(null, true);
            return;
        }
        if (i == jq7.I4 || i == jq7.r4) {
            a89 a89Var = this.b;
            if (a89Var != null) {
                a89Var.n1();
            }
            N0();
            return;
        }
        if (i == jq7.a6) {
            c0 c0Var = this.a;
            if (c0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            c0Var.g(i5);
            return;
        }
        if (i == jq7.z4) {
            c0 c0Var2 = this.a;
            if (c0Var2 == null || (i4 = this.y0) == -1) {
                return;
            }
            c0Var2.h(i4, new Object());
            return;
        }
        if (i == jq7.x4) {
            O0(true);
            return;
        }
        if (i == jq7.N2) {
            dve dveVar = (dve) objArr[0];
            cve cveVar = (cve) objArr[1];
            if (dveVar == this.h && cveVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().S2);
                sb.append("/addtheme/");
                sb.append((cveVar != null ? cveVar.r : dveVar.J).slug);
                String sb2 = sb.toString();
                showDialog(new lda(getParentActivity(), null, sb2, false, sb2, false, null));
                bf bfVar2 = this.r;
                if (bfVar2 != null) {
                    bfVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.O2) {
            dve dveVar2 = (dve) objArr[0];
            cve cveVar2 = (cve) objArr[1];
            if (dveVar2 == this.h && cveVar2 == this.n && (bfVar = this.r) == null) {
                bfVar.dismiss();
                return;
            }
            return;
        }
        if (i == jq7.B4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (dve) objArr[0];
            this.n = (cve) objArr[1];
            bf bfVar3 = new bf(3, null, getParentActivity());
            this.r = bfVar3;
            bfVar3.m0 = true;
            showDialog(bfVar3, new vc8(this, (byte) 12));
            return;
        }
        if (i != jq7.C4) {
            if (i == jq7.d5) {
                int i6 = this.x0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == jq7.Z3 || i == jq7.W3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        N0();
        if (this.f == 3) {
            boolean j1 = eve.j1();
            boolean z = !j1;
            if (this.c1 != z) {
                this.c1 = z;
                n39 n39Var = this.a1;
                n39Var.L(!j1 ? n39Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.x0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof ad3) {
                        ((ad3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.b, 16, new Class[]{tte.class, ase.class, bh5.class, e01.class, aye.class, yve.class, ove.class, rve.class, vr7.class, org.telegram.ui.Cells.f.class, tve.class, wre.class, k68.class, feb.class, ad3.class, ct.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m8));
        int i = eve.k6;
        arrayList.add(new hwe(this.b, 0, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.b, 0, new Class[]{wre.class}, new String[]{"imageView"}, (Drawable[]) null, (gwe) null, i));
        int i2 = eve.G6;
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i2));
        int i3 = eve.H6;
        arrayList.add(new hwe(this.b, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.b, 0, new Class[]{rve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.a7));
        arrayList.add(new hwe(this.b, 0, new Class[]{rve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.b7));
        arrayList.add(new hwe(this.b, 0, new Class[]{vr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.b, 0, new Class[]{vr7.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Pc));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Fd));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Lb));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Hd));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Nb));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Jd));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ob));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ld));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Qb));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Yd));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.dc));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Zd));
        arrayList.add(new hwe(this.b, 0, new Class[]{yve.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.Yb));
        int i4 = eve.B6;
        arrayList.add(new hwe(this.b, 0, new Class[]{ct.class}, (Paint) null, (Drawable[]) null, (gwe) null, i4));
        int i5 = eve.C6;
        arrayList.add(new hwe(this.b, 0, new Class[]{ct.class}, (Paint) null, (Drawable[]) null, (gwe) null, i5));
        arrayList.addAll(dbi.a(new p20(this, (byte) 21), i4, eve.A6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.e().b(this, jq7.E4);
        jq7.e().b(this, jq7.I4);
        jq7.e().b(this, jq7.x4);
        jq7.e().b(this, jq7.z4);
        jq7.e().b(this, jq7.r4);
        jq7.e().b(this, jq7.B4);
        jq7.e().b(this, jq7.C4);
        jq7.e().b(this, jq7.d5);
        getNotificationCenter().b(this, jq7.W3);
        getNotificationCenter().b(this, jq7.Z3);
        getNotificationCenter().b(this, jq7.N2);
        getNotificationCenter().b(this, jq7.O2);
        getNotificationCenter().b(this, jq7.a6);
        if (this.f == 0) {
            eve.l1(this.currentAccount, true);
            eve.C(true);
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
        jq7.e().n(this, jq7.E4);
        jq7.e().n(this, jq7.I4);
        jq7.e().n(this, jq7.x4);
        jq7.e().n(this, jq7.z4);
        jq7.e().n(this, jq7.r4);
        jq7.e().n(this, jq7.B4);
        jq7.e().n(this, jq7.C4);
        jq7.e().n(this, jq7.d5);
        getNotificationCenter().n(this, jq7.W3);
        getNotificationCenter().n(this, jq7.Z3);
        getNotificationCenter().n(this, jq7.N2);
        getNotificationCenter().n(this, jq7.O2);
        getNotificationCenter().n(this, jq7.a6);
        eve.v1();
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
