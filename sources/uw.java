// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.Layout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uw extends FrameLayout implements mt3, pyb {
    public static final /* synthetic */ int W = 0;
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public boolean K;
    public final int L;
    public TL_iv.pageBlockVideo M;
    public vw N;
    public TL_iv.PageBlock O;
    public TLRPC.Document P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public xb7 U;
    public boolean V;
    public final up5 a;
    public final ay b;
    public yw c;
    public yw d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final gy h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final bv s;
    public final byte w;
    public boolean x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public uw(Context context, up5 up5Var, ay ayVar, int i) {
        super(context);
        this.a = up5Var;
        this.b = ayVar;
        setWillNotDraw(false);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.e = imageReceiver;
        imageReceiver.G0 = true;
        imageReceiver.H0 = true;
        this.w = i;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.r = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.L = ot3.q(((o) up5Var).Y).k();
        bv bvVar = new bv(context, up5Var, ayVar, 1);
        this.s = bvVar;
        gy gyVar = new gy(context);
        this.h = gyVar;
        gyVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        gyVar.addView(textureView, o6f.e(-1, -2, 1));
        frameLayout.addView(gyVar, o6f.e(-1, -1, 17));
        addView(frameLayout, o6f.c(-2.0f, -1));
        addView(bvVar, o6f.c(-2.0f, -1));
    }

    private int getIconForCurrentState() {
        int i = this.J;
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 8;
        }
        return i == 3 ? 0 : 4;
    }

    @Override // mt3
    public final void C(boolean z) {
        e(false);
    }

    @Override // mt3
    public final void N(String str) {
        this.r.n(true, 1.0f);
        if (!this.Q) {
            e(true);
        } else {
            this.J = 2;
            a();
        }
    }

    public final void a() {
        int i = ((o) this.a).Y;
        int i2 = this.J;
        ImageReceiver imageReceiver = this.e;
        RadialProgress2 radialProgress2 = this.r;
        if (i2 == 0) {
            this.T = false;
            radialProgress2.n(false, 0.0f);
            boolean z = this.Q;
            ay ayVar = this.b;
            if (z) {
                imageReceiver.X(gu5.b(this.P), null, gu5.c(uf4.y(this.P.thumbs, 40, false, null, false), this.P), "80_80_b", null, this.P.size, null, ayVar.F, 1);
            } else {
                uf4.I(i).a0(this.P, ayVar.F, 1, 1);
            }
            this.J = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                imageReceiver.u0 = true;
                imageReceiver.u0(false);
                this.J = -1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                return;
            }
            return;
        }
        this.T = true;
        if (this.Q) {
            imageReceiver.c();
        } else {
            uf4.I(i).g(this.P);
        }
        this.J = 0;
        radialProgress2.setIcon(getIconForCurrentState(), false, true);
        invalidate();
    }

    public final void b(TL_iv.pageBlockVideo pageblockvideo, vw vwVar, boolean z, boolean z2) {
        up5 up5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        TL_iv.pageBlockVideo pageblockvideo2 = this.M;
        if (pageblockvideo2 != null && (videoPlayerHolderBase = (up5Var = this.a).x) != null && up5Var.y == this) {
            kp6 kp6Var = up5Var.E;
            long j = pageblockvideo2.video_id;
            vw a = vw.a(videoPlayerHolderBase, this);
            this.N = a;
            kp6Var.k(j, a);
        }
        this.M = pageblockvideo;
        this.N = vwVar;
        TLRPC.Document document = null;
        this.O = null;
        this.R = z;
        ay ayVar = this.b;
        if (ayVar != null) {
            document = zx.a(ayVar.F, pageblockvideo.video_id);
            this.P = document;
        } else {
            this.P = null;
        }
        this.Q = fc7.U4(document) || fc7.C3(this.P, false);
        this.x = z2;
        this.s.setVisibility(4);
        e(false);
        requestLayout();
    }

    public final void c(vw vwVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        vw vwVar2 = this.N;
        if (vwVar2 != null && (bitmap2 = vwVar.b) != null && (bitmap3 = vwVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            vwVar2 = this.N;
            vwVar2.b = null;
        }
        if (vwVar2 != null && vwVar.b == null && (bitmap = vwVar2.b) != null) {
            vwVar.a = vwVar2.a;
            vwVar.b = bitmap;
        }
        this.N = vwVar;
    }

    public final void d() {
        VideoPlayerHolderBase videoPlayerHolderBase;
        int visibility = getVisibility();
        ImageReceiver imageReceiver = this.e;
        if (visibility == 0 && isAttachedToWindow()) {
            if (this.V) {
                return;
            }
            this.V = true;
            imageReceiver.H();
            e(false);
            return;
        }
        if (this.V) {
            this.V = false;
            TL_iv.pageBlockVideo pageblockvideo = this.M;
            up5 up5Var = this.a;
            if (pageblockvideo != null && (videoPlayerHolderBase = up5Var.x) != null && up5Var.y == this) {
                kp6 kp6Var = up5Var.E;
                long j = pageblockvideo.video_id;
                vw a = vw.a(videoPlayerHolderBase, this);
                c(a);
                kp6Var.k(j, a);
            }
            imageReceiver.J();
            ot3.q(((o) up5Var).Y).v(this);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        int i = ((o) this.a).Y;
        String t = uf4.t(null, this.P);
        uf4.I(i);
        File L = uf4.L(this.P);
        uf4.I(i);
        boolean z2 = true;
        boolean z3 = L.exists() || uf4.M(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.r;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            ot3.q(i).v(this);
            if (this.Q) {
                this.J = -1;
            } else {
                this.J = 3;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ot3.q(i).a(t, null, this);
            vw vwVar = this.N;
            float f = 0.0f;
            if (vwVar == null || vwVar.b == null) {
                if (uf4.I(i).V(t)) {
                    this.J = 1;
                    Float s = fu5.z().s(t);
                    if (s != null) {
                        f = s.floatValue();
                    }
                } else if (!this.T && this.S && this.Q) {
                    this.J = 1;
                } else {
                    this.J = 0;
                }
                radialProgress2.setIcon(getIconForCurrentState(), z2, z);
                radialProgress2.n(false, f);
            } else {
                this.J = -1;
            }
            z2 = false;
            radialProgress2.setIcon(getIconForCurrentState(), z2, z);
            radialProgress2.n(false, f);
        }
        invalidate();
    }

    public View getChannelCell() {
        return this.s;
    }

    public TL_iv.pageBlockVideo getCurrentBlock() {
        return this.M;
    }

    public ImageReceiver getImageView() {
        return this.e;
    }

    @Override // mt3
    public int getObserverTag() {
        return this.L;
    }

    public TextureView getTextureView() {
        return this.n;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        this.r.n(true, Math.min(1.0f, j / j2));
        if (this.J != 1) {
            e(true);
        }
    }

    @Override // pyb
    public final void j(ArrayList arrayList) {
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.d;
        if (ywVar2 != null) {
            ywVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.M != null) {
            ImageReceiver imageReceiver = this.e;
            if (!imageReceiver.A() || imageReceiver.i1 != 1.0f) {
                canvas.drawRect(imageReceiver.Q0, o.q1);
            }
            imageReceiver.g(canvas);
            yw ywVar = this.c;
            up5 up5Var = this.a;
            int i = 0;
            if (ywVar != null) {
                canvas.save();
                canvas.translate(this.y, this.E);
                o.s(up5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.E + this.F);
                o.s(up5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            o.r(canvas, up5Var, this.M, getMeasuredHeight());
            super.onDraw(canvas);
            if (imageReceiver.R0) {
                this.r.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(wi6.M0(2131753918, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004d  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        TL_iv.pageBlockVideo pageblockvideo;
        int M;
        int i5;
        int i6;
        int i7;
        ay ayVar;
        boolean z;
        float f;
        int i8;
        int i9;
        int i10;
        Bitmap bitmap;
        boolean z2;
        float f2;
        float f3;
        float f4;
        int i11;
        int size = View.MeasureSpec.getSize(i);
        char c = 2;
        byte b = this.w;
        int i12 = 1;
        if (b == 1) {
            size = ((View) getParent()).getMeasuredWidth();
            i4 = ((View) getParent()).getMeasuredHeight();
        } else {
            if (b != 2) {
                i3 = size;
                i4 = 0;
                int i13 = ((o) this.a).Y;
                pageblockvideo = this.M;
                ImageReceiver imageReceiver = this.e;
                if (pageblockvideo != null) {
                    if (b != 0 || (i11 = pageblockvideo.level) <= 0) {
                        this.y = bm.M(18.0f);
                        M = i3 - bm.M(36.0f);
                        i5 = 0;
                        i6 = i3;
                    } else {
                        i5 = bm.M(18.0f) + bm.M(i11 * 14);
                        this.y = i5;
                        i6 = vu8.C(18.0f, i5, i3);
                        M = i6;
                    }
                    TLRPC.Document document = this.P;
                    ay ayVar2 = this.b;
                    if (document != null) {
                        int M2 = bm.M(48.0f);
                        TLRPC.PhotoSize y = uf4.y(this.P.thumbs, 48, false, null, false);
                        if (b == 0) {
                            int size2 = this.P.attributes.size();
                            int i14 = 0;
                            f = 2.0f;
                            while (true) {
                                if (i14 >= size2) {
                                    z2 = false;
                                    break;
                                }
                                char c2 = c;
                                if (this.P.attributes.get(i14) instanceof TLRPC.TL_documentAttributeVideo) {
                                    i4 = (int) ((i6 / r13.w) * r13.h);
                                    z2 = true;
                                    break;
                                } else {
                                    i14++;
                                    c = c2;
                                }
                            }
                            if (y != null) {
                                f2 = y.w;
                                f3 = y.h;
                            } else {
                                f2 = 100.0f;
                                f3 = 100.0f;
                            }
                            if (!z2) {
                                i4 = (int) ((i6 / f2) * f3);
                            }
                            if (this.O instanceof TL_iv.pageBlockCover) {
                                i4 = Math.min(i4, i6);
                                f4 = 100.0f;
                            } else {
                                Point point = bm.q;
                                f4 = 100.0f;
                                int max = (int) ((Math.max(point.x, point.y) - bm.M(56.0f)) * 0.9f);
                                if (i4 > max) {
                                    i6 = (int) ((max / f3) * f2);
                                    i5 += ((i3 - i5) - i6) / 2;
                                    i4 = max;
                                }
                            }
                            if (i4 == 0) {
                                i4 = bm.M(f4);
                            } else if (i4 < M2) {
                                i4 = M2;
                            }
                        } else {
                            f = 2.0f;
                            if (b == 2) {
                                if ((this.U.l & 2) == 0) {
                                    i6 -= bm.M(2.0f);
                                }
                                if ((this.U.l & 8) == 0) {
                                    int i15 = i6;
                                    i8 = i4;
                                    i4 -= bm.M(2.0f);
                                    i9 = i5;
                                    i10 = i15;
                                    imageReceiver.I0 = this.P;
                                    imageReceiver.g0(i9, (!this.x || b == 1 || b == 2 || this.M.level > 0) ? 0 : bm.M(8.0f), i10, i4);
                                    if (!this.R) {
                                        if (this.Q) {
                                            vw vwVar = this.N;
                                            if (vwVar == null || (bitmap = vwVar.b) == null) {
                                                this.S = ot3.q(i13).c(4, this.P.size);
                                                uf4.I(i13);
                                                File L = uf4.L(this.P);
                                                uf4.I(i13);
                                                File M3 = uf4.M(this.P, null, true, true);
                                                if (this.S || L.exists() || M3.exists()) {
                                                    imageReceiver.O = null;
                                                    imageReceiver.W(null, null, gu5.b(this.P), "200_200_pframe", gu5.c(y, this.P), "80_80_b", null, this.P.size, null, ayVar2.F, 1);
                                                } else {
                                                    imageReceiver.O = gu5.b(this.P);
                                                    imageReceiver.W(null, null, null, null, gu5.c(y, this.P), "80_80_b", null, this.P.size, null, ayVar2.F, 1);
                                                }
                                            } else {
                                                imageReceiver.O = null;
                                                imageReceiver.d0(bitmap);
                                            }
                                        } else {
                                            imageReceiver.O = null;
                                            imageReceiver.X(null, null, gu5.c(y, this.P), "80_80_b", null, 0L, null, ayVar2 != null ? ayVar2.F : null, 1);
                                        }
                                    }
                                    imageReceiver.S0 = true;
                                    float f5 = M2;
                                    float f6 = f;
                                    int y2 = (int) xr1.y(imageReceiver.N0, f5, f6, imageReceiver.L0);
                                    this.G = y2;
                                    int y3 = (int) xr1.y(imageReceiver.O0, f5, f6, imageReceiver.M0);
                                    this.H = y3;
                                    this.r.o(y2, y3, y2 + M2, M2 + y3);
                                    i7 = i8;
                                }
                            }
                        }
                        i9 = i5;
                        i10 = i6;
                        i8 = i4;
                        imageReceiver.I0 = this.P;
                        imageReceiver.g0(i9, (!this.x || b == 1 || b == 2 || this.M.level > 0) ? 0 : bm.M(8.0f), i10, i4);
                        if (!this.R) {
                        }
                        imageReceiver.S0 = true;
                        float f52 = M2;
                        float f62 = f;
                        int y22 = (int) xr1.y(imageReceiver.N0, f52, f62, imageReceiver.L0);
                        this.G = y22;
                        int y32 = (int) xr1.y(imageReceiver.O0, f52, f62, imageReceiver.M0);
                        this.H = y32;
                        this.r.o(y22, y32, y22 + M2, M2 + y32);
                        i7 = i8;
                    } else {
                        i7 = i4;
                    }
                    int M4 = (int) (imageReceiver.M0 + imageReceiver.O0 + bm.M(8.0f));
                    this.E = M4;
                    if (b == 0) {
                        TL_iv.pageBlockVideo pageblockvideo2 = this.M;
                        yw m = o.m(this.a, this, null, pageblockvideo2.caption.text, M, M4, pageblockvideo2, this.b);
                        this.c = m;
                        if (m != null) {
                            int height = this.c.d.getHeight() + bm.M(4.0f);
                            this.F = height;
                            i7 = nu9.w(4.0f, height, i7);
                            yw ywVar = this.c;
                            ywVar.s = this.y;
                            ywVar.w = this.E;
                        }
                        int i16 = i7;
                        TL_iv.pageBlockVideo pageblockvideo3 = this.M;
                        ayVar = ayVar2;
                        yw n = o.n(this.a, this, null, pageblockvideo3.caption.credit, M, 0, pageblockvideo3, (ayVar2 == null || !ayVar2.H) ? Layout.Alignment.ALIGN_NORMAL : gcb.a(), 0, this.b);
                        this.d = n;
                        if (n != null) {
                            i7 = this.d.d.getHeight() + bm.M(4.0f) + i16;
                            yw ywVar2 = this.d;
                            ywVar2.s = this.y;
                            ywVar2.w = this.E + this.F;
                        } else {
                            i7 = i16;
                        }
                    } else {
                        ayVar = ayVar2;
                    }
                    if (!this.x && b == 0 && this.M.level <= 0) {
                        i7 += bm.M(8.0f);
                    }
                    if ((this.O instanceof TL_iv.pageBlockCover) && ayVar != null) {
                        ArrayList arrayList = ayVar.e;
                        if (arrayList.size() > 1 && (arrayList.get(1) instanceof TL_iv.pageBlockChannel)) {
                            z = true;
                            i12 = (b != 2 || z) ? i7 : bm.M(8.0f) + i7;
                        }
                    }
                    z = false;
                    if (b != 2) {
                    }
                }
                bv bvVar = this.s;
                bvVar.measure(i, i2);
                bvVar.setTranslationY(imageReceiver.O0 - bm.M(39.0f));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                layoutParams.leftMargin = (int) imageReceiver.L0;
                layoutParams.topMargin = (int) imageReceiver.M0;
                layoutParams.width = (int) imageReceiver.N0;
                layoutParams.height = (int) imageReceiver.O0;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
            }
            float f7 = this.U.f;
            Point point2 = bm.q;
            i4 = (int) Math.ceil(f7 * Math.max(point2.x, point2.y) * 0.5f);
        }
        i3 = size;
        int i132 = ((o) this.a).Y;
        pageblockvideo = this.M;
        ImageReceiver imageReceiver2 = this.e;
        if (pageblockvideo != null) {
        }
        bv bvVar2 = this.s;
        bvVar2.measure(i, i2);
        bvVar2.setTranslationY(imageReceiver2.O0 - bm.M(39.0f));
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams2.leftMargin = (int) imageReceiver2.L0;
        layoutParams2.topMargin = (int) imageReceiver2.M0;
        layoutParams2.width = (int) imageReceiver2.N0;
        layoutParams2.height = (int) imageReceiver2.O0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r1 <= (bm.M(48.0f) + r0)) goto L29;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        bv bvVar = this.s;
        int visibility = bvVar.getVisibility();
        ay ayVar = this.b;
        if (visibility != 0 || y <= bvVar.getTranslationY() || y >= bvVar.getTranslationY() + bm.M(39.0f)) {
            if (motionEvent.getAction() == 0 && this.e.G(x, y)) {
                if (this.J != -1) {
                    if (x >= this.G && x <= bm.M(48.0f) + r2) {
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
                    this.a.b(ayVar, this.M);
                } else if (this.K) {
                    this.K = false;
                    playSoundEffect(0);
                    a();
                    invalidate();
                }
            } else if (motionEvent.getAction() == 3) {
                this.I = false;
            }
            if (!this.I && !this.K) {
                if (!o.i(this.a, this.b, motionEvent, this, this.c, this.y, this.E)) {
                    if (!o.i(this.a, this.b, motionEvent, this, this.d, this.y, this.E + this.F) && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                }
            }
        } else if (ayVar != null && ayVar.G != null) {
            motionEvent.getAction();
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        d();
    }

    @Override // mt3
    public final void m(long j, long j2) {
    }
}
