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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements jr7 {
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
    public final ng6 S0;
    public int T;
    public final ng6 T0;
    public int U;
    public r69 U0;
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
    public tb9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public rtb c;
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
    public btb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public atb n;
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
    public rqa s;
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
    /* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public btb d;
        public atb e;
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
            paint.setAlpha(nr7.d4);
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
            accessibilityNodeInfo.setText(ve6.M0(2131751972, "ColorPickerMainColor"));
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
        this.S0 = new ng6(this, b);
        this.T0 = new ng6(this, b);
        this.f = i;
        E0(true);
    }

    public static void G0(final int i, final ysb ysbVar, final shc shcVar, final Context context) {
        final fg7 s1 = fg7.s1(i);
        final String str = s1.l4.Y2.f;
        String str2 = s1.l4.Z2.f;
        final int f = s1.l4.O0.f();
        if (TextUtils.isEmpty(str) || !s1.l4.l.f) {
            shcVar.a(Boolean.TRUE);
            return;
        }
        yx0 h = mm9.h(1, ysbVar, context, false);
        LinearLayout i2 = mm9.i(context, 1);
        i2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        h.N = i2;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(80.0f);
        int i3 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.v0(i3, ysbVar));
        wtb M2 = aub.M(i3);
        frameLayout.setBackground(K);
        aub.j(frameLayout, K, M2, null, ysbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, uxe.e(50, 50, 17));
        i2.addView(frameLayout, uxe.t(80, 80, 1, 0, 20, 0, 8));
        int i4 = ctb.j5;
        TextView b = u5f.b(context, 20.0f, i4, true, ysbVar);
        b.setText(ve6.M0(2131754292, null));
        b.setGravity(17);
        i2.addView(b, uxe.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = u5f.b(context, 14.0f, i4, false, ysbVar);
        b2.setText(gl.T2(ve6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        i2.addView(b2, uxe.t(-1, -2, 7, 24, 0, 24, 0));
        final o51 o51Var = new o51(ysbVar, context, true);
        o51Var.i(ve6.M0(2131754298, null), false, true);
        o51Var.setOnClickListener(new View.OnClickListener() { // from class: gtb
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
                final ysb ysbVar2 = ysbVar;
                final int i6 = f;
                final shc shcVar2 = shcVar;
                final yx0[] yx0VarArr = r9;
                j1f.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new shc() { // from class: htb
                    @Override // shc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final o51 o51Var3 = o51.this;
                        if (!booleanValue) {
                            o51Var3.setLoading(false);
                            return;
                        }
                        final fg7 fg7Var2 = fg7Var;
                        ngc a2 = fg7Var2.a2();
                        final int i7 = i5;
                        final Context context3 = context2;
                        final ysb ysbVar3 = ysbVar2;
                        final int i8 = i6;
                        final shc shcVar3 = shcVar2;
                        final yx0[] yx0VarArr2 = yx0VarArr;
                        a2.a(str3, null, new shc() { // from class: itb
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [jtb, phc] */
                            @Override // shc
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
                                x4d b3 = x4d.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final ix0 ix0Var = new ix0(context3, ysbVar3);
                                final int i9 = i8;
                                final shc shcVar4 = shcVar3;
                                ?? r6 = new phc() { // from class: jtb
                                    @Override // phc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i9) : ((Boolean) obj3).booleanValue();
                                        ix0Var.m(false);
                                        shcVar4.a(Boolean.valueOf(booleanValue2));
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
        i2.addView(o51Var, uxe.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final yx0[] yx0VarArr = {h};
        h.G();
    }

    public static String w0() {
        int i = ctb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = ctb.t;
        int i4 = i3 / 60;
        return ve6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final void A0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        tb9 tb9Var = this.b;
        if (tb9Var == null || !tb9Var.H || (f0Var = this.a) == null) {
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
            E0(true);
        }
    }

    public final boolean B0(int i, boolean z) {
        if (i == vja.U0) {
            return false;
        }
        vja.U0 = i;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("bubbleRadius", vja.U0);
        edit.commit();
        yc9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof ttb) {
                ttb ttbVar = (ttb) view;
                yc2[] cells = ttbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                ttbVar.invalidate();
            }
        }
        yc9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof ntb) {
                ntb ntbVar = (ntb) view2;
                if (z) {
                    ntbVar.requestLayout();
                } else {
                    ntbVar.invalidate();
                }
            }
        }
        D0();
        return true;
    }

    public final boolean C0(int i) {
        if (i != vja.S0) {
            vja.S0 = i;
            vja.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", vja.S0);
                edit.commit();
                ctb.P();
                yc9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof ttb) {
                        yc2[] cells = ((ttb) view).a.getCells();
                        for (int i2 = 0; i2 < cells.length; i2++) {
                            cells[i2].getMessageObject().S1 = false;
                            cells[i2].requestLayout();
                        }
                    }
                }
                D0();
                return true;
            }
        }
        return false;
    }

    public final void D0() {
        xsb xsbVar;
        if (this.s == null) {
            return;
        }
        btb B0 = ctb.B0();
        atb i = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = gl.P1() ? 18 : 16;
        btb B02 = ctb.B0();
        if (vja.S0 == i2 && vja.U0 == 17 && B02.T && B02.Z == ctb.n && (i == null || (xsbVar = i.y) == null || "d".equals(xsbVar.c))) {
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
    public final void E0(boolean z) {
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
        int size = ctb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            btb btbVar = (btb) ctb.F.get(i8);
            if (b == 0 || b == 3 || ((btbVar.b != null || btbVar.o()) && ((tL_theme = btbVar.G) == null || tL_theme.document != null))) {
                if (btbVar.b != null) {
                    arrayList2.add(btbVar);
                } else {
                    arrayList.add(btbVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new esa((byte) 8));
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
            boolean z2 = ctb.B0().X != 0;
            this.w = z2;
            rtb rtbVar = this.c;
            if (rtbVar != null) {
                rtbVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.L0;
                this.L0 = i11 + 1;
                this.r0 = i11;
            }
            int i12 = this.L0;
            this.L0 = i12 + 1;
            this.l0 = i12;
            btb B0 = ctb.B0();
            atb i13 = B0.i(false);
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
            if (vja.p0) {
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
            int i25 = ctb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.L0 = i26;
                this.Y = i22 + 2;
                if (ctb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.L0 = i24;
                    this.a0 = i22 + 4;
                    if (ctb.o != 0) {
                        this.h0 = i24;
                        this.L0 = i24 + 2;
                        this.p0 = i24 + 1;
                        boolean z3 = ctb.J.X != 0;
                        this.w = z3;
                        rtb rtbVar2 = this.c;
                        if (rtbVar2 != null) {
                            rtbVar2.setDrawDivider(z3);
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
                    if (ctb.o != 0) {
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
                if (ctb.o != 0) {
                }
            }
        }
        rtb rtbVar3 = this.c;
        if (rtbVar3 != null) {
            int width = this.b.getWidth();
            int i29 = rtbVar3.o3;
            org.telegram.ui.Cells.e eVar = rtbVar3.k3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (rtbVar3.j3 != (rtbVar3.n3 == 1 ? ctb.J : ctb.B0())) {
                    rtbVar3.G1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.N0) != (i3 = ctb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        db9 db9Var = (db9) this.b.L(i32);
                        if (db9Var != null) {
                            View view = db9Var.a;
                            if (view instanceof dwb) {
                                ((dwb) view).setTypeChecked(i32 == ctb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = ctb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.N0;
                        if (i34 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, ctb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, ctb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.N0;
                        if (i35 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, ctb.p ? 4 : 5);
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
                            this.a.q(i31, ctb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.O0;
                    boolean z5 = ctb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, ctb.p ? 2 : 3);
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
            this.O0 = ctb.p;
            this.N0 = ctb.o;
        }
        D0();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(Location location, boolean z) {
        Location location2;
        db9 db9Var;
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
                    int i = ctb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, ctb.w0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = ve6.M0(2131749293, "GpsDisabledAlertText");
                    alertDialog$Builder.j(ve6.M0(2131751763, "ConnectingToProxyEnable"), new ltb(this, b));
                    alertDialog$Builder.g(ve6.M0(2131752562, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    ae4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.M0) {
                    }
                    if (location2 == null) {
                    }
                    ctb.x = location2.getLatitude();
                    ctb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(ctb.x, ctb.y);
                    ctb.v = calculateSunriseSunset[0];
                    ctb.t = calculateSunriseSunset[1];
                    ctb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    ctb.u = calendar.get(5);
                    Utilities.e.c(new ktb(this, b2));
                    db9Var = (db9) this.b.L(this.a0);
                    if (db9Var != null) {
                    }
                    if (ctb.p) {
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
                    ae4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.T0);
                } catch (Exception e5) {
                    ae4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        ctb.x = location2.getLatitude();
        ctb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(ctb.x, ctb.y);
        ctb.v = calculateSunriseSunset2[0];
        ctb.t = calculateSunriseSunset2[1];
        ctb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        ctb.u = calendar2.get(5);
        Utilities.e.c(new ktb(this, b2));
        db9Var = (db9) this.b.L(this.a0);
        if (db9Var != null) {
            View view = db9Var.a;
            if (view instanceof lqb) {
                ((lqb) view).setText(w0());
            }
        }
        if (ctb.p || ctb.o != 1) {
            return;
        }
        ctb.E(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.d6));
        hashSet.add(Integer.valueOf(ctb.jd));
        hashSet.add(Integer.valueOf(ctb.Db));
        hashSet.add(Integer.valueOf(ctb.Cb));
        hashSet.add(Integer.valueOf(ctb.Bb));
        hashSet.add(Integer.valueOf(ctb.Ab));
        hashSet.add(Integer.valueOf(ctb.Wc));
        hashSet.add(Integer.valueOf(ctb.ta));
        hashSet.add(Integer.valueOf(ctb.tb));
        hashSet.add(Integer.valueOf(ctb.sb));
        hashSet.add(Integer.valueOf(ctb.wb));
        hashSet.add(Integer.valueOf(ctb.vb));
        hashSet.add(Integer.valueOf(ctb.ub));
        hashSet.add(Integer.valueOf(ctb.rb));
        hashSet.add(Integer.valueOf(ctb.Uc));
        hashSet.add(Integer.valueOf(ctb.ra));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.Kj));
        hashSet.add(Integer.valueOf(ctb.Mj));
        hashSet.add(Integer.valueOf(ctb.Di));
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !ctb.i1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        kqa kqaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            kqaVar.setTitle(ve6.M0(2131752851, "BrowseThemes"));
            qqa F = this.simpleActionBar.F();
            r69 r69Var = new r69(R.raw.sun, gl.M(28.0f), gl.M(28.0f), true, null);
            this.U0 = r69Var;
            if (this.W0) {
                r69Var.H(r69Var.e[0] - 1);
            } else {
                r69Var.H(0);
            }
            r69 r69Var2 = this.U0;
            r69Var2.h = true;
            F.getClass();
            this.s = F.b(5, 0, null, r69Var2, gl.M(48.0f), null);
        } else if (b2 == 0) {
            kqaVar.setTitle(ve6.M0(2131752167, "ChatSettings"));
            rqa a = this.simpleActionBar.F().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(ve6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, ve6.M0(2131745146, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, ve6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, ve6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, ve6.M0(2131743793, "ThemeResetToDefaults"));
            if (getMessagesController().c5 == null) {
                getMessagesController().R0(new km9(this, (byte) 20));
            }
        } else {
            kqaVar.setTitle(ve6.M0(2131753769, null));
        }
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mtb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new b86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((fd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, uxe.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t1a(this, context, (byte) 10));
        if (b2 == 0) {
            fd3 fd3Var = new fd3();
            fd3Var.n(350L);
            fd3Var.o(q53.h);
            fd3Var.C = false;
            fd3Var.m = false;
            this.b.setItemAnimator(fd3Var);
        }
        if (this.V0) {
            E0(false);
            this.V0 = false;
            this.b.z0(this.a.e.L0 - 1);
            gl.e3(new ktb(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        hd hdVar;
        int i4;
        int i5;
        if (i == nr7.y4) {
            F0(null, true);
            return;
        }
        if (i == nr7.C4 || i == nr7.l4) {
            tb9 tb9Var = this.b;
            if (tb9Var != null) {
                tb9Var.l1();
            }
            D0();
            return;
        }
        if (i == nr7.U5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == nr7.t4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.r0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == nr7.r4) {
            E0(true);
            return;
        }
        if (i == nr7.L2) {
            btb btbVar = (btb) objArr[0];
            atb atbVar = (atb) objArr[1];
            if (btbVar == this.h && atbVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().N2);
                sb.append("/addtheme/");
                sb.append((atbVar != null ? atbVar.r : btbVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new ija(getParentActivity(), null, sb2, false, sb2, false, null));
                hd hdVar2 = this.r;
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == nr7.M2) {
            btb btbVar2 = (btb) objArr[0];
            atb atbVar2 = (atb) objArr[1];
            if (btbVar2 == this.h && atbVar2 == this.n && (hdVar = this.r) == null) {
                hdVar.dismiss();
                return;
            }
            return;
        }
        if (i == nr7.v4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (btb) objArr[0];
            this.n = (atb) objArr[1];
            hd hdVar3 = new hd(3, null, getParentActivity());
            this.r = hdVar3;
            hdVar3.j0 = true;
            showDialog(hdVar3, new se8(this, (byte) 12));
            return;
        }
        if (i != nr7.w4) {
            if (i == nr7.X4) {
                int i6 = this.q0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == nr7.U3 || i == nr7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        D0();
        if (this.f == 3) {
            boolean i1 = ctb.i1();
            boolean z = !i1;
            if (this.W0 != z) {
                this.W0 = z;
                r69 r69Var = this.U0;
                r69Var.K(!i1 ? r69Var.e[0] - 1 : 0);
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
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 16, new Class[]{trb.class, zpb.class, mi5.class, oz0.class, dwb.class, ttb.class, ntb.class, qtb.class, zs7.class, org.telegram.ui.Cells.f.class, stb.class, vpb.class, t78.class, nlb.class, ge3.class, nr.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.s8));
        int i = ctb.q6;
        arrayList.add(new cub(this.b, 0, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.b, 0, new Class[]{vpb.class}, new String[]{"imageView"}, (Drawable[]) null, (bub) null, i));
        int i2 = ctb.M6;
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        int i3 = ctb.N6;
        arrayList.add(new cub(this.b, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i3));
        arrayList.add(new cub(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.g7));
        arrayList.add(new cub(this.b, 0, new Class[]{qtb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.h7));
        arrayList.add(new cub(this.b, 0, new Class[]{zs7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.b, 0, new Class[]{zs7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i3));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Vc));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ld));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Rb));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Nd));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Tb));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Pd));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Ub));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Rd));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Wb));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.ee));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.jc));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.fe));
        arrayList.add(new cub(this.b, 0, new Class[]{ttb.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.ec));
        int i4 = ctb.H6;
        arrayList.add(new cub(this.b, 0, new Class[]{nr.class}, (Paint) null, (Drawable[]) null, (bub) null, i4));
        int i5 = ctb.I6;
        arrayList.add(new cub(this.b, 0, new Class[]{nr.class}, (Paint) null, (Drawable[]) null, (bub) null, i5));
        arrayList.addAll(v4f.a(new e10(this, (byte) 21), i4, ctb.G6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nr7.e().b(this, nr7.y4);
        nr7.e().b(this, nr7.C4);
        nr7.e().b(this, nr7.r4);
        nr7.e().b(this, nr7.t4);
        nr7.e().b(this, nr7.l4);
        nr7.e().b(this, nr7.v4);
        nr7.e().b(this, nr7.w4);
        nr7.e().b(this, nr7.X4);
        getNotificationCenter().b(this, nr7.R3);
        getNotificationCenter().b(this, nr7.U3);
        getNotificationCenter().b(this, nr7.L2);
        getNotificationCenter().b(this, nr7.M2);
        getNotificationCenter().b(this, nr7.U5);
        if (this.f == 0) {
            ctb.k1(this.currentAccount, true);
            ctb.F(true);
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
        nr7.e().n(this, nr7.y4);
        nr7.e().n(this, nr7.C4);
        nr7.e().n(this, nr7.r4);
        nr7.e().n(this, nr7.t4);
        nr7.e().n(this, nr7.l4);
        nr7.e().n(this, nr7.v4);
        nr7.e().n(this, nr7.w4);
        nr7.e().n(this, nr7.X4);
        getNotificationCenter().n(this, nr7.R3);
        getNotificationCenter().n(this, nr7.U3);
        getNotificationCenter().n(this, nr7.L2);
        getNotificationCenter().n(this, nr7.M2);
        getNotificationCenter().n(this, nr7.U5);
        ctb.u1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.a != null) {
            E0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            gl.W2(getParentActivity(), this.classGuid);
            gl.h3(getParentActivity(), this.classGuid);
        }
    }

    public final void u0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ve6.M0(2131748004, "NewTheme");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(ve6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(ve6.M0(2131751660, "CreateTheme"), new ltb(this, (byte) 1));
        showDialog(hdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        btb B0 = ctb.B0();
        presentFragment(new svb(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void x0(sdb sdbVar) {
        Activity parentActivity = getParentActivity();
        G0(this.currentAccount, getResourceProvider(), new yv9(this, sdbVar, (byte) 18), parentActivity);
    }

    public final void y0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences e1 = fg7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            vja.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof zpb) {
                ((zpb) view).setChecked(z2);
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
            q88 q88Var = new q88();
            q88Var.I = this;
            presentFragment(q88Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences e12 = fg7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof zpb) {
                ((zpb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            vja.o0 = !vja.o0;
            SharedPreferences.Editor edit3 = fg7.e1().edit();
            edit3.putBoolean("raise_to_speak", vja.o0);
            edit3.apply();
            if (view instanceof zpb) {
                ((zpb) view).setChecked(vja.o0);
                return;
            }
            return;
        }
        if (i == this.G) {
            vja.q0 = !vja.q0;
            SharedPreferences.Editor edit4 = fg7.e1().edit();
            edit4.putBoolean("next_media_on_tap", vja.q0);
            edit4.apply();
            if (view instanceof zpb) {
                ((zpb) view).setChecked(vja.q0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            vja.p0 = !vja.p0;
            SharedPreferences.Editor edit5 = fg7.e1().edit();
            edit5.putBoolean("raise_to_listen", vja.p0);
            edit5.apply();
            if (view instanceof zpb) {
                ((zpb) view).setChecked(vja.p0);
            }
            if (!vja.p0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof zpb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((zpb) childAt).setChecked(false);
                        }
                    }
                }
            }
            E0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            vja.B0 = !vja.B0;
            SharedPreferences.Editor edit6 = fg7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", vja.B0);
            edit6.apply();
            if (view instanceof zpb) {
                ((zpb) view).setChecked(vja.B0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            vja.C0 = !vja.C0;
            SharedPreferences.Editor edit7 = fg7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", vja.C0);
            edit7.apply();
            if (view instanceof zpb) {
                ((zpb) view).setChecked(vja.C0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.L) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout i5 = mm9.i(context, 1);
                CharSequence[] charSequenceArr = {ve6.M0(2131751323, "DistanceUnitsAutomatic"), ve6.M0(2131751322, "DistanceUnitsKilometers"), ve6.M0(2131751321, "DistanceUnitsMiles")};
                final int i6 = 0;
                while (i6 < 3) {
                    z69 z69Var = new z69(getParentActivity(), null);
                    float f3 = f2;
                    z69Var.setPadding(gl.M(f2), 0, gl.M(f3), 0);
                    z69Var.a(ctb.w0(null, ctb.g7, false), ctb.w0(null, ctb.E5, false));
                    z69Var.b(charSequenceArr[i6], i6 == vja.o1);
                    int i7 = ctb.i6;
                    rf0 f0 = ctb.f0(ctb.w0(null, i7, false), 2, -1);
                    wtb M = aub.M(i7);
                    z69Var.setBackground(f0);
                    aub.j(z69Var, f0, null, M, null);
                    i5.addView(z69Var);
                    z69Var.setOnClickListener(new View.OnClickListener(this) { // from class: dtb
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
                                    vja.o1 = i8;
                                    SharedPreferences.Editor edit8 = fg7.e1().edit();
                                    edit8.putInt("distanceSystemType", vja.o1);
                                    edit8.apply();
                                    ve6.g0 = null;
                                    themeActivity.Q0 = true;
                                    yc9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    vja.m0 = i8;
                                    SharedPreferences.Editor edit9 = fg7.e1().edit();
                                    edit9.putInt("searchEngineType", vja.m0);
                                    edit9.apply();
                                    themeActivity.R0 = true;
                                    yc9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder.a.S = ve6.M0(2131751320, "DistanceUnitsTitle");
                alertDialog$Builder.n(i5);
                alertDialog$Builder.g(ve6.M0(2131752562, "Cancel"), null);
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
                LinearLayout i8 = mm9.i(context, 1);
                ArrayList b4 = u0a.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i9 = 0;
                while (i9 < size) {
                    charSequenceArr2[i9] = ((u0a) b4.get(i9)).a;
                    z69 z69Var2 = new z69(getParentActivity(), null);
                    z69Var2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    z69Var2.a(ctb.w0(null, ctb.g7, false), ctb.w0(null, ctb.E5, false));
                    z69Var2.b(charSequenceArr2[i9], i9 == vja.m0);
                    int i10 = ctb.i6;
                    rf0 f02 = ctb.f0(ctb.w0(null, i10, false), 2, -1);
                    wtb M2 = aub.M(i10);
                    z69Var2.setBackground(f02);
                    aub.j(z69Var2, f02, null, M2, null);
                    i8.addView(z69Var2);
                    z69Var2.setOnClickListener(new View.OnClickListener(this) { // from class: dtb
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
                                    vja.o1 = i82;
                                    SharedPreferences.Editor edit8 = fg7.e1().edit();
                                    edit8.putInt("distanceSystemType", vja.o1);
                                    edit8.apply();
                                    ve6.g0 = null;
                                    themeActivity.Q0 = true;
                                    yc9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    vja.m0 = i82;
                                    SharedPreferences.Editor edit9 = fg7.e1().edit();
                                    edit9.putInt("searchEngineType", vja.m0);
                                    edit9.apply();
                                    themeActivity.R0 = true;
                                    yc9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder2.a.S = ve6.M0(2131745519, null);
                alertDialog$Builder2.n(i8);
                alertDialog$Builder2.g(ve6.M0(2131752562, "Cancel"), null);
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
                LinearLayout i11 = mm9.i(context, 1);
                z69 z69Var3 = new z69(getParentActivity(), null);
                z69Var3.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                int i12 = ctb.g7;
                int w0 = ctb.w0(null, i12, false);
                int i13 = ctb.E5;
                z69Var3.a(w0, ctb.w0(null, i13, false));
                z69Var3.b(ve6.M0(2131748184, null), !vja.r0);
                int i14 = ctb.i6;
                rf0 f03 = ctb.f0(ctb.w0(null, i14, false), 2, -1);
                wtb M3 = aub.M(i14);
                z69Var3.setBackground(f03);
                aub.j(z69Var3, f03, null, M3, null);
                i11.addView(z69Var3);
                z69Var3.setOnClickListener(new View.OnClickListener(this) { // from class: etb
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
                                vja.r0 = false;
                                vja.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                yc9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                j1f.c(R.raw.permission_request_microphone, 2131747029, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new yv9(themeActivity, atomicReference4, (byte) 17));
                                vja.r0 = true;
                                vja.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                yc9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                z69 z69Var4 = new z69(getParentActivity(), null);
                z69Var4.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                z69Var4.a(ctb.w0(null, i12, false), ctb.w0(null, i13, false));
                String M0 = ve6.M0(2131748181, null);
                String M02 = ve6.M0(2131748182, null);
                boolean z5 = vja.r0;
                z69Var4.a.setText(M0);
                TextView textView = z69Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                z69Var4.c.a(z5, false);
                rf0 f04 = ctb.f0(ctb.w0(null, i14, false), 2, -1);
                wtb M4 = aub.M(i14);
                z69Var4.setBackground(f04);
                aub.j(z69Var4, f04, null, M4, null);
                i11.addView(z69Var4);
                z69Var4.setOnClickListener(new View.OnClickListener(this) { // from class: etb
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
                                vja.r0 = false;
                                vja.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                yc9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                j1f.c(R.raw.permission_request_microphone, 2131747029, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new yv9(themeActivity, atomicReference4, (byte) 17));
                                vja.r0 = true;
                                vja.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                yc9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = ve6.M0(2131748185, null);
                alertDialog$Builder3.n(i11);
                alertDialog$Builder3.g(ve6.M0(2131752562, "Cancel"), null);
                hd hdVar3 = alertDialog$Builder3.a;
                atomicReference3.set(hdVar3);
                showDialog(hdVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            vja.u0 = !vja.u0;
            SharedPreferences.Editor edit8 = fg7.e1().edit();
            edit8.putBoolean("direct_share", vja.u0);
            edit8.apply();
            mpa.n(org.telegram.messenger.a.b);
            ov6.d0(bgc.t0).o();
            if (view instanceof zpb) {
                ((zpb) view).setChecked(vja.u0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().g5()) {
                getMessagesController().S4(false);
                if (view instanceof zpb) {
                    ((zpb) view).setChecked(getMessagesController().g5());
                    return;
                }
                return;
            }
            sdb sdbVar = new sdb((Object) this, (Object) view, (byte) 11);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = ve6.M0(2131751770, null);
            alertDialog$Builder4.a.U = ve6.M0(2131751771, null);
            alertDialog$Builder4.j(ve6.M0(2131751774, null), new t1a(this, sdbVar, (byte) 9));
            alertDialog$Builder4.g(ve6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = ve6.M0(2131745011, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{ve6.M0(2131751557, "Default"), ve6.M0(2131745007, "SortFirstName"), ve6.M0(2131745006, "SortLastName")}, new xv3(this, i, b3));
                    alertDialog$Builder5.g(ve6.M0(2131752562, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.t0) {
                boolean z6 = vja.a;
                mb6.i = !mb6.e(256) ? mb6.d(true) | 256 : mb6.d(true) & (-257);
                mb6.k();
                if (view instanceof zpb) {
                    ((zpb) view).setChecked(vja.f());
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!ve6.a0 || f > gl.M(76.0f)) && (ve6.a0 || f < view.getMeasuredWidth() - gl.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                zs7 zs7Var = (zs7) view;
                if (ctb.o == 0) {
                    ctb.o = 2;
                    zs7Var.setChecked(true);
                } else {
                    ctb.o = 0;
                    zs7Var.setChecked(false);
                }
                ctb.u1();
                ctb.E(true);
                boolean z7 = ctb.o != 0;
                String A0 = z7 ? ctb.A0() : ve6.M0(2131753768, "AutoNightThemeOff");
                if (z7) {
                    int i15 = ctb.o;
                    A0 = sw6.o(i15 == 1 ? ve6.M0(2131753772, "AutoNightScheduled") : i15 == 3 ? ve6.M0(2131753771, "AutoNightSystemDefault") : ve6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                }
                zs7Var.b(ve6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z7, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!ve6.a0 || f > gl.M(76.0f)) && (ve6.a0 || f < view.getMeasuredWidth() - gl.M(76.0f))) {
                    presentFragment(new a3d(null));
                    return;
                }
                zs7 zs7Var2 = (zs7) view;
                fg7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
                if (tL_webBrowserSettings != null) {
                    messagesController.I5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                zs7Var2.setChecked(getMessagesController().S2());
                return;
            }
            if (i == this.S) {
                if (ctb.o != 0) {
                    ctb.o = 0;
                    E0(true);
                    ctb.E(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (ctb.o != 1) {
                    ctb.o = 1;
                    if (ctb.p) {
                        F0(null, true);
                    }
                    E0(true);
                    ctb.E(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (ctb.o != 2) {
                    ctb.o = 2;
                    E0(true);
                    ctb.E(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (ctb.o != 3) {
                    ctb.o = 3;
                    E0(true);
                    ctb.E(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z8 = !ctb.p;
                ctb.p = z8;
                ((zpb) view).setChecked(z8);
                E0(true);
                if (ctb.p) {
                    F0(null, true);
                }
                ctb.E(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = ctb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = ctb.s;
                    i3 = i2 / 60;
                }
                int i16 = i2 - (i3 * 60);
                final trb trbVar = (trb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: ftb
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                        int i19 = (i17 * 60) + i18;
                        int i20 = ThemeActivity.this.b0;
                        int i21 = i;
                        trb trbVar2 = trbVar;
                        if (i21 == i20) {
                            ctb.r = i19;
                            trbVar2.c(ve6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        } else {
                            ctb.s = i19;
                            trbVar2.c(ve6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        }
                    }
                }, i3, i16, true));
                return;
            }
            if (i == this.Z) {
                F0(null, true);
                return;
            }
            if (i == this.createNewThemeRow) {
                u0();
                return;
            }
            if (i == this.z0) {
                v0();
                return;
            }
            if (i == this.stickersRow) {
                presentFragment(new StickersActivity(0, null));
            } else if (i == this.B0) {
                presentFragment(new uta());
            } else if (i == this.liteModeRow) {
                presentFragment(new ub6());
            }
        }
    }

    public final /* synthetic */ int z0() {
        return this.sensitiveContentRow;
    }
}
