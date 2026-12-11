// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rm {
    public static int m;
    public pm a;
    public Rect b;
    public ArrayList c;
    public View d;
    public long e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public ImageReceiver j;
    public int k;
    public long l;

    public static rm a(pm pmVar, boolean z, boolean z2) {
        int i = djc.t0;
        rm rmVar = new rm();
        rmVar.b = new Rect();
        rmVar.c = new ArrayList();
        rmVar.g = true;
        rmVar.k = -1;
        rmVar.a = pmVar;
        rmVar.f = z;
        rmVar.h = i;
        rmVar.i = z2;
        rmVar.e = System.currentTimeMillis();
        if (z2 && ae6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            rmVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return rmVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        float f;
        Rect rect = this.b;
        ImageReceiver imageReceiver = this.j;
        ArrayList arrayList = this.c;
        boolean z = this.f;
        if (z) {
            long currentTimeMillis = System.currentTimeMillis();
            if (arrayList.size() < 12) {
                long j = currentTimeMillis - this.e;
                if (j < 1500 && j > 200 && currentTimeMillis - this.l > 50 && ((int) Utilities.c.nextLong()) % 6 == 0) {
                    qm qmVar = new qm(this);
                    qmVar.a();
                    arrayList.add(qmVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                qm qmVar2 = new qm(this);
                qmVar2.a();
                arrayList.add(qmVar2);
            }
        }
        if (imageReceiver != null && this.i && (imageReceiver.y() == null || !imageReceiver.y().w())) {
            if (z) {
                canvas.save();
                canvas.translate(rect.width() / 3.0f, 0.0f);
                imageReceiver.h(canvas, null);
                canvas.restore();
            } else {
                imageReceiver.h(canvas, null);
            }
        }
        canvas.save();
        canvas.translate(rect.left, rect.top);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            qm qmVar3 = (qm) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / am.r) / qmVar3.i) + qmVar3.h;
            qmVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            qmVar3.h = i3;
            r63 r63Var = r63.g;
            float interpolation = r63Var.getInterpolation(i3);
            float U1 = am.U1(qmVar3.a, qmVar3.c, interpolation);
            rm rmVar = qmVar3.l;
            pm pmVar = rmVar.a;
            float f2 = qmVar3.h;
            float U12 = f2 < 0.3f ? am.U1(qmVar3.b, qmVar3.d, r63Var.getInterpolation(f2 / 0.3f)) : am.U1(qmVar3.d, qmVar3.e, r63.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float U13 = am.U1(qmVar3.f, qmVar3.g, interpolation);
            if (!rmVar.f) {
                float height = rmVar.b.height() * 0.8f;
                if (U12 > height) {
                    f = 1.0f - Utilities.i((U12 - height) / am.M(16.0f), 1.0f, 0.0f);
                    float f3 = (U13 / 2.0f) * f;
                    canvas.save();
                    if (qmVar3.j) {
                        canvas.scale(-1.0f, 1.0f, U1, U12);
                    }
                    canvas.rotate(qmVar3.k, U1, U12);
                    pmVar.setAlpha((int) (Utilities.i(qmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    pmVar.setBounds((int) (U1 - f3), (int) (U12 - f3), (int) (U1 + f3), (int) (U12 + f3));
                    pmVar.draw(canvas);
                    pmVar.setAlpha(ru7.d4);
                    canvas.restore();
                    if (((qm) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (U13 / 2.0f) * f;
            canvas.save();
            if (qmVar3.j) {
            }
            canvas.rotate(qmVar3.k, U1, U12);
            pmVar.setAlpha((int) (Utilities.i(qmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            pmVar.setBounds((int) (U1 - f32), (int) (U12 - f32), (int) (U1 + f32), (int) (U12 + f32));
            pmVar.draw(canvas);
            pmVar.setAlpha(ru7.d4);
            canvas.restore();
            if (((qm) arrayList.get(i2)).h < 1.0f) {
            }
            i2++;
        }
        canvas.restore();
        View view = this.d;
        if (view != null) {
            view.invalidate();
        }
        this.g = false;
    }

    public final boolean c() {
        return System.currentTimeMillis() - this.e > 2500;
    }

    public final void d(View view) {
        this.a.o(view);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.K();
            imageReceiver.f();
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        rect.set(i, i2, i3, i4);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.j0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        boolean z3 = this.f;
        int i = this.h;
        pm pmVar = this.a;
        pmVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.I();
        TLRPC.Document document2 = pmVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String V = ca7.V(document2, null, null);
        if (V == null || (tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(i).r.get(V)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.w1 = gp9.l(sb, i2, " ");
                int f = ey3.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(vs5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                vs5 b = vs5.b(document);
                String a = oc9.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = djc.h(i).e0;
            if (str != null && (tL_messages_stickerSet = rx6.d0(i).q0(str)) == null) {
                tL_messages_stickerSet = rx6.d0(i).o0(str);
            }
            if (tL_messages_stickerSet != null) {
                int i3 = this.k;
                if (i3 < 0) {
                    i3 = Math.abs(((int) Utilities.c.nextLong()) % tL_messages_stickerSet.documents.size());
                    this.k = i3;
                }
                if (z3) {
                    StringBuilder sb2 = new StringBuilder();
                    int i4 = m;
                    m = i4 + 1;
                    imageReceiver.w1 = gp9.l(sb2, i4, " ");
                    int f2 = ey3.f();
                    imageReceiver.d0(vs5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.d0(vs5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.g0(new z99(R.raw.custom_emoji_reaction, am.M(60.0f), am.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.y() != null) {
            imageReceiver.y().J(0, false, z);
        }
        imageReceiver.M(0);
    }
}
