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
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lw extends FrameLayout implements zt3, xje {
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
    public ub7 V;
    public Drawable W;
    public final mp5 a;
    public boolean a0;
    public final my b;
    public kx c;
    public kx d;
    public final ImageReceiver e;
    public final RadialProgress2 f;
    public final nv h;
    public final byte n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public lw(Context context, mp5 mp5Var, my myVar, int i) {
        super(context);
        this.a = mp5Var;
        this.b = myVar;
        setWillNotDraw(false);
        this.e = new ImageReceiver(this);
        nv nvVar = new nv(context, mp5Var, myVar, 1);
        this.h = nvVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.f = radialProgress2;
        radialProgress2.d = -1;
        radialProgress2.setColors(1711276032, 2130706432, -1, -2500135);
        this.Q = bu3.q(((l) mp5Var).b0).k();
        addView(nvVar, euh.c(-2.0f, -1));
        this.n = i;
    }

    private int getIconForCurrentState() {
        int i = this.J;
        if (i == 0) {
            return 2;
        }
        return i == 1 ? 3 : 4;
    }

    @Override // zt3
    public final void H(boolean z) {
        b(false);
    }

    @Override // zt3
    public final void T(String str) {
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
            TLRPC.Photo d = ly.d(pageblockphoto2.photo_id, this.S);
            if (d != null) {
                this.L = pg4.y(d.sizes, nm.b1(false), false, null, false);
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
        String t = pg4.t(null, this.L);
        pg4.I(i);
        File M = pg4.M(this.L, null, true, true);
        pg4.I(i);
        File M2 = pg4.M(this.L, null, false, true);
        boolean z2 = M.exists() || (M2 != null && M2.exists());
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.f;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z2) {
            bu3.q(i).v(this);
            this.J = -1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            bu3.q(i).a(t, null, this);
            float f = 0.0f;
            if (this.a0 || pg4.I(i).V(t)) {
                this.J = 1;
                Float s = zt5.z().s(t);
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

    @Override // zt3
    public int getObserverTag() {
        return this.Q;
    }

    @Override // xje
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override // zt3
    public final void j(long j, long j2) {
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
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.J();
        bu3.q(((l) this.a).b0).v(this);
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.h(this);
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
        if (!TextUtils.isEmpty(this.R.url) && !(this.P instanceof ezf)) {
            int measuredWidth = getMeasuredWidth() - nm.M(35.0f);
            int M = (int) (imageReceiver.P0 + nm.M(11.0f));
            this.W.setBounds(measuredWidth, M, nm.M(24.0f) + measuredWidth, nm.M(24.0f) + M);
            this.W.draw(canvas2);
        }
        kx kxVar = this.c;
        mp5 mp5Var = this.a;
        int i = 0;
        if (kxVar != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w);
            l.s(mp5Var, canvas2, this, 0);
            this.c.d(canvas2, this);
            canvas2.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas2.save();
            canvas2.translate(this.s, this.w + this.x);
            l.s(mp5Var, canvas2, this, i);
            this.d.d(canvas2, this);
            canvas2.restore();
        }
        l.r(canvas2, mp5Var, this.R, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(fj6.M0(2131753901, null));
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
        my myVar;
        boolean z;
        kx kxVar;
        kx kxVar2;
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
                    this.P = ly.d(pageblockphoto.photo_id, this.S);
                    int M2 = nm.M(48.0f);
                    if (b != 0 || (i13 = this.R.level) <= 0) {
                        this.s = nm.M(18.0f);
                        M = i3 - nm.M(36.0f);
                        i5 = 0;
                        i6 = i3;
                    } else {
                        i5 = nm.M(18.0f) + nm.M(i13 * 14);
                        this.s = i5;
                        i6 = nu8.C(18.0f, i5, i3);
                        M = i6;
                    }
                    TLRPC.Photo photo = this.P;
                    my myVar2 = this.b;
                    if (photo == null || (this.L == null && !(photo instanceof ezf))) {
                        i7 = i4;
                    } else {
                        TLRPC.PhotoSize y = pg4.y(photo.sizes, 40, true, null, false);
                        this.N = y;
                        TLRPC.PhotoSize photoSize = this.L;
                        if (photoSize == y) {
                            this.N = null;
                        }
                        TLRPC.Photo photo2 = this.P;
                        if (photo2 instanceof ezf) {
                            ezf ezfVar = (ezf) photo2;
                            i8 = ezfVar.d;
                            i9 = ezfVar.e;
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
                                Point point = nm.q;
                                int max = (int) ((Math.max(point.x, point.y) - nm.M(56.0f)) * 0.9f);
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
                                    i6 -= nm.M(2.0f);
                                }
                                int M3 = (this.V.l & 8) == 0 ? i4 - nm.M(2.0f) : i4;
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
                                imageReceiver.g0(i11, (!this.r || b == 1 || b == 2 || this.R.level > 0) ? 0.0f : nm.M(8.0f), i12, i4);
                                if (b != 0) {
                                    this.M = null;
                                } else {
                                    Locale locale = Locale.US;
                                    this.M = sh4.o(i12, i4, "_");
                                }
                                this.O = "80_80_b";
                                l lVar = (l) this.a;
                                this.a0 = (bu3.q(lVar.b0).m() & 1) == 0;
                                if (!this.U) {
                                    TLRPC.Photo photo3 = this.P;
                                    if (photo3 instanceof ezf) {
                                        this.a0 = true;
                                        imageReceiver.R = null;
                                        fzf.g((ezf) photo3, imageReceiver, new b1(this, (byte) 26));
                                    } else {
                                        pg4.I(lVar.b0);
                                        File M4 = pg4.M(this.L, null, true, true);
                                        if (this.a0 || M4.exists()) {
                                            imageReceiver.R = null;
                                            imageReceiver.X(au5.i(this.L, this.P), this.M, au5.i(this.N, this.P), this.O, null, this.L.size, null, myVar2 != null ? myVar2.I : null, 1);
                                        } else {
                                            imageReceiver.R = au5.i(this.L, this.P);
                                            imageReceiver.X(null, this.M, au5.i(this.N, this.P), this.O, null, this.L.size, null, myVar2 != null ? myVar2.I : null, 1);
                                        }
                                    }
                                }
                                float f4 = M2;
                                float f5 = f;
                                int x = (int) oq1.x(imageReceiver.Q0, f4, f5, imageReceiver.O0);
                                this.y = x;
                                int x2 = (int) oq1.x(imageReceiver.R0, f4, f5, imageReceiver.P0);
                                this.H = x2;
                                this.f.o(x, x2, x + M2, M2 + x2);
                                i7 = i10;
                            }
                        }
                        i11 = i5;
                        i12 = i6;
                        i10 = i4;
                        imageReceiver.g0(i11, (!this.r || b == 1 || b == 2 || this.R.level > 0) ? 0.0f : nm.M(8.0f), i12, i4);
                        if (b != 0) {
                        }
                        this.O = "80_80_b";
                        l lVar2 = (l) this.a;
                        this.a0 = (bu3.q(lVar2.b0).m() & 1) == 0;
                        if (!this.U) {
                        }
                        float f42 = M2;
                        float f52 = f;
                        int x3 = (int) oq1.x(imageReceiver.Q0, f42, f52, imageReceiver.O0);
                        this.y = x3;
                        int x22 = (int) oq1.x(imageReceiver.R0, f42, f52, imageReceiver.P0);
                        this.H = x22;
                        this.f.o(x3, x22, x3 + M2, M2 + x22);
                        i7 = i10;
                    }
                    int M5 = (int) (imageReceiver.P0 + imageReceiver.R0 + nm.M(8.0f));
                    this.w = M5;
                    if (b == 0) {
                        TL_iv.pageBlockPhoto pageblockphoto2 = this.R;
                        kx m = l.m(this.a, this, null, pageblockphoto2.caption.text, M, M5, pageblockphoto2, this.b);
                        this.c = m;
                        if (m != null) {
                            int height = this.c.d.getHeight() + nm.M(4.0f);
                            this.x = height;
                            i7 = y69.v(4.0f, height, i7);
                        }
                        int i18 = i7;
                        TL_iv.pageBlockPhoto pageblockphoto3 = this.R;
                        myVar = myVar2;
                        kx n = l.n(this.a, this, null, pageblockphoto3.caption.credit, M, this.w + this.x, pageblockphoto3, (myVar2 == null || !myVar2.K) ? Layout.Alignment.ALIGN_NORMAL : mab.a(), 0, this.b);
                        this.d = n;
                        i7 = n != null ? this.d.d.getHeight() + nm.M(4.0f) + i18 : i18;
                    } else {
                        myVar = myVar2;
                    }
                    if (!this.r && b == 0 && this.R.level <= 0) {
                        i7 += nm.M(8.0f);
                    }
                    if ((this.T instanceof TL_iv.pageBlockCover) && myVar != null) {
                        ArrayList arrayList = myVar.e;
                        if (arrayList.size() > 1 && (arrayList.get(1) instanceof TL_iv.pageBlockChannel)) {
                            z = true;
                            i14 = (b != 2 || z) ? i7 : nm.M(8.0f) + i7;
                            kxVar = this.c;
                            if (kxVar != null) {
                                kxVar.s = this.s;
                                kxVar.w = this.w;
                            }
                            kxVar2 = this.d;
                            if (kxVar2 != null) {
                                kxVar2.s = this.s;
                                kxVar2.w = this.w + this.x;
                            }
                        }
                    }
                    z = false;
                    if (b != 2) {
                    }
                    kxVar = this.c;
                    if (kxVar != null) {
                    }
                    kxVar2 = this.d;
                    if (kxVar2 != null) {
                    }
                }
                nv nvVar = this.h;
                nvVar.measure(i, i2);
                nvVar.setTranslationY(imageReceiver.R0 - nm.M(39.0f));
                setMeasuredDimension(i3, i14);
            }
            float f6 = this.V.f;
            Point point2 = nm.q;
            i4 = (int) Math.ceil(f6 * Math.max(point2.x, point2.y) * 0.5f);
        }
        i3 = size;
        pageblockphoto = this.R;
        ImageReceiver imageReceiver2 = this.e;
        if (pageblockphoto != null) {
        }
        nv nvVar2 = this.h;
        nvVar2.measure(i, i2);
        nvVar2.setTranslationY(imageReceiver2.R0 - nm.M(39.0f));
        setMeasuredDimension(i3, i14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r1 <= (nm.M(48.0f) + r0)) goto L29;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        nv nvVar = this.h;
        int visibility = nvVar.getVisibility();
        my myVar = this.b;
        if (visibility != 0 || y <= nvVar.getTranslationY() || y >= nvVar.getTranslationY() + nm.M(39.0f)) {
            int action = motionEvent.getAction();
            ImageReceiver imageReceiver = this.e;
            if (action == 0 && imageReceiver.G(x, y)) {
                if (this.J != -1) {
                    if (x >= this.y && x <= nm.M(48.0f) + r2) {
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
                    this.a.b(myVar, this.R);
                } else if (this.K) {
                    this.K = false;
                    playSoundEffect(0);
                    if (this.L != null) {
                        int i = this.J;
                        RadialProgress2 radialProgress2 = this.f;
                        if (i == 0) {
                            radialProgress2.n(true, 0.0f);
                            imageReceiver.X(au5.i(this.L, this.P), this.M, au5.i(this.N, this.P), this.O, null, this.L.size, null, this.S, 1);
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
        } else if (myVar != null && myVar.J != null) {
            motionEvent.getAction();
            return true;
        }
        return true;
    }

    public void setParentBlock(TL_iv.PageBlock pageBlock) {
        TL_iv.pageBlockChannel pageblockchannel;
        this.T = pageBlock;
        my myVar = this.b;
        if (myVar == null || (pageblockchannel = myVar.J) == null || !(pageBlock instanceof TL_iv.pageBlockCover)) {
            return;
        }
        nv nvVar = this.h;
        nvVar.setBlock(pageblockchannel);
        nvVar.setVisibility(0);
    }

    @Override // zt3
    public final void n(long j, long j2) {
    }
}
