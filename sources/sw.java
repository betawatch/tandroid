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
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sw extends View implements l6c {
    public TL_iv.pageBlockEmbedPost H;
    public final iv5 a;
    public final dz b;
    public final ImageReceiver c;
    public final le0 d;
    public ay e;
    public ay f;
    public ay h;
    public ay n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public sw(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.a = iv5Var;
        this.b = dzVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.p0(cn.M(20.0f));
        imageReceiver.h0(cn.M(32.0f), cn.M(8.0f), cn.M(40.0f), cn.M(40.0f));
        this.d = new le0((h8c) null);
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.f;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
        ay ayVar3 = this.h;
        if (ayVar3 != null) {
            arrayList.add(ayVar3);
        }
        ay ayVar4 = this.n;
        if (ayVar4 != null) {
            arrayList.add(ayVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.f;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
        ay ayVar3 = this.h;
        if (ayVar3 != null) {
            ayVar3.k(this);
        }
        ay ayVar4 = this.n;
        if (ayVar4 != null) {
            ayVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.f;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
        ay ayVar3 = this.h;
        if (ayVar3 != null) {
            ayVar3.h(this);
        }
        ay ayVar4 = this.n;
        if (ayVar4 != null) {
            ayVar4.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.H;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof uy;
            iv5 iv5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.g(canvas);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(cn.M((this.r ? 54 : 0) + 32), cn.M(this.e != null ? 10.0f : 19.0f));
                    o.s(iv5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(cn.M((this.r ? 54 : 0) + 32), cn.M(29.0f));
                    o.s(iv5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(cn.M(18.0f), cn.M(6.0f), cn.M(20.0f), this.y - (this.H.level == 0 ? cn.M(6.0f) : 0), o.v1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(iv5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(iv5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(xo6.M0(2131754862, null));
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
        ay ayVar;
        ay n;
        ay ayVar2;
        ay ayVar3;
        ay ayVar4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.H;
        int i3 = 1;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof uy;
            dz dzVar = this.b;
            if (z) {
                this.s = cn.M(18.0f);
                this.w = cn.M(4.0f);
                int M = size - cn.M(50.0f);
                TL_iv.pageBlockEmbedPost pageblockembedpost2 = this.H;
                ay m = o.m(this.a, this, null, pageblockembedpost2.caption.text, M, this.w, pageblockembedpost2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + cn.M(4.0f);
                    this.x = height;
                    r14 = cn.M(4.0f) + height;
                }
                TL_iv.pageBlockEmbedPost pageblockembedpost3 = this.H;
                ay n2 = o.n(this.a, this, null, pageblockembedpost3.caption.credit, M, 0, pageblockembedpost3, dzVar.K ? ekb.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + cn.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = pageblockembedpost.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo e = cz.e(dzVar.I, j);
                    boolean z3 = e instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.H.author;
                        le0 le0Var = this.d;
                        le0Var.j(0L, str, null, null);
                        ayVar = null;
                        this.c.b0(xz5.i(ok4.y(e.sizes, cn.M(40.0f), true, null, false), e), "40_40", le0Var, 0L, null, dzVar.I, 1);
                        String str2 = this.H.author;
                        int M2 = size - cn.M((!this.r ? 54 : 0) + 50);
                        TL_iv.pageBlockEmbedPost pageblockembedpost4 = this.H;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        ay ayVar5 = ayVar;
                        n = o.n(this.a, this, str2, null, M2, 0, pageblockembedpost4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = cn.M((this.r ? 54 : 0) + 32);
                            this.f.w = cn.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.H.date == 0) {
                            this.e = o.m(this.a, this, xo6.D0().h0().format(this.H.date * 1000), null, size - cn.M((this.r ? 54 : 0) + 50), cn.M(29.0f), this.H, this.b);
                        } else {
                            this.e = ayVar5;
                        }
                        int M3 = cn.M(56.0f);
                        if (this.H.blocks.isEmpty()) {
                            this.h = ayVar5;
                            this.n = ayVar5;
                        } else {
                            this.s = cn.M(32.0f);
                            this.w = cn.M(56.0f);
                            int M4 = size - cn.M(50.0f);
                            TL_iv.pageBlockEmbedPost pageblockembedpost5 = this.H;
                            ay m2 = o.m(this.a, this, null, pageblockembedpost5.caption.text, M4, this.w, pageblockembedpost5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + cn.M(4.0f);
                                this.x = height2;
                                M3 = dg9.w(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            TL_iv.pageBlockEmbedPost pageblockembedpost6 = this.H;
                            ay n3 = o.n(this.a, this, null, pageblockembedpost6.caption.credit, M4, 0, pageblockembedpost6, dzVar.K ? ekb.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + cn.M(4.0f) + i4 : i4;
                        }
                        ayVar2 = this.e;
                        if (ayVar2 != null) {
                            ayVar2.s = cn.M((this.r ? 54 : 0) + 32);
                            this.e.w = cn.M(29.0f);
                        }
                        ayVar3 = this.h;
                        if (ayVar3 != null) {
                            ayVar3.s = this.s;
                            ayVar3.w = this.w;
                        }
                        ayVar4 = this.n;
                        if (ayVar4 != null) {
                            ayVar4.s = this.s;
                            ayVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                ayVar = null;
                String str22 = this.H.author;
                int M22 = size - cn.M((!this.r ? 54 : 0) + 50);
                TL_iv.pageBlockEmbedPost pageblockembedpost42 = this.H;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                ay ayVar52 = ayVar;
                n = o.n(this.a, this, str22, null, M22, 0, pageblockembedpost42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.H.date == 0) {
                }
                int M32 = cn.M(56.0f);
                if (this.H.blocks.isEmpty()) {
                }
                ayVar2 = this.e;
                if (ayVar2 != null) {
                }
                ayVar3 = this.h;
                if (ayVar3 != null) {
                }
                ayVar4 = this.n;
                if (ayVar4 != null) {
                }
                i3 = M32;
            }
            this.y = i3;
        }
        setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.h, this.s, this.w)) {
            return true;
        }
        return o.i(this.a, this.b, motionEvent, this, this.n, this.s, this.w + this.x) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockEmbedPost pageblockembedpost) {
        this.H = pageblockembedpost;
        requestLayout();
    }
}
