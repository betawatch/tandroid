// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k91 extends e implements fq7 {
    public long H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ye0 L;
    public int M;
    public int N;
    public int O;
    public xs P;
    public vm7 Q;
    public ku1 R;
    public yh5 S;
    public int T;
    public int U;
    public ValueAnimator V;
    public final SparseArray W;
    public boolean X;
    public int Y;
    public int Z;
    public b91 a;
    public int a0;
    public pv b;
    public final byte b0;
    public h66 c;
    public boolean c0;
    public final TextPaint d;
    public final int d0;
    public final TextPaint e;
    public final int e0;
    public final TextPaint f;
    public a10 f0;
    public int g0;
    public TextView h;
    public boolean h0;
    public int i0;
    public g3b j0;
    public pk6 k0;
    public int l0;
    public tf0 m0;
    public TextView n;
    public c91 n0;
    public View o0;
    private Path p0;
    public final wna q0;
    public final Paint r;
    public int r0;
    public final Paint s;
    public boolean s0;
    public int t0;
    public int u0;
    public int v0;
    public wb w;
    public final Paint x;
    public long y;

    /* JADX WARN: Multi-variable type inference failed */
    public k91(int i, int i2, Bundle bundle) {
        super(bundle);
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.x = new Paint(1);
        this.W = new SparseArray();
        this.Y = 0;
        this.p0 = new Path();
        this.q0 = new wna();
        this.b0 = i;
        if (i2 != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(i2 * 1000);
            this.d0 = calendar.get(1);
            this.e0 = calendar.get(2);
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    public final void B0() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(q33.f);
        duration.addUpdateListener(new f0(this, (byte) 25));
        duration.addListener(new cz0(this, (byte) 1));
        duration.start();
        this.V = duration;
        for (int i = 0; i < this.b.getChildCount(); i++) {
            J0((h91) this.b.getChildAt(i), true);
        }
        for (int i2 = 0; i2 < this.b.getCachedChildCount(); i2++) {
            h91 h91Var = (h91) this.b.S(i2);
            J0(h91Var, false);
            int i3 = this.T;
            int i4 = this.U;
            int i5 = h91.H;
            h91Var.c(i3, i4);
            h91Var.b(1.0f);
        }
        for (int i6 = 0; i6 < this.b.getHiddenChildCount(); i6++) {
            h91 h91Var2 = (h91) this.b.Z(i6);
            J0(h91Var2, false);
            int i7 = this.T;
            int i8 = this.U;
            int i9 = h91.H;
            h91Var2.c(i7, i8);
            h91Var2.b(1.0f);
        }
        for (int i10 = 0; i10 < this.b.getAttachedScrapChildCount(); i10++) {
            h91 h91Var3 = (h91) this.b.R(i10);
            J0(h91Var3, false);
            int i11 = this.T;
            int i12 = this.U;
            int i13 = h91.H;
            h91Var3.c(i11, i12);
            h91Var3.b(1.0f);
        }
    }

    public final void C0() {
        if (this.I || this.X) {
            return;
        }
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
            View childAt = this.b.getChildAt(i2);
            if (childAt instanceof h91) {
                h91 h91Var = (h91) childAt;
                int i3 = (h91Var.b * 100) + h91Var.c;
                if (i3 < i) {
                    i = i3;
                }
            }
        }
        int i4 = this.a0;
        if ((i4 % 100) + ((i4 / 100) * 12) + 3 >= (i % 100) + ((i / 100) * 12)) {
            F0();
        }
    }

    public final void D0(int i, int i2) {
        wh0.i(this.b, i, i2, pm.M(42.0f) + a.getCurrentActionBarHeight(), this.f0 != null ? pm.M(50.0f) : 0);
        a10 a10Var = this.f0;
        if (a10Var != null) {
            a10Var.setTranslationY((-i2) - pm.M(6.0f));
        }
    }

    public final /* synthetic */ void E0(bvb bvbVar, TLObject tLObject, Calendar calendar) {
        SparseArray sparseArray;
        long j;
        long j2;
        if (bvbVar == null) {
            apd apdVar = (apd) tLObject;
            int i = 0;
            while (true) {
                int size = apdVar.periods.size();
                sparseArray = this.W;
                j = 1000;
                if (i >= size) {
                    break;
                }
                calendar.setTimeInMillis(apdVar.periods.get(i).date * 1000);
                int i2 = calendar.get(2) + (calendar.get(1) * 100);
                SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    sparseArray.put(i2, sparseArray2);
                }
                i91 i91Var = new i91();
                i91Var.a = new n57(this.currentAccount, apdVar.messages.get(i), false, false);
                i91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i3 = this.Y + apdVar.periods.get(i).count;
                this.Y = i3;
                i91Var.c = i3;
                int i4 = calendar.get(5) - 1;
                if (sparseArray2.get(i4, null) == null || !((i91) sparseArray2.get(i4, null)).g) {
                    sparseArray2.put(i4, i91Var);
                }
                int i5 = this.a0;
                if (i2 < i5 || i5 == 0) {
                    this.a0 = i2;
                }
                i++;
            }
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            int i6 = apdVar.min_date;
            this.g0 = i6;
            while (true) {
                calendar.setTimeInMillis(i6 * j);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                j2 = j;
                if (calendar.getTimeInMillis() / j > currentTimeMillis) {
                    break;
                }
                int i7 = calendar.get(2) + (calendar.get(1) * 100);
                SparseArray sparseArray3 = (SparseArray) sparseArray.get(i7);
                if (sparseArray3 == null) {
                    sparseArray3 = new SparseArray();
                    sparseArray.put(i7, sparseArray3);
                }
                int i8 = calendar.get(5) - 1;
                if (sparseArray3.get(i8, null) == null) {
                    i91 i91Var2 = new i91();
                    i91Var2.g = false;
                    i91Var2.h = (int) (calendar.getTimeInMillis() / j2);
                    sparseArray3.put(i8, i91Var2);
                }
                i6 += 86400;
                j = j2;
            }
            this.I = false;
            if (apdVar.messages.isEmpty()) {
                this.X = true;
            } else {
                this.Z = ((a9c) b50.g(1, apdVar.messages)).id;
                this.X = false;
                C0();
            }
            if (this.c0) {
                this.J = true;
            }
            this.b.invalidate();
            int timeInMillis = ((int) (((calendar.getTimeInMillis() / j2) - apdVar.min_date) / 2629800)) + 1;
            this.P.m(0, this.O);
            int i9 = this.O;
            if (timeInMillis > i9) {
                this.P.p(i9 + 1, timeInMillis);
                this.O = timeInMillis;
            }
            if (this.X) {
                resumeDelayedFragmentAnimation();
            }
        }
    }

    public final void F0() {
        if (this.I || this.X) {
            return;
        }
        if (this.j0 != null) {
            I0();
            this.j0.p(100, false);
            this.I = this.j0.k();
            return;
        }
        this.I = true;
        hce hceVar = new hce();
        byte b = this.b0;
        if (b == 1) {
            hceVar.filter = new phc();
        } else if (b == 2) {
            hceVar.filter = new thc();
        } else {
            hceVar.filter = new ohc();
        }
        hceVar.peer = getMessagesController().n1(this.y);
        if (this.H != 0 && this.y == getUserConfig().e()) {
            hceVar.saved_peer_id = getMessagesController().n1(this.H);
        }
        hceVar.offset_id = this.Z;
        Calendar calendar = Calendar.getInstance();
        this.b.setItemAnimator(null);
        getConnectionsManager().sendRequest(hceVar, new ym(this, calendar, (byte) 9));
    }

    public final void G0() {
        if (this.w == null) {
            return;
        }
        int measuredWidth = (int) (this.parentLayout.getView().getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (this.parentLayout.getView().getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        this.parentLayout.getView().draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / jq7.J2));
        this.w.setBackground(new BitmapDrawable(createBitmap));
        this.w.setAlpha(0.0f);
        this.w.setVisibility(0);
    }

    public final void H0() {
        this.e.setColor(-1);
        int i = eve.A6;
        this.d.setColor(eve.v0(null, i, false));
        this.f.setColor(eve.v0(null, i, false));
        this.L.a(eve.v0(null, i, false));
    }

    public final void I0() {
        this.I = this.j0.k();
        Calendar calendar = Calendar.getInstance();
        SparseArray sparseArray = this.W;
        sparseArray.clear();
        this.g0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i = 0; i < this.j0.i.size(); i++) {
            n57 n57Var = (n57) this.j0.i.get(i);
            this.g0 = Math.min(this.g0, n57Var.k.date);
            calendar.setTimeInMillis(n57Var.k.date * 1000);
            int i2 = calendar.get(2) + (calendar.get(1) * 100);
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.put(i2, sparseArray2);
            }
            int i3 = calendar.get(5) - 1;
            i91 i91Var = (i91) sparseArray2.get(i3);
            if (i91Var == null) {
                i91Var = new i91();
                i91Var.b = new ArrayList();
            }
            i91Var.b.add(Integer.valueOf(n57Var.j1()));
            i91Var.a = n57Var;
            i91Var.h = (int) (calendar.getTimeInMillis() / 1000);
            sparseArray2.put(i3, i91Var);
            int i4 = this.a0;
            if (i2 < i4 || i4 == 0) {
                this.a0 = i2;
            }
        }
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        for (int i5 = this.g0; i5 < currentTimeMillis; i5 += 86400) {
            calendar.setTimeInMillis(i5 * 1000);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i6 = calendar.get(2) + (calendar.get(1) * 100);
            SparseArray sparseArray3 = (SparseArray) sparseArray.get(i6);
            if (sparseArray3 == null) {
                sparseArray3 = new SparseArray();
                sparseArray.put(i6, sparseArray3);
            }
            int i7 = calendar.get(5) - 1;
            if (sparseArray3.get(i7, null) == null) {
                i91 i91Var2 = new i91();
                i91Var2.g = false;
                i91Var2.h = (int) (calendar.getTimeInMillis() / 1000);
                sparseArray3.put(i7, i91Var2);
            }
        }
        this.X = this.j0.r;
        if (this.c0) {
            this.J = true;
        }
        this.b.invalidate();
        int timeInMillis = ((int) (((calendar.getTimeInMillis() / 1000) - this.g0) / 2629800)) + 1;
        this.P.m(0, this.O);
        int i8 = this.O;
        if (timeInMillis > i8) {
            this.P.p(i8 + 1, timeInMillis);
            this.O = timeInMillis;
        }
        if (this.X) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void J0(h91 h91Var, boolean z) {
        int i;
        int i2;
        if (this.T == 0 || this.U == 0) {
            SparseArray sparseArray = h91Var.x;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                h91Var.a(sparseArray.keyAt(i3), 0, 0, false, z);
            }
            return;
        }
        if (h91Var.n != null) {
            if (!z) {
                SparseArray sparseArray2 = h91Var.x;
                for (int i4 = 0; i4 < sparseArray2.size(); i4++) {
                    h91Var.a(sparseArray2.keyAt(i4), 0, 0, false, false);
                }
            }
            int i5 = h91Var.e;
            int i6 = -1;
            int i7 = -1;
            int i8 = 0;
            for (int i9 = 0; i9 < h91Var.d; i9++) {
                i91 i91Var = (i91) h91Var.n.get(i9, null);
                if (i91Var != null && (i2 = i91Var.h) >= this.T && i2 <= this.U) {
                    if (i6 == -1) {
                        i6 = i5;
                    }
                    i7 = i5;
                }
                i5++;
                if (i5 >= 7) {
                    if (i6 == -1 || i7 == -1) {
                        i = i8;
                        h91Var.a(i, 0, 0, false, z);
                    } else {
                        i = i8;
                        h91Var.a(i, i6, i7, true, z);
                    }
                    i8 = i + 1;
                    i6 = -1;
                    i7 = -1;
                    i5 = 0;
                }
            }
            int i10 = i8;
            if (i6 == -1 || i7 == -1) {
                h91Var.a(i10, 0, 0, false, z);
            } else {
                h91Var.a(i10, i6, i7, true, z);
            }
        }
    }

    public final void K0() {
        String M0;
        yh5 yh5Var;
        if (!this.h0) {
            this.simpleActionBar.setTitle(md6.M0(2131752585, null));
            this.L.c(true, 0.0f);
            return;
        }
        int i = this.T;
        int i2 = this.U;
        int abs = (i == i2 && i == 0) ? 0 : (Math.abs(i - i2) / 86400) + 1;
        boolean z = this.s0;
        int i3 = this.r0;
        if (abs == i3 && z == this.K) {
            return;
        }
        boolean z2 = i3 > abs;
        this.r0 = abs;
        boolean z3 = this.K;
        this.s0 = z3;
        if (abs > 0) {
            M0 = md6.G(abs, "Days", new Object[0]);
            this.L.c(true, 1.0f);
        } else if (z3) {
            M0 = md6.M0(2131745183, null);
            this.L.c(true, 1.0f);
        } else {
            M0 = md6.M0(2131752585, null);
            this.L.c(true, 0.0f);
        }
        String str = M0;
        if (abs > 1) {
            this.n.setText(md6.a0("ClearHistoryForTheseDays", null, 2131752010, new Object[0]));
        } else if (abs > 0 || this.K) {
            this.n.setText(md6.a0("ClearHistoryForThisDay", null, 2131752009, new Object[0]));
        }
        this.f0.a((abs > 0 || this.K) ? this.n : this.h, true);
        sja sjaVar = this.simpleActionBar;
        sjaVar.getClass();
        q33 q33Var = q33.h;
        if (sjaVar.O()) {
            sjaVar.c.f(str, z2, 150L, q33Var);
        } else {
            sjaVar.setTitle(str);
        }
        if ((!this.K || abs > 0) && (yh5Var = this.S) != null) {
            yh5Var.f(true);
        }
        if (abs > 0 || this.K) {
            if (this.n.getVisibility() == 8) {
                this.n.setAlpha(0.0f);
                this.n.setTranslationY(-pm.M(20.0f));
            }
            this.n.setVisibility(0);
            this.h.animate().setListener(null).cancel();
            this.n.animate().setListener(null).cancel();
            this.h.animate().alpha(0.0f).translationY(pm.M(20.0f)).setDuration(150L).setListener(new ph4(this.h)).start();
            this.n.animate().alpha(abs == 0 ? 0.5f : 1.0f).translationY(0.0f).start();
            this.h.setEnabled(false);
            this.n.setEnabled(true);
            return;
        }
        if (this.h.getVisibility() == 8) {
            this.h.setAlpha(0.0f);
            this.h.setTranslationY(pm.M(20.0f));
        }
        this.h.setVisibility(0);
        this.h.animate().setListener(null).cancel();
        this.n.animate().setListener(null).cancel();
        this.h.animate().alpha(1.0f).translationY(0.0f).start();
        this.n.animate().alpha(0.0f).translationY(-pm.M(20.0f)).setDuration(150L).setListener(new ph4(this.n)).start();
        this.h.setEnabled(true);
        this.n.setEnabled(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float M = pm.M(16.0f);
        TextPaint textPaint = this.d;
        textPaint.setTextSize(M);
        Paint.Align align = Paint.Align.CENTER;
        textPaint.setTextAlign(align);
        float M2 = pm.M(11.0f);
        TextPaint textPaint2 = this.f;
        textPaint2.setTextSize(M2);
        textPaint2.setTextAlign(align);
        textPaint2.setTypeface(pm.o());
        float M3 = pm.M(16.0f);
        TextPaint textPaint3 = this.e;
        textPaint3.setTextSize(M3);
        textPaint3.setTypeface(pm.o());
        textPaint3.setTextAlign(align);
        b91 b91Var = new b91(this, context);
        this.a = b91Var;
        b91Var.setBackgroundColor(getThemedColor(eve.U6));
        this.a.addView(this.simpleActionBar);
        this.simpleActionBar.setTitle(md6.M0(2131752585, null));
        pv pvVar = new pv((byte) 4, context, (Object) this);
        this.b = pvVar;
        h66 h66Var = new h66();
        this.c = h66Var;
        pvVar.setLayoutManager(h66Var);
        final byte b = 1;
        this.c.j1(true);
        pv pvVar2 = this.b;
        xs xsVar = new xs(this, (byte) 3);
        this.P = xsVar;
        pvVar2.setAdapter(xsVar);
        this.b.l(new x(this, (byte) 13));
        final byte b2 = 0;
        boolean z = this.i0 == 0 && this.h0;
        this.a.addView(this.b, f2i.d(-1, -1.0f, 0, 0.0f, 36.0f, 0.0f, z ? 48.0f : 0.0f));
        c91 c91Var = new c91(this, context, new String[]{md6.M0(2131752583, null), md6.M0(2131752579, null), md6.M0(2131752578, null), md6.M0(2131752580, null), md6.M0(2131752584, null), md6.M0(2131752582, null), md6.M0(2131752581, null)}, b2);
        this.n0 = c91Var;
        c91Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        c91 c91Var2 = this.n0;
        zm0 c = getBaseSimpleGlass().c.c(this.n0, null, false);
        c.q(n3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        c91Var2.setBackground(c);
        this.n0.setTranslationY(wh0.h(0) - pm.M(9.66f));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 16));
        this.fragmentView = this.a;
        Calendar calendar = Calendar.getInstance();
        this.M = calendar.get(1);
        int i = calendar.get(2);
        this.N = i;
        int i2 = this.d0;
        if (i2 != 0) {
            int i3 = op1.i(this.M, i2, 12, i) - this.e0;
            this.O = i3 + 1;
            this.c.g1(i3, pm.M(120.0f));
        }
        if (this.O < 3) {
            this.O = 3;
        }
        ye0 ye0Var = new ye0(false);
        this.L = ye0Var;
        this.simpleActionBar.setBackButtonDrawable(ye0Var);
        this.L.c(false, 0.0f);
        F0();
        H0();
        textPaint3.setColor(-1);
        if (z) {
            this.f0 = new a10(this, context);
            TextView textView = new TextView(context);
            this.h = textView;
            textView.setGravity(17);
            this.h.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
            this.h.setSingleLine();
            this.h.setTextSize(1, 15.0f);
            this.h.setTypeface(pm.o());
            this.h.setOnClickListener(new View.OnClickListener(this) { // from class: a91
                public final /* synthetic */ k91 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (b2) {
                        case 0:
                            k91 k91Var = this.b;
                            k91Var.K = true;
                            k91Var.K0();
                            break;
                        default:
                            k91 k91Var2 = this.b;
                            int i4 = k91Var2.r0;
                            if (i4 != 0) {
                                sk.q(k91Var2, i4, k91Var2.getMessagesController().b2(Long.valueOf(k91Var2.y)), null, false, new yhg(k91Var2, (byte) 13), null);
                                break;
                            } else {
                                if (k91Var2.S == null) {
                                    yh5 yh5Var = new yh5(k91Var2.a.getContext(), 3);
                                    yh5Var.r(true);
                                    yh5Var.h = pm.M(310.0f);
                                    yh5Var.d = 2300L;
                                    yh5Var.a0 = true;
                                    yh5Var.e = true;
                                    yh5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                                    yh5Var.y0 = -pm.M(10.0f);
                                    k91Var2.S = yh5Var;
                                    yh5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                                    k91Var2.S.l(k91Var2.getBaseSimpleGlass().c, null);
                                    k91Var2.a.addView(k91Var2.S, f2i.e(-1, jq7.f2, 55));
                                    k91Var2.S.v(md6.M0(2131745182, null));
                                }
                                k91Var2.S.A(k91Var2.f0, true);
                                break;
                            }
                    }
                }
            });
            this.h.setText(md6.M0(2131745183, null));
            this.f0.addView(this.h, f2i.e(-2, 38, 17));
            TextView textView2 = new TextView(context);
            this.n = textView2;
            textView2.setGravity(17);
            this.n.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
            this.n.setSingleLine();
            this.n.setTextSize(1, 15.0f);
            this.n.setTypeface(pm.o());
            this.n.setOnClickListener(new View.OnClickListener(this) { // from class: a91
                public final /* synthetic */ k91 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (b) {
                        case 0:
                            k91 k91Var = this.b;
                            k91Var.K = true;
                            k91Var.K0();
                            break;
                        default:
                            k91 k91Var2 = this.b;
                            int i4 = k91Var2.r0;
                            if (i4 != 0) {
                                sk.q(k91Var2, i4, k91Var2.getMessagesController().b2(Long.valueOf(k91Var2.y)), null, false, new yhg(k91Var2, (byte) 13), null);
                                break;
                            } else {
                                if (k91Var2.S == null) {
                                    yh5 yh5Var = new yh5(k91Var2.a.getContext(), 3);
                                    yh5Var.r(true);
                                    yh5Var.h = pm.M(310.0f);
                                    yh5Var.d = 2300L;
                                    yh5Var.a0 = true;
                                    yh5Var.e = true;
                                    yh5Var.o(11.0f, 6.0f, 11.0f, 7.0f);
                                    yh5Var.y0 = -pm.M(10.0f);
                                    k91Var2.S = yh5Var;
                                    yh5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                                    k91Var2.S.l(k91Var2.getBaseSimpleGlass().c, null);
                                    k91Var2.a.addView(k91Var2.S, f2i.e(-1, jq7.f2, 55));
                                    k91Var2.S.v(md6.M0(2131745182, null));
                                }
                                k91Var2.S.A(k91Var2.f0, true);
                                break;
                            }
                    }
                }
            });
            this.n.setVisibility(8);
            this.f0.addView(this.n, f2i.e(-2, 38, 17));
            this.a.addView(this.f0, f2i.e(-1, 50, 80));
            this.f0.a(this.h, false);
            int M4 = pm.M(19.0f);
            TextView textView3 = this.h;
            int i4 = eve.mf;
            fwe.R(textView3, eve.W(im2.p(eve.v0(null, i4, false), 51), M4, M4), null, fwe.g(i4, 51), null);
            TextView textView4 = this.n;
            int i5 = eve.k7;
            fwe.R(textView4, eve.W(im2.p(eve.v0(null, i5, false), 51), M4, M4), null, fwe.g(i5, 51), null);
            fwe.X(this.h, i4, null);
            fwe.X(this.n, i5, null);
        }
        View view = new View(context);
        this.o0 = view;
        this.a.addView(view, f2i.e(-1, 0, 48));
        this.o0.getLayoutParams().height = pm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.addView(this.n0, f2i.d(-1, 56.0f, 0, -4.0f, 0.0f, -4.0f, 0.0f));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.G5 && this.j0 == ((g3b) objArr[0])) {
            I0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        int i = eve.a;
        int i2 = eve.a;
        int i3 = eve.a;
        return super.getThemeDescriptions();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return im2.h(eve.v0(null, eve.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.K) {
            return super.onBackPressed(z);
        }
        if (z) {
            this.K = false;
            this.U = 0;
            this.T = 0;
            K0();
            B0();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.y = getArguments().getLong("dialog_id");
        this.H = getArguments().getLong("topic_id");
        int i = getArguments().getInt(TeXSymbolParser.TYPE_ATTR);
        this.i0 = i;
        if (i == 2) {
            this.j0 = rd7.w1(this.currentAccount).S1().z(0, -1, this.y, true);
        } else if (i == 3) {
            this.j0 = rd7.w1(this.currentAccount).S1().z(1, -1, this.y, true);
        }
        g3b g3bVar = this.j0;
        if (g3bVar != null) {
            this.k0 = new pk6(this, (byte) 12);
        }
        if (this.y >= 0) {
            this.h0 = true;
        } else {
            this.h0 = false;
        }
        if (g3bVar != null) {
            jq7.f(this.currentAccount).b(this, jq7.G5);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.j0 != null) {
            jq7.f(this.currentAccount).n(this, jq7.G5);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0.getLayoutParams().height = pm.M(44.0f) + a.getCurrentActionBarHeight() + i2;
        this.n0.setTranslationY(wh0.h(i2) - pm.M(9.66f));
        D0(i2, i4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        if (this.actionBar == null || this.L == null || this.d == null || this.f == null || this.e == null) {
            return;
        }
        int v0 = eve.v0(null, eve.X5, false);
        int v02 = eve.v0(null, eve.A6, false);
        int v03 = eve.v0(null, eve.c6, false);
        if (v0 == this.t0 && v02 == this.u0 && v03 == this.v0) {
            return;
        }
        this.t0 = v0;
        this.u0 = v02;
        this.v0 = v03;
        H0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        if (z && (wbVar = this.w) != null && wbVar.getVisibility() == 0) {
            this.w.setVisibility(8);
            this.w.setBackground(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.w;
        if (wbVar == null || wbVar.getVisibility() != 0) {
            return;
        }
        wb wbVar2 = this.w;
        if (z) {
            wbVar2.setAlpha(1.0f - f);
        } else {
            wbVar2.setAlpha(f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.c0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        this.o0.setBackground(this.simpleActionBar.getBackground());
        this.simpleActionBar.setBackground(null);
        wr5 wr5Var = this.mSystemInsets;
        D0(wr5Var.b, wr5Var.d);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
