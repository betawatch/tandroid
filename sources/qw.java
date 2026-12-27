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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qw extends View implements god {
    public TL_iv.pageBlockEmbedPost H;
    public final xu5 a;
    public final bz b;
    public final ImageReceiver c;
    public final je0 d;
    public yx e;
    public yx f;
    public yx h;
    public yx n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public qw(Activity activity, xu5 xu5Var, bz bzVar) {
        super(activity);
        this.a = xu5Var;
        this.b = bzVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.p0(an.M(20.0f));
        imageReceiver.h0(an.M(32.0f), an.M(8.0f), an.M(40.0f), an.M(40.0f));
        this.d = new je0((bqd) null);
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        yx yxVar = this.f;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        yx yxVar2 = this.e;
        if (yxVar2 != null) {
            arrayList.add(yxVar2);
        }
        yx yxVar3 = this.h;
        if (yxVar3 != null) {
            arrayList.add(yxVar3);
        }
        yx yxVar4 = this.n;
        if (yxVar4 != null) {
            arrayList.add(yxVar4);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.f;
        if (yxVar != null) {
            yxVar.k(this);
        }
        yx yxVar2 = this.e;
        if (yxVar2 != null) {
            yxVar2.k(this);
        }
        yx yxVar3 = this.h;
        if (yxVar3 != null) {
            yxVar3.k(this);
        }
        yx yxVar4 = this.n;
        if (yxVar4 != null) {
            yxVar4.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.f;
        if (yxVar != null) {
            yxVar.h(this);
        }
        yx yxVar2 = this.e;
        if (yxVar2 != null) {
            yxVar2.h(this);
        }
        yx yxVar3 = this.h;
        if (yxVar3 != null) {
            yxVar3.h(this);
        }
        yx yxVar4 = this.n;
        if (yxVar4 != null) {
            yxVar4.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.H;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof sy;
            xu5 xu5Var = this.a;
            if (z) {
                canvas2 = canvas;
            } else {
                if (this.r) {
                    this.c.g(canvas);
                }
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(an.M((this.r ? 54 : 0) + 32), an.M(this.e != null ? 10.0f : 19.0f));
                    o.s(xu5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    canvas.translate(an.M((this.r ? 54 : 0) + 32), an.M(29.0f));
                    o.s(xu5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                canvas2 = canvas;
                canvas2.drawRect(an.M(18.0f), an.M(6.0f), an.M(20.0f), this.y - (this.H.level == 0 ? an.M(6.0f) : 0), o.v1);
                r2 = i;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(xu5Var, canvas2, this, r2);
                this.h.d(canvas2, this);
                canvas2.restore();
                r2++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(xu5Var, canvas2, this, r2);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(oo6.M0(2131754862, null));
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
        yx yxVar;
        yx n;
        yx yxVar2;
        yx yxVar3;
        yx yxVar4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.H;
        int i3 = 1;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof sy;
            bz bzVar = this.b;
            if (z) {
                this.s = an.M(18.0f);
                this.w = an.M(4.0f);
                int M = size - an.M(50.0f);
                TL_iv.pageBlockEmbedPost pageblockembedpost2 = this.H;
                yx m = o.m(this.a, this, null, pageblockembedpost2.caption.text, M, this.w, pageblockembedpost2, this.b);
                this.h = m;
                if (m != null) {
                    int height = this.h.d.getHeight() + an.M(4.0f);
                    this.x = height;
                    r14 = an.M(4.0f) + height;
                }
                TL_iv.pageBlockEmbedPost pageblockembedpost3 = this.H;
                yx n2 = o.n(this.a, this, null, pageblockembedpost3.caption.credit, M, 0, pageblockembedpost3, bzVar.K ? yib.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
                this.n = n2;
                if (n2 != null) {
                    r14 += this.n.d.getHeight() + an.M(4.0f);
                }
                i3 = r14;
            } else {
                long j = pageblockembedpost.author_photo_id;
                boolean z2 = j != 0;
                this.r = z2;
                if (z2) {
                    TLRPC.Photo f = az.f(bzVar.I, j);
                    boolean z3 = f instanceof TLRPC.TL_photo;
                    this.r = z3;
                    if (z3) {
                        String str = this.H.author;
                        je0 je0Var = this.d;
                        je0Var.j(0L, str, null, null);
                        yxVar = null;
                        this.c.b0(mz5.i(gk4.y(f.sizes, an.M(40.0f), true, null, false), f), "40_40", je0Var, 0L, null, bzVar.I, 1);
                        String str2 = this.H.author;
                        int M2 = size - an.M((!this.r ? 54 : 0) + 50);
                        TL_iv.pageBlockEmbedPost pageblockembedpost4 = this.H;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        yx yxVar5 = yxVar;
                        n = o.n(this.a, this, str2, null, M2, 0, pageblockembedpost4, alignment, 1, this.b);
                        this.f = n;
                        if (n != null) {
                            n.s = an.M((this.r ? 54 : 0) + 32);
                            this.f.w = an.M(this.e != null ? 10.0f : 19.0f);
                        }
                        if (this.H.date == 0) {
                            this.e = o.m(this.a, this, oo6.D0().h0().format(this.H.date * 1000), null, size - an.M((this.r ? 54 : 0) + 50), an.M(29.0f), this.H, this.b);
                        } else {
                            this.e = yxVar5;
                        }
                        int M3 = an.M(56.0f);
                        if (this.H.blocks.isEmpty()) {
                            this.h = yxVar5;
                            this.n = yxVar5;
                        } else {
                            this.s = an.M(32.0f);
                            this.w = an.M(56.0f);
                            int M4 = size - an.M(50.0f);
                            TL_iv.pageBlockEmbedPost pageblockembedpost5 = this.H;
                            yx m2 = o.m(this.a, this, null, pageblockembedpost5.caption.text, M4, this.w, pageblockembedpost5, this.b);
                            this.h = m2;
                            if (m2 != null) {
                                int height2 = this.h.d.getHeight() + an.M(4.0f);
                                this.x = height2;
                                M3 = dd9.v(4.0f, height2, M3);
                            }
                            int i4 = M3;
                            TL_iv.pageBlockEmbedPost pageblockembedpost6 = this.H;
                            yx n3 = o.n(this.a, this, null, pageblockembedpost6.caption.credit, M4, 0, pageblockembedpost6, bzVar.K ? yib.a() : alignment, 0, this.b);
                            this.n = n3;
                            M3 = n3 != null ? this.n.d.getHeight() + an.M(4.0f) + i4 : i4;
                        }
                        yxVar2 = this.e;
                        if (yxVar2 != null) {
                            yxVar2.s = an.M((this.r ? 54 : 0) + 32);
                            this.e.w = an.M(29.0f);
                        }
                        yxVar3 = this.h;
                        if (yxVar3 != null) {
                            yxVar3.s = this.s;
                            yxVar3.w = this.w;
                        }
                        yxVar4 = this.n;
                        if (yxVar4 != null) {
                            yxVar4.s = this.s;
                            yxVar4.w = this.w;
                        }
                        i3 = M3;
                    }
                }
                yxVar = null;
                String str22 = this.H.author;
                int M22 = size - an.M((!this.r ? 54 : 0) + 50);
                TL_iv.pageBlockEmbedPost pageblockembedpost42 = this.H;
                Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                yx yxVar52 = yxVar;
                n = o.n(this.a, this, str22, null, M22, 0, pageblockembedpost42, alignment2, 1, this.b);
                this.f = n;
                if (n != null) {
                }
                if (this.H.date == 0) {
                }
                int M32 = an.M(56.0f);
                if (this.H.blocks.isEmpty()) {
                }
                yxVar2 = this.e;
                if (yxVar2 != null) {
                }
                yxVar3 = this.h;
                if (yxVar3 != null) {
                }
                yxVar4 = this.n;
                if (yxVar4 != null) {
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
