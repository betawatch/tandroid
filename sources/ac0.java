// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class ac0 extends FrameLayout {
    public final zb0 E;
    public vl a;
    public vl b;
    public ne0 c;
    public ne0 d;
    public d45 e;
    public d45 f;
    public final TextView h;
    public final TLRPC.TL_emojiList n;
    public final int r;
    public int s;
    public int w;
    public float x;
    public boolean y;

    public ac0(Context context) {
        super(context);
        int i = dgc.t0;
        this.r = i;
        this.s = 0;
        this.w = 0;
        this.x = 1.0f;
        this.E = new zb0((t62) this);
        TLRPC.TL_emojiList a = a(i);
        this.n = a;
        this.c = new ne0(context);
        this.d = new ne0(context);
        addView(this.c, vxe.e(50, 50, 1));
        addView(this.d, vxe.e(50, 50, 1));
        if (!a.document_id.isEmpty()) {
            vl vlVar = new vl(4, i, a.document_id.get(0).longValue());
            this.a = vlVar;
            this.c.setAnimatedEmojiDrawable(vlVar);
            b();
        }
        int[] iArr = yb0.d0[this.s];
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        d45 d45Var = new d45();
        this.e = d45Var;
        d45Var.d(i2, i3, i4, i5);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 12.0f);
        cub.X(textView, etb.J7, null);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setText(ue6.M0(2131743439, null));
        addView(textView, vxe.d(-1, 28.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
    }

    public static TLRPC.TL_emojiList a(int i) {
        TLRPC.TL_emojiList tL_emojiList = nv6.d0(i).N1;
        if (tL_emojiList != null && !tL_emojiList.document_id.isEmpty()) {
            return tL_emojiList;
        }
        ArrayList t0 = nv6.d0(i).t0(5);
        TLRPC.TL_emojiList tL_emojiList2 = new TLRPC.TL_emojiList();
        if (t0.isEmpty()) {
            ArrayList arrayList = nv6.d0(i).t0[1];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i2);
                TLRPC.Document document = stickerSetCovered.cover;
                if (document != null) {
                    tL_emojiList2.document_id.add(Long.valueOf(document.id));
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                    if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                        tL_emojiList2.document_id.add(Long.valueOf(tL_stickerSetFullCovered.documents.get(0).id));
                    }
                }
            }
        } else {
            for (int i3 = 0; i3 < t0.size(); i3++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) t0.get(i3);
                if (!tL_messages_stickerSet.documents.isEmpty()) {
                    tL_emojiList2.document_id.add(Long.valueOf(tL_messages_stickerSet.documents.get(Math.abs(((int) Utilities.c.nextLong()) % tL_messages_stickerSet.documents.size())).id));
                }
            }
        }
        return tL_emojiList2;
    }

    public final void b() {
        if (this.y) {
            return;
        }
        int i = this.w + 1;
        TLRPC.TL_emojiList tL_emojiList = this.n;
        if (i > tL_emojiList.document_id.size() - 1) {
            this.y = true;
            return;
        }
        vl vlVar = new vl(4, this.r, tL_emojiList.document_id.get(i).longValue());
        this.b = vlVar;
        vlVar.m = true;
        vlVar.u();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        d45 d45Var = this.e;
        if (d45Var != null) {
            d45Var.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        d45 d45Var2 = this.f;
        if (d45Var2 != null) {
            d45Var2.b(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        float f = this.x;
        if (f == 1.0f) {
            this.e.c.setAlpha(or7.d4);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.e.c);
            this.c.setAlpha(1.0f);
            this.c.setScaleX(1.0f);
            this.c.setScaleY(1.0f);
            this.d.setAlpha(0.0f);
        } else {
            float interpolation = q53.f.getInterpolation(f);
            this.e.c.setAlpha(or7.d4);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.e.c);
            this.f.c.setAlpha((int) (255.0f * interpolation));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.f.c);
            this.x += 0.064f;
            float f2 = 1.0f - interpolation;
            this.c.setAlpha(f2);
            this.c.setScaleX(f2);
            this.c.setScaleY(f2);
            this.c.setPivotY(0.0f);
            this.d.setAlpha(interpolation);
            this.d.setScaleX(interpolation);
            this.d.setScaleY(interpolation);
            this.d.setPivotY(r1.getMeasuredHeight());
            if (this.x > 1.0f) {
                this.x = 1.0f;
                this.e = this.f;
                ne0 ne0Var = this.c;
                this.c = this.d;
                this.d = ne0Var;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public vl getAnimatedEmoji() {
        return this.a;
    }

    public tb0 getBackgroundGradient() {
        tb0 tb0Var = new tb0();
        int[] iArr = yb0.d0[this.s];
        tb0Var.c = iArr[0];
        tb0Var.d = iArr[1];
        tb0Var.e = iArr[2];
        tb0Var.f = iArr[3];
        return tb0Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gl.e3(this.E, 1000L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.E);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int top = (int) (this.h.getTop() * 0.7f);
        int i3 = (int) ((r3 - top) * 0.7f);
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        this.c.getLayoutParams().height = top;
        layoutParams.width = top;
        ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
        this.d.getLayoutParams().height = top;
        layoutParams2.width = top;
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).topMargin = i3;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = i3;
    }
}
