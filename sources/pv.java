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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pv extends View implements kub {
    public TL_iv.pageBlockEmbedPost E;
    public final jo5 a;
    public final zx b;
    public final ImageReceiver c;
    public final zc0 d;
    public xw e;
    public xw f;
    public xw h;
    public xw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public pv(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(am.M(20.0f));
        imageReceiver.i0(am.M(32.0f), am.M(8.0f), am.M(40.0f), am.M(40.0f));
        this.d = new zc0((ewb) null);
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        xw xwVar = this.f;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.e;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
        xw xwVar3 = this.h;
        if (xwVar3 != null) {
            arrayList.add(xwVar3);
        }
        xw xwVar4 = this.n;
        if (xwVar4 != null) {
            arrayList.add(xwVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.f;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.e;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
        xw xwVar3 = this.h;
        if (xwVar3 != null) {
            xwVar3.k(this);
        }
        xw xwVar4 = this.n;
        if (xwVar4 != null) {
            xwVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.f;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.e;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
        xw xwVar3 = this.h;
        if (xwVar3 != null) {
            xwVar3.h(this);
        }
        xw xwVar4 = this.n;
        if (xwVar4 != null) {
            xwVar4.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof qx;
            jo5 jo5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.h(canvas, null);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(am.M((this.r ? 54 : 0) + 32), am.M(this.e != null ? 10.0f : 19.0f));
                    o.s(jo5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(am.M((this.r ? 54 : 0) + 32), am.M(29.0f));
                    o.s(jo5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(am.M(18.0f), am.M(6.0f), am.M(20.0f), this.y - (this.E.level == 0 ? am.M(6.0f) : 0), o.s1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(jo5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(jo5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(jh6.M0(2131754862, null));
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
        xw xwVar;
        xw n;
        xw xwVar2;
        xw xwVar3;
        xw xwVar4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        int i3 = 1;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof qx;
            zx zxVar = this.b;
            if (z) {
                this.s = am.M(18.0f);
                this.w = am.M(4.0f);
                int M = size - am.M(50.0f);
                TL_iv.pageBlockEmbedPost pageblockembedpost2 = this.E;
                xw m = o.m(this.a, this, null, pageblockembedpost2.caption.text, M, this.w, pageblockembedpost2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + am.M(4.0f);
                    this.x = height;
                    r14 = am.M(4.0f) + height;
                }
                TL_iv.pageBlockEmbedPost pageblockembedpost3 = this.E;
                xw n2 = o.n(this.a, this, null, pageblockembedpost3.caption.credit, M, 0, pageblockembedpost3, zxVar.H ? u8b.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + am.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = pageblockembedpost.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo e = yx.e(zxVar.F, j);
                    boolean z3 = e instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.E.author;
                        zc0 zc0Var = this.d;
                        zc0Var.j(0L, str, null, null);
                        xwVar = null;
                        this.c.c0(vs5.i(gf4.x(e.sizes, am.M(40.0f), true, null, false), e), "40_40", zc0Var, 0L, null, zxVar.F, 1);
                        String str2 = this.E.author;
                        int M2 = size - am.M((!this.r ? 54 : 0) + 50);
                        TL_iv.pageBlockEmbedPost pageblockembedpost4 = this.E;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        xw xwVar5 = xwVar;
                        n = o.n(this.a, this, str2, null, M2, 0, pageblockembedpost4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = am.M((this.r ? 54 : 0) + 32);
                            this.f.w = am.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.E.date == 0) {
                            this.e = o.m(this.a, this, jh6.D0().h0().format(this.E.date * 1000), null, size - am.M((this.r ? 54 : 0) + 50), am.M(29.0f), this.E, this.b);
                        } else {
                            this.e = xwVar5;
                        }
                        int M3 = am.M(56.0f);
                        if (this.E.blocks.isEmpty()) {
                            this.h = xwVar5;
                            this.n = xwVar5;
                        } else {
                            this.s = am.M(32.0f);
                            this.w = am.M(56.0f);
                            int M4 = size - am.M(50.0f);
                            TL_iv.pageBlockEmbedPost pageblockembedpost5 = this.E;
                            xw m2 = o.m(this.a, this, null, pageblockembedpost5.caption.text, M4, this.w, pageblockembedpost5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + am.M(4.0f);
                                this.x = height2;
                                M3 = gp9.w(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            TL_iv.pageBlockEmbedPost pageblockembedpost6 = this.E;
                            xw n3 = o.n(this.a, this, null, pageblockembedpost6.caption.credit, M4, 0, pageblockembedpost6, zxVar.H ? u8b.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + am.M(4.0f) + i4 : i4;
                        }
                        xwVar2 = this.e;
                        if (xwVar2 != null) {
                            xwVar2.s = am.M((this.r ? 54 : 0) + 32);
                            this.e.w = am.M(29.0f);
                        }
                        xwVar3 = this.h;
                        if (xwVar3 != null) {
                            xwVar3.s = this.s;
                            xwVar3.w = this.w;
                        }
                        xwVar4 = this.n;
                        if (xwVar4 != null) {
                            xwVar4.s = this.s;
                            xwVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                xwVar = null;
                String str22 = this.E.author;
                int M22 = size - am.M((!this.r ? 54 : 0) + 50);
                TL_iv.pageBlockEmbedPost pageblockembedpost42 = this.E;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                xw xwVar52 = xwVar;
                n = o.n(this.a, this, str22, null, M22, 0, pageblockembedpost42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.E.date == 0) {
                }
                int M32 = am.M(56.0f);
                if (this.E.blocks.isEmpty()) {
                }
                xwVar2 = this.e;
                if (xwVar2 != null) {
                }
                xwVar3 = this.h;
                if (xwVar3 != null) {
                }
                xwVar4 = this.n;
                if (xwVar4 != null) {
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
