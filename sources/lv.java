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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lv extends View implements stb {
    public TL_iv.pageBlockEmbedPost E;
    public final gn5 a;
    public final vx b;
    public final ImageReceiver c;
    public final uc0 d;
    public tw e;
    public tw f;
    public tw h;
    public tw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public lv(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(ul.M(20.0f));
        imageReceiver.i0(ul.M(32.0f), ul.M(8.0f), ul.M(40.0f), ul.M(40.0f));
        this.d = new uc0((nvb) null);
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        tw twVar = this.f;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.e;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
        tw twVar3 = this.h;
        if (twVar3 != null) {
            arrayList.add(twVar3);
        }
        tw twVar4 = this.n;
        if (twVar4 != null) {
            arrayList.add(twVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.f;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.e;
        if (twVar2 != null) {
            twVar2.k(this);
        }
        tw twVar3 = this.h;
        if (twVar3 != null) {
            twVar3.k(this);
        }
        tw twVar4 = this.n;
        if (twVar4 != null) {
            twVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.f;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.e;
        if (twVar2 != null) {
            twVar2.h(this);
        }
        tw twVar3 = this.h;
        if (twVar3 != null) {
            twVar3.h(this);
        }
        tw twVar4 = this.n;
        if (twVar4 != null) {
            twVar4.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof mx;
            gn5 gn5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.h(canvas, null);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(ul.M((this.r ? 54 : 0) + 32), ul.M(this.e != null ? 10.0f : 19.0f));
                    o.s(gn5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(ul.M((this.r ? 54 : 0) + 32), ul.M(29.0f));
                    o.s(gn5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(ul.M(18.0f), ul.M(6.0f), ul.M(20.0f), this.y - (this.E.level == 0 ? ul.M(6.0f) : 0), o.s1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(gn5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(gn5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(fg6.M0(2131754862, null));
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
        tw twVar;
        tw n;
        tw twVar2;
        tw twVar3;
        tw twVar4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        int i3 = 1;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof mx;
            vx vxVar = this.b;
            if (z) {
                this.s = ul.M(18.0f);
                this.w = ul.M(4.0f);
                int M = size - ul.M(50.0f);
                TL_iv.pageBlockEmbedPost pageblockembedpost2 = this.E;
                tw m = o.m(this.a, this, null, pageblockembedpost2.caption.text, M, this.w, pageblockembedpost2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + ul.M(4.0f);
                    this.x = height;
                    r14 = ul.M(4.0f) + height;
                }
                TL_iv.pageBlockEmbedPost pageblockembedpost3 = this.E;
                tw n2 = o.n(this.a, this, null, pageblockembedpost3.caption.credit, M, 0, pageblockembedpost3, vxVar.H ? d8b.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + ul.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = pageblockembedpost.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo e = ux.e(vxVar.F, j);
                    boolean z3 = e instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.E.author;
                        uc0 uc0Var = this.d;
                        uc0Var.j(0L, str, null, null);
                        twVar = null;
                        this.c.c0(sr5.i(df4.x(e.sizes, ul.M(40.0f), true, null, false), e), "40_40", uc0Var, 0L, null, vxVar.F, 1);
                        String str2 = this.E.author;
                        int M2 = size - ul.M((!this.r ? 54 : 0) + 50);
                        TL_iv.pageBlockEmbedPost pageblockembedpost4 = this.E;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        tw twVar5 = twVar;
                        n = o.n(this.a, this, str2, null, M2, 0, pageblockembedpost4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = ul.M((this.r ? 54 : 0) + 32);
                            this.f.w = ul.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.E.date == 0) {
                            this.e = o.m(this.a, this, fg6.D0().h0().format(this.E.date * 1000), null, size - ul.M((this.r ? 54 : 0) + 50), ul.M(29.0f), this.E, this.b);
                        } else {
                            this.e = twVar5;
                        }
                        int M3 = ul.M(56.0f);
                        if (this.E.blocks.isEmpty()) {
                            this.h = twVar5;
                            this.n = twVar5;
                        } else {
                            this.s = ul.M(32.0f);
                            this.w = ul.M(56.0f);
                            int M4 = size - ul.M(50.0f);
                            TL_iv.pageBlockEmbedPost pageblockembedpost5 = this.E;
                            tw m2 = o.m(this.a, this, null, pageblockembedpost5.caption.text, M4, this.w, pageblockembedpost5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + ul.M(4.0f);
                                this.x = height2;
                                M3 = to9.w(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            TL_iv.pageBlockEmbedPost pageblockembedpost6 = this.E;
                            tw n3 = o.n(this.a, this, null, pageblockembedpost6.caption.credit, M4, 0, pageblockembedpost6, vxVar.H ? d8b.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + ul.M(4.0f) + i4 : i4;
                        }
                        twVar2 = this.e;
                        if (twVar2 != null) {
                            twVar2.s = ul.M((this.r ? 54 : 0) + 32);
                            this.e.w = ul.M(29.0f);
                        }
                        twVar3 = this.h;
                        if (twVar3 != null) {
                            twVar3.s = this.s;
                            twVar3.w = this.w;
                        }
                        twVar4 = this.n;
                        if (twVar4 != null) {
                            twVar4.s = this.s;
                            twVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                twVar = null;
                String str22 = this.E.author;
                int M22 = size - ul.M((!this.r ? 54 : 0) + 50);
                TL_iv.pageBlockEmbedPost pageblockembedpost42 = this.E;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                tw twVar52 = twVar;
                n = o.n(this.a, this, str22, null, M22, 0, pageblockembedpost42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.E.date == 0) {
                }
                int M32 = ul.M(56.0f);
                if (this.E.blocks.isEmpty()) {
                }
                twVar2 = this.e;
                if (twVar2 != null) {
                }
                twVar3 = this.h;
                if (twVar3 != null) {
                }
                twVar4 = this.n;
                if (twVar4 != null) {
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
