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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rf2 extends yx0 implements kr7 {
    public static final /* synthetic */ int b2 = 0;
    public final TextView A1;
    public qf2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public yvb G1;
    public float H1;
    public ValueAnimator I1;
    public lj5 J1;
    public boolean K1;
    public m04 L1;
    public e M1;
    public j22 N1;
    public rt O1;
    public hn P1;
    public boolean Q1;
    public zn2 R1;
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
    public final qd0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final pf2 m1;
    public final mv1 n1;
    public final m04 o1;
    public final boolean p1;
    public final ov1 q1;
    public final ub9 r1;
    public final a86 s1;
    public final rm4 t1;
    public final t69 u1;
    public final ri1 v1;
    public final mf2 w1;
    public final View x1;
    public final hn y1;
    public final hn z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf2(ov1 ov1Var, mv1 mv1Var) {
        super(1, (atb) mv1Var, (Context) ov1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = ov1Var;
        this.n1 = mv1Var;
        this.o1 = mv1Var.f;
        this.l1 = mv1Var.g;
        this.p1 = etb.I.o();
        pf2 pf2Var = new pf2(this.a, ov1Var.a(), mv1Var, 0);
        this.m1 = pf2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = etb.i5;
            this.F0 = etb.v0(i, this.H0);
            gl.p3(this, etb.v0(i, this.H0), false, null);
            gl.j3(this, ((double) gl.B(this.F0)) > 0.721d);
        } else {
            I(etb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(ue6.M0(2131745366, null));
        nf4.x(textView, etb.j5, this.H0, 1, 20.0f);
        textView.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = gl.M(10.0f);
        imageView.setPadding(M, M, M, M);
        qd0 qd0Var = new qd0(false);
        this.i1 = qd0Var;
        imageView.setImageDrawable(qd0Var);
        imageView.setOnClickListener(new cf2(this, b));
        frameLayout.addView(imageView, vxe.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, vxe.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = etb.Fi;
        int v0 = etb.v0(i2, this.H0);
        int M2 = gl.M(28.0f);
        t69 t69Var = new t69(R.raw.sun_outline, M2, M2, false, null);
        this.u1 = t69Var;
        this.C1 = !etb.I.o();
        J0(etb.I.o(), false);
        t69Var.E(true);
        t69Var.h = true;
        this.Z1 = v0;
        t69Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        ri1 ri1Var = new ri1((byte) 1, getContext(), this);
        this.v1 = ri1Var;
        ri1Var.setAnimation(t69Var);
        ri1Var.setScaleType(ImageView.ScaleType.CENTER);
        ri1Var.setOnClickListener(new cf2(this, (byte) 2));
        frameLayout.addView(ri1Var, vxe.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new mf2(getContext());
        ub9 ub9Var = new ub9(getContext(), null);
        this.r1 = ub9Var;
        ub9Var.setAdapter(pf2Var);
        ub9Var.setDrawSelection(false);
        ub9Var.setClipChildren(false);
        ub9Var.setClipToPadding(false);
        ub9Var.setHasFixedSize(true);
        ub9Var.setItemAnimator(null);
        ub9Var.setNestedScrollingEnabled(false);
        getContext();
        a86 a86Var = new a86(0, false);
        this.s1 = a86Var;
        ub9Var.setLayoutManager(a86Var);
        ub9Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        ub9Var.setOnItemClickListener(new u(this, (byte) 12));
        ub9Var.setOnScrollListener(new y(this, (byte) 27));
        rm4 rm4Var = new rm4(getContext(), this.H0);
        this.t1 = rm4Var;
        rm4Var.setViewType(14);
        rm4Var.setVisibility(0);
        frameLayout.addView(rm4Var, vxe.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ub9Var, vxe.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = gl.M(6.0f);
        int v02 = etb.v0(i2, this.H0);
        int i3 = etb.Hi;
        int v03 = etb.v0(i3, this.H0);
        Drawable i0 = etb.i0(M3, M3, M3, M3, v02, v03, v03);
        ytb M4 = cub.M(i2);
        ytb M5 = cub.M(i3);
        atb atbVar = this.H0;
        view.setBackground(i0);
        cub.j(view, i0, M4, M5, atbVar);
        view.setOnClickListener(new cf2(this, (byte) 3));
        frameLayout.addView(view, vxe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(ue6.M0(2131752095, null));
        } else {
            textView2.setText(ue6.M0(2131752097, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, vxe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        hn hnVar = new hn(getContext(), true, true, true);
        this.y1 = hnVar;
        hnVar.getDrawable().q(true);
        hnVar.n = false;
        hnVar.setGravity(17);
        int i4 = etb.Ji;
        cub.U(hnVar, i4, this.H0);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        frameLayout.addView(hnVar, vxe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        hn hnVar2 = new hn(getContext(), true, true, true);
        this.z1 = hnVar2;
        hnVar2.getDrawable().q(true);
        hnVar2.n = false;
        hnVar2.setGravity(17);
        cub.U(hnVar2, i4, this.H0);
        hnVar2.setTextSize(gl.M(12.0f));
        hnVar2.setAlpha(0.0f);
        hnVar2.setTranslationY(gl.M(11.0f));
        frameLayout.addView(hnVar2, vxe.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(ue6.M0(2131745799, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new fc1((Object) this, (Object) ov1Var, (byte) 20));
            frameLayout.addView(textView3, vxe.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (ov1Var.i() != null) {
                str = rgc.k(ov1Var.i(), true);
            } else {
                TLRPC.Chat chat = ov1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(ue6.a0("ChatThemeApplyHint", null, 2131752163, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, vxe.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(yvb yvbVar) {
        if (yvbVar == null) {
            return;
        }
        float width = yvbVar.getWidth() / 2.0f;
        float width2 = yvbVar.getWidth();
        float height = yvbVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(yvbVar, yvb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(lu3.e);
        ofFloat.addListener(new n81((Object) yvbVar, (byte) 27));
        ofFloat.start();
    }

    public static dtb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (etb.O0(string) != null && !etb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (etb.O0(string2) != null && etb.O0(string2).o()) {
            str2 = string2;
        }
        return z ? etb.O0(str2) : etb.O0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yvb A0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        ov1 ov1Var = this.q1;
        Activity parentActivity = ov1Var != null ? ov1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? gl.B0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = gl.I3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    zd4.g(th, true);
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
        yvb yvbVar = new yvb(parentActivity);
        yvbVar.setScaleType(ImageView.ScaleType.MATRIX);
        yvbVar.setImageBitmap(bitmap2);
        yvbVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        yvbVar.setRadius(0.0f);
        frameLayout.addView(yvbVar, new FrameLayout.LayoutParams(-1, -1));
        return yvbVar;
    }

    public final void B0() {
        if (!E0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = ue6.M0(2131752153, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131752154, null);
        alertDialog$Builder.j(ue6.M0(2131752156, null), new ed(this) { // from class: df2
            public final /* synthetic */ rf2 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void r(hd hdVar2, int i) {
                byte b3 = b;
                rf2 rf2Var = this.b;
                switch (b3) {
                    case 0:
                        rf2Var.z0(false);
                        break;
                    default:
                        rf2Var.dismiss();
                        break;
                }
            }
        });
        final byte b3 = 1;
        alertDialog$Builder.g(ue6.M0(2131752155, null), new ed(this) { // from class: df2
            public final /* synthetic */ rf2 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void r(hd hdVar2, int i) {
                byte b32 = b3;
                rf2 rf2Var = this.b;
                switch (b32) {
                    case 0:
                        rf2Var.z0(false);
                        break;
                    default:
                        rf2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void C0() {
        try {
            int v0 = etb.v0(etb.Fi, this.H0);
            t69 t69Var = this.u1;
            if (t69Var != null && v0 != this.Z1) {
                this.Z1 = v0;
                t69Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            qd0 qd0Var = this.i1;
            if (qd0Var != null) {
                int i = etb.j5;
                qd0Var.a(etb.v0(i, this.H0));
                qd0Var.b(etb.v0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = etb.v0(etb.h5, this.H0);
            if (v02 != this.a2) {
                this.a2 = v02;
                o0(v02);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void D0() {
        if (this.I || this.D1) {
            return;
        }
        etb.b = false;
        TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
        m04 m04Var = this.B1.a;
        boolean z = m04Var.a;
        boolean z2 = this.C1;
        mv1 mv1Var = this.n1;
        if (z) {
            mv1Var.q(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            mv1Var.q(m04Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        j22 j22Var = this.N1;
        if (j22Var != null) {
            h32 h32Var = j22Var.x1;
            if (h32Var != null) {
                boolean z3 = this.C1;
                xy0 xy0Var = h32Var.M;
                ((ArrayList) xy0Var.e).clear();
                WallpapersListActivity.A0((ArrayList) xy0Var.e, z3);
                xy0Var.f();
            }
            this.N1.O();
        }
        pf2 pf2Var = this.m1;
        if (pf2Var == null || pf2Var.d == null) {
            return;
        }
        for (int i = 0; i < pf2Var.d.size(); i++) {
            ((qf2) pf2Var.d.get(i)).c = this.C1 ? 1 : 0;
        }
        pf2Var.f();
    }

    public final boolean E0() {
        if (this.B1 == null) {
            return false;
        }
        m04 m04Var = this.L1;
        hub hubVar = m04Var != null ? m04Var.c : null;
        if (hubVar == null) {
            hubVar = hub.d("❌");
        }
        m04 m04Var2 = this.B1.a;
        hub hubVar2 = m04Var2 != null ? m04Var2.c : null;
        if (hubVar2 == null) {
            hubVar2 = hub.d("❌");
        }
        return !hub.a(hubVar, hubVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (this.Q1) {
            return;
        }
        dg2 e = dg2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.Q1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new nf2(this, e), false);
                return;
            }
            of2 of2Var = new of2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            cg2 cg2Var = e.f;
            boolean z = currentTimeMillis - cg2Var.b > 7200000;
            if (((ArrayList) cg2Var.d) == null || !cg2Var.c || z) {
                TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
                cg2 cg2Var2 = e.f;
                tl_getUniqueGiftChatThemes.offset = (String) cg2Var2.e;
                tl_getUniqueGiftChatThemes.hash = cg2Var2.a;
                tl_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                zp3 zp3Var = dg2.s;
                Objects.requireNonNull(zp3Var);
                connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new sf2(zp3Var, b), new tf2(e, of2Var, b));
            }
        }
    }

    public final void G0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        qf2 qf2Var = new qf2((m04) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            m04 m04Var = this.n1.f;
            this.L1 = m04Var;
            if (m04Var != null) {
                m04Var.k();
            }
        }
        arrayList2.add(0, qf2Var);
        if (!this.K1) {
            this.B1 = qf2Var;
        }
        m04 m04Var2 = this.L1;
        hub hubVar = m04Var2 != null ? m04Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            m04 m04Var3 = (m04) arrayList.get(i);
            qf2 qf2Var2 = new qf2(m04Var3);
            m04Var3.m(this.a);
            qf2Var2.c = this.C1 ? 1 : 0;
            if (hub.a(m04Var3.c, hubVar)) {
                arrayList2.add(1, qf2Var2);
                z = true;
            } else {
                arrayList2.add(qf2Var2);
            }
            i++;
            z = z;
        }
        m04 m04Var4 = this.L1;
        if (m04Var4 != null && !z) {
            qf2 qf2Var3 = new qf2(m04Var4);
            m04Var4.m(this.a);
            qf2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, qf2Var3);
        }
        pf2 pf2Var = this.m1;
        pf2Var.d = arrayList2;
        pf2Var.f();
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
        m04 m04Var = this.B1.a;
        boolean z = m04Var.a;
        boolean z2 = this.C1;
        mv1 mv1Var = this.n1;
        if (z) {
            mv1Var.q(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            mv1Var.q(m04Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void I0(boolean z) {
        pf2 pf2Var = this.m1;
        ArrayList arrayList = pf2Var.d;
        m04 m04Var = this.L1;
        a86 a86Var = this.s1;
        ub9 ub9Var = this.r1;
        if (m04Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (hub.a(((qf2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (qf2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.F1 = i;
                pf2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, pf2Var.d.size() - 1);
                if (z) {
                    ub9Var.C0(min);
                } else {
                    a86Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (qf2) arrayList.get(0);
            pf2Var.E(0);
            if (z) {
                ub9Var.C0(0);
            } else {
                a86Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        if (this.C1 != z) {
            this.C1 = z;
            ri1 ri1Var = this.v1;
            t69 t69Var = this.u1;
            if (z2) {
                t69Var.K(z ? t69Var.e[0] : 0);
                if (ri1Var != null) {
                    ri1Var.d();
                    return;
                }
                return;
            }
            int i = z ? t69Var.e[0] - 1 : 0;
            t69Var.I(i, false, true);
            t69Var.K(i);
            if (ri1Var != null) {
                ri1Var.invalidate();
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
        ov1 ov1Var = this.q1;
        FrameLayout frameLayout = (FrameLayout) ov1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = ov1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        byte b = 26;
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap B0 = gl.B0(window);
            Bitmap B02 = B0 != null ? gl.B0(window2) : null;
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
                    ri1 ri1Var = this.v1;
                    if (bitmap == null) {
                        yvb.a(bitmap, null, ri1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        ri1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        ri1Var.setAlpha(1.0f);
                    }
                    ri1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (ri1Var.getMeasuredWidth() / 2.0f) + r3[c];
                    float measuredHeight = (ri1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    ey1 ey1Var = yvb.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    yvb yvbVar = new yvb(getContext());
                    yvbVar.setScaleType(ImageView.ScaleType.MATRIX);
                    yvbVar.setImageBitmap(bitmap);
                    yvbVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.u1.getColorFilter();
                    yvbVar.n = ri1Var;
                    yvbVar.r = colorFilter;
                    yvbVar.setRadius(!z ? 0.0f : sqrt);
                    this.G1 = yvbVar;
                    yvbVar.setOnTouchListener(new q02((byte) 4));
                    this.H1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.I1 = ofFloat;
                    ofFloat.addUpdateListener(new ff2(this, yvbVar, sqrt, z));
                    this.I1.addListener(new n81(this, b));
                    this.I1.setDuration(400L);
                    this.I1.setInterpolator(lu3.e);
                    this.I1.start();
                    frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
                    gl.d3(new cgc((byte) 12, this, z));
                }
                B0.recycle();
            }
        }
        c = 0;
        bitmap = null;
        ri1 ri1Var2 = this.v1;
        if (bitmap == null) {
        }
        ri1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (ri1Var2.getMeasuredWidth() / 2.0f) + r3[c];
        float measuredHeight2 = (ri1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        ey1 ey1Var2 = yvb.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        yvb yvbVar2 = new yvb(getContext());
        yvbVar2.setScaleType(ImageView.ScaleType.MATRIX);
        yvbVar2.setImageBitmap(bitmap);
        yvbVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.u1.getColorFilter();
        yvbVar2.n = ri1Var2;
        yvbVar2.r = colorFilter2;
        yvbVar2.setRadius(!z ? 0.0f : sqrt2);
        this.G1 = yvbVar2;
        yvbVar2.setOnTouchListener(new q02((byte) 4));
        this.H1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I1 = ofFloat2;
        ofFloat2.addUpdateListener(new ff2(this, yvbVar2, sqrt2, z));
        this.I1.addListener(new n81(this, b));
        this.I1.setDuration(400L);
        this.I1.setInterpolator(lu3.e);
        this.I1.start();
        frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
        gl.d3(new cgc((byte) 12, this, z));
    }

    public final void L0(uvb uvbVar) {
        lg0 lg0Var = new lg0();
        lg0Var.a = true;
        ov1 ov1Var = this.q1;
        uvbVar.a.a = ov1Var.getResourceProvider();
        uvbVar.r1 = new lf2(this);
        lg0Var.c = new jc((byte) 24);
        lg0Var.d = new af2(this, (byte) 5);
        lg0Var.b = new af2(this, (byte) 6);
        lg0Var.e = true;
        this.M1 = uvbVar;
        ov1Var.showAsSheet(uvbVar, lg0Var);
    }

    public final void N0(dtb dtbVar) {
        if (dtbVar == null || dtbVar == etb.I) {
            return;
        }
        this.X1 = true;
        try {
            or7.e().k(or7.w4, dtbVar, Boolean.FALSE, null, -1);
        } finally {
            this.X1 = false;
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            cub.X(textView, etb.p5, this.H0);
            int M = gl.M(6.0f);
            int i = etb.Fi;
            int o = yn2.o(etb.v0(i, this.H0), 76);
            rf0 i0 = etb.i0(M, M, M, M, 0, o, o);
            ytb g = cub.g(i, 76);
            atb atbVar = this.H0;
            textView.setBackground(i0);
            cub.j(textView, i0, null, g, atbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = etb.p7;
            cub.X(textView2, i2, this.H0);
            int M2 = gl.M(6.0f);
            int o2 = yn2.o(etb.v0(i2, this.H0), 76);
            rf0 i02 = etb.i0(M2, M2, M2, M2, 0, o2, o2);
            ytb g2 = cub.g(i2, 76);
            atb atbVar2 = this.H0;
            textView2.setBackground(i02);
            cub.j(textView2, i02, null, g2, atbVar2);
        }
        int i3 = etb.j5;
        rf0 f0 = etb.f0(yn2.o(etb.v0(i3, this.H0), 30), 1, -1);
        ytb g3 = cub.g(i3, 30);
        atb atbVar3 = this.H0;
        ImageView imageView = this.h1;
        cub.R(imageView, f0, null, g3, atbVar3);
        int v0 = etb.v0(i3, this.H0);
        qd0 qd0Var = this.i1;
        qd0Var.a(v0);
        qd0Var.b(etb.v0(i3, this.H0));
        imageView.invalidate();
        int i4 = etb.Fi;
        cub.R(this.v1, etb.f0(yn2.o(etb.v0(i4, this.H0), 30), 1, -1), null, cub.g(i4, 30), this.H0);
        int i5 = etb.m5;
        atb atbVar4 = this.H0;
        TextView textView3 = this.A1;
        cub.X(textView3, i5, atbVar4);
        int M3 = gl.M(6.0f);
        int o3 = yn2.o(etb.v0(i4, this.H0), 76);
        cub.R(textView3, etb.i0(M3, M3, M3, M3, 0, o3, o3), null, cub.g(i4, 76), this.H0);
    }

    @Override // yx0
    public final ArrayList P() {
        ef2 ef2Var = new ef2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof uvb) {
                arrayList.addAll(((uvb) eVar).U0());
                return arrayList;
            }
        }
        j22 j22Var = this.N1;
        if (j22Var != null) {
            arrayList.addAll(j22Var.h());
        }
        int i = 0;
        arrayList.add(new eub((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, ef2Var, etb.h5));
        int i2 = etb.Fi;
        View view = this.x1;
        arrayList.add(new eub(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((eub) obj).n = this.n1;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, hn] */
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
        m04 m04Var;
        ov1 ov1Var = this.q1;
        TLRPC.Chat chat = ov1Var.e;
        byte b = 0;
        if (chat != null && !this.S1 && !this.T1 && this.U1 == null) {
            this.S1 = true;
            ov1Var.getMessagesController().G0().a(ov1Var.a(), new bf2(this, b));
        }
        boolean z4 = this.K1;
        rm4 rm4Var = this.t1;
        qd0 qd0Var = this.i1;
        TextView textView = this.k1;
        ?? r10 = this.z1;
        TextView textView2 = this.j1;
        TextView textView3 = this.A1;
        View view = this.x1;
        hn hnVar = this.y1;
        if (!z4) {
            qd0Var.c(z, 1.0f);
            view.setEnabled(false);
            gl.U3(textView3, false, 0.9f, false, z);
            gl.U3(textView2, false, 0.9f, false, z);
            gl.U3(view, false, 1.0f, false, z);
            gl.U3(hnVar, false, 0.9f, false, z);
            gl.U3(r10, false, 0.9f, false, z);
            gl.U3(textView, false, 0.9f, false, z);
            gl.U3(rm4Var, true, 1.0f, true, z);
            return;
        }
        gl.U3(rm4Var, false, 1.0f, true, z);
        if (!E0()) {
            qd0Var.c(z, 1.0f);
            view.setEnabled(false);
            gl.U3(textView3, true, 0.9f, false, z);
            gl.U3(textView2, true, 0.9f, false, z);
            gl.U3(view, false, 1.0f, false, z);
            gl.U3(hnVar, false, 0.9f, false, z);
            gl.U3(r10, false, 0.9f, false, z);
            gl.U3(textView, false, 0.9f, false, z);
            return;
        }
        qd0Var.c(z, 0.0f);
        view.setEnabled(true);
        qf2 qf2Var = this.B1;
        if (qf2Var == null || (m04Var = qf2Var.a) == null || !m04Var.a) {
            hnVar.setText(ue6.M0(2131752204, null));
            if (chat != null && (tL_premium_boostsStatus = this.U1) != null && tL_premium_boostsStatus.level < ov1Var.getMessagesController().l4.o2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                zn2 zn2Var = this.R1;
                if (zn2Var == null) {
                    zn2Var = new zn2(R.drawable.mini_switch_lock, 0);
                    this.R1 = zn2Var;
                    zn2Var.n = 1;
                }
                spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.G(ov1Var.getMessagesController().l4.o2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || hnVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.W1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.W1 = null;
                }
                if (z3) {
                    this.V1 = z2 ? 1.0f : 0.0f;
                    hnVar.setTranslationY((-gl.M(7.0f)) * this.V1);
                } else {
                    float f = this.V1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.W1 = ofFloat;
                    ofFloat.addUpdateListener(new ts1(this, (byte) 13));
                    this.W1.addListener(new y7((byte) 20, (Object) this, z2));
                    this.W1.start();
                }
                gl.U3(textView3, false, 0.9f, false, z);
                gl.U3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                gl.U3(view, z5, 1.0f, false, z);
                gl.U3(hnVar, z5, 0.9f, false, z);
                gl.T3(r10, z2, 0.9f, false, 0.7f, z, null);
                gl.U3(textView, z5, 0.9f, false, z);
            }
        } else {
            hnVar.setText(ue6.M0(2131752171, null));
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
        gl.U3(textView3, false, 0.9f, false, z);
        gl.U3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        gl.U3(view, z52, 1.0f, false, z);
        gl.U3(hnVar, z52, 0.9f, false, z);
        gl.T3(r10, z2, 0.9f, false, 0.7f, z, null);
        gl.U3(textView, z52, 0.9f, false, z);
    }

    @Override // yx0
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

    @Override // yx0
    public final void a0(float f) {
        lj5 lj5Var = this.J1;
        if (lj5Var != null) {
            lj5Var.a();
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.l4) {
            or7.f(this.a).d(new af2(this, (byte) 0));
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        or7.e().n(this, or7.l4);
        super.dismiss();
        this.q1.getClass();
        boolean z = this.D1;
        boolean z2 = this.p1;
        yvb A0 = (z || this.C1 == z2) ? null : A0();
        if (!this.D1) {
            mv1 mv1Var = this.n1;
            TLRPC.WallPaper wallPaper = mv1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            mv1Var.q(this.o1, wallPaper, A0 == null, Boolean.valueOf(z2), false);
        }
        if (this.C1 != z2) {
            dtb y0 = etb.I.o() == z2 ? etb.I : y0(z2);
            if (this.Y1) {
                N0(y0);
            } else {
                etb.t(y0, false, z2);
            }
        }
        this.Y1 = false;
        M0(A0);
    }

    @Override // yx0
    public final void l0() {
        int v0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.E0 != -1 || this.F0 == (v0 = etb.v0(etb.i5, this.H0))) {
                return;
            }
            this.F0 = v0;
            gl.p3(this, v0, false, null);
            gl.j3(this, ((double) gl.B(v0)) > 0.721d);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        B0();
    }

    @Override // yx0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        dg2 e = dg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        or7.e().b(this, or7.l4);
        this.D1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            F0();
        } else {
            G0(e.d(7));
        }
        if (this.q1.i() == null || wja.a1 <= 0 || this.q1.i().self) {
            return;
        }
        wja.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", wja.a1).apply();
        lj5 lj5Var = new lj5(9, this.q1.getResourceProvider(), getContext(), false);
        this.J1 = lj5Var;
        lj5Var.setVisibility(4);
        this.J1.setShowingDuration(5000L);
        this.J1.setBottomOffset(-gl.M(8.0f));
        boolean z = this.C1;
        lj5 lj5Var2 = this.J1;
        if (z) {
            lj5Var2.setText(gl.T2(ue6.a0("ChatThemeDaySwitchTooltip", null, 2131752160, new Object[0])));
        } else {
            lj5Var2.setText(gl.T2(ue6.a0("ChatThemeNightSwitchTooltip", null, 2131752157, new Object[0])));
        }
        gl.e3(new af2(this, b), 1500L);
        this.c.addView(this.J1, vxe.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // yx0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.i5));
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
        ov1 ov1Var = this.q1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < ov1Var.getMessagesController().l4.o2.f()) {
            ov1Var.getMessagesController().G0().b(ov1Var.a(), this.U1, new bf2(this, b));
            return;
        }
        m04 m04Var = this.B1.a;
        h31 h31Var = null;
        if (m04Var != this.L1) {
            TLRPC.ChatTheme chatTheme2 = !m04Var.a ? m04Var.d : null;
            if (m04Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) dg2.e(m04Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) m04Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = m04Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                ij.k0(getContext(), this.H0, this.a, tL_starGiftUnique, j, new af2(this, b));
                                return;
                            }
                            dg2.e(this.a).a(ov1Var.a(), false, false);
                            dg2.e(this.a).q(ov1Var.a(), hub.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
                            boolean z4 = this.C1;
                            boolean z5 = this.p1;
                            yvb A0 = z4 != z5 ? A0() : null;
                            z2 = m04Var.a;
                            mv1 mv1Var = this.n1;
                            if (z2) {
                                c = 0;
                                mv1Var.q(null, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                mv1Var.q(m04Var, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            }
                            M0(A0);
                            this.D1 = true;
                            i = ov1Var.i();
                            if (i != null && !i.self) {
                                z3 = m04Var.a;
                                n8b n8bVar = new n8b(getContext(), null, 1, -1, m04Var.e(), ov1Var.getResourceProvider());
                                n8bVar.c.setVisibility(8);
                                String str = i.first_name;
                                TextView textView = n8bVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    nm9.q("ThemeAlsoAppliedForHint", null, 2131743829, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    nm9.q("ThemeAlsoDisabledForHint", null, 2131743828, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                h31Var = h31.g(ov1Var, n8bVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    dg2.e(this.a).a(ov1Var.a(), false, false);
                    dg2.e(this.a).q(ov1Var.a(), hub.c(chatTheme2), chatTheme2, true);
                    if (E0()) {
                    }
                    boolean z42 = this.C1;
                    boolean z52 = this.p1;
                    if (z42 != z52) {
                    }
                    z2 = m04Var.a;
                    mv1 mv1Var2 = this.n1;
                    if (z2) {
                    }
                    M0(A0);
                    this.D1 = true;
                    i = ov1Var.i();
                    if (i != null) {
                        z3 = m04Var.a;
                        n8b n8bVar2 = new n8b(getContext(), null, 1, -1, m04Var.e(), ov1Var.getResourceProvider());
                        n8bVar2.c.setVisibility(8);
                        String str2 = i.first_name;
                        TextView textView2 = n8bVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        h31Var = h31.g(ov1Var, n8bVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = m04Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            dg2.e(this.a).a(ov1Var.a(), false, false);
            dg2.e(this.a).q(ov1Var.a(), hub.c(chatTheme2), chatTheme2, true);
            if (E0()) {
            }
            boolean z422 = this.C1;
            boolean z522 = this.p1;
            if (z422 != z522) {
            }
            z2 = m04Var.a;
            mv1 mv1Var22 = this.n1;
            if (z2) {
            }
            M0(A0);
            this.D1 = true;
            i = ov1Var.i();
            if (i != null) {
            }
        }
        dismiss();
        if (h31Var != null) {
            h31Var.j();
        }
    }
}
