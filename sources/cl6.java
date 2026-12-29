// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public class cl6 extends View {
    public final float H;
    public float I;
    public StaticLayout J;
    public float K;
    public float L;
    public final int M;
    public final int N;
    public boolean O;
    public boolean P;
    public float Q;
    public float R;
    public final RectF S;
    private final Path T;
    public final sn U;
    public int a;
    public String b;
    public boolean c;
    public final RectF d;
    public final TextPaint e;
    public final Paint f;
    public final Drawable h;
    public boolean n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public TLRPC.Document w;
    public TLRPC.Document x;
    public boolean y;

    public cl6(Context context, float f) {
        super(context);
        this.b = "";
        this.d = new RectF(4.0f, 4.33f, 7.66f, 3.0f);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        this.f = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.I = 1.0f;
        this.S = new RectF();
        this.T = new Path();
        this.U = new sn(350L, this, i63.h);
        this.H = f;
        imageReceiver.E0 = true;
        imageReceiver.N0 = true;
        imageReceiver2.E0 = true;
        imageReceiver2.N0 = true;
        int i = (int) (3.0f * f);
        this.M = i;
        int i2 = (int) (1.0f * f);
        this.N = i2;
        setPadding(i, i2, i, i2);
        this.h = h50.e(context, R.drawable.map_pin3);
        textPaint.setTextSize(f * 24.0f);
        textPaint.setTypeface(nm.r1("fonts/rcondensedbold.ttf"));
        ex7.i(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TLRPC.Document b(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, String str) {
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.packs != null && tL_messages_stickerSet.documents != null) {
            for (int i = 0; i < tL_messages_stickerSet.packs.size(); i++) {
                iuc iucVar = tL_messages_stickerSet.packs.get(i);
                String str2 = iucVar.emoticon;
                if (str2 != null && str != null) {
                    ArrayList j = oz3.j(str2, null);
                    int i2 = 0;
                    while (true) {
                        if (i2 >= j.size()) {
                            break;
                        }
                        if (!TextUtils.equals(((mz3) j.get(i2)).c, str)) {
                            i2++;
                        } else if (iucVar.documents.isEmpty()) {
                            continue;
                        } else {
                            long longValue = iucVar.documents.get(0).longValue();
                            for (int i3 = 0; i3 < tL_messages_stickerSet.documents.size(); i3++) {
                                if (tL_messages_stickerSet.documents.get(i3).id == longValue) {
                                    return tL_messages_stickerSet.documents.get(i3);
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static zm5 c(String str) {
        kz3 f = oz3.f(str);
        if (f instanceof nz3) {
            ((nz3) f).a = false;
        }
        if (f == null) {
            return null;
        }
        return new zm5(f, (byte) 6);
    }

    public final void a(Canvas canvas) {
        f();
        if (this.J == null) {
            return;
        }
        int i = this.M;
        float f = i;
        int i2 = this.N;
        float f2 = i2;
        float f3 = this.Q + f;
        float f4 = this.R + f2;
        RectF rectF = this.S;
        rectF.set(f, f2, f3, f4);
        float f5 = this.R * 0.2f;
        canvas.drawRoundRect(rectF, f5, f5, this.f);
        boolean z = this.n;
        float f6 = this.H;
        RectF rectF2 = this.d;
        if (z) {
            float e = this.U.e(this.P);
            if (e > 0.0f) {
                float g = mob.g(rectF2.left, 2.25f, f6, f);
                float f7 = f6 * 21.33f;
                float x = oq1.x(this.R, f7, 2.0f, f2);
                ImageReceiver imageReceiver = this.s;
                imageReceiver.g0(g, x, f7, f7);
                canvas.save();
                canvas.scale(1.2f, 1.2f, imageReceiver.q(), imageReceiver.r());
                imageReceiver.setAlpha(e);
                imageReceiver.g(canvas);
                canvas.restore();
            }
            if (e < 1.0f) {
                float g2 = mob.g(rectF2.left, 2.25f, f6, f);
                float f8 = f6 * 21.33f;
                float x2 = oq1.x(this.R, f8, 2.0f, f2);
                ImageReceiver imageReceiver2 = this.r;
                imageReceiver2.g0(g2, x2, f8, f8);
                canvas.save();
                canvas.scale(1.2f, 1.2f, imageReceiver2.q(), imageReceiver2.r());
                imageReceiver2.setAlpha(1.0f - e);
                imageReceiver2.g(canvas);
                canvas.restore();
            }
        } else if (!this.y) {
            float f9 = rectF2.left;
            float f10 = this.R;
            float f11 = f6 * 21.33f;
            Drawable drawable = this.h;
            drawable.setBounds(((int) (f9 * f6)) + i, ((int) ((f10 - f11) / 2.0f)) + i2, i + ((int) ((f9 + 21.33f) * f6)), i2 + ((int) ((f11 + f10) / 2.0f)));
            drawable.draw(canvas);
        }
        canvas.save();
        canvas.translate(((rectF2.left + ((this.n || this.y) ? 2.25f : 0.0f) + 21.33f + 3.25f) * f6) + f, (this.R / 2.0f) + f2);
        float f12 = this.I;
        canvas.scale(f12, f12);
        canvas.translate(-this.L, (-this.J.getHeight()) / 2.0f);
        this.J.draw(canvas);
        canvas.restore();
    }

    public final void d(int i, final String str) {
        final byte b = 0;
        boolean isEmpty = TextUtils.isEmpty(str);
        final byte b2 = 1;
        ImageReceiver imageReceiver = this.s;
        ImageReceiver imageReceiver2 = this.r;
        if (isEmpty) {
            this.n = false;
            this.w = null;
            this.x = null;
            imageReceiver2.f();
            imageReceiver.f();
        } else {
            this.n = true;
            this.w = null;
            this.x = null;
            yac yacVar = new yac();
            yacVar.short_name = "StaticEmoji";
            zz6.e0(i).n0(yacVar, 0, false, false, new ubf(this) { // from class: bl6
                public final /* synthetic */ cl6 b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b3 = b;
                    String str2 = str;
                    cl6 cl6Var = this.b;
                    switch (b3) {
                        case 0:
                            cl6Var.getClass();
                            TLRPC.Document b4 = cl6.b((TLRPC.TL_messages_stickerSet) obj, str2);
                            cl6Var.w = b4;
                            cl6Var.r.b0(au5.b(b4), "80_80", cl6.c(str2), null, null, 0);
                            cl6Var.s.W(au5.b(cl6Var.x), "80_80", au5.b(cl6Var.w), "80_80", null, null, cl6.c(str2), 0L, null, null, 0);
                            break;
                        default:
                            cl6Var.getClass();
                            TLRPC.Document b5 = cl6.b((TLRPC.TL_messages_stickerSet) obj, str2);
                            cl6Var.x = b5;
                            if (b5 != null) {
                                cl6Var.s.W(au5.b(b5), "80_80", au5.b(cl6Var.w), "80_80", null, null, cl6.c(str2), 0L, null, null, 0);
                                break;
                            }
                            break;
                    }
                }
            });
            yac yacVar2 = new yac();
            yacVar2.short_name = "RestrictedEmoji";
            zz6.e0(i).n0(yacVar2, 0, false, false, new ubf(this) { // from class: bl6
                public final /* synthetic */ cl6 b;

                {
                    this.b = this;
                }

                @Override // ubf
                public final void a(Object obj) {
                    byte b3 = b2;
                    String str2 = str;
                    cl6 cl6Var = this.b;
                    switch (b3) {
                        case 0:
                            cl6Var.getClass();
                            TLRPC.Document b4 = cl6.b((TLRPC.TL_messages_stickerSet) obj, str2);
                            cl6Var.w = b4;
                            cl6Var.r.b0(au5.b(b4), "80_80", cl6.c(str2), null, null, 0);
                            cl6Var.s.W(au5.b(cl6Var.x), "80_80", au5.b(cl6Var.w), "80_80", null, null, cl6.c(str2), 0L, null, null, 0);
                            break;
                        default:
                            cl6Var.getClass();
                            TLRPC.Document b5 = cl6.b((TLRPC.TL_messages_stickerSet) obj, str2);
                            cl6Var.x = b5;
                            if (b5 != null) {
                                cl6Var.s.W(au5.b(b5), "80_80", au5.b(cl6Var.w), "80_80", null, null, cl6.c(str2), 0L, null, null, 0);
                                break;
                            }
                            break;
                    }
                }
            });
            imageReceiver2.b0(au5.b(this.w), "80_80", c(str), null, null, 0);
            imageReceiver.W(au5.b(this.x), "80_80", au5.b(this.w), "80_80", null, null, c(str), 0L, null, null, 0);
        }
        this.c = true;
        requestLayout();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a(canvas);
    }

    public final void e(int i, int i2) {
        Paint paint = this.f;
        Drawable drawable = this.h;
        TextPaint textPaint = this.e;
        if (i == 0) {
            paint.setColor(-16777216);
            textPaint.setColor(-1);
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (i == 1) {
            paint.setColor(1275068416);
            textPaint.setColor(-1);
            drawable.setColorFilter(null);
        } else if (i == 2) {
            paint.setColor(-1);
            textPaint.setColor(-16777216);
            drawable.setColorFilter(null);
        } else {
            paint.setColor(i2);
            int i3 = nm.B(i2) < 0.721f ? -1 : -16777216;
            textPaint.setColor(i3);
            drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }

    public final void f() {
        float f;
        float min;
        if (this.c) {
            String str = this.b;
            TextPaint textPaint = this.e;
            float measureText = textPaint.measureText(str);
            int i = this.a;
            int i2 = this.M;
            float f2 = (i - i2) - i2;
            RectF rectF = this.d;
            float f3 = 2.25f;
            float f4 = rectF.left + ((this.n || this.y) ? 2.25f : 0.0f) + 21.33f + 3.25f + rectF.right;
            float f5 = this.H;
            float f6 = f2 - (f4 * f5);
            float min2 = Math.min(1.0f, f6 / measureText);
            this.I = min2;
            if (min2 < 0.4f) {
                f = 1.0f;
                String str2 = this.b;
                this.J = new StaticLayout(str2, textPaint, an5.a(str2, textPaint), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            } else {
                f = 1.0f;
                this.J = new StaticLayout(this.b, textPaint, (int) Math.ceil(measureText), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            this.K = 0.0f;
            this.L = Float.MAX_VALUE;
            for (int i3 = 0; i3 < this.J.getLineCount(); i3++) {
                this.K = Math.max(this.K, this.J.getLineWidth(i3));
                this.L = Math.min(this.L, this.J.getLineLeft(i3));
            }
            if (this.J.getLineCount() > 2) {
                min = 0.3f;
                this.I = 0.3f;
            } else {
                min = Math.min(f, f6 / this.K);
                this.I = min;
            }
            float f7 = rectF.left;
            if (!this.n && !this.y) {
                f3 = 0.0f;
            }
            this.Q = (this.K * min) + ((f7 + f3 + 21.33f + 3.25f + rectF.right) * f5);
            this.R = Math.max(f5 * 21.33f, this.J.getHeight() * this.I) + ((rectF.top + rectF.bottom) * f5);
            this.c = false;
        }
    }

    public TLRPC.Document getCodeEmojiDocument() {
        TLRPC.Document document;
        return (!this.P || (document = this.x) == null) ? this.w : document;
    }

    public int getHeightInternal() {
        int round = Math.round(this.R);
        int i = this.N;
        return round + i + i;
    }

    public float getRadius() {
        return this.R * 0.2f;
    }

    public String getText() {
        return this.b;
    }

    public int getTypesCount() {
        return 4;
    }

    public int getWidthInternal() {
        int round = Math.round(this.Q);
        int i = this.M;
        return round + i + i;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        if (this.P) {
            this.s.H();
        } else {
            this.r.H();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.r.J();
        this.s.J();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        f();
        setMeasuredDimension(getWidthInternal(), getHeightInternal());
    }

    public void setIsVideo(boolean z) {
        if (this.P != z && this.O) {
            ImageReceiver imageReceiver = this.s;
            ImageReceiver imageReceiver2 = this.r;
            if (z) {
                imageReceiver2.J();
                imageReceiver.H();
            } else {
                imageReceiver2.H();
                imageReceiver.J();
            }
        }
        this.P = z;
        invalidate();
    }

    public void setMaxWidth(int i) {
        this.a = i;
        this.c = true;
    }

    public void setText(String str) {
        this.b = str;
        this.c = true;
        requestLayout();
    }
}
