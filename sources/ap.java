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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ap extends View {
    public final byte a;
    public final byte b;
    public final byte c;
    public int d;
    public final ArrayList e;
    public float f;
    public float h;
    public Integer n;

    public ap(Context context) {
        super(context);
        this.e = new ArrayList();
        this.a = (byte) 20;
        this.b = (byte) 60;
        this.c = (byte) 60;
    }

    public final void a(pl9 pl9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        rn l;
        String W;
        TLRPC.TL_availableReaction tL_availableReaction2 = pl9Var.f != null ? (TLRPC.TL_availableReaction) i57.e0(yuc.w0).r.get(pl9Var.f) : null;
        if (tL_availableReaction2 == null) {
            document = rn.e(yuc.w0, pl9Var.g);
            if (document != null && (W = qh7.W(document, null, null)) != null) {
                tL_availableReaction2 = (TLRPC.TL_availableReaction) i57.e0(yuc.w0).r.get(W);
            }
            tL_availableReaction = tL_availableReaction2;
        } else {
            tL_availableReaction = tL_availableReaction2;
            document = null;
        }
        ArrayList arrayList = this.e;
        if (document != null) {
            l = rn.l(2, yuc.w0, document);
        } else {
            if (tL_availableReaction != null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.o0(this);
                int i = this.d;
                this.d = i + 1;
                imageReceiver.y1 = Integer.toString(i);
                tz5 b = tz5.b(tL_availableReaction.around_animation);
                StringBuilder sb = new StringBuilder();
                byte b2 = this.b;
                sb.append((int) b2);
                sb.append("_");
                sb.append((int) b2);
                sb.append("_nolimit");
                imageReceiver.c0(b, sb.toString(), null, "tgs", tL_availableReaction, 1);
                imageReceiver.L(0);
                imageReceiver.H();
                arrayList.add(imageReceiver);
                invalidate();
                return;
            }
            l = rn.m(2, pl9Var.g, null, yuc.w0);
        }
        if (this.n != null) {
            l.setColorFilter(new PorterDuffColorFilter(this.n.intValue(), PorterDuff.Mode.MULTIPLY));
        }
        tn a = tn.a(l, false, !l.c());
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
        int M = cn.M(this.c);
        int M2 = cn.M(this.b);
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
                imageReceiver.h0((getMeasuredWidth() - M2) / 2.0f, (getMeasuredHeight() - M2) / 2.0f, f, f);
                imageReceiver.g(canvas);
            } else if (obj instanceof tn) {
                tn tnVar = (tn) obj;
                tnVar.e((int) ((getMeasuredWidth() - M) / 2.0f), (int) ((getMeasuredHeight() - M) / 2.0f), (int) ((getMeasuredWidth() + M) / 2.0f), (int) ((getMeasuredHeight() + M) / 2.0f));
                tnVar.b(canvas);
                if (tnVar.c()) {
                    tnVar.d(this);
                    arrayList.remove(tnVar);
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
                    ((ImageReceiver) obj).J();
                } else if (obj instanceof tn) {
                    ((tn) obj).d(this);
                }
            }
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int max = Math.max((int) this.a, (int) this.b);
        byte b = this.c;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(Math.max((int) b, max)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(Math.max((int) b, Math.max((int) r4, (int) r5))), TLObject.FLAG_30));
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
                ((ImageReceiver) obj).r1 = porterDuffColorFilter;
            } else if (obj instanceof tn) {
                ((tn) obj).a.setColorFilter(porterDuffColorFilter2);
            }
            i2++;
        }
    }
}
