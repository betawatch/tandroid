// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class o5a implements dc9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ y6a e;

    public o5a(y6a y6aVar, int i, Context context, stb stbVar, Integer num) {
        this.e = y6aVar;
        this.a = i;
        this.b = context;
        this.c = stbVar;
        this.d = num;
    }

    @Override // dc9
    public final void g() {
        y6a y6aVar = this.e;
        if (y6aVar.T0 != null) {
            y6aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(y6aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new p89(this, (byte) 21));
            ofFloat.addListener(new rb9((Object) this, (byte) 8));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(k63.f);
            ofFloat.start();
        }
    }

    @Override // dc9
    public final boolean h(float f, float f2, int i, View view) {
        y6a y6aVar = this.e;
        int i2 = y6aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && y6aVar.i1 && (view instanceof h6a)) {
            if (i3 == 1 || i3 == 8) {
                y6aVar.k();
                try {
                    y6aVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                h6a h6aVar = (h6a) view;
                if (!h6aVar.s && !ygc.h(i2).p()) {
                    pm pmVar = h6aVar.e;
                    TLRPC.Document document = pmVar.document;
                    if (document == null) {
                        document = em.e(i2, pmVar.documentId);
                    }
                    y6aVar.o(h6aVar, Long.valueOf(h6aVar.e.documentId), document, h6aVar.w, null);
                    return true;
                }
                y6aVar.T0 = h6aVar;
                y6aVar.V0 = 0.0f;
                y6aVar.U0 = false;
                if (h6aVar.s) {
                    y6aVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(i2).r.get(y6aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        y6aVar.W0.Z(er5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", y6aVar.T0.y, 0);
                    }
                } else {
                    y6aVar.setBigReactionAnimatedEmoji(new em(4, i2, y6aVar.T0.e.documentId));
                }
                y6aVar.i0.invalidate();
                y6aVar.l();
                return true;
            }
            h6a h6aVar2 = (h6a) view;
            if (h6aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = h6aVar2.w;
                n5a n5aVar = new n5a(this, this.b, y6aVar.V1, y6aVar, h6aVar2, this.c, view, tL_starGiftUnique);
                y6aVar.Y0 = n5aVar;
                n5aVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // dc9
    public final void l(float f) {
    }
}
