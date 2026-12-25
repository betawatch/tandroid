// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tn {
    public static int m;
    public rn a;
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

    public static tn a(rn rnVar, boolean z, boolean z2) {
        int i = yuc.w0;
        tn tnVar = new tn();
        tnVar.b = new Rect();
        tnVar.c = new ArrayList();
        tnVar.g = true;
        tnVar.k = -1;
        tnVar.a = rnVar;
        tnVar.f = z;
        tnVar.h = i;
        tnVar.i = z2;
        tnVar.e = System.currentTimeMillis();
        if (z2 && ml6.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            tnVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return tnVar;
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
                    sn snVar = new sn(this);
                    snVar.a();
                    arrayList.add(snVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                sn snVar2 = new sn(this);
                snVar2.a();
                arrayList.add(snVar2);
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
            sn snVar3 = (sn) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / cn.r) / snVar3.i) + snVar3.h;
            snVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            snVar3.h = i3;
            k93 k93Var = k93.g;
            float interpolation = k93Var.getInterpolation(i3);
            float V1 = cn.V1(snVar3.a, snVar3.c, interpolation);
            tn tnVar = snVar3.l;
            rn rnVar = tnVar.a;
            float f2 = snVar3.h;
            float V12 = f2 < 0.3f ? cn.V1(snVar3.b, snVar3.d, k93Var.getInterpolation(f2 / 0.3f)) : cn.V1(snVar3.d, snVar3.e, k93.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float V13 = cn.V1(snVar3.f, snVar3.g, interpolation);
            if (!tnVar.f) {
                float height = tnVar.b.height() * 0.8f;
                if (V12 > height) {
                    f = 1.0f - Utilities.i((V12 - height) / cn.M(16.0f), 1.0f, 0.0f);
                    float f3 = (V13 / 2.0f) * f;
                    canvas.save();
                    if (snVar3.j) {
                        canvas.scale(-1.0f, 1.0f, V1, V12);
                    }
                    canvas.rotate(snVar3.k, V1, V12);
                    rnVar.setAlpha((int) (Utilities.i(snVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    rnVar.setBounds((int) (V1 - f3), (int) (V12 - f3), (int) (V1 + f3), (int) (V12 + f3));
                    rnVar.draw(canvas);
                    rnVar.setAlpha(v28.d4);
                    canvas.restore();
                    if (((sn) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (V13 / 2.0f) * f;
            canvas.save();
            if (snVar3.j) {
            }
            canvas.rotate(snVar3.k, V1, V12);
            rnVar.setAlpha((int) (Utilities.i(snVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            rnVar.setBounds((int) (V1 - f32), (int) (V12 - f32), (int) (V1 + f32), (int) (V12 + f32));
            rnVar.draw(canvas);
            rnVar.setAlpha(v28.d4);
            canvas.restore();
            if (((sn) arrayList.get(i2)).h < 1.0f) {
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
            imageReceiver.i0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        TLRPC.TL_availableReaction tL_availableReaction;
        TLRPC.Document document;
        boolean z3 = this.f;
        int i = this.h;
        rn rnVar = this.a;
        rnVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.H();
        TLRPC.Document document2 = rnVar.e;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        String W = qh7.W(document2, null, null);
        if (W == null || (tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i).r.get(W)) == null || (document = tL_availableReaction.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.y1 = bxb.j(sb, i2, " ");
                int f = w24.f();
                TLRPC.Document document3 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.c0(tz5.b(tL_availableReaction.around_animation), f + "_" + f + "_pcache_compress", null, null, document3, 0);
            } else {
                tz5 b = tz5.b(document);
                String a = ll9.a();
                TLRPC.Document document4 = tL_availableReaction.around_animation;
                z = true;
                imageReceiver.c0(b, a, null, null, document4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = yuc.h(i).h0;
            if (str != null && (tL_messages_stickerSet = i57.e0(i).r0(str)) == null) {
                tL_messages_stickerSet = i57.e0(i).p0(str);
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
                    imageReceiver.y1 = bxb.j(sb2, i4, " ");
                    int f2 = w24.f();
                    imageReceiver.c0(tz5.b(tL_messages_stickerSet.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                } else {
                    imageReceiver.c0(tz5.b(tL_messages_stickerSet.documents.get(i3)), "60_60", null, null, tL_messages_stickerSet.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.f0(new vi9(R.raw.custom_emoji_reaction, cn.M(60.0f), cn.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.x() != null) {
            imageReceiver.x().J(0, false, z);
        }
        imageReceiver.L(0);
    }
}
