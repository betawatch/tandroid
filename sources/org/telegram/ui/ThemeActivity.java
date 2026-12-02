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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
    public final hh6 S0;
    public int T;
    public final hh6 T0;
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
    public mub c;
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
    public wtb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public vtb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public pd r;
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
    /* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public wtb d;
        public vtb e;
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
            float M = ol.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ol.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(es7.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (ol.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, ol.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (ol.M(7.0f) * this.c), measuredHeight, ol.M(2.0f), paint);
                canvas.drawCircle((ol.M(7.0f) * this.c) + measuredWidth, measuredHeight, ol.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * ol.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(pf6.M0(2131751972, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(62.0f), TLObject.FLAG_30));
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
        this.S0 = new hh6(this, b);
        this.T0 = new hh6(this, b);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final stb stbVar, final qic qicVar, final Context context) {
        final zg7 s1 = zg7.s1(i);
        final String str = s1.l4.Y2.f;
        String str2 = s1.l4.Z2.f;
        final int f = s1.l4.O0.f();
        if (TextUtils.isEmpty(str) || !s1.l4.l.f) {
            qicVar.a(Boolean.TRUE);
            return;
        }
        ky0 h = dn9.h(1, stbVar, context, false);
        LinearLayout j = dn9.j(context, 1);
        j.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        h.N = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ol.M(80.0f);
        int i2 = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.v0(i2, stbVar));
        rub M2 = vub.M(i2);
        frameLayout.setBackground(K);
        vub.j(frameLayout, K, M2, null, stbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, tye.e(50, 50, 17));
        j.addView(frameLayout, tye.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = xtb.j5;
        TextView b = u6f.b(context, 20.0f, i3, true, stbVar);
        b.setText(pf6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, tye.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = u6f.b(context, 14.0f, i3, false, stbVar);
        b2.setText(ol.T2(pf6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, tye.t(-1, -2, 7, 24, 0, 24, 0));
        final a61 a61Var = new a61(stbVar, context, true);
        a61Var.i(pf6.M0(2131754298, null), false, true);
        a61Var.setOnClickListener(new View.OnClickListener() { // from class: bub
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final a61 a61Var2 = a61.this;
                if (a61Var2.R) {
                    return;
                }
                a61Var2.setLoading(true);
                final zg7 zg7Var = s1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final stb stbVar2 = stbVar;
                final int i5 = f;
                final qic qicVar2 = qicVar;
                final ky0[] ky0VarArr = r9;
                i2f.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new qic() { // from class: cub
                    @Override // qic
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final a61 a61Var3 = a61.this;
                        if (!booleanValue) {
                            a61Var3.setLoading(false);
                            return;
                        }
                        final zg7 zg7Var2 = zg7Var;
                        lhc a2 = zg7Var2.a2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final stb stbVar3 = stbVar2;
                        final int i7 = i5;
                        final qic qicVar3 = qicVar2;
                        final ky0[] ky0VarArr2 = ky0VarArr;
                        a2.a(str3, null, new qic() { // from class: dub
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [eub, nic] */
                            @Override // qic
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                a61 a61Var4 = a61.this;
                                if (l == null) {
                                    a61Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User X1 = zg7Var2.X1(l);
                                if (X1 == null) {
                                    a61Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    a61Var4.setLoading(false);
                                    return;
                                }
                                x5d b3 = x5d.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final ux0 ux0Var = new ux0(context3, stbVar3);
                                final int i8 = i7;
                                final qic qicVar4 = qicVar3;
                                ?? r6 = new nic() { // from class: eub
                                    @Override // nic
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        ux0Var.m(false);
                                        qicVar4.a(Boolean.valueOf(booleanValue2));
                                        e S2 = LaunchActivity.S();
                                        if (!booleanValue2 || S2 == null) {
                                            return;
                                        }
                                        wt2.v(null, 2131754294, b41.b0(S2), R.raw.contact_check, 36);
                                    }
                                };
                                ux0Var.M0 = r6;
                                mx0 mx0Var = ux0Var.E;
                                if (mx0Var != 0) {
                                    mx0Var.setOnVerifiedAge(r6);
                                }
                                ux0Var.B(true);
                                ux0Var.C0 = false;
                                ux0Var.m0 = S.getParentActivity();
                                ux0Var.x(S, b3);
                                ux0Var.show();
                                a61Var4.setLoading(false);
                                ky0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(a61Var, tye.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final ky0[] ky0VarArr = {h};
        h.F();
    }

    public static String x0() {
        int i = xtb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = xtb.t;
        int i4 = i3 / 60;
        return pf6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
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
        SharedPreferences.Editor edit = zg7.e1().edit();
        edit.putInt("bubbleRadius", mka.T0);
        edit.commit();
        pd9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof oub) {
                oub oubVar = (oub) view;
                ld2[] cells = oubVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                oubVar.invalidate();
            }
        }
        pd9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof iub) {
                iub iubVar = (iub) view2;
                if (z) {
                    iubVar.requestLayout();
                } else {
                    iubVar.invalidate();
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
                xtb.P();
                pd9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof oub) {
                        ld2[] cells = ((oub) view).a.getCells();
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
        wtb B0 = xtb.B0();
        vtb i = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = ol.P1() ? 18 : 16;
        wtb B02 = xtb.B0();
        if (mka.R0 == i2 && mka.T0 == 17 && B02.T && B02.Z == xtb.n && (i == null || (rtbVar = i.y) == null || "d".equals(rtbVar.c))) {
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
        int size = xtb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            wtb wtbVar = (wtb) xtb.F.get(i8);
            if (b == 0 || b == 3 || ((wtbVar.b != null || wtbVar.o()) && ((tL_theme = wtbVar.G) == null || tL_theme.document != null))) {
                if (wtbVar.b != null) {
                    arrayList2.add(wtbVar);
                } else {
                    arrayList.add(wtbVar);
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
            boolean z2 = xtb.B0().X != 0;
            this.w = z2;
            mub mubVar = this.c;
            if (mubVar != null) {
                mubVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.L0;
                this.L0 = i11 + 1;
                this.r0 = i11;
            }
            int i12 = this.L0;
            this.L0 = i12 + 1;
            this.l0 = i12;
            wtb B0 = xtb.B0();
            vtb i13 = B0.i(false);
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
            if (DictationAsr.I()) {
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
            int i25 = xtb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.L0 = i26;
                this.Y = i22 + 2;
                if (xtb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.L0 = i24;
                    this.a0 = i22 + 4;
                    if (xtb.o != 0) {
                        this.h0 = i24;
                        this.L0 = i24 + 2;
                        this.p0 = i24 + 1;
                        boolean z3 = xtb.J.X != 0;
                        this.w = z3;
                        mub mubVar2 = this.c;
                        if (mubVar2 != null) {
                            mubVar2.setDrawDivider(z3);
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
                    if (xtb.o != 0) {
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
                if (xtb.o != 0) {
                }
            }
        }
        mub mubVar3 = this.c;
        if (mubVar3 != null) {
            int width = this.b.getWidth();
            int i29 = mubVar3.o3;
            org.telegram.ui.Cells.e eVar = mubVar3.k3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (mubVar3.j3 != (mubVar3.n3 == 1 ? xtb.J : xtb.B0())) {
                    mubVar3.H1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.N0) != (i3 = xtb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        wb9 wb9Var = (wb9) this.b.L(i32);
                        if (wb9Var != null) {
                            View view = wb9Var.a;
                            if (view instanceof ywb) {
                                ((ywb) view).setTypeChecked(i32 == xtb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = xtb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.N0;
                        if (i34 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, xtb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, xtb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.N0;
                        if (i35 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, xtb.p ? 4 : 5);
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
                            this.a.q(i31, xtb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.O0;
                    boolean z5 = xtb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, xtb.p ? 2 : 3);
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
            this.O0 = xtb.p;
            this.N0 = xtb.o;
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
                    int i = xtb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, xtb.w0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = pf6.M0(2131749293, "GpsDisabledAlertText");
                    alertDialog$Builder.j(pf6.M0(2131751763, "ConnectingToProxyEnable"), new gub(this, b));
                    alertDialog$Builder.g(pf6.M0(2131752562, "Cancel"), null);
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
                    xtb.x = location2.getLatitude();
                    xtb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(xtb.x, xtb.y);
                    xtb.v = calculateSunriseSunset[0];
                    xtb.t = calculateSunriseSunset[1];
                    xtb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    xtb.u = calendar.get(5);
                    Utilities.e.c(new fub(this, b2));
                    wb9Var = (wb9) this.b.L(this.a0);
                    if (wb9Var != null) {
                    }
                    if (xtb.p) {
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
        xtb.x = location2.getLatitude();
        xtb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(xtb.x, xtb.y);
        xtb.v = calculateSunriseSunset2[0];
        xtb.t = calculateSunriseSunset2[1];
        xtb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        xtb.u = calendar2.get(5);
        Utilities.e.c(new fub(this, b2));
        wb9Var = (wb9) this.b.L(this.a0);
        if (wb9Var != null) {
            View view = wb9Var.a;
            if (view instanceof grb) {
                ((grb) view).setText(x0());
            }
        }
        if (xtb.p || xtb.o != 1) {
            return;
        }
        xtb.E(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.d6));
        hashSet.add(Integer.valueOf(xtb.jd));
        hashSet.add(Integer.valueOf(xtb.Db));
        hashSet.add(Integer.valueOf(xtb.Cb));
        hashSet.add(Integer.valueOf(xtb.Bb));
        hashSet.add(Integer.valueOf(xtb.Ab));
        hashSet.add(Integer.valueOf(xtb.Wc));
        hashSet.add(Integer.valueOf(xtb.ta));
        hashSet.add(Integer.valueOf(xtb.tb));
        hashSet.add(Integer.valueOf(xtb.sb));
        hashSet.add(Integer.valueOf(xtb.wb));
        hashSet.add(Integer.valueOf(xtb.vb));
        hashSet.add(Integer.valueOf(xtb.ub));
        hashSet.add(Integer.valueOf(xtb.rb));
        hashSet.add(Integer.valueOf(xtb.Uc));
        hashSet.add(Integer.valueOf(xtb.ra));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.Kj));
        hashSet.add(Integer.valueOf(xtb.Mj));
        hashSet.add(Integer.valueOf(xtb.Di));
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.I6));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !xtb.i1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        bra braVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            braVar.setTitle(pf6.M0(2131752851, "BrowseThemes"));
            hra E = this.simpleActionBar.E();
            l79 l79Var = new l79(R.raw.sun, ol.M(28.0f), ol.M(28.0f), true, null);
            this.U0 = l79Var;
            if (this.W0) {
                l79Var.H(l79Var.e[0] - 1);
            } else {
                l79Var.H(0);
            }
            l79 l79Var2 = this.U0;
            l79Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, l79Var2, ol.M(48.0f), null);
        } else if (b2 == 0) {
            braVar.setTitle(pf6.M0(2131752167, "ChatSettings"));
            ira a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(pf6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, pf6.M0(2131745141, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, pf6.M0(2131751176, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, pf6.M0(2131751666, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, pf6.M0(2131743787, "ThemeResetToDefaults"));
            if (getMessagesController().c5 == null) {
                getMessagesController().R0(new bn9(this, (byte) 20));
            }
        } else {
            braVar.setTitle(pf6.M0(2131753769, null));
        }
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new hub(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new v86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((yd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        this.b.setOnItemClickListener(new k2a(this, context, (byte) 10));
        if (b2 == 0) {
            yd3 yd3Var = new yd3();
            yd3Var.n(350L);
            yd3Var.o(j63.h);
            yd3Var.C = false;
            yd3Var.m = false;
            this.b.setItemAnimator(yd3Var);
        }
        if (this.V0) {
            F0(false);
            this.V0 = false;
            this.b.z0(this.a.e.L0 - 1);
            ol.e3(new fub(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        pd pdVar;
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
            wtb wtbVar = (wtb) objArr[0];
            vtb vtbVar = (vtb) objArr[1];
            if (wtbVar == this.h && vtbVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().N2);
                sb.append("/addtheme/");
                sb.append((vtbVar != null ? vtbVar.r : wtbVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new zja(getParentActivity(), null, sb2, false, sb2, false, null));
                pd pdVar2 = this.r;
                if (pdVar2 != null) {
                    pdVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.M2) {
            wtb wtbVar2 = (wtb) objArr[0];
            vtb vtbVar2 = (vtb) objArr[1];
            if (wtbVar2 == this.h && vtbVar2 == this.n && (pdVar = this.r) == null) {
                pdVar.dismiss();
                return;
            }
            return;
        }
        if (i == es7.v4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (wtb) objArr[0];
            this.n = (vtb) objArr[1];
            pd pdVar3 = new pd(3, null, getParentActivity());
            this.r = pdVar3;
            pdVar3.j0 = true;
            showDialog(pdVar3, new jf8(this, (byte) 12));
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
            boolean i1 = xtb.i1();
            boolean z = !i1;
            if (this.W0 != z) {
                this.W0 = z;
                l79 l79Var = this.U0;
                l79Var.K(!i1 ? l79Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.q0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof ze3) {
                        ((ze3) this.b.getChildAt(i7)).a();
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
        arrayList.add(new xub(this.b, 16, new Class[]{osb.class, uqb.class, gj5.class, a01.class, ywb.class, oub.class, iub.class, lub.class, qt7.class, org.telegram.ui.Cells.f.class, nub.class, qqb.class, k88.class, hmb.class, ze3.class, as.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        arrayList.add(new xub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.s8));
        int i = xtb.q6;
        arrayList.add(new xub(this.b, 0, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.b, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, i));
        int i2 = xtb.M6;
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i2));
        int i3 = xtb.N6;
        arrayList.add(new xub(this.b, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(this.b, 0, new Class[]{lub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.g7));
        arrayList.add(new xub(this.b, 0, new Class[]{lub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.h7));
        arrayList.add(new xub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.b, 0, new Class[]{qt7.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Vc));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ld));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Rb));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Nd));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Tb));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Pd));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Ub));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Rd));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.Wb));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.ee));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.jc));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.fe));
        arrayList.add(new xub(this.b, 0, new Class[]{oub.class}, (Paint) null, (Drawable[]) null, (wub) null, xtb.ec));
        int i4 = xtb.H6;
        arrayList.add(new xub(this.b, 0, new Class[]{as.class}, (Paint) null, (Drawable[]) null, (wub) null, i4));
        int i5 = xtb.I6;
        arrayList.add(new xub(this.b, 0, new Class[]{as.class}, (Paint) null, (Drawable[]) null, (wub) null, i5));
        arrayList.addAll(v5f.a(new r10(this, (byte) 21), i4, xtb.G6, i5));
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
            xtb.k1(this.currentAccount, true);
            xtb.F(true);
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
        xtb.u1();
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
            ol.W2(getParentActivity(), this.classGuid);
            ol.h3(getParentActivity(), this.classGuid);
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
        String M0 = pf6.M0(2131748001, "NewTheme");
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131751668, "CreateNewThemeAlert");
        alertDialog$Builder.g(pf6.M0(2131752562, "Cancel"), null);
        alertDialog$Builder.j(pf6.M0(2131751660, "CreateTheme"), new gub(this, (byte) 1));
        showDialog(pdVar);
    }

    public final void w0() {
        wtb B0 = xtb.B0();
        presentFragment(new nwb(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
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
            SharedPreferences e1 = zg7.e1();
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
            SharedPreferences e12 = zg7.e1();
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
            SharedPreferences.Editor edit3 = zg7.e1().edit();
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
            SharedPreferences.Editor edit4 = zg7.e1().edit();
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
            SharedPreferences.Editor edit5 = zg7.e1().edit();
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
            SharedPreferences.Editor edit6 = zg7.e1().edit();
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
            SharedPreferences.Editor edit7 = zg7.e1().edit();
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
                LinearLayout j = dn9.j(context, 1);
                CharSequence[] charSequenceArr = {pf6.M0(2131751323, "DistanceUnitsAutomatic"), pf6.M0(2131751322, "DistanceUnitsKilometers"), pf6.M0(2131751321, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    t79 t79Var = new t79(getParentActivity(), null);
                    float f3 = f2;
                    t79Var.setPadding(ol.M(f2), 0, ol.M(f3), 0);
                    t79Var.a(xtb.w0(null, xtb.g7, false), xtb.w0(null, xtb.E5, false));
                    t79Var.b(charSequenceArr[i5], i5 == mka.n1);
                    int i6 = xtb.i6;
                    eg0 f0 = xtb.f0(xtb.w0(null, i6, false), 2, -1);
                    rub M = vub.M(i6);
                    t79Var.setBackground(f0);
                    vub.j(t79Var, f0, null, M, null);
                    j.addView(t79Var);
                    t79Var.setOnClickListener(new View.OnClickListener(this) { // from class: ytb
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
                                    mka.n1 = i7;
                                    SharedPreferences.Editor edit8 = zg7.e1().edit();
                                    edit8.putInt("distanceSystemType", mka.n1);
                                    edit8.apply();
                                    pf6.g0 = null;
                                    themeActivity.Q0 = true;
                                    pd9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    mka.l0 = i7;
                                    SharedPreferences.Editor edit9 = zg7.e1().edit();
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
                    i5++;
                    f2 = f3;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.a.S = pf6.M0(2131751320, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(pf6.M0(2131752562, "Cancel"), null);
                pd pdVar = alertDialog$Builder.a;
                atomicReference.set(pdVar);
                showDialog(pdVar);
                return;
            }
            return;
        }
        if (i == this.M) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout j2 = dn9.j(context, 1);
                ArrayList b4 = m1a.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((m1a) b4.get(i7)).a;
                    t79 t79Var2 = new t79(getParentActivity(), null);
                    t79Var2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                    t79Var2.a(xtb.w0(null, xtb.g7, false), xtb.w0(null, xtb.E5, false));
                    t79Var2.b(charSequenceArr2[i7], i7 == mka.l0);
                    int i8 = xtb.i6;
                    eg0 f02 = xtb.f0(xtb.w0(null, i8, false), 2, -1);
                    rub M2 = vub.M(i8);
                    t79Var2.setBackground(f02);
                    vub.j(t79Var2, f02, null, M2, null);
                    j2.addView(t79Var2);
                    t79Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ytb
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
                                    mka.n1 = i72;
                                    SharedPreferences.Editor edit8 = zg7.e1().edit();
                                    edit8.putInt("distanceSystemType", mka.n1);
                                    edit8.apply();
                                    pf6.g0 = null;
                                    themeActivity.Q0 = true;
                                    pd9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    mka.l0 = i72;
                                    SharedPreferences.Editor edit9 = zg7.e1().edit();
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
                    i7++;
                }
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder2.a.S = pf6.M0(2131745514, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(pf6.M0(2131752562, "Cancel"), null);
                pd pdVar2 = alertDialog$Builder2.a;
                atomicReference2.set(pdVar2);
                showDialog(pdVar2);
                return;
            }
            return;
        }
        if (i == this.N) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout j3 = dn9.j(context, 1);
                t79 t79Var3 = new t79(getParentActivity(), null);
                t79Var3.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                int i9 = xtb.g7;
                int w0 = xtb.w0(null, i9, false);
                int i10 = xtb.E5;
                t79Var3.a(w0, xtb.w0(null, i10, false));
                t79Var3.b(pf6.M0(2131748181, null), !mka.q0);
                int i11 = xtb.i6;
                eg0 f03 = xtb.f0(xtb.w0(null, i11, false), 2, -1);
                rub M3 = vub.M(i11);
                t79Var3.setBackground(f03);
                vub.j(t79Var3, f03, null, M3, null);
                j3.addView(t79Var3);
                t79Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ztb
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
                                i2f.c(R.raw.permission_request_microphone, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pw9(themeActivity, atomicReference4, (byte) 17));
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
                t79Var4.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                t79Var4.a(xtb.w0(null, i9, false), xtb.w0(null, i10, false));
                String M0 = pf6.M0(2131748178, null);
                String M02 = pf6.M0(2131748179, null);
                boolean z5 = mka.q0;
                t79Var4.a.setText(M0);
                TextView textView = t79Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                t79Var4.c.a(z5, false);
                eg0 f04 = xtb.f0(xtb.w0(null, i11, false), 2, -1);
                rub M4 = vub.M(i11);
                t79Var4.setBackground(f04);
                vub.j(t79Var4, f04, null, M4, null);
                j3.addView(t79Var4);
                t79Var4.setOnClickListener(new View.OnClickListener(this) { // from class: ztb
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
                                i2f.c(R.raw.permission_request_microphone, 2131747024, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new pw9(themeActivity, atomicReference4, (byte) 17));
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
                alertDialog$Builder3.a.S = pf6.M0(2131748182, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(pf6.M0(2131752562, "Cancel"), null);
                pd pdVar3 = alertDialog$Builder3.a;
                atomicReference3.set(pdVar3);
                showDialog(pdVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            mka.t0 = !mka.t0;
            SharedPreferences.Editor edit8 = zg7.e1().edit();
            edit8.putBoolean("direct_share", mka.t0);
            edit8.apply();
            dqa.n(org.telegram.messenger.a.b);
            hw6.d0(ygc.t0).o();
            if (view instanceof uqb) {
                ((uqb) view).setChecked(mka.t0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().f5()) {
                getMessagesController().R4(false);
                if (view instanceof uqb) {
                    ((uqb) view).setChecked(getMessagesController().f5());
                    return;
                }
                return;
            }
            ieb iebVar = new ieb((Object) this, (Object) view, (byte) 12);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = pf6.M0(2131751770, null);
            alertDialog$Builder4.a.U = pf6.M0(2131751771, null);
            alertDialog$Builder4.j(pf6.M0(2131751774, null), new k2a(this, iebVar, (byte) 9));
            alertDialog$Builder4.g(pf6.M0(2131752562, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = pf6.M0(2131745006, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{pf6.M0(2131751557, "Default"), pf6.M0(2131745002, "SortFirstName"), pf6.M0(2131745001, "SortLastName")}, new qw3(this, i, b3));
                    alertDialog$Builder5.g(pf6.M0(2131752562, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.t0) {
                boolean z6 = mka.a;
                gc6.i = !gc6.e(256) ? gc6.d(true) | 256 : gc6.d(true) & (-257);
                gc6.k();
                if (view instanceof uqb) {
                    ((uqb) view).setChecked(mka.f());
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!pf6.a0 || f > ol.M(76.0f)) && (pf6.a0 || f < view.getMeasuredWidth() - ol.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                qt7 qt7Var = (qt7) view;
                if (xtb.o == 0) {
                    xtb.o = 2;
                    qt7Var.setChecked(true);
                } else {
                    xtb.o = 0;
                    qt7Var.setChecked(false);
                }
                xtb.u1();
                xtb.E(true);
                boolean z7 = xtb.o != 0;
                String A0 = z7 ? xtb.A0() : pf6.M0(2131753768, "AutoNightThemeOff");
                if (z7) {
                    int i12 = xtb.o;
                    A0 = jg4.y(i12 == 1 ? pf6.M0(2131753772, "AutoNightScheduled") : i12 == 3 ? pf6.M0(2131753771, "AutoNightSystemDefault") : pf6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                }
                qt7Var.b(pf6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z7, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!pf6.a0 || f > ol.M(76.0f)) && (pf6.a0 || f < view.getMeasuredWidth() - ol.M(76.0f))) {
                    presentFragment(new a4d(null));
                    return;
                }
                qt7 qt7Var2 = (qt7) view;
                zg7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.o5;
                if (tL_webBrowserSettings != null) {
                    messagesController.H5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                qt7Var2.setChecked(getMessagesController().R2());
                return;
            }
            if (i == this.S) {
                if (xtb.o != 0) {
                    xtb.o = 0;
                    F0(true);
                    xtb.E(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (xtb.o != 1) {
                    xtb.o = 1;
                    if (xtb.p) {
                        G0(null, true);
                    }
                    F0(true);
                    xtb.E(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (xtb.o != 2) {
                    xtb.o = 2;
                    F0(true);
                    xtb.E(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (xtb.o != 3) {
                    xtb.o = 3;
                    F0(true);
                    xtb.E(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z8 = !xtb.p;
                xtb.p = z8;
                ((uqb) view).setChecked(z8);
                F0(true);
                if (xtb.p) {
                    G0(null, true);
                }
                xtb.E(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = xtb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = xtb.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final osb osbVar = (osb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: aub
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.b0;
                        int i18 = i;
                        osb osbVar2 = osbVar;
                        if (i18 == i17) {
                            xtb.r = i16;
                            osbVar2.c(pf6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            xtb.s = i16;
                            osbVar2.c(pf6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        }
                    }
                }, i3, i13, true));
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
                presentFragment(new oc6());
            }
        }
    }
}
