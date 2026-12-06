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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements ut7 {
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
    public final xh6 R0;
    public int S;
    public final xh6 S0;
    public int T;
    public d99 T0;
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
    public ce9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public hwb c;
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
    public rvb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public qvb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public wd r;
    public int r0;
    private int raiseToListenRow;
    public hta s;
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
    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public rvb d;
        public qvb e;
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
            float M = ul.M(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ul.M(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, M - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(yt7.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, M - (ul.M(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, ul.M(2.0f), paint);
                canvas.drawCircle(measuredWidth - (ul.M(7.0f) * this.c), measuredHeight, ul.M(2.0f), paint);
                canvas.drawCircle((ul.M(7.0f) * this.c) + measuredWidth, measuredHeight, ul.M(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * ul.M(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(fg6.M0(2131751973, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(62.0f), TLObject.FLAG_30));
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
        this.R0 = new xh6(this, b);
        this.S0 = new xh6(this, b);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final nvb nvbVar, final mkc mkcVar, final Context context) {
        final qh7 s1 = qh7.s1(i);
        final String str = s1.n4.a3.f;
        String str2 = s1.n4.b3.f;
        final int f = s1.n4.Q0.f();
        if (TextUtils.isEmpty(str) || !s1.n4.l.f) {
            mkcVar.a(Boolean.TRUE);
            return;
        }
        qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout j = to9.j(context, 1);
        j.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        h.N = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ul.M(80.0f);
        int i2 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i2, nvbVar));
        mwb M2 = qwb.M(i2);
        frameLayout.setBackground(K);
        qwb.j(frameLayout, K, M2, null, nvbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, n0f.e(50, 50, 17));
        j.addView(frameLayout, n0f.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = svb.j5;
        TextView b = s8f.b(context, 20.0f, i3, true, nvbVar);
        b.setText(fg6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, n0f.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = s8f.b(context, 14.0f, i3, false, nvbVar);
        b2.setText(ul.U2(fg6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, n0f.t(-1, -2, 7, 24, 0, 24, 0));
        final g61 g61Var = new g61(nvbVar, context, true);
        g61Var.i(fg6.M0(2131754298, null), false, true);
        g61Var.setOnClickListener(new View.OnClickListener() { // from class: wvb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final g61 g61Var2 = g61.this;
                if (g61Var2.R) {
                    return;
                }
                g61Var2.setLoading(true);
                final qh7 qh7Var = s1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final nvb nvbVar2 = nvbVar;
                final int i5 = f;
                final mkc mkcVar2 = mkcVar;
                final qy0[] qy0VarArr = r9;
                h4f.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new mkc() { // from class: xvb
                    @Override // mkc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final g61 g61Var3 = g61.this;
                        if (!booleanValue) {
                            g61Var3.setLoading(false);
                            return;
                        }
                        final qh7 qh7Var2 = qh7Var;
                        hjc a2 = qh7Var2.a2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final nvb nvbVar3 = nvbVar2;
                        final int i7 = i5;
                        final mkc mkcVar3 = mkcVar2;
                        final qy0[] qy0VarArr2 = qy0VarArr;
                        a2.a(str3, null, new mkc() { // from class: yvb
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [jkc, zvb] */
                            @Override // mkc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                g61 g61Var4 = g61.this;
                                if (l == null) {
                                    g61Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User X1 = qh7Var2.X1(l);
                                if (X1 == null) {
                                    g61Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    g61Var4.setLoading(false);
                                    return;
                                }
                                t7d b3 = t7d.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final ay0 ay0Var = new ay0(context3, nvbVar3);
                                final int i8 = i7;
                                final mkc mkcVar4 = mkcVar3;
                                ?? r6 = new jkc() { // from class: zvb
                                    @Override // jkc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        ay0Var.m(false);
                                        mkcVar4.a(Boolean.valueOf(booleanValue2));
                                        e S2 = LaunchActivity.S();
                                        if (!booleanValue2 || S2 == null) {
                                            return;
                                        }
                                        gu2.u(null, 2131754294, h41.b0(S2), R.raw.contact_check, 36);
                                    }
                                };
                                ay0Var.M0 = r6;
                                sx0 sx0Var = ay0Var.E;
                                if (sx0Var != 0) {
                                    sx0Var.setOnVerifiedAge(r6);
                                }
                                ay0Var.B(true);
                                ay0Var.C0 = false;
                                ay0Var.m0 = S.getParentActivity();
                                ay0Var.x(S, b3);
                                ay0Var.show();
                                g61Var4.setLoading(false);
                                qy0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(g61Var, n0f.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final qy0[] qy0VarArr = {h};
        h.F();
    }

    public static String x0() {
        int i = svb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = svb.t;
        int i4 = i3 / 60;
        return fg6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final /* synthetic */ int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        ce9 ce9Var = this.b;
        if (ce9Var == null || !ce9Var.H || (f0Var = this.a) == null) {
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
        if (i == fma.T0) {
            return false;
        }
        fma.T0 = i;
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putInt("bubbleRadius", fma.T0);
        edit.commit();
        ef9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof jwb) {
                jwb jwbVar = (jwb) view;
                qd2[] cells = jwbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                jwbVar.invalidate();
            }
        }
        ef9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof dwb) {
                dwb dwbVar = (dwb) view2;
                if (z) {
                    dwbVar.requestLayout();
                } else {
                    dwbVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != fma.R0) {
            fma.R0 = i;
            fma.S0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", fma.R0);
                edit.commit();
                svb.P();
                ef9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof jwb) {
                        qd2[] cells = ((jwb) view).a.getCells();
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
        mvb mvbVar;
        if (this.s == null) {
            return;
        }
        rvb C0 = svb.C0();
        qvb i = C0.i(false);
        ArrayList arrayList = C0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = ul.Q1() ? 18 : 16;
        rvb C02 = svb.C0();
        if (fma.R0 == i2 && fma.T0 == 17 && C02.T && C02.Z == svb.n && (i == null || (mvbVar = i.y) == null || "d".equals(mvbVar.c))) {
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
    public final void F0(boolean z) {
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
        int size = svb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            rvb rvbVar = (rvb) svb.F.get(i8);
            if (b == 0 || b == 3 || ((rvbVar.b != null || rvbVar.o()) && ((tL_theme = rvbVar.G) == null || tL_theme.document != null))) {
                if (rvbVar.b != null) {
                    arrayList2.add(rvbVar);
                } else {
                    arrayList.add(rvbVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new ena((byte) 9));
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
            boolean z2 = svb.C0().X != 0;
            this.w = z2;
            hwb hwbVar = this.c;
            if (hwbVar != null) {
                hwbVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.K0;
                this.K0 = i11 + 1;
                this.r0 = i11;
            }
            int i12 = this.K0;
            this.K0 = i12 + 1;
            this.l0 = i12;
            rvb C0 = svb.C0();
            qvb i13 = C0.i(false);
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
            if (fma.o0) {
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
            int i25 = svb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.K0 = i26;
                this.Y = i22 + 2;
                if (svb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.K0 = i24;
                    this.a0 = i22 + 4;
                    if (svb.o != 0) {
                        this.h0 = i24;
                        this.K0 = i24 + 2;
                        this.p0 = i24 + 1;
                        boolean z3 = svb.J.X != 0;
                        this.w = z3;
                        hwb hwbVar2 = this.c;
                        if (hwbVar2 != null) {
                            hwbVar2.setDrawDivider(z3);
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
                    if (svb.o != 0) {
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
                if (svb.o != 0) {
                }
            }
        }
        hwb hwbVar3 = this.c;
        if (hwbVar3 != null) {
            int width = this.b.getWidth();
            int i29 = hwbVar3.p3;
            org.telegram.ui.Cells.e eVar = hwbVar3.l3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (hwbVar3.k3 != (hwbVar3.o3 == 1 ? svb.J : svb.C0())) {
                    hwbVar3.H1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.M0) != (i3 = svb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        md9 md9Var = (md9) this.b.L(i32);
                        if (md9Var != null) {
                            View view = md9Var.a;
                            if (view instanceof vyb) {
                                ((vyb) view).setTypeChecked(i32 == svb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = svb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.M0;
                        if (i34 == 0) {
                            this.a.p(i31, this.K0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, svb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, svb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.M0;
                        if (i35 == 0) {
                            this.a.p(i31, this.K0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, svb.p ? 4 : 5);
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
                            this.a.q(i31, svb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.N0;
                    boolean z5 = svb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, svb.p ? 2 : 3);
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
            this.N0 = svb.p;
            this.M0 = svb.o;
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
        md9 md9Var;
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
                    int i = svb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, svb.x0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = fg6.M0(2131749294, "GpsDisabledAlertText");
                    alertDialog$Builder.j(fg6.M0(2131751764, "ConnectingToProxyEnable"), new bwb(this, b));
                    alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    if4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.L0) {
                    }
                    if (location2 == null) {
                    }
                    svb.x = location2.getLatitude();
                    svb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(svb.x, svb.y);
                    svb.v = calculateSunriseSunset[0];
                    svb.t = calculateSunriseSunset[1];
                    svb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    svb.u = calendar.get(5);
                    Utilities.e.b(new awb(this, b2));
                    md9Var = (md9) this.b.L(this.a0);
                    if (md9Var != null) {
                    }
                    if (svb.p) {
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
                    if4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.S0);
                } catch (Exception e5) {
                    if4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        svb.x = location2.getLatitude();
        svb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(svb.x, svb.y);
        svb.v = calculateSunriseSunset2[0];
        svb.t = calculateSunriseSunset2[1];
        svb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        svb.u = calendar2.get(5);
        Utilities.e.b(new awb(this, b2));
        md9Var = (md9) this.b.L(this.a0);
        if (md9Var != null) {
            View view = md9Var.a;
            if (view instanceof atb) {
                ((atb) view).setText(x0());
            }
        }
        if (svb.p || svb.o != 1) {
            return;
        }
        svb.E(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.d6));
        hashSet.add(Integer.valueOf(svb.jd));
        hashSet.add(Integer.valueOf(svb.Db));
        hashSet.add(Integer.valueOf(svb.Cb));
        hashSet.add(Integer.valueOf(svb.Bb));
        hashSet.add(Integer.valueOf(svb.Ab));
        hashSet.add(Integer.valueOf(svb.Wc));
        hashSet.add(Integer.valueOf(svb.ta));
        hashSet.add(Integer.valueOf(svb.tb));
        hashSet.add(Integer.valueOf(svb.sb));
        hashSet.add(Integer.valueOf(svb.wb));
        hashSet.add(Integer.valueOf(svb.vb));
        hashSet.add(Integer.valueOf(svb.ub));
        hashSet.add(Integer.valueOf(svb.rb));
        hashSet.add(Integer.valueOf(svb.Uc));
        hashSet.add(Integer.valueOf(svb.ra));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.Ij));
        hashSet.add(Integer.valueOf(svb.Kj));
        hashSet.add(Integer.valueOf(svb.Bi));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.V0 = !svb.k1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ata ataVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            ataVar.setTitle(fg6.M0(2131752852, "BrowseThemes"));
            gta D = this.simpleActionBar.D();
            d99 d99Var = new d99(R.raw.sun, ul.M(28.0f), ul.M(28.0f), true, null);
            this.T0 = d99Var;
            if (this.V0) {
                d99Var.I(d99Var.e[0] - 1);
            } else {
                d99Var.I(0);
            }
            d99 d99Var2 = this.T0;
            d99Var2.h = true;
            D.getClass();
            this.s = D.b(5, 0, null, d99Var2, ul.M(48.0f), null);
        } else if (b2 == 0) {
            ataVar.setTitle(fg6.M0(2131752168, "ChatSettings"));
            hta a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(fg6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, fg6.M0(2131745099, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, fg6.M0(2131751177, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, fg6.M0(2131751667, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, fg6.M0(2131743743, "ThemeResetToDefaults"));
            if (getMessagesController().g5 == null) {
                getMessagesController().R0(new ax9(this, (byte) 19));
            }
        } else {
            ataVar.setTitle(fg6.M0(2131753769, null));
        }
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new cwb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new l96(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((ee3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new b7a(this, context, (byte) 10));
        if (b2 == 0) {
            ee3 ee3Var = new ee3();
            ee3Var.n(350L);
            ee3Var.o(n63.h);
            ee3Var.C = false;
            ee3Var.m = false;
            this.b.setItemAnimator(ee3Var);
        }
        if (this.U0) {
            F0(false);
            this.U0 = false;
            this.b.z0(this.a.e.K0 - 1);
            ul.f3(new awb(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        wd wdVar;
        int i4;
        int i5;
        if (i == yt7.A4) {
            G0(null, true);
            return;
        }
        if (i == yt7.E4 || i == yt7.n4) {
            ce9 ce9Var = this.b;
            if (ce9Var != null) {
                ce9Var.m1();
            }
            E0();
            return;
        }
        if (i == yt7.W5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == yt7.v4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.r0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == yt7.t4) {
            F0(true);
            return;
        }
        if (i == yt7.N2) {
            rvb rvbVar = (rvb) objArr[0];
            qvb qvbVar = (qvb) objArr[1];
            if (rvbVar == this.h && qvbVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().P2);
                sb.append("/addtheme/");
                sb.append((qvbVar != null ? qvbVar.r : rvbVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new qla(getParentActivity(), null, sb2, false, sb2, false, null));
                wd wdVar2 = this.r;
                if (wdVar2 != null) {
                    wdVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == yt7.O2) {
            rvb rvbVar2 = (rvb) objArr[0];
            qvb qvbVar2 = (qvb) objArr[1];
            if (rvbVar2 == this.h && qvbVar2 == this.n && (wdVar = this.r) == null) {
                wdVar.dismiss();
                return;
            }
            return;
        }
        if (i == yt7.x4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (rvb) objArr[0];
            this.n = (qvb) objArr[1];
            wd wdVar3 = new wd(3, null, getParentActivity());
            this.r = wdVar3;
            wdVar3.j0 = true;
            showDialog(wdVar3, new yg8(this, (byte) 12));
            return;
        }
        if (i != yt7.y4) {
            if (i == yt7.Z4) {
                int i6 = this.q0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == yt7.W3 || i == yt7.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        E0();
        if (this.f == 3) {
            boolean k1 = svb.k1();
            boolean z = !k1;
            if (this.V0 != z) {
                this.V0 = z;
                d99 d99Var = this.T0;
                d99Var.L(!k1 ? d99Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.q0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof ff3) {
                        ((ff3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.b, 16, new Class[]{iub.class, osb.class, vj5.class, g01.class, vyb.class, jwb.class, dwb.class, gwb.class, jv7.class, org.telegram.ui.Cells.f.class, iwb.class, ksb.class, z98.class, cob.class, ff3.class, gs.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
        int i = svb.q6;
        arrayList.add(new swb(this.b, 0, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.b, 0, new Class[]{ksb.class}, new String[]{"imageView"}, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.M6;
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        int i3 = svb.N6;
        arrayList.add(new swb(this.b, 0, new Class[]{osb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.b, 0, new Class[]{gwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.g7));
        arrayList.add(new swb(this.b, 0, new Class[]{gwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.h7));
        arrayList.add(new swb(this.b, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.b, 0, new Class[]{jv7.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Vc));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ld));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Rb));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Nd));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Tb));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Pd));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ub));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Rd));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Wb));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ee));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.jc));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.fe));
        arrayList.add(new swb(this.b, 0, new Class[]{jwb.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ec));
        int i4 = svb.H6;
        arrayList.add(new swb(this.b, 0, new Class[]{gs.class}, (Paint) null, (Drawable[]) null, (rwb) null, i4));
        int i5 = svb.I6;
        arrayList.add(new swb(this.b, 0, new Class[]{gs.class}, (Paint) null, (Drawable[]) null, (rwb) null, i5));
        arrayList.addAll(r7f.a(new x10(this, (byte) 21), i4, svb.G6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yt7.e().b(this, yt7.A4);
        yt7.e().b(this, yt7.E4);
        yt7.e().b(this, yt7.t4);
        yt7.e().b(this, yt7.v4);
        yt7.e().b(this, yt7.n4);
        yt7.e().b(this, yt7.x4);
        yt7.e().b(this, yt7.y4);
        yt7.e().b(this, yt7.Z4);
        getNotificationCenter().b(this, yt7.T3);
        getNotificationCenter().b(this, yt7.W3);
        getNotificationCenter().b(this, yt7.N2);
        getNotificationCenter().b(this, yt7.O2);
        getNotificationCenter().b(this, yt7.W5);
        if (this.f == 0) {
            svb.m1(this.currentAccount, true);
            svb.F(true);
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
        yt7.e().n(this, yt7.A4);
        yt7.e().n(this, yt7.E4);
        yt7.e().n(this, yt7.t4);
        yt7.e().n(this, yt7.v4);
        yt7.e().n(this, yt7.n4);
        yt7.e().n(this, yt7.x4);
        yt7.e().n(this, yt7.y4);
        yt7.e().n(this, yt7.Z4);
        getNotificationCenter().n(this, yt7.T3);
        getNotificationCenter().n(this, yt7.W3);
        getNotificationCenter().n(this, yt7.N2);
        getNotificationCenter().n(this, yt7.O2);
        getNotificationCenter().n(this, yt7.W5);
        svb.w1();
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
            ul.X2(getParentActivity(), this.classGuid);
            ul.i3(getParentActivity(), this.classGuid);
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
        String M0 = fg6.M0(2131748002, "NewTheme");
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131751669, "CreateNewThemeAlert");
        alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
        alertDialog$Builder.j(fg6.M0(2131751661, "CreateTheme"), new bwb(this, (byte) 1));
        showDialog(wdVar);
    }

    public final void w0() {
        rvb C0 = svb.C0();
        presentFragment(new jyb(C0, false, 1, C0.i(false).a >= 100, this.f == 1));
    }

    public final void y0(geb gebVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new iy9(this, gebVar, (byte) 18), parentActivity);
    }

    public final void z0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences e1 = qh7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            fma.x1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof osb) {
                ((osb) view).setChecked(z2);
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
            wa8 wa8Var = new wa8();
            wa8Var.I = this;
            presentFragment(wa8Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences e12 = qh7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof osb) {
                ((osb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            fma.n0 = !fma.n0;
            SharedPreferences.Editor edit3 = qh7.e1().edit();
            edit3.putBoolean("raise_to_speak", fma.n0);
            edit3.apply();
            if (view instanceof osb) {
                ((osb) view).setChecked(fma.n0);
                return;
            }
            return;
        }
        if (i == this.G) {
            fma.p0 = !fma.p0;
            SharedPreferences.Editor edit4 = qh7.e1().edit();
            edit4.putBoolean("next_media_on_tap", fma.p0);
            edit4.apply();
            if (view instanceof osb) {
                ((osb) view).setChecked(fma.p0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            fma.o0 = !fma.o0;
            SharedPreferences.Editor edit5 = qh7.e1().edit();
            edit5.putBoolean("raise_to_listen", fma.o0);
            edit5.apply();
            if (view instanceof osb) {
                ((osb) view).setChecked(fma.o0);
            }
            if (!fma.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof osb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((osb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            fma.A0 = !fma.A0;
            SharedPreferences.Editor edit6 = qh7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", fma.A0);
            edit6.apply();
            if (view instanceof osb) {
                ((osb) view).setChecked(fma.A0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            fma.B0 = !fma.B0;
            SharedPreferences.Editor edit7 = qh7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", fma.B0);
            edit7.apply();
            if (view instanceof osb) {
                ((osb) view).setChecked(fma.B0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.L) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout j = to9.j(context, 1);
                CharSequence[] charSequenceArr = {fg6.M0(2131751324, "DistanceUnitsAutomatic"), fg6.M0(2131751323, "DistanceUnitsKilometers"), fg6.M0(2131751322, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    l99 l99Var = new l99(getParentActivity(), null);
                    float f3 = f2;
                    l99Var.setPadding(ul.M(f2), 0, ul.M(f3), 0);
                    l99Var.a(svb.x0(null, svb.g7, false), svb.x0(null, svb.E5, false));
                    l99Var.b(charSequenceArr[i5], i5 == fma.n1);
                    int i6 = svb.i6;
                    kg0 f0 = svb.f0(svb.x0(null, i6, false), 2, -1);
                    mwb M = qwb.M(i6);
                    l99Var.setBackground(f0);
                    qwb.j(l99Var, f0, null, M, null);
                    j.addView(l99Var);
                    l99Var.setOnClickListener(new View.OnClickListener(this) { // from class: tvb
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
                                    fma.n1 = i7;
                                    SharedPreferences.Editor edit8 = qh7.e1().edit();
                                    edit8.putInt("distanceSystemType", fma.n1);
                                    edit8.apply();
                                    fg6.g0 = null;
                                    themeActivity.P0 = true;
                                    ef9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    fma.l0 = i7;
                                    SharedPreferences.Editor edit9 = qh7.e1().edit();
                                    edit9.putInt("searchEngineType", fma.l0);
                                    edit9.apply();
                                    themeActivity.Q0 = true;
                                    ef9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder.a.S = fg6.M0(2131751321, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
                wd wdVar = alertDialog$Builder.a;
                atomicReference.set(wdVar);
                showDialog(wdVar);
                return;
            }
            return;
        }
        if (i == this.M) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout j2 = to9.j(context, 1);
                ArrayList b4 = d3a.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((d3a) b4.get(i7)).a;
                    l99 l99Var2 = new l99(getParentActivity(), null);
                    l99Var2.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                    l99Var2.a(svb.x0(null, svb.g7, false), svb.x0(null, svb.E5, false));
                    l99Var2.b(charSequenceArr2[i7], i7 == fma.l0);
                    int i8 = svb.i6;
                    kg0 f02 = svb.f0(svb.x0(null, i8, false), 2, -1);
                    mwb M2 = qwb.M(i8);
                    l99Var2.setBackground(f02);
                    qwb.j(l99Var2, f02, null, M2, null);
                    j2.addView(l99Var2);
                    l99Var2.setOnClickListener(new View.OnClickListener(this) { // from class: tvb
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
                                    fma.n1 = i72;
                                    SharedPreferences.Editor edit8 = qh7.e1().edit();
                                    edit8.putInt("distanceSystemType", fma.n1);
                                    edit8.apply();
                                    fg6.g0 = null;
                                    themeActivity.P0 = true;
                                    ef9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    fma.l0 = i72;
                                    SharedPreferences.Editor edit9 = qh7.e1().edit();
                                    edit9.putInt("searchEngineType", fma.l0);
                                    edit9.apply();
                                    themeActivity.Q0 = true;
                                    ef9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder2.a.S = fg6.M0(2131745472, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(fg6.M0(2131752563, "Cancel"), null);
                wd wdVar2 = alertDialog$Builder2.a;
                atomicReference2.set(wdVar2);
                showDialog(wdVar2);
                return;
            }
            return;
        }
        if (i == this.N) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout j3 = to9.j(context, 1);
                l99 l99Var3 = new l99(getParentActivity(), null);
                l99Var3.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                int i9 = svb.g7;
                int x0 = svb.x0(null, i9, false);
                int i10 = svb.E5;
                l99Var3.a(x0, svb.x0(null, i10, false));
                l99Var3.b(fg6.M0(2131748182, null), !fma.q0);
                int i11 = svb.i6;
                kg0 f03 = svb.f0(svb.x0(null, i11, false), 2, -1);
                mwb M3 = qwb.M(i11);
                l99Var3.setBackground(f03);
                qwb.j(l99Var3, f03, null, M3, null);
                j3.addView(l99Var3);
                l99Var3.setOnClickListener(new View.OnClickListener(this) { // from class: uvb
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
                                fma.q0 = false;
                                fma.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ef9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                h4f.c(R.raw.permission_request_microphone, 2131746985, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new iy9(themeActivity, atomicReference4, (byte) 17));
                                fma.q0 = true;
                                fma.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ef9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                l99 l99Var4 = new l99(getParentActivity(), null);
                l99Var4.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                l99Var4.a(svb.x0(null, i9, false), svb.x0(null, i10, false));
                String M0 = fg6.M0(2131748179, null);
                String M02 = fg6.M0(2131748180, null);
                boolean z5 = fma.q0;
                l99Var4.a.setText(M0);
                TextView textView = l99Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                l99Var4.c.a(z5, false);
                kg0 f04 = svb.f0(svb.x0(null, i11, false), 2, -1);
                mwb M4 = qwb.M(i11);
                l99Var4.setBackground(f04);
                qwb.j(l99Var4, f04, null, M4, null);
                j3.addView(l99Var4);
                l99Var4.setOnClickListener(new View.OnClickListener(this) { // from class: uvb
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
                                fma.q0 = false;
                                fma.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ef9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                h4f.c(R.raw.permission_request_microphone, 2131746985, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new iy9(themeActivity, atomicReference4, (byte) 17));
                                fma.q0 = true;
                                fma.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ef9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = fg6.M0(2131748183, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(fg6.M0(2131752563, "Cancel"), null);
                wd wdVar3 = alertDialog$Builder3.a;
                atomicReference3.set(wdVar3);
                showDialog(wdVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            fma.t0 = !fma.t0;
            SharedPreferences.Editor edit8 = qh7.e1().edit();
            edit8.putBoolean("direct_share", fma.t0);
            edit8.apply();
            wra.n(org.telegram.messenger.a.b);
            yw6.d0(uic.t0).o();
            if (view instanceof osb) {
                ((osb) view).setChecked(fma.t0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().h5()) {
                getMessagesController().T4(false);
                if (view instanceof osb) {
                    ((osb) view).setChecked(getMessagesController().h5());
                    return;
                }
                return;
            }
            geb gebVar = new geb(this, view, (byte) 23);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = fg6.M0(2131751771, null);
            alertDialog$Builder4.a.U = fg6.M0(2131751772, null);
            alertDialog$Builder4.j(fg6.M0(2131751775, null), new b7a(this, gebVar, (byte) 9));
            alertDialog$Builder4.g(fg6.M0(2131752563, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = fg6.M0(2131744964, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{fg6.M0(2131751558, "Default"), fg6.M0(2131744960, "SortFirstName"), fg6.M0(2131744959, "SortLastName")}, new ww3(this, i, b3));
                    alertDialog$Builder5.g(fg6.M0(2131752563, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!fg6.a0 || f > ul.M(76.0f)) && (fg6.a0 || f < view.getMeasuredWidth() - ul.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                jv7 jv7Var = (jv7) view;
                if (svb.o == 0) {
                    svb.o = 2;
                    jv7Var.setChecked(true);
                } else {
                    svb.o = 0;
                    jv7Var.setChecked(false);
                }
                svb.w1();
                svb.E(true);
                boolean z6 = svb.o != 0;
                String B0 = z6 ? svb.B0() : fg6.M0(2131753768, "AutoNightThemeOff");
                if (z6) {
                    int i12 = svb.o;
                    B0 = xg4.y(i12 == 1 ? fg6.M0(2131753772, "AutoNightScheduled") : i12 == 3 ? fg6.M0(2131753771, "AutoNightSystemDefault") : fg6.M0(2131753781, "AutoNightAdaptive"), " ", B0);
                }
                jv7Var.b(fg6.M0(2131753769, "AutoNightTheme"), B0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!fg6.a0 || f > ul.M(76.0f)) && (fg6.a0 || f < view.getMeasuredWidth() - ul.M(76.0f))) {
                    presentFragment(new w5d(null));
                    return;
                }
                jv7 jv7Var2 = (jv7) view;
                qh7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
                if (tL_webBrowserSettings != null) {
                    messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                jv7Var2.setChecked(getMessagesController().S2());
                return;
            }
            if (i == this.S) {
                if (svb.o != 0) {
                    svb.o = 0;
                    F0(true);
                    svb.E(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (svb.o != 1) {
                    svb.o = 1;
                    if (svb.p) {
                        G0(null, true);
                    }
                    F0(true);
                    svb.E(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (svb.o != 2) {
                    svb.o = 2;
                    F0(true);
                    svb.E(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (svb.o != 3) {
                    svb.o = 3;
                    F0(true);
                    svb.E(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z7 = !svb.p;
                svb.p = z7;
                ((osb) view).setChecked(z7);
                F0(true);
                if (svb.p) {
                    G0(null, true);
                }
                svb.E(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = svb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = svb.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final iub iubVar = (iub) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: vvb
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.b0;
                        int i18 = i;
                        iub iubVar2 = iubVar;
                        if (i18 == i17) {
                            svb.r = i16;
                            iubVar2.c(fg6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            svb.s = i16;
                            iubVar2.c(fg6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
            if (i == this.y0) {
                w0();
                return;
            }
            if (i == this.stickersRow) {
                presentFragment(new StickersActivity(0, null));
            } else if (i == this.A0) {
                presentFragment(new jwa());
            } else if (i == this.liteModeRow) {
                presentFragment(new ed6());
            }
        }
    }
}
