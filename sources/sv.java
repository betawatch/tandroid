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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sv extends View implements j4c {
    public TL_iv.pageBlockEmbedPost H;
    public final bu5 a;
    public final dy b;
    public final ImageReceiver c;
    public final ld0 d;
    public ax e;
    public ax f;
    public ax h;
    public ax n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public sv(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.a = bu5Var;
        this.b = dyVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.p0(cm.M(20.0f));
        imageReceiver.h0(cm.M(32.0f), cm.M(8.0f), cm.M(40.0f), cm.M(40.0f));
        this.d = new ld0((f6c) null);
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        ax axVar = this.f;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.e;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
        ax axVar3 = this.h;
        if (axVar3 != null) {
            arrayList.add(axVar3);
        }
        ax axVar4 = this.n;
        if (axVar4 != null) {
            arrayList.add(axVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.f;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.e;
        if (axVar2 != null) {
            axVar2.k(this);
        }
        ax axVar3 = this.h;
        if (axVar3 != null) {
            axVar3.k(this);
        }
        ax axVar4 = this.n;
        if (axVar4 != null) {
            axVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.f;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.e;
        if (axVar2 != null) {
            axVar2.h(this);
        }
        ax axVar3 = this.h;
        if (axVar3 != null) {
            axVar3.h(this);
        }
        ax axVar4 = this.n;
        if (axVar4 != null) {
            axVar4.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.H;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof tx;
            bu5 bu5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.g(canvas);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(cm.M((this.r ? 54 : 0) + 32), cm.M(this.e != null ? 10.0f : 19.0f));
                    o.s(bu5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(cm.M((this.r ? 54 : 0) + 32), cm.M(29.0f));
                    o.s(bu5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(cm.M(18.0f), cm.M(6.0f), cm.M(20.0f), this.y - (this.H.level == 0 ? cm.M(6.0f) : 0), o.v1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(bu5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(bu5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(on6.M0(2131754862, null));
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
        ax axVar;
        ax n;
        ax axVar2;
        ax axVar3;
        ax axVar4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.H;
        int i3 = 1;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof tx;
            dy dyVar = this.b;
            if (z) {
                this.s = cm.M(18.0f);
                this.w = cm.M(4.0f);
                int M = size - cm.M(50.0f);
                TL_iv.pageBlockEmbedPost pageblockembedpost2 = this.H;
                ax m = o.m(this.a, this, null, pageblockembedpost2.caption.text, M, this.w, pageblockembedpost2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + cm.M(4.0f);
                    this.x = height;
                    r14 = cm.M(4.0f) + height;
                }
                TL_iv.pageBlockEmbedPost pageblockembedpost3 = this.H;
                ax n2 = o.n(this.a, this, null, pageblockembedpost3.caption.credit, M, 0, pageblockembedpost3, dyVar.K ? gib.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + cm.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = pageblockembedpost.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo e = cy.e(dyVar.I, j);
                    boolean z3 = e instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.H.author;
                        ld0 ld0Var = this.d;
                        ld0Var.j(0L, str, null, null);
                        axVar = null;
                        this.c.b0(qy5.i(kj4.x(e.sizes, cm.M(40.0f), true, null, false), e), "40_40", ld0Var, 0L, null, dyVar.I, 1);
                        String str2 = this.H.author;
                        int M2 = size - cm.M((!this.r ? 54 : 0) + 50);
                        TL_iv.pageBlockEmbedPost pageblockembedpost4 = this.H;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        ax axVar5 = axVar;
                        n = o.n(this.a, this, str2, null, M2, 0, pageblockembedpost4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = cm.M((this.r ? 54 : 0) + 32);
                            this.f.w = cm.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.H.date == 0) {
                            this.e = o.m(this.a, this, on6.D0().h0().format(this.H.date * 1000), null, size - cm.M((this.r ? 54 : 0) + 50), cm.M(29.0f), this.H, this.b);
                        } else {
                            this.e = axVar5;
                        }
                        int M3 = cm.M(56.0f);
                        if (this.H.blocks.isEmpty()) {
                            this.h = axVar5;
                            this.n = axVar5;
                        } else {
                            this.s = cm.M(32.0f);
                            this.w = cm.M(56.0f);
                            int M4 = size - cm.M(50.0f);
                            TL_iv.pageBlockEmbedPost pageblockembedpost5 = this.H;
                            ax m2 = o.m(this.a, this, null, pageblockembedpost5.caption.text, M4, this.w, pageblockembedpost5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + cm.M(4.0f);
                                this.x = height2;
                                M3 = le9.w(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            TL_iv.pageBlockEmbedPost pageblockembedpost6 = this.H;
                            ax n3 = o.n(this.a, this, null, pageblockembedpost6.caption.credit, M4, 0, pageblockembedpost6, dyVar.K ? gib.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + cm.M(4.0f) + i4 : i4;
                        }
                        axVar2 = this.e;
                        if (axVar2 != null) {
                            axVar2.s = cm.M((this.r ? 54 : 0) + 32);
                            this.e.w = cm.M(29.0f);
                        }
                        axVar3 = this.h;
                        if (axVar3 != null) {
                            axVar3.s = this.s;
                            axVar3.w = this.w;
                        }
                        axVar4 = this.n;
                        if (axVar4 != null) {
                            axVar4.s = this.s;
                            axVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                axVar = null;
                String str22 = this.H.author;
                int M22 = size - cm.M((!this.r ? 54 : 0) + 50);
                TL_iv.pageBlockEmbedPost pageblockembedpost42 = this.H;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                ax axVar52 = axVar;
                n = o.n(this.a, this, str22, null, M22, 0, pageblockembedpost42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.H.date == 0) {
                }
                int M32 = cm.M(56.0f);
                if (this.H.blocks.isEmpty()) {
                }
                axVar2 = this.e;
                if (axVar2 != null) {
                }
                axVar3 = this.h;
                if (axVar3 != null) {
                }
                axVar4 = this.n;
                if (axVar4 != null) {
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
