// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mg2 extends vy0 implements nu7 {
    public static final /* synthetic */ int b2 = 0;
    public final TextView A1;
    public lg2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public dzb G1;
    public float H1;
    public ValueAnimator I1;
    public yl5 J1;
    public boolean K1;
    public p14 L1;
    public e M1;
    public b32 N1;
    public f6a O1;
    public io P1;
    public boolean Q1;
    public wo2 R1;
    public boolean S1;
    public boolean T1;
    public TL_stories.TL_premium_boostsStatus U1;
    public float V1;
    public ValueAnimator W1;
    public boolean X1;
    public boolean Y1;
    public int Z1;
    public int a2;
    public final ImageView h1;
    public final oe0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final kg2 m1;
    public final fw1 n1;
    public final p14 o1;
    public final boolean p1;
    public final hw1 q1;
    public final ye9 r1;
    public final pa6 s1;
    public final ao4 t1;
    public final z99 u1;
    public final lj1 v1;
    public final hg2 w1;
    public final View x1;
    public final io y1;
    public final io z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg2(hw1 hw1Var, fw1 fw1Var) {
        super(1, (ewb) fw1Var, (Context) hw1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = hw1Var;
        this.n1 = fw1Var;
        this.o1 = fw1Var.f;
        this.l1 = fw1Var.g;
        this.p1 = jwb.I.o();
        kg2 kg2Var = new kg2(this.a, hw1Var.a(), fw1Var, 0);
        this.m1 = kg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = jwb.i5;
            this.F0 = jwb.w0(i, this.H0);
            am.r3(this, jwb.w0(i, this.H0), false, null);
            am.l3(this, ((double) am.B(this.F0)) > 0.721d);
        } else {
            H(jwb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(jh6.M0(2131745301, null));
        ah4.w(textView, jwb.j5, this.H0, 1, 20.0f);
        textView.setPadding(am.M(12.0f), am.M(6.0f), am.M(12.0f), am.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = am.M(10.0f);
        imageView.setPadding(M, M, M, M);
        oe0 oe0Var = new oe0(false);
        this.i1 = oe0Var;
        imageView.setImageDrawable(oe0Var);
        imageView.setOnClickListener(new xf2(this, b));
        frameLayout.addView(imageView, b1f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, b1f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = jwb.Di;
        int w0 = jwb.w0(i2, this.H0);
        int M2 = am.M(28.0f);
        z99 z99Var = new z99(R.raw.sun_outline, M2, M2, false, null);
        this.u1 = z99Var;
        this.C1 = !jwb.I.o();
        J0(jwb.I.o(), false);
        z99Var.F(true);
        z99Var.h = true;
        this.Z1 = w0;
        z99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        lj1 lj1Var = new lj1((byte) 1, getContext(), this);
        this.v1 = lj1Var;
        lj1Var.setAnimation(z99Var);
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        lj1Var.setOnClickListener(new xf2(this, (byte) 2));
        frameLayout.addView(lj1Var, b1f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new hg2(getContext());
        ye9 ye9Var = new ye9(getContext(), null);
        this.r1 = ye9Var;
        ye9Var.setAdapter(kg2Var);
        ye9Var.setDrawSelection(false);
        ye9Var.setClipChildren(false);
        ye9Var.setClipToPadding(false);
        ye9Var.setHasFixedSize(true);
        ye9Var.setItemAnimator(null);
        ye9Var.setNestedScrollingEnabled(false);
        getContext();
        pa6 pa6Var = new pa6(0, false);
        this.s1 = pa6Var;
        ye9Var.setLayoutManager(pa6Var);
        ye9Var.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        ye9Var.setOnItemClickListener(new u(this, (byte) 12));
        ye9Var.setOnScrollListener(new y(this, (byte) 27));
        ao4 ao4Var = new ao4(getContext(), this.H0);
        this.t1 = ao4Var;
        ao4Var.setViewType(14);
        ao4Var.setVisibility(0);
        frameLayout.addView(ao4Var, b1f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ye9Var, b1f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = am.M(6.0f);
        int w02 = jwb.w0(i2, this.H0);
        int i3 = jwb.Fi;
        int w03 = jwb.w0(i3, this.H0);
        Drawable i0 = jwb.i0(M3, M3, M3, M3, w02, w03, w03);
        dxb M4 = hxb.M(i2);
        dxb M5 = hxb.M(i3);
        ewb ewbVar = this.H0;
        view.setBackground(i0);
        hxb.j(view, i0, M4, M5, ewbVar);
        view.setOnClickListener(new xf2(this, (byte) 3));
        frameLayout.addView(view, b1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(jh6.M0(2131752097, null));
        } else {
            textView2.setText(jh6.M0(2131752099, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, b1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        io ioVar = new io(getContext(), true, true, true);
        this.y1 = ioVar;
        ioVar.getDrawable().q(true);
        ioVar.n = false;
        ioVar.setGravity(17);
        int i4 = jwb.Hi;
        hxb.U(ioVar, i4, this.H0);
        ioVar.setTextSize(am.M(15.0f));
        ioVar.setTypeface(am.o());
        frameLayout.addView(ioVar, b1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        io ioVar2 = new io(getContext(), true, true, true);
        this.z1 = ioVar2;
        ioVar2.getDrawable().q(true);
        ioVar2.n = false;
        ioVar2.setGravity(17);
        hxb.U(ioVar2, i4, this.H0);
        ioVar2.setTextSize(am.M(12.0f));
        ioVar2.setAlpha(0.0f);
        ioVar2.setTranslationY(am.M(11.0f));
        frameLayout.addView(ioVar2, b1f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(jh6.M0(2131745740, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new cd1((Object) this, (Object) hw1Var, (byte) 20));
            frameLayout.addView(textView3, b1f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (hw1Var.i() != null) {
                str = rjc.k(hw1Var.i(), true);
            } else {
                TLRPC.Chat chat = hw1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(jh6.a0("ChatThemeApplyHint", null, 2131752165, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, b1f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(dzb dzbVar) {
        if (dzbVar == null) {
            return;
        }
        float width = dzbVar.getWidth() / 2.0f;
        float width2 = dzbVar.getWidth();
        float height = dzbVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dzbVar, dzb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(nv3.e);
        ofFloat.addListener(new l91((Object) dzbVar, (byte) 27));
        ofFloat.start();
    }

    public static iwb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (jwb.P0(string) != null && !jwb.P0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (jwb.P0(string2) != null && jwb.P0(string2).o()) {
            str2 = string2;
        }
        return z ? jwb.P0(str2) : jwb.P0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dzb A0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        hw1 hw1Var = this.q1;
        Activity parentActivity = hw1Var != null ? hw1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? am.B0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = am.K3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    lf4.g(th, true);
                    bitmap2 = bitmap;
                    if (bitmap2 != null) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
        }
        if (bitmap2 != null) {
            return null;
        }
        dzb dzbVar = new dzb(parentActivity);
        dzbVar.setScaleType(ImageView.ScaleType.MATRIX);
        dzbVar.setImageBitmap(bitmap2);
        dzbVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        dzbVar.setRadius(0.0f);
        frameLayout.addView(dzbVar, new FrameLayout.LayoutParams(-1, -1));
        return dzbVar;
    }

    public final void B0() {
        if (!E0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = jh6.M0(2131752155, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752156, null);
        alertDialog$Builder.j(jh6.M0(2131752158, null), new ud(this) { // from class: yf2
            public final /* synthetic */ mg2 b;

            {
                this.b = this;
            }

            @Override // ud
            public final void p(ce ceVar2, int i) {
                byte b3 = b;
                mg2 mg2Var = this.b;
                switch (b3) {
                    case 0:
                        mg2Var.z0(false);
                        break;
                    default:
                        mg2Var.dismiss();
                        break;
                }
            }
        });
        final byte b3 = 1;
        alertDialog$Builder.g(jh6.M0(2131752157, null), new ud(this) { // from class: yf2
            public final /* synthetic */ mg2 b;

            {
                this.b = this;
            }

            @Override // ud
            public final void p(ce ceVar2, int i) {
                byte b32 = b3;
                mg2 mg2Var = this.b;
                switch (b32) {
                    case 0:
                        mg2Var.z0(false);
                        break;
                    default:
                        mg2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void C0() {
        try {
            int w0 = jwb.w0(jwb.Di, this.H0);
            z99 z99Var = this.u1;
            if (z99Var != null && w0 != this.Z1) {
                this.Z1 = w0;
                z99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            oe0 oe0Var = this.i1;
            if (oe0Var != null) {
                int i = jwb.j5;
                oe0Var.a(jwb.w0(i, this.H0));
                oe0Var.b(jwb.w0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int w02 = jwb.w0(jwb.h5, this.H0);
            if (w02 != this.a2) {
                this.a2 = w02;
                o0(w02);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void D0() {
        if (this.I || this.D1) {
            return;
        }
        jwb.b = false;
        TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
        p14 p14Var = this.B1.a;
        boolean z = p14Var.a;
        boolean z2 = this.C1;
        fw1 fw1Var = this.n1;
        if (z) {
            fw1Var.r(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            fw1Var.r(p14Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            z32 z32Var = b32Var.x1;
            if (z32Var != null) {
                boolean z3 = this.C1;
                uz0 uz0Var = z32Var.M;
                ((ArrayList) uz0Var.e).clear();
                WallpapersListActivity.B0((ArrayList) uz0Var.e, z3);
                uz0Var.f();
            }
            this.N1.O();
        }
        kg2 kg2Var = this.m1;
        if (kg2Var == null || kg2Var.d == null) {
            return;
        }
        for (int i = 0; i < kg2Var.d.size(); i++) {
            ((lg2) kg2Var.d.get(i)).c = this.C1 ? 1 : 0;
        }
        kg2Var.f();
    }

    public final boolean E0() {
        if (this.B1 == null) {
            return false;
        }
        p14 p14Var = this.L1;
        mxb mxbVar = p14Var != null ? p14Var.c : null;
        if (mxbVar == null) {
            mxbVar = mxb.d("❌");
        }
        p14 p14Var2 = this.B1.a;
        mxb mxbVar2 = p14Var2 != null ? p14Var2.c : null;
        if (mxbVar2 == null) {
            mxbVar2 = mxb.d("❌");
        }
        return !mxb.a(mxbVar, mxbVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (this.Q1) {
            return;
        }
        yg2 e = yg2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.Q1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new ig2(this, e), false);
                return;
            }
            jg2 jg2Var = new jg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            xg2 xg2Var = e.f;
            boolean z = currentTimeMillis - xg2Var.b > 7200000;
            if (((ArrayList) xg2Var.d) == null || !xg2Var.c || z) {
                TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
                xg2 xg2Var2 = e.f;
                tl_getUniqueGiftChatThemes.offset = (String) xg2Var2.e;
                tl_getUniqueGiftChatThemes.hash = xg2Var2.a;
                tl_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                cr3 cr3Var = yg2.s;
                Objects.requireNonNull(cr3Var);
                connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new ng2(cr3Var, b), new og2(e, jg2Var, b));
            }
        }
    }

    public final void G0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        lg2 lg2Var = new lg2((p14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            p14 p14Var = this.n1.f;
            this.L1 = p14Var;
            if (p14Var != null) {
                p14Var.k();
            }
        }
        arrayList2.add(0, lg2Var);
        if (!this.K1) {
            this.B1 = lg2Var;
        }
        p14 p14Var2 = this.L1;
        mxb mxbVar = p14Var2 != null ? p14Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            p14 p14Var3 = (p14) arrayList.get(i);
            lg2 lg2Var2 = new lg2(p14Var3);
            p14Var3.m(this.a);
            lg2Var2.c = this.C1 ? 1 : 0;
            if (mxb.a(p14Var3.c, mxbVar)) {
                arrayList2.add(1, lg2Var2);
                z = true;
            } else {
                arrayList2.add(lg2Var2);
            }
            i++;
            z = z;
        }
        p14 p14Var4 = this.L1;
        if (p14Var4 != null && !z) {
            lg2 lg2Var3 = new lg2(p14Var4);
            p14Var4.m(this.a);
            lg2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, lg2Var3);
        }
        kg2 kg2Var = this.m1;
        kg2Var.d = arrayList2;
        kg2Var.f();
        this.v1.setVisibility(0);
        if (!this.K1) {
            I0(false);
            this.r1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.K1 = true;
        P0(true);
    }

    public final void H0() {
        if (this.I || this.D1) {
            return;
        }
        this.E1 = false;
        this.q1.getClass();
        TLRPC.WallPaper wallPaper = E0() ? null : this.l1;
        p14 p14Var = this.B1.a;
        boolean z = p14Var.a;
        boolean z2 = this.C1;
        fw1 fw1Var = this.n1;
        if (z) {
            fw1Var.r(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            fw1Var.r(p14Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void I0(boolean z) {
        kg2 kg2Var = this.m1;
        ArrayList arrayList = kg2Var.d;
        p14 p14Var = this.L1;
        pa6 pa6Var = this.s1;
        ye9 ye9Var = this.r1;
        if (p14Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (mxb.a(((lg2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (lg2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.F1 = i;
                kg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, kg2Var.d.size() - 1);
                if (z) {
                    ye9Var.C0(min);
                } else {
                    pa6Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (lg2) arrayList.get(0);
            kg2Var.E(0);
            if (z) {
                ye9Var.C0(0);
            } else {
                pa6Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        if (this.C1 != z) {
            this.C1 = z;
            lj1 lj1Var = this.v1;
            z99 z99Var = this.u1;
            if (z2) {
                z99Var.L(z ? z99Var.e[0] : 0);
                if (lj1Var != null) {
                    lj1Var.d();
                    return;
                }
                return;
            }
            int i = z ? z99Var.e[0] - 1 : 0;
            z99Var.J(i, false, true);
            z99Var.L(i);
            if (lj1Var != null) {
                lj1Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K0(boolean z) {
        char c;
        Bitmap bitmap;
        if (this.I || this.X1) {
            return;
        }
        ValueAnimator valueAnimator = this.I1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hw1 hw1Var = this.q1;
        FrameLayout frameLayout = (FrameLayout) hw1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = hw1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        byte b = 26;
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap B0 = am.B0(window);
            Bitmap B02 = B0 != null ? am.B0(window2) : null;
            if (B0 != null) {
                if (B02 != null) {
                    frameLayout.getLocationOnScreen(new int[2]);
                    frameLayout2.getLocationOnScreen(new int[2]);
                    c = 0;
                    bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    canvas.drawBitmap(B0, r6[0] - r13[0], r6[1] - r13[1], (Paint) null);
                    canvas.drawBitmap(B02, 0.0f, 0.0f, (Paint) null);
                    B0.recycle();
                    B02.recycle();
                    lj1 lj1Var = this.v1;
                    if (bitmap == null) {
                        dzb.a(bitmap, null, lj1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        lj1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        lj1Var.setAlpha(1.0f);
                    }
                    lj1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (lj1Var.getMeasuredWidth() / 2.0f) + r3[c];
                    float measuredHeight = (lj1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    xy1 xy1Var = dzb.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    dzb dzbVar = new dzb(getContext());
                    dzbVar.setScaleType(ImageView.ScaleType.MATRIX);
                    dzbVar.setImageBitmap(bitmap);
                    dzbVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.u1.getColorFilter();
                    dzbVar.n = lj1Var;
                    dzbVar.r = colorFilter;
                    dzbVar.setRadius(!z ? 0.0f : sqrt);
                    this.G1 = dzbVar;
                    dzbVar.setOnTouchListener(new y52((byte) 2));
                    this.H1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.I1 = ofFloat;
                    ofFloat.addUpdateListener(new ag2(this, dzbVar, sqrt, z));
                    this.I1.addListener(new l91(this, b));
                    this.I1.setDuration(400L);
                    this.I1.setInterpolator(nv3.e);
                    this.I1.start();
                    frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
                    am.f3(new cjc((byte) 12, this, z));
                }
                B0.recycle();
            }
        }
        c = 0;
        bitmap = null;
        lj1 lj1Var2 = this.v1;
        if (bitmap == null) {
        }
        lj1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (lj1Var2.getMeasuredWidth() / 2.0f) + r3[c];
        float measuredHeight2 = (lj1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        xy1 xy1Var2 = dzb.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        dzb dzbVar2 = new dzb(getContext());
        dzbVar2.setScaleType(ImageView.ScaleType.MATRIX);
        dzbVar2.setImageBitmap(bitmap);
        dzbVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.u1.getColorFilter();
        dzbVar2.n = lj1Var2;
        dzbVar2.r = colorFilter2;
        dzbVar2.setRadius(!z ? 0.0f : sqrt2);
        this.G1 = dzbVar2;
        dzbVar2.setOnTouchListener(new y52((byte) 2));
        this.H1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I1 = ofFloat2;
        ofFloat2.addUpdateListener(new ag2(this, dzbVar2, sqrt2, z));
        this.I1.addListener(new l91(this, b));
        this.I1.setDuration(400L);
        this.I1.setInterpolator(nv3.e);
        this.I1.start();
        frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
        am.f3(new cjc((byte) 12, this, z));
    }

    public final void L0(zyb zybVar) {
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        hw1 hw1Var = this.q1;
        zybVar.a.a = hw1Var.getResourceProvider();
        zybVar.r1 = new gg2(this);
        kh0Var.c = new uc((byte) 24);
        kh0Var.d = new vf2(this, (byte) 5);
        kh0Var.b = new vf2(this, (byte) 6);
        kh0Var.e = true;
        this.M1 = zybVar;
        hw1Var.showAsSheet(zybVar, kh0Var);
    }

    public final void N0(iwb iwbVar) {
        if (iwbVar == null || iwbVar == jwb.I) {
            return;
        }
        this.X1 = true;
        try {
            ru7.e().k(ru7.y4, iwbVar, Boolean.FALSE, null, -1);
        } finally {
            this.X1 = false;
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            hxb.X(textView, jwb.p5, this.H0);
            int M = am.M(6.0f);
            int i = jwb.Di;
            int o = vo2.o(jwb.w0(i, this.H0), 76);
            pg0 i0 = jwb.i0(M, M, M, M, 0, o, o);
            dxb g = hxb.g(i, 76);
            ewb ewbVar = this.H0;
            textView.setBackground(i0);
            hxb.j(textView, i0, null, g, ewbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = jwb.p7;
            hxb.X(textView2, i2, this.H0);
            int M2 = am.M(6.0f);
            int o2 = vo2.o(jwb.w0(i2, this.H0), 76);
            pg0 i02 = jwb.i0(M2, M2, M2, M2, 0, o2, o2);
            dxb g2 = hxb.g(i2, 76);
            ewb ewbVar2 = this.H0;
            textView2.setBackground(i02);
            hxb.j(textView2, i02, null, g2, ewbVar2);
        }
        int i3 = jwb.j5;
        pg0 f0 = jwb.f0(vo2.o(jwb.w0(i3, this.H0), 30), 1, -1);
        dxb g3 = hxb.g(i3, 30);
        ewb ewbVar3 = this.H0;
        ImageView imageView = this.h1;
        hxb.R(imageView, f0, null, g3, ewbVar3);
        int w0 = jwb.w0(i3, this.H0);
        oe0 oe0Var = this.i1;
        oe0Var.a(w0);
        oe0Var.b(jwb.w0(i3, this.H0));
        imageView.invalidate();
        int i4 = jwb.Di;
        hxb.R(this.v1, jwb.f0(vo2.o(jwb.w0(i4, this.H0), 30), 1, -1), null, hxb.g(i4, 30), this.H0);
        int i5 = jwb.m5;
        ewb ewbVar4 = this.H0;
        TextView textView3 = this.A1;
        hxb.X(textView3, i5, ewbVar4);
        int M3 = am.M(6.0f);
        int o3 = vo2.o(jwb.w0(i4, this.H0), 76);
        hxb.R(textView3, jwb.i0(M3, M3, M3, M3, 0, o3, o3), null, hxb.g(i4, 76), this.H0);
    }

    @Override // vy0
    public final ArrayList P() {
        zf2 zf2Var = new zf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof zyb) {
                arrayList.addAll(((zyb) eVar).V0());
                return arrayList;
            }
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            arrayList.addAll(b32Var.h());
        }
        int i = 0;
        arrayList.add(new jxb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, zf2Var, jwb.h5));
        int i2 = jwb.Di;
        View view = this.x1;
        arrayList.add(new jxb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Fi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jxb) obj).n = this.n1;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, io] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(boolean z) {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        p14 p14Var;
        hw1 hw1Var = this.q1;
        TLRPC.Chat chat = hw1Var.e;
        byte b = 0;
        if (chat != null && !this.S1 && !this.T1 && this.U1 == null) {
            this.S1 = true;
            hw1Var.getMessagesController().G0().a(hw1Var.a(), new wf2(this, b));
        }
        boolean z4 = this.K1;
        ao4 ao4Var = this.t1;
        oe0 oe0Var = this.i1;
        TextView textView = this.k1;
        ?? r10 = this.z1;
        TextView textView2 = this.j1;
        TextView textView3 = this.A1;
        View view = this.x1;
        io ioVar = this.y1;
        if (!z4) {
            oe0Var.c(z, 1.0f);
            view.setEnabled(false);
            am.W3(textView3, false, 0.9f, false, z);
            am.W3(textView2, false, 0.9f, false, z);
            am.W3(view, false, 1.0f, false, z);
            am.W3(ioVar, false, 0.9f, false, z);
            am.W3(r10, false, 0.9f, false, z);
            am.W3(textView, false, 0.9f, false, z);
            am.W3(ao4Var, true, 1.0f, true, z);
            return;
        }
        am.W3(ao4Var, false, 1.0f, true, z);
        if (!E0()) {
            oe0Var.c(z, 1.0f);
            view.setEnabled(false);
            am.W3(textView3, true, 0.9f, false, z);
            am.W3(textView2, true, 0.9f, false, z);
            am.W3(view, false, 1.0f, false, z);
            am.W3(ioVar, false, 0.9f, false, z);
            am.W3(r10, false, 0.9f, false, z);
            am.W3(textView, false, 0.9f, false, z);
            return;
        }
        oe0Var.c(z, 0.0f);
        view.setEnabled(true);
        lg2 lg2Var = this.B1;
        if (lg2Var == null || (p14Var = lg2Var.a) == null || !p14Var.a) {
            ioVar.setText(jh6.M0(2131752206, null));
            if (chat != null && (tL_premium_boostsStatus = this.U1) != null && tL_premium_boostsStatus.level < hw1Var.getMessagesController().n4.p2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                wo2 wo2Var = this.R1;
                if (wo2Var == null) {
                    wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
                    this.R1 = wo2Var;
                    wo2Var.n = 1;
                }
                spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.G(hw1Var.getMessagesController().n4.p2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || ioVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.W1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.W1 = null;
                }
                if (z3) {
                    this.V1 = z2 ? 1.0f : 0.0f;
                    ioVar.setTranslationY((-am.M(7.0f)) * this.V1);
                } else {
                    float f = this.V1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.W1 = ofFloat;
                    ofFloat.addUpdateListener(new h02(this, (byte) 12));
                    this.W1.addListener(new a8((byte) 20, (Object) this, z2));
                    this.W1.start();
                }
                am.W3(textView3, false, 0.9f, false, z);
                am.W3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                am.W3(view, z5, 1.0f, false, z);
                am.W3(ioVar, z5, 0.9f, false, z);
                am.V3(r10, z2, 0.9f, false, 0.7f, z, null);
                am.W3(textView, z5, 0.9f, false, z);
            }
        } else {
            ioVar.setText(jh6.M0(2131752173, null));
        }
        r17 = 1;
        z2 = false;
        if (z) {
        }
        valueAnimator = this.W1;
        if (valueAnimator != null) {
        }
        if (z3) {
        }
        am.W3(textView3, false, 0.9f, false, z);
        am.W3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        am.W3(view, z52, 1.0f, false, z);
        am.W3(ioVar, z52, 0.9f, false, z);
        am.V3(r10, z2, 0.9f, false, 0.7f, z, null);
        am.W3(textView, z52, 0.9f, false, z);
    }

    @Override // vy0
    public final boolean Z(MotionEvent motionEvent) {
        if (motionEvent == null || !E0()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        if (((int) motionEvent.getY()) >= this.b.getTop() && x >= this.b.getLeft() && x <= this.b.getRight()) {
            return false;
        }
        this.q1.getFragmentView().dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // vy0
    public final void a0(float f) {
        yl5 yl5Var = this.J1;
        if (yl5Var != null) {
            yl5Var.a();
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            ru7.f(this.a).d(new vf2(this, (byte) 0));
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        ru7.e().n(this, ru7.n4);
        super.dismiss();
        this.q1.getClass();
        boolean z = this.D1;
        boolean z2 = this.p1;
        dzb A0 = (z || this.C1 == z2) ? null : A0();
        if (!this.D1) {
            fw1 fw1Var = this.n1;
            TLRPC.WallPaper wallPaper = fw1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            fw1Var.r(this.o1, wallPaper, A0 == null, Boolean.valueOf(z2), false);
        }
        if (this.C1 != z2) {
            iwb y0 = jwb.I.o() == z2 ? jwb.I : y0(z2);
            if (this.Y1) {
                N0(y0);
            } else {
                jwb.t(y0, false, z2);
            }
        }
        this.Y1 = false;
        M0(A0);
    }

    @Override // vy0
    public final void l0() {
        int w0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.E0 != -1 || this.F0 == (w0 = jwb.w0(jwb.i5, this.H0))) {
                return;
            }
            this.F0 = w0;
            am.r3(this, w0, false, null);
            am.l3(this, ((double) am.B(w0)) > 0.721d);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        B0();
    }

    @Override // vy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        yg2 e = yg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ru7.e().b(this, ru7.n4);
        this.D1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            F0();
        } else {
            G0(e.d(7));
        }
        if (this.q1.i() == null || uma.Z0 <= 0 || this.q1.i().self) {
            return;
        }
        uma.Z0--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", uma.Z0).apply();
        yl5 yl5Var = new yl5(9, this.q1.getResourceProvider(), getContext(), false);
        this.J1 = yl5Var;
        yl5Var.setVisibility(4);
        this.J1.setShowingDuration(5000L);
        this.J1.setBottomOffset(-am.M(8.0f));
        boolean z = this.C1;
        yl5 yl5Var2 = this.J1;
        if (z) {
            yl5Var2.setText(am.V2(jh6.a0("ChatThemeDaySwitchTooltip", null, 2131752162, new Object[0])));
        } else {
            yl5Var2.setText(am.V2(jh6.a0("ChatThemeNightSwitchTooltip", null, 2131752159, new Object[0])));
        }
        am.g3(new vf2(this, b), 1500L);
        this.c.addView(this.J1, b1f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // vy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.i5));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(boolean z) {
        long j;
        TLRPC.ChatTheme chatTheme;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        boolean z2;
        char c;
        TLRPC.User i;
        boolean z3;
        if (this.S1) {
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.U1;
        byte b = 1;
        hw1 hw1Var = this.q1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < hw1Var.getMessagesController().n4.p2.f()) {
            hw1Var.getMessagesController().G0().b(hw1Var.a(), this.U1, new wf2(this, b));
            return;
        }
        p14 p14Var = this.B1.a;
        e41 e41Var = null;
        if (p14Var != this.L1) {
            TLRPC.ChatTheme chatTheme2 = !p14Var.a ? p14Var.d : null;
            if (p14Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) yg2.e(p14Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) p14Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = p14Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                ck.k0(getContext(), this.H0, this.a, tL_starGiftUnique, j, new vf2(this, b));
                                return;
                            }
                            yg2.e(this.a).a(hw1Var.a(), false, false);
                            yg2.e(this.a).q(hw1Var.a(), mxb.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
                            boolean z4 = this.C1;
                            boolean z5 = this.p1;
                            dzb A0 = z4 != z5 ? A0() : null;
                            z2 = p14Var.a;
                            fw1 fw1Var = this.n1;
                            if (z2) {
                                c = 0;
                                fw1Var.r(null, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                fw1Var.r(p14Var, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            }
                            M0(A0);
                            this.D1 = true;
                            i = hw1Var.i();
                            if (i != null && !i.self) {
                                z3 = p14Var.a;
                                tbb tbbVar = new tbb(getContext(), null, 1, -1, p14Var.e(), hw1Var.getResourceProvider());
                                tbbVar.c.setVisibility(8);
                                String str = i.first_name;
                                TextView textView = tbbVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    gp9.r("ThemeAlsoAppliedForHint", null, 2131743761, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    gp9.r("ThemeAlsoDisabledForHint", null, 2131743760, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                e41Var = e41.g(hw1Var, tbbVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    yg2.e(this.a).a(hw1Var.a(), false, false);
                    yg2.e(this.a).q(hw1Var.a(), mxb.c(chatTheme2), chatTheme2, true);
                    if (E0()) {
                    }
                    boolean z42 = this.C1;
                    boolean z52 = this.p1;
                    if (z42 != z52) {
                    }
                    z2 = p14Var.a;
                    fw1 fw1Var2 = this.n1;
                    if (z2) {
                    }
                    M0(A0);
                    this.D1 = true;
                    i = hw1Var.i();
                    if (i != null) {
                        z3 = p14Var.a;
                        tbb tbbVar2 = new tbb(getContext(), null, 1, -1, p14Var.e(), hw1Var.getResourceProvider());
                        tbbVar2.c.setVisibility(8);
                        String str2 = i.first_name;
                        TextView textView2 = tbbVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        e41Var = e41.g(hw1Var, tbbVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = p14Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            yg2.e(this.a).a(hw1Var.a(), false, false);
            yg2.e(this.a).q(hw1Var.a(), mxb.c(chatTheme2), chatTheme2, true);
            if (E0()) {
            }
            boolean z422 = this.C1;
            boolean z522 = this.p1;
            if (z422 != z522) {
            }
            z2 = p14Var.a;
            fw1 fw1Var22 = this.n1;
            if (z2) {
            }
            M0(A0);
            this.D1 = true;
            i = hw1Var.i();
            if (i != null) {
            }
        }
        dismiss();
        if (e41Var != null) {
            e41Var.j();
        }
    }
}
