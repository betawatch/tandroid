// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        int i = ilc.t0;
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
        if (z2 && bf6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            smVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return smVar;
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
            rm rmVar3 = (rm) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / bm.r) / rmVar3.i) + rmVar3.h;
            rmVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            rmVar3.h = i3;
            f73 f73Var = f73.g;
            float interpolation = f73Var.getInterpolation(i3);
            float U1 = bm.U1(rmVar3.a, rmVar3.c, interpolation);
            sm smVar = rmVar3.l;
            qm qmVar = smVar.a;
            float f2 = rmVar3.h;
            float U12 = f2 < 0.3f ? bm.U1(rmVar3.b, rmVar3.d, f73Var.getInterpolation(f2 / 0.3f)) : bm.U1(rmVar3.d, rmVar3.e, f73.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float U13 = bm.U1(rmVar3.f, rmVar3.g, interpolation);
            if (!smVar.f) {
                float height = smVar.b.height() * 0.8f;
                if (U12 > height) {
                    f = 1.0f - Utilities.i((U12 - height) / bm.M(16.0f), 1.0f, 0.0f);
                    float f3 = (U13 / 2.0f) * f;
                    canvas.save();
                    if (rmVar3.j) {
                        canvas.scale(-1.0f, 1.0f, U1, U12);
                    }
                    canvas.rotate(rmVar3.k, U1, U12);
                    qmVar.setAlpha((int) (Utilities.i(rmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    qmVar.setBounds((int) (U1 - f3), (int) (U12 - f3), (int) (U1 + f3), (int) (U12 + f3));
                    qmVar.draw(canvas);
                    qmVar.setAlpha(uv7.d4);
                    canvas.restore();
                    if (((rm) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (U13 / 2.0f) * f;
            canvas.save();
            if (rmVar3.j) {
            }
            canvas.rotate(rmVar3.k, U1, U12);
            qmVar.setAlpha((int) (Utilities.i(rmVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            qmVar.setBounds((int) (U1 - f32), (int) (U12 - f32), (int) (U1 + f32), (int) (U12 + f32));
            qmVar.draw(canvas);
            qmVar.setAlpha(uv7.d4);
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
        qm qmVar = this.a;
        qmVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.I();
        TLRPC.Document document2 = qmVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String V = db7.V(document2, null, null);
        if (V == null || (tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(i).r.get(V)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.w1 = ss9.k(sb, i2, " ");
                int f = vy3.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(vt5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                vt5 b = vt5.b(document);
                String a = wd9.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.d0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = ilc.h(i).e0;
            if (str != null && (tL_messages_stickerSet = sy6.d0(i).q0(str)) == null) {
                tL_messages_stickerSet = sy6.d0(i).o0(str);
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
                    imageReceiver.w1 = ss9.k(sb2, i4, " ");
                    int f2 = vy3.f();
                    imageReceiver.d0(vt5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.d0(vt5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.g0(new gb9(R.raw.custom_emoji_reaction, bm.M(60.0f), bm.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.y() != null) {
            imageReceiver.y().J(0, false, z);
        }
        imageReceiver.M(0);
    }
}
