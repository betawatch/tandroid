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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lo extends View {
    public final byte a;
    public final byte b;
    public final byte c;
    public int d;
    public final ArrayList e;
    public float f;
    public float h;
    public Integer n;

    public lo(Context context) {
        super(context);
        this.e = new ArrayList();
        this.a = (byte) 20;
        this.b = (byte) 60;
        this.c = (byte) 60;
    }

    public final void a(af9 af9Var) {
        lsb lsbVar;
        TLRPC.Document document;
        cn l;
        String W;
        lsb lsbVar2 = af9Var.f != null ? (lsb) zz6.e0(t9f.w0).r.get(af9Var.f) : null;
        if (lsbVar2 == null) {
            document = cn.e(t9f.w0, af9Var.g);
            if (document != null && (W = dc7.W(document, null, null)) != null) {
                lsbVar2 = (lsb) zz6.e0(t9f.w0).r.get(W);
            }
            lsbVar = lsbVar2;
        } else {
            lsbVar = lsbVar2;
            document = null;
        }
        ArrayList arrayList = this.e;
        if (document != null) {
            l = cn.l(2, t9f.w0, document);
        } else {
            if (lsbVar != null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.n0(this);
                int i = this.d;
                this.d = i + 1;
                imageReceiver.y1 = Integer.toString(i);
                au5 b = au5.b(lsbVar.around_animation);
                StringBuilder sb = new StringBuilder();
                byte b2 = this.b;
                sb.append((int) b2);
                sb.append("_");
                sb.append((int) b2);
                sb.append("_nolimit");
                imageReceiver.b0(b, sb.toString(), null, "tgs", lsbVar, 1);
                imageReceiver.L(0);
                imageReceiver.H();
                arrayList.add(imageReceiver);
                invalidate();
                return;
            }
            l = cn.m(2, af9Var.g, null, t9f.w0);
        }
        if (this.n != null) {
            l.setColorFilter(new PorterDuffColorFilter(this.n.intValue(), PorterDuff.Mode.MULTIPLY));
        }
        en a = en.a(l, false, !l.c());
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
        int M = nm.M(this.c);
        int M2 = nm.M(this.b);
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
                imageReceiver.g0((getMeasuredWidth() - M2) / 2.0f, (getMeasuredHeight() - M2) / 2.0f, f, f);
                imageReceiver.g(canvas);
            } else if (obj instanceof en) {
                en enVar = (en) obj;
                enVar.e((int) ((getMeasuredWidth() - M) / 2.0f), (int) ((getMeasuredHeight() - M) / 2.0f), (int) ((getMeasuredWidth() + M) / 2.0f), (int) ((getMeasuredHeight() + M) / 2.0f));
                enVar.b(canvas);
                if (enVar.c()) {
                    enVar.d(this);
                    arrayList.remove(enVar);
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
                } else if (obj instanceof en) {
                    ((en) obj).d(this);
                }
            }
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int max = Math.max((int) this.a, (int) this.b);
        byte b = this.c;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(Math.max((int) b, max)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(Math.max((int) b, Math.max((int) r4, (int) r5))), TLObject.FLAG_30));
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
            } else if (obj instanceof en) {
                ((en) obj).a.setColorFilter(porterDuffColorFilter2);
            }
            i2++;
        }
    }
}
