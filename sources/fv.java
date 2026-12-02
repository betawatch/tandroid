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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fv extends View implements yrb {
    public TL_iv.pageBlockEmbedPost E;
    public final sm5 a;
    public final px b;
    public final ImageReceiver c;
    public final oc0 d;
    public nw e;
    public nw f;
    public nw h;
    public nw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public fv(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.a = sm5Var;
        this.b = pxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(ol.M(20.0f));
        imageReceiver.i0(ol.M(32.0f), ol.M(8.0f), ol.M(40.0f), ol.M(40.0f));
        this.d = new oc0((stb) null);
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.f;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        nw nwVar2 = this.e;
        if (nwVar2 != null) {
            arrayList.add(nwVar2);
        }
        nw nwVar3 = this.h;
        if (nwVar3 != null) {
            arrayList.add(nwVar3);
        }
        nw nwVar4 = this.n;
        if (nwVar4 != null) {
            arrayList.add(nwVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.f;
        if (nwVar != null) {
            nwVar.k(this);
        }
        nw nwVar2 = this.e;
        if (nwVar2 != null) {
            nwVar2.k(this);
        }
        nw nwVar3 = this.h;
        if (nwVar3 != null) {
            nwVar3.k(this);
        }
        nw nwVar4 = this.n;
        if (nwVar4 != null) {
            nwVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.f;
        if (nwVar != null) {
            nwVar.h(this);
        }
        nw nwVar2 = this.e;
        if (nwVar2 != null) {
            nwVar2.h(this);
        }
        nw nwVar3 = this.h;
        if (nwVar3 != null) {
            nwVar3.h(this);
        }
        nw nwVar4 = this.n;
        if (nwVar4 != null) {
            nwVar4.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof gx;
            sm5 sm5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.h(canvas, null);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(ol.M((this.r ? 54 : 0) + 32), ol.M(this.e != null ? 10.0f : 19.0f));
                    o.s(sm5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(ol.M((this.r ? 54 : 0) + 32), ol.M(29.0f));
                    o.s(sm5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(ol.M(18.0f), ol.M(6.0f), ol.M(20.0f), this.y - (this.E.level == 0 ? ol.M(6.0f) : 0), o.s1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(sm5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(sm5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(pf6.M0(2131754862, null));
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
        nw nwVar;
        nw n;
        nw nwVar2;
        nw nwVar3;
        nw nwVar4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        int i3 = 1;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof gx;
            px pxVar = this.b;
            if (z) {
                this.s = ol.M(18.0f);
                this.w = ol.M(4.0f);
                int M = size - ol.M(50.0f);
                TL_iv.pageBlockEmbedPost pageblockembedpost2 = this.E;
                nw m = o.m(this.a, this, null, pageblockembedpost2.caption.text, M, this.w, pageblockembedpost2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + ol.M(4.0f);
                    this.x = height;
                    r14 = ol.M(4.0f) + height;
                }
                TL_iv.pageBlockEmbedPost pageblockembedpost3 = this.E;
                nw n2 = o.n(this.a, this, null, pageblockembedpost3.caption.credit, M, 0, pageblockembedpost3, pxVar.H ? g6b.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + ol.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = pageblockembedpost.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo e = ox.e(pxVar.F, j);
                    boolean z3 = e instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.E.author;
                        oc0 oc0Var = this.d;
                        oc0Var.j(0L, str, null, null);
                        nwVar = null;
                        this.c.c0(dr5.i(qe4.x(e.sizes, ol.M(40.0f), true, null, false), e), "40_40", oc0Var, 0L, null, pxVar.F, 1);
                        String str2 = this.E.author;
                        int M2 = size - ol.M((!this.r ? 54 : 0) + 50);
                        TL_iv.pageBlockEmbedPost pageblockembedpost4 = this.E;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        nw nwVar5 = nwVar;
                        n = o.n(this.a, this, str2, null, M2, 0, pageblockembedpost4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = ol.M((this.r ? 54 : 0) + 32);
                            this.f.w = ol.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.E.date == 0) {
                            this.e = o.m(this.a, this, pf6.D0().h0().format(this.E.date * 1000), null, size - ol.M((this.r ? 54 : 0) + 50), ol.M(29.0f), this.E, this.b);
                        } else {
                            this.e = nwVar5;
                        }
                        int M3 = ol.M(56.0f);
                        if (this.E.blocks.isEmpty()) {
                            this.h = nwVar5;
                            this.n = nwVar5;
                        } else {
                            this.s = ol.M(32.0f);
                            this.w = ol.M(56.0f);
                            int M4 = size - ol.M(50.0f);
                            TL_iv.pageBlockEmbedPost pageblockembedpost5 = this.E;
                            nw m2 = o.m(this.a, this, null, pageblockembedpost5.caption.text, M4, this.w, pageblockembedpost5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + ol.M(4.0f);
                                this.x = height2;
                                M3 = dn9.w(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            TL_iv.pageBlockEmbedPost pageblockembedpost6 = this.E;
                            nw n3 = o.n(this.a, this, null, pageblockembedpost6.caption.credit, M4, 0, pageblockembedpost6, pxVar.H ? g6b.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + ol.M(4.0f) + i4 : i4;
                        }
                        nwVar2 = this.e;
                        if (nwVar2 != null) {
                            nwVar2.s = ol.M((this.r ? 54 : 0) + 32);
                            this.e.w = ol.M(29.0f);
                        }
                        nwVar3 = this.h;
                        if (nwVar3 != null) {
                            nwVar3.s = this.s;
                            nwVar3.w = this.w;
                        }
                        nwVar4 = this.n;
                        if (nwVar4 != null) {
                            nwVar4.s = this.s;
                            nwVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                nwVar = null;
                String str22 = this.E.author;
                int M22 = size - ol.M((!this.r ? 54 : 0) + 50);
                TL_iv.pageBlockEmbedPost pageblockembedpost42 = this.E;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                nw nwVar52 = nwVar;
                n = o.n(this.a, this, str22, null, M22, 0, pageblockembedpost42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.E.date == 0) {
                }
                int M32 = ol.M(56.0f);
                if (this.E.blocks.isEmpty()) {
                }
                nwVar2 = this.e;
                if (nwVar2 != null) {
                }
                nwVar3 = this.h;
                if (nwVar3 != null) {
                }
                nwVar4 = this.n;
                if (nwVar4 != null) {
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
