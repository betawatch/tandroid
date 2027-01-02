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
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bw extends View implements ete {
    public ijc H;
    public final ik5 a;
    public final hy b;
    public final ImageReceiver c;
    public final md0 d;
    public gx e;
    public gx f;
    public gx h;
    public gx n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public bw(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.a = ik5Var;
        this.b = hyVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.o0(pm.M(20.0f));
        imageReceiver.g0(pm.M(32.0f), pm.M(8.0f), pm.M(40.0f), pm.M(40.0f));
        this.d = new md0((ave) null);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        gx gxVar = this.f;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
        gx gxVar3 = this.h;
        if (gxVar3 != null) {
            arrayList.add(gxVar3);
        }
        gx gxVar4 = this.n;
        if (gxVar4 != null) {
            arrayList.add(gxVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.f;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
        gx gxVar3 = this.h;
        if (gxVar3 != null) {
            gxVar3.k(this);
        }
        gx gxVar4 = this.n;
        if (gxVar4 != null) {
            gxVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.f;
        if (gxVar != null) {
            gxVar.f(this);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            gxVar2.f(this);
        }
        gx gxVar3 = this.h;
        if (gxVar3 != null) {
            gxVar3.f(this);
        }
        gx gxVar4 = this.n;
        if (gxVar4 != null) {
            gxVar4.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        ijc ijcVar = this.H;
        if (ijcVar != null) {
            boolean z = ijcVar instanceof yx;
            ik5 ik5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.g(canvas);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(pm.M((this.r ? 54 : 0) + 32), pm.M(this.e != null ? 10.0f : 19.0f));
                    l.s(ik5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(pm.M((this.r ? 54 : 0) + 32), pm.M(29.0f));
                    l.s(ik5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(pm.M(18.0f), pm.M(6.0f), pm.M(20.0f), this.y - (this.H.level == 0 ? pm.M(6.0f) : 0), l.v1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                l.s(ik5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                l.s(ik5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(md6.M0(2131754862, null));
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
        gx gxVar;
        gx n;
        gx gxVar2;
        gx gxVar3;
        gx gxVar4;
        int size = View.MeasureSpec.getSize(i);
        ijc ijcVar = this.H;
        int i3 = 1;
        if (ijcVar != null) {
            boolean z = ijcVar instanceof yx;
            hy hyVar = this.b;
            if (z) {
                this.s = pm.M(18.0f);
                this.w = pm.M(4.0f);
                int M = size - pm.M(50.0f);
                ijc ijcVar2 = this.H;
                gx m = l.m(this.a, this, null, ijcVar2.caption.text, M, this.w, ijcVar2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + pm.M(4.0f);
                    this.x = height;
                    r14 = pm.M(4.0f) + height;
                }
                ijc ijcVar3 = this.H;
                gx n2 = l.n(this.a, this, null, ijcVar3.caption.credit, M, 0, ijcVar3, hyVar.K ? pya.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + pm.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = ijcVar.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo f = gy.f(hyVar.I, j);
                    boolean z3 = f instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.H.author;
                        md0 md0Var = this.d;
                        md0Var.j(0L, str, null, null);
                        gxVar = null;
                        this.c.a0(vo5.h(sc4.y(f.sizes, pm.M(40.0f), true, null, false), f), "40_40", md0Var, 0L, null, hyVar.I, 1);
                        String str2 = this.H.author;
                        int M2 = size - pm.M((!this.r ? 54 : 0) + 50);
                        ijc ijcVar4 = this.H;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        gx gxVar5 = gxVar;
                        n = l.n(this.a, this, str2, null, M2, 0, ijcVar4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = pm.M((this.r ? 54 : 0) + 32);
                            this.f.w = pm.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.H.date == 0) {
                            this.e = l.m(this.a, this, md6.D0().h0().format(this.H.date * 1000), null, size - pm.M((this.r ? 54 : 0) + 50), pm.M(29.0f), this.H, this.b);
                        } else {
                            this.e = gxVar5;
                        }
                        int M3 = pm.M(56.0f);
                        if (this.H.blocks.isEmpty()) {
                            this.h = gxVar5;
                            this.n = gxVar5;
                        } else {
                            this.s = pm.M(32.0f);
                            this.w = pm.M(56.0f);
                            int M4 = size - pm.M(50.0f);
                            ijc ijcVar5 = this.H;
                            gx m2 = l.m(this.a, this, null, ijcVar5.caption.text, M4, this.w, ijcVar5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + pm.M(4.0f);
                                this.x = height2;
                                M3 = s98.u(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            ijc ijcVar6 = this.H;
                            gx n3 = l.n(this.a, this, null, ijcVar6.caption.credit, M4, 0, ijcVar6, hyVar.K ? pya.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + pm.M(4.0f) + i4 : i4;
                        }
                        gxVar2 = this.e;
                        if (gxVar2 != null) {
                            gxVar2.s = pm.M((this.r ? 54 : 0) + 32);
                            this.e.w = pm.M(29.0f);
                        }
                        gxVar3 = this.h;
                        if (gxVar3 != null) {
                            gxVar3.s = this.s;
                            gxVar3.w = this.w;
                        }
                        gxVar4 = this.n;
                        if (gxVar4 != null) {
                            gxVar4.s = this.s;
                            gxVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                gxVar = null;
                String str22 = this.H.author;
                int M22 = size - pm.M((!this.r ? 54 : 0) + 50);
                ijc ijcVar42 = this.H;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                gx gxVar52 = gxVar;
                n = l.n(this.a, this, str22, null, M22, 0, ijcVar42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.H.date == 0) {
                }
                int M32 = pm.M(56.0f);
                if (this.H.blocks.isEmpty()) {
                }
                gxVar2 = this.e;
                if (gxVar2 != null) {
                }
                gxVar3 = this.h;
                if (gxVar3 != null) {
                }
                gxVar4 = this.n;
                if (gxVar4 != null) {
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

    public void setBlock(ijc ijcVar) {
        this.H = ijcVar;
        requestLayout();
    }
}
