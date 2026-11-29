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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ThemeActivity extends org.telegram.ui.ActionBar.e implements kp7 {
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
    public final ff6 S0;
    public int T;
    public final ff6 T0;
    public int U;
    public q49 U0;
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
    public u99 b;
    public int b0;
    private int backgroundRow;
    private int browserRow;
    private int bubbleRadiusRow;
    public rrb c;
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
    public arb h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    private int liteModeRow;
    public int m0;
    public zqb n;
    public int n0;
    private int nightThemeRow;
    public int o0;
    public int p0;
    private int pauseOnMediaRow;
    private int pauseOnRecordRow;
    public int q0;
    public ie r;
    public int r0;
    private int raiseToListenRow;
    public moa s;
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
    /* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
    static class InnerAccentView extends View {
        public final Paint a;
        public ObjectAnimator b;
        public float c;
        public arb d;
        public zqb e;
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
            float L = hm.L(20.0f);
            float measuredWidth = getMeasuredWidth() * 0.5f;
            float measuredHeight = getMeasuredHeight() * 0.5f;
            int i = this.e.c;
            Paint paint = this.a;
            paint.setColor(i);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(hm.L(3.0f));
            paint.setAlpha(Math.round(this.c * 255.0f));
            canvas.drawCircle(measuredWidth, measuredHeight, L - (paint.getStrokeWidth() * 0.5f), paint);
            paint.setAlpha(op7.d4);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawCircle(measuredWidth, measuredHeight, L - (hm.L(5.0f) * this.c), paint);
            if (this.c != 0.0f) {
                paint.setColor(-1);
                paint.setAlpha(Math.round(this.c * 255.0f));
                canvas.drawCircle(measuredWidth, measuredHeight, hm.L(2.0f), paint);
                canvas.drawCircle(measuredWidth - (hm.L(7.0f) * this.c), measuredHeight, hm.L(2.0f), paint);
                canvas.drawCircle((hm.L(7.0f) * this.c) + measuredWidth, measuredHeight, hm.L(2.0f), paint);
            }
            int i2 = this.e.e;
            if (i2 == 0 || this.c == 1.0f) {
                return;
            }
            paint.setColor(i2);
            canvas.drawCircle(measuredWidth, measuredHeight, (1.0f - this.c) * hm.L(8.0f), paint);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setText(nd6.M0(2131751948, "ColorPickerMainColor"));
            accessibilityNodeInfo.setClassName(Button.class.getName());
            accessibilityNodeInfo.setChecked(this.f);
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setEnabled(true);
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(62.0f), TLObject.FLAG_30));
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
        this.S0 = new ff6(this, b);
        this.T0 = new ff6(this, b);
        this.f = i;
        F0(true);
    }

    public static void H0(final int i, final wqb wqbVar, final rfc rfcVar, final Context context) {
        final ye7 t1 = ye7.t1(i);
        final String str = t1.m4.X2.f;
        String str2 = t1.m4.Y2.f;
        final int f = t1.m4.N0.f();
        if (TextUtils.isEmpty(str) || !t1.m4.l.f) {
            rfcVar.a(Boolean.TRUE);
            return;
        }
        my0 h = mk9.h(1, wqbVar, context, false);
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        j.setClipChildren(false);
        j.setClipToPadding(false);
        h.O = j;
        FrameLayout frameLayout = new FrameLayout(context);
        int L = hm.L(80.0f);
        int i2 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i2, wqbVar));
        wrb M = asb.M(i2);
        frameLayout.setBackground(K);
        asb.j(frameLayout, K, M, null, wqbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_verify_age);
        frameLayout.addView(imageView, dve.e(50, 50, 17));
        j.addView(frameLayout, dve.t(80, 80, 1, 0, 20, 0, 8));
        int i3 = brb.j5;
        TextView b = k3f.b(context, 20.0f, i3, true, wqbVar);
        b.setText(nd6.M0(2131754300, null));
        b.setGravity(17);
        j.addView(b, dve.t(-1, -2, 7, 24, 8, 24, 8));
        TextView b2 = k3f.b(context, 14.0f, i3, false, wqbVar);
        b2.setText(hm.S2(nd6.N0("AgeVerificationText" + str2)));
        b2.setGravity(17);
        j.addView(b2, dve.t(-1, -2, 7, 24, 0, 24, 0));
        final c61 c61Var = new c61(wqbVar, context, true);
        c61Var.i(nd6.M0(2131754306, null), false, true);
        c61Var.setOnClickListener(new View.OnClickListener() { // from class: frb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final c61 c61Var2 = c61.this;
                if (c61Var2.R) {
                    return;
                }
                c61Var2.setLoading(true);
                final ye7 ye7Var = t1;
                final String str3 = str;
                final int i4 = i;
                final Context context2 = context;
                final wqb wqbVar2 = wqbVar;
                final int i5 = f;
                final rfc rfcVar2 = rfcVar;
                final my0[] my0VarArr = r9;
                wye.c(R.raw.permission_request_camera, 2131754303, new String[]{"android.permission.CAMERA"}, new String[]{"android.permission.CAMERA"}, new rfc() { // from class: grb
                    @Override // rfc
                    public final void a(Object obj) {
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        final c61 c61Var3 = c61.this;
                        if (!booleanValue) {
                            c61Var3.setLoading(false);
                            return;
                        }
                        final ye7 ye7Var2 = ye7Var;
                        mec b22 = ye7Var2.b2();
                        final int i6 = i4;
                        final Context context3 = context2;
                        final wqb wqbVar3 = wqbVar2;
                        final int i7 = i5;
                        final rfc rfcVar3 = rfcVar2;
                        final my0[] my0VarArr2 = my0VarArr;
                        b22.a(str3, null, new rfc() { // from class: hrb
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r6v2, types: [irb, ofc] */
                            @Override // rfc
                            public final void a(Object obj2) {
                                Long l = (Long) obj2;
                                c61 c61Var4 = c61.this;
                                if (l == null) {
                                    c61Var4.setLoading(false);
                                    return;
                                }
                                TLRPC.User Y1 = ye7Var2.Y1(l);
                                if (Y1 == null) {
                                    c61Var4.setLoading(false);
                                    return;
                                }
                                e S = LaunchActivity.S();
                                if (S == null) {
                                    c61Var4.setLoading(false);
                                    return;
                                }
                                n2d b3 = n2d.b(i6, l.longValue(), l.longValue(), null, null, 4, 0, 0L, null, false, null, Y1, 0, false, false);
                                final wx0 wx0Var = new wx0(context3, wqbVar3);
                                final int i8 = i7;
                                final rfc rfcVar4 = rfcVar3;
                                ?? r6 = new ofc() { // from class: irb
                                    @Override // ofc
                                    public final void a(Object obj3, Object obj4, Object obj5, Object obj6) {
                                        Double d = (Double) obj4;
                                        boolean booleanValue2 = d != null ? d.doubleValue() >= ((double) i8) : ((Boolean) obj3).booleanValue();
                                        wx0Var.m(false);
                                        rfcVar4.a(Boolean.valueOf(booleanValue2));
                                        e S2 = LaunchActivity.S();
                                        if (!booleanValue2 || S2 == null) {
                                            return;
                                        }
                                        ht2.v(null, 2131754302, d41.b0(S2), R.raw.contact_check, 36);
                                    }
                                };
                                wx0Var.M0 = r6;
                                ox0 ox0Var = wx0Var.E;
                                if (ox0Var != 0) {
                                    ox0Var.setOnVerifiedAge(r6);
                                }
                                wx0Var.B(true);
                                wx0Var.C0 = false;
                                wx0Var.m0 = S.getParentActivity();
                                wx0Var.x(S, b3);
                                wx0Var.show();
                                c61Var4.setLoading(false);
                                my0VarArr2[0].dismiss();
                            }
                        });
                    }
                });
            }
        });
        j.addView(c61Var, dve.t(-1, 48, 7, 2, 29, 2, 14));
        h.show();
        final my0[] my0VarArr = {h};
        h.J();
    }

    public static String x0() {
        int i = brb.v;
        int i2 = i / 60;
        String format = String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i - (i2 * 60)));
        int i3 = brb.t;
        int i4 = i3 / 60;
        return nd6.a0("AutoNightUpdateLocationInfo", null, 2131753741, String.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3 - (i4 * 60))), format);
    }

    public final /* synthetic */ int A0() {
        return this.sensitiveContentRow;
    }

    public final void B0(TL_account.contentSettings contentsettings) {
        f0 f0Var;
        u99 u99Var = this.b;
        if (u99Var == null || !u99Var.H || (f0Var = this.a) == null) {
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
        if (i == rha.U0) {
            return false;
        }
        rha.U0 = i;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putInt("bubbleRadius", rha.U0);
        edit.commit();
        xa9 L = this.b.L(this.textSizeRow);
        if (L != null) {
            View view = L.a;
            if (view instanceof trb) {
                trb trbVar = (trb) view;
                bd2[] cells = trbVar.a.getCells();
                for (int i2 = 0; i2 < cells.length; i2++) {
                    cells[i2].getMessageObject().S1 = false;
                    cells[i2].requestLayout();
                }
                trbVar.invalidate();
            }
        }
        xa9 L2 = this.b.L(this.bubbleRadiusRow);
        if (L2 != null) {
            View view2 = L2.a;
            if (view2 instanceof nrb) {
                nrb nrbVar = (nrb) view2;
                if (z) {
                    nrbVar.requestLayout();
                } else {
                    nrbVar.invalidate();
                }
            }
        }
        E0();
        return true;
    }

    public final boolean D0(int i) {
        if (i != rha.S0) {
            rha.S0 = i;
            rha.T0 = false;
            SharedPreferences sharedPreferences = org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("fons_size", rha.S0);
                edit.commit();
                brb.P();
                xa9 L = this.b.L(this.textSizeRow);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof trb) {
                        bd2[] cells = ((trb) view).a.getCells();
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
        vqb vqbVar;
        if (this.s == null) {
            return;
        }
        arb B0 = brb.B0();
        zqb i = B0.i(false);
        ArrayList arrayList = B0.c0;
        if (arrayList == null || arrayList.isEmpty() || i == null || i.a < 100) {
            this.s.u(2);
            this.s.u(3);
        } else {
            this.s.S(2);
            this.s.S(3);
        }
        int i2 = hm.O1() ? 18 : 16;
        arb B02 = brb.B0();
        if (rha.S0 == i2 && rha.U0 == 17 && B02.T && B02.Z == brb.n && (i == null || (vqbVar = i.y) == null || "d".equals(vqbVar.c))) {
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
        int size = brb.F.size();
        int i8 = 0;
        while (true) {
            b = this.f;
            if (i8 >= size) {
                break;
            }
            arb arbVar = (arb) brb.F.get(i8);
            if (b == 0 || b == 3 || ((arbVar.b != null || arbVar.o()) && ((tL_theme = arbVar.G) == null || tL_theme.document != null))) {
                if (arbVar.b != null) {
                    arrayList2.add(arbVar);
                } else {
                    arrayList.add(arbVar);
                }
            }
            i8++;
        }
        Collections.sort(arrayList, new bqa((byte) 8));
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
            boolean z2 = brb.B0().X != 0;
            this.w = z2;
            rrb rrbVar = this.c;
            if (rrbVar != null) {
                rrbVar.setDrawDivider(z2);
            }
            if (this.w) {
                int i11 = this.L0;
                this.L0 = i11 + 1;
                this.r0 = i11;
            }
            int i12 = this.L0;
            this.L0 = i12 + 1;
            this.l0 = i12;
            arb B0 = brb.B0();
            zqb i13 = B0.i(false);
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
            if (rha.p0) {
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
            TL_account.contentSettings contentsettings = getMessagesController().d5;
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
            int i25 = brb.o;
            if (i25 == 1) {
                this.X = i24;
                int i26 = i22 + 3;
                this.L0 = i26;
                this.Y = i22 + 2;
                if (brb.p) {
                    this.Z = i26;
                    i24 = i22 + 5;
                    this.L0 = i24;
                    this.a0 = i22 + 4;
                    if (brb.o != 0) {
                        this.h0 = i24;
                        this.L0 = i24 + 2;
                        this.p0 = i24 + 1;
                        boolean z3 = brb.J.X != 0;
                        this.w = z3;
                        rrb rrbVar2 = this.c;
                        if (rrbVar2 != null) {
                            rrbVar2.setDrawDivider(z3);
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
                    if (brb.o != 0) {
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
                if (brb.o != 0) {
                }
            }
        }
        rrb rrbVar3 = this.c;
        if (rrbVar3 != null) {
            int width = this.b.getWidth();
            int i29 = rrbVar3.o3;
            org.telegram.ui.Cells.e eVar = rrbVar3.k3;
            if (i29 != eVar.b()) {
                eVar.f();
                if (rrbVar3.j3 != (rrbVar3.n3 == 1 ? brb.J : brb.B0())) {
                    rrbVar3.C1(width);
                }
            }
        }
        f0 f0Var = this.a;
        if (f0Var != null) {
            if (b == 1 && (i2 = this.N0) != (i3 = brb.o) && i2 != -1) {
                int i30 = this.W;
                int i31 = i30 + 1;
                if (i2 != i3) {
                    int i32 = 0;
                    while (i32 < 4) {
                        e99 e99Var = (e99) this.b.L(i32);
                        if (e99Var != null) {
                            View view = e99Var.a;
                            if (view instanceof dub) {
                                ((dub) view).setTypeChecked(i32 == brb.o);
                            }
                        }
                        i32++;
                    }
                    int i33 = brb.o;
                    if (i33 == 0) {
                        this.a.q(i31, i4 - i31);
                    } else if (i33 == 1) {
                        int i34 = this.N0;
                        if (i34 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i34 == 2) {
                            this.a.q(i31, 3);
                            this.a.p(i31, brb.p ? 4 : 5);
                        } else if (i34 == 3) {
                            this.a.p(i31, brb.p ? 4 : 5);
                        }
                    } else if (i33 == 2) {
                        int i35 = this.N0;
                        if (i35 == 0) {
                            this.a.p(i31, this.L0 - i31);
                        } else if (i35 == 1) {
                            this.a.q(i31, brb.p ? 4 : 5);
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
                            this.a.q(i31, brb.p ? 4 : 5);
                        }
                    }
                } else {
                    boolean z4 = this.O0;
                    boolean z5 = brb.p;
                    if (z4 != z5) {
                        int i37 = i30 + 3;
                        f0Var.q(i37, z5 ? 3 : 2);
                        this.a.p(i37, brb.p ? 2 : 3);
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
            this.O0 = brb.p;
            this.N0 = brb.o;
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
        e99 e99Var;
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
                    int i = brb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, brb.w0(null, i, false), null);
                    alertDialog$Builder.m(i, null);
                    alertDialog$Builder.a.U = nd6.M0(2131749269, "GpsDisabledAlertText");
                    alertDialog$Builder.j(nd6.M0(2131751739, "ConnectingToProxyEnable"), new krb(this, b));
                    alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                    showDialog(alertDialog$Builder.a);
                    return;
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        try {
            location2 = locationManager.getLastKnownLocation("gps");
            if (location2 == null) {
                try {
                    location2 = locationManager.getLastKnownLocation("network");
                } catch (Exception e2) {
                    e = e2;
                    fd4.g(e, true);
                    if (location2 != null) {
                    }
                    if (!this.M0) {
                    }
                    if (location2 == null) {
                    }
                    brb.x = location2.getLatitude();
                    brb.y = location2.getLongitude();
                    int[] calculateSunriseSunset = SunDate.calculateSunriseSunset(brb.x, brb.y);
                    brb.v = calculateSunriseSunset[0];
                    brb.t = calculateSunriseSunset[1];
                    brb.w = null;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    brb.u = calendar.get(5);
                    Utilities.e.c(new jrb(this, b2));
                    e99Var = (e99) this.b.L(this.a0);
                    if (e99Var != null) {
                    }
                    if (brb.p) {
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
                    fd4.g(e4, true);
                }
                try {
                    locationManager2.requestLocationUpdates("network", 1L, 0.0f, this.T0);
                } catch (Exception e5) {
                    fd4.g(e5, true);
                }
            }
            if (location2 == null) {
                return;
            }
        }
        brb.x = location2.getLatitude();
        brb.y = location2.getLongitude();
        int[] calculateSunriseSunset2 = SunDate.calculateSunriseSunset(brb.x, brb.y);
        brb.v = calculateSunriseSunset2[0];
        brb.t = calculateSunriseSunset2[1];
        brb.w = null;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(System.currentTimeMillis());
        brb.u = calendar2.get(5);
        Utilities.e.c(new jrb(this, b2));
        e99Var = (e99) this.b.L(this.a0);
        if (e99Var != null) {
            View view = e99Var.a;
            if (view instanceof job) {
                ((job) view).setText(x0());
            }
        }
        if (brb.p || brb.o != 1) {
            return;
        }
        brb.E(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.d6));
        hashSet.add(Integer.valueOf(brb.jd));
        hashSet.add(Integer.valueOf(brb.Db));
        hashSet.add(Integer.valueOf(brb.Cb));
        hashSet.add(Integer.valueOf(brb.Bb));
        hashSet.add(Integer.valueOf(brb.Ab));
        hashSet.add(Integer.valueOf(brb.Wc));
        hashSet.add(Integer.valueOf(brb.ta));
        hashSet.add(Integer.valueOf(brb.tb));
        hashSet.add(Integer.valueOf(brb.sb));
        hashSet.add(Integer.valueOf(brb.wb));
        hashSet.add(Integer.valueOf(brb.vb));
        hashSet.add(Integer.valueOf(brb.ub));
        hashSet.add(Integer.valueOf(brb.rb));
        hashSet.add(Integer.valueOf(brb.Uc));
        hashSet.add(Integer.valueOf(brb.ra));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.Kj));
        hashSet.add(Integer.valueOf(brb.Mj));
        hashSet.add(Integer.valueOf(brb.Di));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.I6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.W0 = !brb.i1();
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        eoa eoaVar = this.simpleActionBar;
        byte b = 0;
        byte b2 = this.f;
        if (b2 == 3) {
            eoaVar.setTitle(nd6.M0(2131752827, "BrowseThemes"));
            loa v = this.simpleActionBar.v();
            q49 q49Var = new q49(R.raw.sun, hm.L(28.0f), hm.L(28.0f), true, null);
            this.U0 = q49Var;
            if (this.W0) {
                q49Var.H(q49Var.e[0] - 1);
            } else {
                q49Var.H(0);
            }
            q49 q49Var2 = this.U0;
            q49Var2.h = true;
            v.getClass();
            this.s = v.b(5, 0, null, q49Var2, hm.L(48.0f), null);
        } else if (b2 == 0) {
            eoaVar.setTitle(nd6.M0(2131752143, "ChatSettings"));
            moa a = this.simpleActionBar.v().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(nd6.M0(2131754834, "AccDescrMoreOptions"));
            this.s.e(2, R.drawable.msg_share, nd6.M0(2131745122, "ShareTheme"));
            this.s.e(3, R.drawable.msg_edit, nd6.M0(2131751152, "EditThemeColors"));
            this.s.e(1, R.drawable.msg_palette, nd6.M0(2131751642, "CreateNewThemeMenu"));
            this.s.e(4, R.drawable.msg_reset, nd6.M0(2131743769, "ThemeResetToDefaults"));
            if (getMessagesController().d5 == null) {
                getMessagesController().S0(new kk9(this, (byte) 20));
            }
        } else {
            eoaVar.setTitle(nd6.M0(2131753745, null));
        }
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mrb(this));
        this.a = new f0(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new v66(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((hd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        this.b.setOnItemClickListener(new sz9(this, context, (byte) 10));
        if (b2 == 0) {
            hd3 hd3Var = new hd3();
            hd3Var.n(350L);
            hd3Var.o(r53.h);
            hd3Var.C = false;
            hd3Var.m = false;
            this.b.setItemAnimator(hd3Var);
        }
        if (this.V0) {
            F0(false);
            this.V0 = false;
            this.b.x0(this.a.e.L0 - 1);
            hm.d3(new jrb(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        ie ieVar;
        int i4;
        int i5;
        if (i == op7.y4) {
            G0(null, true);
            return;
        }
        if (i == op7.C4 || i == op7.l4) {
            u99 u99Var = this.b;
            if (u99Var != null) {
                u99Var.j1();
            }
            E0();
            return;
        }
        if (i == op7.U5) {
            f0 f0Var = this.a;
            if (f0Var == null || (i5 = this.browserRow) == -1) {
                return;
            }
            f0Var.g(i5);
            return;
        }
        if (i == op7.t4) {
            f0 f0Var2 = this.a;
            if (f0Var2 == null || (i4 = this.r0) == -1) {
                return;
            }
            f0Var2.h(i4, new Object());
            return;
        }
        if (i == op7.r4) {
            F0(true);
            return;
        }
        if (i == op7.L2) {
            arb arbVar = (arb) objArr[0];
            zqb zqbVar = (zqb) objArr[1];
            if (arbVar == this.h && zqbVar == this.n) {
                StringBuilder sb = new StringBuilder("https://");
                sb.append(getMessagesController().N2);
                sb.append("/addtheme/");
                sb.append((zqbVar != null ? zqbVar.r : arbVar.G).slug);
                String sb2 = sb.toString();
                showDialog(new dha(getParentActivity(), null, sb2, false, sb2, false, null));
                ie ieVar2 = this.r;
                if (ieVar2 != null) {
                    ieVar2.dismiss();
                    return;
                }
                return;
            }
            return;
        }
        if (i == op7.M2) {
            arb arbVar2 = (arb) objArr[0];
            zqb zqbVar2 = (zqb) objArr[1];
            if (arbVar2 == this.h && zqbVar2 == this.n && (ieVar = this.r) == null) {
                ieVar.dismiss();
                return;
            }
            return;
        }
        if (i == op7.v4) {
            if (getParentActivity() == null || this.isPaused) {
                return;
            }
            this.h = (arb) objArr[0];
            this.n = (zqb) objArr[1];
            ie ieVar3 = new ie(3, null, getParentActivity());
            this.r = ieVar3;
            ieVar3.j0 = true;
            showDialog(ieVar3, new pn8(this, (byte) 11));
            return;
        }
        if (i != op7.w4) {
            if (i == op7.X4) {
                int i6 = this.q0;
                if (i6 >= 0) {
                    this.a.g(i6);
                    return;
                }
                return;
            }
            if ((i == op7.U3 || i == op7.R3) && (i3 = this.sensitiveContentRow) >= 0) {
                this.a.g(i3);
                return;
            }
            return;
        }
        E0();
        if (this.f == 3) {
            boolean i1 = brb.i1();
            boolean z = !i1;
            if (this.W0 != z) {
                this.W0 = z;
                q49 q49Var = this.U0;
                q49Var.K(!i1 ? q49Var.e[0] - 1 : 0);
                this.s.getIconView().d();
            }
            if (this.q0 >= 0) {
                for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                    if (this.b.getChildAt(i7) instanceof ie3) {
                        ((ie3) this.b.getChildAt(i7)).a();
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.b, 16, new Class[]{rpb.class, xnb.class, fh5.class, c01.class, dub.class, trb.class, nrb.class, qrb.class, zq7.class, org.telegram.ui.Cells.f.class, srb.class, tnb.class, s58.class, ljb.class, ie3.class, os.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        arrayList.add(new csb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
        int i = brb.q6;
        arrayList.add(new csb(this.b, 0, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.b, 0, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, i));
        int i2 = brb.M6;
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        int i3 = brb.N6;
        arrayList.add(new csb(this.b, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.b, 0, new Class[]{qrb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.g7));
        arrayList.add(new csb(this.b, 0, new Class[]{qrb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.h7));
        arrayList.add(new csb(this.b, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.b, 0, new Class[]{zq7.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Vc));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ld));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rb));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nd));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Tb));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Pd));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ub));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Rd));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wb));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.ee));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.jc));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.fe));
        arrayList.add(new csb(this.b, 0, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.ec));
        int i4 = brb.H6;
        arrayList.add(new csb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (bsb) null, i4));
        int i5 = brb.I6;
        arrayList.add(new csb(this.b, 0, new Class[]{os.class}, (Paint) null, (Drawable[]) null, (bsb) null, i5));
        arrayList.addAll(j2f.a(new t10(this, (byte) 21), i4, brb.G6, i5));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        op7.e().b(this, op7.y4);
        op7.e().b(this, op7.C4);
        op7.e().b(this, op7.r4);
        op7.e().b(this, op7.t4);
        op7.e().b(this, op7.l4);
        op7.e().b(this, op7.v4);
        op7.e().b(this, op7.w4);
        op7.e().b(this, op7.X4);
        getNotificationCenter().b(this, op7.R3);
        getNotificationCenter().b(this, op7.U3);
        getNotificationCenter().b(this, op7.L2);
        getNotificationCenter().b(this, op7.M2);
        getNotificationCenter().b(this, op7.U5);
        if (this.f == 0) {
            brb.k1(this.currentAccount, true);
            brb.F(true);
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
        op7.e().n(this, op7.y4);
        op7.e().n(this, op7.C4);
        op7.e().n(this, op7.r4);
        op7.e().n(this, op7.t4);
        op7.e().n(this, op7.l4);
        op7.e().n(this, op7.v4);
        op7.e().n(this, op7.w4);
        op7.e().n(this, op7.X4);
        getNotificationCenter().n(this, op7.R3);
        getNotificationCenter().n(this, op7.U3);
        getNotificationCenter().n(this, op7.L2);
        getNotificationCenter().n(this, op7.M2);
        getNotificationCenter().n(this, op7.U5);
        brb.u1();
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
            hm.V2(getParentActivity(), this.classGuid);
            hm.g3(getParentActivity(), this.classGuid);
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
        String M0 = nd6.M0(2131747980, "NewTheme");
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131751644, "CreateNewThemeAlert");
        alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
        alertDialog$Builder.j(nd6.M0(2131751636, "CreateTheme"), new krb(this, (byte) 1));
        showDialog(ieVar);
    }

    public final void w0() {
        arb B0 = brb.B0();
        presentFragment(new stb(B0, false, 1, B0.i(false).a >= 100, this.f == 1));
    }

    public final void y0(wbb wbbVar) {
        Activity parentActivity = getParentActivity();
        H0(this.currentAccount, getResourceProvider(), new xt9(this, wbbVar, (byte) 18), parentActivity);
    }

    public final void z0(Context context, View view, final int i, float f) {
        int i2;
        int i3;
        final byte b = 1;
        if (i == this.O) {
            SharedPreferences f1 = ye7.f1();
            boolean z = f1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = f1.edit();
            boolean z2 = !z;
            edit.putBoolean("view_animations", z2);
            rha.y1 = Boolean.valueOf(z2);
            edit.commit();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(z2);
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
            p68 p68Var = new p68();
            p68Var.I = this;
            presentFragment(p68Var);
            return;
        }
        if (i == this.H) {
            SharedPreferences f12 = ye7.f1();
            boolean z3 = f12.getBoolean("send_by_enter", false);
            SharedPreferences.Editor edit2 = f12.edit();
            boolean z4 = !z3;
            edit2.putBoolean("send_by_enter", z4);
            edit2.commit();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(z4);
                return;
            }
            return;
        }
        if (i == this.F) {
            rha.o0 = !rha.o0;
            SharedPreferences.Editor edit3 = ye7.f1().edit();
            edit3.putBoolean("raise_to_speak", rha.o0);
            edit3.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.o0);
                return;
            }
            return;
        }
        if (i == this.G) {
            rha.q0 = !rha.q0;
            SharedPreferences.Editor edit4 = ye7.f1().edit();
            edit4.putBoolean("next_media_on_tap", rha.q0);
            edit4.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.q0);
                return;
            }
            return;
        }
        if (i == this.raiseToListenRow) {
            rha.p0 = !rha.p0;
            SharedPreferences.Editor edit5 = ye7.f1().edit();
            edit5.putBoolean("raise_to_listen", rha.p0);
            edit5.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.p0);
            }
            if (!rha.p0 && this.F != -1) {
                for (int i4 = 0; i4 < this.b.getChildCount(); i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof xnb) {
                        this.b.getClass();
                        if (RecyclerView.S(childAt) == this.F) {
                            ((xnb) childAt).setChecked(false);
                        }
                    }
                }
            }
            F0(false);
            return;
        }
        if (i == this.pauseOnRecordRow) {
            rha.B0 = !rha.B0;
            SharedPreferences.Editor edit6 = ye7.f1().edit();
            edit6.putBoolean("pauseMusicOnRecord", rha.B0);
            edit6.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.B0);
                return;
            }
            return;
        }
        if (i == this.pauseOnMediaRow) {
            rha.C0 = !rha.C0;
            SharedPreferences.Editor edit7 = ye7.f1().edit();
            edit7.putBoolean("pauseMusicOnMedia", rha.C0);
            edit7.apply();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.C0);
                return;
            }
            return;
        }
        byte b3 = 2;
        float f2 = 4.0f;
        if (i == this.L) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference = new AtomicReference();
                LinearLayout j = mk9.j(context, 1);
                CharSequence[] charSequenceArr = {nd6.M0(2131751299, "DistanceUnitsAutomatic"), nd6.M0(2131751298, "DistanceUnitsKilometers"), nd6.M0(2131751297, "DistanceUnitsMiles")};
                final int i5 = 0;
                while (i5 < 3) {
                    y49 y49Var = new y49(getParentActivity(), null);
                    float f3 = f2;
                    y49Var.setPadding(hm.L(f2), 0, hm.L(f3), 0);
                    y49Var.a(brb.w0(null, brb.g7, false), brb.w0(null, brb.E5, false));
                    y49Var.b(charSequenceArr[i5], i5 == rha.o1);
                    int i6 = brb.i6;
                    hg0 f0 = brb.f0(brb.w0(null, i6, false), 2, -1);
                    wrb M = asb.M(i6);
                    y49Var.setBackground(f0);
                    asb.j(y49Var, f0, null, M, null);
                    j.addView(y49Var);
                    y49Var.setOnClickListener(new View.OnClickListener(this) { // from class: crb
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
                                    rha.o1 = i7;
                                    SharedPreferences.Editor edit8 = ye7.f1().edit();
                                    edit8.putInt("distanceSystemType", rha.o1);
                                    edit8.apply();
                                    nd6.g0 = null;
                                    themeActivity.Q0 = true;
                                    xa9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference2.get()).dismiss();
                                    break;
                                default:
                                    rha.m0 = i7;
                                    SharedPreferences.Editor edit9 = ye7.f1().edit();
                                    edit9.putInt("searchEngineType", rha.m0);
                                    edit9.apply();
                                    themeActivity.R0 = true;
                                    xa9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder.a.S = nd6.M0(2131751296, "DistanceUnitsTitle");
                alertDialog$Builder.n(j);
                alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                ie ieVar = alertDialog$Builder.a;
                atomicReference.set(ieVar);
                showDialog(ieVar);
                return;
            }
            return;
        }
        if (i == this.M) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference2 = new AtomicReference();
                LinearLayout j2 = mk9.j(context, 1);
                ArrayList b4 = ty9.b();
                int size = b4.size();
                CharSequence[] charSequenceArr2 = new CharSequence[size];
                final int i7 = 0;
                while (i7 < size) {
                    charSequenceArr2[i7] = ((ty9) b4.get(i7)).a;
                    y49 y49Var2 = new y49(getParentActivity(), null);
                    y49Var2.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                    y49Var2.a(brb.w0(null, brb.g7, false), brb.w0(null, brb.E5, false));
                    y49Var2.b(charSequenceArr2[i7], i7 == rha.m0);
                    int i8 = brb.i6;
                    hg0 f02 = brb.f0(brb.w0(null, i8, false), 2, -1);
                    wrb M2 = asb.M(i8);
                    y49Var2.setBackground(f02);
                    asb.j(y49Var2, f02, null, M2, null);
                    j2.addView(y49Var2);
                    y49Var2.setOnClickListener(new View.OnClickListener(this) { // from class: crb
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
                                    rha.o1 = i72;
                                    SharedPreferences.Editor edit8 = ye7.f1().edit();
                                    edit8.putInt("distanceSystemType", rha.o1);
                                    edit8.apply();
                                    nd6.g0 = null;
                                    themeActivity.Q0 = true;
                                    xa9 L = themeActivity.b.L(themeActivity.L);
                                    if (L != null) {
                                        themeActivity.a.t(L, themeActivity.L);
                                    }
                                    ((Dialog) atomicReference22.get()).dismiss();
                                    break;
                                default:
                                    rha.m0 = i72;
                                    SharedPreferences.Editor edit9 = ye7.f1().edit();
                                    edit9.putInt("searchEngineType", rha.m0);
                                    edit9.apply();
                                    themeActivity.R0 = true;
                                    xa9 L2 = themeActivity.b.L(themeActivity.M);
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
                alertDialog$Builder2.a.S = nd6.M0(2131745495, null);
                alertDialog$Builder2.n(j2);
                alertDialog$Builder2.g(nd6.M0(2131752538, "Cancel"), null);
                ie ieVar2 = alertDialog$Builder2.a;
                atomicReference2.set(ieVar2);
                showDialog(ieVar2);
                return;
            }
            return;
        }
        if (i == this.N) {
            if (getParentActivity() != null) {
                final AtomicReference atomicReference3 = new AtomicReference();
                LinearLayout j3 = mk9.j(context, 1);
                y49 y49Var3 = new y49(getParentActivity(), null);
                y49Var3.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                int i9 = brb.g7;
                int w0 = brb.w0(null, i9, false);
                int i10 = brb.E5;
                y49Var3.a(w0, brb.w0(null, i10, false));
                y49Var3.b(nd6.M0(2131748160, null), !rha.r0);
                int i11 = brb.i6;
                hg0 f03 = brb.f0(brb.w0(null, i11, false), 2, -1);
                wrb M3 = asb.M(i11);
                y49Var3.setBackground(f03);
                asb.j(y49Var3, f03, null, M3, null);
                j3.addView(y49Var3);
                y49Var3.setOnClickListener(new View.OnClickListener(this) { // from class: drb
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
                                rha.r0 = false;
                                rha.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                xa9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                wye.c(R.raw.permission_request_microphone, 2131747005, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new xt9(themeActivity, atomicReference4, (byte) 17));
                                rha.r0 = true;
                                rha.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                xa9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                y49 y49Var4 = new y49(getParentActivity(), null);
                y49Var4.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                y49Var4.a(brb.w0(null, i9, false), brb.w0(null, i10, false));
                String M0 = nd6.M0(2131748157, null);
                String M02 = nd6.M0(2131748158, null);
                boolean z5 = rha.r0;
                y49Var4.a.setText(M0);
                TextView textView = y49Var4.b;
                textView.setVisibility(0);
                textView.setText(M02);
                y49Var4.c.a(z5, false);
                hg0 f04 = brb.f0(brb.w0(null, i11, false), 2, -1);
                wrb M4 = asb.M(i11);
                y49Var4.setBackground(f04);
                asb.j(y49Var4, f04, null, M4, null);
                j3.addView(y49Var4);
                y49Var4.setOnClickListener(new View.OnClickListener(this) { // from class: drb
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
                                rha.r0 = false;
                                rha.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                xa9 L = themeActivity.b.L(themeActivity.N);
                                if (L != null) {
                                    themeActivity.a.t(L, themeActivity.N);
                                    break;
                                }
                                break;
                            default:
                                wye.c(R.raw.permission_request_microphone, 2131747005, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new String[]{"android.permission.BLUETOOTH_CONNECT"}, new xt9(themeActivity, atomicReference4, (byte) 17));
                                rha.r0 = true;
                                rha.x();
                                themeActivity.P0 = true;
                                ((Dialog) atomicReference4.get()).dismiss();
                                xa9 L2 = themeActivity.b.L(themeActivity.N);
                                if (L2 != null) {
                                    themeActivity.a.t(L2, themeActivity.N);
                                    break;
                                }
                                break;
                        }
                    }
                });
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder3.a.S = nd6.M0(2131748161, null);
                alertDialog$Builder3.n(j3);
                alertDialog$Builder3.g(nd6.M0(2131752538, "Cancel"), null);
                ie ieVar3 = alertDialog$Builder3.a;
                atomicReference3.set(ieVar3);
                showDialog(ieVar3);
                return;
            }
            return;
        }
        if (i == this.E) {
            rha.u0 = !rha.u0;
            SharedPreferences.Editor edit8 = ye7.f1().edit();
            edit8.putBoolean("direct_share", rha.u0);
            edit8.apply();
            hna.n(org.telegram.messenger.a.b);
            iu6.d0(aec.t0).o();
            if (view instanceof xnb) {
                ((xnb) view).setChecked(rha.u0);
                return;
            }
            return;
        }
        if (i == this.sensitiveContentRow) {
            if (getMessagesController().h5()) {
                getMessagesController().T4(false);
                if (view instanceof xnb) {
                    ((xnb) view).setChecked(getMessagesController().h5());
                    return;
                }
                return;
            }
            wbb wbbVar = new wbb((Object) this, (Object) view, (byte) 8);
            AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, this.resourceProvider, context);
            alertDialog$Builder4.a.S = nd6.M0(2131751746, null);
            alertDialog$Builder4.a.U = nd6.M0(2131751747, null);
            alertDialog$Builder4.j(nd6.M0(2131751750, null), new sz9(this, wbbVar, (byte) 9));
            alertDialog$Builder4.g(nd6.M0(2131752538, null), null);
            showDialog(alertDialog$Builder4.a);
            return;
        }
        if (i != this.Q) {
            if (i == this.R) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(getParentActivity());
                    alertDialog$Builder5.a.S = nd6.M0(2131744987, "SortBy");
                    alertDialog$Builder5.e(new CharSequence[]{nd6.M0(2131751533, "Default"), nd6.M0(2131744983, "SortFirstName"), nd6.M0(2131744982, "SortLastName")}, new tv3(this, i, b3));
                    alertDialog$Builder5.g(nd6.M0(2131752538, "Cancel"), null);
                    showDialog(alertDialog$Builder5.a);
                    return;
                }
                return;
            }
            if (i == this.t0) {
                boolean z6 = rha.a;
                ga6.i = !ga6.e(256) ? ga6.d(true) | 256 : ga6.d(true) & (-257);
                ga6.k();
                if (view instanceof xnb) {
                    ((xnb) view).setChecked(rha.f());
                    return;
                }
                return;
            }
            if (i == this.nightThemeRow) {
                if ((!nd6.a0 || f > hm.L(76.0f)) && (nd6.a0 || f < view.getMeasuredWidth() - hm.L(76.0f))) {
                    presentFragment(new ThemeActivity(1));
                    return;
                }
                zq7 zq7Var = (zq7) view;
                if (brb.o == 0) {
                    brb.o = 2;
                    zq7Var.setChecked(true);
                } else {
                    brb.o = 0;
                    zq7Var.setChecked(false);
                }
                brb.u1();
                brb.E(true);
                boolean z7 = brb.o != 0;
                String A0 = z7 ? brb.A0() : nd6.M0(2131753744, "AutoNightThemeOff");
                if (z7) {
                    int i12 = brb.o;
                    A0 = te4.y(i12 == 1 ? nd6.M0(2131753748, "AutoNightScheduled") : i12 == 3 ? nd6.M0(2131753747, "AutoNightSystemDefault") : nd6.M0(2131753757, "AutoNightAdaptive"), " ", A0);
                }
                zq7Var.b(nd6.M0(2131753745, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z7, 0, false, true, false);
                return;
            }
            if (i == this.browserRow) {
                if ((!nd6.a0 || f > hm.L(76.0f)) && (nd6.a0 || f < view.getMeasuredWidth() - hm.L(76.0f))) {
                    presentFragment(new q0d(null));
                    return;
                }
                zq7 zq7Var2 = (zq7) view;
                ye7 messagesController = getMessagesController();
                TL_account.TL_webBrowserSettings tL_webBrowserSettings = messagesController.p5;
                if (tL_webBrowserSettings != null) {
                    messagesController.J5(!tL_webBrowserSettings.open_external_browser, tL_webBrowserSettings.display_close_button);
                }
                zq7Var2.setChecked(getMessagesController().T2());
                return;
            }
            if (i == this.S) {
                if (brb.o != 0) {
                    brb.o = 0;
                    F0(true);
                    brb.E(false);
                    return;
                }
                return;
            }
            if (i == this.T) {
                if (brb.o != 1) {
                    brb.o = 1;
                    if (brb.p) {
                        G0(null, true);
                    }
                    F0(true);
                    brb.E(false);
                    return;
                }
                return;
            }
            if (i == this.U) {
                if (brb.o != 2) {
                    brb.o = 2;
                    F0(true);
                    brb.E(false);
                    return;
                }
                return;
            }
            if (i == this.V) {
                if (brb.o != 3) {
                    brb.o = 3;
                    F0(true);
                    brb.E(false);
                    return;
                }
                return;
            }
            if (i == this.Y) {
                boolean z8 = !brb.p;
                brb.p = z8;
                ((xnb) view).setChecked(z8);
                F0(true);
                if (brb.p) {
                    G0(null, true);
                }
                brb.E(false);
                return;
            }
            if (i == this.b0 || i == this.c0) {
                if (getParentActivity() == null) {
                    return;
                }
                if (i == this.b0) {
                    i2 = brb.r;
                    i3 = i2 / 60;
                } else {
                    i2 = brb.s;
                    i3 = i2 / 60;
                }
                int i13 = i2 - (i3 * 60);
                final rpb rpbVar = (rpb) view;
                showDialog(new TimePickerDialog(getParentActivity(), new TimePickerDialog.OnTimeSetListener() { // from class: erb
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i14, int i15) {
                        int i16 = (i14 * 60) + i15;
                        int i17 = ThemeActivity.this.b0;
                        int i18 = i;
                        rpb rpbVar2 = rpbVar;
                        if (i18 == i17) {
                            brb.r = i16;
                            rpbVar2.c(nd6.M0(2131753753, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
                        } else {
                            brb.s = i16;
                            rpbVar2.c(nd6.M0(2131753743, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i15)), false, true);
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
                presentFragment(new rra());
            } else if (i == this.liteModeRow) {
                presentFragment(new oa6());
            }
        }
    }
}
