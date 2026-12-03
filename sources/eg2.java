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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class eg2 extends ky0 implements zr7 {
    public static final /* synthetic */ int b2 = 0;
    public final TextView A1;
    public dg2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public qwb G1;
    public float H1;
    public ValueAnimator I1;
    public fk5 J1;
    public boolean K1;
    public h14 L1;
    public e M1;
    public w22 N1;
    public eu O1;
    public un P1;
    public boolean Q1;
    public mo2 R1;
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
    public final de0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final cg2 m1;
    public final zv1 n1;
    public final h14 o1;
    public final boolean p1;
    public final bw1 q1;
    public final lc9 r1;
    public final u86 s1;
    public final kn4 t1;
    public final k79 u1;
    public final ej1 v1;
    public final zf2 w1;
    public final View x1;
    public final un y1;
    public final un z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg2(bw1 bw1Var, zv1 zv1Var) {
        super(1, (rtb) zv1Var, (Context) bw1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = bw1Var;
        this.n1 = zv1Var;
        this.o1 = zv1Var.f;
        this.l1 = zv1Var.g;
        this.p1 = wtb.I.o();
        cg2 cg2Var = new cg2(this.a, bw1Var.a(), zv1Var, 0);
        this.m1 = cg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = wtb.i5;
            this.F0 = wtb.v0(i, this.H0);
            ol.p3(this, wtb.v0(i, this.H0), false, null);
            ol.j3(this, ((double) ol.B(this.F0)) > 0.721d);
        } else {
            I(wtb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(of6.M0(2131745366, null));
        ig4.w(textView, wtb.j5, this.H0, 1, 20.0f);
        textView.setPadding(ol.M(12.0f), ol.M(6.0f), ol.M(12.0f), ol.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = ol.M(10.0f);
        imageView.setPadding(M, M, M, M);
        de0 de0Var = new de0(false);
        this.i1 = de0Var;
        imageView.setImageDrawable(de0Var);
        imageView.setOnClickListener(new pf2(this, b));
        frameLayout.addView(imageView, sye.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, sye.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = wtb.Fi;
        int v0 = wtb.v0(i2, this.H0);
        int M2 = ol.M(28.0f);
        k79 k79Var = new k79(R.raw.sun_outline, M2, M2, false, null);
        this.u1 = k79Var;
        this.C1 = !wtb.I.o();
        J0(wtb.I.o(), false);
        k79Var.F(true);
        k79Var.h = true;
        this.Z1 = v0;
        k79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        ej1 ej1Var = new ej1((byte) 1, getContext(), this);
        this.v1 = ej1Var;
        ej1Var.setAnimation(k79Var);
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        ej1Var.setOnClickListener(new pf2(this, (byte) 2));
        frameLayout.addView(ej1Var, sye.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new zf2(getContext());
        lc9 lc9Var = new lc9(getContext(), null);
        this.r1 = lc9Var;
        lc9Var.setAdapter(cg2Var);
        lc9Var.setDrawSelection(false);
        lc9Var.setClipChildren(false);
        lc9Var.setClipToPadding(false);
        lc9Var.setHasFixedSize(true);
        lc9Var.setItemAnimator(null);
        lc9Var.setNestedScrollingEnabled(false);
        getContext();
        u86 u86Var = new u86(0, false);
        this.s1 = u86Var;
        lc9Var.setLayoutManager(u86Var);
        lc9Var.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        lc9Var.setOnItemClickListener(new u(this, (byte) 12));
        lc9Var.setOnScrollListener(new y(this, (byte) 27));
        kn4 kn4Var = new kn4(getContext(), this.H0);
        this.t1 = kn4Var;
        kn4Var.setViewType(14);
        kn4Var.setVisibility(0);
        frameLayout.addView(kn4Var, sye.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(lc9Var, sye.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = ol.M(6.0f);
        int v02 = wtb.v0(i2, this.H0);
        int i3 = wtb.Hi;
        int v03 = wtb.v0(i3, this.H0);
        Drawable i0 = wtb.i0(M3, M3, M3, M3, v02, v03, v03);
        qub M4 = uub.M(i2);
        qub M5 = uub.M(i3);
        rtb rtbVar = this.H0;
        view.setBackground(i0);
        uub.j(view, i0, M4, M5, rtbVar);
        view.setOnClickListener(new pf2(this, (byte) 3));
        frameLayout.addView(view, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(of6.M0(2131752095, null));
        } else {
            textView2.setText(of6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        un unVar = new un(getContext(), true, true, true);
        this.y1 = unVar;
        unVar.getDrawable().q(true);
        unVar.n = false;
        unVar.setGravity(17);
        int i4 = wtb.Ji;
        uub.U(unVar, i4, this.H0);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTypeface(ol.o());
        frameLayout.addView(unVar, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        un unVar2 = new un(getContext(), true, true, true);
        this.z1 = unVar2;
        unVar2.getDrawable().q(true);
        unVar2.n = false;
        unVar2.setGravity(17);
        uub.U(unVar2, i4, this.H0);
        unVar2.setTextSize(ol.M(12.0f));
        unVar2.setAlpha(0.0f);
        unVar2.setTranslationY(ol.M(11.0f));
        frameLayout.addView(unVar2, sye.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(of6.M0(2131745799, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new rc1((Object) this, (Object) bw1Var, (byte) 20));
            frameLayout.addView(textView3, sye.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (bw1Var.i() != null) {
                str = lhc.k(bw1Var.i(), true);
            } else {
                TLRPC.Chat chat = bw1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(of6.a0("ChatThemeApplyHint", null, 2131752163, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, sye.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(qwb qwbVar) {
        if (qwbVar == null) {
            return;
        }
        float width = qwbVar.getWidth() / 2.0f;
        float width2 = qwbVar.getWidth();
        float height = qwbVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qwbVar, qwb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(fv3.e);
        ofFloat.addListener(new z81((Object) qwbVar, (byte) 27));
        ofFloat.start();
    }

    public static vtb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (wtb.O0(string) != null && !wtb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (wtb.O0(string2) != null && wtb.O0(string2).o()) {
            str2 = string2;
        }
        return z ? wtb.O0(str2) : wtb.O0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qwb A0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        bw1 bw1Var = this.q1;
        Activity parentActivity = bw1Var != null ? bw1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? ol.B0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = ol.I3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    ue4.g(th, true);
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
        qwb qwbVar = new qwb(parentActivity);
        qwbVar.setScaleType(ImageView.ScaleType.MATRIX);
        qwbVar.setImageBitmap(bitmap2);
        qwbVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        qwbVar.setRadius(0.0f);
        frameLayout.addView(qwbVar, new FrameLayout.LayoutParams(-1, -1));
        return qwbVar;
    }

    public final void B0() {
        if (!E0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = of6.M0(2131752153, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131752154, null);
        alertDialog$Builder.j(of6.M0(2131752156, null), new md(this) { // from class: qf2
            public final /* synthetic */ eg2 b;

            {
                this.b = this;
            }

            @Override // md
            public final void n(pd pdVar2, int i) {
                byte b3 = b;
                eg2 eg2Var = this.b;
                switch (b3) {
                    case 0:
                        eg2Var.z0(false);
                        break;
                    default:
                        eg2Var.dismiss();
                        break;
                }
            }
        });
        final byte b3 = 1;
        alertDialog$Builder.g(of6.M0(2131752155, null), new md(this) { // from class: qf2
            public final /* synthetic */ eg2 b;

            {
                this.b = this;
            }

            @Override // md
            public final void n(pd pdVar2, int i) {
                byte b32 = b3;
                eg2 eg2Var = this.b;
                switch (b32) {
                    case 0:
                        eg2Var.z0(false);
                        break;
                    default:
                        eg2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void C0() {
        try {
            int v0 = wtb.v0(wtb.Fi, this.H0);
            k79 k79Var = this.u1;
            if (k79Var != null && v0 != this.Z1) {
                this.Z1 = v0;
                k79Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            de0 de0Var = this.i1;
            if (de0Var != null) {
                int i = wtb.j5;
                de0Var.a(wtb.v0(i, this.H0));
                de0Var.b(wtb.v0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = wtb.v0(wtb.h5, this.H0);
            if (v02 != this.a2) {
                this.a2 = v02;
                o0(v02);
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void D0() {
        if (this.I || this.D1) {
            return;
        }
        wtb.b = false;
        TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
        h14 h14Var = this.B1.a;
        boolean z = h14Var.a;
        boolean z2 = this.C1;
        zv1 zv1Var = this.n1;
        if (z) {
            zv1Var.q(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            zv1Var.q(h14Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        w22 w22Var = this.N1;
        if (w22Var != null) {
            u32 u32Var = w22Var.x1;
            if (u32Var != null) {
                boolean z3 = this.C1;
                jz0 jz0Var = u32Var.M;
                ((ArrayList) jz0Var.e).clear();
                WallpapersListActivity.A0((ArrayList) jz0Var.e, z3);
                jz0Var.f();
            }
            this.N1.O();
        }
        cg2 cg2Var = this.m1;
        if (cg2Var == null || cg2Var.d == null) {
            return;
        }
        for (int i = 0; i < cg2Var.d.size(); i++) {
            ((dg2) cg2Var.d.get(i)).c = this.C1 ? 1 : 0;
        }
        cg2Var.f();
    }

    public final boolean E0() {
        if (this.B1 == null) {
            return false;
        }
        h14 h14Var = this.L1;
        zub zubVar = h14Var != null ? h14Var.c : null;
        if (zubVar == null) {
            zubVar = zub.d("❌");
        }
        h14 h14Var2 = this.B1.a;
        zub zubVar2 = h14Var2 != null ? h14Var2.c : null;
        if (zubVar2 == null) {
            zubVar2 = zub.d("❌");
        }
        return !zub.a(zubVar, zubVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (this.Q1) {
            return;
        }
        qg2 e = qg2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.Q1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new ag2(this, e), false);
                return;
            }
            bg2 bg2Var = new bg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            pg2 pg2Var = e.f;
            boolean z = currentTimeMillis - pg2Var.b > 7200000;
            if (((ArrayList) pg2Var.d) == null || !pg2Var.c || z) {
                TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
                pg2 pg2Var2 = e.f;
                tl_getUniqueGiftChatThemes.offset = (String) pg2Var2.e;
                tl_getUniqueGiftChatThemes.hash = pg2Var2.a;
                tl_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                uq3 uq3Var = qg2.s;
                Objects.requireNonNull(uq3Var);
                connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new fg2(uq3Var, b), new gg2(e, bg2Var, b));
            }
        }
    }

    public final void G0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        dg2 dg2Var = new dg2((h14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            h14 h14Var = this.n1.f;
            this.L1 = h14Var;
            if (h14Var != null) {
                h14Var.k();
            }
        }
        arrayList2.add(0, dg2Var);
        if (!this.K1) {
            this.B1 = dg2Var;
        }
        h14 h14Var2 = this.L1;
        zub zubVar = h14Var2 != null ? h14Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            h14 h14Var3 = (h14) arrayList.get(i);
            dg2 dg2Var2 = new dg2(h14Var3);
            h14Var3.m(this.a);
            dg2Var2.c = this.C1 ? 1 : 0;
            if (zub.a(h14Var3.c, zubVar)) {
                arrayList2.add(1, dg2Var2);
                z = true;
            } else {
                arrayList2.add(dg2Var2);
            }
            i++;
            z = z;
        }
        h14 h14Var4 = this.L1;
        if (h14Var4 != null && !z) {
            dg2 dg2Var3 = new dg2(h14Var4);
            h14Var4.m(this.a);
            dg2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, dg2Var3);
        }
        cg2 cg2Var = this.m1;
        cg2Var.d = arrayList2;
        cg2Var.f();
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
        h14 h14Var = this.B1.a;
        boolean z = h14Var.a;
        boolean z2 = this.C1;
        zv1 zv1Var = this.n1;
        if (z) {
            zv1Var.q(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            zv1Var.q(h14Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void I0(boolean z) {
        cg2 cg2Var = this.m1;
        ArrayList arrayList = cg2Var.d;
        h14 h14Var = this.L1;
        u86 u86Var = this.s1;
        lc9 lc9Var = this.r1;
        if (h14Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (zub.a(((dg2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (dg2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.F1 = i;
                cg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, cg2Var.d.size() - 1);
                if (z) {
                    lc9Var.C0(min);
                } else {
                    u86Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (dg2) arrayList.get(0);
            cg2Var.E(0);
            if (z) {
                lc9Var.C0(0);
            } else {
                u86Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        if (this.C1 != z) {
            this.C1 = z;
            ej1 ej1Var = this.v1;
            k79 k79Var = this.u1;
            if (z2) {
                k79Var.L(z ? k79Var.e[0] : 0);
                if (ej1Var != null) {
                    ej1Var.d();
                    return;
                }
                return;
            }
            int i = z ? k79Var.e[0] - 1 : 0;
            k79Var.J(i, false, true);
            k79Var.L(i);
            if (ej1Var != null) {
                ej1Var.invalidate();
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
        bw1 bw1Var = this.q1;
        FrameLayout frameLayout = (FrameLayout) bw1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = bw1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        byte b = 26;
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap B0 = ol.B0(window);
            Bitmap B02 = B0 != null ? ol.B0(window2) : null;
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
                    ej1 ej1Var = this.v1;
                    if (bitmap == null) {
                        qwb.a(bitmap, null, ej1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        ej1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        ej1Var.setAlpha(1.0f);
                    }
                    ej1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (ej1Var.getMeasuredWidth() / 2.0f) + r3[c];
                    float measuredHeight = (ej1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    ry1 ry1Var = qwb.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    qwb qwbVar = new qwb(getContext());
                    qwbVar.setScaleType(ImageView.ScaleType.MATRIX);
                    qwbVar.setImageBitmap(bitmap);
                    qwbVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.u1.getColorFilter();
                    qwbVar.n = ej1Var;
                    qwbVar.r = colorFilter;
                    qwbVar.setRadius(!z ? 0.0f : sqrt);
                    this.G1 = qwbVar;
                    qwbVar.setOnTouchListener(new d12((byte) 4));
                    this.H1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.I1 = ofFloat;
                    ofFloat.addUpdateListener(new sf2(this, qwbVar, sqrt, z));
                    this.I1.addListener(new z81(this, b));
                    this.I1.setDuration(400L);
                    this.I1.setInterpolator(fv3.e);
                    this.I1.start();
                    frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
                    ol.d3(new wgc((byte) 12, this, z));
                }
                B0.recycle();
            }
        }
        c = 0;
        bitmap = null;
        ej1 ej1Var2 = this.v1;
        if (bitmap == null) {
        }
        ej1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (ej1Var2.getMeasuredWidth() / 2.0f) + r3[c];
        float measuredHeight2 = (ej1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        ry1 ry1Var2 = qwb.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        qwb qwbVar2 = new qwb(getContext());
        qwbVar2.setScaleType(ImageView.ScaleType.MATRIX);
        qwbVar2.setImageBitmap(bitmap);
        qwbVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.u1.getColorFilter();
        qwbVar2.n = ej1Var2;
        qwbVar2.r = colorFilter2;
        qwbVar2.setRadius(!z ? 0.0f : sqrt2);
        this.G1 = qwbVar2;
        qwbVar2.setOnTouchListener(new d12((byte) 4));
        this.H1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I1 = ofFloat2;
        ofFloat2.addUpdateListener(new sf2(this, qwbVar2, sqrt2, z));
        this.I1.addListener(new z81(this, b));
        this.I1.setDuration(400L);
        this.I1.setInterpolator(fv3.e);
        this.I1.start();
        frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
        ol.d3(new wgc((byte) 12, this, z));
    }

    public final void L0(mwb mwbVar) {
        yg0 yg0Var = new yg0();
        yg0Var.a = true;
        bw1 bw1Var = this.q1;
        mwbVar.a.a = bw1Var.getResourceProvider();
        mwbVar.r1 = new yf2(this);
        yg0Var.c = new rc((byte) 24);
        yg0Var.d = new nf2(this, (byte) 5);
        yg0Var.b = new nf2(this, (byte) 6);
        yg0Var.e = true;
        this.M1 = mwbVar;
        bw1Var.showAsSheet(mwbVar, yg0Var);
    }

    public final void N0(vtb vtbVar) {
        if (vtbVar == null || vtbVar == wtb.I) {
            return;
        }
        this.X1 = true;
        try {
            ds7.e().k(ds7.w4, vtbVar, Boolean.FALSE, null, -1);
        } finally {
            this.X1 = false;
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            uub.X(textView, wtb.p5, this.H0);
            int M = ol.M(6.0f);
            int i = wtb.Fi;
            int o = lo2.o(wtb.v0(i, this.H0), 76);
            eg0 i0 = wtb.i0(M, M, M, M, 0, o, o);
            qub g = uub.g(i, 76);
            rtb rtbVar = this.H0;
            textView.setBackground(i0);
            uub.j(textView, i0, null, g, rtbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = wtb.p7;
            uub.X(textView2, i2, this.H0);
            int M2 = ol.M(6.0f);
            int o2 = lo2.o(wtb.v0(i2, this.H0), 76);
            eg0 i02 = wtb.i0(M2, M2, M2, M2, 0, o2, o2);
            qub g2 = uub.g(i2, 76);
            rtb rtbVar2 = this.H0;
            textView2.setBackground(i02);
            uub.j(textView2, i02, null, g2, rtbVar2);
        }
        int i3 = wtb.j5;
        eg0 f0 = wtb.f0(lo2.o(wtb.v0(i3, this.H0), 30), 1, -1);
        qub g3 = uub.g(i3, 30);
        rtb rtbVar3 = this.H0;
        ImageView imageView = this.h1;
        uub.R(imageView, f0, null, g3, rtbVar3);
        int v0 = wtb.v0(i3, this.H0);
        de0 de0Var = this.i1;
        de0Var.a(v0);
        de0Var.b(wtb.v0(i3, this.H0));
        imageView.invalidate();
        int i4 = wtb.Fi;
        uub.R(this.v1, wtb.f0(lo2.o(wtb.v0(i4, this.H0), 30), 1, -1), null, uub.g(i4, 30), this.H0);
        int i5 = wtb.m5;
        rtb rtbVar4 = this.H0;
        TextView textView3 = this.A1;
        uub.X(textView3, i5, rtbVar4);
        int M3 = ol.M(6.0f);
        int o3 = lo2.o(wtb.v0(i4, this.H0), 76);
        uub.R(textView3, wtb.i0(M3, M3, M3, M3, 0, o3, o3), null, uub.g(i4, 76), this.H0);
    }

    @Override // ky0
    public final ArrayList P() {
        rf2 rf2Var = new rf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof mwb) {
                arrayList.addAll(((mwb) eVar).U0());
                return arrayList;
            }
        }
        w22 w22Var = this.N1;
        if (w22Var != null) {
            arrayList.addAll(w22Var.h());
        }
        int i = 0;
        arrayList.add(new wub((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, rf2Var, wtb.h5));
        int i2 = wtb.Fi;
        View view = this.x1;
        arrayList.add(new wub(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wub) obj).n = this.n1;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, un] */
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
        h14 h14Var;
        bw1 bw1Var = this.q1;
        TLRPC.Chat chat = bw1Var.e;
        byte b = 0;
        if (chat != null && !this.S1 && !this.T1 && this.U1 == null) {
            this.S1 = true;
            bw1Var.getMessagesController().G0().a(bw1Var.a(), new of2(this, b));
        }
        boolean z4 = this.K1;
        kn4 kn4Var = this.t1;
        de0 de0Var = this.i1;
        TextView textView = this.k1;
        ?? r10 = this.z1;
        TextView textView2 = this.j1;
        TextView textView3 = this.A1;
        View view = this.x1;
        un unVar = this.y1;
        if (!z4) {
            de0Var.c(z, 1.0f);
            view.setEnabled(false);
            ol.U3(textView3, false, 0.9f, false, z);
            ol.U3(textView2, false, 0.9f, false, z);
            ol.U3(view, false, 1.0f, false, z);
            ol.U3(unVar, false, 0.9f, false, z);
            ol.U3(r10, false, 0.9f, false, z);
            ol.U3(textView, false, 0.9f, false, z);
            ol.U3(kn4Var, true, 1.0f, true, z);
            return;
        }
        ol.U3(kn4Var, false, 1.0f, true, z);
        if (!E0()) {
            de0Var.c(z, 1.0f);
            view.setEnabled(false);
            ol.U3(textView3, true, 0.9f, false, z);
            ol.U3(textView2, true, 0.9f, false, z);
            ol.U3(view, false, 1.0f, false, z);
            ol.U3(unVar, false, 0.9f, false, z);
            ol.U3(r10, false, 0.9f, false, z);
            ol.U3(textView, false, 0.9f, false, z);
            return;
        }
        de0Var.c(z, 0.0f);
        view.setEnabled(true);
        dg2 dg2Var = this.B1;
        if (dg2Var == null || (h14Var = dg2Var.a) == null || !h14Var.a) {
            unVar.setText(of6.M0(2131752204, null));
            if (chat != null && (tL_premium_boostsStatus = this.U1) != null && tL_premium_boostsStatus.level < bw1Var.getMessagesController().l4.p2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                mo2 mo2Var = this.R1;
                if (mo2Var == null) {
                    mo2Var = new mo2(R.drawable.mini_switch_lock, 0);
                    this.R1 = mo2Var;
                    mo2Var.n = 1;
                }
                spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.G(bw1Var.getMessagesController().l4.p2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || unVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.W1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.W1 = null;
                }
                if (z3) {
                    this.V1 = z2 ? 1.0f : 0.0f;
                    unVar.setTranslationY((-ol.M(7.0f)) * this.V1);
                } else {
                    float f = this.V1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.W1 = ofFloat;
                    ofFloat.addUpdateListener(new gt1(this, (byte) 13));
                    this.W1.addListener(new y7((byte) 20, (Object) this, z2));
                    this.W1.start();
                }
                ol.U3(textView3, false, 0.9f, false, z);
                ol.U3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                ol.U3(view, z5, 1.0f, false, z);
                ol.U3(unVar, z5, 0.9f, false, z);
                ol.T3(r10, z2, 0.9f, false, 0.7f, z, null);
                ol.U3(textView, z5, 0.9f, false, z);
            }
        } else {
            unVar.setText(of6.M0(2131752171, null));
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
        ol.U3(textView3, false, 0.9f, false, z);
        ol.U3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        ol.U3(view, z52, 1.0f, false, z);
        ol.U3(unVar, z52, 0.9f, false, z);
        ol.T3(r10, z2, 0.9f, false, 0.7f, z, null);
        ol.U3(textView, z52, 0.9f, false, z);
    }

    @Override // ky0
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

    @Override // ky0
    public final void a0(float f) {
        fk5 fk5Var = this.J1;
        if (fk5Var != null) {
            fk5Var.a();
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.l4) {
            ds7.f(this.a).d(new nf2(this, (byte) 0));
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        ds7.e().n(this, ds7.l4);
        super.dismiss();
        this.q1.getClass();
        boolean z = this.D1;
        boolean z2 = this.p1;
        qwb A0 = (z || this.C1 == z2) ? null : A0();
        if (!this.D1) {
            zv1 zv1Var = this.n1;
            TLRPC.WallPaper wallPaper = zv1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            zv1Var.q(this.o1, wallPaper, A0 == null, Boolean.valueOf(z2), false);
        }
        if (this.C1 != z2) {
            vtb y0 = wtb.I.o() == z2 ? wtb.I : y0(z2);
            if (this.Y1) {
                N0(y0);
            } else {
                wtb.t(y0, false, z2);
            }
        }
        this.Y1 = false;
        M0(A0);
    }

    @Override // ky0
    public final void l0() {
        int v0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.E0 != -1 || this.F0 == (v0 = wtb.v0(wtb.i5, this.H0))) {
                return;
            }
            this.F0 = v0;
            ol.p3(this, v0, false, null);
            ol.j3(this, ((double) ol.B(v0)) > 0.721d);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        B0();
    }

    @Override // ky0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        qg2 e = qg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ds7.e().b(this, ds7.l4);
        this.D1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            F0();
        } else {
            G0(e.d(7));
        }
        if (this.q1.i() == null || lka.Z0 <= 0 || this.q1.i().self) {
            return;
        }
        lka.Z0--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", lka.Z0).apply();
        fk5 fk5Var = new fk5(9, this.q1.getResourceProvider(), getContext(), false);
        this.J1 = fk5Var;
        fk5Var.setVisibility(4);
        this.J1.setShowingDuration(5000L);
        this.J1.setBottomOffset(-ol.M(8.0f));
        boolean z = this.C1;
        fk5 fk5Var2 = this.J1;
        if (z) {
            fk5Var2.setText(ol.T2(of6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
        } else {
            fk5Var2.setText(ol.T2(of6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
        }
        ol.e3(new nf2(this, b), 1500L);
        this.c.addView(this.J1, sye.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // ky0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.i5));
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
        bw1 bw1Var = this.q1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < bw1Var.getMessagesController().l4.p2.f()) {
            bw1Var.getMessagesController().G0().b(bw1Var.a(), this.U1, new of2(this, b));
            return;
        }
        h14 h14Var = this.B1.a;
        t31 t31Var = null;
        if (h14Var != this.L1) {
            TLRPC.ChatTheme chatTheme2 = !h14Var.a ? h14Var.d : null;
            if (h14Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) qg2.e(h14Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) h14Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = h14Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                qj.k0(getContext(), this.H0, this.a, tL_starGiftUnique, j, new nf2(this, b));
                                return;
                            }
                            qg2.e(this.a).a(bw1Var.a(), false, false);
                            qg2.e(this.a).q(bw1Var.a(), zub.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
                            boolean z4 = this.C1;
                            boolean z5 = this.p1;
                            qwb A0 = z4 != z5 ? A0() : null;
                            z2 = h14Var.a;
                            zv1 zv1Var = this.n1;
                            if (z2) {
                                c = 0;
                                zv1Var.q(null, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                zv1Var.q(h14Var, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            }
                            M0(A0);
                            this.D1 = true;
                            i = bw1Var.i();
                            if (i != null && !i.self) {
                                z3 = h14Var.a;
                                f9b f9bVar = new f9b(getContext(), null, 1, -1, h14Var.e(), bw1Var.getResourceProvider());
                                f9bVar.c.setVisibility(8);
                                String str = i.first_name;
                                TextView textView = f9bVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    cn9.r("ThemeAlsoAppliedForHint", null, 2131743828, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    cn9.r("ThemeAlsoDisabledForHint", null, 2131743827, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                t31Var = t31.g(bw1Var, f9bVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    qg2.e(this.a).a(bw1Var.a(), false, false);
                    qg2.e(this.a).q(bw1Var.a(), zub.c(chatTheme2), chatTheme2, true);
                    if (E0()) {
                    }
                    boolean z42 = this.C1;
                    boolean z52 = this.p1;
                    if (z42 != z52) {
                    }
                    z2 = h14Var.a;
                    zv1 zv1Var2 = this.n1;
                    if (z2) {
                    }
                    M0(A0);
                    this.D1 = true;
                    i = bw1Var.i();
                    if (i != null) {
                        z3 = h14Var.a;
                        f9b f9bVar2 = new f9b(getContext(), null, 1, -1, h14Var.e(), bw1Var.getResourceProvider());
                        f9bVar2.c.setVisibility(8);
                        String str2 = i.first_name;
                        TextView textView2 = f9bVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        t31Var = t31.g(bw1Var, f9bVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = h14Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            qg2.e(this.a).a(bw1Var.a(), false, false);
            qg2.e(this.a).q(bw1Var.a(), zub.c(chatTheme2), chatTheme2, true);
            if (E0()) {
            }
            boolean z422 = this.C1;
            boolean z522 = this.p1;
            if (z422 != z522) {
            }
            z2 = h14Var.a;
            zv1 zv1Var22 = this.n1;
            if (z2) {
            }
            M0(A0);
            this.D1 = true;
            i = bw1Var.i();
            if (i != null) {
            }
        }
        dismiss();
        if (t31Var != null) {
            t31Var.j();
        }
    }
}
