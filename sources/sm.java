// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sm {
    public static int m;
    public qm a;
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

    public static sm a(qm qmVar, boolean z, boolean z2) {
        int i = znc.t0;
        sm smVar = new sm();
        smVar.b = new Rect();
        smVar.c = new ArrayList();
        smVar.g = true;
        smVar.k = -1;
        smVar.a = qmVar;
        smVar.f = z;
        smVar.h = i;
        smVar.i = z2;
        smVar.e = System.currentTimeMillis();
        if (z2 && nf6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            smVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return smVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0189 A[SYNTHETIC] */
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
                    rm rmVar = new rm(this);
                    rmVar.a();
                    arrayList.add(rmVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                rm rmVar2 = new rm(this);
                rmVar2.a();
                arrayList.add(rmVar2);
            }
        }
        if (imageReceiver != null && this.i && (imageReceiver.x() == null || !imageReceiver.x().w())) {
            if (z) {
                canvas.save();
                canvas.translate(rect.width() / 3.0f, 0.0f);
                imageReceiver.g(canvas);
                canvas.restore();
            } else {
                imageReceiver.g(canvas);
            }
        }
        canvas.save();
        canvas.translate(rect.left, rect.top);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            rm rmVar3 = (rm) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / bm.r) / rmVar3.i) + rmVar3.h;
            rmVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            rmVar3.h = i3;
            a73 a73Var = a73.g;
            float interpolation = a73Var.getInterpolation(i3);
            float V1 = bm.V1(rmVar3.a, rmVar3.c, interpolation);
            sm smVar = rmVar3.l;
            qm qmVar = smVar.a;
            float f2 = rmVar3.h;
            float V12 = f2 < 0.3f ? bm.V1(rmVar3.b, rmVar3.d, a73Var.getInterpolation(f2 / 0.3f)) : bm.V1(rmVar3.d, rmVar3.e, a73.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float V13 = bm.V1(rmVar3.f, rmVar3.g, interpolation);
            if (!smVar.f) {
                float height = smVar.b.height() * 0.8f;
                if (V12 > height) {
                    f = 1.0f - Utilities.i((V12 - height) / bm.M(16.0f), 1.0f, 0.0f);
                    float f3 = (V13 / 2.0f) * f;
                    canvas.save();
                    if (rmVar3.j) {
                        canvas.scale(-1.0f, 1.0f, V1, V12);
                    }
                    canvas.rotate(rmVar3.k, V1, V12);
                    qmVar.setAlpha((int) (Utilities.i(rmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    qmVar.setBounds((int) (V1 - f3), (int) (V12 - f3), (int) (V1 + f3), (int) (V12 + f3));
                    qmVar.draw(canvas);
                    qmVar.setAlpha(xw7.d4);
                    canvas.restore();
                    if (((rm) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (V13 / 2.0f) * f;
            canvas.save();
            if (rmVar3.j) {
            }
            canvas.rotate(rmVar3.k, V1, V12);
            qmVar.setAlpha((int) (Utilities.i(rmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            qmVar.setBounds((int) (V1 - f32), (int) (V12 - f32), (int) (V1 + f32), (int) (V12 + f32));
            qmVar.draw(canvas);
            qmVar.setAlpha(xw7.d4);
            canvas.restore();
            if (((rm) arrayList.get(i2)).h < 1.0f) {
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
            imageReceiver.J();
            imageReceiver.f();
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        rect.set(i, i2, i3, i4);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.h0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        boolean z3 = this.f;
        int i = this.h;
        qm qmVar = this.a;
        qmVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.H();
        TLRPC.Document document2 = qmVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String W = fc7.W(document2, null, null);
        if (W == null || (tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i).r.get(W)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.v1 = nu9.l(sb, i2, " ");
                int f = wy3.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.b0(gu5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                gu5 b = gu5.b(document);
                String a = rf9.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.b0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = znc.h(i).e0;
            if (str != null && (tL_messages_stickerSet = uz6.e0(i).r0(str)) == null) {
                tL_messages_stickerSet = uz6.e0(i).p0(str);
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
                    imageReceiver.v1 = nu9.l(sb2, i4, " ");
                    int f2 = wy3.f();
                    imageReceiver.b0(gu5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.b0(gu5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.e0(new cd9(R.raw.custom_emoji_reaction, bm.M(60.0f), bm.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.x() != null) {
            imageReceiver.x().J(0, false, z);
        }
        imageReceiver.L(0);
    }
}
