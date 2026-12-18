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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bw extends FrameLayout implements zv3, j4c {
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
    public TL_iv.pageBlockPhoto R;
    public TLObject S;
    public TL_iv.PageBlock T;
    public boolean U;
    public mg7 V;
    public Drawable W;
    public final bu5 a;
    public boolean a0;
    public final dy b;
    public ax c;
    public ax d;
    public final ImageReceiver e;
    public final RadialProgress2 f;
    public final dv h;
    public final byte n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public bw(Context context, bu5 bu5Var, dy dyVar, int i) {
        super(context);
        this.a = bu5Var;
        this.b = dyVar;
        setWillNotDraw(false);
        this.e = new ImageReceiver(this);
        dv dvVar = new dv(context, bu5Var, dyVar, 1);
        this.h = dvVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.f = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.Q = bw3.q(((o) bu5Var).b0).k();
        addView(dvVar, zdf.c(-2.0f, -1));
        this.n = i;
    }

    private int getIconForCurrentState() {
        int i = this.J;
        if (i == 0) {
            return 2;
        }
        return i == 1 ? 3 : 4;
    }

    @Override // zv3
    public final void F(boolean z) {
        b(false);
    }

    @Override // zv3
    public final void S(String str) {
        this.f.n(true, 1.0f);
        b(true);
    }

    public final void a(TL_iv.pageBlockPhoto pageblockphoto, TLObject tLObject, boolean z, boolean z2) {
        this.T = null;
        this.R = pageblockphoto;
        this.S = tLObject;
        this.U = z;
        this.r = z2;
        this.h.setVisibility(4);
        if (!TextUtils.isEmpty(this.R.url)) {
            this.W = getResources().getDrawable(R.drawable.msg_instant_link);
        }
        TL_iv.pageBlockPhoto pageblockphoto2 = this.R;
        if (pageblockphoto2 != null) {
            TLRPC.Photo d = cy.d(pageblockphoto2.photo_id, this.S);
            if (d != null) {
                this.L = kj4.x(d.sizes, cm.a1(false), false, null, false);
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
        int i = ((o) this.a).b0;
        String s = kj4.s(null, this.L);
        kj4.H(i);
        File L = kj4.L(this.L, null, true, true);
        kj4.H(i);
        File L2 = kj4.L(this.L, null, false, true);
        boolean z2 = L.exists() || (L2 != null && L2.exists());
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.f;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            bw3.q(i).v(this);
            this.J = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            bw3.q(i).a(s, null, this);
            float f = 0.0f;
            if (this.a0 || kj4.H(i).U(s)) {
                this.J = 1;
                Float s2 = py5.z().s(s);
                if (s2 != null) {
                    f = s2.floatValue();
                }
            } else {
                this.J = 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), true, z);
            radialProgress2.n(false, f);
        }
        invalidate();
    }

    public View getChannelCell() {
        return this.h;
    }

    public TL_iv.pageBlockPhoto getCurrentBlock() {
        return this.R;
    }

    public TLObject getCurrentPage() {
        return this.S;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override // zv3
    public int getObserverTag() {
        return this.Q;
    }

    @Override // zv3
    public final void i(long j, long j2) {
        this.f.n(true, Math.min(1.0f, j / j2));
        if (this.J != 1) {
            b(true);
        }
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.H();
        b(false);
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.J();
        bw3.q(((o) this.a).b0).v(this);
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.h(this);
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
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), o.t1);
        }
        imageReceiver.g(canvas2);
        if (imageReceiver.U0) {
            this.f.draw(canvas2);
        }
        if (!TextUtils.isEmpty(this.R.url) && !(this.P instanceof ejd)) {
            int measuredWidth = getMeasuredWidth() - cm.M(35.0f);
            int M = (int) (imageReceiver.P0 + cm.M(11.0f));
            this.W.setBounds(measuredWidth, M, cm.M(24.0f) + measuredWidth, cm.M(24.0f) + M);
            this.W.draw(canvas2);
        }
        ax axVar = this.c;
        bu5 bu5Var = this.a;
        int i = 0;
        if (axVar != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w);
            o.s(bu5Var, canvas2, this, 0);
            this.c.d(canvas2, this);
            canvas2.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w + this.x);
            o.s(bu5Var, canvas2, this, i);
            this.d.d(canvas2, this);
            canvas2.restore();
        }
        o.r(canvas2, bu5Var, this.R, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(on6.M0(2131753933, null));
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
        TL_iv.pageBlockPhoto pageblockphoto;
        int M;
        int i5;
        int i6;
        int i7;
        dy dyVar;
        boolean z;
        ax axVar;
        ax axVar2;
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
                pageblockphoto = this.R;
                ImageReceiver imageReceiver = this.e;
                if (pageblockphoto != null) {
                    this.P = cy.d(pageblockphoto.photo_id, this.S);
                    int M2 = cm.M(48.0f);
                    if (b != 0 || (i13 = this.R.level) <= 0) {
                        this.s = cm.M(18.0f);
                        M = i3 - cm.M(36.0f);
                        i5 = 0;
                        i6 = i3;
                    } else {
                        i5 = cm.M(18.0f) + cm.M(i13 * 14);
                        this.s = i5;
                        i6 = wz8.C(18.0f, i5, i3);
                        M = i6;
                    }
                    TLRPC.Photo photo = this.P;
                    dy dyVar2 = this.b;
                    if (photo == null || (this.L == null && !(photo instanceof ejd))) {
                        i7 = i4;
                    } else {
                        TLRPC.PhotoSize x = kj4.x(photo.sizes, 40, true, null, false);
                        this.N = x;
                        TLRPC.PhotoSize photoSize = this.L;
                        if (photoSize == x) {
                            this.N = null;
                        }
                        TLRPC.Photo photo2 = this.P;
                        if (photo2 instanceof ejd) {
                            ejd ejdVar = (ejd) photo2;
                            i8 = ejdVar.d;
                            i9 = ejdVar.e;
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
                            if (this.T instanceof TL_iv.pageBlockCover) {
                                i4 = Math.min(i4, i6);
                            } else {
                                Point point = cm.q;
                                int max = (int) ((Math.max(point.x, point.y) - cm.M(56.0f)) * 0.9f);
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
                                    i6 -= cm.M(2.0f);
                                }
                                int M3 = (this.V.l & 8) == 0 ? i4 - cm.M(2.0f) : i4;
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
                                imageReceiver.h0(i11, (!this.r || b == 1 || b == 2 || this.R.level > 0) ? 0.0f : cm.M(8.0f), i12, i4);
                                if (b != 0) {
                                    this.M = null;
                                } else {
                                    Locale locale = Locale.US;
                                    this.M = nk4.o(i12, i4, "_");
                                }
                                this.O = "80_80_b";
                                o oVar = (o) this.a;
                                this.a0 = (bw3.q(oVar.b0).m() & 1) == 0;
                                if (!this.U) {
                                    TLRPC.Photo photo3 = this.P;
                                    if (photo3 instanceof ejd) {
                                        this.a0 = true;
                                        imageReceiver.R = null;
                                        fjd.g((ejd) photo3, imageReceiver, new b1(this, (byte) 24));
                                    } else {
                                        kj4.H(oVar.b0);
                                        File L = kj4.L(this.L, null, true, true);
                                        if (this.a0 || L.exists()) {
                                            imageReceiver.R = null;
                                            imageReceiver.Y(qy5.i(this.L, this.P), this.M, qy5.i(this.N, this.P), this.O, null, this.L.size, null, dyVar2 != null ? dyVar2.I : null, 1);
                                        } else {
                                            imageReceiver.R = qy5.i(this.L, this.P);
                                            imageReceiver.Y(null, this.M, qy5.i(this.N, this.P), this.O, null, this.L.size, null, dyVar2 != null ? dyVar2.I : null, 1);
                                        }
                                    }
                                }
                                float f4 = M2;
                                float f5 = f;
                                int x2 = (int) fr1.x(imageReceiver.Q0, f4, f5, imageReceiver.O0);
                                this.y = x2;
                                int x3 = (int) fr1.x(imageReceiver.R0, f4, f5, imageReceiver.P0);
                                this.H = x3;
                                this.f.o(x2, x3, x2 + M2, M2 + x3);
                                i7 = i10;
                            }
                        }
                        i11 = i5;
                        i12 = i6;
                        i10 = i4;
                        imageReceiver.h0(i11, (!this.r || b == 1 || b == 2 || this.R.level > 0) ? 0.0f : cm.M(8.0f), i12, i4);
                        if (b != 0) {
                        }
                        this.O = "80_80_b";
                        o oVar2 = (o) this.a;
                        this.a0 = (bw3.q(oVar2.b0).m() & 1) == 0;
                        if (!this.U) {
                        }
                        float f42 = M2;
                        float f52 = f;
                        int x22 = (int) fr1.x(imageReceiver.Q0, f42, f52, imageReceiver.O0);
                        this.y = x22;
                        int x32 = (int) fr1.x(imageReceiver.R0, f42, f52, imageReceiver.P0);
                        this.H = x32;
                        this.f.o(x22, x32, x22 + M2, M2 + x32);
                        i7 = i10;
                    }
                    int M4 = (int) (imageReceiver.P0 + imageReceiver.R0 + cm.M(8.0f));
                    this.w = M4;
                    if (b == 0) {
                        TL_iv.pageBlockPhoto pageblockphoto2 = this.R;
                        ax m = o.m(this.a, this, null, pageblockphoto2.caption.text, M, M4, pageblockphoto2, this.b);
                        this.c = m;
                        if (m != null) {
                            int height = this.c.d.getHeight() + cm.M(4.0f);
                            this.x = height;
                            i7 = le9.w(4.0f, height, i7);
                        }
                        int i18 = i7;
                        TL_iv.pageBlockPhoto pageblockphoto3 = this.R;
                        dyVar = dyVar2;
                        ax n = o.n(this.a, this, null, pageblockphoto3.caption.credit, M, this.w + this.x, pageblockphoto3, (dyVar2 == null || !dyVar2.K) ? Layout.Alignment.ALIGN_NORMAL : gib.a(), 0, this.b);
                        this.d = n;
                        i7 = n != null ? this.d.d.getHeight() + cm.M(4.0f) + i18 : i18;
                    } else {
                        dyVar = dyVar2;
                    }
                    if (!this.r && b == 0 && this.R.level <= 0) {
                        i7 += cm.M(8.0f);
                    }
                    if ((this.T instanceof TL_iv.pageBlockCover) && dyVar != null) {
                        ArrayList arrayList = dyVar.e;
                        if (arrayList.size() > 1 && (arrayList.get(1) instanceof TL_iv.pageBlockChannel)) {
                            z = true;
                            i14 = (b != 2 || z) ? i7 : cm.M(8.0f) + i7;
                            axVar = this.c;
                            if (axVar != null) {
                                axVar.s = this.s;
                                axVar.w = this.w;
                            }
                            axVar2 = this.d;
                            if (axVar2 != null) {
                                axVar2.s = this.s;
                                axVar2.w = this.w + this.x;
                            }
                        }
                    }
                    z = false;
                    if (b != 2) {
                    }
                    axVar = this.c;
                    if (axVar != null) {
                    }
                    axVar2 = this.d;
                    if (axVar2 != null) {
                    }
                }
                dv dvVar = this.h;
                dvVar.measure(i, i2);
                dvVar.setTranslationY(imageReceiver.R0 - cm.M(39.0f));
                setMeasuredDimension(i3, i14);
            }
            float f6 = this.V.f;
            Point point2 = cm.q;
            i4 = (int) Math.ceil(f6 * Math.max(point2.x, point2.y) * 0.5f);
        }
        i3 = size;
        pageblockphoto = this.R;
        ImageReceiver imageReceiver2 = this.e;
        if (pageblockphoto != null) {
        }
        dv dvVar2 = this.h;
        dvVar2.measure(i, i2);
        dvVar2.setTranslationY(imageReceiver2.R0 - cm.M(39.0f));
        setMeasuredDimension(i3, i14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r1 <= (cm.M(48.0f) + r0)) goto L29;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        dv dvVar = this.h;
        int visibility = dvVar.getVisibility();
        dy dyVar = this.b;
        if (visibility != 0 || y <= dvVar.getTranslationY() || y >= dvVar.getTranslationY() + cm.M(39.0f)) {
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.e;
            if (action == 0 && imageReceiver.G(x, y)) {
                if (this.J != -1) {
                    if (x >= this.y && x <= cm.M(48.0f) + r2) {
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
                    this.a.b(dyVar, this.R);
                } else if (this.K) {
                    this.K = false;
                    playSoundEffect(0);
                    if (this.L != null) {
                        int i = this.J;
                        RadialProgress2 radialProgress2 = this.f;
                        if (i == 0) {
                            radialProgress2.n(true, 0.0f);
                            imageReceiver.Y(qy5.i(this.L, this.P), this.M, qy5.i(this.N, this.P), this.O, null, this.L.size, null, this.S, 1);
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
                if (!o.i(this.a, this.b, motionEvent, this, this.c, this.s, this.w)) {
                    if (!o.i(this.a, this.b, motionEvent, this, this.d, this.s, this.w + this.x) && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                }
            }
        } else if (dyVar != null && dyVar.J != null) {
            motionEvent.getAction();
            return true;
        }
        return true;
    }

    public void setParentBlock(TL_iv.PageBlock pageBlock) {
        TL_iv.pageBlockChannel pageblockchannel;
        this.T = pageBlock;
        dy dyVar = this.b;
        if (dyVar == null || (pageblockchannel = dyVar.J) == null || !(pageBlock instanceof TL_iv.pageBlockCover)) {
            return;
        }
        dv dvVar = this.h;
        dvVar.setBlock(pageblockchannel);
        dvVar.setVisibility(0);
    }

    @Override // zv3
    public final void n(long j, long j2) {
    }
}
