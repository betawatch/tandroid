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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tw extends FrameLayout implements ss3, kub {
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
    public uw N;
    public TL_iv.PageBlock O;
    public TLRPC.Document P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public u97 U;
    public boolean V;
    public final jo5 a;
    public final zx b;
    public xw c;
    public xw d;
    public final ImageReceiver e;
    public final FrameLayout f;
    public final fy h;
    public final TextureView n;
    public final RadialProgress2 r;
    public final av s;
    public final byte w;
    public boolean x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public tw(Context context, jo5 jo5Var, zx zxVar, int i) {
        super(context);
        this.a = jo5Var;
        this.b = zxVar;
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
        this.L = us3.q(((o) jo5Var).Y).k();
        av avVar = new av(context, jo5Var, zxVar, 1);
        this.s = avVar;
        fy fyVar = new fy(context);
        this.h = fyVar;
        fyVar.setResizeMode(0);
        TextureView textureView = new TextureView(context);
        this.n = textureView;
        textureView.setOpaque(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f = frameLayout;
        fyVar.addView(textureView, b1f.e(-1, -2, 1));
        frameLayout.addView(fyVar, b1f.e(-1, -1, 17));
        addView(frameLayout, b1f.c(-2.0f, -1));
        addView(avVar, b1f.c(-2.0f, -1));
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

    @Override // ss3
    public final void C(boolean z) {
        e(false);
    }

    @Override // ss3
    public final void O(String str) {
        this.r.o(true, 1.0f);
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
            radialProgress2.o(false, 0.0f);
            boolean z = this.Q;
            zx zxVar = this.b;
            if (z) {
                imageReceiver.Z(vs5.b(this.P), null, vs5.c(gf4.x(this.P.thumbs, 40, false, null, false), this.P), "80_80_b", null, this.P.size, null, zxVar.F, 1);
            } else {
                gf4.H(i).Z(this.P, zxVar.F, 1, 1);
            }
            this.J = 1;
            radialProgress2.setIcon(getIconForCurrentState(), true, true);
            invalidate();
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                imageReceiver.u0 = true;
                imageReceiver.w0(false);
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
            gf4.H(i).g(this.P);
        }
        this.J = 0;
        radialProgress2.setIcon(getIconForCurrentState(), false, true);
        invalidate();
    }

    public final void b(TL_iv.pageBlockVideo pageblockvideo, uw uwVar, boolean z, boolean z2) {
        jo5 jo5Var;
        VideoPlayerHolderBase videoPlayerHolderBase;
        TL_iv.pageBlockVideo pageblockvideo2 = this.M;
        if (pageblockvideo2 != null && (videoPlayerHolderBase = (jo5Var = this.a).x) != null && jo5Var.y == this) {
            vn6 vn6Var = jo5Var.E;
            long j = pageblockvideo2.video_id;
            uw a = uw.a(videoPlayerHolderBase, this);
            this.N = a;
            vn6Var.k(j, a);
        }
        this.M = pageblockvideo;
        this.N = uwVar;
        TLRPC.Document document = null;
        this.O = null;
        this.R = z;
        zx zxVar = this.b;
        if (zxVar != null) {
            document = yx.a(zxVar.F, pageblockvideo.video_id);
            this.P = document;
        } else {
            this.P = null;
        }
        this.Q = ca7.K4(document) || ca7.t3(this.P, false);
        this.x = z2;
        this.s.setVisibility(4);
        e(false);
        requestLayout();
    }

    public final void c(uw uwVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        uw uwVar2 = this.N;
        if (uwVar2 != null && (bitmap2 = uwVar.b) != null && (bitmap3 = uwVar2.b) != null && bitmap2 != bitmap3) {
            bitmap3.recycle();
            uwVar2 = this.N;
            uwVar2.b = null;
        }
        if (uwVar2 != null && uwVar.b == null && (bitmap = uwVar2.b) != null) {
            uwVar.a = uwVar2.a;
            uwVar.b = bitmap;
        }
        this.N = uwVar;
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
            imageReceiver.I();
            e(false);
            return;
        }
        if (this.V) {
            this.V = false;
            TL_iv.pageBlockVideo pageblockvideo = this.M;
            jo5 jo5Var = this.a;
            if (pageblockvideo != null && (videoPlayerHolderBase = jo5Var.x) != null && jo5Var.y == this) {
                vn6 vn6Var = jo5Var.E;
                long j = pageblockvideo.video_id;
                uw a = uw.a(videoPlayerHolderBase, this);
                c(a);
                vn6Var.k(j, a);
            }
            imageReceiver.K();
            us3.q(((o) jo5Var).Y).v(this);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        int i = ((o) this.a).Y;
        String s = gf4.s(null, this.P);
        gf4.H(i);
        File K = gf4.K(this.P);
        gf4.H(i);
        boolean z2 = true;
        boolean z3 = K.exists() || gf4.L(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.r;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            us3.q(i).v(this);
            if (this.Q) {
                this.J = -1;
            } else {
                this.J = 3;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            us3.q(i).a(s, null, this);
            uw uwVar = this.N;
            float f = 0.0f;
            if (uwVar == null || uwVar.b == null) {
                if (gf4.H(i).U(s)) {
                    this.J = 1;
                    Float s2 = us5.z().s(s);
                    if (s2 != null) {
                        f = s2.floatValue();
                    }
                } else if (!this.T && this.S && this.Q) {
                    this.J = 1;
                } else {
                    this.J = 0;
                }
                radialProgress2.setIcon(getIconForCurrentState(), z2, z);
                radialProgress2.o(false, f);
            } else {
                this.J = -1;
            }
            z2 = false;
            radialProgress2.setIcon(getIconForCurrentState(), z2, z);
            radialProgress2.o(false, f);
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

    @Override // ss3
    public int getObserverTag() {
        return this.L;
    }

    public TextureView getTextureView() {
        return this.n;
    }

    @Override // ss3
    public final void h(long j, long j2) {
        this.r.o(true, Math.min(1.0f, j / j2));
        if (this.J != 1) {
            e(true);
        }
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.M != null) {
            ImageReceiver imageReceiver = this.e;
            if (!imageReceiver.B() || imageReceiver.i1 != 1.0f) {
                canvas.drawRect(imageReceiver.Q0, o.q1);
            }
            imageReceiver.h(canvas, null);
            xw xwVar = this.c;
            jo5 jo5Var = this.a;
            int i = 0;
            if (xwVar != null) {
                canvas.save();
                canvas.translate(this.y, this.E);
                o.s(jo5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.y, this.E + this.F);
                o.s(jo5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
            o.r(canvas, jo5Var, this.M, getMeasuredHeight());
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
        StringBuilder sb = new StringBuilder(jh6.M0(2131753918, null));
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
        zx zxVar;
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
                        this.y = am.M(18.0f);
                        M = i3 - am.M(36.0f);
                        i5 = 0;
                        i6 = i3;
                    } else {
                        i5 = am.M(18.0f) + am.M(i11 * 14);
                        this.y = i5;
                        i6 = zr8.D(18.0f, i5, i3);
                        M = i6;
                    }
                    TLRPC.Document document = this.P;
                    zx zxVar2 = this.b;
                    if (document != null) {
                        int M2 = am.M(48.0f);
                        TLRPC.PhotoSize x = gf4.x(this.P.thumbs, 48, false, null, false);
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
                            if (x != null) {
                                f2 = x.w;
                                f3 = x.h;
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
                                Point point = am.q;
                                f4 = 100.0f;
                                int max = (int) ((Math.max(point.x, point.y) - am.M(56.0f)) * 0.9f);
                                if (i4 > max) {
                                    i6 = (int) ((max / f3) * f2);
                                    i5 += ((i3 - i5) - i6) / 2;
                                    i4 = max;
                                }
                            }
                            if (i4 == 0) {
                                i4 = am.M(f4);
                            } else if (i4 < M2) {
                                i4 = M2;
                            }
                        } else {
                            f = 2.0f;
                            if (b == 2) {
                                if ((this.U.l & 2) == 0) {
                                    i6 -= am.M(2.0f);
                                }
                                if ((this.U.l & 8) == 0) {
                                    int i15 = i6;
                                    i8 = i4;
                                    i4 -= am.M(2.0f);
                                    i9 = i5;
                                    i10 = i15;
                                    imageReceiver.I0 = this.P;
                                    imageReceiver.i0(i9, (!this.x || b == 1 || b == 2 || this.M.level > 0) ? 0 : am.M(8.0f), i10, i4);
                                    if (!this.R) {
                                        if (this.Q) {
                                            uw uwVar = this.N;
                                            if (uwVar == null || (bitmap = uwVar.b) == null) {
                                                this.S = us3.q(i13).c(4, this.P.size);
                                                gf4.H(i13);
                                                File K = gf4.K(this.P);
                                                gf4.H(i13);
                                                File L = gf4.L(this.P, null, true, true);
                                                if (this.S || K.exists() || L.exists()) {
                                                    imageReceiver.O = null;
                                                    imageReceiver.Y(null, null, vs5.b(this.P), "200_200_pframe", vs5.c(x, this.P), "80_80_b", null, this.P.size, null, zxVar2.F, 1);
                                                } else {
                                                    imageReceiver.O = vs5.b(this.P);
                                                    imageReceiver.Y(null, null, null, null, vs5.c(x, this.P), "80_80_b", null, this.P.size, null, zxVar2.F, 1);
                                                }
                                            } else {
                                                imageReceiver.O = null;
                                                imageReceiver.f0(bitmap);
                                            }
                                        } else {
                                            imageReceiver.O = null;
                                            imageReceiver.Z(null, null, vs5.c(x, this.P), "80_80_b", null, 0L, null, zxVar2 != null ? zxVar2.F : null, 1);
                                        }
                                    }
                                    imageReceiver.S0 = true;
                                    float f5 = M2;
                                    float f6 = f;
                                    int y = (int) kq1.y(imageReceiver.N0, f5, f6, imageReceiver.L0);
                                    this.G = y;
                                    int y2 = (int) kq1.y(imageReceiver.O0, f5, f6, imageReceiver.M0);
                                    this.H = y2;
                                    this.r.p(y, y2, y + M2, M2 + y2);
                                    i7 = i8;
                                }
                            }
                        }
                        i9 = i5;
                        i10 = i6;
                        i8 = i4;
                        imageReceiver.I0 = this.P;
                        imageReceiver.i0(i9, (!this.x || b == 1 || b == 2 || this.M.level > 0) ? 0 : am.M(8.0f), i10, i4);
                        if (!this.R) {
                        }
                        imageReceiver.S0 = true;
                        float f52 = M2;
                        float f62 = f;
                        int y3 = (int) kq1.y(imageReceiver.N0, f52, f62, imageReceiver.L0);
                        this.G = y3;
                        int y22 = (int) kq1.y(imageReceiver.O0, f52, f62, imageReceiver.M0);
                        this.H = y22;
                        this.r.p(y3, y22, y3 + M2, M2 + y22);
                        i7 = i8;
                    } else {
                        i7 = i4;
                    }
                    int M3 = (int) (imageReceiver.M0 + imageReceiver.O0 + am.M(8.0f));
                    this.E = M3;
                    if (b == 0) {
                        TL_iv.pageBlockVideo pageblockvideo2 = this.M;
                        xw m = o.m(this.a, this, null, pageblockvideo2.caption.text, M, M3, pageblockvideo2, this.b);
                        this.c = m;
                        if (m != null) {
                            int height = this.c.d.getHeight() + am.M(4.0f);
                            this.F = height;
                            i7 = gp9.w(4.0f, height, i7);
                            xw xwVar = this.c;
                            xwVar.s = this.y;
                            xwVar.w = this.E;
                        }
                        int i16 = i7;
                        TL_iv.pageBlockVideo pageblockvideo3 = this.M;
                        zxVar = zxVar2;
                        xw n = o.n(this.a, this, null, pageblockvideo3.caption.credit, M, 0, pageblockvideo3, (zxVar2 == null || !zxVar2.H) ? Layout.Alignment.ALIGN_NORMAL : u8b.a(), 0, this.b);
                        this.d = n;
                        if (n != null) {
                            i7 = this.d.d.getHeight() + am.M(4.0f) + i16;
                            xw xwVar2 = this.d;
                            xwVar2.s = this.y;
                            xwVar2.w = this.E + this.F;
                        } else {
                            i7 = i16;
                        }
                    } else {
                        zxVar = zxVar2;
                    }
                    if (!this.x && b == 0 && this.M.level <= 0) {
                        i7 += am.M(8.0f);
                    }
                    if ((this.O instanceof TL_iv.pageBlockCover) && zxVar != null) {
                        ArrayList arrayList = zxVar.e;
                        if (arrayList.size() > 1 && (arrayList.get(1) instanceof TL_iv.pageBlockChannel)) {
                            z = true;
                            i12 = (b != 2 || z) ? i7 : am.M(8.0f) + i7;
                        }
                    }
                    z = false;
                    if (b != 2) {
                    }
                }
                av avVar = this.s;
                avVar.measure(i, i2);
                avVar.setTranslationY(imageReceiver.O0 - am.M(39.0f));
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
                layoutParams.leftMargin = (int) imageReceiver.L0;
                layoutParams.topMargin = (int) imageReceiver.M0;
                layoutParams.width = (int) imageReceiver.N0;
                layoutParams.height = (int) imageReceiver.O0;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
            }
            float f7 = this.U.f;
            Point point2 = am.q;
            i4 = (int) Math.ceil(f7 * Math.max(point2.x, point2.y) * 0.5f);
        }
        i3 = size;
        int i132 = ((o) this.a).Y;
        pageblockvideo = this.M;
        ImageReceiver imageReceiver2 = this.e;
        if (pageblockvideo != null) {
        }
        av avVar2 = this.s;
        avVar2.measure(i, i2);
        avVar2.setTranslationY(imageReceiver2.O0 - am.M(39.0f));
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams2.leftMargin = (int) imageReceiver2.L0;
        layoutParams2.topMargin = (int) imageReceiver2.M0;
        layoutParams2.width = (int) imageReceiver2.N0;
        layoutParams2.height = (int) imageReceiver2.O0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i12, TLObject.FLAG_30));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r1 <= (am.M(48.0f) + r0)) goto L29;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        av avVar = this.s;
        int visibility = avVar.getVisibility();
        zx zxVar = this.b;
        if (visibility != 0 || y <= avVar.getTranslationY() || y >= avVar.getTranslationY() + am.M(39.0f)) {
            if (motionEvent.getAction() == 0 && this.e.H(x, y)) {
                if (this.J != -1) {
                    if (x >= this.G && x <= am.M(48.0f) + r2) {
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
                    this.a.b(zxVar, this.M);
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
        } else if (zxVar != null && zxVar.G != null) {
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

    @Override // ss3
    public final void m(long j, long j2) {
    }
}
