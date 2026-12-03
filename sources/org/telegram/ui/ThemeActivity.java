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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements as7 {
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
    public final ih6 S0;
    public int T;
    public final ih6 T0;
    public int U;
    public l79 U0;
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
    public mc9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public lub c;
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
    public vtb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public utb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public qd r;
    public int r0;
    private int raiseToListenRow;
    public ira s;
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
    /* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public vtb d;
        public utb e;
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
            float M = pl.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(es7.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (pl.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, pl.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (pl.M(7.0f) * this.c), measuredHeight, pl.M(2.0f), paint);
                canvas.drawCircle((pl.M(7.0f) * this.c) + measuredWidth, measuredHeight, pl.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * pl.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(qf6.M0(2131751972, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(62.0f), TLObject.FLAG_30));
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
        this.S0 = new ih6(this, b);
        this.T0 = new ih6(this, b);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final stb stbVar, final qic qicVar, final Context context) {
        final ah7 s1 = ah7.s1(i);
        final String str = s1.n4.Z2.f;
        String str2 = s1.n4.a3.f;
        final int f = s1.n4.P0.f();
        if (TextUtils.isEmpty(str) || !s1.n4.l.f) {
            qicVar.a(Boolean.TRUE);
            return;
        }
        ly0 g = ep9.g(1, stbVar, context, false);
        LinearLayout i2 = ep9.i(context, 1);
        i2.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        g.N = i2;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pl.M(80.0f);
        int i3 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i3, stbVar));
        qub M2 = uub.M(i3);
        frameLayout.setBackground(K);
        uub.j(frameLayout, K, M2, null, stbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, sye.e(50, 50, 17));
        i2.addView(frameLayout, sye.t(80, 80, 1, 0, 20, 0, 8));
        int i4 = wtb.j5;
        TextView b = t6f.b(context, 20.0f, i4, true, stbVar);
        b.setText(qf6.M0(2131754292, null));
        b.setGravity(17);
        i2.addView(b, sye.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = t6f.b(context, 14.0f, i4, false, stbVar);
        b2.setText(pl.U2(qf6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        i2.addView(b2, sye.t(-1, -2, 7, 24, 0, 24, 0));
        final b61 b61Var = new b61(stbVar, context, true);
        b61Var.i(qf6.M0(2131754298, null), false, true);
        b61Var.setOnClickListener(new View.OnClickListener() { // from class: aub
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final b61 b61Var2 = b61.this;
                if (b61Var2.R) {
                    return;
                }
                b61Var2.setLoading(true);
                final ah7 ah7Var = s1;
                final String str3 = str;
                final int i5 = i;
                final Context context2 = context;
                final stb stbVar2 = stbVar;
                final int i6 = f;
                final qic qicVar2 = qicVar;
                final ly0[] ly0VarArr = r9;
                h2f.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new qic() { // from class: bub
                    @Override // qic
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final b61 b61Var3 = b61.this;
                        if (!booleanValue) {
                            b61Var3.setLoading(false);
                            return;
                        }
                        final ah7 ah7Var2 = ah7Var;
                        lhc a2 = ah7Var2.a2();
                        final int i7 = i5;
                        final Context context3 = context2;
                        final stb stbVar3 = stbVar2;
                        final int i8 = i6;
                        final qic qicVar3 = qicVar2;
                        final ly0[] ly0VarArr2 = ly0VarArr;
                        a2.a(str3, null, new qic() { // from class: cub
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [dub, nic] */
                            @Override // qic
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                b61 b61Var4 = b61.this;
                                if (l == null) {
                                    b61Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User X1 = ah7Var2.X1(l);
                                if (X1 == null) {
                                    b61Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    b61Var4.setLoading(false);
                                    return;
                                }
                                x5d b3 = x5d.b(i7, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final vx0 vx0Var = new vx0(context3, stbVar3);
                                final int i9 = i8;
                                final qic qicVar4 = qicVar3;
                                ?? r6 = new nic() { // from class: dub
                                    @Override // nic
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i9) : ((Boolean) obj3).booleanValue();
                                        vx0Var.m(false);
                                        qicVar4.a(Boolean.valueOf(booleanValue2));
                                        e S2 = LaunchActivity.S();
                                        if (!booleanValue2 || S2 == null) {
                                            return;
                                        }
                                        zt2.v(null, 2131754294, c41.b0(S2), R.raw.contact_check, 36);
                                    }
                                };
                                vx0Var.M0 = r6;
                                nx0 nx0Var = vx0Var.E;
                                if (nx0Var != 0) {
                                    nx0Var.setOnVerifiedAge(r6);
                                }
                                vx0Var.B(true);
                                vx0Var.C0 = false;
                                vx0Var.m0 = S.getParentActivity();
                                vx0Var.x(S, b3);
                                vx0Var.show();
                                b61Var4.setLoading(false);
                                ly0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        i2.addView(b61Var, sye.t(-1, 48, 7, 2, 29, 2, 14));
        g.show();
        final ly0[] ly0VarArr = {g};
        g.F();
    }

    public static String x0() {
        int i = wtb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = wtb.t;
        int i4 = i3 / 60;
        return qf6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final /* synthetic */ int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        mc9 mc9Var = this.b;
        if (mc9Var == null || !mc9Var.H || (f0Var = this.a) == null) {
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
        if (i == mka.T0) {
            return false;
        }
        mka.T0 = i;
        SharedPreferences.Editor edit = ah7.e1().edit();
        edit.putInt("bubbleRadius", mka.T0);
        edit.commit();
        pd9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof nub) {
                nub nubVar = (nub) view;
                md2[] cells = nubVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                nubVar.invalidate();
            }
        }
        pd9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof hub) {
                hub hubVar = (hub) view2;
                if (z) {
                    hubVar.requestLayout();
                } else {
                    hubVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != mka.R0) {
            mka.R0 = i;
            mka.S0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", mka.R0);
                edit.commit();
                wtb.P();
                pd9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof nub) {
                        md2[] cells = ((nub) view).a.getCells();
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
        rtb rtbVar;
        if (this.s == null) {
            return;
        }
        vtb B0 = wtb.B0();
        utb i = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = pl.Q1() ? 18 : 16;
        vtb B02 = wtb.B0();
        if (mka.R0 == i2 && mka.T0 == 17 && B02.T && B02.Z == wtb.n && (i == null || (rtbVar = i.y) == null || "d".equals(rtbVar.c))) {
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
        int size = wtb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            vtb vtbVar = (vtb) wtb.F.get(i8);
            if (b == 0 || b == 3 || ((vtbVar.b != null || vtbVar.o()) && ((tL_theme = vtbVar.G) == null || tL_theme.document != null))) {
                if (vtbVar.b != null) {
                    arrayList2.add(vtbVar);
                } else {
                    arrayList.add(vtbVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new ysa((byte) 8));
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
            boolean z2 = wtb.B0().X != 0;
            this.w = z2;
            lub lubVar = this.c;
            if (lubVar != null) {
                lubVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.L0;
                this.L0 = i11 + 1;
                this.r0 = i11;
            }
            int i12 = this.L0;
            this.L0 = i12 + 1;
            this.l0 = i12;
            vtb B0 = wtb.B0();
            utb i13 = B0.i(false);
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
            if (DictationAsr.J()) {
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
            if (mka.o0) {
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
            TL_account.contentSettings contentsettings = getMessagesController().e5;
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
            int i25 = wtb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.L0 = i26;
                this.Y = i22 + 2;
                if (wtb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.L0 = i24;
                    this.a0 = i22 + 4;
                    if (wtb.o != 0) {
                        this.h0 = i24;
                        this.L0 = i24 + 2;
                        this.p0 = i24 + 1;
                        boolean z3 = wtb.J.X != 0;
                        this.w = z3;
                        lub lubVar2 = this.c;
                        if (lubVar2 != null) {
                            lubVar2.setDrawDivider(z3);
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
                    if (wtb.o != 0) {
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
                if (wtb.o != 0) {
                }
            }
        }
        lub lubVar3 = this.c;
        if (lubVar3 != null) {
            int width = this.b.getWidth();
            int i29 = lubVar3.o3;
            org.telegram.ui.Cells.e eVar = lubVar3.k3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (lubVar3.j3 != (lubVar3.n3 == 1 ? wtb.J : wtb.B0())) {
                    lubVar3.H1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.N0) != (i3 = wtb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        wb9 wb9Var = (wb9) this.b.L(i32);
                        if (wb9Var != null) {
                            View view = wb9Var.a;
                            if (view instanceof xwb) {
                                ((xwb) view).setTypeChecked(i32 == wtb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = wtb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.N0;
                        if (i34 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, wtb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, wtb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.N0;
                        if (i35 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, wtb.p ? 4 : 5);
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
                            this.a.q(i31, wtb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.O0;
                    boolean z5 = wtb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, wtb.p ? 2 : 3);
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
            this.O0 = wtb.p;
            this.N0 = wtb.o;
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
        wb9 wb9Var;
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
                    int i = wtb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, wtb.w0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = qf6.M0(2131749293, "GpsDisabledAlertText");
                    alertDialog$Builder.j(qf6.M0(2131751763, "ConnectingToProxyEnable"), new fub(this, b));
                    alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    ve4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.M0) {
                    }
                    if (location2 == null) {
                    }
                    wtb.x = location2.getLatitude();
                    wtb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(wtb.x, wtb.y);
                    wtb.v = calculateSunriseSunset[0];
                    wtb.t = calculateSunriseSunset[1];
                    wtb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    wtb.u = calendar.get(5);
                    Utilities.e.b(new eub(this, b2));
                    wb9Var = (wb9) this.b.L(this.a0);
                    if (wb9Var != null) {
                    }
                    if (wtb.p) {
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
                    ve4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.T0);
                } catch (Exception e5) {
                    ve4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        wtb.x = location2.getLatitude();
        wtb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(wtb.x, wtb.y);
        wtb.v = calculateSunriseSunset2[0];
        wtb.t = calculateSunriseSunset2[1];
        wtb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        wtb.u = calendar2.get(5);
        Utilities.e.b(new eub(this, b2));
        wb9Var = (wb9) this.b.L(this.a0);
        if (wb9Var != null) {
            View view = wb9Var.a;
            if (view instanceof grb) {
                ((grb) view).setText(x0());
            }
        }
        if (wtb.p || wtb.o != 1) {
            return;
        }
        wtb.E(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.d6));
        hashSet.add(Integer.valueOf(wtb.jd));
        hashSet.add(Integer.valueOf(wtb.Db));
        hashSet.add(Integer.valueOf(wtb.Cb));
        hashSet.add(Integer.valueOf(wtb.Bb));
        hashSet.add(Integer.valueOf(wtb.Ab));
        hashSet.add(Integer.valueOf(wtb.Wc));
        hashSet.add(Integer.valueOf(wtb.ta));
        hashSet.add(Integer.valueOf(wtb.tb));
        hashSet.add(Integer.valueOf(wtb.sb));
        hashSet.add(Integer.valueOf(wtb.wb));
        hashSet.add(Integer.valueOf(wtb.vb));
        hashSet.add(Integer.valueOf(wtb.ub));
        hashSet.add(Integer.valueOf(wtb.rb));
        hashSet.add(Integer.valueOf(wtb.Uc));
        hashSet.add(Integer.valueOf(wtb.ra));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.Kj));
        hashSet.add(Integer.valueOf(wtb.Mj));
        hashSet.add(Integer.valueOf(wtb.Di));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !wtb.i1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        bra braVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            braVar.setTitle(qf6.M0(2131752851, "BrowseThemes"));
            hra C = this.simpleActionBar.C();
            l79 l79Var = new l79(R.raw.sun, pl.M(28.0f), pl.M(28.0f), true, null);
            this.U0 = l79Var;
            if (this.W0) {
                l79Var.I(l79Var.e[0] - 1);
            } else {
                l79Var.I(0);
            }
            l79 l79Var2 = this.U0;
            l79Var2.h = true;
            C.getClass();
            this.s = C.b(5, 0, null, l79Var2, pl.M(48.0f), null);
        } else if (b2 == 0) {
            braVar.setTitle(qf6.M0(2131752167, "ChatSettings"));
            ira a = this.simpleActionBar.C().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(qf6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, qf6.M0(2131745138, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, qf6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, qf6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, qf6.M0(2131743784, "ThemeResetToDefaults"));
            if (getMessagesController().e5 == null) {
                getMessagesController().R0(new bn9(this, (byte) 20));
            }
        } else {
            braVar.setTitle(qf6.M0(2131753769, null));
        }
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new gub(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new w86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((zd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k2a(this, context, (byte) 10));
        if (b2 == 0) {
            zd3 zd3Var = new zd3();
            zd3Var.n(350L);
            zd3Var.o(k63.h);
            zd3Var.C = false;
            zd3Var.m = false;
            this.b.setItemAnimator(zd3Var);
        }
        if (this.V0) {
            F0(false);
            this.V0 = false;
            this.b.z0(this.a.e.L0 - 1);
            pl.f3(new eub(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        qd qdVar;
        int i4;
        int i5;
        if (i == es7.y4) {
            G0(null, true);
            return;
        }
        if (i == es7.C4 || i == es7.l4) {
            mc9 mc9Var = this.b;
            if (mc9Var != null) {
                mc9Var.m1();
            }
            E0();
            return;
        }
        if (i == es7.U5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == es7.t4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.r0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == es7.r4) {
            F0(true);
            return;
        }
        if (i == es7.L2) {
            vtb vtbVar = (vtb) objArr[0];
            utb utbVar = (utb) objArr[1];
            if (vtbVar == this.h && utbVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().P2);
                sb.append("/addtheme/");
                sb.append((utbVar != null ? utbVar.r : vtbVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new zja(getParentActivity(), null, sb2, false, sb2, false, null));
                qd qdVar2 = this.r;
                if (qdVar2 != null) {
                    qdVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.M2) {
            vtb vtbVar2 = (vtb) objArr[0];
            utb utbVar2 = (utb) objArr[1];
            if (vtbVar2 == this.h && utbVar2 == this.n && (qdVar = this.r) == null) {
                qdVar.dismiss();
                return;
            }
            return;
        }
        if (i == es7.v4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (vtb) objArr[0];
            this.n = (utb) objArr[1];
            qd qdVar3 = new qd(3, null, getParentActivity());
            this.r = qdVar3;
            qdVar3.j0 = true;
            showDialog(qdVar3, new jf8(this, (byte) 12));
            return;
        }
        if (i != es7.w4) {
            if (i == es7.X4) {
                int i6 = this.q0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == es7.U3 || i == es7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        E0();
        if (this.f == 3) {
            boolean i1 = wtb.i1();
            boolean z = !i1;
            if (this.W0 != z) {
                this.W0 = z;
                l79 l79Var = this.U0;
                l79Var.L(!i1 ? l79Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.q0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof af3) {
                        ((af3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 16, new Class[]{osb.class, uqb.class, hj5.class, b01.class, xwb.class, nub.class, hub.class, kub.class, qt7.class, org.telegram.ui.Cells.f.class, mub.class, qqb.class, k88.class, hmb.class, af3.class, bs.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
        int i = wtb.q6;
        arrayList.add(new wub(this.b, 0, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.b, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.M6;
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        int i3 = wtb.N6;
        arrayList.add(new wub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.b, 0, new Class[]{kub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.g7));
        arrayList.add(new wub(this.b, 0, new Class[]{kub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.h7));
        arrayList.add(new wub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vc));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ld));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rb));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nd));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Tb));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Pd));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ub));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Rd));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wb));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.ee));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.jc));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.fe));
        arrayList.add(new wub(this.b, 0, new Class[]{nub.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.ec));
        int i4 = wtb.H6;
        arrayList.add(new wub(this.b, 0, new Class[]{bs.class}, (Paint) null, (Drawable[]) null, (vub) null, i4));
        int i5 = wtb.I6;
        arrayList.add(new wub(this.b, 0, new Class[]{bs.class}, (Paint) null, (Drawable[]) null, (vub) null, i5));
        arrayList.addAll(u5f.a(new s10(this, (byte) 21), i4, wtb.G6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        es7.e().b(this, es7.y4);
        es7.e().b(this, es7.C4);
        es7.e().b(this, es7.r4);
        es7.e().b(this, es7.t4);
        es7.e().b(this, es7.l4);
        es7.e().b(this, es7.v4);
        es7.e().b(this, es7.w4);
        es7.e().b(this, es7.X4);
        getNotificationCenter().b(this, es7.R3);
        getNotificationCenter().b(this, es7.U3);
        getNotificationCenter().b(this, es7.L2);
        getNotificationCenter().b(this, es7.M2);
        getNotificationCenter().b(this, es7.U5);
        if (this.f == 0) {
            wtb.k1(this.currentAccount, true);
            wtb.F(true);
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
        es7.e().n(this, es7.y4);
        es7.e().n(this, es7.C4);
        es7.e().n(this, es7.r4);
        es7.e().n(this, es7.t4);
        es7.e().n(this, es7.l4);
        es7.e().n(this, es7.v4);
        es7.e().n(this, es7.w4);
        es7.e().n(this, es7.X4);
        getNotificationCenter().n(this, es7.R3);
        getNotificationCenter().n(this, es7.U3);
        getNotificationCenter().n(this, es7.L2);
        getNotificationCenter().n(this, es7.M2);
        getNotificationCenter().n(this, es7.U5);
        wtb.u1();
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
            pl.X2(getParentActivity(), this.classGuid);
            pl.i3(getParentActivity(), this.classGuid);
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
        String M0 = qf6.M0(2131748001, "NewTheme");
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(qf6.M0(2131751660, "CreateTheme"), new fub(this, (byte) 1));
        showDialog(qdVar);
    }

    public final void w0() {
        vtb B0 = wtb.B0();
        presentFragment(new mwb(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void y0(ieb iebVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new pw9(this, iebVar, (byte) 18), parentActivity);
    }

    public final void z0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences e1 = ah7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            mka.x1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(z2);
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
            h98 h98Var = new h98();
            h98Var.I = this;
            presentFragment(h98Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences e12 = ah7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            mka.n0 = !mka.n0;
            SharedPreferences.Editor edit3 = ah7.e1().edit();
            edit3.putBoolean("raise_to_speak", mka.n0);
            edit3.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.n0);
                return;
            }
            return;
        }
        if (i == this.G) {
            mka.p0 = !mka.p0;
            SharedPreferences.Editor edit4 = ah7.e1().edit();
            edit4.putBoolean("next_media_on_tap", mka.p0);
            edit4.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.p0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            mka.o0 = !mka.o0;
            SharedPreferences.Editor edit5 = ah7.e1().edit();
            edit5.putBoolean("raise_to_listen", mka.o0);
            edit5.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.o0);
            }
            if (!mka.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof uqb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((uqb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            mka.A0 = !mka.A0;
            SharedPreferences.Editor edit6 = ah7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", mka.A0);
            edit6.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.A0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            mka.B0 = !mka.B0;
            SharedPreferences.Editor edit7 = ah7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", mka.B0);
            edit7.apply();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.B0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.L) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout i5 = ep9.i(context, 1);
                CharSequence[] charSequenceArr = {qf6.M0(2131751323, "DistanceUnitsAutomatic"), qf6.M0(2131751322, "DistanceUnitsKilometers"), qf6.M0(2131751321, "DistanceUnitsMiles")};
                final int i6 = 0;
                while (i6 < 3) {
                    t79 t79Var = new t79(getParentActivity(), null);
                    float f3 = f2;
                    t79Var.setPadding(pl.M(f2), 0, pl.M(f3), 0);
                    t79Var.a(wtb.w0(null, wtb.g7, false), wtb.w0(null, wtb.E5, false));
                    t79Var.b(charSequenceArr[i6], i6 == mka.n1);
                    int i7 = wtb.i6;
                    fg0 f0 = wtb.f0(wtb.w0(null, i7, false), 2, -1);
                    qub M = uub.M(i7);
                    t79Var.setBackground(f0);
                    uub.j(t79Var, f0, null, M, null);
                    i5.addView(t79Var);
                    t79Var.setOnClickListener(new View.OnClickListener(this) { // from class: xtb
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
                                    mka.n1 = i8;
                                    SharedPreferences.Editor edit8 = ah7.e1().edit();
                                    edit8.putInt("distanceSystemType", mka.n1);
                                    edit8.apply();
                                    qf6.g0 = null;
                                    themeActivity.Q0 = true;
                                    pd9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    mka.l0 = i8;
                                    SharedPreferences.Editor edit9 = ah7.e1().edit();
                                    edit9.putInt("searchEngineType", mka.l0);
                                    edit9.apply();
                                    themeActivity.R0 = true;
                                    pd9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder.a.S = qf6.M0(2131751320, "DistanceUnitsTitle");
                alertDialog$Builder.n(i5);
                alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
                qd qdVar = alertDialog$Builder.a;
                atomicReference.set(qdVar);
                showDialog(qdVar);
                return;
            }
            return;
        }
        if (i == this.M) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout i8 = ep9.i(context, 1);
                ArrayList b4 = m1a.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i9 = 0;
                while (i9 < size) {
                    charSequenceArr2[i9] = ((m1a) b4.get(i9)).a;
                    t79 t79Var2 = new t79(getParentActivity(), null);
                    t79Var2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                    t79Var2.a(wtb.w0(null, wtb.g7, false), wtb.w0(null, wtb.E5, false));
                    t79Var2.b(charSequenceArr2[i9], i9 == mka.l0);
                    int i10 = wtb.i6;
                    fg0 f02 = wtb.f0(wtb.w0(null, i10, false), 2, -1);
                    qub M2 = uub.M(i10);
                    t79Var2.setBackground(f02);
                    uub.j(t79Var2, f02, null, M2, null);
                    i8.addView(t79Var2);
                    t79Var2.setOnClickListener(new View.OnClickListener(this) { // from class: xtb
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
                                    mka.n1 = i82;
                                    SharedPreferences.Editor edit8 = ah7.e1().edit();
                                    edit8.putInt("distanceSystemType", mka.n1);
                                    edit8.apply();
                                    qf6.g0 = null;
                                    themeActivity.Q0 = true;
                                    pd9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    mka.l0 = i82;
                                    SharedPreferences.Editor edit9 = ah7.e1().edit();
                                    edit9.putInt("searchEngineType", mka.l0);
                                    edit9.apply();
                                    themeActivity.R0 = true;
                                    pd9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder2.a.S = qf6.M0(2131745511, null);
                alertDialog$Builder2.n(i8);
                alertDialog$Builder2.g(qf6.M0(2131752562, "Cancel"), null);
                qd qdVar2 = alertDialog$Builder2.a;
                atomicReference2.set(qdVar2);
                showDialog(qdVar2);
                return;
            }
            return;
        }
        if (i == this.N) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout i11 = ep9.i(context, 1);
                t79 t79Var3 = new t79(getParentActivity(), null);
                t79Var3.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                int i12 = wtb.g7;
                int w0 = wtb.w0(null, i12, false);
                int i13 = wtb.E5;
                t79Var3.a(w0, wtb.w0(null, i13, false));
                t79Var3.b(qf6.M0(2131748181, null), !mka.q0);
                int i14 = wtb.i6;
                fg0 f03 = wtb.f0(wtb.w0(null, i14, false), 2, -1);
                qub M3 = uub.M(i14);
                t79Var3.setBackground(f03);
                uub.j(t79Var3, f03, null, M3, null);
                i11.addView(t79Var3);
                t79Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ytb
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
                                mka.q0 = false;
                                mka.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                pd9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                h2f.c(R.raw.permission_request_microphone, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pw9(themeActivity, atomicReference4, (byte) 17));
                                mka.q0 = true;
                                mka.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                pd9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                t79 t79Var4 = new t79(getParentActivity(), null);
                t79Var4.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                t79Var4.a(wtb.w0(null, i12, false), wtb.w0(null, i13, false));
                String M0 = qf6.M0(2131748178, null);
                String M02 = qf6.M0(2131748179, null);
                boolean z5 = mka.q0;
                t79Var4.a.setText(M0);
                TextView textView = t79Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                t79Var4.c.a(z5, false);
                fg0 f04 = wtb.f0(wtb.w0(null, i14, false), 2, -1);
                qub M4 = uub.M(i14);
                t79Var4.setBackground(f04);
                uub.j(t79Var4, f04, null, M4, null);
                i11.addView(t79Var4);
                t79Var4.setOnClickListener(new View.OnClickListener(this) { // from class: ytb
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
                                mka.q0 = false;
                                mka.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                pd9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                h2f.c(R.raw.permission_request_microphone, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pw9(themeActivity, atomicReference4, (byte) 17));
                                mka.q0 = true;
                                mka.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                pd9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = qf6.M0(2131748182, null);
                alertDialog$Builder3.n(i11);
                alertDialog$Builder3.g(qf6.M0(2131752562, "Cancel"), null);
                qd qdVar3 = alertDialog$Builder3.a;
                atomicReference3.set(qdVar3);
                showDialog(qdVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            mka.t0 = !mka.t0;
            SharedPreferences.Editor edit8 = ah7.e1().edit();
            edit8.putBoolean("direct_share", mka.t0);
            edit8.apply();
            dqa.n(org.telegram.messenger.a.b);
            iw6.d0(ygc.t0).o();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.t0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().h5()) {
                getMessagesController().T4(false);
                if (view instanceof uqb) {
                    ((uqb) view).setChecked(getMessagesController().h5());
                    return;
                }
                return;
            }
            ieb iebVar = new ieb((Object) this, (Object) view, (byte) 12);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = qf6.M0(2131751770, null);
            alertDialog$Builder4.a.U = qf6.M0(2131751771, null);
            alertDialog$Builder4.j(qf6.M0(2131751774, null), new k2a(this, iebVar, (byte) 9));
            alertDialog$Builder4.g(qf6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = qf6.M0(2131745003, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{qf6.M0(2131751557, "Default"), qf6.M0(2131744999, "SortFirstName"), qf6.M0(2131744998, "SortLastName")}, new rw3(this, i, b3));
                    alertDialog$Builder5.g(qf6.M0(2131752562, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.t0) {
                boolean z6 = mka.a;
                hc6.i = !hc6.e(256) ? hc6.d(true) | 256 : hc6.d(true) & (-257);
                hc6.k();
                if (view instanceof uqb) {
                    ((uqb) view).setChecked(mka.f());
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!qf6.a0 || f > pl.M(76.0f)) && (qf6.a0 || f < view.getMeasuredWidth() - pl.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                qt7 qt7Var = (qt7) view;
                if (wtb.o == 0) {
                    wtb.o = 2;
                    qt7Var.setChecked(true);
                } else {
                    wtb.o = 0;
                    qt7Var.setChecked(false);
                }
                wtb.u1();
                wtb.E(true);
                boolean z7 = wtb.o != 0;
                String A0 = z7 ? wtb.A0() : qf6.M0(2131753768, "AutoNightThemeOff");
                if (z7) {
                    int i15 = wtb.o;
                    A0 = en4.x(i15 == 1 ? qf6.M0(2131753772, "AutoNightScheduled") : i15 == 3 ? qf6.M0(2131753771, "AutoNightSystemDefault") : qf6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                }
                qt7Var.b(qf6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z7, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!qf6.a0 || f > pl.M(76.0f)) && (qf6.a0 || f < view.getMeasuredWidth() - pl.M(76.0f))) {
                    presentFragment(new a4d(null));
                    return;
                }
                qt7 qt7Var2 = (qt7) view;
                ah7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.q5;
                if (tL_webBrowserSettings != null) {
                    messagesController.J5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                qt7Var2.setChecked(getMessagesController().S2());
                return;
            }
            if (i == this.S) {
                if (wtb.o != 0) {
                    wtb.o = 0;
                    F0(true);
                    wtb.E(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (wtb.o != 1) {
                    wtb.o = 1;
                    if (wtb.p) {
                        G0(null, true);
                    }
                    F0(true);
                    wtb.E(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (wtb.o != 2) {
                    wtb.o = 2;
                    F0(true);
                    wtb.E(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (wtb.o != 3) {
                    wtb.o = 3;
                    F0(true);
                    wtb.E(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z8 = !wtb.p;
                wtb.p = z8;
                ((uqb) view).setChecked(z8);
                F0(true);
                if (wtb.p) {
                    G0(null, true);
                }
                wtb.E(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = wtb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = wtb.s;
                    i3 = i2 / 60;
                }
                int i16 = i2 - (i3 * 60);
                final osb osbVar = (osb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: ztb
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                        int i19 = (i17 * 60) + i18;
                        int i20 = ThemeActivity.this.b0;
                        int i21 = i;
                        osb osbVar2 = osbVar;
                        if (i21 == i20) {
                            wtb.r = i19;
                            osbVar2.c(qf6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
                        } else {
                            wtb.s = i19;
                            osbVar2.c(qf6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i17), Integer.valueOf(i18)), false, true);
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
                presentFragment(new oua());
            } else if (i == this.liteModeRow) {
                presentFragment(new pc6());
            }
        }
    }
}
