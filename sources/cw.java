// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cw extends View implements xje {
    public TL_iv.pageBlockEmbedPost H;
    public final mp5 a;
    public final my b;
    public final ImageReceiver c;
    public final sd0 d;
    public kx e;
    public kx f;
    public kx h;
    public kx n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public cw(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.a = mp5Var;
        this.b = myVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.o0(nm.M(20.0f));
        imageReceiver.g0(nm.M(32.0f), nm.M(8.0f), nm.M(40.0f), nm.M(40.0f));
        this.d = new sd0((ule) null);
    }

    @Override // xje
    public final void h(ArrayList arrayList) {
        kx kxVar = this.f;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.e;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
        kx kxVar3 = this.h;
        if (kxVar3 != null) {
            arrayList.add(kxVar3);
        }
        kx kxVar4 = this.n;
        if (kxVar4 != null) {
            arrayList.add(kxVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.f;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.e;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
        kx kxVar3 = this.h;
        if (kxVar3 != null) {
            kxVar3.k(this);
        }
        kx kxVar4 = this.n;
        if (kxVar4 != null) {
            kxVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.f;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.e;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
        kx kxVar3 = this.h;
        if (kxVar3 != null) {
            kxVar3.h(this);
        }
        kx kxVar4 = this.n;
        if (kxVar4 != null) {
            kxVar4.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.H;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof dy;
            mp5 mp5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.g(canvas);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(nm.M((this.r ? 54 : 0) + 32), nm.M(this.e != null ? 10.0f : 19.0f));
                    l.s(mp5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(nm.M((this.r ? 54 : 0) + 32), nm.M(29.0f));
                    l.s(mp5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(nm.M(18.0f), nm.M(6.0f), nm.M(20.0f), this.y - (this.H.level == 0 ? nm.M(6.0f) : 0), l.v1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                l.s(mp5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                l.s(mp5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(fj6.M0(2131754862, null));
        if (this.f != null) {
            sb.append(", ");
            sb.append(this.f.d.getText());
        }
        if (this.e != null) {
            sb.append(", ");
            sb.append(this.e.d.getText());
        }
        if (this.h != null) {
            sb.append(", ");
            sb.append(this.h.d.getText());
        }
        if (this.n != null) {
            sb.append(", ");
            sb.append(this.n.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        kx kxVar;
        kx n;
        kx kxVar2;
        kx kxVar3;
        kx kxVar4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.H;
        int i3 = 1;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof dy;
            my myVar = this.b;
            if (z) {
                this.s = nm.M(18.0f);
                this.w = nm.M(4.0f);
                int M = size - nm.M(50.0f);
                TL_iv.pageBlockEmbedPost pageblockembedpost2 = this.H;
                kx m = l.m(this.a, this, null, pageblockembedpost2.caption.text, M, this.w, pageblockembedpost2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + nm.M(4.0f);
                    this.x = height;
                    r14 = nm.M(4.0f) + height;
                }
                TL_iv.pageBlockEmbedPost pageblockembedpost3 = this.H;
                kx n2 = l.n(this.a, this, null, pageblockembedpost3.caption.credit, M, 0, pageblockembedpost3, myVar.K ? mab.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + nm.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = pageblockembedpost.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo f = ly.f(myVar.I, j);
                    boolean z3 = f instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.H.author;
                        sd0 sd0Var = this.d;
                        sd0Var.j(0L, str, null, null);
                        kxVar = null;
                        this.c.a0(au5.i(pg4.y(f.sizes, nm.M(40.0f), true, null, false), f), "40_40", sd0Var, 0L, null, myVar.I, 1);
                        String str2 = this.H.author;
                        int M2 = size - nm.M((!this.r ? 54 : 0) + 50);
                        TL_iv.pageBlockEmbedPost pageblockembedpost4 = this.H;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        kx kxVar5 = kxVar;
                        n = l.n(this.a, this, str2, null, M2, 0, pageblockembedpost4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = nm.M((this.r ? 54 : 0) + 32);
                            this.f.w = nm.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.H.date == 0) {
                            this.e = l.m(this.a, this, fj6.D0().h0().format(this.H.date * 1000), null, size - nm.M((this.r ? 54 : 0) + 50), nm.M(29.0f), this.H, this.b);
                        } else {
                            this.e = kxVar5;
                        }
                        int M3 = nm.M(56.0f);
                        if (this.H.blocks.isEmpty()) {
                            this.h = kxVar5;
                            this.n = kxVar5;
                        } else {
                            this.s = nm.M(32.0f);
                            this.w = nm.M(56.0f);
                            int M4 = size - nm.M(50.0f);
                            TL_iv.pageBlockEmbedPost pageblockembedpost5 = this.H;
                            kx m2 = l.m(this.a, this, null, pageblockembedpost5.caption.text, M4, this.w, pageblockembedpost5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + nm.M(4.0f);
                                this.x = height2;
                                M3 = y69.v(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            TL_iv.pageBlockEmbedPost pageblockembedpost6 = this.H;
                            kx n3 = l.n(this.a, this, null, pageblockembedpost6.caption.credit, M4, 0, pageblockembedpost6, myVar.K ? mab.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + nm.M(4.0f) + i4 : i4;
                        }
                        kxVar2 = this.e;
                        if (kxVar2 != null) {
                            kxVar2.s = nm.M((this.r ? 54 : 0) + 32);
                            this.e.w = nm.M(29.0f);
                        }
                        kxVar3 = this.h;
                        if (kxVar3 != null) {
                            kxVar3.s = this.s;
                            kxVar3.w = this.w;
                        }
                        kxVar4 = this.n;
                        if (kxVar4 != null) {
                            kxVar4.s = this.s;
                            kxVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                kxVar = null;
                String str22 = this.H.author;
                int M22 = size - nm.M((!this.r ? 54 : 0) + 50);
                TL_iv.pageBlockEmbedPost pageblockembedpost42 = this.H;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                kx kxVar52 = kxVar;
                n = l.n(this.a, this, str22, null, M22, 0, pageblockembedpost42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.H.date == 0) {
                }
                int M32 = nm.M(56.0f);
                if (this.H.blocks.isEmpty()) {
                }
                kxVar2 = this.e;
                if (kxVar2 != null) {
                }
                kxVar3 = this.h;
                if (kxVar3 != null) {
                }
                kxVar4 = this.n;
                if (kxVar4 != null) {
                }
                i3 = M32;
            }
            this.y = i3;
        }
        setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.h, this.s, this.w)) {
            return true;
        }
        return l.i(this.a, this.b, motionEvent, this, this.n, this.s, this.w + this.x) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockEmbedPost pageblockembedpost) {
        this.H = pageblockembedpost;
        requestLayout();
    }
}
