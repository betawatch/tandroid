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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qv extends View implements ewb {
    public TL_iv.pageBlockEmbedPost E;
    public final gp5 a;
    public final ay b;
    public final ImageReceiver c;
    public final ad0 d;
    public yw e;
    public yw f;
    public yw h;
    public yw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public qv(Activity activity, gp5 gp5Var, ay ayVar) {
        super(activity);
        this.a = gp5Var;
        this.b = ayVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(bm.M(20.0f));
        imageReceiver.i0(bm.M(32.0f), bm.M(8.0f), bm.M(40.0f), bm.M(40.0f));
        this.d = new ad0((yxb) null);
    }

    @Override // ewb
    public final void j(ArrayList arrayList) {
        yw ywVar = this.f;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.e;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
        yw ywVar3 = this.h;
        if (ywVar3 != null) {
            arrayList.add(ywVar3);
        }
        yw ywVar4 = this.n;
        if (ywVar4 != null) {
            arrayList.add(ywVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.f;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.e;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
        yw ywVar3 = this.h;
        if (ywVar3 != null) {
            ywVar3.k(this);
        }
        yw ywVar4 = this.n;
        if (ywVar4 != null) {
            ywVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.f;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.e;
        if (ywVar2 != null) {
            ywVar2.h(this);
        }
        yw ywVar3 = this.h;
        if (ywVar3 != null) {
            ywVar3.h(this);
        }
        yw ywVar4 = this.n;
        if (ywVar4 != null) {
            ywVar4.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof rx;
            gp5 gp5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.h(canvas, null);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(bm.M((this.r ? 54 : 0) + 32), bm.M(this.e != null ? 10.0f : 19.0f));
                    o.s(gp5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(bm.M((this.r ? 54 : 0) + 32), bm.M(29.0f));
                    o.s(gp5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(bm.M(18.0f), bm.M(6.0f), bm.M(20.0f), this.y - (this.E.level == 0 ? bm.M(6.0f) : 0), o.s1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(gp5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(gp5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(hi6.M0(2131754862, null));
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
        yw ywVar;
        yw n;
        yw ywVar2;
        yw ywVar3;
        yw ywVar4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        int i3 = 1;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof rx;
            ay ayVar = this.b;
            if (z) {
                this.s = bm.M(18.0f);
                this.w = bm.M(4.0f);
                int M = size - bm.M(50.0f);
                TL_iv.pageBlockEmbedPost pageblockembedpost2 = this.E;
                yw m = o.m(this.a, this, null, pageblockembedpost2.caption.text, M, this.w, pageblockembedpost2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + bm.M(4.0f);
                    this.x = height;
                    r14 = bm.M(4.0f) + height;
                }
                TL_iv.pageBlockEmbedPost pageblockembedpost3 = this.E;
                yw n2 = o.n(this.a, this, null, pageblockembedpost3.caption.credit, M, 0, pageblockembedpost3, ayVar.H ? kab.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + bm.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = pageblockembedpost.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo e = zx.e(ayVar.F, j);
                    boolean z3 = e instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.E.author;
                        ad0 ad0Var = this.d;
                        ad0Var.j(0L, str, null, null);
                        ywVar = null;
                        this.c.c0(st5.i(wf4.x(e.sizes, bm.M(40.0f), true, null, false), e), "40_40", ad0Var, 0L, null, ayVar.F, 1);
                        String str2 = this.E.author;
                        int M2 = size - bm.M((!this.r ? 54 : 0) + 50);
                        TL_iv.pageBlockEmbedPost pageblockembedpost4 = this.E;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        yw ywVar5 = ywVar;
                        n = o.n(this.a, this, str2, null, M2, 0, pageblockembedpost4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = bm.M((this.r ? 54 : 0) + 32);
                            this.f.w = bm.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.E.date == 0) {
                            this.e = o.m(this.a, this, hi6.D0().h0().format(this.E.date * 1000), null, size - bm.M((this.r ? 54 : 0) + 50), bm.M(29.0f), this.E, this.b);
                        } else {
                            this.e = ywVar5;
                        }
                        int M3 = bm.M(56.0f);
                        if (this.E.blocks.isEmpty()) {
                            this.h = ywVar5;
                            this.n = ywVar5;
                        } else {
                            this.s = bm.M(32.0f);
                            this.w = bm.M(56.0f);
                            int M4 = size - bm.M(50.0f);
                            TL_iv.pageBlockEmbedPost pageblockembedpost5 = this.E;
                            yw m2 = o.m(this.a, this, null, pageblockembedpost5.caption.text, M4, this.w, pageblockembedpost5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + bm.M(4.0f);
                                this.x = height2;
                                M3 = ps9.v(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            TL_iv.pageBlockEmbedPost pageblockembedpost6 = this.E;
                            yw n3 = o.n(this.a, this, null, pageblockembedpost6.caption.credit, M4, 0, pageblockembedpost6, ayVar.H ? kab.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + bm.M(4.0f) + i4 : i4;
                        }
                        ywVar2 = this.e;
                        if (ywVar2 != null) {
                            ywVar2.s = bm.M((this.r ? 54 : 0) + 32);
                            this.e.w = bm.M(29.0f);
                        }
                        ywVar3 = this.h;
                        if (ywVar3 != null) {
                            ywVar3.s = this.s;
                            ywVar3.w = this.w;
                        }
                        ywVar4 = this.n;
                        if (ywVar4 != null) {
                            ywVar4.s = this.s;
                            ywVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                ywVar = null;
                String str22 = this.E.author;
                int M22 = size - bm.M((!this.r ? 54 : 0) + 50);
                TL_iv.pageBlockEmbedPost pageblockembedpost42 = this.E;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                yw ywVar52 = ywVar;
                n = o.n(this.a, this, str22, null, M22, 0, pageblockembedpost42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.E.date == 0) {
                }
                int M32 = bm.M(56.0f);
                if (this.E.blocks.isEmpty()) {
                }
                ywVar2 = this.e;
                if (ywVar2 != null) {
                }
                ywVar3 = this.h;
                if (ywVar3 != null) {
                }
                ywVar4 = this.n;
                if (ywVar4 != null) {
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
        this.E = pageblockembedpost;
        requestLayout();
    }
}
