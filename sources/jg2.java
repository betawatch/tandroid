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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jg2 extends qy0 implements ut7 {
    public static final /* synthetic */ int b2 = 0;
    public final TextView A1;
    public ig2 B1;
    public boolean C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public nyb G1;
    public float H1;
    public ValueAnimator I1;
    public vk5 J1;
    public boolean K1;
    public m14 L1;
    public e M1;
    public b32 N1;
    public ku O1;
    public ao P1;
    public boolean Q1;
    public ro2 R1;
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
    public final je0 i1;
    public final TextView j1;
    public final TextView k1;
    public TLRPC.WallPaper l1;
    public final hg2 m1;
    public final ew1 n1;
    public final m14 o1;
    public final boolean p1;
    public final gw1 q1;
    public final ce9 r1;
    public final l96 s1;
    public final wn4 t1;
    public final d99 u1;
    public final kj1 v1;
    public final eg2 w1;
    public final View x1;
    public final ao y1;
    public final ao z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg2(gw1 gw1Var, ew1 ew1Var) {
        super(1, (nvb) ew1Var, (Context) gw1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.F1 = -1;
        this.S1 = false;
        this.T1 = false;
        this.V1 = 0.0f;
        this.q1 = gw1Var;
        this.n1 = ew1Var;
        this.o1 = ew1Var.f;
        this.l1 = ew1Var.g;
        this.p1 = svb.I.o();
        hg2 hg2Var = new hg2(this.a, gw1Var.a(), ew1Var, 0);
        this.m1 = hg2Var;
        this.n0 = false;
        this.b0 = false;
        this.u0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.E0 = -1;
            int i = svb.i5;
            this.F0 = svb.w0(i, this.H0);
            ul.q3(this, svb.w0(i, this.H0), false, null);
            ul.k3(this, ((double) ul.B(this.F0)) > 0.721d);
        } else {
            H(svb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.N = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(fg6.M0(2131745324, null));
        xg4.w(textView, svb.j5, this.H0, 1, 20.0f);
        textView.setPadding(ul.M(12.0f), ul.M(6.0f), ul.M(12.0f), ul.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.h1 = imageView;
        int M = ul.M(10.0f);
        imageView.setPadding(M, M, M, M);
        je0 je0Var = new je0(false);
        this.i1 = je0Var;
        imageView.setImageDrawable(je0Var);
        imageView.setOnClickListener(new uf2(this, b));
        frameLayout.addView(imageView, n0f.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = svb.Di;
        int w0 = svb.w0(i2, this.H0);
        int M2 = ul.M(28.0f);
        d99 d99Var = new d99(R.raw.sun_outline, M2, M2, false, null);
        this.u1 = d99Var;
        this.C1 = !svb.I.o();
        J0(svb.I.o(), false);
        d99Var.F(true);
        d99Var.h = true;
        this.Z1 = w0;
        d99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        kj1 kj1Var = new kj1((byte) 1, getContext(), this);
        this.v1 = kj1Var;
        kj1Var.setAnimation(d99Var);
        kj1Var.setScaleType(ImageView.ScaleType.CENTER);
        kj1Var.setOnClickListener(new uf2(this, (byte) 2));
        frameLayout.addView(kj1Var, n0f.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.w1 = new eg2(getContext());
        ce9 ce9Var = new ce9(getContext(), null);
        this.r1 = ce9Var;
        ce9Var.setAdapter(hg2Var);
        ce9Var.setDrawSelection(false);
        ce9Var.setClipChildren(false);
        ce9Var.setClipToPadding(false);
        ce9Var.setHasFixedSize(true);
        ce9Var.setItemAnimator(null);
        ce9Var.setNestedScrollingEnabled(false);
        getContext();
        l96 l96Var = new l96(0, false);
        this.s1 = l96Var;
        ce9Var.setLayoutManager(l96Var);
        ce9Var.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        ce9Var.setOnItemClickListener(new u(this, (byte) 12));
        ce9Var.setOnScrollListener(new y(this, (byte) 27));
        wn4 wn4Var = new wn4(getContext(), this.H0);
        this.t1 = wn4Var;
        wn4Var.setViewType(14);
        wn4Var.setVisibility(0);
        frameLayout.addView(wn4Var, n0f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ce9Var, n0f.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.x1 = view;
        int M3 = ul.M(6.0f);
        int w02 = svb.w0(i2, this.H0);
        int i3 = svb.Fi;
        int w03 = svb.w0(i3, this.H0);
        Drawable i0 = svb.i0(M3, M3, M3, M3, w02, w03, w03);
        mwb M4 = qwb.M(i2);
        mwb M5 = qwb.M(i3);
        nvb nvbVar = this.H0;
        view.setBackground(i0);
        qwb.j(view, i0, M4, M5, nvbVar);
        view.setOnClickListener(new uf2(this, (byte) 3));
        frameLayout.addView(view, n0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.A1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.l1 == null) {
            textView2.setText(fg6.M0(2131752096, null));
        } else {
            textView2.setText(fg6.M0(2131752098, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, n0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ao aoVar = new ao(getContext(), true, true, true);
        this.y1 = aoVar;
        aoVar.getDrawable().q(true);
        aoVar.n = false;
        aoVar.setGravity(17);
        int i4 = svb.Hi;
        qwb.U(aoVar, i4, this.H0);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setTypeface(ul.o());
        frameLayout.addView(aoVar, n0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ao aoVar2 = new ao(getContext(), true, true, true);
        this.z1 = aoVar2;
        aoVar2.getDrawable().q(true);
        aoVar2.n = false;
        aoVar2.setGravity(17);
        qwb.U(aoVar2, i4, this.H0);
        aoVar2.setTextSize(ul.M(12.0f));
        aoVar2.setAlpha(0.0f);
        aoVar2.setTranslationY(ul.M(11.0f));
        frameLayout.addView(aoVar2, n0f.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.l1 != null) {
            TextView textView3 = new TextView(getContext());
            this.j1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(fg6.M0(2131745757, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new xc1((Object) this, (Object) gw1Var, (byte) 20));
            frameLayout.addView(textView3, n0f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.k1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (gw1Var.i() != null) {
                str = ijc.k(gw1Var.i(), true);
            } else {
                TLRPC.Chat chat = gw1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(fg6.a0("ChatThemeApplyHint", null, 2131752164, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, n0f.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        O0();
        P0(false);
    }

    public static void M0(nyb nybVar) {
        if (nybVar == null) {
            return;
        }
        float width = nybVar.getWidth() / 2.0f;
        float width2 = nybVar.getWidth();
        float height = nybVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nybVar, nyb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(lv3.e);
        ofFloat.addListener(new f91((Object) nybVar, (byte) 27));
        ofFloat.start();
    }

    public static rvb y0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (svb.P0(string) != null && !svb.P0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (svb.P0(string2) != null && svb.P0(string2).o()) {
            str2 = string2;
        }
        return z ? svb.P0(str2) : svb.P0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nyb A0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        gw1 gw1Var = this.q1;
        Activity parentActivity = gw1Var != null ? gw1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? ul.B0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = ul.J3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    if4.g(th, true);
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
        nyb nybVar = new nyb(parentActivity);
        nybVar.setScaleType(ImageView.ScaleType.MATRIX);
        nybVar.setImageBitmap(bitmap2);
        nybVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        nybVar.setRadius(0.0f);
        frameLayout.addView(nybVar, new FrameLayout.LayoutParams(-1, -1));
        return nybVar;
    }

    public final void B0() {
        if (!E0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = fg6.M0(2131752154, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131752155, null);
        alertDialog$Builder.j(fg6.M0(2131752157, null), new td(this) { // from class: vf2
            public final /* synthetic */ jg2 b;

            {
                this.b = this;
            }

            @Override // td
            public final void r(wd wdVar2, int i) {
                byte b3 = b;
                jg2 jg2Var = this.b;
                switch (b3) {
                    case 0:
                        jg2Var.z0(false);
                        break;
                    default:
                        jg2Var.dismiss();
                        break;
                }
            }
        });
        final byte b3 = 1;
        alertDialog$Builder.g(fg6.M0(2131752156, null), new td(this) { // from class: vf2
            public final /* synthetic */ jg2 b;

            {
                this.b = this;
            }

            @Override // td
            public final void r(wd wdVar2, int i) {
                byte b32 = b3;
                jg2 jg2Var = this.b;
                switch (b32) {
                    case 0:
                        jg2Var.z0(false);
                        break;
                    default:
                        jg2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void C0() {
        try {
            int w0 = svb.w0(svb.Di, this.H0);
            d99 d99Var = this.u1;
            if (d99Var != null && w0 != this.Z1) {
                this.Z1 = w0;
                d99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
            je0 je0Var = this.i1;
            if (je0Var != null) {
                int i = svb.j5;
                je0Var.a(svb.w0(i, this.H0));
                je0Var.b(svb.w0(i, this.H0));
                ImageView imageView = this.h1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int w02 = svb.w0(svb.h5, this.H0);
            if (w02 != this.a2) {
                this.a2 = w02;
                o0(w02);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void D0() {
        if (this.I || this.D1) {
            return;
        }
        svb.b = false;
        TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
        m14 m14Var = this.B1.a;
        boolean z = m14Var.a;
        boolean z2 = this.C1;
        ew1 ew1Var = this.n1;
        if (z) {
            ew1Var.r(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            ew1Var.r(m14Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            z32 z32Var = b32Var.x1;
            if (z32Var != null) {
                boolean z3 = this.C1;
                pz0 pz0Var = z32Var.M;
                ((ArrayList) pz0Var.e).clear();
                WallpapersListActivity.A0((ArrayList) pz0Var.e, z3);
                pz0Var.f();
            }
            this.N1.O();
        }
        hg2 hg2Var = this.m1;
        if (hg2Var == null || hg2Var.d == null) {
            return;
        }
        for (int i = 0; i < hg2Var.d.size(); i++) {
            ((ig2) hg2Var.d.get(i)).c = this.C1 ? 1 : 0;
        }
        hg2Var.f();
    }

    public final boolean E0() {
        if (this.B1 == null) {
            return false;
        }
        m14 m14Var = this.L1;
        vwb vwbVar = m14Var != null ? m14Var.c : null;
        if (vwbVar == null) {
            vwbVar = vwb.d("❌");
        }
        m14 m14Var2 = this.B1.a;
        vwb vwbVar2 = m14Var2 != null ? m14Var2.c : null;
        if (vwbVar2 == null) {
            vwbVar2 = vwb.d("❌");
        }
        return !vwb.a(vwbVar, vwbVar2);
    }

    public final void F0() {
        ArrayList arrayList;
        if (this.Q1) {
            return;
        }
        vg2 e = vg2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.Q1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new fg2(this, e), false);
                return;
            }
            gg2 gg2Var = new gg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            ug2 ug2Var = e.f;
            boolean z = currentTimeMillis - ug2Var.b > 7200000;
            if (((ArrayList) ug2Var.d) == null || !ug2Var.c || z) {
                TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
                ug2 ug2Var2 = e.f;
                tl_getUniqueGiftChatThemes.offset = (String) ug2Var2.e;
                tl_getUniqueGiftChatThemes.hash = ug2Var2.a;
                tl_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                ar3 ar3Var = vg2.s;
                Objects.requireNonNull(ar3Var);
                connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new kg2(ar3Var, b), new lg2(e, gg2Var, b));
            }
        }
    }

    public final void G0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        ig2 ig2Var = new ig2((m14) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.K1) {
            m14 m14Var = this.n1.f;
            this.L1 = m14Var;
            if (m14Var != null) {
                m14Var.k();
            }
        }
        arrayList2.add(0, ig2Var);
        if (!this.K1) {
            this.B1 = ig2Var;
        }
        m14 m14Var2 = this.L1;
        vwb vwbVar = m14Var2 != null ? m14Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            m14 m14Var3 = (m14) arrayList.get(i);
            ig2 ig2Var2 = new ig2(m14Var3);
            m14Var3.m(this.a);
            ig2Var2.c = this.C1 ? 1 : 0;
            if (vwb.a(m14Var3.c, vwbVar)) {
                arrayList2.add(1, ig2Var2);
                z = true;
            } else {
                arrayList2.add(ig2Var2);
            }
            i++;
            z = z;
        }
        m14 m14Var4 = this.L1;
        if (m14Var4 != null && !z) {
            ig2 ig2Var3 = new ig2(m14Var4);
            m14Var4.m(this.a);
            ig2Var3.c = this.C1 ? 1 : 0;
            arrayList2.add(1, ig2Var3);
        }
        hg2 hg2Var = this.m1;
        hg2Var.d = arrayList2;
        hg2Var.f();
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
        m14 m14Var = this.B1.a;
        boolean z = m14Var.a;
        boolean z2 = this.C1;
        ew1 ew1Var = this.n1;
        if (z) {
            ew1Var.r(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            ew1Var.r(m14Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void I0(boolean z) {
        hg2 hg2Var = this.m1;
        ArrayList arrayList = hg2Var.d;
        m14 m14Var = this.L1;
        l96 l96Var = this.s1;
        ce9 ce9Var = this.r1;
        if (m14Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (vwb.a(((ig2) arrayList.get(i)).a.c, this.L1.c)) {
                        this.B1 = (ig2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.F1 = i;
                hg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, hg2Var.d.size() - 1);
                if (z) {
                    ce9Var.C0(min);
                } else {
                    l96Var.g1(min, 0);
                }
            }
        } else {
            this.B1 = (ig2) arrayList.get(0);
            hg2Var.E(0);
            if (z) {
                ce9Var.C0(0);
            } else {
                l96Var.g1(0, 0);
            }
        }
        H0();
    }

    public final void J0(boolean z, boolean z2) {
        if (this.C1 != z) {
            this.C1 = z;
            kj1 kj1Var = this.v1;
            d99 d99Var = this.u1;
            if (z2) {
                d99Var.L(z ? d99Var.e[0] : 0);
                if (kj1Var != null) {
                    kj1Var.d();
                    return;
                }
                return;
            }
            int i = z ? d99Var.e[0] - 1 : 0;
            d99Var.J(i, false, true);
            d99Var.L(i);
            if (kj1Var != null) {
                kj1Var.invalidate();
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
        gw1 gw1Var = this.q1;
        FrameLayout frameLayout = (FrameLayout) gw1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = gw1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        byte b = 26;
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap B0 = ul.B0(window);
            Bitmap B02 = B0 != null ? ul.B0(window2) : null;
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
                    kj1 kj1Var = this.v1;
                    if (bitmap == null) {
                        nyb.a(bitmap, null, kj1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        kj1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        kj1Var.setAlpha(1.0f);
                    }
                    kj1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (kj1Var.getMeasuredWidth() / 2.0f) + r3[c];
                    float measuredHeight = (kj1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    wy1 wy1Var = nyb.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    nyb nybVar = new nyb(getContext());
                    nybVar.setScaleType(ImageView.ScaleType.MATRIX);
                    nybVar.setImageBitmap(bitmap);
                    nybVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.u1.getColorFilter();
                    nybVar.n = kj1Var;
                    nybVar.r = colorFilter;
                    nybVar.setRadius(!z ? 0.0f : sqrt);
                    this.G1 = nybVar;
                    nybVar.setOnTouchListener(new i12((byte) 4));
                    this.H1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.I1 = ofFloat;
                    ofFloat.addUpdateListener(new xf2(this, nybVar, sqrt, z));
                    this.I1.addListener(new f91(this, b));
                    this.I1.setDuration(400L);
                    this.I1.setInterpolator(lv3.e);
                    this.I1.start();
                    frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
                    ul.e3(new tic((byte) 12, this, z));
                }
                B0.recycle();
            }
        }
        c = 0;
        bitmap = null;
        kj1 kj1Var2 = this.v1;
        if (bitmap == null) {
        }
        kj1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (kj1Var2.getMeasuredWidth() / 2.0f) + r3[c];
        float measuredHeight2 = (kj1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        wy1 wy1Var2 = nyb.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        nyb nybVar2 = new nyb(getContext());
        nybVar2.setScaleType(ImageView.ScaleType.MATRIX);
        nybVar2.setImageBitmap(bitmap);
        nybVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.u1.getColorFilter();
        nybVar2.n = kj1Var2;
        nybVar2.r = colorFilter2;
        nybVar2.setRadius(!z ? 0.0f : sqrt2);
        this.G1 = nybVar2;
        nybVar2.setOnTouchListener(new i12((byte) 4));
        this.H1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I1 = ofFloat2;
        ofFloat2.addUpdateListener(new xf2(this, nybVar2, sqrt2, z));
        this.I1.addListener(new f91(this, b));
        this.I1.setDuration(400L);
        this.I1.setInterpolator(lv3.e);
        this.I1.start();
        frameLayout2.addView(this.G1, new ViewGroup.LayoutParams(-1, -1));
        ul.e3(new tic((byte) 12, this, z));
    }

    public final void L0(jyb jybVar) {
        eh0 eh0Var = new eh0();
        eh0Var.a = true;
        gw1 gw1Var = this.q1;
        jybVar.a.a = gw1Var.getResourceProvider();
        jybVar.r1 = new dg2(this);
        eh0Var.c = new uc((byte) 24);
        eh0Var.d = new sf2(this, (byte) 5);
        eh0Var.b = new sf2(this, (byte) 6);
        eh0Var.e = true;
        this.M1 = jybVar;
        gw1Var.showAsSheet(jybVar, eh0Var);
    }

    public final void N0(rvb rvbVar) {
        if (rvbVar == null || rvbVar == svb.I) {
            return;
        }
        this.X1 = true;
        try {
            yt7.e().k(yt7.y4, rvbVar, Boolean.FALSE, null, -1);
        } finally {
            this.X1 = false;
        }
    }

    public final void O0() {
        TextView textView = this.k1;
        if (textView != null) {
            qwb.X(textView, svb.p5, this.H0);
            int M = ul.M(6.0f);
            int i = svb.Di;
            int o = qo2.o(svb.w0(i, this.H0), 76);
            kg0 i0 = svb.i0(M, M, M, M, 0, o, o);
            mwb g = qwb.g(i, 76);
            nvb nvbVar = this.H0;
            textView.setBackground(i0);
            qwb.j(textView, i0, null, g, nvbVar);
        }
        TextView textView2 = this.j1;
        if (textView2 != null) {
            int i2 = svb.p7;
            qwb.X(textView2, i2, this.H0);
            int M2 = ul.M(6.0f);
            int o2 = qo2.o(svb.w0(i2, this.H0), 76);
            kg0 i02 = svb.i0(M2, M2, M2, M2, 0, o2, o2);
            mwb g2 = qwb.g(i2, 76);
            nvb nvbVar2 = this.H0;
            textView2.setBackground(i02);
            qwb.j(textView2, i02, null, g2, nvbVar2);
        }
        int i3 = svb.j5;
        kg0 f0 = svb.f0(qo2.o(svb.w0(i3, this.H0), 30), 1, -1);
        mwb g3 = qwb.g(i3, 30);
        nvb nvbVar3 = this.H0;
        ImageView imageView = this.h1;
        qwb.R(imageView, f0, null, g3, nvbVar3);
        int w0 = svb.w0(i3, this.H0);
        je0 je0Var = this.i1;
        je0Var.a(w0);
        je0Var.b(svb.w0(i3, this.H0));
        imageView.invalidate();
        int i4 = svb.Di;
        qwb.R(this.v1, svb.f0(qo2.o(svb.w0(i4, this.H0), 30), 1, -1), null, qwb.g(i4, 30), this.H0);
        int i5 = svb.m5;
        nvb nvbVar4 = this.H0;
        TextView textView3 = this.A1;
        qwb.X(textView3, i5, nvbVar4);
        int M3 = ul.M(6.0f);
        int o3 = qo2.o(svb.w0(i4, this.H0), 76);
        qwb.R(textView3, svb.i0(M3, M3, M3, M3, 0, o3, o3), null, qwb.g(i4, 76), this.H0);
    }

    @Override // qy0
    public final ArrayList P() {
        wf2 wf2Var = new wf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.q1.w7) {
            e eVar = this.M1;
            if (eVar instanceof jyb) {
                arrayList.addAll(((jyb) eVar).U0());
                return arrayList;
            }
        }
        b32 b32Var = this.N1;
        if (b32Var != null) {
            arrayList.addAll(b32Var.h());
        }
        int i = 0;
        arrayList.add(new swb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, wf2Var, svb.h5));
        int i2 = svb.Di;
        View view = this.x1;
        arrayList.add(new swb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Fi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((swb) obj).n = this.n1;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, ao] */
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
        m14 m14Var;
        gw1 gw1Var = this.q1;
        TLRPC.Chat chat = gw1Var.e;
        byte b = 0;
        if (chat != null && !this.S1 && !this.T1 && this.U1 == null) {
            this.S1 = true;
            gw1Var.getMessagesController().G0().a(gw1Var.a(), new tf2(this, b));
        }
        boolean z4 = this.K1;
        wn4 wn4Var = this.t1;
        je0 je0Var = this.i1;
        TextView textView = this.k1;
        ?? r10 = this.z1;
        TextView textView2 = this.j1;
        TextView textView3 = this.A1;
        View view = this.x1;
        ao aoVar = this.y1;
        if (!z4) {
            je0Var.c(z, 1.0f);
            view.setEnabled(false);
            ul.V3(textView3, false, 0.9f, false, z);
            ul.V3(textView2, false, 0.9f, false, z);
            ul.V3(view, false, 1.0f, false, z);
            ul.V3(aoVar, false, 0.9f, false, z);
            ul.V3(r10, false, 0.9f, false, z);
            ul.V3(textView, false, 0.9f, false, z);
            ul.V3(wn4Var, true, 1.0f, true, z);
            return;
        }
        ul.V3(wn4Var, false, 1.0f, true, z);
        if (!E0()) {
            je0Var.c(z, 1.0f);
            view.setEnabled(false);
            ul.V3(textView3, true, 0.9f, false, z);
            ul.V3(textView2, true, 0.9f, false, z);
            ul.V3(view, false, 1.0f, false, z);
            ul.V3(aoVar, false, 0.9f, false, z);
            ul.V3(r10, false, 0.9f, false, z);
            ul.V3(textView, false, 0.9f, false, z);
            return;
        }
        je0Var.c(z, 0.0f);
        view.setEnabled(true);
        ig2 ig2Var = this.B1;
        if (ig2Var == null || (m14Var = ig2Var.a) == null || !m14Var.a) {
            aoVar.setText(fg6.M0(2131752205, null));
            if (chat != null && (tL_premium_boostsStatus = this.U1) != null && tL_premium_boostsStatus.level < gw1Var.getMessagesController().n4.q2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                ro2 ro2Var = this.R1;
                if (ro2Var == null) {
                    ro2Var = new ro2(R.drawable.mini_switch_lock, 0);
                    this.R1 = ro2Var;
                    ro2Var.n = 1;
                }
                spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.G(gw1Var.getMessagesController().n4.q2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || aoVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.W1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.W1 = null;
                }
                if (z3) {
                    this.V1 = z2 ? 1.0f : 0.0f;
                    aoVar.setTranslationY((-ul.M(7.0f)) * this.V1);
                } else {
                    float f = this.V1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.W1 = ofFloat;
                    ofFloat.addUpdateListener(new lt1(this, (byte) 13));
                    this.W1.addListener(new a8((byte) 20, (Object) this, z2));
                    this.W1.start();
                }
                ul.V3(textView3, false, 0.9f, false, z);
                ul.V3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                ul.V3(view, z5, 1.0f, false, z);
                ul.V3(aoVar, z5, 0.9f, false, z);
                ul.U3(r10, z2, 0.9f, false, 0.7f, z, null);
                ul.V3(textView, z5, 0.9f, false, z);
            }
        } else {
            aoVar.setText(fg6.M0(2131752172, null));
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
        ul.V3(textView3, false, 0.9f, false, z);
        ul.V3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        ul.V3(view, z52, 1.0f, false, z);
        ul.V3(aoVar, z52, 0.9f, false, z);
        ul.U3(r10, z2, 0.9f, false, 0.7f, z, null);
        ul.V3(textView, z52, 0.9f, false, z);
    }

    @Override // qy0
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

    @Override // qy0
    public final void a0(float f) {
        vk5 vk5Var = this.J1;
        if (vk5Var != null) {
            vk5Var.a();
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            yt7.f(this.a).d(new sf2(this, (byte) 0));
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        yt7.e().n(this, yt7.n4);
        super.dismiss();
        this.q1.getClass();
        boolean z = this.D1;
        boolean z2 = this.p1;
        nyb A0 = (z || this.C1 == z2) ? null : A0();
        if (!this.D1) {
            ew1 ew1Var = this.n1;
            TLRPC.WallPaper wallPaper = ew1Var.g;
            if (wallPaper == null) {
                wallPaper = this.l1;
            }
            ew1Var.r(this.o1, wallPaper, A0 == null, Boolean.valueOf(z2), false);
        }
        if (this.C1 != z2) {
            rvb y0 = svb.I.o() == z2 ? svb.I : y0(z2);
            if (this.Y1) {
                N0(y0);
            } else {
                svb.t(y0, false, z2);
            }
        }
        this.Y1 = false;
        M0(A0);
    }

    @Override // qy0
    public final void l0() {
        int w0;
        super.l0();
        C0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.E0 != -1 || this.F0 == (w0 = svb.w0(svb.i5, this.H0))) {
                return;
            }
            this.F0 = w0;
            ul.q3(this, w0, false, null);
            ul.k3(this, ((double) ul.B(w0)) > 0.721d);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void onBackPressed() {
        B0();
    }

    @Override // qy0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        vg2 e = vg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        yt7.e().b(this, yt7.n4);
        this.D1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            F0();
        } else {
            G0(e.d(7));
        }
        if (this.q1.i() == null || fma.Z0 <= 0 || this.q1.i().self) {
            return;
        }
        fma.Z0--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", fma.Z0).apply();
        vk5 vk5Var = new vk5(9, this.q1.getResourceProvider(), getContext(), false);
        this.J1 = vk5Var;
        vk5Var.setVisibility(4);
        this.J1.setShowingDuration(5000L);
        this.J1.setBottomOffset(-ul.M(8.0f));
        boolean z = this.C1;
        vk5 vk5Var2 = this.J1;
        if (z) {
            vk5Var2.setText(ul.U2(fg6.a0("ChatThemeDaySwitchTooltip", null, 2131752161, new Object[0])));
        } else {
            vk5Var2.setText(ul.U2(fg6.a0("ChatThemeNightSwitchTooltip", null, 2131752158, new Object[0])));
        }
        ul.f3(new sf2(this, b), 1500L);
        this.c.addView(this.J1, n0f.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // qy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.i5));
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
        gw1 gw1Var = this.q1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < gw1Var.getMessagesController().n4.q2.f()) {
            gw1Var.getMessagesController().G0().b(gw1Var.a(), this.U1, new tf2(this, b));
            return;
        }
        m14 m14Var = this.B1.a;
        z31 z31Var = null;
        if (m14Var != this.L1) {
            TLRPC.ChatTheme chatTheme2 = !m14Var.a ? m14Var.d : null;
            if (m14Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) vg2.e(m14Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) m14Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = m14Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                xj.k0(getContext(), this.H0, this.a, tL_starGiftUnique, j, new sf2(this, b));
                                return;
                            }
                            vg2.e(this.a).a(gw1Var.a(), false, false);
                            vg2.e(this.a).q(gw1Var.a(), vwb.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = E0() ? null : this.n1.g;
                            boolean z4 = this.C1;
                            boolean z5 = this.p1;
                            nyb A0 = z4 != z5 ? A0() : null;
                            z2 = m14Var.a;
                            ew1 ew1Var = this.n1;
                            if (z2) {
                                c = 0;
                                ew1Var.r(null, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                ew1Var.r(m14Var, wallPaper, A0 == null, Boolean.valueOf(z5), false);
                            }
                            M0(A0);
                            this.D1 = true;
                            i = gw1Var.i();
                            if (i != null && !i.self) {
                                z3 = m14Var.a;
                                cbb cbbVar = new cbb(getContext(), null, 1, -1, m14Var.e(), gw1Var.getResourceProvider());
                                cbbVar.c.setVisibility(8);
                                String str = i.first_name;
                                TextView textView = cbbVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    to9.r("ThemeAlsoAppliedForHint", null, 2131743784, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    to9.r("ThemeAlsoDisabledForHint", null, 2131743783, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                z31Var = z31.g(gw1Var, cbbVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    vg2.e(this.a).a(gw1Var.a(), false, false);
                    vg2.e(this.a).q(gw1Var.a(), vwb.c(chatTheme2), chatTheme2, true);
                    if (E0()) {
                    }
                    boolean z42 = this.C1;
                    boolean z52 = this.p1;
                    if (z42 != z52) {
                    }
                    z2 = m14Var.a;
                    ew1 ew1Var2 = this.n1;
                    if (z2) {
                    }
                    M0(A0);
                    this.D1 = true;
                    i = gw1Var.i();
                    if (i != null) {
                        z3 = m14Var.a;
                        cbb cbbVar2 = new cbb(getContext(), null, 1, -1, m14Var.e(), gw1Var.getResourceProvider());
                        cbbVar2.c.setVisibility(8);
                        String str2 = i.first_name;
                        TextView textView2 = cbbVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        z31Var = z31.g(gw1Var, cbbVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = m14Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            vg2.e(this.a).a(gw1Var.a(), false, false);
            vg2.e(this.a).q(gw1Var.a(), vwb.c(chatTheme2), chatTheme2, true);
            if (E0()) {
            }
            boolean z422 = this.C1;
            boolean z522 = this.p1;
            if (z422 != z522) {
            }
            z2 = m14Var.a;
            ew1 ew1Var22 = this.n1;
            if (z2) {
            }
            M0(A0);
            this.D1 = true;
            i = gw1Var.i();
            if (i != null) {
            }
        }
        dismiss();
        if (z31Var != null) {
            z31Var.j();
        }
    }
}
