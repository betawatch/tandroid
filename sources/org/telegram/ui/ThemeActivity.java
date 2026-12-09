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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements zu7 {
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
    public final cj6 R0;
    public int S;
    public final cj6 S0;
    public int T;
    public ia9 T0;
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
    public hf9 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public cxb c;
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
    public mwb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public lwb n;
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
    public eua s;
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
    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public mwb d;
        public lwb e;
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
            paint.setAlpha(dv7.d4);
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
            accessibilityNodeInfo.setText(kh6.M0(2131751973, "ColorPickerMainColor"));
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
        byte b = 2;
        this.R0 = new cj6(this, b);
        this.S0 = new cj6(this, b);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final iwb iwbVar, final glc glcVar, final Context context) {
        final xi7 s1 = xi7.s1(i);
        final String str = s1.n4.a3.f;
        String str2 = s1.n4.b3.f;
        final int f = s1.n4.Q0.f();
        if (TextUtils.isEmpty(str) || !s1.n4.l.f) {
            glcVar.a(Boolean.TRUE);
            return;
        }
        vy0 h = op9.h(1, iwbVar, context, false);
        LinearLayout j = op9.j(context, 1);
        j.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        h.N = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(80.0f);
        int i2 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i2, iwbVar));
        hxb M2 = lxb.M(i2);
        frameLayout.setBackground(K);
        lxb.j(frameLayout, K, M2, null, iwbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, k1f.e(50, 50, 17));
        j.addView(frameLayout, k1f.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = nwb.j5;
        TextView b = n9f.b(context, 20.0f, i3, true, iwbVar);
        b.setText(kh6.M0(2131754292, null));
        b.setGravity(17);
        j.addView(b, k1f.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = n9f.b(context, 14.0f, i3, false, iwbVar);
        b2.setText(bm.V2(kh6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, k1f.t(-1, -2, 7, 24, 0, 24, 0));
        final l61 l61Var = new l61(iwbVar, context, true);
        l61Var.i(kh6.M0(2131754298, null), false, true);
        l61Var.setOnClickListener(new View.OnClickListener() { // from class: rwb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final l61 l61Var2 = l61.this;
                if (l61Var2.R) {
                    return;
                }
                l61Var2.setLoading(true);
                final xi7 xi7Var = s1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final iwb iwbVar2 = iwbVar;
                final int i5 = f;
                final glc glcVar2 = glcVar;
                final vy0[] vy0VarArr = r9;
                c5f.c(R.raw.permission_request_camera, 2131754295, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new glc() { // from class: swb
                    @Override // glc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final l61 l61Var3 = l61.this;
                        if (!booleanValue) {
                            l61Var3.setLoading(false);
                            return;
                        }
                        final xi7 xi7Var2 = xi7Var;
                        akc a2 = xi7Var2.a2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final iwb iwbVar3 = iwbVar2;
                        final int i7 = i5;
                        final glc glcVar3 = glcVar2;
                        final vy0[] vy0VarArr2 = vy0VarArr;
                        a2.a(str3, null, new glc() { // from class: twb
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [dlc, uwb] */
                            @Override // glc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                l61 l61Var4 = l61.this;
                                if (l == null) {
                                    l61Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User X1 = xi7Var2.X1(l);
                                if (X1 == null) {
                                    l61Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    l61Var4.setLoading(false);
                                    return;
                                }
                                n8d b3 = n8d.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, X1, 0, false, false);
                                final fy0 fy0Var = new fy0(context3, iwbVar3);
                                final int i8 = i7;
                                final glc glcVar4 = glcVar3;
                                ?? r6 = new dlc() { // from class: uwb
                                    @Override // dlc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        fy0Var.m(false);
                                        glcVar4.a(Boolean.valueOf(booleanValue2));
                                        e S2 = LaunchActivity.S();
                                        if (!booleanValue2 || S2 == null) {
                                            return;
                                        }
                                        lu2.u(null, 2131754294, m41.b0(S2), R.raw.contact_check, 36);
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
        j.addView(l61Var, k1f.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final vy0[] vy0VarArr = {h};
        h.G();
    }

    public static String x0() {
        int i = nwb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = nwb.t;
        int i4 = i3 / 60;
        return kh6.a0("AutoNightUpdateLocationInfo", null, 2131753765, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final /* synthetic */ int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        hf9 hf9Var = this.b;
        if (hf9Var == null || !hf9Var.H || (f0Var = this.a) == null) {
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
        if (i == bna.T0) {
            return false;
        }
        bna.T0 = i;
        SharedPreferences.Editor edit = xi7.e1().edit();
        edit.putInt("bubbleRadius", bna.T0);
        edit.commit();
        ig9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof exb) {
                exb exbVar = (exb) view;
                vd2[] cells = exbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                exbVar.invalidate();
            }
        }
        ig9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof ywb) {
                ywb ywbVar = (ywb) view2;
                if (z) {
                    ywbVar.requestLayout();
                } else {
                    ywbVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != bna.R0) {
            bna.R0 = i;
            bna.S0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", bna.R0);
                edit.commit();
                nwb.P();
                ig9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof exb) {
                        vd2[] cells = ((exb) view).a.getCells();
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
        hwb hwbVar;
        if (this.s == null) {
            return;
        }
        mwb C0 = nwb.C0();
        lwb i = C0.i(false);
        ArrayList arrayList = C0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = bm.R1() ? 18 : 16;
        mwb C02 = nwb.C0();
        if (bna.R0 == i2 && bna.T0 == 17 && C02.T && C02.Z == nwb.n && (i == null || (hwbVar = i.y) == null || "d".equals(hwbVar.c))) {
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
        int size = nwb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            mwb mwbVar = (mwb) nwb.F.get(i8);
            if (b == 0 || b == 3 || ((mwbVar.b != null || mwbVar.o()) && ((tL_theme = mwbVar.G) == null || tL_theme.document != null))) {
                if (mwbVar.b != null) {
                    arrayList2.add(mwbVar);
                } else {
                    arrayList.add(mwbVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new hma((byte) 11));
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
            boolean z2 = nwb.C0().X != 0;
            this.w = z2;
            cxb cxbVar = this.c;
            if (cxbVar != null) {
                cxbVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.K0;
                this.K0 = i11 + 1;
                this.r0 = i11;
            }
            int i12 = this.K0;
            this.K0 = i12 + 1;
            this.l0 = i12;
            mwb C0 = nwb.C0();
            lwb i13 = C0.i(false);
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
            if (bna.o0) {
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
            int i25 = nwb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.K0 = i26;
                this.Y = i22 + 2;
                if (nwb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.K0 = i24;
                    this.a0 = i22 + 4;
                    if (nwb.o != 0) {
                        this.h0 = i24;
                        this.K0 = i24 + 2;
                        this.p0 = i24 + 1;
                        boolean z3 = nwb.J.X != 0;
                        this.w = z3;
                        cxb cxbVar2 = this.c;
                        if (cxbVar2 != null) {
                            cxbVar2.setDrawDivider(z3);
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
                    if (nwb.o != 0) {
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
                if (nwb.o != 0) {
                }
            }
        }
        cxb cxbVar3 = this.c;
        if (cxbVar3 != null) {
            int width = this.b.getWidth();
            int i29 = cxbVar3.p3;
            org.telegram.ui.Cells.e eVar = cxbVar3.l3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (cxbVar3.k3 != (cxbVar3.o3 == 1 ? nwb.J : nwb.C0())) {
                    cxbVar3.H1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.M0) != (i3 = nwb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        re9 re9Var = (re9) this.b.L(i32);
                        if (re9Var != null) {
                            View view = re9Var.a;
                            if (view instanceof pzb) {
                                ((pzb) view).setTypeChecked(i32 == nwb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = nwb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.M0;
                        if (i34 == 0) {
                            this.a.p(i31, this.K0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, nwb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, nwb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.M0;
                        if (i35 == 0) {
                            this.a.p(i31, this.K0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, nwb.p ? 4 : 5);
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
                            this.a.q(i31, nwb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.N0;
                    boolean z5 = nwb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, nwb.p ? 2 : 3);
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
                    int i392 = this.y0;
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
            this.N0 = nwb.p;
            this.M0 = nwb.o;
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
        re9 re9Var;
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
                    int i = nwb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, nwb.x0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = kh6.M0(2131749285, "GpsDisabledAlertText");
                    alertDialog$Builder.j(kh6.M0(2131751764, "ConnectingToProxyEnable"), new wwb(this, b));
                    alertDialog$Builder.g(kh6.M0(2131752563, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    mf4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.L0) {
                    }
                    if (location2 == null) {
                    }
                    nwb.x = location2.getLatitude();
                    nwb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(nwb.x, nwb.y);
                    nwb.v = calculateSunriseSunset[0];
                    nwb.t = calculateSunriseSunset[1];
                    nwb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    nwb.u = calendar.get(5);
                    Utilities.e.b(new vwb(this, b2));
                    re9Var = (re9) this.b.L(this.a0);
                    if (re9Var != null) {
                    }
                    if (nwb.p) {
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
                    mf4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.S0);
                } catch (Exception e5) {
                    mf4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        nwb.x = location2.getLatitude();
        nwb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(nwb.x, nwb.y);
        nwb.v = calculateSunriseSunset2[0];
        nwb.t = calculateSunriseSunset2[1];
        nwb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        nwb.u = calendar2.get(5);
        Utilities.e.b(new vwb(this, b2));
        re9Var = (re9) this.b.L(this.a0);
        if (re9Var != null) {
            View view = re9Var.a;
            if (view instanceof wtb) {
                ((wtb) view).setText(x0());
            }
        }
        if (nwb.p || nwb.o != 1) {
            return;
        }
        nwb.E(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.d6));
        hashSet.add(Integer.valueOf(nwb.jd));
        hashSet.add(Integer.valueOf(nwb.Db));
        hashSet.add(Integer.valueOf(nwb.Cb));
        hashSet.add(Integer.valueOf(nwb.Bb));
        hashSet.add(Integer.valueOf(nwb.Ab));
        hashSet.add(Integer.valueOf(nwb.Wc));
        hashSet.add(Integer.valueOf(nwb.ta));
        hashSet.add(Integer.valueOf(nwb.tb));
        hashSet.add(Integer.valueOf(nwb.sb));
        hashSet.add(Integer.valueOf(nwb.wb));
        hashSet.add(Integer.valueOf(nwb.vb));
        hashSet.add(Integer.valueOf(nwb.ub));
        hashSet.add(Integer.valueOf(nwb.rb));
        hashSet.add(Integer.valueOf(nwb.Uc));
        hashSet.add(Integer.valueOf(nwb.ra));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.Ij));
        hashSet.add(Integer.valueOf(nwb.Kj));
        hashSet.add(Integer.valueOf(nwb.Bi));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.I6));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.V0 = !nwb.k1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        xta xtaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            xtaVar.setTitle(kh6.M0(2131752852, "BrowseThemes"));
            dua E = this.simpleActionBar.E();
            ia9 ia9Var = new ia9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
            this.T0 = ia9Var;
            if (this.V0) {
                ia9Var.I(ia9Var.e[0] - 1);
            } else {
                ia9Var.I(0);
            }
            ia9 ia9Var2 = this.T0;
            ia9Var2.h = true;
            E.getClass();
            this.s = E.b(5, 0, null, ia9Var2, bm.M(48.0f), null);
        } else if (b2 == 0) {
            xtaVar.setTitle(kh6.M0(2131752168, "ChatSettings"));
            eua a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(kh6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, kh6.M0(2131745090, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, kh6.M0(2131751177, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, kh6.M0(2131751667, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, kh6.M0(2131743734, "ThemeResetToDefaults"));
            if (getMessagesController().g5 == null) {
                getMessagesController().R0(new xx9(this, (byte) 20));
            }
        } else {
            xtaVar.setTitle(kh6.M0(2131753769, null));
        }
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xwb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hf9 hf9Var = new hf9(context, null);
        this.b = hf9Var;
        hf9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new ra6(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((je3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        this.b.setOnItemClickListener(new v7a(this, context, (byte) 10));
        if (b2 == 0) {
            je3 je3Var = new je3();
            je3Var.n(350L);
            je3Var.o(t63.h);
            je3Var.C = false;
            je3Var.m = false;
            this.b.setItemAnimator(je3Var);
        }
        if (this.U0) {
            F0(false);
            this.U0 = false;
            this.b.z0(this.a.e.K0 - 1);
            bm.g3(new vwb(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        de deVar;
        int i4;
        int i5;
        if (i == dv7.A4) {
            G0(null, true);
            return;
        }
        if (i == dv7.E4 || i == dv7.n4) {
            hf9 hf9Var = this.b;
            if (hf9Var != null) {
                hf9Var.m1();
            }
            E0();
            return;
        }
        if (i == dv7.W5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == dv7.v4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.r0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == dv7.t4) {
            F0(true);
            return;
        }
        if (i == dv7.N2) {
            mwb mwbVar = (mwb) objArr[0];
            lwb lwbVar = (lwb) objArr[1];
            if (mwbVar == this.h && lwbVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().P2);
                sb.append("/addtheme/");
                sb.append((lwbVar != null ? lwbVar.r : mwbVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new nma(getParentActivity(), null, sb2, false, sb2, false, null));
                de deVar2 = this.r;
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == dv7.O2) {
            mwb mwbVar2 = (mwb) objArr[0];
            lwb lwbVar2 = (lwb) objArr[1];
            if (mwbVar2 == this.h && lwbVar2 == this.n && (deVar = this.r) == null) {
                deVar.dismiss();
                return;
            }
            return;
        }
        if (i == dv7.x4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (mwb) objArr[0];
            this.n = (lwb) objArr[1];
            de deVar3 = new de(3, null, getParentActivity());
            this.r = deVar3;
            deVar3.j0 = true;
            showDialog(deVar3, new di8(this, (byte) 12));
            return;
        }
        if (i != dv7.y4) {
            if (i == dv7.Z4) {
                int i6 = this.q0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == dv7.W3 || i == dv7.T3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        E0();
        if (this.f == 3) {
            boolean k1 = nwb.k1();
            boolean z = !k1;
            if (this.V0 != z) {
                this.V0 = z;
                ia9 ia9Var = this.T0;
                ia9Var.L(!k1 ? ia9Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.q0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof kf3) {
                        ((kf3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.b, 16, new Class[]{evb.class, ktb.class, zk5.class, l01.class, pzb.class, exb.class, ywb.class, bxb.class, ow7.class, org.telegram.ui.Cells.f.class, dxb.class, gtb.class, eb8.class, yob.class, kf3.class, ns.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
        int i = nwb.q6;
        arrayList.add(new nxb(this.b, 0, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.b, 0, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, i));
        int i2 = nwb.M6;
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        int i3 = nwb.N6;
        arrayList.add(new nxb(this.b, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.b, 0, new Class[]{bxb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.g7));
        arrayList.add(new nxb(this.b, 0, new Class[]{bxb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h7));
        arrayList.add(new nxb(this.b, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.b, 0, new Class[]{ow7.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Vc));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ld));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Rb));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Nd));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Tb));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Pd));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ub));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Rd));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Wb));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ee));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.jc));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.fe));
        arrayList.add(new nxb(this.b, 0, new Class[]{exb.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ec));
        int i4 = nwb.H6;
        arrayList.add(new nxb(this.b, 0, new Class[]{ns.class}, (Paint) null, (Drawable[]) null, (mxb) null, i4));
        int i5 = nwb.I6;
        arrayList.add(new nxb(this.b, 0, new Class[]{ns.class}, (Paint) null, (Drawable[]) null, (mxb) null, i5));
        arrayList.addAll(o8f.a(new c20(this, (byte) 21), i4, nwb.G6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dv7.e().b(this, dv7.A4);
        dv7.e().b(this, dv7.E4);
        dv7.e().b(this, dv7.t4);
        dv7.e().b(this, dv7.v4);
        dv7.e().b(this, dv7.n4);
        dv7.e().b(this, dv7.x4);
        dv7.e().b(this, dv7.y4);
        dv7.e().b(this, dv7.Z4);
        getNotificationCenter().b(this, dv7.T3);
        getNotificationCenter().b(this, dv7.W3);
        getNotificationCenter().b(this, dv7.N2);
        getNotificationCenter().b(this, dv7.O2);
        getNotificationCenter().b(this, dv7.W5);
        if (this.f == 0) {
            nwb.m1(this.currentAccount, true);
            nwb.F(true);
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
        dv7.e().n(this, dv7.A4);
        dv7.e().n(this, dv7.E4);
        dv7.e().n(this, dv7.t4);
        dv7.e().n(this, dv7.v4);
        dv7.e().n(this, dv7.n4);
        dv7.e().n(this, dv7.x4);
        dv7.e().n(this, dv7.y4);
        dv7.e().n(this, dv7.Z4);
        getNotificationCenter().n(this, dv7.T3);
        getNotificationCenter().n(this, dv7.W3);
        getNotificationCenter().n(this, dv7.N2);
        getNotificationCenter().n(this, dv7.O2);
        getNotificationCenter().n(this, dv7.W5);
        nwb.w1();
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
            bm.Y2(getParentActivity(), this.classGuid);
            bm.j3(getParentActivity(), this.classGuid);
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
        String M0 = kh6.M0(2131747993, "NewTheme");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131751669, "CreateNewThemeAlert");
        alertDialog$Builder.g(kh6.M0(2131752563, "Cancel"), null);
        alertDialog$Builder.j(kh6.M0(2131751661, "CreateTheme"), new wwb(this, (byte) 1));
        showDialog(deVar);
    }

    public final void w0() {
        mwb C0 = nwb.C0();
        presentFragment(new dzb(C0, false, 1, C0.i(false).a >= 100, this.f == 1));
    }

    public final void y0(rqb rqbVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new jp9(this, rqbVar, (byte) 19), parentActivity);
    }

    public final void z0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences e1 = xi7.e1();
            boolean z = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            bna.x1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof ktb) {
                ((ktb) view).setChecked(z2);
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
            bc8 bc8Var = new bc8();
            bc8Var.I = this;
            presentFragment(bc8Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences e12 = xi7.e1();
            boolean z3 = e12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = e12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof ktb) {
                ((ktb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            bna.n0 = !bna.n0;
            SharedPreferences.Editor edit3 = xi7.e1().edit();
            edit3.putBoolean("raise_to_speak", bna.n0);
            edit3.apply();
            if (view instanceof ktb) {
                ((ktb) view).setChecked(bna.n0);
                return;
            }
            return;
        }
        if (i == this.G) {
            bna.p0 = !bna.p0;
            SharedPreferences.Editor edit4 = xi7.e1().edit();
            edit4.putBoolean("next_media_on_tap", bna.p0);
            edit4.apply();
            if (view instanceof ktb) {
                ((ktb) view).setChecked(bna.p0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            bna.o0 = !bna.o0;
            SharedPreferences.Editor edit5 = xi7.e1().edit();
            edit5.putBoolean("raise_to_listen", bna.o0);
            edit5.apply();
            if (view instanceof ktb) {
                ((ktb) view).setChecked(bna.o0);
            }
            if (!bna.o0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof ktb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((ktb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            bna.A0 = !bna.A0;
            SharedPreferences.Editor edit6 = xi7.e1().edit();
            edit6.putBoolean("pauseMusicOnRecord", bna.A0);
            edit6.apply();
            if (view instanceof ktb) {
                ((ktb) view).setChecked(bna.A0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            bna.B0 = !bna.B0;
            SharedPreferences.Editor edit7 = xi7.e1().edit();
            edit7.putBoolean("pauseMusicOnMedia", bna.B0);
            edit7.apply();
            if (view instanceof ktb) {
                ((ktb) view).setChecked(bna.B0);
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
                LinearLayout j = op9.j(context, 1);
                CharSequence[] charSequenceArr = {kh6.M0(2131751324, "DistanceUnitsAutomatic"), kh6.M0(2131751323, "DistanceUnitsKilometers"), kh6.M0(2131751322, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    qa9 qa9Var = new qa9(getParentActivity(), null);
                    float f3 = f2;
                    qa9Var.setPadding(bm.M(f2), 0, bm.M(f3), 0);
                    qa9Var.a(nwb.x0(null, nwb.g7, false), nwb.x0(null, nwb.E5, false));
                    qa9Var.b(charSequenceArr[i5], i5 == bna.n1);
                    int i6 = nwb.i6;
                    pg0 f0 = nwb.f0(nwb.x0(null, i6, false), 2, -1);
                    hxb M = lxb.M(i6);
                    qa9Var.setBackground(f0);
                    lxb.j(qa9Var, f0, null, M, null);
                    j.addView(qa9Var);
                    qa9Var.setOnClickListener(new View.OnClickListener(this) { // from class: owb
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
                                    bna.n1 = i7;
                                    SharedPreferences.Editor edit8 = xi7.e1().edit();
                                    edit8.putInt("distanceSystemType", bna.n1);
                                    edit8.apply();
                                    kh6.g0 = null;
                                    themeActivity.P0 = true;
                                    ig9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    bna.l0 = i7;
                                    SharedPreferences.Editor edit9 = xi7.e1().edit();
                                    edit9.putInt("searchEngineType", bna.l0);
                                    edit9.apply();
                                    themeActivity.Q0 = true;
                                    ig9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder.a.S = kh6.M0(2131751321, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(kh6.M0(2131752563, "Cancel"), null);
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
                LinearLayout j2 = op9.j(context, 1);
                ArrayList b5 = z3a.b();
                int size = b5.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((z3a) b5.get(i7)).a;
                    qa9 qa9Var2 = new qa9(getParentActivity(), null);
                    qa9Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                    qa9Var2.a(nwb.x0(null, nwb.g7, false), nwb.x0(null, nwb.E5, false));
                    qa9Var2.b(charSequenceArr2[i7], i7 == bna.l0);
                    int i8 = nwb.i6;
                    pg0 f02 = nwb.f0(nwb.x0(null, i8, false), 2, -1);
                    hxb M2 = lxb.M(i8);
                    qa9Var2.setBackground(f02);
                    lxb.j(qa9Var2, f02, null, M2, null);
                    j2.addView(qa9Var2);
                    qa9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: owb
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
                                    bna.n1 = i72;
                                    SharedPreferences.Editor edit8 = xi7.e1().edit();
                                    edit8.putInt("distanceSystemType", bna.n1);
                                    edit8.apply();
                                    kh6.g0 = null;
                                    themeActivity.P0 = true;
                                    ig9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    bna.l0 = i72;
                                    SharedPreferences.Editor edit9 = xi7.e1().edit();
                                    edit9.putInt("searchEngineType", bna.l0);
                                    edit9.apply();
                                    themeActivity.Q0 = true;
                                    ig9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder2.a.S = kh6.M0(2131745463, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(kh6.M0(2131752563, "Cancel"), null);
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
                LinearLayout j3 = op9.j(context, 1);
                qa9 qa9Var3 = new qa9(getParentActivity(), null);
                qa9Var3.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                int i9 = nwb.g7;
                int x0 = nwb.x0(null, i9, false);
                int i10 = nwb.E5;
                qa9Var3.a(x0, nwb.x0(null, i10, false));
                qa9Var3.b(kh6.M0(2131748173, null), !bna.q0);
                int i11 = nwb.i6;
                pg0 f03 = nwb.f0(nwb.x0(null, i11, false), 2, -1);
                hxb M3 = lxb.M(i11);
                qa9Var3.setBackground(f03);
                lxb.j(qa9Var3, f03, null, M3, null);
                j3.addView(qa9Var3);
                qa9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: pwb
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
                                bna.q0 = false;
                                bna.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ig9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                c5f.c(R.raw.permission_request_microphone, 2131746976, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new jp9(themeActivity, atomicReference4, (byte) 18));
                                bna.q0 = true;
                                bna.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ig9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                qa9 qa9Var4 = new qa9(getParentActivity(), null);
                qa9Var4.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
                qa9Var4.a(nwb.x0(null, i9, false), nwb.x0(null, i10, false));
                String M0 = kh6.M0(2131748170, null);
                String M02 = kh6.M0(2131748171, null);
                boolean z5 = bna.q0;
                qa9Var4.a.setText(M0);
                TextView textView = qa9Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                qa9Var4.c.a(z5, false);
                pg0 f04 = nwb.f0(nwb.x0(null, i11, false), 2, -1);
                hxb M4 = lxb.M(i11);
                qa9Var4.setBackground(f04);
                lxb.j(qa9Var4, f04, null, M4, null);
                j3.addView(qa9Var4);
                qa9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: pwb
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
                                bna.q0 = false;
                                bna.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ig9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                c5f.c(R.raw.permission_request_microphone, 2131746976, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new jp9(themeActivity, atomicReference4, (byte) 18));
                                bna.q0 = true;
                                bna.x();
                                themeActivity.O0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                ig9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = kh6.M0(2131748174, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(kh6.M0(2131752563, "Cancel"), null);
                de deVar3 = alertDialog$Builder3.a;
                atomicReference3.set(deVar3);
                showDialog(deVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            bna.t0 = !bna.t0;
            SharedPreferences.Editor edit8 = xi7.e1().edit();
            edit8.putBoolean("direct_share", bna.t0);
            edit8.apply();
            ssa.o(org.telegram.messenger.a.b);
            dy6.d0(njc.t0).o();
            if (view instanceof ktb) {
                ((ktb) view).setChecked(bna.t0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().h5()) {
                getMessagesController().T4(false);
                if (view instanceof ktb) {
                    ((ktb) view).setChecked(getMessagesController().h5());
                    return;
                }
                return;
            }
            rqb rqbVar = new rqb(this, view, b3);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = kh6.M0(2131751771, null);
            alertDialog$Builder4.a.U = kh6.M0(2131751772, null);
            alertDialog$Builder4.j(kh6.M0(2131751775, null), new v7a(this, rqbVar, (byte) 9));
            alertDialog$Builder4.g(kh6.M0(2131752563, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = kh6.M0(2131744955, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{kh6.M0(2131751558, "Default"), kh6.M0(2131744951, "SortFirstName"), kh6.M0(2131744950, "SortLastName")}, new ax3(this, i, b4));
                    alertDialog$Builder5.g(kh6.M0(2131752563, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!kh6.a0 || f > bm.M(76.0f)) && (kh6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                ow7 ow7Var = (ow7) view;
                if (nwb.o == 0) {
                    nwb.o = 2;
                    ow7Var.setChecked(true);
                } else {
                    nwb.o = 0;
                    ow7Var.setChecked(false);
                }
                nwb.w1();
                nwb.E(true);
                boolean z6 = nwb.o != 0;
                String B0 = z6 ? nwb.B0() : kh6.M0(2131753768, "AutoNightThemeOff");
                if (z6) {
                    int i12 = nwb.o;
                    B0 = bh4.y(i12 == 1 ? kh6.M0(2131753772, "AutoNightScheduled") : i12 == 3 ? kh6.M0(2131753771, "AutoNightSystemDefault") : kh6.M0(2131753781, "AutoNightAdaptive"), " ", B0);
                }
                ow7Var.b(kh6.M0(2131753769, "AutoNightTheme"), B0, R.drawable.menu_night_mode_24, z6, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!kh6.a0 || f > bm.M(76.0f)) && (kh6.a0 || f < view.getMeasuredWidth() - bm.M(76.0f))) {
                    presentFragment(new p6d(null));
                    return;
                }
                ow7 ow7Var2 = (ow7) view;
                xi7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.s5;
                if (tL_webBrowserSettings != null) {
                    messagesController.K5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                ow7Var2.setChecked(getMessagesController().S2());
                return;
            }
            if (i == this.S) {
                if (nwb.o != 0) {
                    nwb.o = 0;
                    F0(true);
                    nwb.E(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (nwb.o != 1) {
                    nwb.o = 1;
                    if (nwb.p) {
                        G0(null, true);
                    }
                    F0(true);
                    nwb.E(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (nwb.o != 2) {
                    nwb.o = 2;
                    F0(true);
                    nwb.E(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (nwb.o != 3) {
                    nwb.o = 3;
                    F0(true);
                    nwb.E(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z7 = !nwb.p;
                nwb.p = z7;
                ((ktb) view).setChecked(z7);
                F0(true);
                if (nwb.p) {
                    G0(null, true);
                }
                nwb.E(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = nwb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = nwb.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final evb evbVar = (evb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: qwb
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.b0;
                        int i18 = i;
                        evb evbVar2 = evbVar;
                        if (i18 == i17) {
                            nwb.r = i16;
                            evbVar2.c(kh6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            nwb.s = i16;
                            evbVar2.c(kh6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
                presentFragment(new fxa());
            } else if (i == this.liteModeRow) {
                presentFragment(new je6());
            }
        }
    }
}
