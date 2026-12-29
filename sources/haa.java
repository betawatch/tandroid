// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class haa implements tg9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ule c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ qba e;

    public haa(qba qbaVar, int i, Context context, ule uleVar, Integer num) {
        this.e = qbaVar;
        this.a = i;
        this.b = context;
        this.c = uleVar;
        this.d = num;
    }

    @Override // tg9
    public final boolean e(float f, float f2, int i, View view) {
        qba qbaVar = this.e;
        int i2 = qbaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && qbaVar.l1 && (view instanceof aba)) {
            if (i3 == 1 || i3 == 8) {
                qbaVar.j();
                try {
                    qbaVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                aba abaVar = (aba) view;
                if (!abaVar.r && !t9f.h(i2).p()) {
                    nn nnVar = abaVar.e;
                    TLRPC.Document document = nnVar.document;
                    if (document == null) {
                        document = cn.e(i2, nnVar.documentId);
                    }
                    qbaVar.n(abaVar, Long.valueOf(abaVar.e.documentId), document, abaVar.s, null);
                    return true;
                }
                qbaVar.W0 = abaVar;
                qbaVar.Y0 = 0.0f;
                qbaVar.X0 = false;
                if (abaVar.r) {
                    qbaVar.setBigReactionAnimatedEmoji(null);
                    lsb lsbVar = (lsb) zz6.e0(i2).r.get(qbaVar.W0.x.f);
                    if (lsbVar != null) {
                        qbaVar.Z0.X(au5.b(lsbVar.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", qbaVar.W0.x, 0);
                    }
                } else {
                    qbaVar.setBigReactionAnimatedEmoji(new cn(4, i2, qbaVar.W0.e.documentId));
                }
                qbaVar.l0.invalidate();
                qbaVar.k();
                return true;
            }
            aba abaVar2 = (aba) view;
            if (abaVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = abaVar2.s;
                gaa gaaVar = new gaa(this, this.b, qbaVar.Y1, qbaVar, abaVar2, this.c, view, tL_starGiftUnique);
                qbaVar.b1 = gaaVar;
                gaaVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // tg9
    public final void j() {
        qba qbaVar = this.e;
        if (qbaVar.W0 != null) {
            qbaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(qbaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new f8a(this, (byte) 1));
            ofFloat.addListener(new by8((Object) this, (byte) 19));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(i63.f);
            ofFloat.start();
        }
    }

    @Override // tg9
    public final void p(float f) {
    }
}
