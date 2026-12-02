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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class su extends View implements frb {
    public TL_iv.pageBlockEmbedPost E;
    public final xl5 a;
    public final cx b;
    public final ImageReceiver c;
    public final bc0 d;
    public aw e;
    public aw f;
    public aw h;
    public aw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public su(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.a = xl5Var;
        this.b = cxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(gl.M(20.0f));
        imageReceiver.i0(gl.M(32.0f), gl.M(8.0f), gl.M(40.0f), gl.M(40.0f));
        this.d = new bc0((atb) null);
    }

    @Override // frb
    public final void k(ArrayList arrayList) {
        aw awVar = this.f;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        aw awVar2 = this.e;
        if (awVar2 != null) {
            arrayList.add(awVar2);
        }
        aw awVar3 = this.h;
        if (awVar3 != null) {
            arrayList.add(awVar3);
        }
        aw awVar4 = this.n;
        if (awVar4 != null) {
            arrayList.add(awVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.f;
        if (awVar != null) {
            awVar.k(this);
        }
        aw awVar2 = this.e;
        if (awVar2 != null) {
            awVar2.k(this);
        }
        aw awVar3 = this.h;
        if (awVar3 != null) {
            awVar3.k(this);
        }
        aw awVar4 = this.n;
        if (awVar4 != null) {
            awVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.f;
        if (awVar != null) {
            awVar.h(this);
        }
        aw awVar2 = this.e;
        if (awVar2 != null) {
            awVar2.h(this);
        }
        aw awVar3 = this.h;
        if (awVar3 != null) {
            awVar3.h(this);
        }
        aw awVar4 = this.n;
        if (awVar4 != null) {
            awVar4.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof tw;
            xl5 xl5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.h(canvas, null);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(gl.M((this.r ? 54 : 0) + 32), gl.M(this.e != null ? 10.0f : 19.0f));
                    o.s(xl5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(gl.M((this.r ? 54 : 0) + 32), gl.M(29.0f));
                    o.s(xl5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(gl.M(18.0f), gl.M(6.0f), gl.M(20.0f), this.y - (this.E.level == 0 ? gl.M(6.0f) : 0), o.s1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(xl5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(xl5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ue6.M0(2131754862, null));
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
        aw awVar;
        aw n;
        aw awVar2;
        aw awVar3;
        aw awVar4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        int i3 = 1;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof tw;
            cx cxVar = this.b;
            if (z) {
                this.s = gl.M(18.0f);
                this.w = gl.M(4.0f);
                int M = size - gl.M(50.0f);
                TL_iv.pageBlockEmbedPost pageblockembedpost2 = this.E;
                aw m = o.m(this.a, this, null, pageblockembedpost2.caption.text, M, this.w, pageblockembedpost2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + gl.M(4.0f);
                    this.x = height;
                    r14 = gl.M(4.0f) + height;
                }
                TL_iv.pageBlockEmbedPost pageblockembedpost3 = this.E;
                aw n2 = o.n(this.a, this, null, pageblockembedpost3.caption.credit, M, 0, pageblockembedpost3, cxVar.H ? n5b.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + gl.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = pageblockembedpost.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo e = bx.e(cxVar.F, j);
                    boolean z3 = e instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.E.author;
                        bc0 bc0Var = this.d;
                        bc0Var.j(0L, str, null, null);
                        awVar = null;
                        this.c.c0(iq5.i(ud4.x(e.sizes, gl.M(40.0f), true, null, false), e), "40_40", bc0Var, 0L, null, cxVar.F, 1);
                        String str2 = this.E.author;
                        int M2 = size - gl.M((!this.r ? 54 : 0) + 50);
                        TL_iv.pageBlockEmbedPost pageblockembedpost4 = this.E;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        aw awVar5 = awVar;
                        n = o.n(this.a, this, str2, null, M2, 0, pageblockembedpost4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = gl.M((this.r ? 54 : 0) + 32);
                            this.f.w = gl.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.E.date == 0) {
                            this.e = o.m(this.a, this, ue6.D0().h0().format(this.E.date * 1000), null, size - gl.M((this.r ? 54 : 0) + 50), gl.M(29.0f), this.E, this.b);
                        } else {
                            this.e = awVar5;
                        }
                        int M3 = gl.M(56.0f);
                        if (this.E.blocks.isEmpty()) {
                            this.h = awVar5;
                            this.n = awVar5;
                        } else {
                            this.s = gl.M(32.0f);
                            this.w = gl.M(56.0f);
                            int M4 = size - gl.M(50.0f);
                            TL_iv.pageBlockEmbedPost pageblockembedpost5 = this.E;
                            aw m2 = o.m(this.a, this, null, pageblockembedpost5.caption.text, M4, this.w, pageblockembedpost5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + gl.M(4.0f);
                                this.x = height2;
                                M3 = nm9.v(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            TL_iv.pageBlockEmbedPost pageblockembedpost6 = this.E;
                            aw n3 = o.n(this.a, this, null, pageblockembedpost6.caption.credit, M4, 0, pageblockembedpost6, cxVar.H ? n5b.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + gl.M(4.0f) + i4 : i4;
                        }
                        awVar2 = this.e;
                        if (awVar2 != null) {
                            awVar2.s = gl.M((this.r ? 54 : 0) + 32);
                            this.e.w = gl.M(29.0f);
                        }
                        awVar3 = this.h;
                        if (awVar3 != null) {
                            awVar3.s = this.s;
                            awVar3.w = this.w;
                        }
                        awVar4 = this.n;
                        if (awVar4 != null) {
                            awVar4.s = this.s;
                            awVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                awVar = null;
                String str22 = this.E.author;
                int M22 = size - gl.M((!this.r ? 54 : 0) + 50);
                TL_iv.pageBlockEmbedPost pageblockembedpost42 = this.E;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                aw awVar52 = awVar;
                n = o.n(this.a, this, str22, null, M22, 0, pageblockembedpost42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.E.date == 0) {
                }
                int M32 = gl.M(56.0f);
                if (this.E.blocks.isEmpty()) {
                }
                awVar2 = this.e;
                if (awVar2 != null) {
                }
                awVar3 = this.h;
                if (awVar3 != null) {
                }
                awVar4 = this.n;
                if (awVar4 != null) {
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
