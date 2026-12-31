// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kw extends FrameLayout implements js3, zse {
    public int H;
    public boolean I;
    public int J;
    public boolean K;
    public TLRPC.PhotoSize L;
    public String M;
    public TLRPC.PhotoSize N;
    public String O;
    public TLRPC.Photo P;
    public final int Q;
    public jlc R;
    public TLObject S;
    public wjc T;
    public boolean U;
    public r77 V;
    public Drawable W;
    public final gm5 a;
    public boolean a0;
    public final iy b;
    public gx c;
    public gx d;
    public final ImageReceiver e;
    public final RadialProgress2 f;
    public final ov h;
    public final byte n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public kw(Context context, gm5 gm5Var, iy iyVar, int i) {
        super(context);
        this.a = gm5Var;
        this.b = iyVar;
        setWillNotDraw(false);
        this.e = new ImageReceiver(this);
        ov ovVar = new ov(context, gm5Var, iyVar, 1);
        this.h = ovVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.f = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.Q = ls3.q(((l) gm5Var).b0).k();
        addView(ovVar, g2i.c(-2.0f, -1));
        this.n = i;
    }

    private int getIconForCurrentState() {
        int i = this.J;
        if (i == 0) {
            return 2;
        }
        return i == 1 ? 3 : 4;
    }

    @Override // js3
    public final void G(boolean z) {
        b(false);
    }

    @Override // js3
    public final void S(String str) {
        this.f.n(true, 1.0f);
        b(true);
    }

    public final void a(jlc jlcVar, TLObject tLObject, boolean z, boolean z2) {
        this.T = null;
        this.R = jlcVar;
        this.S = tLObject;
        this.U = z;
        this.r = z2;
        this.h.setVisibility(4);
        if (!TextUtils.isEmpty(this.R.url)) {
            this.W = getResources().getDrawable(R.drawable.msg_instant_link);
        }
        jlc jlcVar2 = this.R;
        if (jlcVar2 != null) {
            TLRPC.Photo d = hy.d(jlcVar2.photo_id, this.S);
            if (d != null) {
                this.L = le4.y(d.sizes, pm.b1(false), false, null, false);
            } else {
                this.L = null;
            }
        } else {
            this.L = null;
        }
        b(false);
        requestLayout();
    }

    public final void b(boolean z) {
        int i = ((l) this.a).b0;
        String t = le4.t(null, this.L);
        le4.I(i);
        File M = le4.M(this.L, null, true, true);
        le4.I(i);
        File M2 = le4.M(this.L, null, false, true);
        boolean z2 = M.exists() || (M2 != null && M2.exists());
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.f;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            ls3.q(i).v(this);
            this.J = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ls3.q(i).a(t, null, this);
            float f = 0.0f;
            if (this.a0 || le4.I(i).V(t)) {
                this.J = 1;
                Float s = sq5.z().s(t);
                if (s != null) {
                    f = s.floatValue();
                }
            } else {
                this.J = 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), true, z);
            radialProgress2.n(false, f);
        }
        invalidate();
    }

    @Override // zse
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    public View getChannelCell() {
        return this.h;
    }

    public jlc getCurrentBlock() {
        return this.R;
    }

    public TLObject getCurrentPage() {
        return this.S;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override // js3
    public int getObserverTag() {
        return this.Q;
    }

    @Override // js3
    public final void i(long j, long j2) {
        this.f.n(true, Math.min(1.0f, j / j2));
        if (this.J != 1) {
            b(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.H();
        b(false);
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.J();
        ls3.q(((l) this.a).b0).v(this);
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.R == null) {
            return;
        }
        ImageReceiver imageReceiver = this.e;
        if (imageReceiver.A() && imageReceiver.l1 == 1.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), l.t1);
        }
        imageReceiver.g(canvas2);
        if (imageReceiver.U0) {
            this.f.draw(canvas2);
        }
        if (!TextUtils.isEmpty(this.R.url) && !(this.P instanceof w6g)) {
            int measuredWidth = getMeasuredWidth() - pm.M(35.0f);
            int M = (int) (imageReceiver.P0 + pm.M(11.0f));
            this.W.setBounds(measuredWidth, M, pm.M(24.0f) + measuredWidth, pm.M(24.0f) + M);
            this.W.draw(canvas2);
        }
        gx gxVar = this.c;
        gm5 gm5Var = this.a;
        int i = 0;
        if (gxVar != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w);
            l.s(gm5Var, canvas2, this, 0);
            this.c.d(canvas2, this);
            canvas2.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w + this.x);
            l.s(gm5Var, canvas2, this, i);
            this.d.d(canvas2, this);
            canvas2.restore();
        }
        l.r(canvas2, gm5Var, this.R, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131753901, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ff  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        jlc jlcVar;
        int M;
        int i5;
        int i6;
        int i7;
        iy iyVar;
        boolean z;
        gx gxVar;
        gx gxVar2;
        int i8;
        int i9;
        float f;
        int i10;
        int i11;
        int i12;
        int i13;
        int size = View.MeasureSpec.getSize(i);
        byte b = this.n;
        int i14 = 1;
        if (b == 1) {
            size = ((View) getParent()).getMeasuredWidth();
            i4 = ((View) getParent()).getMeasuredHeight();
        } else {
            if (b != 2) {
                i3 = size;
                i4 = 0;
                jlcVar = this.R;
                ImageReceiver imageReceiver = this.e;
                if (jlcVar != null) {
                    this.P = hy.d(jlcVar.photo_id, this.S);
                    int M2 = pm.M(48.0f);
                    if (b != 0 || (i13 = this.R.level) <= 0) {
                        this.s = pm.M(18.0f);
                        M = i3 - pm.M(36.0f);
                        i5 = 0;
                        i6 = i3;
                    } else {
                        i5 = pm.M(18.0f) + pm.M(i13 * 14);
                        this.s = i5;
                        i6 = qp8.C(18.0f, i5, i3);
                        M = i6;
                    }
                    TLRPC.Photo photo = this.P;
                    iy iyVar2 = this.b;
                    if (photo == null || (this.L == null && !(photo instanceof w6g))) {
                        i7 = i4;
                    } else {
                        TLRPC.PhotoSize y = le4.y(photo.sizes, 40, true, null, false);
                        this.N = y;
                        TLRPC.PhotoSize photoSize = this.L;
                        if (photoSize == y) {
                            this.N = null;
                        }
                        TLRPC.Photo photo2 = this.P;
                        if (photo2 instanceof w6g) {
                            w6g w6gVar = (w6g) photo2;
                            i8 = w6gVar.d;
                            i9 = w6gVar.e;
                        } else {
                            int i15 = photoSize.w;
                            int i16 = photoSize.h;
                            i8 = i15;
                            i9 = i16;
                        }
                        if (b == 0) {
                            float f2 = i8;
                            float f3 = i9;
                            i4 = (int) ((i6 / f2) * f3);
                            f = 2.0f;
                            if (this.T instanceof lkc) {
                                i4 = Math.min(i4, i6);
                            } else {
                                Point point = pm.q;
                                int max = (int) ((Math.max(point.x, point.y) - pm.M(56.0f)) * 0.9f);
                                if (i4 > max) {
                                    i6 = (int) ((max / f3) * f2);
                                    i5 += ((i3 - i5) - i6) / 2;
                                    i4 = max;
                                }
                            }
                        } else {
                            f = 2.0f;
                            if (b == 2) {
                                if ((this.V.l & 2) == 0) {
                                    i6 -= pm.M(2.0f);
                                }
                                int M3 = (this.V.l & 8) == 0 ? i4 - pm.M(2.0f) : i4;
                                if (this.V.j != 0) {
                                    int ceil = (int) Math.ceil((r7 * i3) / 1000.0f);
                                    i6 -= ceil;
                                    i5 += ceil;
                                }
                                int i17 = i6;
                                i10 = i4;
                                i4 = M3;
                                i11 = i5;
                                i12 = i17;
                                imageReceiver.g0(i11, (!this.r || b == 1 || b == 2 || this.R.level > 0) ? 0.0f : pm.M(8.0f), i12, i4);
                                if (b != 0) {
                                    this.M = null;
                                } else {
                                    Locale locale = Locale.US;
                                    this.M = of4.p(i12, i4, "_");
                                }
                                this.O = "80_80_b";
                                l lVar = (l) this.a;
                                this.a0 = (ls3.q(lVar.b0).m() & 1) == 0;
                                if (!this.U) {
                                    TLRPC.Photo photo3 = this.P;
                                    if (photo3 instanceof w6g) {
                                        this.a0 = true;
                                        imageReceiver.R = null;
                                        x6g.g((w6g) photo3, imageReceiver, new b1(this, (byte) 26));
                                    } else {
                                        le4.I(lVar.b0);
                                        File M4 = le4.M(this.L, null, true, true);
                                        if (this.a0 || M4.exists()) {
                                            imageReceiver.R = null;
                                            imageReceiver.X(tq5.j(this.L, this.P), this.M, tq5.j(this.N, this.P), this.O, null, this.L.size, null, iyVar2 != null ? iyVar2.I : null, 1);
                                        } else {
                                            imageReceiver.R = tq5.j(this.L, this.P);
                                            imageReceiver.X(null, this.M, tq5.j(this.N, this.P), this.O, null, this.L.size, null, iyVar2 != null ? iyVar2.I : null, 1);
                                        }
                                    }
                                }
                                float f4 = M2;
                                float f5 = f;
                                int x = (int) vp1.x(imageReceiver.Q0, f4, f5, imageReceiver.O0);
                                this.y = x;
                                int x2 = (int) vp1.x(imageReceiver.R0, f4, f5, imageReceiver.P0);
                                this.H = x2;
                                this.f.o(x, x2, x + M2, M2 + x2);
                                i7 = i10;
                            }
                        }
                        i11 = i5;
                        i12 = i6;
                        i10 = i4;
                        imageReceiver.g0(i11, (!this.r || b == 1 || b == 2 || this.R.level > 0) ? 0.0f : pm.M(8.0f), i12, i4);
                        if (b != 0) {
                        }
                        this.O = "80_80_b";
                        l lVar2 = (l) this.a;
                        this.a0 = (ls3.q(lVar2.b0).m() & 1) == 0;
                        if (!this.U) {
                        }
                        float f42 = M2;
                        float f52 = f;
                        int x3 = (int) vp1.x(imageReceiver.Q0, f42, f52, imageReceiver.O0);
                        this.y = x3;
                        int x22 = (int) vp1.x(imageReceiver.R0, f42, f52, imageReceiver.P0);
                        this.H = x22;
                        this.f.o(x3, x22, x3 + M2, M2 + x22);
                        i7 = i10;
                    }
                    int M5 = (int) (imageReceiver.P0 + imageReceiver.R0 + pm.M(8.0f));
                    this.w = M5;
                    if (b == 0) {
                        jlc jlcVar2 = this.R;
                        gx m = l.m(this.a, this, null, jlcVar2.caption.text, M, M5, jlcVar2, this.b);
                        this.c = m;
                        if (m != null) {
                            int height = this.c.d.getHeight() + pm.M(4.0f);
                            this.x = height;
                            i7 = dd8.v(4.0f, height, i7);
                        }
                        int i18 = i7;
                        jlc jlcVar3 = this.R;
                        iyVar = iyVar2;
                        gx n = l.n(this.a, this, null, jlcVar3.caption.credit, M, this.w + this.x, jlcVar3, (iyVar2 == null || !iyVar2.K) ? Layout.Alignment.ALIGN_NORMAL : o3b.a(), 0, this.b);
                        this.d = n;
                        i7 = n != null ? this.d.d.getHeight() + pm.M(4.0f) + i18 : i18;
                    } else {
                        iyVar = iyVar2;
                    }
                    if (!this.r && b == 0 && this.R.level <= 0) {
                        i7 += pm.M(8.0f);
                    }
                    if ((this.T instanceof lkc) && iyVar != null) {
                        ArrayList arrayList = iyVar.e;
                        if (arrayList.size() > 1 && (arrayList.get(1) instanceof ikc)) {
                            z = true;
                            i14 = (b != 2 || z) ? i7 : pm.M(8.0f) + i7;
                            gxVar = this.c;
                            if (gxVar != null) {
                                gxVar.s = this.s;
                                gxVar.w = this.w;
                            }
                            gxVar2 = this.d;
                            if (gxVar2 != null) {
                                gxVar2.s = this.s;
                                gxVar2.w = this.w + this.x;
                            }
                        }
                    }
                    z = false;
                    if (b != 2) {
                    }
                    gxVar = this.c;
                    if (gxVar != null) {
                    }
                    gxVar2 = this.d;
                    if (gxVar2 != null) {
                    }
                }
                ov ovVar = this.h;
                ovVar.measure(i, i2);
                ovVar.setTranslationY(imageReceiver.R0 - pm.M(39.0f));
                setMeasuredDimension(i3, i14);
            }
            float f6 = this.V.f;
            Point point2 = pm.q;
            i4 = (int) Math.ceil(f6 * Math.max(point2.x, point2.y) * 0.5f);
        }
        i3 = size;
        jlcVar = this.R;
        ImageReceiver imageReceiver2 = this.e;
        if (jlcVar != null) {
        }
        ov ovVar2 = this.h;
        ovVar2.measure(i, i2);
        ovVar2.setTranslationY(imageReceiver2.R0 - pm.M(39.0f));
        setMeasuredDimension(i3, i14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r1 <= (pm.M(48.0f) + r0)) goto L29;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ov ovVar = this.h;
        int visibility = ovVar.getVisibility();
        iy iyVar = this.b;
        if (visibility != 0 || y <= ovVar.getTranslationY() || y >= ovVar.getTranslationY() + pm.M(39.0f)) {
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.e;
            if (action == 0 && imageReceiver.G(x, y)) {
                if (this.J != -1) {
                    if (x >= this.y && x <= pm.M(48.0f) + r2) {
                        if (y >= this.H) {
                        }
                    }
                }
                if (this.J != 0) {
                    this.I = true;
                }
                this.K = true;
                invalidate();
            } else if (motionEvent.getAction() == 1) {
                if (this.I) {
                    this.I = false;
                    this.a.b(iyVar, this.R);
                } else if (this.K) {
                    this.K = false;
                    playSoundEffect(0);
                    if (this.L != null) {
                        int i = this.J;
                        RadialProgress2 radialProgress2 = this.f;
                        if (i == 0) {
                            radialProgress2.n(true, 0.0f);
                            imageReceiver.X(tq5.j(this.L, this.P), this.M, tq5.j(this.N, this.P), this.O, null, this.L.size, null, this.S, 1);
                            this.J = 1;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (i == 1) {
                            imageReceiver.c();
                            this.J = 0;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    }
                    invalidate();
                }
            } else if (motionEvent.getAction() == 3) {
                this.I = false;
                this.K = false;
            }
            if (!this.I && !this.K) {
                if (!l.i(this.a, this.b, motionEvent, this, this.c, this.s, this.w)) {
                    if (!l.i(this.a, this.b, motionEvent, this, this.d, this.s, this.w + this.x) && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                }
            }
        } else if (iyVar != null && iyVar.J != null) {
            motionEvent.getAction();
            return true;
        }
        return true;
    }

    public void setParentBlock(wjc wjcVar) {
        ikc ikcVar;
        this.T = wjcVar;
        iy iyVar = this.b;
        if (iyVar == null || (ikcVar = iyVar.J) == null || !(wjcVar instanceof lkc)) {
            return;
        }
        ov ovVar = this.h;
        ovVar.setBlock(ikcVar);
        ovVar.setVisibility(0);
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
