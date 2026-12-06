// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rn extends View {
    public final byte a;
    public final byte b;
    public final byte c;
    public int d;
    public final ArrayList e;
    public float f;
    public float h;
    public Integer n;

    public rn(Context context) {
        super(context);
        this.e = new ArrayList();
        this.a = (byte) 20;
        this.b = (byte) 60;
        this.c = (byte) 60;
    }

    public final void a(wb9 wb9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        jm l;
        String V;
        TLRPC.TL_availableReaction tL_availableReaction2 = wb9Var.f != null ? (TLRPC.TL_availableReaction) yw6.d0(uic.t0).r.get(wb9Var.f) : null;
        if (tL_availableReaction2 == null) {
            document = jm.e(uic.t0, wb9Var.g);
            if (document != null && (V = k97.V(document, null, null)) != null) {
                tL_availableReaction2 = (TLRPC.TL_availableReaction) yw6.d0(uic.t0).r.get(V);
            }
            tL_availableReaction = tL_availableReaction2;
        } else {
            tL_availableReaction = tL_availableReaction2;
            document = null;
        }
        ArrayList arrayList = this.e;
        if (document != null) {
            l = jm.l(2, uic.t0, document);
        } else {
            if (tL_availableReaction != null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.p0(this);
                int i = this.d;
                this.d = i + 1;
                imageReceiver.w1 = Integer.toString(i);
                sr5 b = sr5.b(tL_availableReaction.around_animation);
                StringBuilder sb = new StringBuilder();
                byte b2 = this.b;
                sb.append((int) b2);
                sb.append("_");
                sb.append((int) b2);
                sb.append("_nolimit");
                imageReceiver.d0(b, sb.toString(), null, "tgs", tL_availableReaction, 1);
                imageReceiver.M(0);
                imageReceiver.I();
                arrayList.add(imageReceiver);
                invalidate();
                return;
            }
            l = jm.m(2, wb9Var.g, null, uic.t0);
        }
        if (this.n != null) {
            l.setColorFilter(new PorterDuffColorFilter(this.n.intValue(), PorterDuff.Mode.MULTIPLY));
        }
        lm a = lm.a(l, false, !l.c());
        a.f(this);
        arrayList.add(a);
        invalidate();
    }

    public final void b(float f, float f2) {
        setTranslationX(f - (getMeasuredWidth() / 2.0f));
        float measuredHeight = f2 - (getMeasuredHeight() / 2.0f);
        this.f = measuredHeight;
        setTranslationY(measuredHeight + this.h);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = ul.M(this.c);
        int M2 = ul.M(this.b);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                return;
            }
            Object obj = arrayList.get(i);
            if (obj instanceof ImageReceiver) {
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                float f = M2;
                imageReceiver.i0((getMeasuredWidth() - M2) / 2.0f, (getMeasuredHeight() - M2) / 2.0f, f, f);
                imageReceiver.h(canvas, null);
            } else if (obj instanceof lm) {
                lm lmVar = (lm) obj;
                lmVar.e((int) ((getMeasuredWidth() - M) / 2.0f), (int) ((getMeasuredHeight() - M) / 2.0f), (int) ((getMeasuredWidth() + M) / 2.0f), (int) ((getMeasuredHeight() + M) / 2.0f));
                lmVar.b(canvas);
                if (lmVar.c()) {
                    lmVar.d(this);
                    arrayList.remove(lmVar);
                }
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (obj instanceof ImageReceiver) {
                    ((ImageReceiver) obj).K();
                } else if (obj instanceof lm) {
                    ((lm) obj).d(this);
                }
            }
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int max = Math.max((int) this.a, (int) this.b);
        byte b = this.c;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(Math.max((int) b, max)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(Math.max((int) b, Math.max((int) r4, (int) r5))), TLObject.FLAG_30));
    }

    public void setColor(int i) {
        this.n = Integer.valueOf(i);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY);
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return;
            }
            Object obj = arrayList.get(i2);
            if (obj instanceof ImageReceiver) {
                ((ImageReceiver) obj).p1 = porterDuffColorFilter;
            } else if (obj instanceof lm) {
                ((lm) obj).a.setColorFilter(porterDuffColorFilter2);
            }
            i2++;
        }
    }
}
