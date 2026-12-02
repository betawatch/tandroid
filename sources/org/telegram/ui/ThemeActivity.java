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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements kr7 {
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
    public boolean M0;
    public int N;
    public int N0;
    public int O;
    public boolean O0;
    public int P;
    public boolean P0;
    public int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public final mg6 S0;
    public int T;
    public final mg6 T0;
    public int U;
    public t69 U0;
    public int V;
    public boolean V0;
    public int W;
    public boolean W0;
    public int X;
    public int Y;
    public int Z;
    public f0 a;
    public int a0;
    private int appIconSelectorRow;
    public ub9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public ttb c;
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
    public dtb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public ctb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public hd r;
    public int r0;
    private int raiseToListenRow;
    public sqa s;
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
    /* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public dtb d;
        public ctb e;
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
            float M = gl.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(or7.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (gl.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, gl.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (gl.M(7.0f) * this.c), measuredHeight, gl.M(2.0f), paint);
                canvas.drawCircle((gl.M(7.0f) * this.c) + measuredWidth, measuredHeight, gl.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * gl.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(ue6.M0(2131751972, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(62.0f), TLObject.FLAG_30));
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
        this.S0 = new mg6(this, b);
        this.T0 = new mg6(this, b);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final atb atbVar, final vhc vhcVar, final Context context) {
        final fg7 s1 = fg7.s1(i);
        final String str = s1.l4.Y2.f;
        String str2 = s1.l4.Z2.f;
        final int f = s1.l4.O0.f();
        if (TextUtils.isEmpty(str) || !s1.l4.l.f) {
            vhcVar.a(Boolean.TRUE);
            return;
        }
        yx0 h = nm9.h(1, atbVar, context, false);
        LinearLayout i2 = nm9.i(context, 1);
        i2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        h.N = i2;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(80.0f);
        int i3 = etb.Fi;
        ShapeDrawable K = etb.K(M, etb.v0(i3, atbVar));
        ytb M2 = cub.M(i3);
        frameLayout.setBackground(K);
        cub.j(frameLayout, K, M2, null, atbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, vxe.e(50, 50, 17));
        i2.addView(frameLayout, vxe.t(80, 80, 1, 0, 20, 0, 8));
        int i4 = etb.j5;
        TextView b = v5f.b(context, 20.0f, i4, true, atbVar);
        b.setText(ue6.M0(2131754292, null));
        b.setGravity(17);
        i2.addView(b, vxe.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = v5f.b(context, 14.0f, i4, false, atbVar);
        b2.setText(gl.T2(ue6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        i2.addView(b2, vxe.t(-1, -2, 7, 24, 0, 24, 0));
        final o51 o51Var = new o51(atbVar, context, true);
        o51Var.i(ue6.M0(2131754298, null), false, true);
        o51Var.setOnClickListener(new View.OnClickListener() { // from class: itb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final o51 o51Var2 = o51.this;
                if (o51Var2.R) {
                    return;
                }
                o51Var2.setLoading(true);
                final fg7 fg7Var = s1;
                final String str3 = str;
                final int i5 = i;
                final Context context2 = context;
                final atb atbVar2 = atbVar;
                final int i6 = f;
                final vhc vhcVar2 = vhcVar;
                final yx0[] yx0VarArr = r9;
                k1f.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new vhc() { // from class: jtb
                    @Override // vhc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final o51 o51Var3 = o51.this;
                        if (!booleanValue) {
                            o51Var3.setLoading(false);
                            return;
                        }
                        final fg7 fg7Var2 = fg7Var;
                        qgc a2 = fg7Var2.a2();
                        final int i7 = i5;
                        final Context context3 = context2;
                        final atb atbVar3 = atbVar2;
                        final int i8 = i6;
                        final vhc vhcVar3 = vhcVar2;
                        final yx0[] yx0VarArr2 = yx0VarArr;
                        a2.a(str3, null, new vhc() { // from class: ktb
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [ltb, shc] */
                            @Override // vhc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                o51 o51Var4 = o51.this;
                                if (l == null) {
                                    o51Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User X1 = fg7Var2.X1(l);
                                if (X1 == null) {
                                    o51Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    o51Var4.setLoading(false);
                                    return;
                                }
                                z4d b3 = z4d.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final ix0 ix0Var = new ix0(context3, atbVar3);
                                final int i9 = i8;
                                final vhc vhcVar4 = vhcVar3;
                                ?? r6 = new shc() { // from class: ltb
                                    @Override // shc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i9) : ((Boolean) obj3).booleanValue();
                                        ix0Var.m(false);
                                        vhcVar4.a(Boolean.valueOf(booleanValue2));
                                        e S2 = LaunchActivity.S();
                                        if (!booleanValue2 || S2 == null) {
                                            return;
                                        }
                                        et2.u(null, 2131754294, p31.b0(S2), R.raw.contact_check, 36);
                                    }
                                };
                                ix0Var.M0 = r6;
                                ax0 ax0Var = ix0Var.E;
                                if (ax0Var != 0) {
                                    ax0Var.setOnVerifiedAge(r6);
                                }
                                ix0Var.B(true);
                                ix0Var.C0 = false;
                                ix0Var.m0 = S.getParentActivity();
                                ix0Var.x(S, b3);
                                ix0Var.show();
                                o51Var4.setLoading(false);
                                yx0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        i2.addView(o51Var, vxe.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final yx0[] yx0VarArr = {h};
        h.G();
    }

    public static String x0() {
        int i = etb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = etb.t;
        int i4 = i3 / 60;
        return ue6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final /* synthetic */ int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        ub9 ub9Var = this.b;
        if (ub9Var == null || !ub9Var.H || (f0Var = this.a) == null) {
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
            F0(true);
        }
    }

    public final boolean C0(int i, boolean z) {
        if (i == wja.U0) {
            return false;
        }
        wja.U0 = i;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("bubbleRadius", wja.U0);
        edit.commit();
        zc9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof vtb) {
                vtb vtbVar = (vtb) view;
                yc2[] cells = vtbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                vtbVar.invalidate();
            }
        }
        zc9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof ptb) {
                ptb ptbVar = (ptb) view2;
                if (z) {
                    ptbVar.requestLayout();
                } else {
                    ptbVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != wja.S0) {
            wja.S0 = i;
            wja.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", wja.S0);
                edit.commit();
                etb.P();
                zc9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof vtb) {
                        yc2[] cells = ((vtb) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                E0();
                return true;
            }
        }
        return false;
    }

    public final void E0() {
        zsb zsbVar;
        if (this.s == null) {
            return;
        }
        dtb B0 = etb.B0();
        ctb i = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = gl.P1() ? 18 : 16;
        dtb B02 = etb.B0();
        if (wja.S0 == i2 && wja.U0 == 17 && B02.T && B02.Z == etb.n && (i == null || (zsbVar = i.y) == null || "d".equals(zsbVar.c))) {
            this.s.u(4);
        } else {
            this.s.S(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0296  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(boolean z) {
        byte b;
        int i;
        int i2;
        int i3;
        TLRPC.TL_theme tL_theme;
        int i4 = this.L0;
        int i5 = this.r0;
        int i6 = this.z0;
        int i7 = this.F;
        this.L0 = 0;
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
        this.t0 = -1;
        this.pauseOnRecordRow = -1;
        this.pauseOnMediaRow = -1;
        this.stickersRow = -1;
        this.B0 = -1;
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = -1;
        this.H0 = -1;
        this.E0 = -1;
        this.F0 = -1;
        this.liteModeRow = -1;
        this.I0 = -1;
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
        this.u0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.x0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.createNewThemeRow = -1;
        this.J0 = -1;
        this.appIconSelectorRow = -1;
        this.K0 = -1;
        this.A0 = -1;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        arrayList2.clear();
        int size = etb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            dtb dtbVar = (dtb) etb.F.get(i8);
            if (b == 0 || b == 3 || ((dtbVar.b != null || dtbVar.o()) && ((tL_theme = dtbVar.G) == null || tL_theme.document != null))) {
                if (dtbVar.b != null) {
                    arrayList2.add(dtbVar);
                } else {
                    arrayList.add(dtbVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new fsa((byte) 8));
        int i9 = this.L0;
        int i10 = i9 + 1;
        if (b == 3) {
            this.x0 = i9;
            this.q0 = i10;
            this.o0 = i9 + 2;
            this.y0 = i9 + 3;
            this.j0 = i9 + 4;
            this.L0 = i9 + 6;
            this.p0 = i9 + 5;
            boolean z2 = etb.B0().X != 0;
            this.w = z2;
            ttb ttbVar = this.c;
            if (ttbVar != null) {
                ttbVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.L0;
                this.L0 = i11 + 1;
                this.r0 = i11;
            }
            int i12 = this.L0;
            this.L0 = i12 + 1;
            this.l0 = i12;
            dtb B0 = etb.B0();
            ctb i13 = B0.i(false);
            ArrayList arrayList3 = B0.c0;
            if (arrayList3 != null && !arrayList3.isEmpty() && i13 != null && i13.a >= 100) {
                int i14 = this.L0;
                this.L0 = i14 + 1;
                this.z0 = i14;
            }
            int i15 = this.L0;
            this.createNewThemeRow = i15;
            this.L0 = i15 + 2;
            this.A0 = i15 + 1;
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
            this.J0 = i9 + 14;
            this.appIconSelectorRow = i9 + 15;
            this.K0 = i9 + 16;
            this.u0 = i9 + 17;
            this.v0 = i9 + 18;
            this.w0 = i9 + 19;
            this.nightThemeRow = i9 + 20;
            this.browserRow = i9 + 21;
            this.liteModeRow = i9 + 22;
            this.L0 = i9 + 24;
            this.stickersRow = i9 + 23;
            if (DictationAsr.F()) {
                int i16 = this.L0;
                this.L0 = i16 + 1;
                this.B0 = i16;
            }
            int i17 = this.L0;
            this.D0 = i17;
            this.G0 = i17 + 1;
            this.G = i17 + 2;
            int i18 = i17 + 4;
            this.L0 = i18;
            this.raiseToListenRow = i17 + 3;
            if (wja.p0) {
                int i19 = i17 + 5;
                this.L0 = i19;
                this.F = i18;
                i18 = i19;
            }
            this.pauseOnRecordRow = i18;
            this.pauseOnMediaRow = i18 + 1;
            this.N = i18 + 2;
            this.E0 = i18 + 3;
            this.H0 = i18 + 4;
            this.L0 = i18 + 6;
            this.E = i18 + 5;
            TL_account.contentSettings contentsettings = getMessagesController().c5;
            if (contentsettings != null && contentsettings.sensitive_can_change) {
                int i20 = this.L0;
                this.L0 = i20 + 1;
                this.sensitiveContentRow = i20;
            }
            int i21 = this.L0;
            this.H = i21;
            this.L = i21 + 1;
            this.L0 = i21 + 3;
            this.F0 = i21 + 2;
        } else {
            this.S = i9;
            this.T = i10;
            int i22 = i9 + 3;
            this.L0 = i22;
            this.U = i9 + 2;
            if (Build.VERSION.SDK_INT >= 29) {
                int i23 = i9 + 4;
                this.L0 = i23;
                this.V = i22;
                i22 = i23;
            }
            int i24 = i22 + 1;
            this.L0 = i24;
            this.W = i22;
            int i25 = etb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.L0 = i26;
                this.Y = i22 + 2;
                if (etb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.L0 = i24;
                    this.a0 = i22 + 4;
                    if (etb.o != 0) {
                        this.h0 = i24;
                        this.L0 = i24 + 2;
                        this.p0 = i24 + 1;
                        boolean z3 = etb.J.X != 0;
                        this.w = z3;
                        ttb ttbVar2 = this.c;
                        if (ttbVar2 != null) {
                            ttbVar2.setDrawDivider(z3);
                        }
                        if (this.w) {
                            int i27 = this.L0;
                            this.L0 = i27 + 1;
                            this.r0 = i27;
                        }
                        int i28 = this.L0;
                        this.L0 = i28 + 1;
                        this.s0 = i28;
                    }
                } else {
                    this.b0 = i26;
                    this.c0 = i22 + 4;
                    i = i22 + 6;
                    this.L0 = i;
                    this.d0 = i22 + 5;
                    i24 = i;
                    if (etb.o != 0) {
                    }
                }
            } else {
                if (i25 == 2) {
                    this.e0 = i24;
                    this.f0 = i22 + 2;
                    i = i22 + 4;
                    this.L0 = i;
                    this.g0 = i22 + 3;
                    i24 = i;
                }
                if (etb.o != 0) {
                }
            }
        }
        ttb ttbVar3 = this.c;
        if (ttbVar3 != null) {
            int width = this.b.getWidth();
            int i29 = ttbVar3.o3;
            org.telegram.ui.Cells.e eVar = ttbVar3.k3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (ttbVar3.j3 != (ttbVar3.n3 == 1 ? etb.J : etb.B0())) {
                    ttbVar3.G1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.N0) != (i3 = etb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        eb9 eb9Var = (eb9) this.b.L(i32);
                        if (eb9Var != null) {
                            View view = eb9Var.a;
                            if (view instanceof fwb) {
                                ((fwb) view).setTypeChecked(i32 == etb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = etb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.N0;
                        if (i34 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, etb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, etb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.N0;
                        if (i35 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, etb.p ? 4 : 5);
                            this.a.p(i31, 3);
                        } else if (i35 == 3) {
                            this.a.p(i31, 3);
                        }
                    } else if (i33 == 3) {
                        int i36 = this.N0;
                        if (i36 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i36 == 2) {
                            this.a.q(i31, 3);
                        } else if (i36 == 1) {
                            this.a.q(i31, etb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.O0;
                    boolean z5 = etb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, etb.p ? 2 : 3);
                    }
                }
            } else if (z || this.N0 == -1) {
                f0Var.f();
            } else {
                int i38 = this.r0;
                if (i5 == -1) {
                    if (i38 != -1) {
                        f0Var.i(i38);
                        int i39 = this.z0;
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
                    int i392 = this.z0;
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
                        int i3922 = this.z0;
                        if (i6 != -1) {
                        }
                        int i4022 = this.F;
                        if (i7 != -1) {
                        }
                    }
                    if (i38 != -1) {
                    }
                    int i39222 = this.z0;
                    if (i6 != -1) {
                    }
                    int i40222 = this.F;
                    if (i7 != -1) {
                    }
                }
            }
        }
        if (b == 1) {
            this.O0 = etb.p;
            this.N0 = etb.o;
        }
        E0();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0(Location location, boolean z) {
        Location location2;
        eb9 eb9Var;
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
                    int i = etb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, etb.w0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = ue6.M0(2131749293, "GpsDisabledAlertText");
                    alertDialog$Builder.j(ue6.M0(2131751763, "ConnectingToProxyEnable"), new ntb(this, b));
                    alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    zd4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.M0) {
                    }
                    if (location2 == null) {
                    }
                    etb.x = location2.getLatitude();
                    etb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(etb.x, etb.y);
                    etb.v = calculateSunriseSunset[0];
                    etb.t = calculateSunriseSunset[1];
                    etb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    etb.u = calendar.get(5);
                    Utilities.e.c(new mtb(this, b2));
                    eb9Var = (eb9) this.b.L(this.a0);
                    if (eb9Var != null) {
                    }
                    if (etb.p) {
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
            if (!this.M0) {
                this.M0 = true;
                LocationManager locationManager2 = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
                try {
                    locationManager2.requestLocationUpdates("gps", 1L, 0.0f, this.S0);
                } catch (Exception e4) {
                    zd4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.T0);
                } catch (Exception e5) {
                    zd4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        etb.x = location2.getLatitude();
        etb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(etb.x, etb.y);
        etb.v = calculateSunriseSunset2[0];
        etb.t = calculateSunriseSunset2[1];
        etb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        etb.u = calendar2.get(5);
        Utilities.e.c(new mtb(this, b2));
        eb9Var = (eb9) this.b.L(this.a0);
        if (eb9Var != null) {
            View view = eb9Var.a;
            if (view instanceof nqb) {
                ((nqb) view).setText(x0());
            }
        }
        if (etb.p || etb.o != 1) {
            return;
        }
        etb.E(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.d6));
        hashSet.add(Integer.valueOf(etb.jd));
        hashSet.add(Integer.valueOf(etb.Db));
        hashSet.add(Integer.valueOf(etb.Cb));
        hashSet.add(Integer.valueOf(etb.Bb));
        hashSet.add(Integer.valueOf(etb.Ab));
        hashSet.add(Integer.valueOf(etb.Wc));
        hashSet.add(Integer.valueOf(etb.ta));
        hashSet.add(Integer.valueOf(etb.tb));
        hashSet.add(Integer.valueOf(etb.sb));
        hashSet.add(Integer.valueOf(etb.wb));
        hashSet.add(Integer.valueOf(etb.vb));
        hashSet.add(Integer.valueOf(etb.ub));
        hashSet.add(Integer.valueOf(etb.rb));
        hashSet.add(Integer.valueOf(etb.Uc));
        hashSet.add(Integer.valueOf(etb.ra));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.Kj));
        hashSet.add(Integer.valueOf(etb.Mj));
        hashSet.add(Integer.valueOf(etb.Di));
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !etb.i1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        lqa lqaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            lqaVar.setTitle(ue6.M0(2131752851, "BrowseThemes"));
            rqa F = this.simpleActionBar.F();
            t69 t69Var = new t69(R.raw.sun, gl.M(28.0f), gl.M(28.0f), true, null);
            this.U0 = t69Var;
            if (this.W0) {
                t69Var.H(t69Var.e[0] - 1);
            } else {
                t69Var.H(0);
            }
            t69 t69Var2 = this.U0;
            t69Var2.h = true;
            F.getClass();
            this.s = F.b(5, 0, null, t69Var2, gl.M(48.0f), null);
        } else if (b2 == 0) {
            lqaVar.setTitle(ue6.M0(2131752167, "ChatSettings"));
            sqa a = this.simpleActionBar.F().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(ue6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, ue6.M0(2131745141, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, ue6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, ue6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, ue6.M0(2131743788, "ThemeResetToDefaults"));
            if (getMessagesController().c5 == null) {
                getMessagesController().R0(new lm9(this, (byte) 20));
            }
        } else {
            lqaVar.setTitle(ue6.M0(2131753769, null));
        }
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new otb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new a86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((fd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, vxe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new u1a(this, context, (byte) 10));
        if (b2 == 0) {
            fd3 fd3Var = new fd3();
            fd3Var.n(350L);
            fd3Var.o(q53.h);
            fd3Var.C = false;
            fd3Var.m = false;
            this.b.setItemAnimator(fd3Var);
        }
        if (this.V0) {
            F0(false);
            this.V0 = false;
            this.b.z0(this.a.e.L0 - 1);
            gl.e3(new mtb(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        hd hdVar;
        int i4;
        int i5;
        if (i == or7.y4) {
            G0(null, true);
            return;
        }
        if (i == or7.C4 || i == or7.l4) {
            ub9 ub9Var = this.b;
            if (ub9Var != null) {
                ub9Var.l1();
            }
            E0();
            return;
        }
        if (i == or7.U5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == or7.t4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.r0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == or7.r4) {
            F0(true);
            return;
        }
        if (i == or7.L2) {
            dtb dtbVar = (dtb) objArr[0];
            ctb ctbVar = (ctb) objArr[1];
            if (dtbVar == this.h && ctbVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().N2);
                sb.append("/addtheme/");
                sb.append((ctbVar != null ? ctbVar.r : dtbVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new jja(getParentActivity(), null, sb2, false, sb2, false, null));
                hd hdVar2 = this.r;
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == or7.M2) {
            dtb dtbVar2 = (dtb) objArr[0];
            ctb ctbVar2 = (ctb) objArr[1];
            if (dtbVar2 == this.h && ctbVar2 == this.n && (hdVar = this.r) == null) {
                hdVar.dismiss();
                return;
            }
            return;
        }
        if (i == or7.v4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (dtb) objArr[0];
            this.n = (ctb) objArr[1];
            hd hdVar3 = new hd(3, null, getParentActivity());
            this.r = hdVar3;
            hdVar3.j0 = true;
            showDialog(hdVar3, new te8(this, (byte) 12));
            return;
        }
        if (i != or7.w4) {
            if (i == or7.X4) {
                int i6 = this.q0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == or7.U3 || i == or7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        E0();
        if (this.f == 3) {
            boolean i1 = etb.i1();
            boolean z = !i1;
            if (this.W0 != z) {
                this.W0 = z;
                t69 t69Var = this.U0;
                t69Var.K(!i1 ? t69Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.q0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof ge3) {
                        ((ge3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 16, new Class[]{vrb.class, bqb.class, li5.class, oz0.class, fwb.class, vtb.class, ptb.class, stb.class, at7.class, org.telegram.ui.Cells.f.class, utb.class, xpb.class, u78.class, olb.class, ge3.class, nr.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        arrayList.add(new eub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s8));
        int i = etb.q6;
        arrayList.add(new eub(this.b, 0, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.b, 0, new Class[]{xpb.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, i));
        int i2 = etb.M6;
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        int i3 = etb.N6;
        arrayList.add(new eub(this.b, 0, new Class[]{bqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i3));
        arrayList.add(new eub(this.b, 0, new Class[]{stb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.g7));
        arrayList.add(new eub(this.b, 0, new Class[]{stb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.h7));
        arrayList.add(new eub(this.b, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.b, 0, new Class[]{at7.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i3));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Vc));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ld));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Rb));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Nd));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Tb));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Pd));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Ub));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Rd));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Wb));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.ee));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.jc));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.fe));
        arrayList.add(new eub(this.b, 0, new Class[]{vtb.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.ec));
        int i4 = etb.H6;
        arrayList.add(new eub(this.b, 0, new Class[]{nr.class}, (Paint) null, (Drawable[]) null, (dub) null, i4));
        int i5 = etb.I6;
        arrayList.add(new eub(this.b, 0, new Class[]{nr.class}, (Paint) null, (Drawable[]) null, (dub) null, i5));
        arrayList.addAll(w4f.a(new e10(this, (byte) 21), i4, etb.G6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        or7.e().b(this, or7.y4);
        or7.e().b(this, or7.C4);
        or7.e().b(this, or7.r4);
        or7.e().b(this, or7.t4);
        or7.e().b(this, or7.l4);
        or7.e().b(this, or7.v4);
        or7.e().b(this, or7.w4);
        or7.e().b(this, or7.X4);
        getNotificationCenter().b(this, or7.R3);
        getNotificationCenter().b(this, or7.U3);
        getNotificationCenter().b(this, or7.L2);
        getNotificationCenter().b(this, or7.M2);
        getNotificationCenter().b(this, or7.U5);
        if (this.f == 0) {
            etb.k1(this.currentAccount, true);
            etb.F(true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.M0 = false;
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
        locationManager.removeUpdates(this.S0);
        locationManager.removeUpdates(this.T0);
        or7.e().n(this, or7.y4);
        or7.e().n(this, or7.C4);
        or7.e().n(this, or7.r4);
        or7.e().n(this, or7.t4);
        or7.e().n(this, or7.l4);
        or7.e().n(this, or7.v4);
        or7.e().n(this, or7.w4);
        or7.e().n(this, or7.X4);
        getNotificationCenter().n(this, or7.R3);
        getNotificationCenter().n(this, or7.U3);
        getNotificationCenter().n(this, or7.L2);
        getNotificationCenter().n(this, or7.M2);
        getNotificationCenter().n(this, or7.U5);
        etb.u1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            F0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            gl.W2(getParentActivity(), this.classGuid);
            gl.h3(getParentActivity(), this.classGuid);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(2131748001, "NewTheme");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(ue6.M0(2131751660, "CreateTheme"), new ntb(this, (byte) 1));
        showDialog(hdVar);
    }

    public final void w0() {
        dtb B0 = etb.B0();
        presentFragment(new uvb(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void y0(pdb pdbVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new zv9(this, pdbVar, (byte) 18), parentActivity);
    }

    public final void z0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences e1 = fg7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            wja.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(z2);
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
            r88 r88Var = new r88();
            r88Var.I = this;
            presentFragment(r88Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences e12 = fg7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            wja.o0 = !wja.o0;
            SharedPreferences.Editor edit3 = fg7.e1().edit();
            edit3.putBoolean("raise_to_speak", wja.o0);
            edit3.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.o0);
                return;
            }
            return;
        }
        if (i == this.G) {
            wja.q0 = !wja.q0;
            SharedPreferences.Editor edit4 = fg7.e1().edit();
            edit4.putBoolean("next_media_on_tap", wja.q0);
            edit4.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.q0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            wja.p0 = !wja.p0;
            SharedPreferences.Editor edit5 = fg7.e1().edit();
            edit5.putBoolean("raise_to_listen", wja.p0);
            edit5.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.p0);
            }
            if (!wja.p0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof bqb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((bqb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            wja.B0 = !wja.B0;
            SharedPreferences.Editor edit6 = fg7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", wja.B0);
            edit6.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.B0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            wja.C0 = !wja.C0;
            SharedPreferences.Editor edit7 = fg7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", wja.C0);
            edit7.apply();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.C0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.L) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout i5 = nm9.i(context, 1);
                CharSequence[] charSequenceArr = {ue6.M0(2131751323, "DistanceUnitsAutomatic"), ue6.M0(2131751322, "DistanceUnitsKilometers"), ue6.M0(2131751321, "DistanceUnitsMiles")};
                final int i6 = 0;
                while (i6 < 3) {
                    b79 b79Var = new b79(getParentActivity(), null);
                    float f3 = f2;
                    b79Var.setPadding(gl.M(f2), 0, gl.M(f3), 0);
                    b79Var.a(etb.w0(null, etb.g7, false), etb.w0(null, etb.E5, false));
                    b79Var.b(charSequenceArr[i6], i6 == wja.o1);
                    int i7 = etb.i6;
                    rf0 f0 = etb.f0(etb.w0(null, i7, false), 2, -1);
                    ytb M = cub.M(i7);
                    b79Var.setBackground(f0);
                    cub.j(b79Var, f0, null, M, null);
                    i5.addView(b79Var);
                    b79Var.setOnClickListener(new View.OnClickListener(this) { // from class: ftb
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
                                    wja.o1 = i8;
                                    SharedPreferences.Editor edit8 = fg7.e1().edit();
                                    edit8.putInt("distanceSystemType", wja.o1);
                                    edit8.apply();
                                    ue6.g0 = null;
                                    themeActivity.Q0 = true;
                                    zc9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    wja.m0 = i8;
                                    SharedPreferences.Editor edit9 = fg7.e1().edit();
                                    edit9.putInt("searchEngineType", wja.m0);
                                    edit9.apply();
                                    themeActivity.R0 = true;
                                    zc9 L2 = themeActivity.b.L(themeActivity.M);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.M);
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
                alertDialog$Builder.a.S = ue6.M0(2131751320, "DistanceUnitsTitle");
                alertDialog$Builder.n(i5);
                alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
                hd hdVar = alertDialog$Builder.a;
                atomicReference.set(hdVar);
                showDialog(hdVar);
                return;
            }
            return;
        }
        if (i == this.M) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout i8 = nm9.i(context, 1);
                ArrayList b4 = w0a.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i9 = 0;
                while (i9 < size) {
                    charSequenceArr2[i9] = ((w0a) b4.get(i9)).a;
                    b79 b79Var2 = new b79(getParentActivity(), null);
                    b79Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    b79Var2.a(etb.w0(null, etb.g7, false), etb.w0(null, etb.E5, false));
                    b79Var2.b(charSequenceArr2[i9], i9 == wja.m0);
                    int i10 = etb.i6;
                    rf0 f02 = etb.f0(etb.w0(null, i10, false), 2, -1);
                    ytb M2 = cub.M(i10);
                    b79Var2.setBackground(f02);
                    cub.j(b79Var2, f02, null, M2, null);
                    i8.addView(b79Var2);
                    b79Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ftb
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
                                    wja.o1 = i82;
                                    SharedPreferences.Editor edit8 = fg7.e1().edit();
                                    edit8.putInt("distanceSystemType", wja.o1);
                                    edit8.apply();
                                    ue6.g0 = null;
                                    themeActivity.Q0 = true;
                                    zc9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    wja.m0 = i82;
                                    SharedPreferences.Editor edit9 = fg7.e1().edit();
                                    edit9.putInt("searchEngineType", wja.m0);
                                    edit9.apply();
                                    themeActivity.R0 = true;
                                    zc9 L2 = themeActivity.b.L(themeActivity.M);
                                    if (L2 != null) {
                                        themeActivity.a.t(L2, themeActivity.M);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                            }
                        }
                    });
                    i9++;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder2.a.S = ue6.M0(2131745514, null);
                alertDialog$Builder2.n(i8);
                alertDialog$Builder2.g(ue6.M0(2131752562, "Cancel"), null);
                hd hdVar2 = alertDialog$Builder2.a;
                atomicReference2.set(hdVar2);
                showDialog(hdVar2);
                return;
            }
            return;
        }
        if (i == this.N) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout i11 = nm9.i(context, 1);
                b79 b79Var3 = new b79(getParentActivity(), null);
                b79Var3.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                int i12 = etb.g7;
                int w0 = etb.w0(null, i12, false);
                int i13 = etb.E5;
                b79Var3.a(w0, etb.w0(null, i13, false));
                b79Var3.b(ue6.M0(2131748181, null), !wja.r0);
                int i14 = etb.i6;
                rf0 f03 = etb.f0(etb.w0(null, i14, false), 2, -1);
                ytb M3 = cub.M(i14);
                b79Var3.setBackground(f03);
                cub.j(b79Var3, f03, null, M3, null);
                i11.addView(b79Var3);
                b79Var3.setOnClickListener(new View.OnClickListener(this) { // from class: gtb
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
                                wja.r0 = false;
                                wja.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                zc9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                k1f.c(R.raw.permission_request_microphone, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new zv9(themeActivity, atomicReference4, (byte) 17));
                                wja.r0 = true;
                                wja.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                zc9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                b79 b79Var4 = new b79(getParentActivity(), null);
                b79Var4.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                b79Var4.a(etb.w0(null, i12, false), etb.w0(null, i13, false));
                String M0 = ue6.M0(2131748178, null);
                String M02 = ue6.M0(2131748179, null);
                boolean z5 = wja.r0;
                b79Var4.a.setText(M0);
                TextView textView = b79Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                b79Var4.c.a(z5, false);
                rf0 f04 = etb.f0(etb.w0(null, i14, false), 2, -1);
                ytb M4 = cub.M(i14);
                b79Var4.setBackground(f04);
                cub.j(b79Var4, f04, null, M4, null);
                i11.addView(b79Var4);
                b79Var4.setOnClickListener(new View.OnClickListener(this) { // from class: gtb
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
                                wja.r0 = false;
                                wja.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                zc9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                k1f.c(R.raw.permission_request_microphone, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new zv9(themeActivity, atomicReference4, (byte) 17));
                                wja.r0 = true;
                                wja.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                zc9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = ue6.M0(2131748182, null);
                alertDialog$Builder3.n(i11);
                alertDialog$Builder3.g(ue6.M0(2131752562, "Cancel"), null);
                hd hdVar3 = alertDialog$Builder3.a;
                atomicReference3.set(hdVar3);
                showDialog(hdVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            wja.u0 = !wja.u0;
            SharedPreferences.Editor edit8 = fg7.e1().edit();
            edit8.putBoolean("direct_share", wja.u0);
            edit8.apply();
            npa.n(org.telegram.messenger.a.b);
            nv6.d0(dgc.t0).o();
            if (view instanceof bqb) {
                ((bqb) view).setChecked(wja.u0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().g5()) {
                getMessagesController().S4(false);
                if (view instanceof bqb) {
                    ((bqb) view).setChecked(getMessagesController().g5());
                    return;
                }
                return;
            }
            pdb pdbVar = new pdb((Object) this, (Object) view, (byte) 12);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = ue6.M0(2131751770, null);
            alertDialog$Builder4.a.U = ue6.M0(2131751771, null);
            alertDialog$Builder4.j(ue6.M0(2131751774, null), new u1a(this, pdbVar, (byte) 9));
            alertDialog$Builder4.g(ue6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = ue6.M0(2131745006, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{ue6.M0(2131751557, "Default"), ue6.M0(2131745002, "SortFirstName"), ue6.M0(2131745001, "SortLastName")}, new wv3(this, i, b3));
                    alertDialog$Builder5.g(ue6.M0(2131752562, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.t0) {
                boolean z6 = wja.a;
                mb6.i = !mb6.e(256) ? mb6.d(true) | 256 : mb6.d(true) & (-257);
                mb6.k();
                if (view instanceof bqb) {
                    ((bqb) view).setChecked(wja.f());
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!ue6.a0 || f > gl.M(76.0f)) && (ue6.a0 || f < view.getMeasuredWidth() - gl.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                at7 at7Var = (at7) view;
                if (etb.o == 0) {
                    etb.o = 2;
                    at7Var.setChecked(true);
                } else {
                    etb.o = 0;
                    at7Var.setChecked(false);
                }
                etb.u1();
                etb.E(true);
                boolean z7 = etb.o != 0;
                String A0 = z7 ? etb.A0() : ue6.M0(2131753768, "AutoNightThemeOff");
                if (z7) {
                    int i15 = etb.o;
                    A0 = rw6.o(i15 == 1 ? ue6.M0(2131753772, "AutoNightScheduled") : i15 == 3 ? ue6.M0(2131753771, "AutoNightSystemDefault") : ue6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                }
                at7Var.b(ue6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z7, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!ue6.a0 || f > gl.M(76.0f)) && (ue6.a0 || f < view.getMeasuredWidth() - gl.M(76.0f))) {
                    presentFragment(new b3d(null));
                    return;
                }
                at7 at7Var2 = (at7) view;
                fg7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
                if (tL_webBrowserSettings != null) {
                    messagesController.I5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                at7Var2.setChecked(getMessagesController().S2());
                return;
            }
            if (i == this.S) {
                if (etb.o != 0) {
                    etb.o = 0;
                    F0(true);
                    etb.E(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (etb.o != 1) {
                    etb.o = 1;
                    if (etb.p) {
                        G0(null, true);
                    }
                    F0(true);
                    etb.E(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (etb.o != 2) {
                    etb.o = 2;
                    F0(true);
                    etb.E(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (etb.o != 3) {
                    etb.o = 3;
                    F0(true);
                    etb.E(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z8 = !etb.p;
                etb.p = z8;
                ((bqb) view).setChecked(z8);
                F0(true);
                if (etb.p) {
                    G0(null, true);
                }
                etb.E(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = etb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = etb.s;
                    i3 = i2 / 60;
                }
                int i16 = i2 - (i3 * 60);
                final vrb vrbVar = (vrb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: htb
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                        int i19 = (i17 * 60) + i18;
                        int i20 = ThemeActivity.this.b0;
                        int i21 = i;
                        vrb vrbVar2 = vrbVar;
                        if (i21 == i20) {
                            etb.r = i19;
                            vrbVar2.c(ue6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        } else {
                            etb.s = i19;
                            vrbVar2.c(ue6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        }
                    }
                }, i3, i16, true));
                return;
            }
            if (i == this.Z) {
                G0(null, true);
                return;
            }
            if (i == this.createNewThemeRow) {
                v0();
                return;
            }
            if (i == this.z0) {
                w0();
                return;
            }
            if (i == this.stickersRow) {
                presentFragment(new StickersActivity(0, null));
            } else if (i == this.B0) {
                presentFragment(new vta());
            } else if (i == this.liteModeRow) {
                presentFragment(new ub6());
            }
        }
    }
}
